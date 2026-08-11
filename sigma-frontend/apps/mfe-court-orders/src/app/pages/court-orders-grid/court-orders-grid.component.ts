import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzPageHeaderModule } from 'ng-zorro-antd/page-header';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzSpaceModule } from 'ng-zorro-antd/space';
import { TablePageLayoutComponent } from '@shared-ui';

@Component({
  selector: 'court-orders-grid',
  standalone: true,
  imports: [
    CommonModule,
    NzDropDownModule,
    NzPageHeaderModule,
    NzSelectModule,
    NzSpaceModule,
    TablePageLayoutComponent
  ],
  templateUrl: './court-orders-grid.component.html',
  styleUrl: './court-orders-grid.component.scss',
})
export class CourtOrdersGridComponent {
  title: string|undefined =  'Mandaamientos judiciales';
columnDefs: any;
}


