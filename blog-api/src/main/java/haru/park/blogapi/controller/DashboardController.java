package haru.park.blogapi.controller;

import haru.park.blogapi.dto.DashboardDto;
import haru.park.blogapi.entity.Post;
import haru.park.blogapi.repository.CategoryRepository;
import haru.park.blogapi.repository.PostRepository;
import haru.park.blogapi.repository.TagRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    public DashboardController(PostRepository postRepository, CategoryRepository categoryRepository, TagRepository tagRepository) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
    }

    @GetMapping("/stats")
    public DashboardDto.Stats getStats() {
        return new DashboardDto.Stats(
                postRepository.count(),
                postRepository.countByStatus(Post.Status.PUBLISHED),
                postRepository.countByStatus(Post.Status.DRAFT),
                postRepository.sumViews(),
                categoryRepository.count(),
                tagRepository.count()
        );
    }
}
