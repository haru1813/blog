"use client";

import Link from "next/link";
import { useState, useEffect } from "react";
import type { CategoryResponse } from "@/lib/api";

const API_URL = process.env.NEXT_PUBLIC_API_URL || "http://localhost:8080";

export default function Sidebar() {
  const [categories, setCategories] = useState<CategoryResponse[]>([]);
  const [expandedGroups, setExpandedGroups] = useState<string[]>([]);
  const [totalPosts, setTotalPosts] = useState(0);
  const [logo, setLogo] = useState<string>("");

  useEffect(() => {
    fetch(`${API_URL}/api/categories`)
      .then((res) => res.ok ? res.json() : [])
      .then((data: CategoryResponse[]) => {
        setCategories(data);
        setExpandedGroups(data.map((c) => c.slug));
        setTotalPosts(data.reduce((sum, c) => sum + c.postCount, 0));
      })
      .catch(() => {});
    fetch(`${API_URL}/api/settings`)
      .then((res) => res.ok ? res.json() : {})
      .then((data: Record<string, string>) => {
        if (data.logo) setLogo(data.logo);
      })
      .catch(() => {});
  }, []);

  const toggleGroup = (slug: string) => {
    setExpandedGroups((prev) =>
      prev.includes(slug) ? prev.filter((s) => s !== slug) : [...prev, slug]
    );
  };

  return (
    <aside className="w-[240px] shrink-0">
      <div className="sticky top-[60px] rounded-2xl border border-border bg-bg-sidebar p-6">
        {/* Profile */}
        <div className="mb-6 flex flex-col items-center">
          <div className="mb-3 h-[120px] w-[120px] overflow-hidden rounded-2xl bg-accent-light">
            {logo ? (
              <img
                src={`${API_URL}/api/settings/uploads/${logo}`}
                alt="블로그 로고"
                className="h-full w-full object-cover"
              />
            ) : (
              <div className="flex h-full w-full items-center justify-center text-4xl text-accent">
                👤
              </div>
            )}
          </div>
          <h2 className="text-sm font-semibold text-text-primary">하루 블로그</h2>
        </div>

        {/* Category Header */}
        <div className="mb-3">
          <h3 className="text-xs font-semibold text-text-secondary">카테고리</h3>
        </div>

        {/* All Posts Button */}
        <Link
          href="/"
          className="mb-3 flex items-center justify-between rounded-lg bg-accent-light px-3 py-2 text-sm font-medium text-accent transition-colors hover:bg-accent hover:text-white"
        >
          <span>전체 보기</span>
          <span className="text-xs">({totalPosts})</span>
        </Link>

        {/* Category Tree */}
        <nav className="max-h-[calc(100vh-420px)] space-y-1 overflow-y-auto pr-1">
          {categories.map((parent) => (
            <div key={parent.slug}>
              <div className="flex items-center">
                {parent.children.length > 0 ? (
                  <button
                    onClick={() => toggleGroup(parent.slug)}
                    className="flex w-full items-center justify-between rounded-lg px-3 py-1.5 text-sm font-semibold text-text-primary transition-colors hover:bg-border-light"
                  >
                    <span className="flex items-center gap-1.5">
                      <svg
                        className={`h-3 w-3 text-text-muted transition-transform ${
                          expandedGroups.includes(parent.slug) ? "rotate-90" : ""
                        }`}
                        fill="none" stroke="currentColor" viewBox="0 0 24 24"
                      >
                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 5l7 7-7 7" />
                      </svg>
                      {parent.name}
                    </span>
                    <span className="text-xs text-text-muted">({parent.postCount})</span>
                  </button>
                ) : (
                  <Link
                    href={`/category/${parent.slug}`}
                    className="flex w-full items-center justify-between rounded-lg px-3 py-1.5 text-sm font-semibold text-text-primary transition-colors hover:bg-border-light"
                  >
                    <span>{parent.name}</span>
                    <span className="text-xs text-text-muted">({parent.postCount})</span>
                  </Link>
                )}
              </div>
              {parent.children.length > 0 && expandedGroups.includes(parent.slug) && (
                <ul className="ml-2 space-y-0.5">
                  {parent.children.map((child) => (
                    <li key={child.slug}>
                      <Link
                        href={`/category/${child.slug}`}
                        className="flex items-center justify-between rounded-lg px-3 py-1 text-sm text-text-secondary transition-colors hover:bg-border-light hover:text-text-primary"
                      >
                        <span className="flex items-center gap-2">
                          <span className="h-1.5 w-1.5 rounded-full bg-accent" />
                          {child.name}
                        </span>
                        <span className="text-xs text-text-muted">({child.postCount})</span>
                      </Link>
                    </li>
                  ))}
                </ul>
              )}
            </div>
          ))}
        </nav>
      </div>
    </aside>
  );
}
