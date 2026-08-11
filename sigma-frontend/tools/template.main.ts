
import { createCustomElement } from '@angular/elements';
import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';
import { NgModule, Injector } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { COMPONENT_CLASS_NAME } from '../app/components/COMPONENT_DIR/COMPONENT_FILE';

@NgModule({
  declarations: [COMPONENT_CLASS_NAME],
  imports: [BrowserModule],
})
class COMPONENT_MODULE_NAME {
  constructor(private injector: Injector) {}

  ngDoBootstrap() {
    const el = createCustomElement(COMPONENT_CLASS_NAME, {
      injector: this.injector,
    });
    customElements.define('component-tag-name', el);
  }
}

platformBrowserDynamic()
  .bootstrapModule(COMPONENT_MODULE_NAME)
  .catch(err => console.error(err));
