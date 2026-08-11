import fs from 'fs';
import path from 'path';

export default (env = {}) => {
  const baseDir = path.resolve('./src/app/components');

  const componentDirs = fs
    .readdirSync(baseDir)
    .filter((file) =>
      fs.statSync(path.join(baseDir, file)).isDirectory()
    );

  const component = env.component; // <-- lo pasas con --env component=iri-full-data-modal

  const entries = component
    ? { [component]: `./src/widgets/main.${component}.ts` }
    : componentDirs.reduce((acc, dir) => {
        acc[dir] = `./src/widgets/main.${dir}.ts`;


        return acc;
      }, {});

  return {
    mode: 'production',
    entry: entries,
    output: {
      path: path.resolve('./dist/widgets'),
      filename: '[name].js',
      libraryTarget: 'umd',
    },
    resolve: {
      extensions: ['.ts', '.js'],
    },
    module: {
      rules: [
        {
          test: /\.ts$/,
          loader: 'ts-loader',
          options: { configFile: 'tsconfig.app.json' },xº
          exclude: /node_modules/,
        },
        {
          test: /\.scss$/,
          use: ['style-loader', 'css-loader', 'sass-loader'],
          exclude: /node_modules/,
        },
      ],
    },
    externals: {
      '@angular/core': 'ng.core',
      '@angular/common': 'ng.common',
      '@angular/platform-browser': 'ng.platformBrowser',
      '@angular/elements': 'ng.elements',
      'rxjs': 'rxjs',
    },
  };
};
