
// Make sure to create a .env file in the project root with:
// SONAR_SERVER=http://localhost:9000
// SONAR_TOKEN=your_sonar_token_here
require('dotenv').config();

const scanner = require('sonarqube-scanner');

scanner.default({
  serverUrl: process.env.SONAR_SERVER,
  options: {
    'sonar.login': process.env.SONAR_TOKEN,
    'sonar.projectKey': 'sigma-frontend-monorepo',
    'sonar.projectName': 'Dars UI Kit Monorepo',
    'sonar.sources': 'apps, libs',
    'sonar.exclusions': '**/node_modules/**,**/*.spec.ts',
    'sonar.typescript.lcov.reportPaths': 'coverage/lcov.info',
  }
}, () => {});


