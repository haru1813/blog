import PostCard from "@/components/PostCard";
import Pagination from "@/components/Pagination";
import { getPosts } from "@/lib/api";

interface PostsPageProps {
  searchParams: Promise<{ page?: string }>;
}

export default async function PostsPage({ searchParams }: PostsPageProps) {
  const params = await searchParams;
  const page = parseInt(params.page || "0");
  const data = await getPosts(page, 10);

  const formatDate = (dateStr: string) => {
    const d = new Date(dateStr);
    return `${d.getFullYear()}. ${String(d.getMonth() + 1).padStart(2, "0")}. ${String(d.getDate()).padStart(2, "0")}.`;
  };

  return (
    <div>
      <div className="mb-2 text-xs text-text-muted">홈</div>
      <h1 className="mb-1 text-2xl font-bold text-text-primary">모든 포스트</h1>
      <p className="mb-6 text-sm text-text-secondary">전체 포스트 목록입니다.</p>

      <div className="space-y-4">
        {data.content.map((post) => (
          <PostCard
            key={post.slug}
            slug={post.slug}
            title={post.title}
            excerpt={post.excerpt || ""}
            date={formatDate(post.createdAt)}
          />
        ))}
      </div>

      <Pagination currentPage={data.page} totalPages={data.totalPages} basePath="/posts" />
    </div>
  );
}
