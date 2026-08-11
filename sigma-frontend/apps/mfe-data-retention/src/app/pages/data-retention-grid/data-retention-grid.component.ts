import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';

import { NzButtonModule } from 'ng-zorro-antd/button';

import { NzPageHeaderModule } from 'ng-zorro-antd/page-header';
import { CustomDatePipe, FontAwesomeIconsModule, PetitionHistoricComponent, TablePageLayoutComponent, PageHeaderComponent } from '@shared-ui';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { NzSpaceModule } from 'ng-zorro-antd/space';
import { NzDropDownModule } from 'ng-zorro-antd/dropdown';
import { NzCheckboxModule } from 'ng-zorro-antd/checkbox';
import { FormsModule } from '@angular/forms';
import { AgGridAngular } from 'ag-grid-angular';
import { AllCommunityModule, GridOptions, ModuleRegistry, GridReadyEvent, GridApi, type ColDef } from 'ag-grid-community';
import { NzIconModule } from 'ng-zorro-antd/icon';
import { DataRetentionService } from '@shared-services';
import { NzModalService } from 'ng-zorro-antd/modal';
import { DataRetention, TableColumn } from '@shared-types';
import { DATA_RETENTION_COLUMNS } from '../../services/data-retention-table.config';
import { IconProp } from '@fortawesome/fontawesome-svg-core';
import { AiChatbotComponent } from '@shared-widgets';

import { StateCellRendererComponent } from '../../components/state-cell-renderer/state-cell-renderer.component';
import { ActionCellRendererComponent } from '../../components/action-cell-renderer/action-cell-renderer.component';
import { STATE_ICONS } from '../../config/state-icons.config';
import { DataRetentionHelperService } from '../../services/data-retention-helper.service';


// 👇 registra todos los módulos de Community (sorting, filtering, resizing, etc.)
ModuleRegistry.registerModules([AllCommunityModule]);

@Component({
  selector: 'data-retention-data-retention-grid',
  standalone: true,
  imports: [
    CommonModule,
    NzButtonModule,
    AgGridAngular,
    NzPageHeaderModule,
    NzSelectModule,
    NzSpaceModule,
    NzDropDownModule,
    NzCheckboxModule,
    FontAwesomeIconsModule,
    NzIconModule,
    FormsModule,
    TablePageLayoutComponent,
    AiChatbotComponent,
    PageHeaderComponent
],
  templateUrl: './data-retention-grid.component.html',
  styleUrl: './data-retention-grid.component.scss',
})
export class DataRetentionGridComponent implements OnInit{
    title = 'Conservación de datos';
    gridApi!: GridApi;
    
    rowData: DataRetention[] = [];

    columnDefs: ColDef[] = [];

    customDatePipe = new CustomDatePipe();
  
    defaultColDef: ColDef = {
      sortable: true,
      filter: false,
      resizable: true,
      minWidth: 100
    };

    gridOptions: GridOptions = {
      columnDefs: this.columnDefs,
      suppressHorizontalScroll: false,
      suppressMovableColumns: false,
      suppressSetFilterByDefault: false,
      suppressAggFilteredOnly: true,
      suppressAggFuncInHeader: true,
      suppressMultiSort: true,
      enableFilterHandlers: false,
      defaultColDef: this.defaultColDef,
      rowSelection: 'multiple',
      animateRows: true,
      pagination: true,            
      paginationPageSize: 30,  
      paginationPageSizeSelector: [10, 20, 30, 50, 100],
      context: { componentParent: this },
    };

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

    allData: Array<DataRetention & { [key: string]: any }> = [];

    columns = DATA_RETENTION_COLUMNS;
    
    constructor(
      private readonly dataRetentionService: DataRetentionService,
      private readonly dataRetentionHelperService: DataRetentionHelperService,
      private readonly modal: NzModalService
    ) {}
  
    ngOnInit(): void {
      this.initColumns();
      this.loadData();
    }
    private initColumns(): void {
      this.columnDefs = DATA_RETENTION_COLUMNS
        .map((col: TableColumn<any>): ColDef => {
          const colDef: ColDef = {
            field: col.key,
            headerName: col.name,
            hide: !col.visible,
            resizable: col.columnResize,
            width: parseInt(col.width || '100', 10), 
            minWidth: 50,
            sortable: col.sortable,
            tooltipValueGetter: (params) => col.tooltipKey ? params.data[col.tooltipKey] : '',
            tooltipField: col.tooltipKey ? col.tooltipKey : undefined
          };

          if (col.isState) {
            colDef.cellRenderer = StateCellRendererComponent; 
          }

          if (col.isDate) {
            colDef.valueFormatter = (params) => {
              const value = this.customDatePipe.transform(params.value, 'short');
              return value || ''; 
            };
          }

          return colDef;
        });

      this.columnDefs.push({
        field: 'actions',
        headerName: 'Acciones',
        pinned: 'right',
        hide: false,
        filter: false,
        sortable: false,
        lockPosition: true,
        suppressMovable: true,
        width: 140,
        resizable: false,
        cellRenderer: ActionCellRendererComponent
      });
    }
  
    loadData() {
      this.dataRetentionService.getDataRetentions().subscribe(response => {

        this.rowData = response.registros;
        this.allData = response.registros.map(r => ({ ...r, checked: false }));
        this.applyFilter();
  
        this.columns = this.columns.map(col => ({
          ...col,
          visible: col.visible ?? true 
        }));
      });
    }

    onStatusChange(status: string): void {
      this.selectedStatus = status;
      this.applyFilter();
    }

    gridReady(event: GridReadyEvent) {
      this.gridApi = event.api;
    }
    
    toggleColumn(field: string) {
      if (!this.gridApi || !field) return;
  
      const colState = this.gridApi.getColumnState().find(c => c.colId === field);
      if (colState) {
        this.gridApi.setColumnsVisible([field], colState.hide ?? false);
      }
    }
  
    isColumnVisible(field: string): boolean {
      if (!this.gridApi || !field) return true;
  
      const colState = this.gridApi.getColumnState().find(c => c.colId === field);
      return colState ? !colState.hide : true;
    }

    getStateIcon(columnKey: string, value: number): IconProp {
      return STATE_ICONS[columnKey]?.[value]?.icon;
    }
  
    getStateClass(columnKey: string, value: number): string {
      return STATE_ICONS[columnKey]?.[value]?.class || '';
    }
  
    applyFilter(): void {
      if (this.selectedStatus === 'all') {
        this.rowData  = [...this.allData];
      } else {
        this.rowData  = this.allData.filter(row => {
          console.log(row.RDHI_STATE);
          switch (this.selectedStatus) {
            case 'draft':     return row.RDHI_STATE === 1;
            case 'closed':    return row.RDHI_STATE === 2;
            case 'pending':   return row.RDHI_STATE === 3 || row.RDHI_STATE === 4;  
            case 'processed': return row.RDHI_STATE === 5;
            case 'rejected':  return row.RDHI_STATE === 6;
            case 'active':    return row.RDHI_STATE === 7;
            default: return true;
          }
        });
      }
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