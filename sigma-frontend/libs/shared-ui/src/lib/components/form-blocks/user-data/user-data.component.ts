import { Component, Input, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzDatePickerModule } from 'ng-zorro-antd/date-picker';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzTimePickerModule } from 'ng-zorro-antd/time-picker';

import { DataRetention, Country, Priority, ServiceTypeOption, DataType } from '@shared-types';
import { take, forkJoin } from 'rxjs';
import { PeticionService } from '../petition/petition.service';

@Component({
  selector: 'ui-user-data',
  standalone: true,
  imports: [
      CommonModule,
      ReactiveFormsModule,
      NzCardModule,
      NzFormModule,
      NzSelectModule,
      NzInputModule,
      NzDatePickerModule,
      NzTimePickerModule,
      NzButtonModule,
  ],
  templateUrl: './user-data.component.html',
  styleUrl: './user-data.component.scss',
})
export class UserDataComponent implements OnInit {
    @Input() showTitle = true;
    @Input() title = 'Petición';
    @Input() columns: 2 | 3 | 4 = 2;
    @Input() isEditable = true;
    @Input() data: DataRetention = {} as DataRetention;
  
    form!: FormGroup;
    countries: Country[] = [];
    priorities: Priority[] = [];
    serviceTypeOptions: ServiceTypeOption[] = [];
    dataTypes: DataType[] = [];
    prefixes = [];
  
    get dataTypeControl(): FormControl {
      return this.form.get('dataType') as FormControl;
    }
  
    constructor(
      private readonly fb: FormBuilder, 
      private readonly petitionServices: PeticionService ) {}
  
    ngOnInit(): void {
  
      this.form = this.fb.group({
        groupCode: [null, Validators.required],
        userName: [null],
        phoneNumber: [null, Validators.required],
        email: [null, Validators.required],
      });
  
      if (!this.isEditable) {
        this.form.disable(); 
      }
  
      this.loadData();
  
      this.form.get('serviceType')?.valueChanges.subscribe(serviceId => {
        if (serviceId) {
          this.petitionServices.getDataTypes(serviceId).pipe(take(1)).subscribe(response => {
            this.dataTypes = response.registros;
            this.form.get('dataType')?.reset(); 
          });
        } else {
          this.dataTypes = [];
          this.form.get('dataType')?.reset();
        }
      });
  
      this.patchFormValues();
    }
  
    loadData(): void {
      forkJoin([
        this.petitionServices.getPriorities(),
        this.petitionServices.getCountries(),
        this.petitionServices.getServiceTypes(),
      ])
      .pipe(take(1)) // Take the first emitted value and complete the observable. Unsusbscribe automatically.
      .subscribe(([priorities, countries, serviceTypeOptions ]) => {
        this.priorities = priorities.registros;
        this.countries = countries.registros;
        this.serviceTypeOptions = serviceTypeOptions.registros;
      });
    }
  
    private patchFormValues(): void {
      if (!this.data) return;
  
      this.form.patchValue({
        groupCode: this.data.PRIORITY_ID,
        userName: this.data.REQUEST_NUMBER,
        phoneNumber: this.data.RDHI_STATE,
        email: this.data.IN_FIELD_TYPE_VALUE,
      });
    }
  
    onSubmit() {
      if (this.form.valid) {
        console.log(this.form.value);
      } else {
        this.form.markAllAsTouched();
      }
    }
}
