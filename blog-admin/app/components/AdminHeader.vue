<template>
  <header class="sticky top-0 z-30 flex h-16 items-center justify-between border-b border-gray-200 bg-white px-6 dark:border-gray-700 dark:bg-gray-900">
    <div class="flex items-center gap-4">
      <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
        <slot name="title">대시보드</slot>
      </h2>
    </div>
    <div class="flex items-center gap-4">
      <div class="flex items-center gap-3">
        <div class="h-8 w-8 rounded-full bg-blue-500 flex items-center justify-center">
          <span class="text-sm font-medium text-white">A</span>
        </div>
        <span class="text-sm font-medium text-gray-700 dark:text-gray-300">관리자</span>
      </div>
    </div>
  </header>
</template>
