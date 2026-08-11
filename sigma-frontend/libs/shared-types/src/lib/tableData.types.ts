import { Observable } from 'rxjs';
import { NzTableSortFn, NzTableSortOrder, NzTableFilterList, NzTableFilterFn } from "ng-zorro-antd/table";

// Modelo de datos
export interface TableData {
  COUNTRY_ID: number;
  PROVINCE_ID: number;
  PROVINCE_NAME: string;
  PROVINCE_CODE: string;
}

// Respuesta del endpoint
export interface TableDataResponse {
  registros: TableData[];
  totalCount: number;
}

// Interfaz del servicio
export interface ITableDataService {
  getTableData(): Observable<TableDataResponse>;
}

export interface ColumnTooltip {
  tooltipKey: string;
  isTooltip: boolean;
  hasTooltip: boolean;
}

export interface TableColumnType {
  type: 'state' | 'tooltip' | 'actions' | 'date' | null;
}

export interface TableColumn<T = any> {
  key: string;
  name: string;
  width?: string;
  minWidth?: number;
  maxWidth?: number;
  isDate?: boolean;
  visible?: boolean;
  sortable?: boolean ; 
  nzAlign?: 'left' | 'right' | null;
  columnResize?: boolean;
  sortOrder: NzTableSortOrder | null;
  sortFn: NzTableSortFn<T> | null;
  listOfFilter?: NzTableFilterList;
  filterFn?: NzTableFilterFn<T> | null;
  filterMultiple?: boolean;
  sortDirections: NzTableSortOrder[];
  isTooltip?: boolean;  
  hasTooltip?: boolean;
  tooltipKey?: string;
  isState?: boolean; 
  isSelectable?: boolean;
}

// 🔹 Propiedades mínimas obligatorias
export interface TableColumnBase {
  key: string;         // campo en el modelo de datos
  name: string;        // nombre visible en cabecera
}

// // 🔹 Configuración visual/UI
// export interface TableColumnUI {
//   width?: string;
//   minWidth?: number;
//   maxWidth?: number;
//   visible?: boolean;
//   columnResize?: boolean;
//   nzAlign?: 'left' | 'right' | null;
//   isSelectable?: boolean;
// }

// // 🔹 Tipado semántico de columna
// export type TableColumnType = 'state' | 'tooltip' | 'actions' | 'date' | 'text' | null;

// export interface TableColumnKind {
//   type?: TableColumnType;
//   tooltipKey?: string;   // solo aplica si type === 'tooltip'
// }

// // 🔹 Sorting y filtering
// export interface TableColumnSortFilter<T = any> {
//   sortable?: boolean;
//   sortOrder?: NzTableSortOrder | null;
//   sortFn?: NzTableSortFn<T> | null;
//   sortDirections?: NzTableSortOrder[];

//   listOfFilter?: NzTableFilterList;
//   filterFn?: NzTableFilterFn<T> | null;
//   filterMultiple?: boolean;
// }

// // 🔹 Interfaz final compuesta
// export type TableColumn<T = any> =
//   TableColumnBase &
//   Partial<TableColumnUI> &
//   Partial<TableColumnKind> &
//   Partial<TableColumnSortFilter<T>>;
