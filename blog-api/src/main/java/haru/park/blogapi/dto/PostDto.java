package haru.park.blogapi.dto;

import java.time.LocalDateTime;
import java.util.List;

public class PostDto {

    public record ListResponse(
        Long id,
        String title,
        String slug,
        String excerpt,
        String status,
        String categoryName,
        String categorySlug,
        Long categoryId,
        int views,
        LocalDateTime publishedAt,
        LocalDateTime createdAt,
        List<String> tags
    ) {}

    public record DetailResponse(
        Long id,
        String title,
        String slug,
        String excerpt,
        String content,
        String status,
        String categoryName,
        String categorySlug,
        Long categoryId,
        int views,
        LocalDateTime publishedAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<String> tags
    ) {}

    public record CreateRequest(
        String title,
        String slug,
        String excerpt,
        String content,
        String status,
        Long categoryId,
        List<String> tags
    ) {}

    public record UpdateRequest(
        String title,
        String slug,
        String excerpt,
        String content,
        String status,
        Long categoryId,
        List<String> tags
    ) {}

    public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages
    ) {}
}
