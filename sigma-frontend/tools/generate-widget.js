import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const componentBaseName = process.argv[2];
if (!componentBaseName) {
  console.error('❌ Debes proporcionar el nombre del componente. Ej: npm run generate:widget UserCard');
  process.exit(1);
}

// Convert to proper naming
const componentClassName = `${componentBaseName}Component`;
const moduleClassName = `${componentBaseName}Module`;
const kebabCase = componentBaseName
  .replace(/([a-z])([A-Z])/g, '$1-$2')
  .replace(/([A-Z])([A-Z][a-z])/g, '$1-$2')
  .toLowerCase();

const outputDir = path.join(__dirname, '../src/widgets');
const outputPath = path.join(outputDir, `main.${kebabCase}.ts`);
const templatePath = path.join(__dirname, 'template.main.ts');

if (!fs.existsSync(outputDir)) {
  fs.mkdirSync(outputDir, { recursive: true });
}

let content = fs.readFileSync(templatePath, 'utf-8');
content = content
  .replace(/COMPONENT_CLASS_NAME/g, componentClassName)
  .replace(/COMPONENT_MODULE_NAME/g, moduleClassName)
  .replace(/component-tag-name/g, kebabCase)
  .replace(/COMPONENT_DIR/g, kebabCase)
  .replace(/COMPONENT_FILE/g, `${kebabCase}.component`);

fs.writeFileSync(outputPath, content);
console.log(`✅ Widget generado: src/widgets/main.${kebabCase}.ts`);
