package haru.park.blogapi.dto;

public class DashboardDto {

    public record Stats(
        long totalPosts,
        long publishedPosts,
        long draftPosts,
        long totalViews,
        long totalCategories,
        long totalTags
    ) {}
}
