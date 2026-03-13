<template>
  <div>
    <AdminHeader>
      <template #title>{{ isEdit ? '포스트 수정' : '포스트 작성' }}</template>
    </AdminHeader>

    <div class="p-6">
      <div class="flex flex-col gap-6 lg:flex-row">
        <!-- Editor Area -->
        <div class="flex-1">
          <div class="rounded-xl border border-gray-200 bg-white p-6 dark:border-gray-700 dark:bg-gray-800">
            <input
              v-model="form.title"
              type="text"
              placeholder="포스트 제목을 입력하세요"
              class="mb-4 w-full border-0 bg-transparent text-2xl font-bold text-gray-900 placeholder-gray-400 focus:outline-none dark:text-white"
            />

            <!-- Tabs: 편집 / 미리보기 -->
            <div class="mb-2 flex border-b border-gray-200 dark:border-gray-700">
              <button
                @click="activeTab = 'edit'"
                :class="activeTab === 'edit' ? 'border-blue-500 text-blue-600' : 'border-transparent text-gray-500 hover:text-gray-700'"
                class="border-b-2 px-4 py-2 text-sm font-medium transition-colors"
              >편집</button>
              <button
                @click="activeTab = 'preview'"
                :class="activeTab === 'preview' ? 'border-blue-500 text-blue-600' : 'border-transparent text-gray-500 hover:text-gray-700'"
                class="border-b-2 px-4 py-2 text-sm font-medium transition-colors"
              >미리보기</button>
            </div>

            <!-- Toolbar -->
            <div v-show="activeTab === 'edit'" class="mb-3 flex flex-wrap gap-1 rounded-lg border border-gray-200 bg-gray-50 p-1 dark:border-gray-700 dark:bg-gray-900">
              <!-- Headings -->
              <button @click="insertText('# ', '')" title="제목 1" class="toolbar-btn font-bold">H1</button>
              <button @click="insertText('## ', '')" title="제목 2" class="toolbar-btn font-bold text-sm">H2</button>
              <button @click="insertText('### ', '')" title="제목 3" class="toolbar-btn font-bold text-xs">H3</button>
              <div class="mx-1 w-px bg-gray-300 dark:bg-gray-600"></div>
              <!-- Format -->
              <button @click="wrapText('**', '**')" title="굵게" class="toolbar-btn font-bold">B</button>
              <button @click="wrapText('*', '*')" title="기울임" class="toolbar-btn italic">I</button>
              <button @click="wrapText('~~', '~~')" title="취소선" class="toolbar-btn line-through">S</button>
              <div class="mx-1 w-px bg-gray-300 dark:bg-gray-600"></div>
              <!-- List -->
              <button @click="insertText('- ', '')" title="목록" class="toolbar-btn">
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16" /></svg>
              </button>
              <button @click="insertText('1. ', '')" title="번호 목록" class="toolbar-btn">
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 10h16M4 14h16M4 18h16" /></svg>
              </button>
              <button @click="insertText('> ', '')" title="인용" class="toolbar-btn">
                <svg class="h-4 w-4" viewBox="0 0 24 24" fill="currentColor"><path d="M4.583 17.321C3.553 16.227 3 15 3 13.011c0-3.5 2.457-6.637 6.03-8.188l.893 1.378c-3.335 1.804-3.987 4.145-4.247 5.621.537-.278 1.24-.375 1.929-.311 1.804.167 3.226 1.648 3.226 3.489a3.5 3.5 0 01-3.5 3.5c-1.073 0-2.099-.49-2.748-1.179zm10 0C13.553 16.227 13 15 13 13.011c0-3.5 2.457-6.637 6.03-8.188l.893 1.378c-3.335 1.804-3.987 4.145-4.247 5.621.537-.278 1.24-.375 1.929-.311 1.804.167 3.226 1.648 3.226 3.489a3.5 3.5 0 01-3.5 3.5c-1.073 0-2.099-.49-2.748-1.179z"/></svg>
              </button>
              <div class="mx-1 w-px bg-gray-300 dark:bg-gray-600"></div>
              <!-- Link / Image -->
              <button @click="insertLink" title="링크" class="toolbar-btn">
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.828 10.172a4 4 0 00-5.656 0l-4 4a4 4 0 105.656 5.656l1.102-1.101m-.758-4.899a4 4 0 005.656 0l4-4a4 4 0 00-5.656-5.656l-1.1 1.1" /></svg>
              </button>
              <button @click="insertImage" title="이미지" class="toolbar-btn">
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z" /></svg>
              </button>
              <div class="mx-1 w-px bg-gray-300 dark:bg-gray-600"></div>
              <!-- Code -->
              <button @click="wrapText('`', '`')" title="인라인 코드" class="toolbar-btn font-mono text-xs">&lt;/&gt;</button>
              <button @click="insertCodeBlock" title="코드 블록" class="toolbar-btn">
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 20l4-16m4 4l4 4-4 4M6 16l-4-4 4-4" /></svg>
              </button>
              <div class="mx-1 w-px bg-gray-300 dark:bg-gray-600"></div>
              <!-- Table -->
              <button @click="insertTable" title="테이블" class="toolbar-btn">
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 10h18M3 14h18M3 6h18M3 18h18M9 6v12M15 6v12" /></svg>
              </button>
              <!-- Mermaid -->
              <button @click="insertMermaid" title="Mermaid 다이어그램" class="toolbar-btn">
                <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 17V7m0 10a2 2 0 01-2 2H5a2 2 0 01-2-2V7a2 2 0 012-2h2a2 2 0 012 2m0 10a2 2 0 002 2h2a2 2 0 002-2M9 7a2 2 0 012-2h2a2 2 0 012 2m0 10V7m0 10a2 2 0 002 2h2a2 2 0 002-2V7a2 2 0 00-2-2h-2a2 2 0 00-2 2" /></svg>
              </button>
              <div class="mx-1 w-px bg-gray-300 dark:bg-gray-600"></div>
              <!-- Horizontal Rule -->
              <button @click="insertText('\n---\n', '')" title="구분선" class="toolbar-btn">―</button>
            </div>

            <!-- Editor -->
            <textarea
              v-show="activeTab === 'edit'"
              ref="editorRef"
              v-model="form.content"
              placeholder="마크다운으로 내용을 입력하세요...&#10;&#10;지원: **굵게**, *기울임*, ```코드블록```, 테이블, Mermaid 다이어그램"
              rows="24"
              class="w-full resize-none rounded-lg border border-gray-200 bg-gray-50 p-4 font-mono text-sm leading-relaxed text-gray-900 placeholder-gray-400 focus:border-blue-300 focus:outline-none focus:ring-2 focus:ring-blue-100 dark:border-gray-700 dark:bg-gray-900 dark:text-gray-100 dark:focus:border-blue-600 dark:focus:ring-blue-900"
              @keydown.tab.prevent="handleTab"
            ></textarea>

            <!-- Preview -->
            <div
              v-show="activeTab === 'preview'"
              class="prose prose-sm dark:prose-invert max-w-none min-h-[500px] rounded-lg border border-gray-200 bg-gray-50 p-6 dark:border-gray-700 dark:bg-gray-900"
              v-html="renderedContent"
            ></div>
          </div>
        </div>

        <!-- Sidebar Settings -->
        <div class="w-full space-y-4 lg:w-80">
          <!-- Publish Settings -->
          <div class="rounded-xl border border-gray-200 bg-white p-5 dark:border-gray-700 dark:bg-gray-800">
            <h3 class="mb-4 text-sm font-semibold text-gray-900 dark:text-white">발행 설정</h3>
            <div class="space-y-3">
              <div>
                <label class="mb-1 block text-xs font-medium text-gray-500 dark:text-gray-400">상태</label>
                <select v-model="form.status" class="w-full rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm text-gray-900 dark:border-gray-600 dark:bg-gray-700 dark:text-white">
                  <option value="DRAFT">임시저장</option>
                  <option value="PUBLISHED">발행</option>
                </select>
              </div>
            </div>
          </div>

          <!-- Category -->
          <div class="rounded-xl border border-gray-200 bg-white p-5 dark:border-gray-700 dark:bg-gray-800">
            <h3 class="mb-4 text-sm font-semibold text-gray-900 dark:text-white">카테고리</h3>
            <select v-model="form.categoryId" class="w-full rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm text-gray-900 dark:border-gray-600 dark:bg-gray-700 dark:text-white">
              <option :value="null">카테고리 없음</option>
              <template v-for="parent in categories" :key="parent.id">
                <option :value="parent.id" class="font-semibold">{{ parent.name }}</option>
                <option v-for="child in parent.children" :key="child.id" :value="child.id">
                  &nbsp;&nbsp;└ {{ child.name }}
                </option>
              </template>
            </select>
          </div>

          <!-- Tags -->
          <div class="rounded-xl border border-gray-200 bg-white p-5 dark:border-gray-700 dark:bg-gray-800">
            <h3 class="mb-4 text-sm font-semibold text-gray-900 dark:text-white">태그</h3>
            <input
              v-model="tagInput"
              type="text"
              placeholder="태그 입력 후 Enter"
              class="w-full rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm text-gray-900 dark:border-gray-600 dark:bg-gray-700 dark:text-white"
              @keydown.enter.prevent="addTag"
            />
            <div class="mt-3 flex flex-wrap gap-2">
              <span
                v-for="tag in form.tags"
                :key="tag"
                class="inline-flex items-center gap-1 rounded-full bg-blue-100 px-2.5 py-0.5 text-xs font-medium text-blue-800 dark:bg-blue-900/30 dark:text-blue-400"
              >
                {{ tag }}
                <button @click="removeTag(tag)" class="text-blue-600 hover:text-blue-800 dark:text-blue-300">&times;</button>
              </span>
            </div>
          </div>

          <!-- Excerpt -->
          <div class="rounded-xl border border-gray-200 bg-white p-5 dark:border-gray-700 dark:bg-gray-800">
            <h3 class="mb-4 text-sm font-semibold text-gray-900 dark:text-white">요약</h3>
            <textarea
              v-model="form.excerpt"
              placeholder="포스트 요약을 입력하세요..."
              rows="3"
              class="w-full resize-none rounded-lg border border-gray-300 bg-white px-3 py-2 text-sm text-gray-900 dark:border-gray-600 dark:bg-gray-700 dark:text-white"
            ></textarea>
          </div>

          <!-- Markdown Help -->
          <div class="rounded-xl border border-gray-200 bg-white p-5 dark:border-gray-700 dark:bg-gray-800">
            <h3 class="mb-3 text-sm font-semibold text-gray-900 dark:text-white">마크다운 문법</h3>
            <div class="space-y-1.5 text-xs text-gray-500 dark:text-gray-400 font-mono">
              <p><span class="text-gray-700 dark:text-gray-300"># 제목</span> 제목 1</p>
              <p><span class="text-gray-700 dark:text-gray-300">**텍스트**</span> 굵게</p>
              <p><span class="text-gray-700 dark:text-gray-300">*텍스트*</span> 기울임</p>
              <p><span class="text-gray-700 dark:text-gray-300">`코드`</span> 인라인 코드</p>
              <p><span class="text-gray-700 dark:text-gray-300">```lang</span> 코드블록</p>
              <p><span class="text-gray-700 dark:text-gray-300">| A | B |</span> 테이블</p>
              <p><span class="text-gray-700 dark:text-gray-300">```mermaid</span> 다이어그램</p>
              <p><span class="text-gray-700 dark:text-gray-300">![alt](url)</span> 이미지</p>
            </div>
          </div>

          <!-- Action Buttons -->
          <div class="flex gap-2">
            <button
              @click="save('DRAFT')"
              :disabled="saving"
              class="flex-1 rounded-lg border border-gray-300 bg-white px-4 py-2.5 text-sm font-medium text-gray-700 transition-colors hover:bg-gray-50 disabled:opacity-50 dark:border-gray-600 dark:bg-gray-800 dark:text-gray-300 dark:hover:bg-gray-700"
            >
              임시저장
            </button>
            <button
              @click="save('PUBLISHED')"
              :disabled="saving"
              class="flex-1 rounded-lg bg-blue-600 px-4 py-2.5 text-sm font-medium text-white transition-colors hover:bg-blue-700 disabled:opacity-50"
            >
              발행하기
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed, onMounted } from 'vue';

const apiUrl = useApiUrl();
const route = useRoute();
const router = useRouter();

const editId = route.query.id ? Number(route.query.id) : null;
const isEdit = !!editId;
const saving = ref(false);
const tagInput = ref('');
const activeTab = ref<'edit' | 'preview'>('edit');
const editorRef = ref<HTMLTextAreaElement | null>(null);

const form = reactive({
  title: '',
  content: '',
  excerpt: '',
  status: 'DRAFT' as string,
  categoryId: null as number | null,
  tags: [] as string[],
});

const { data: categoriesData } = useFetch<any[]>(`${apiUrl}/api/categories`, { lazy: true });
const categories = computed(() => categoriesData.value || []);

onMounted(async () => {
  if (editId) {
    const postData = await $fetch<any>(`${apiUrl}/api/posts/${editId}`);
    if (postData) {
      form.title = postData.title;
      form.content = postData.content || '';
      form.excerpt = postData.excerpt || '';
      form.status = postData.status;
      form.categoryId = postData.categoryId || null;
      form.tags = postData.tags || [];
    }
  }
});

// Simple markdown to HTML renderer for preview
const renderedContent = computed(() => {
  return renderMarkdown(form.content);
});

function renderMarkdown(md: string): string {
  if (!md) return '<p class="text-gray-400">내용을 입력하면 미리보기가 표시됩니다.</p>';

  let html = md;

  // Code blocks (``` ... ```) - must be processed first
  html = html.replace(/```(\w*)\n([\s\S]*?)```/g, (_match, lang, code) => {
    const escaped = escapeHtml(code.trimEnd());
    const langLabel = lang ? `<div class="code-lang">${lang}</div>` : '';
    return `<div class="code-block-wrapper">${langLabel}<pre class="code-block"><code class="language-${lang || 'text'}">${escaped}</code></pre></div>`;
  });

  // Inline code
  html = html.replace(/`([^`]+)`/g, '<code class="inline-code">$1</code>');

  // Tables
  html = html.replace(/(\|.+\|[\r\n]+\|[-| :]+\|[\r\n]+((?:\|.+\|[\r\n]*)+))/g, (_match, table) => {
    const rows = table.trim().split('\n').filter((r: string) => r.trim());
    if (rows.length < 2) return table;

    const headers = rows[0].split('|').filter((c: string) => c.trim()).map((c: string) => `<th>${c.trim()}</th>`).join('');
    const bodyRows = rows.slice(2).map((row: string) => {
      const cells = row.split('|').filter((c: string) => c.trim()).map((c: string) => `<td>${c.trim()}</td>`).join('');
      return `<tr>${cells}</tr>`;
    }).join('');

    return `<div class="table-wrapper"><table><thead><tr>${headers}</tr></thead><tbody>${bodyRows}</tbody></table></div>`;
  });

  // Process line by line for block elements
  const lines = html.split('\n');
  let result = '';
  let inList = false;
  let listType = '';

  for (let i = 0; i < lines.length; i++) {
    let line = lines[i];

    // Skip if already processed (HTML tags)
    if (line.startsWith('<div') || line.startsWith('<pre') || line.startsWith('<table')) {
      if (inList) { result += listType === 'ul' ? '</ul>' : '</ol>'; inList = false; }
      result += line + '\n';
      continue;
    }

    // Headings
    if (line.startsWith('### ')) { if (inList) { result += listType === 'ul' ? '</ul>' : '</ol>'; inList = false; } result += `<h3>${applyInline(line.slice(4))}</h3>`; continue; }
    if (line.startsWith('## ')) { if (inList) { result += listType === 'ul' ? '</ul>' : '</ol>'; inList = false; } result += `<h2>${applyInline(line.slice(3))}</h2>`; continue; }
    if (line.startsWith('# ')) { if (inList) { result += listType === 'ul' ? '</ul>' : '</ol>'; inList = false; } result += `<h1>${applyInline(line.slice(2))}</h1>`; continue; }

    // Horizontal rule
    if (/^---+$/.test(line.trim())) { if (inList) { result += listType === 'ul' ? '</ul>' : '</ol>'; inList = false; } result += '<hr>'; continue; }

    // Blockquote
    if (line.startsWith('> ')) { if (inList) { result += listType === 'ul' ? '</ul>' : '</ol>'; inList = false; } result += `<blockquote>${applyInline(line.slice(2))}</blockquote>`; continue; }

    // Unordered list
    if (/^[-*] /.test(line)) {
      if (!inList || listType !== 'ul') { if (inList) result += listType === 'ul' ? '</ul>' : '</ol>'; result += '<ul>'; inList = true; listType = 'ul'; }
      result += `<li>${applyInline(line.replace(/^[-*] /, ''))}</li>`;
      continue;
    }

    // Ordered list
    if (/^\d+\. /.test(line)) {
      if (!inList || listType !== 'ol') { if (inList) result += listType === 'ul' ? '</ul>' : '</ol>'; result += '<ol>'; inList = true; listType = 'ol'; }
      result += `<li>${applyInline(line.replace(/^\d+\. /, ''))}</li>`;
      continue;
    }

    // Close list if not list item
    if (inList) { result += listType === 'ul' ? '</ul>' : '</ol>'; inList = false; }

    // Image
    if (/^!\[.*\]\(.*\)$/.test(line.trim())) {
      const m = line.match(/^!\[(.*?)\]\((.*?)\)$/);
      if (m) { result += `<img src="${m[2]}" alt="${m[1]}" class="rounded-lg max-w-full">`; continue; }
    }

    // Empty line
    if (line.trim() === '') { result += '<br>'; continue; }

    // Paragraph
    result += `<p>${applyInline(line)}</p>`;
  }
  if (inList) result += listType === 'ul' ? '</ul>' : '</ol>';

  return result;
}

function applyInline(text: string): string {
  // Images inline
  text = text.replace(/!\[(.*?)\]\((.*?)\)/g, '<img src="$2" alt="$1" class="inline-img">');
  // Links
  text = text.replace(/\[(.*?)\]\((.*?)\)/g, '<a href="$2" target="_blank" class="text-blue-600 underline">$1</a>');
  // Bold
  text = text.replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>');
  // Italic
  text = text.replace(/\*(.*?)\*/g, '<em>$1</em>');
  // Strikethrough
  text = text.replace(/~~(.*?)~~/g, '<del>$1</del>');
  // Inline code (already handled but just in case)
  text = text.replace(/`([^`]+)`/g, '<code class="inline-code">$1</code>');
  return text;
}

function escapeHtml(str: string): string {
  return str.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;');
}

// Toolbar actions
function insertText(before: string, after: string) {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const end = el.selectionEnd;
  const selected = form.content.substring(start, end);
  const replacement = before + (selected || '텍스트') + after;
  form.content = form.content.substring(0, start) + replacement + form.content.substring(end);
  nextTick(() => {
    el.focus();
    const cursorPos = start + before.length;
    el.selectionStart = cursorPos;
    el.selectionEnd = cursorPos + (selected || '텍스트').length;
  });
}

function wrapText(before: string, after: string) {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const end = el.selectionEnd;
  const selected = form.content.substring(start, end);
  const replacement = before + (selected || '텍스트') + after;
  form.content = form.content.substring(0, start) + replacement + form.content.substring(end);
  nextTick(() => {
    el.focus();
    el.selectionStart = start + before.length;
    el.selectionEnd = start + before.length + (selected || '텍스트').length;
  });
}

function insertCodeBlock() {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const snippet = '\n```java\n// 코드를 입력하세요\n```\n';
  form.content = form.content.substring(0, start) + snippet + form.content.substring(el.selectionEnd);
  nextTick(() => { el.focus(); el.selectionStart = start + 8; el.selectionEnd = start + 8; });
}

function insertTable() {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const snippet = '\n| 헤더 1 | 헤더 2 | 헤더 3 |\n| --- | --- | --- |\n| 데이터 1 | 데이터 2 | 데이터 3 |\n| 데이터 4 | 데이터 5 | 데이터 6 |\n';
  form.content = form.content.substring(0, start) + snippet + form.content.substring(el.selectionEnd);
  nextTick(() => { el.focus(); });
}

function insertMermaid() {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const snippet = '\n```mermaid\ngraph TD\n    A[시작] --> B{조건}\n    B -->|Yes| C[결과 1]\n    B -->|No| D[결과 2]\n    C --> E[끝]\n    D --> E\n```\n';
  form.content = form.content.substring(0, start) + snippet + form.content.substring(el.selectionEnd);
  nextTick(() => { el.focus(); });
}

function insertLink() {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const end = el.selectionEnd;
  const selected = form.content.substring(start, end);
  const snippet = `[${selected || '링크 텍스트'}](https://example.com)`;
  form.content = form.content.substring(0, start) + snippet + form.content.substring(end);
  nextTick(() => { el.focus(); });
}

function insertImage() {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const snippet = '![이미지 설명](https://example.com/image.png)';
  form.content = form.content.substring(0, start) + snippet + form.content.substring(el.selectionEnd);
  nextTick(() => { el.focus(); });
}

function handleTab(e: KeyboardEvent) {
  const el = editorRef.value;
  if (!el) return;
  const start = el.selectionStart;
  const end = el.selectionEnd;
  form.content = form.content.substring(0, start) + '  ' + form.content.substring(end);
  nextTick(() => { el.selectionStart = el.selectionEnd = start + 2; });
}

function addTag() {
  const tag = tagInput.value.trim();
  if (tag && !form.tags.includes(tag)) {
    form.tags.push(tag);
  }
  tagInput.value = '';
}

function removeTag(tag: string) {
  form.tags = form.tags.filter(t => t !== tag);
}

async function save(status: string) {
  if (!form.title.trim()) {
    alert('제목을 입력하세요.');
    return;
  }
  saving.value = true;
  try {
    const body = {
      title: form.title,
      content: form.content,
      excerpt: form.excerpt,
      status,
      categoryId: form.categoryId,
      tags: form.tags,
    };
    if (isEdit) {
      await $fetch(`${apiUrl}/api/posts/${editId}`, { method: 'PUT', body });
    } else {
      await $fetch(`${apiUrl}/api/posts`, { method: 'POST', body });
    }
    router.push('/posts');
  } catch (e: any) {
    alert('저장에 실패했습니다: ' + (e.message || e));
  } finally {
    saving.value = false;
  }
}
</script>

<style scoped>
.toolbar-btn {
  @apply rounded p-2 text-gray-600 hover:bg-white hover:text-gray-900 dark:text-gray-400 dark:hover:bg-gray-800 dark:hover:text-white transition-colors cursor-pointer text-sm;
}

/* Preview styles */
:deep(h1) { @apply text-2xl font-bold mt-6 mb-3 text-gray-900 dark:text-white; }
:deep(h2) { @apply text-xl font-semibold mt-5 mb-2 text-gray-900 dark:text-white border-b border-gray-200 dark:border-gray-700 pb-2; }
:deep(h3) { @apply text-lg font-semibold mt-4 mb-2 text-gray-900 dark:text-white; }
:deep(p) { @apply text-gray-700 dark:text-gray-300 leading-7 mb-2; }
:deep(hr) { @apply my-6 border-gray-300 dark:border-gray-600; }
:deep(blockquote) { @apply border-l-4 border-blue-500 pl-4 py-1 my-3 text-gray-600 dark:text-gray-400 bg-blue-50 dark:bg-blue-900/20 rounded-r-lg; }
:deep(ul) { @apply list-disc pl-6 my-2 space-y-1 text-gray-700 dark:text-gray-300; }
:deep(ol) { @apply list-decimal pl-6 my-2 space-y-1 text-gray-700 dark:text-gray-300; }
:deep(li) { @apply leading-7; }
:deep(a) { @apply text-blue-600 underline hover:text-blue-800; }
:deep(strong) { @apply font-bold; }
:deep(em) { @apply italic; }
:deep(del) { @apply line-through; }

:deep(.inline-code) {
  @apply bg-gray-100 dark:bg-gray-700 text-red-600 dark:text-red-400 px-1.5 py-0.5 rounded text-sm font-mono;
}

:deep(.code-block-wrapper) {
  @apply my-4 rounded-lg overflow-hidden border border-gray-200 dark:border-gray-700;
}
:deep(.code-lang) {
  @apply bg-gray-200 dark:bg-gray-700 px-4 py-1.5 text-xs font-mono text-gray-600 dark:text-gray-400;
}
:deep(.code-block) {
  @apply bg-gray-900 text-gray-100 p-4 overflow-x-auto text-sm font-mono leading-relaxed m-0;
}

:deep(.table-wrapper) {
  @apply my-4 overflow-x-auto rounded-lg border border-gray-200 dark:border-gray-700;
}
:deep(table) {
  @apply w-full text-sm;
}
:deep(thead) {
  @apply bg-gray-100 dark:bg-gray-700;
}
:deep(th) {
  @apply px-4 py-2.5 text-left font-semibold text-gray-700 dark:text-gray-300;
}
:deep(td) {
  @apply px-4 py-2.5 text-gray-600 dark:text-gray-400 border-t border-gray-200 dark:border-gray-700;
}
:deep(tr:hover td) {
  @apply bg-gray-50 dark:bg-gray-800/50;
}

:deep(img) {
  @apply max-w-full rounded-lg my-4;
}
</style>
