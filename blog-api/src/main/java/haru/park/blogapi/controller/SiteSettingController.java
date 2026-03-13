package haru.park.blogapi.controller;

import haru.park.blogapi.entity.SiteSetting;
import haru.park.blogapi.repository.SiteSettingRepository;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/settings")
@CrossOrigin(origins = "*")
public class SiteSettingController {

    private final SiteSettingRepository settingRepository;
    private final Path uploadDir = Paths.get("uploads");

    public SiteSettingController(SiteSettingRepository settingRepository) {
        this.settingRepository = settingRepository;
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }

    @GetMapping
    public Map<String, String> getAll() {
        Map<String, String> settings = new HashMap<>();
        settingRepository.findAll().forEach(s -> settings.put(s.getKey(), s.getValue()));
        return settings;
    }

    @PostMapping("/logo")
    public Map<String, String> uploadLogo(@RequestParam("file") MultipartFile file) throws IOException {
        String ext = "";
        String original = file.getOriginalFilename();
        if (original != null && original.contains(".")) {
            ext = original.substring(original.lastIndexOf("."));
        }
        String filename = "logo-" + UUID.randomUUID().toString().substring(0, 8) + ext;
        Path target = uploadDir.resolve(filename);
        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        SiteSetting setting = settingRepository.findByKey("logo")
                .orElse(new SiteSetting("logo", ""));
        // Delete old logo file
        if (!setting.getValue().isEmpty()) {
            try {
                Files.deleteIfExists(uploadDir.resolve(setting.getValue()));
            } catch (IOException ignored) {}
        }
        setting.setValue(filename);
        settingRepository.save(setting);

        Map<String, String> result = new HashMap<>();
        result.put("logo", filename);
        return result;
    }

    @DeleteMapping("/logo")
    public ResponseEntity<Void> deleteLogo() {
        settingRepository.findByKey("logo").ifPresent(setting -> {
            try {
                Files.deleteIfExists(uploadDir.resolve(setting.getValue()));
            } catch (IOException ignored) {}
            setting.setValue("");
            settingRepository.save(setting);
        });
        return ResponseEntity.ok().build();
    }

    @GetMapping("/uploads/{filename}")
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) throws IOException {
        Path file = uploadDir.resolve(filename);
        if (!Files.exists(file)) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = new UrlResource(file.toUri());
        String contentType = Files.probeContentType(file);
        if (contentType == null) contentType = "application/octet-stream";
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .body(resource);
    }
}
