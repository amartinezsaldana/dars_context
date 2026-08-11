import { Component, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzUploadChangeParam, NzUploadFile, NzUploadModule } from 'ng-zorro-antd/upload';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { NzMessageService } from 'ng-zorro-antd/message';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzDatePickerModule } from 'ng-zorro-antd/date-picker';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzToolTipModule } from 'ng-zorro-antd/tooltip';
import { DataRetention } from '@shared-types';

@Component({
  selector: 'ui-fb-additional-petition-data',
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
  templateUrl: './additional-petition-data.component.html',
  styleUrl: './additional-petition-data.component.scss',
})

export class AdditionalPetitionDataComponent implements OnInit {
  @Input() showTitle = true;
  @Input() title = 'Datos adicionales de la petición';
  @Input() isEditable = true;
  @Input() columns: 2 | 3 | 4 = 2;
  @Input() data: DataRetention = {} as DataRetention;

  form!: FormGroup;
  fileList: NzUploadFile[] = [];

  constructor(
    private readonly messageService: NzMessageService,
    private readonly fb: FormBuilder
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      commentOperator: [null],
      commentAdmin: [null],
    });
  }

  onSubmit() {
    if (this.form.valid) {
      console.log(this.form.value);
    } else {
      this.form.markAllAsTouched();
    }
  }

  handleChange(info: NzUploadChangeParam): void {
    if (info.file.status !== 'uploading') {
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
}
