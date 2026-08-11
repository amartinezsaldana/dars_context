import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

import { 
  CourtOrderComponent, 
  PetitionComponent, 
  FormPageLayoutComponent,
  RequestsTransferListComponent } from '@shared-ui';

import { NzButtonModule } from "ng-zorro-antd/button";
import { NzSpaceModule } from "ng-zorro-antd/space";

@Component({
  selector: 'data-retention-form-page',
  standalone: true,
  imports: [
    CommonModule,
    CourtOrderComponent,
    PetitionComponent,
    RequestsTransferListComponent,
    FormPageLayoutComponent,
    NzButtonModule,
    NzSpaceModule
],
  templateUrl: './data-retention-create.component.html',
  styleUrl: './data-retention-create.component.scss',
})

export class DataRetentionCreateComponent {
  @Input() showHeader: boolean = false;
  @Input() showFooter: boolean = false;
  @Input() title: string = 'Nueva Solicitud de Conservación de Datos';

  constructor(

  ) { }
}
