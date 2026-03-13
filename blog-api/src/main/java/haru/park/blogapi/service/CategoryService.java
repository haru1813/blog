package haru.park.blogapi.service;

import haru.park.blogapi.dto.CategoryDto;
import haru.park.blogapi.entity.Category;
import haru.park.blogapi.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryDto.Response> getTree() {
        return categoryRepository.findByParentIsNullOrderByNameAsc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CategoryDto.Response getById(Long id) {
        Category cat = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found: " + id));
        return toResponse(cat);
    }

    @Transactional
    public CategoryDto.Response create(CategoryDto.CreateRequest req) {
        Category cat = new Category();
        cat.setName(req.name());
        cat.setSlug(req.slug());
        cat.setColor(req.color());
        if (req.parentId() != null) {
            Category parent = categoryRepository.findById(req.parentId())
                    .orElseThrow(() -> new RuntimeException("Parent not found: " + req.parentId()));
            cat.setParent(parent);
        }
        return toResponse(categoryRepository.save(cat));
    }

    @Transactional
    public CategoryDto.Response update(Long id, CategoryDto.UpdateRequest req) {
        Category cat = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found: " + id));
        if (req.name() != null) cat.setName(req.name());
        if (req.slug() != null) cat.setSlug(req.slug());
        if (req.color() != null) cat.setColor(req.color());
        if (req.parentId() != null) {
            Category parent = categoryRepository.findById(req.parentId())
                    .orElseThrow(() -> new RuntimeException("Parent not found: " + req.parentId()));
            cat.setParent(parent);
        }
        return toResponse(categoryRepository.save(cat));
    }

    @Transactional
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

    private CategoryDto.Response toResponse(Category cat) {
        int postCount = cat.getPosts().size();
        List<CategoryDto.Response> children = cat.getChildren().stream()
                .map(this::toResponse)
                .toList();
        int totalCount = postCount + children.stream().mapToInt(CategoryDto.Response::postCount).sum();
        return new CategoryDto.Response(
                cat.getId(),
                cat.getName(),
                cat.getSlug(),
                cat.getColor(),
                cat.getParent() != null ? cat.getParent().getId() : null,
                totalCount,
                children
        );
    }
}
