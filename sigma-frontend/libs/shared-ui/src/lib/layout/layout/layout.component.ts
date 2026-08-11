import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

import { FooterComponent, HeaderComponent } from '@shared-ui';
import { NzLayoutComponent } from 'ng-zorro-antd/layout';

@Component({
  selector: 'ui-layout',
  standalone: true,
  imports: [
    CommonModule,
    NzLayoutComponent,
    FooterComponent,
    HeaderComponent
],
  templateUrl: './layout.component.html',
  styleUrl: './layout.component.scss'
})
export class LayoutComponent {
  @Input() title: string = 'DARS UI KIT';
  @Input() showHeader = true;
  @Input() showFooter = true;
  @Input() nzMode: 'horizontal' | 'vertical' = 'horizontal';
  @Input() nzTheme: 'light' | 'dark' = 'light';
}
