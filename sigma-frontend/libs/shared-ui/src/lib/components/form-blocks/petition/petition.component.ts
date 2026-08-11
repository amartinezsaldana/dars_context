import { Component, Input, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, FormControl } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzFormModule } from 'ng-zorro-antd/form';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzInputModule } from 'ng-zorro-antd/input';
import { NzDatePickerModule } from 'ng-zorro-antd/date-picker';
import { NzTimePickerModule } from 'ng-zorro-antd/time-picker';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { PeticionService } from './petition.service';
import { Country, Priority, ServiceTypeOption, DataType, DataRetention } from '@shared-types';
import { forkJoin, take } from 'rxjs';
import { SortAlphaPipe} from '@shared-ui';
import { DynamicPetitionFormComponent } from '@shared-ui';


@Component({
  selector: 'ui-fb-petition',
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
    SortAlphaPipe,
    DynamicPetitionFormComponent
  ],
  templateUrl: './petition.component.html',
  styleUrls: ['./petition.component.scss']
})
export class PetitionComponent implements OnInit {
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
      priority: [null, Validators.required],
      identifier: [null],
      serviceType: [null, Validators.required],
      dataType: [null, Validators.required],
      phonePrefix: [null, Validators.required],
      phoneNumber: [null, Validators.required],
      startDate: [null, Validators.required],
      startTime: [null, Validators.required],
      endDate: [null, Validators.required],
      endTime: [null, Validators.required]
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
      priority: this.data.PRIORITY_ID,
      identifier: this.data.REQUEST_NUMBER,
      serviceType: this.data.IN_FIELD_TYPE_VALUE,
      dataType: this.data.IN_FIELD_TYPE_SHOW,
      phonePrefix: this.data.PROCEDURE_NUMBER,
      phoneNumber: this.data.RDHI_STATE,
      startDate: this.data.START_DATE,
      startTime: this.data.START_HOUR,
      endDate: this.data.END_DATE,
      endTime: this.data.END_HOUR,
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
