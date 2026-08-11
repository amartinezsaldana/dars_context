import { CommonModule } from '@angular/common';
import { Component, Inject, Input } from '@angular/core';
import { FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Provincia, Localidad, Juzgado, Procedimiento, Operadora, Monitorizacion, DataRetention } from '@shared-types';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzDatePickerModule } from 'ng-zorro-antd/date-picker';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzToolTipModule } from 'ng-zorro-antd/tooltip';
import { NzUploadModule } from 'ng-zorro-antd/upload';
import { NzModalRef, NZ_MODAL_DATA } from 'ng-zorro-antd/modal';
import { CustomDatePipe, SafeUrlPipe } from '@shared-ui';

@Component({
  selector: 'ui-petition-report',
  standalone: true,
  imports: [
    NzCardModule, 
    NzFormModule, 
    NzSelectModule, 
    NzInputModule, 
    NzIconModule, 
    NzToolTipModule, 
    NzDatePickerModule, 
    NzUploadModule, 
    NzButtonModule, 
    ReactiveFormsModule, 
    CommonModule,
    CustomDatePipe,
    SafeUrlPipe
  ],
  templateUrl: './petition-report.component.html',
  styleUrl: './petition-report.component.scss'
})
export class PetitionReportComponent {
  @Input() showTitle = true;
  @Input() showHeader = true;
  @Input() title = 'Peticion';
  @Input() columns: 2 | 3 | 4 = 2;
  @Input() data!: DataRetention;
  @Input() fileList: any[] = [];

  form!: FormGroup;

  provincias: Provincia[] = [];
  localidades: Localidad[] = [];
  juzgados: Juzgado[] = [];
  procedimientos: Procedimiento[] = [];
  operadoras: Operadora[] = [];
  monitorizaciones: Monitorizacion[] = [];
  pdfUrl = '/assets/downloads/user-manual.pdf';

  constructor( 
    private readonly modalRef: NzModalRef, 
    @Inject(NZ_MODAL_DATA) public data1: DataRetention
  ) { }
}
