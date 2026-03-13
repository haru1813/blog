import Link from "next/link";
import { getPostBySlug } from "@/lib/api";
import { notFound } from "next/navigation";
import MarkdownRenderer from "@/components/MarkdownRenderer";

interface PostDetailProps {
  params: Promise<{ slug: string }>;
}

export default async function PostDetail({ params }: PostDetailProps) {
  const { slug } = await params;
  const post = await getPostBySlug(slug);

  if (!post) notFound();

  const formatDate = (dateStr: string) => {
    const d = new Date(dateStr);
    return `${d.getFullYear()}. ${String(d.getMonth() + 1).padStart(2, "0")}. ${String(d.getDate()).padStart(2, "0")}.`;
  };

  return (
    <div>
      <nav className="mb-4 flex items-center gap-2 text-xs text-text-muted">
        <Link href="/" className="transition-colors hover:text-text-primary">홈</Link>
        <span>&gt;</span>
        {post.categorySlug ? (
          <Link href={`/category/${post.categorySlug}`} className="transition-colors hover:text-text-primary">
            {post.categoryName}
          </Link>
        ) : (
          <Link href="/posts" className="transition-colors hover:text-text-primary">포스트</Link>
        )}
        <span>&gt;</span>
        <span className="text-text-primary">{post.title}</span>
      </nav>

      <article className="rounded-xl border border-border bg-bg-card p-8">
        <header className="mb-8 border-b border-border pb-6">
          <h1 className="mb-3 text-2xl font-bold leading-tight text-text-primary">
            {post.title}
          </h1>
          <div className="mb-3 flex items-center gap-3 text-sm text-text-muted">
            <time>{formatDate(post.createdAt)}</time>
            <span>·</span>
            <span>조회 {post.views}</span>
            {post.categoryName && (
              <>
                <span>·</span>
                <span className="rounded-full bg-tag-bg px-2 py-0.5 text-xs text-tag-text">{post.categoryName}</span>
              </>
            )}
          </div>
          {post.tags.length > 0 && (
            <div className="flex flex-wrap gap-1.5">
              {post.tags.map((tag) => (
                <span key={tag} className="rounded-full bg-accent-light px-2.5 py-0.5 text-xs text-accent">
                  #{tag}
                </span>
              ))}
            </div>
          )}
        </header>

        <div className="post-content">
          {post.content ? (
            <MarkdownRenderer content={post.content} />
          ) : (
            <p className="text-text-secondary">{post.excerpt}</p>
          )}
        </div>

        <div className="mt-8 flex items-center justify-between border-t border-border pt-6">
          <Link href="/" className="text-sm font-medium text-accent transition-colors hover:underline">
            &larr; 목록으로 돌아가기
          </Link>
        </div>
      </article>
    </div>
  );
}
