<template>
  <div>
    <AdminHeader>
      <template #title>대시보드</template>
    </AdminHeader>

    <div class="p-6">
      <!-- Stats Cards -->
      <div class="mb-8 grid gap-4 sm:grid-cols-2 lg:grid-cols-4">
        <StatsCard
          label="전체 포스트"
          :value="stats.totalPosts"
          :change="12"
          :change-positive="true"
          color-class="bg-blue-100 dark:bg-blue-900/30"
        >
          <template #icon>
            <svg class="h-6 w-6 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
            </svg>
          </template>
        </StatsCard>

        <StatsCard
          label="총 조회수"
          :value="stats.totalViews.toLocaleString()"
          :change="8"
          :change-positive="true"
          color-class="bg-green-100 dark:bg-green-900/30"
        >
          <template #icon>
            <svg class="h-6 w-6 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z" />
            </svg>
          </template>
        </StatsCard>

        <StatsCard
          label="임시저장"
          :value="stats.draftPosts"
          :change="0"
          :change-positive="true"
          color-class="bg-purple-100 dark:bg-purple-900/30"
        >
          <template #icon>
            <svg class="h-6 w-6 text-purple-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5m-1.414-9.414a2 2 0 112.828 2.828L11.828 15H9v-2.828l8.586-8.586z" />
            </svg>
          </template>
        </StatsCard>

        <StatsCard
          label="카테고리"
          :value="stats.totalCategories"
          :change="2"
          :change-positive="true"
          color-class="bg-orange-100 dark:bg-orange-900/30"
        >
          <template #icon>
            <svg class="h-6 w-6 text-orange-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A2 2 0 013 12V7a4 4 0 014-4z" />
            </svg>
          </template>
        </StatsCard>
      </div>

      <!-- Recent Posts Table -->
      <div class="rounded-xl border border-gray-200 bg-white dark:border-gray-700 dark:bg-gray-800">
        <div class="flex items-center justify-between border-b border-gray-200 px-6 py-4 dark:border-gray-700">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white">최근 포스트</h3>
          <NuxtLink to="/posts" class="text-sm font-medium text-blue-600 hover:text-blue-700 dark:text-blue-400">
            전체 보기 →
          </NuxtLink>
        </div>
        <div class="overflow-x-auto">
          <table class="w-full">
            <thead>
              <tr class="border-b border-gray-200 dark:border-gray-700">
                <th class="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500 dark:text-gray-400">제목</th>
                <th class="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500 dark:text-gray-400">카테고리</th>
                <th class="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500 dark:text-gray-400">상태</th>
                <th class="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500 dark:text-gray-400">작성일</th>
                <th class="px-6 py-3 text-left text-xs font-medium uppercase tracking-wider text-gray-500 dark:text-gray-400">조회수</th>
              </tr>
            </thead>
            <tbody class="divide-y divide-gray-200 dark:divide-gray-700">
              <tr v-for="post in recentPosts" :key="post.id" class="hover:bg-gray-50 dark:hover:bg-gray-700/50">
                <td class="whitespace-nowrap px-6 py-4 text-sm font-medium text-gray-900 dark:text-white">
                  {{ post.title }}
                </td>
                <td class="whitespace-nowrap px-6 py-4">
                  <span class="rounded-full bg-blue-100 px-2.5 py-0.5 text-xs font-medium text-blue-800 dark:bg-blue-900/30 dark:text-blue-400">
                    {{ post.categoryName || '-' }}
                  </span>
                </td>
                <td class="whitespace-nowrap px-6 py-4">
                  <span
                    class="rounded-full px-2.5 py-0.5 text-xs font-medium"
                    :class="post.status === 'PUBLISHED' ? 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400' : 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-400'"
                  >
                    {{ post.status === 'PUBLISHED' ? '발행' : '임시저장' }}
                  </span>
                </td>
                <td class="whitespace-nowrap px-6 py-4 text-sm text-gray-500 dark:text-gray-400">
                  {{ formatDate(post.createdAt) }}
                </td>
                <td class="whitespace-nowrap px-6 py-4 text-sm text-gray-500 dark:text-gray-400">
                  {{ post.views.toLocaleString() }}
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
const apiUrl = useApiUrl();

const { data: statsData } = useFetch<any>(`${apiUrl}/api/dashboard/stats`, { lazy: true });
const { data: postsData } = useFetch<any>(`${apiUrl}/api/posts/all?page=0&size=5`, { lazy: true });

const stats = computed(() => statsData.value || { totalPosts: 0, publishedPosts: 0, draftPosts: 0, totalViews: 0, totalCategories: 0, totalTags: 0 });
const recentPosts = computed(() => postsData.value?.content || []);

function formatDate(dateStr: string) {
  const d = new Date(dateStr);
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`;
}
</script>
