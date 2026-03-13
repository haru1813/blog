const API_URL = process.env.NEXT_PUBLIC_API_URL || "http://localhost:8080";

export interface CategoryResponse {
  id: number;
  name: string;
  slug: string;
  color: string;
  parentId: number | null;
  postCount: number;
  children: CategoryResponse[];
}

export interface PostListItem {
  id: number;
  title: string;
  slug: string;
  excerpt: string;
  status: string;
  categoryName: string;
  categorySlug: string;
  categoryId: number;
  views: number;
  publishedAt: string;
  createdAt: string;
  tags: string[];
}

export interface PostDetail {
  id: number;
  title: string;
  slug: string;
  excerpt: string;
  content: string;
  status: string;
  categoryName: string;
  categorySlug: string;
  categoryId: number;
  views: number;
  publishedAt: string;
  createdAt: string;
  updatedAt: string;
  tags: string[];
}

export interface PageResponse<T> {
  content: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
}

export async function getCategories(): Promise<CategoryResponse[]> {
  const res = await fetch(`${API_URL}/api/categories`, { next: { revalidate: 60 } });
  if (!res.ok) return [];
  return res.json();
}

export async function getPosts(page = 0, size = 10): Promise<PageResponse<PostListItem>> {
  const res = await fetch(`${API_URL}/api/posts?page=${page}&size=${size}`, { next: { revalidate: 30 } });
  if (!res.ok) return { content: [], page: 0, size, totalElements: 0, totalPages: 0 };
  return res.json();
}

export async function getPostsByCategory(slug: string, page = 0, size = 10): Promise<PageResponse<PostListItem>> {
  const res = await fetch(`${API_URL}/api/posts/category/${slug}?page=${page}&size=${size}`, { next: { revalidate: 30 } });
  if (!res.ok) return { content: [], page: 0, size, totalElements: 0, totalPages: 0 };
  return res.json();
}

export async function getPostBySlug(slug: string): Promise<PostDetail | null> {
  const res = await fetch(`${API_URL}/api/posts/slug/${slug}`, { cache: "no-store" });
  if (!res.ok) return null;
  return res.json();
}
