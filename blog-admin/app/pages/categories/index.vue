<template>
  <div>
    <AdminHeader>
      <template #title>카테고리 관리</template>
    </AdminHeader>

    <div class="p-6">
      <!-- Add Category -->
      <div class="mb-6 rounded-xl border border-gray-200 bg-white p-5 dark:border-gray-700 dark:bg-gray-800">
        <h3 class="mb-4 text-sm font-semibold text-gray-900 dark:text-white">새 카테고리 추가</h3>
        <div class="flex flex-wrap gap-3">
          <select v-model="newCategory.parentId" class="rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm text-gray-900 dark:border-gray-600 dark:bg-gray-700 dark:text-white">
            <option :value="null">부모 카테고리 (없으면 최상위)</option>
            <option v-for="parent in categoryTree" :key="parent.id" :value="parent.id">
              {{ parent.name }}
            </option>
          </select>
          <input
            v-model="newCategory.name"
            type="text"
            placeholder="카테고리 이름"
            class="flex-1 rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm text-gray-900 focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500 dark:border-gray-600 dark:bg-gray-700 dark:text-white"
          />
          <input
            v-model="newCategory.slug"
            type="text"
            placeholder="슬러그 (영문)"
            class="min-w-[180px] rounded-lg border border-gray-300 bg-white px-4 py-2 text-sm text-gray-900 focus:border-blue-500 focus:outline-none focus:ring-1 focus:ring-blue-500 dark:border-gray-600 dark:bg-gray-700 dark:text-white"
          />
          <button @click="addCategory" class="rounded-lg bg-blue-600 px-6 py-2 text-sm font-medium text-white transition-colors hover:bg-blue-700">
            추가
          </button>
        </div>
      </div>

      <!-- Category Tree -->
      <div class="space-y-4">
        <div
          v-for="parent in categoryTree"
          :key="parent.id"
          class="rounded-xl border border-gray-200 bg-white dark:border-gray-700 dark:bg-gray-800"
        >
          <!-- Parent Category Row -->
          <div class="flex items-center justify-between border-b border-gray-100 px-6 py-4 dark:border-gray-700">
            <div class="flex items-center gap-3">
              <button
                class="flex h-6 w-6 items-center justify-center rounded text-gray-400 transition-colors hover:bg-gray-100 dark:hover:bg-gray-700"
                @click="toggleExpand(parent.id)"
              >
                <svg
                  class="h-4 w-4 transition-transform"
                  :class="{ 'rotate-90': expandedParents.includes(parent.id) }"
                  fill="none" stroke="currentColor" viewBox="0 0 24 24"
                >
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
                </svg>
              </button>
              <div class="flex items-center gap-2">
                <svg class="h-5 w-5 text-gray-500 dark:text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 7v10a2 2 0 002 2h14a2 2 0 002-2V9a2 2 0 00-2-2h-6l-2-2H5a2 2 0 00-2 2z" />
                </svg>
                <span class="text-sm font-semibold text-gray-900 dark:text-white">{{ parent.name }}</span>
                <span class="text-xs text-gray-400">({{ parent.slug }})</span>
              </div>
            </div>
            <div class="flex items-center gap-4">
              <span class="rounded-full bg-blue-50 px-2.5 py-0.5 text-xs font-medium text-blue-600 dark:bg-blue-900/30 dark:text-blue-400">
                {{ parent.children?.length || 0 }}개 하위
              </span>
              <div class="flex items-center gap-1">
                <button @click="deleteCategory(parent.id)" class="rounded p-1 text-gray-400 transition-colors hover:bg-gray-100 hover:text-red-600 dark:hover:bg-gray-700">
                  <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
                  </svg>
                </button>
              </div>
            </div>
          </div>

          <!-- Children Category Rows -->
          <div v-if="expandedParents.includes(parent.id) && parent.children?.length > 0">
            <div
              v-for="(child, index) in parent.children"
              :key="child.id"
              class="flex items-center justify-between px-6 py-3 hover:bg-gray-50 dark:hover:bg-gray-700/50"
              :class="{ 'border-b border-gray-100 dark:border-gray-700': index < parent.children.length - 1 }"
            >
              <div class="flex items-center gap-3 pl-9">
                <div class="flex items-center gap-2">
                  <div class="h-1.5 w-1.5 rounded-full bg-blue-500"></div>
                  <span class="text-sm text-gray-700 dark:text-gray-300">{{ child.name }}</span>
                  <span class="text-xs text-gray-400">({{ child.slug }})</span>
                </div>
              </div>
              <div class="flex items-center gap-4">
                <div class="flex items-center gap-1">
                  <button @click="deleteCategory(child.id)" class="rounded p-1 text-gray-400 transition-colors hover:bg-gray-100 hover:text-red-600 dark:hover:bg-gray-700">
                    <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
                    </svg>
                  </button>
                </div>
              </div>
            </div>
          </div>

          <!-- Empty Children -->
          <div v-if="expandedParents.includes(parent.id) && (!parent.children || parent.children.length === 0)" class="px-6 py-4 pl-[60px]">
            <p class="text-sm text-gray-400 dark:text-gray-500">하위 카테고리가 없습니다.</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';

const apiUrl = useApiUrl();

const expandedParents = ref<number[]>([]);

const newCategory = reactive({
  parentId: null as number | null,
  name: '',
  slug: '',
});

const { data: categoriesData, refresh } = useFetch<any[]>(`${apiUrl}/api/categories`, { lazy: true });
const categoryTree = computed(() => categoriesData.value || []);

// Auto-expand all parents on load
watch(categoryTree, (tree) => {
  if (tree.length > 0 && expandedParents.value.length === 0) {
    expandedParents.value = tree.map((c: any) => c.id);
  }
}, { immediate: true });

const toggleExpand = (id: number) => {
  const index = expandedParents.value.indexOf(id);
  if (index > -1) {
    expandedParents.value.splice(index, 1);
  } else {
    expandedParents.value.push(id);
  }
};

async function addCategory() {
  if (!newCategory.name.trim() || !newCategory.slug.trim()) {
    alert('이름과 슬러그를 입력하세요.');
    return;
  }
  try {
    await $fetch(`${apiUrl}/api/categories`, {
      method: 'POST',
      body: {
        name: newCategory.name,
        slug: newCategory.slug,
        parentId: newCategory.parentId,
      },
    });
    newCategory.name = '';
    newCategory.slug = '';
    newCategory.parentId = null;
    await refresh();
  } catch (e: any) {
    alert('추가 실패: ' + (e.message || e));
  }
}

async function deleteCategory(id: number) {
  if (!confirm('정말 삭제하시겠습니까?')) return;
  try {
    await $fetch(`${apiUrl}/api/categories/${id}`, { method: 'DELETE' });
    await refresh();
  } catch (e: any) {
    alert('삭제 실패: ' + (e.message || e));
  }
}
</script>
