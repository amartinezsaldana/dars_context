import { ModuleFederationConfig, SharedLibraryConfig } from '@nx/module-federation';

const sharedLibConfig: SharedLibraryConfig = {
  singleton: true,
  strictVersion: true,
  requiredVersion: 'auto',
  eager: true
};

const config: ModuleFederationConfig = {
  name: 'mfe-data-retention',
  exposes: {
    './LoginComponent': 'apps/data-retention/src/app/login/login.component.ts',
    './Routes': 'apps/data-retention/src/app/remote-entry/entry.routes',
  },
  shared: (libraryName: string, sharedConfig: SharedLibraryConfig) => {
    const libsToShare = [
      '@angular/core',
      '@angular/common',
      '@angular/common/http',
      '@angular/router',
      '@angular/platform-browser',
      '@angular/platform-browser-dynamic',
      'ng-zorro-antd'
    ];

    return libsToShare.includes(libraryName) ? sharedLibConfig : false;
  }
};

export default config;