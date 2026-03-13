<template>
  <div>
    <AdminHeader>
      <template #title>사이트 설정</template>
    </AdminHeader>

    <div class="p-6">
      <div class="max-w-2xl space-y-6">
        <!-- Logo Setting -->
        <div class="rounded-xl border border-gray-200 bg-white p-6 dark:border-gray-700 dark:bg-gray-800">
          <h3 class="mb-4 text-lg font-semibold text-gray-900 dark:text-white">블로그 로고</h3>
          <p class="mb-4 text-sm text-gray-500 dark:text-gray-400">블로그 사이드바에 표시되는 프로필 이미지입니다.</p>

          <div class="flex items-start gap-6">
            <!-- Current Logo Preview -->
            <div class="shrink-0">
              <div class="h-[120px] w-[120px] overflow-hidden rounded-2xl border-2 border-dashed border-gray-300 bg-gray-50 dark:border-gray-600 dark:bg-gray-900">
                <img
                  v-if="currentLogo"
                  :src="`${apiUrl}/api/settings/uploads/${currentLogo}`"
                  alt="블로그 로고"
                  class="h-full w-full object-cover"
                />
                <div v-else class="flex h-full w-full items-center justify-center text-4xl text-gray-400">
                  👤
                </div>
              </div>
            </div>

            <!-- Upload Controls -->
            <div class="flex-1 space-y-3">
              <div>
                <label
                  class="inline-flex cursor-pointer items-center gap-2 rounded-lg bg-blue-600 px-4 py-2 text-sm font-medium text-white transition-colors hover:bg-blue-700"
                >
                  <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                  이미지 선택
                  <input
                    type="file"
                    accept="image/*"
                    class="hidden"
                    @change="handleFileSelect"
                  />
                </label>
              </div>

              <p class="text-xs text-gray-400 dark:text-gray-500">
                권장 크기: 120x120px / 최대 5MB / JPG, PNG, GIF, WebP
              </p>

              <button
                v-if="currentLogo"
                @click="deleteLogo"
                class="inline-flex items-center gap-1 rounded-lg border border-red-300 px-3 py-1.5 text-sm text-red-600 transition-colors hover:bg-red-50 dark:border-red-800 dark:text-red-400 dark:hover:bg-red-900/20"
              >
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 7l-.867 12.142A2 2 0 0116.138 21H7.862a2 2 0 01-1.995-1.858L5 7m5 4v6m4-6v6m1-10V4a1 1 0 00-1-1h-4a1 1 0 00-1 1v3M4 7h16" />
                </svg>
                로고 삭제
              </button>

              <!-- Upload Progress -->
              <div v-if="uploading" class="flex items-center gap-2 text-sm text-blue-600 dark:text-blue-400">
                <svg class="h-4 w-4 animate-spin" fill="none" viewBox="0 0 24 24">
                  <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                  <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z"></path>
                </svg>
                업로드 중...
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue';

const apiUrl = useApiUrl();
const currentLogo = ref('');
const uploading = ref(false);

const { data: settingsData } = useFetch<Record<string, string>>(`${apiUrl}/api/settings`, { lazy: true });
watch(settingsData, (val) => {
  if (val?.logo) currentLogo.value = val.logo;
});

async function handleFileSelect(event: Event) {
  const input = event.target as HTMLInputElement;
  const file = input.files?.[0];
  if (!file) return;

  if (file.size > 5 * 1024 * 1024) {
    alert('파일 크기는 5MB 이하여야 합니다.');
    return;
  }

  uploading.value = true;
  try {
    const formData = new FormData();
    formData.append('file', file);
    const result = await $fetch<{ logo: string }>(`${apiUrl}/api/settings/logo`, {
      method: 'POST',
      body: formData,
    });
    currentLogo.value = result.logo;
  } catch (e: any) {
    alert('업로드 실패: ' + (e.message || e));
  } finally {
    uploading.value = false;
    input.value = '';
  }
}

async function deleteLogo() {
  if (!confirm('로고를 삭제하시겠습니까?')) return;
  try {
    await $fetch(`${apiUrl}/api/settings/logo`, { method: 'DELETE' });
    currentLogo.value = '';
  } catch (e: any) {
    alert('삭제 실패: ' + (e.message || e));
  }
}
</script>
