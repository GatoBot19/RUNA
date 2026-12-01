import { writeFileSync } from 'node:fs';
import { resolve } from 'node:path';

const rawApiUrl = process.env.API_URL?.trim();

if (rawApiUrl) {
  const cleanBase = rawApiUrl.replace(/\/+$/, '');
  const apiUrl = cleanBase.endsWith('/api') ? cleanBase : `${cleanBase}/api`;

  const targetPath = resolve('src/environments/environment.prod.ts');
  const content = `export const environment = {\n  production: true,\n  apiUrl: '${apiUrl}'\n};\n`;

  writeFileSync(targetPath, content, 'utf8');
  console.log(`[set-env] environment.prod.ts actualizado con apiUrl: ${apiUrl}`);
}
