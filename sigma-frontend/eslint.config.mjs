import nx from '@nx/eslint-plugin';

export default [
  ...nx.configs['flat/base'],
  ...nx.configs['flat/typescript'],
  ...nx.configs['flat/javascript'],
  {
    ignores: ['**/dist'],
  },
  {
    files: ['**/*.ts', '**/*.tsx', '**/*.js', '**/*.jsx'],
    rules: {
      '@nx/enforce-module-boundaries': [
        'error',
        {
          enforceBuildableLibDependency: true,
          allow: ['^.*/eslint(\\.base)?\\.config\\.[cm]?js$'],
          depConstraints: [
            {
              sourceTag: '*',
              onlyDependOnLibsWithTags: ['*'],
            },
          ],
        },
      ],
    },
  },
  {
    files: [
      '**/*.ts',
      '**/*.tsx',
      '**/*.cts',
      '**/*.mts',
      '**/*.js',
      '**/*.jsx',
      '**/*.cjs',
      '**/*.mjs',
    ],
    // Override or add rules here
    rules: {},
  },
];
// eslint.config.mjs
// import { createRequire } from 'module';
// import { FlatCompat } from '@eslint/eslintrc';
// import tseslint from 'typescript-eslint';
// import angular from '@angular-eslint/eslint-plugin';
// import angularTemplate from '@angular-eslint/eslint-plugin-template';
// import nx from '@nx/eslint-plugin';

// const require = createRequire(import.meta.url);
// const compat = new FlatCompat({ baseDirectory: process.cwd(), resolvePluginsRelativeTo: __dirname });

// export default tseslint.config(
//   // Configuración Nx base
//   ...compat.extends('plugin:@nx/angular'),

//   // Configuración para ficheros TypeScript
//   {
//     files: [
//       '**/*.ts',
//       '**/*.tsx',
//       '**/*.cts',
//       '**/*.mts',
//       '**/*.js',
//       '**/*.jsx',
//       '**/*.cjs',
//       '**/*.mjs',
//     ],
//     languageOptions: {
//       parser: require('@typescript-eslint/parser'),
//       parserOptions: {
//         project: ['./tsconfig.json'], // o el tsconfig de la app/lib
//         sourceType: 'module'
//       }
//     },
//     plugins: {
//       '@typescript-eslint': tseslint.plugin,
//       '@angular-eslint': angular,
//       '@nx': nx
//     },
//     rules: {
//     }
//   },

//   // Configuración para plantillas Angular (*.html)
//   {
//     files: ['**/*.html'],
//     languageOptions: {
//       parser: require('@angular-eslint/template-parser')
//     },
//     plugins: {
//       '@angular-eslint/template': angularTemplate
//     },
//     rules: {
//       // Tus reglas de template aquí
//     }
//   }
// );
