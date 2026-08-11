import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ICellRendererAngularComp } from 'ag-grid-angular';
import { ICellRendererParams } from 'ag-grid-community';
import { NzSpaceModule } from 'ng-zorro-antd/space';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzIconModule } from 'ng-zorro-antd/icon';

@Component({
  selector: 'data-retention-action-cell-renderer',
  standalone: true,
  imports: [
    CommonModule,
    NzSpaceModule,
    NzButtonModule,
    NzIconModule,
   ],
  templateUrl: './action-cell-renderer.component.html',
  styleUrl: './action-cell-renderer.component.scss',
})

export class ActionCellRendererComponent implements ICellRendererAngularComp {
  data: any;
  params!: ICellRendererParams & { context?: any };

  agInit(params: ICellRendererParams): void {
    this.params = params;
    this.data = params.data;
  }

  refresh(): boolean {
    return false;
  }

  edit() {
    this.params.context.componentParent.editDataRetentionDetail(this.data);
  }

  view() {
    this.params.context.componentParent.openDataRetentionDetail(this.data);
  }

  history() {
    this.params.context.componentParent.openPetitionHistoric(this.data);
  }

  download() {
    this.params.context.componentParent.onDownload(this.data);
  }
}

