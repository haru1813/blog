import Link from "next/link";

interface PaginationProps {
  currentPage: number;
  totalPages: number;
  basePath: string;
  extraParams?: string;
}

export default function Pagination({
  currentPage,
  totalPages,
  basePath,
  extraParams,
}: PaginationProps) {
  if (totalPages <= 1) return null;

  const start = Math.max(0, currentPage - 2);
  const end = Math.min(totalPages, start + 5);
  const pages = Array.from({ length: end - start }, (_, i) => start + i);

  const buildHref = (page: number) => {
    const separator = basePath.includes("?") ? "&" : "?";
    const extra = extraParams ? `&${extraParams}` : "";
    return `${basePath}${separator}page=${page}${extra}`;
  };

  const baseStyle =
    "flex h-9 min-w-9 items-center justify-center rounded-lg px-2 text-sm font-medium transition-colors";
  const activeStyle = "bg-accent text-white";
  const inactiveStyle =
    "border border-border bg-bg-card text-text-secondary hover:border-accent hover:text-accent";
  const disabledStyle =
    "border border-border bg-bg-card text-text-muted cursor-default pointer-events-none opacity-50";

  return (
    <div className="mt-8 flex items-center justify-center gap-1">
      {currentPage > 0 ? (
        <Link href={buildHref(currentPage - 1)} className={`${baseStyle} ${inactiveStyle}`}>
          &lt;
        </Link>
      ) : (
        <span className={`${baseStyle} ${disabledStyle}`}>&lt;</span>
      )}

      {pages.map((page) => (
        <Link
          key={page}
          href={buildHref(page)}
          className={`${baseStyle} ${page === currentPage ? activeStyle : inactiveStyle}`}
        >
          {page + 1}
        </Link>
      ))}

      {currentPage < totalPages - 1 ? (
        <Link href={buildHref(currentPage + 1)} className={`${baseStyle} ${inactiveStyle}`}>
          &gt;
        </Link>
      ) : (
        <span className={`${baseStyle} ${disabledStyle}`}>&gt;</span>
      )}
    </div>
  );
}
