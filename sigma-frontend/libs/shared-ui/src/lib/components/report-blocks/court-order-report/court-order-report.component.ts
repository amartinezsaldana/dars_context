import { CommonModule, DatePipe } from '@angular/common';
import { Component, Input } from '@angular/core';
import { FormGroup, ReactiveFormsModule } from '@angular/forms';
import { Provincia, Localidad, Juzgado, Procedimiento, Operadora, Monitorizacion, DataRetention } from '@shared-types';
import { CustomDatePipe } from '@shared-ui';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzDatePickerModule } from 'ng-zorro-antd/date-picker';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzToolTipModule } from 'ng-zorro-antd/tooltip';
import { NzUploadModule } from 'ng-zorro-antd/upload';

@Component({
  selector: 'ui-court-order-report',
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
    CustomDatePipe
  ],
  templateUrl: './court-order-report.component.html',
  styleUrl: './court-order-report.component.scss'
})
export class CourtOrderReportComponent {
  @Input() showTitle = true;
  @Input() title = 'Mandamiento Judicial';
  @Input() columns: 2 | 3 | 4 = 2;
  @Input() data!: DataRetention;
  @Input() fileList: any[] = [];

  form!: FormGroup;
  // fileList: NzUploadFile[] = [];

  provincias: Provincia[] = [];
  localidades: Localidad[] = [];
  juzgados: Juzgado[] = [];
  procedimientos: Procedimiento[] = [];
  operadoras: Operadora[] = [];
  monitorizaciones: Monitorizacion[] = [];
}
