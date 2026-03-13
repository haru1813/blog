import PostCard from "@/components/PostCard";
import Pagination from "@/components/Pagination";
import PageSizeSelector from "@/components/PageSizeSelector";
import { getPostsByCategory } from "@/lib/api";

interface CategoryPageProps {
  params: Promise<{ slug: string }>;
  searchParams: Promise<{ page?: string; size?: string }>;
}

export default async function CategoryPage({ params, searchParams }: CategoryPageProps) {
  const { slug } = await params;
  const sp = await searchParams;
  const page = parseInt(sp.page || "0");
  const size = parseInt(sp.size || "5");
  const data = await getPostsByCategory(slug, page, size);

  const formatDate = (dateStr: string) => {
    const d = new Date(dateStr);
    return `${d.getFullYear()}. ${String(d.getMonth() + 1).padStart(2, "0")}. ${String(d.getDate()).padStart(2, "0")}.`;
  };

  return (
    <div>
      <div className="mb-2 text-xs text-text-muted">홈</div>
      <div className="mb-6 flex items-end justify-between">
        <div>
          <h1 className="mb-1 text-2xl font-bold text-text-primary">{slug} 카테고리</h1>
          <p className="text-sm text-text-secondary">선택한 카테고리의 글 목록입니다.</p>
        </div>
        <PageSizeSelector currentSize={size} totalElements={data.totalElements} />
      </div>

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

      {data.content.length === 0 && (
        <div className="rounded-xl border border-border bg-bg-card p-12 text-center">
          <p className="text-text-muted">이 카테고리에 포스트가 없습니다.</p>
        </div>
      )}

      <Pagination currentPage={data.page} totalPages={data.totalPages} basePath={`/category/${slug}`} extraParams={`size=${size}`} />
    </div>
  );
}
