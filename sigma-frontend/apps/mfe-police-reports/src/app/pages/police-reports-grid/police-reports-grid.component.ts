import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TablePageLayoutComponent } from '@shared-ui';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzPageHeaderModule } from 'ng-zorro-antd/page-header';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzSpaceModule } from 'ng-zorro-antd/space';


@Component({
  selector: 'police-reports-grid',
  standalone: true,
  imports: [
    CommonModule,
    NzDropDownModule,
    NzPageHeaderModule,
    NzSelectModule,
    NzSpaceModule,
    TablePageLayoutComponent
  ],
  templateUrl: './police-reports-grid.component.html',
  styleUrl: './police-reports-grid.component.scss',
})
export class PoliceReportsGridComponent {
    title: string|undefined =  'Oficios policiales';
    columnDefs: any;
}
