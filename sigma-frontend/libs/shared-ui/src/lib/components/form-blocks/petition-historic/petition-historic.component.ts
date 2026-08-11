import { Component, Inject, OnInit} from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { PetitionHistory } from '@shared-types';
import { NzCardModule } from 'ng-zorro-antd/card';
import { NzTableModule } from 'ng-zorro-antd/table';
import { NzSpinModule } from 'ng-zorro-antd/spin';
import { PetitionHistoryService } from '@shared-services';

import { NzModalRef, NZ_MODAL_DATA } from 'ng-zorro-antd/modal';
import { ColumnResizeDirective, CustomDatePipe } from '@shared-ui';
import { NzResizableModule } from 'ng-zorro-antd/resizable';

@Component({
  selector: 'ui-fb-petition-historic',
  standalone: true,
  imports: [
    CommonModule,
    NzCardModule,
    NzTableModule,
    NzSpinModule,
    CustomDatePipe,
    ColumnResizeDirective,
    NzResizableModule
  ],
  templateUrl: './petition-historic.component.html',
  styleUrl: './petition-historic.component.scss',
})

export class PetitionHistoricComponent implements OnInit {
  loading = true;
  historic: PetitionHistory[] = [];

  constructor(
    private readonly modalRef: NzModalRef<PetitionHistoricComponent>,
    private readonly petitionHistoryService: PetitionHistoryService,
    // private readonly datePipe: DatePipe,
    // 👇 así recoges lo que pasaste en nzData
    // OJO: aquí tienes que tipar con any o la interfaz que uses
    @Inject(NZ_MODAL_DATA) public modalData: { requestNumber: string }
  ) {}

  ngOnInit(): void {
    this.petitionHistoryService.getPetitionHistory(this.modalData.requestNumber).subscribe({
      next: (res) => {
        this.historic = res;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error al cargar histórico', err);
        this.loading = false;
      }
    });
  }


  close(): void {
    this.modalRef.destroy();
  }
}
