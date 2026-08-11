import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';

import { NzResizableModule, NzResizeEvent } from 'ng-zorro-antd/resizable';
import { NzTableModule } from 'ng-zorro-antd/table';

@Component({
  standalone: true,
  selector: 'ui-resizable-table',
  imports: [NzResizableModule, NzTableModule, CommonModule],
  template: `
    <nz-table #basicTable [nzData]="listOfData" (nzQueryParams)="onQueryParamsChange($event)">
      <thead>
        <tr>
          <th
            nzShowCheckbox
              nz-resizable
              [nzWidth]="checkColumnWidth"
          >
            <nz-resize-handle nzDirection="right">
              <div class="resize-trigger"></div>
            </nz-resize-handle>
          </th>
          <ng-container *ngFor="let col of cols">
            <th
              *ngIf="col.width"
              [nzColumnKey]="col.title"
              nz-resizable
              nzPreview
              [nzWidth]="col.width"
              [nzMinWidth]="60"
              (nzResizeStart)="resizing = true"
              [class.pointer-events-none]="resizing"
              (nzResizeEnd)="onResize($event, col.title)"
            >
              {{ col.title }}
              <nz-resize-handle nzDirection="right">
                <div class="resize-trigger"></div>
              </nz-resize-handle>
            </th>
          </ng-container>
          <th class="dummy-cell"></th>
        </tr>
      </thead>
      <tbody>
        <tr *ngFor="let data of basicTable.data">
          <td
            nzShowCheckbox
          ></td>
          <td>{{ data.name }}</td>
          <td>{{ data.age }}</td>
          <td>{{ data.address }}</td>
          <td class="dummy-cell"></td>
        </tr>
      </tbody>
    </nz-table>
  `,
  styles: [
    `
      .nz-resizable-preview {
        border-width: 0;
        border-right-width: 1px;
      }
    `
  ]
})
export class ResizableTableComponent {
  checkColumnWidth = '61px';
  resizing = false;

  cols = [
    {
      title: 'Name',
      width: '180px'
    },
    {
      title: 'Age',
      width: '180px'
    },
    {
      title: 'Address',
      width: '200px'
    },
  ];

  listOfData = [
    {
      key: '1',
      name: 'John Brown',
      age: 32,
      address: 'New York No. 1 Lake Park'
    },
    {
      key: '2',
      name: 'Jim Green',
      age: 42,
      address: 'London No. 1 Lake Park'
    },
    {
      key: '3',
      name: 'Joe Black',
      age: 32,
      address: 'Sidney No. 1 Lake Park'
    }
  ];

  // onResize({ width }: NzResizeEvent, col: string): void {
  //   this.cols = this.cols.map(e => (e.title === col ? { ...e, width: `${width}px` } : e));
  // }

  onResize(event: NzResizeEvent, field: string): void {
    const col = this.cols.find(col => col.title === field);
    if(col)
      col.width = `${event.width}px`;
    this.resizing = false;
  }

  onQueryParamsChange(params: any) {
    alert('Sort is being triggered')
  }
}
