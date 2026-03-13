export default function Footer() {
  return (
    <footer className="border-t border-border bg-bg-header py-8">
      <div className="px-6">
        <div className="flex flex-col items-center gap-2 text-center">
          <div className="flex items-center gap-2">
            <div className="flex h-7 w-7 items-center justify-center rounded-full bg-accent text-xs font-bold text-white">
              H
            </div>
            <span className="text-sm font-semibold text-text-primary">하루 블로그</span>
          </div>
          <p className="text-xs text-text-muted">공부 기록을 자극자극.</p>
          <p className="text-xs text-text-muted">
            &copy; 2026 하루 블로그 · Built with Next.js · GitHub Pages
          </p>
        </div>
      </div>
    </footer>
  );
}
