package haru.park.blogapi.service;

import haru.park.blogapi.dto.PostDto;
import haru.park.blogapi.entity.Category;
import haru.park.blogapi.entity.Post;
import haru.park.blogapi.entity.Tag;
import haru.park.blogapi.repository.CategoryRepository;
import haru.park.blogapi.repository.PostRepository;
import haru.park.blogapi.repository.TagRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    public PostService(PostRepository postRepository, CategoryRepository categoryRepository, TagRepository tagRepository) {
        this.postRepository = postRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
    }

    public PostDto.PageResponse<PostDto.ListResponse> list(int page, int size) {
        Page<Post> result = postRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size));
        return toPageResponse(result);
    }

    public PostDto.PageResponse<PostDto.ListResponse> listPublished(int page, int size) {
        Page<Post> result = postRepository.findByStatusOrderByCreatedAtDesc(Post.Status.PUBLISHED, PageRequest.of(page, size));
        return toPageResponse(result);
    }

    public PostDto.PageResponse<PostDto.ListResponse> listByCategory(String slug, int page, int size) {
        Category cat = categoryRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Category not found: " + slug));
        Page<Post> result;
        if (cat.getParent() == null && !cat.getChildren().isEmpty()) {
            result = postRepository.findByParentCategoryId(cat.getId(), PageRequest.of(page, size));
        } else {
            result = postRepository.findByCategoryIdOrderByCreatedAtDesc(cat.getId(), PageRequest.of(page, size));
        }
        return toPageResponse(result);
    }

    public PostDto.DetailResponse getBySlug(String slug) {
        Post post = postRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Post not found: " + slug));
        return toDetail(post);
    }

    public PostDto.DetailResponse getById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found: " + id));
        return toDetail(post);
    }

    @Transactional
    public PostDto.DetailResponse create(PostDto.CreateRequest req) {
        Post post = new Post();
        post.setTitle(req.title());
        post.setSlug(req.slug() != null && !req.slug().isBlank() ? req.slug() : generateSlug(req.title()));
        post.setExcerpt(req.excerpt());
        post.setContent(req.content());
        post.setStatus(Post.Status.valueOf(req.status()));
        if (req.categoryId() != null) {
            post.setCategory(categoryRepository.findById(req.categoryId()).orElse(null));
        }
        if (req.tags() != null) {
            post.setTags(resolveTags(req.tags()));
        }
        if (post.getStatus() == Post.Status.PUBLISHED) {
            post.setPublishedAt(LocalDateTime.now());
        }
        return toDetail(postRepository.save(post));
    }

    @Transactional
    public PostDto.DetailResponse update(Long id, PostDto.UpdateRequest req) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found: " + id));
        if (req.title() != null) post.setTitle(req.title());
        if (req.slug() != null) post.setSlug(req.slug());
        if (req.excerpt() != null) post.setExcerpt(req.excerpt());
        if (req.content() != null) post.setContent(req.content());
        if (req.status() != null) {
            Post.Status newStatus = Post.Status.valueOf(req.status());
            if (newStatus == Post.Status.PUBLISHED && post.getPublishedAt() == null) {
                post.setPublishedAt(LocalDateTime.now());
            }
            post.setStatus(newStatus);
        }
        if (req.categoryId() != null) {
            post.setCategory(categoryRepository.findById(req.categoryId()).orElse(null));
        }
        if (req.tags() != null) {
            post.setTags(resolveTags(req.tags()));
        }
        return toDetail(postRepository.save(post));
    }

    @Transactional
    public void delete(Long id) {
        postRepository.deleteById(id);
    }

    @Transactional
    public void incrementViews(String slug) {
        Post post = postRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Post not found: " + slug));
        post.setViews(post.getViews() + 1);
        postRepository.save(post);
    }

    private String generateSlug(String title) {
        String slug = title.toLowerCase()
                .replaceAll("[^a-z0-9가-힣\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
        if (slug.isBlank()) {
            slug = "post";
        }
        String base = slug;
        int count = 1;
        while (postRepository.findBySlug(slug).isPresent()) {
            slug = base + "-" + count++;
        }
        return slug;
    }

    private Set<Tag> resolveTags(List<String> tagNames) {
        Set<Tag> tags = new HashSet<>();
        for (String name : tagNames) {
            Tag tag = tagRepository.findByName(name).orElseGet(() -> {
                Tag t = new Tag();
                t.setName(name);
                return tagRepository.save(t);
            });
            tags.add(tag);
        }
        return tags;
    }

    private PostDto.PageResponse<PostDto.ListResponse> toPageResponse(Page<Post> page) {
        List<PostDto.ListResponse> content = page.getContent().stream().map(this::toList).toList();
        return new PostDto.PageResponse<>(content, page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    private PostDto.ListResponse toList(Post p) {
        return new PostDto.ListResponse(
                p.getId(), p.getTitle(), p.getSlug(), p.getExcerpt(),
                p.getStatus().name(),
                p.getCategory() != null ? p.getCategory().getName() : null,
                p.getCategory() != null ? p.getCategory().getSlug() : null,
                p.getCategory() != null ? p.getCategory().getId() : null,
                p.getViews(),
                p.getPublishedAt(), p.getCreatedAt(),
                p.getTags().stream().map(Tag::getName).toList()
        );
    }

    private PostDto.DetailResponse toDetail(Post p) {
        return new PostDto.DetailResponse(
                p.getId(), p.getTitle(), p.getSlug(), p.getExcerpt(), p.getContent(),
                p.getStatus().name(),
                p.getCategory() != null ? p.getCategory().getName() : null,
                p.getCategory() != null ? p.getCategory().getSlug() : null,
                p.getCategory() != null ? p.getCategory().getId() : null,
                p.getViews(),
                p.getPublishedAt(), p.getCreatedAt(), p.getUpdatedAt(),
                p.getTags().stream().map(Tag::getName).toList()
        );
    }
}
