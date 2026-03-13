package haru.park.blogapi.controller;

import haru.park.blogapi.dto.CategoryDto;
import haru.park.blogapi.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CategoryDto.Response> getTree() {
        return categoryService.getTree();
    }

    @GetMapping("/{id}")
    public CategoryDto.Response getById(@PathVariable Long id) {
        return categoryService.getById(id);
    }

    @PostMapping
    public CategoryDto.Response create(@RequestBody CategoryDto.CreateRequest req) {
        return categoryService.create(req);
    }

    @PutMapping("/{id}")
    public CategoryDto.Response update(@PathVariable Long id, @RequestBody CategoryDto.UpdateRequest req) {
        return categoryService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
