import { ApplicationConfig, importProvidersFrom } from '@angular/core';
import { provideRouter, RouterModule } from '@angular/router';
import { provideAnimationsAsync } from '@angular/platform-browser/animations/async';
import { routes } from './app.routes';
import { registerLocaleData, CommonModule } from '@angular/common';
import { NZ_ICONS } from 'ng-zorro-antd/icon';
import { IconDefinition } from '@ant-design/icons-angular';
import * as AllIcons from '@ant-design/icons-angular/icons';
import { provideNgZorroLocale } from '@shared-ui';
import es from '@angular/common/locales/es';
import { provideHttpClient } from '@angular/common/http';

registerLocaleData(es); 

const antDesignIcons = AllIcons as {
  [key: string]: IconDefinition;
};
const icons: IconDefinition[] = Object.keys(antDesignIcons).map(key => antDesignIcons[key]);

export const appConfig: ApplicationConfig = {
  providers: [
    provideAnimationsAsync(),
    provideRouter(routes), 
    provideHttpClient(),
    provideNgZorroLocale(),
    importProvidersFrom(
      CommonModule,
      RouterModule.forRoot(routes),
    ),
    { provide: NZ_ICONS, useValue: icons }
  ]
};
