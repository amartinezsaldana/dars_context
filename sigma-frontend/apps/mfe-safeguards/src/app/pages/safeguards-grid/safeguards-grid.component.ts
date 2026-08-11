import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

import { TablePageLayoutComponent } from '@shared-ui';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzPageHeaderModule } from 'ng-zorro-antd/page-header';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzSpaceModule } from 'ng-zorro-antd/space';

@Component({
  selector: 'safeguards-grid',
  standalone: true,
  imports: [
    CommonModule,
    NzDropDownModule,
    NzPageHeaderModule,
    NzSelectModule,
    NzSpaceModule,
    TablePageLayoutComponent
  ],
  templateUrl: './safeguards-grid.component.html',
  styleUrl: './safeguards-grid.component.scss',
})
export class SafeguardsGridComponent {
      title: string|undefined =  'Salvaguardas';
    columnDefs: any;
}
