import { Component, Inject, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { 
  AdditionalPetitionDataComponent,
  CourtOrderComponent, 
  FormPageLayoutComponent,
  PetitionComponent } from '@shared-ui';

import { NzButtonModule } from "ng-zorro-antd/button";
import { NzSpaceModule } from "ng-zorro-antd/space";
import { DataRetention } from '@shared-types';
import { NZ_MODAL_DATA } from 'ng-zorro-antd/modal';
import { DataRetentionService } from '@shared-services';
import { Observable, tap } from 'rxjs';
import { NzSpinModule } from 'ng-zorro-antd/spin';

@Component({
  selector: 'data-retention-form-page',
  standalone: true,
  imports: [
    CommonModule,
    CourtOrderComponent,
    PetitionComponent,
    AdditionalPetitionDataComponent,
    FormPageLayoutComponent,
    NzButtonModule,
    NzSpaceModule,
    NzSpinModule,
],
  templateUrl: './data-retention-edit.component.html',
  styleUrl: './data-retention-edit.component.scss',
})

export class DataRetentionEditComponent implements OnInit {
  @Input() showHeader: boolean = false;
  @Input() showFooter: boolean = false;
  @Input() title: string = 'Editar Solicitud de Conservación de Datos';
  @Input() isEditable: boolean = false;

  dataRetention$!: Observable<DataRetention>

  loading = true;
  
  constructor(
    @Inject(NZ_MODAL_DATA) public data: { dataRetention: DataRetention; isEditable: boolean },
    private readonly dataRetentionService: DataRetentionService,
) {}

  ngOnInit(): void {
    this.isEditable = this.data.isEditable;

    this.dataRetention$ = this.dataRetentionService
      .getDataRetentionDetail(this.data.dataRetention.REQUEST_NUMBER)
      .pipe(
        tap(() => (this.loading = false))
    );
  }
}
