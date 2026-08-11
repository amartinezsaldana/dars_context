import { Component, ElementRef, Input, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NzTableModule  } from 'ng-zorro-antd/table';
import { NzBreadCrumbModule } from 'ng-zorro-antd/breadcrumb';
import { NzButtonModule } from 'ng-zorro-antd/button';
import { NzDescriptionsModule } from 'ng-zorro-antd/descriptions';
import { NzPageHeaderModule } from 'ng-zorro-antd/page-header';
import { NzSpaceModule } from 'ng-zorro-antd/space';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { DataRetentionService } from '@shared-services';
import { DataRetention, TableColumn } from '@shared-types';
import { NzResizableModule } from 'ng-zorro-antd/resizable';
import { TablePageLayoutComponent, ColumnResizeDirective, CustomDatePipe, FontAwesomeIconsModule, PageHeaderComponent } from '@shared-ui';
import { ResizableModule } from 'angular-resizable-element';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { FormsModule } from '@angular/forms';
import { NzCheckboxModule } from 'ng-zorro-antd/checkbox';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { DATA_RETENTION_COLUMNS } from '../../services/data-retention-table.config';
import { NzModalModule, NzModalService } from 'ng-zorro-antd/modal';

import { NzTooltipDirective } from "ng-zorro-antd/tooltip";
import { FontAwesomeModule } from '@fortawesome/angular-fontawesome';
import { IconProp } from '@fortawesome/fontawesome-svg-core';
import { RouterModule } from '@angular/router';
import { STATE_ICONS } from '../../config/state-icons.config';
import { DataRetentionHelperService } from '../../services/data-retention-helper.service';



@Component({
  selector: 'data-retention-data-retention-page',
  standalone: true,
  imports: [
    CommonModule,
    NzTableModule,
    TablePageLayoutComponent,
    NzButtonModule,
    NzDescriptionsModule,
    NzPageHeaderModule,
    NzSpaceModule,
    NzBreadCrumbModule,
    NzSelectModule,
    NzResizableModule,
    ResizableModule,
    ColumnResizeDirective,
    CustomDatePipe,
    NzDropDownModule,
    NzCheckboxModule,
    FormsModule,
    NzIconModule,
    NzModalModule,
    NzTooltipDirective,
    FontAwesomeModule,
    FontAwesomeIconsModule,
    RouterModule,
    NzModalModule,
    PageHeaderComponent
],
  templateUrl: './data-retention-list.component.html',
  styleUrl: './data-retention-list.component.scss',
})

export class DataRetentionListComponent implements OnInit {
  @Input() resizeEdges = { right: true };
  @ViewChild('dataRetetionTable', { static: true }) tableRef!: ElementRef<HTMLTableElement>;


  title = 'Conservación de datos';
  dataSet: Array<DataRetention & { [key: string]: any }> = [];
  allData: Array<DataRetention & { [key: string]: any }> = [];

  toggleColumnMenu = false;
  
  rowData = [
    { make: 'Toyota', model: 'Celica', price: 35000 },
    { make: 'Ford', model: 'Mondeo', price: 32000 },
    { make: 'Porsche', model: 'Boxster', price: 72000 }
  ];

  selectedStatus: string = 'all';
  status = [
    { value: 'all', label: 'Todas'},
    { value: 'pending', label: 'Pendientes'},
    { value: 'processed', label: 'Tramitados'},
    { value: 'active', label: 'Activas'},
    { value: 'rejected', label: 'Rechazadas'},
    { value: 'closed', label: 'Cerradas'},
    { value: 'draft', label: 'Borrador'},
  ]
  columns = DATA_RETENTION_COLUMNS;

  resizing = false;

  constructor(
    private readonly dataRetentionService: DataRetentionService,
    private readonly dataRetentionHelperService: DataRetentionHelperService,
    private readonly modal: NzModalService
  ) {}

  ngOnInit(): void {
    this.loadData();
  }

  loadData() {
    this.dataRetentionService.getDataRetentions().subscribe(response => {
      this.allData = response.registros.map(r => ({ ...r, checked: false }));
      this.applyFilter();

      this.columns = this.columns.map(col => ({
        ...col,
        visible: col.visible
      }));
    });
  }

  onDownload(row: DataRetention): void {
    console.log("Descargar", row);
    // aquí lógica para descargar
  }

  onStatusChange(status: string): void {
    this.selectedStatus = status;
    this.applyFilter();
  }

  applyFilter() {
    this.dataSet = this.dataRetentionHelperService.applyFilter(this.allData, this.selectedStatus);
  }

  onShare(_t94: DataRetention&{ [key: string]: any; }) {
    throw new Error('Method not implemented.');
  }
  onArchive(_t94: DataRetention&{ [key: string]: any; }) {
    throw new Error('Method not implemented.');
  }
  onDuplicate(_t94: DataRetention&{ [key: string]: any; }) {
    throw new Error('Method not implemented.');
  }

  onColumnsChange(cols: TableColumn<DataRetention>[]) {
    this.columns = [...cols];
  }

  getStateIcon(columnKey: string, value: number): IconProp {
    return STATE_ICONS[columnKey]?.[value]?.icon;
  }

  getStateClass(columnKey: string, value: number): string {
    return STATE_ICONS[columnKey]?.[value]?.class || '';
  }

  openDataRetentionDetail(row: DataRetention): void {
    this.dataRetentionHelperService.openDetail(this.modal, row);
  }

  openPetitionHistoric(row: DataRetention): void {
    this.dataRetentionHelperService.openHistoric(this.modal, row);  
  }
  
  createDataRetentionForm(): void {
    this.dataRetentionHelperService.openCreate(this.modal);
  }

  editDataRetentionDetail(row: DataRetention): void {
    this.dataRetentionHelperService.openEdit(this.modal, row);
  }
}