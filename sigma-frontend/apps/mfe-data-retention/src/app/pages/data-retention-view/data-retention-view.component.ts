import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';

import { CourtOrderReportComponent, PetitionReportComponent,ReportPageLayoutComponent } from '@shared-ui';
import { DataRetention } from '@shared-types';
import { NZ_MODAL_DATA } from 'ng-zorro-antd/modal';

@Component({
  selector: 'data-retention-form-page',
  standalone: true,
  imports: [
    CommonModule,
    CourtOrderReportComponent,
    PetitionReportComponent,
    ReportPageLayoutComponent,
],
  templateUrl: './data-retention-view.component.html',
  styleUrl: './data-retention-view.component.scss',
})
export class DataRetentionViewComponent {
  reportDetail = inject(NZ_MODAL_DATA, { optional: true }) ;

  get reportData(): DataRetention {
    return this.reportDetail?.dataRetention;
  }

  reportFileList = [
    {
      uid: "1",
      name: "mandamiento.pdf",
      status: "done",
      url: "https://www.africau.edu/images/default/sample.pdf"
    }
  ];

  constructor() { }
}
