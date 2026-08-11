import { fileURLToPath } from 'url';
import { dirname, resolve, join } from 'path';
import { writeFileSync } from 'fs';


// Obtener __dirname equivalente en ES module:
const __filename = fileURLToPath(import.meta.url);
const __dirname = dirname(__filename);

const theme = process.argv[2];

if (!theme) {
  console.error('Por favor indica un tema: npm run set-theme -- <tema>');
  process.exit(1);
}

// Ruta base a variants
const variantsDir = resolve(__dirname, '../libs/theme/src/lib/variants');

// Archivos a modificar
const activeScssPath = join(variantsDir, '_active.scss');
const activeLessPath = join(variantsDir, '_active.less');

// Contenido a escribir
const scssContent = `@import './${theme}/_tokens.scss';\n@import './${theme}/styles.scss';\n`;
const lessContent = `@import './${theme}/_tokens.less';\n`;

// Escribir archivos
writeFileSync(activeScssPath, scssContent, 'utf8');
writeFileSync(activeLessPath, lessContent, 'utf8');

console.log(`Tema cambiado a '${theme}' en _active.scss y _active.less`);
