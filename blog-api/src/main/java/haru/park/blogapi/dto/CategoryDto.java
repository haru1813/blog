package haru.park.blogapi.dto;

import java.util.List;

public class CategoryDto {

    public record Response(
        Long id,
        String name,
        String slug,
        String color,
        Long parentId,
        int postCount,
        List<Response> children
    ) {}

    public record CreateRequest(
        String name,
        String slug,
        String color,
        Long parentId
    ) {}

    public record UpdateRequest(
        String name,
        String slug,
        String color,
        Long parentId
    ) {}
}
