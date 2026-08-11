import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzDescriptionsModule } from 'ng-zorro-antd/descriptions';
import { NzPageHeaderModule } from 'ng-zorro-antd/page-header';
import { NzSpaceModule } from 'ng-zorro-antd/space';
import { NzBreadCrumbModule } from 'ng-zorro-antd/breadcrumb';

@Component({
  selector: 'ui-table-page',
  standalone: true,
  imports: [CommonModule, NzButtonModule, NzDescriptionsModule, NzPageHeaderModule, NzSpaceModule, NzBreadCrumbModule ],
  templateUrl: './table-page.component.html',
  styleUrl: './table-page.component.scss',
})
export class TablePageLayoutComponent {
  @Input() title?: string;
}
