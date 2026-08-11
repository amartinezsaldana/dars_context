import { DataRetention, TableColumn } from "@shared-types";
import { genericSortFn } from "@shared-ui";

export const DATA_RETENTION_COLUMNS: TableColumn<DataRetention>[] = [
  { key: 'RDHI_STATE', name: 'Estado de monitorización', width: '60px', isDate: false,  columnResize: true, visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('RDHI_STATE'), sortDirections: ['ascend', 'descend', null],
    isState: true,
    hasTooltip: true,
    tooltipKey: 'HI_STATE_SHOW',
    isSelectable: true
   },
  {
    key: 'HI_STATE_SHOW', name: 'Estado de monitorización Tooltip', width: '60px', isDate: false, columnResize: true, visible: false, sortable: true,
    sortOrder: null,
    sortFn: null,
    sortDirections: [],
    isTooltip: true
  },
  { key: 'FLOW_STATE_ID', name: 'Estado',width: '60px', isDate: false,  columnResize: true, visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('FLOW_STATE_ID'), sortDirections: ['ascend', 'descend', null],
    isState: true,
    tooltipKey: 'FLOW_STATE_SHOW',
    hasTooltip: true,
    isSelectable: true
   },
  { key: 'DOWNLOAD_STATUS_ID', name: 'Ficheros descargados',width: '100px', isDate: false,  columnResize: true, visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('DOWNLOAD_STATUS_ID'), sortDirections: ['ascend', 'descend', null],
    isState: true,
    tooltipKey: 'DOWNLOAD_STATUS_SHOW',
    hasTooltip: true,
    isSelectable: true
   },
  { key: 'READABLE_COD_GRUPO', name: 'Código de Grupo',width: '100px', isDate: false,  visible: true, sortable: false, sortOrder: null, sortFn: genericSortFn('READABLE_COD_GRUPO'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'PROCEDURE_NUMBER', name: 'Nº procedimiento',width: '100px', isDate: false,  visible: true, sortable: false, sortOrder: null, sortFn: genericSortFn('PROCEDURE_NUMBER'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'INPUT_FIELD_VALUE', name: 'Dato Aportado',width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('INPUT_FIELD_VALUE'), sortDirections: ['ascend', 'descend', null], isSelectable: true},
  { key: 'CR_PREALTA', name: 'Petición',width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('CR_PREALTA'), sortDirections: ['ascend', 'descend', null],
    isState: false,
    tooltipKey: 'CATALOGUE_REQUEST_SHOW',
    hasTooltip: true,
    isSelectable: true
  },
  { key: 'REQUEST_NUMBER', name: 'DR ID',width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('REQUEST_NUMBER'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'CREATION_DATE', name: 'Fecha de creación',width: '100px', isDate: true,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('CREATION'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'START_DATE', name: 'Fecha de inicio',width: '100px', isDate: true,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('START'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'END_DATE', name: 'Fecha de fin',width: '100px', isDate: true,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('END'), sortDirections: ['ascend', 'descend', null],  isSelectable: true },
  { key: 'WARRANT_DOCUMENT_DATE', name: 'Fecha del mandamiento',width: '100px', isDate: true,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('WARRANT_DOCUMENT'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'CSP_SHOW', name: 'Operadora', visible: true,width: '100px', isDate: false,  sortable: true, sortOrder: null, sortFn: genericSortFn('CSP_SHOW'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'IN_FIELD_TYPE_SHOW', name: 'Tipo de Dato Aportado',width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('IN_FIELD_TYPE_SHOW'), sortDirections: ['ascend', 'descend', null], isSelectable: true},
  { key: 'USER_NAME', name: 'Creada por Usuario',width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('USER_NAME'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'PROCEDURE_NUMBER', name: 'Nº mandamiento judicial',width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('PROCEDURE_NUMBER'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'INCIDENCE_COUNT', name: 'Inci.', visible: true,width: '100px', isDate: false,  sortable: false, sortOrder: null, sortFn: genericSortFn('INCIDENCE_COUNT'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'ORIGINAL_WARRANT', name: 'Original Mandamiento',width: '100px', isDate: false,  visible: true, sortable: false, sortOrder: null, sortFn: genericSortFn('ORIGINAL_WARRANT'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'PRIORITY_DESC', name: 'Prioridad', visible: true,width: '100px', isDate: false,  sortable: true, sortOrder: null, sortFn: genericSortFn('PRIORITY_DESC'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'NUM_REF_INTERNA', name: 'Nº referencia interna',width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('NUM_REF_INTERNA'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'WARRANT_CREATION_DATE', name: 'Fecha de creación del mandamiento',width: '100px', isDate: true,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('WARRANT_CREATION'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'REQUEST_STATUS_SHOW', name: 'Estado solicitado', columnResize: true,width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('REQUEST_STATUS_SHOW'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  { key: 'NIV', name: 'N.I.V.', columnResize: true,width: '100px', isDate: false,  visible: true, sortable: true, sortOrder: null, sortFn: genericSortFn('NIV'), sortDirections: ['ascend', 'descend', null], isSelectable: true },
  // {
  //   key: 'CATALOGUE_REQUEST_SHOW', name: 'CATALOGUE_REQUEST_SHOW', columnResize: false, visible: true, sortable: true,
  //   sortOrder: null,
  //   sortFn: null,
  //   sortDirections: [],
  //   isSelectable: false
  // },
];



