import { Component, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzToolTipModule } from 'ng-zorro-antd/tooltip';
import { NzDatePickerModule } from 'ng-zorro-antd/date-picker';
import { NzUploadChangeParam, NzUploadModule, NzUploadFile } from 'ng-zorro-antd/upload';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { DataRetention, Juzgado, Localidad, Monitorizacion, Operadora, Procedimiento, Provincia } from '@shared-types';
import { MandamientoJudicialService } from './court-order.service';
import { forkJoin, take } from 'rxjs';
import { NzMessageService } from 'ng-zorro-antd/message';
import { CustomDatePipe } from '@shared-ui';
@Component({
  selector: 'ui-fb-court-order',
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
    ],
  templateUrl: './court-order.component.html',
  styleUrl: './court-order.component.scss',
})

export class CourtOrderComponent implements OnInit {

  @Input() showTitle = true;
  @Input() title = 'Mandamiento Judicial';
  @Input() columns: 2 | 3 | 4 = 2;
  @Input() isEditable = true;
  @Input() data: DataRetention = {} as DataRetention;

  form!: FormGroup;
  fileList: NzUploadFile[] = [];

  provincias: Provincia[] = [];
  localidades: Localidad[] = [];
  juzgados: Juzgado[] = [];
  procedimientos: Procedimiento[] = [];
  operadoras: Operadora[] = [];
  monitorizaciones: Monitorizacion[] = [];
  uploadFile = (item: { file: NzUploadFile; onSuccess: Function; onError: Function }) => {
  // Simular delay de subida
  setTimeout(() => {
    console.log('Archivo simulado guardado localmente', item.file);
    this.messageService.success(`${item.file.name} file uploaded successfully`);
    // Marcar como done
    item.onSuccess!({}, item.file, null);
  }, 1000);
};

  constructor(
    private readonly fb: FormBuilder,  
    private readonly mandamientoJudicialServices: MandamientoJudicialService,
    private readonly messageService: NzMessageService,
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      provincia: [null, Validators.required],
      localidad: [{ value: null, disabled: true }, Validators.required],
      juzgado: [{ value: null, disabled: true }, Validators.required],
      tipoProcedimiento: [null, Validators.required],
      numeroProcedimiento: [
        null,
        {
          validators: [Validators.required, this.numeroProcedimientoValidator()],
          updateOn: 'blur',
        },
      ],
      operadora: [null, Validators.required],
      monitorizacion: [null, Validators.required],
      fechaMandamiento: [null, Validators.required],
      niv: [null],
      archivo: [null, Validators.required],
    });

    if (!this.isEditable) {
      this.form.disable(); 
    }

    this.loadData();
    this.patchFormValues();
  }

  loadData(): void {
    forkJoin([
      this.mandamientoJudicialServices.getProvincias(),
      this.mandamientoJudicialServices.getLocalidades(),
      this.mandamientoJudicialServices.getJuzgados(),
      this.mandamientoJudicialServices.getProcedimientos(),
      this.mandamientoJudicialServices.getOperadoras(),
      this.mandamientoJudicialServices.getMonitorizaciones(),
    ])
    .pipe(take(1))
    .subscribe(([provincias, localidades, juzgados, procedimientos, operadoras, monitorizaciones]) => {
      this.provincias = provincias.registros;
      this.localidades = localidades.registros;
      this.juzgados = juzgados.registros;
      this.procedimientos = procedimientos.registros;
      this.operadoras = operadoras.registros;
      this.monitorizaciones = monitorizaciones.registros;
    });
  }
  
  private patchFormValues(): void {
    if (!this.data) return;

    this.form.patchValue({
      provincia: this.data.CSP_HOST_ALIAS,  
      localidad: this.data.IN_FIELD_TYPE_SHOW,
      juzgado: this.data.DILIG_PREV_ID,
      tipoProcedimiento: this.data.IN_FIELD_TYPE_SHOW,
      numeroProcedimiento: this.data.PROCEDURE_NUMBER,
      operadora: this.data.REQ_RSP_DATA_TYPE_ID,
      monitorizacion: this.data.CATALOGUE_REQUEST_SHOW,
      fechaMandamiento: this.parseBackendDate(this.data.WARRANT_CREATION_DATE),
      niv: this.data.NIV,
      archivo: null,
    });
  }

  onChange(result: Date): void {
    console.log('onChange: ', result);
  }

  onProvinciaChange(provincia: Provincia) {
    this.form.get('localidad')?.reset({ emitEvent: false });
    this.form.get('localidad')?.enable();
    this.form.get('juzgado')?.reset({ emitEvent: false });
    this.form.get('juzgado')?.disable();
  }

  onLocalidadChange(localidad: Localidad) {
    this.form.get('juzgado')?.enable();
    this.form.get('juzgado')?.reset();
  }

  numeroProcedimientoValidator() {
    return (control: any) => {
      const value = control.value;
      if (!value) return null;

      const regex = /^[1-9][0-9]*\/(20[0-9]{2}|2100)$/;
      const isValid = regex.test(value) && value.length >= 6 && value.length <= 16;
      return isValid ? null : { invalidFormato: true };
    };
  }

  beforeUpload = (file: NzUploadFile): boolean => {
    const realFile = file.originFileObj as File;

    this.fileList = [file];
    this.form.get('archivo')?.setValue(realFile);
    return false;
  };


  onSubmit() {
    if (this.form.valid) {
      console.log(this.form.value);
    } else {
      this.form.markAllAsTouched();
    }
  }


  handleChange(info: NzUploadChangeParam): void {
    if (info.file.status !== 'uploading') {
      // Forzamos que solo se quede el último archivo
      this.fileList = [info.file];
    }

    if (info.file.status === 'done') {
      this.messageService.success(`${info.file.name} cargado correctamente`);
    } else if (info.file.status === 'error') {
      this.messageService.error(`${info.file.name} falló al cargar.`);
    }
  }

  viewFile(file: NzUploadFile): void {
    const url = file.url || (file.originFileObj ? URL.createObjectURL(file.originFileObj) : null);
    if (url) {
      window.open(url, '_blank');
    }
  }

  removeFile(file: NzUploadFile): void {
    this.fileList = [];
    this.messageService.info(`${file.name} eliminado`);
  }

  private parseBackendDate(value: string): Date | null {
    if (!value) return null;

    const year = value.substring(0, 4);
    const month = value.substring(4, 6);
    const day = value.substring(6, 8);
    const hour = value.substring(8, 10);
    const minute = value.substring(10, 12);
    const second = value.substring(12, 14);
    const offset = value.substring(14); // +0200

    // Convertimos el offset en formato válido (+02:00)
    const formattedOffset = offset.slice(0, 3) + ':' + offset.slice(3);

    // Construimos string ISO válido
    const iso = `${year}-${month}-${day}T${hour}:${minute}:${second}${formattedOffset}`;

    return new Date(iso);
  }
}