<template>
  <div class="rounded-xl border border-gray-200 bg-white p-6 dark:border-gray-700 dark:bg-gray-800">
    <div class="flex items-center justify-between">
      <div>
        <p class="text-sm font-medium text-gray-500 dark:text-gray-400">{{ label }}</p>
        <p class="mt-1 text-2xl font-bold text-gray-900 dark:text-white">{{ value }}</p>
      </div>
      <div
        class="flex h-12 w-12 items-center justify-center rounded-lg"
        :class="colorClass"
      >
        <slot name="icon" />
      </div>
    </div>
    <div class="mt-3 flex items-center gap-1">
      <span class="text-sm font-medium" :class="changePositive ? 'text-green-600' : 'text-red-500'">
        {{ changePositive ? '+' : '' }}{{ change }}%
      </span>
      <span class="text-sm text-gray-500 dark:text-gray-400">지난 달 대비</span>
    </div>
  </div>
</template>

<script setup lang="ts">
defineProps<{
  label: string;
  value: string | number;
  change: number;
  changePositive: boolean;
  colorClass: string;
}>();
</script>
