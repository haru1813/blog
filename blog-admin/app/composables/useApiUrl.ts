export function useApiUrl() {
  const config = useRuntimeConfig();
  return config.public.apiUrl as string;
}
