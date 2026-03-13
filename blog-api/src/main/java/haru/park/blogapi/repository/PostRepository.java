package haru.park.blogapi.repository;

import haru.park.blogapi.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {
    Optional<Post> findBySlug(String slug);

    Page<Post> findByStatusOrderByCreatedAtDesc(Post.Status status, Pageable pageable);

    Page<Post> findAllByOrderByCreatedAtDesc(Pageable pageable);

    Page<Post> findByCategoryIdOrderByCreatedAtDesc(Long categoryId, Pageable pageable);

    @Query("SELECT p FROM Post p WHERE p.category.id = ?1 OR p.category.parent.id = ?1 ORDER BY p.createdAt DESC")
    Page<Post> findByParentCategoryId(Long parentCategoryId, Pageable pageable);

    long countByStatus(Post.Status status);

    @Query("SELECT COALESCE(SUM(p.views), 0) FROM Post p")
    long sumViews();
}
