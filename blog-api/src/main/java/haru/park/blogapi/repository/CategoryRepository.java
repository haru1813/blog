package haru.park.blogapi.repository;

import haru.park.blogapi.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByParentIsNullOrderByNameAsc();
    Optional<Category> findBySlug(String slug);
    long count();
}
