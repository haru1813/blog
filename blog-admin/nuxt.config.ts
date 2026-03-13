// https://nuxt.com/docs/api/configuration/nuxt-config
export default defineNuxtConfig({
  compatibilityDate: '2025-07-15',
  ssr: false,
  devtools: { enabled: true },
  app: {
    head: {
      title: '하루 블로그 관리자',
    },
  },
  modules: ['@nuxtjs/tailwindcss'],
  css: ['~/assets/css/main.css'],
  devServer: {
    port: 3001,
  },
  runtimeConfig: {
    public: {
      apiUrl: 'http://localhost:8080',
    },
  },
})
