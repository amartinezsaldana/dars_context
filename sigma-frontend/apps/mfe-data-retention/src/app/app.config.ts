
import { ApplicationConfig, importProvidersFrom } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideAnimationsAsync } from '@angular/platform-browser/animations/async';
import { registerLocaleData,CommonModule } from '@angular/common';
import es from '@angular/common/locales/es';
import { NZ_ICONS } from 'ng-zorro-antd/icon';

// Íconos de Ant Design (agrega aquí los que uses en cada remote)
import { UserOutline, LockOutline } from '@ant-design/icons-angular/icons';

import { routes } from './app.routes';
import { HttpClientModule } from '@angular/common/http';
import { provideNgZorroLocale } from '@shared-ui';


registerLocaleData(es); 

export const appConfig: ApplicationConfig = {
  providers: [
    // Router con rutas del remote
    provideRouter(routes),

    // Animaciones necesarias para NG-ZORRO
    provideAnimationsAsync(),

    provideNgZorroLocale(),

    // Módulos comunes
    importProvidersFrom(CommonModule, HttpClientModule),

    // Registro de íconos de Ant Design para este remote
    { provide: NZ_ICONS, useValue: [UserOutline, LockOutline] }
  ]
};
