import { enableProdMode } from '@angular/core';
import { platformBrowser } from '@angular/platform-browser';
import { WebComponentModule } from './app/web-component.module';
import { environment } from './environments/environment';

if (environment.production) {
  enableProdMode();
}

platformBrowser()
  .bootstrapModule(WebComponentModule)
  .catch(err => console.error(err));
