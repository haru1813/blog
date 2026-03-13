package haru.park.blogapi.controller;

import haru.park.blogapi.dto.PostDto;
import haru.park.blogapi.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public PostDto.PageResponse<PostDto.ListResponse> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return postService.listPublished(page, size);
    }

    @GetMapping("/all")
    public PostDto.PageResponse<PostDto.ListResponse> listAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return postService.list(page, size);
    }

    @GetMapping("/category/{slug}")
    public PostDto.PageResponse<PostDto.ListResponse> listByCategory(
            @PathVariable String slug,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return postService.listByCategory(slug, page, size);
    }

    @GetMapping("/slug/{slug}")
    public PostDto.DetailResponse getBySlug(@PathVariable String slug) {
        postService.incrementViews(slug);
        return postService.getBySlug(slug);
    }

    @GetMapping("/{id}")
    public PostDto.DetailResponse getById(@PathVariable Long id) {
        return postService.getById(id);
    }

    @PostMapping
    public PostDto.DetailResponse create(@RequestBody PostDto.CreateRequest req) {
        return postService.create(req);
    }

    @PutMapping("/{id}")
    public PostDto.DetailResponse update(@PathVariable Long id, @RequestBody PostDto.UpdateRequest req) {
        return postService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
