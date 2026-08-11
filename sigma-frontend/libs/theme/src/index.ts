// libs/theme/src/index.ts
export type ThemeType = 'green' | 'blue';

export function setTheme(theme: ThemeType) {
  document.documentElement.setAttribute('data-theme', theme);
}

export function getTheme(): ThemeType {
  return (document.documentElement.getAttribute('data-theme') as ThemeType) || 'blue';
}

// PAra importar tema en microfrontend o webcomponent: 
// import { setTheme } from '@workspace/theme';
// setTheme('green');