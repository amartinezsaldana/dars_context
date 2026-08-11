# Dars UI Kit Monorepo

This monorepo contains multiple Angular 17 applications and libraries managed with **Nx 22**.  
It uses **Ng Zorro** and **TailwindCSS** for UI components.  

---

## Table of Contents

1. [Prerequisites](#prerequisites)  
2. [Install Dependencies](#install-dependencies)  
3. [Nx CLI](#nx-cli)  
4. [Development Server](#development-server)  
5. [Building](#building)  
6. [Running Unit Tests (Jest)](#running-unit-tests-jest)  
7. [Running End-to-End Tests](#running-end-to-end-tests)  
8. [SonarQube Integration](#sonarqube-integration)  
9. [Code Scaffolding](#code-scaffolding)  
10. [Additional Resources](#additional-resources)  

---

## 🚀 Tech Stack

- **Angular 17**
- **Ng Zorro** (UI components)
- **TailwindCSS** (styling)
- **Nx 22** (monorepo management)
- **Jest** (unit testing)
- **SonarQube + Docker** (code quality & analysis)


## Prerequisites

### 1. Install Node.js

Make sure you have **Node.js >= 22** installed. You can download it from [Node.js official website](https://nodejs.org/).

Check your version:

```bash
node -v
npm -v
nx --version
```

## Install Dependencies

### 1. Install all project dependencies

This will install all node_modules required for the apps and libraries in the monorepo.


```bash
npm install
```

### Nx CLI

### 1. Nx is used to manage the monorepo.

Install Nx globally (optional):

```bash
npm install -g nx

```

Avalaible commands: 
```bash
nx --help

```

### Development Server

### 1. Start a local development server

```bash
nx serve shell
```
Once the server is running, open your browser and navigate to `http://localhost:4200/`. The application will automatically reload whenever you modify any of the source files.


## Building

To build the project run:

```bash
nx build <project-name>
```

This will compile your project and store the build artifacts in the `dist/` directory. By default, the production build optimizes your application for performance and speed.

## Running unit tests (Jest)

To execute unit tests with the Jest est runner, use the following command:

```bash
nx test <project-name>
```

## Running end-to-end tests

For end-to-end (e2e) testing, run:

```bash
nx e2e <e2e-project-name>
```

Angular CLI does not come with an end-to-end testing framework by default. You can choose one that suits your needs.


## SonarQube Integration

### 1.Create a .env file in the root of the project:

```bash
SONAR_SERVER=http://localhost:9000
SONAR_TOKEN=your_sonar_token_here
```

### 2.Create or edit sonar-project.cjs:

```bash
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
    'sonar.scanner.work.directory': 'sonar-temp'
  }
}, () => {
  console.log('SonarQube scan finished');
});

```

### 3.Run the scanner:

```bash
node sonar-project.cjs
```

This will send the analysis to your local SonarQube server.



## Code scaffolding

Angular CLI includes powerful code scaffolding tools. To generate a new component, run:

```bash
nx generate component component-name
```

For a complete list of available schematics (such as `components`, `directives`, or `pipes`), run:

```bash
nx generate --help
```

## Additional Resources

For more information on using the Angular CLI, including detailed command references, visit the [Angular CLI Overview and Command Reference](https://angular.dev/tools/cli) page.
Nx Documentation 
https://nx.dev/
