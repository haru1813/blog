"use client";

import { useEffect, useRef } from "react";
import ReactMarkdown from "react-markdown";
import remarkGfm from "remark-gfm";
import rehypeHighlight from "rehype-highlight";

export default function MarkdownRenderer({ content }: { content: string }) {
  const containerRef = useRef<HTMLDivElement>(null);

  useEffect(() => {
    // Render mermaid diagrams
    const renderMermaid = async () => {
      const el = containerRef.current;
      if (!el) return;

      const mermaidBlocks = el.querySelectorAll("code.language-mermaid");
      if (mermaidBlocks.length === 0) return;

      const mermaid = (await import("mermaid")).default;
      mermaid.initialize({
        startOnLoad: false,
        theme: "default",
        securityLevel: "loose",
      });

      mermaidBlocks.forEach(async (block, i) => {
        const pre = block.parentElement;
        if (!pre) return;
        const code = block.textContent || "";
        try {
          const { svg } = await mermaid.render(`mermaid-${i}`, code);
          const wrapper = document.createElement("div");
          wrapper.className = "mermaid-diagram";
          wrapper.innerHTML = svg;
          pre.replaceWith(wrapper);
        } catch {
          // keep original code block on error
        }
      });
    };

    renderMermaid();
  }, [content]);

  return (
    <div ref={containerRef} className="markdown-body">
      <ReactMarkdown remarkPlugins={[remarkGfm]} rehypePlugins={[rehypeHighlight]}>
        {content}
      </ReactMarkdown>
    </div>
  );
}
