import Link from "next/link";

interface PostCardProps {
  slug: string;
  title: string;
  excerpt: string;
  date: string;
  readTime?: string;
}

export default function PostCard({
  slug,
  title,
  excerpt,
  date,
  readTime = "읽기 1분",
}: PostCardProps) {
  return (
    <article className="rounded-xl border border-border bg-bg-card p-5 transition-all hover:shadow-md">
      <Link href={`/posts/${slug}`} className="block">
        <h3 className="mb-2 text-base font-bold text-text-primary leading-snug">
          {title}
        </h3>
        <div className="mb-2 flex items-center gap-2 text-xs text-text-muted">
          <time>{date}</time>
          <span>·</span>
          <span>{readTime}</span>
        </div>
        <p className="line-clamp-2 text-sm leading-relaxed text-text-secondary">
          {excerpt}
        </p>
      </Link>
    </article>
  );
}
