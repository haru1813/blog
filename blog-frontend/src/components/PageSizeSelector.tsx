"use client";

import { useRouter, usePathname, useSearchParams } from "next/navigation";

interface PageSizeSelectorProps {
  currentSize: number;
  totalElements: number;
}

export default function PageSizeSelector({ currentSize, totalElements }: PageSizeSelectorProps) {
  const router = useRouter();
  const pathname = usePathname();
  const searchParams = useSearchParams();

  const handleChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    const params = new URLSearchParams(searchParams.toString());
    params.set("size", e.target.value);
    params.set("page", "0");
    router.push(`${pathname}?${params.toString()}`);
  };

  return (
    <div className="flex items-center gap-3 text-sm text-text-secondary">
      <span>전체 {totalElements}건</span>
      <select
        value={currentSize}
        onChange={handleChange}
        className="rounded-lg border border-border bg-bg-card px-2 py-1 text-sm text-text-primary"
      >
        <option value="5">5개씩</option>
        <option value="10">10개씩</option>
        <option value="20">20개씩</option>
        <option value="50">50개씩</option>
      </select>
    </div>
  );
}
