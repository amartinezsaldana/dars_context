import { Component, Input, OnChanges, OnDestroy, OnInit, SimpleChanges } from '@angular/core';
import { ReactiveFormsModule, FormsModule, FormGroup, FormControl, Validators, ValidatorFn } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzTimePickerModule } from 'ng-zorro-antd/time-picker';
import { NzDatePickerModule } from 'ng-zorro-antd/date-picker';

import petitionFormConfig from './dynamic-petition-form.json';

import { Observable, Subject, map, of, takeUntil } from 'rxjs';
import { Country, DataType, Provincia } from '@shared-types';
import { CountriesService, ProvinciasService } from '@shared-services';

interface PetitionFormField { 
  label: string;
  formControlName: string;
  type: 'text' | 'number' | 'select' | 'date' | 'textarea';
  options?: { value: string; label: string }[];
  optionsSource?: string;
  validators?: string[];
  loading?: boolean; 
}


@Component({
  selector: 'ui-fb-dynamic-petition-form',
  standalone: true,
  imports: [
    CommonModule, 
    FormsModule,
    ReactiveFormsModule, 
    NzFormModule, 
    NzInputModule, 
    NzSelectModule, 
    NzButtonModule, 
    NzDatePickerModule,
    NzTimePickerModule,
  ],
  templateUrl: './dynamic-petition-form.component.html',
  styleUrls: ['./dynamic-petition-form.component.scss'],
})


export class DynamicPetitionFormComponent implements  OnInit, OnChanges, OnDestroy {
  @Input() form!: FormGroup; 
  @Input() dataTypes: DataType[] = [];
  @Input() serviceType!: string | null;
  @Input() columns: 2 | 3 | 4 = 2;

  private readonly destroy$ = new Subject<void>();

  petitionFields: PetitionFormField[] = [];
  petitionFormConfig: any = petitionFormConfig;
  showFieldDates: boolean = false;
  
  get dataTypeControl(): FormControl {
    return this.form.get('dataType') as FormControl;
  }

  constructor(
    private readonly countriesService: CountriesService,
    private readonly provincesService: ProvinciasService 
  ) {}

  ngOnInit() {
    this.dataTypeControl.valueChanges.subscribe(value => {
      this.onDataTypeChange(value);
    });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['dataTypes'] && this.form?.get('dataType')?.value != null) {
      const selected = this.form.get('dataType')?.value;
      const stillExists = this.dataTypes?.some(d => d.IN_FIELD_TYPE_VALUE === selected);
      
      if (!stillExists) {
        this.form.get('dataType')?.setValue(null);
        this.resetFormFields();
      }
    }
  }

  onDataTypeChange(selected: string) {
    this.resetFormFields();

    const dateTypeConfig = this.getDateTypeConfig(selected);
    if (!dateTypeConfig) return;

    const fields = this.resolveFields(dateTypeConfig);

    this.cleanOldControls();
    this.buildFormFields(fields);
  }

  private resetFormFields(): void {
    this.petitionFields = [];
  }

  private getDateTypeConfig(selected: string): any | null {
    return this.petitionFormConfig.formConfig
      .find((s: any) => s.serviceType === this.serviceType)
      ?.dateTypes.find((d: any) => d.value === selected) ?? null;
  }

  private resolveFields(dateTypeConfig: any): any[] {
    return typeof dateTypeConfig.fieldsTemplate === 'string'
      ? this.petitionFormConfig.fieldTemplates[dateTypeConfig.fieldsTemplate] || []
      : dateTypeConfig.fieldsTemplate ?? [];
  }

  private cleanOldControls(): void {
    this.petitionFields.forEach(field => {
      if (this.form.contains(field.formControlName)) {
        this.form.removeControl(field.formControlName);
      }
    });
    this.resetFormFields();
  }

  private buildFormFields(fields: Array<PetitionFormField>): void {
    const newFields = fields.map(field => {
      const petitionField: PetitionFormField = {
        label: field.label,
        formControlName: field.formControlName,
        type: field.type || 'text',
        options: field.options,
        optionsSource: field.optionsSource,
        validators: field.validators
      };

      // opciones dinámicas → con unsubscribe automático
      if (field.optionsSource) {
        petitionField.loading = true;

        this.loadOptions(field.optionsSource)
          .pipe(takeUntil(this.destroy$))
          .subscribe(opts => {
            petitionField.options = opts;
            petitionField.loading = false;
          });
      }

      return petitionField;
    });

    this.petitionFields.push(...newFields);

    // añadir control al form
    newFields.forEach(field => {
      if (!this.form.contains(field.formControlName)) {
        const validators = (field.validators || [])
          .map((v: string) => {
            if (v === 'required') return Validators.required;
            if (v === 'email') return Validators.email;
            if (v.startsWith('pattern:')) return Validators.pattern(v.replace('pattern:', ''));
            return null;
          })
          .filter((validator): validator is ValidatorFn => validator !== null);

        this.form.addControl(field.formControlName, new FormControl(null, validators));
      }
    });
  }

  private loadOptions(source: string): Observable<{ value: string, label: string }[]> {
    switch (source) {
      case 'countries':
        return this.countriesService.getCountries().pipe(
          map(res => res.registros.map((c: Country) => ({
            value: c.COUNTRY_CODE,
            label: `(+${c.PHONE_CODE}) ${c.COUNTRY_NAME}`
          })))
        );
      case 'provinces':
        return this.provincesService.getProvincias().pipe(
          map(res => res.registros.map((c: Provincia) => ({
            value: c.PROVINCE_CODE,
            label: `${c.PROVINCE_NAME}`
          })))
        );
      default:
        return of([]);
    }
  }
}
