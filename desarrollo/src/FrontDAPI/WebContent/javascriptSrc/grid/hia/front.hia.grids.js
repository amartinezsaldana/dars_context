
/*Funcion para recuperar la configuracion de las columnas del grid */
front.duplicateReqColumnModel = function getDuplicateGridDataColumns(){
	var columnModel = 
		[
		 {
			 text: front.multilanguage.gridDuplicated.column_monitoring_state[front.language],
			 dataIndex: 'STATUS',
			 sortable: false,
			 align: 'center',
			 filter: {
			 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'list',
				 options: [ [2,'Editando'], [3,'Enviado al Administrador'], [4,'Visto por Administrador'] ,[5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var rdhiStatusId = record.get('STATUS');
				 metadata.css = 'rdhiStatus_'+rdhiStatusId;
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_dr_id[front.language],
			 dataIndex: 'REQUEST_NUMBER',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 width: '25%',
			 filter:  {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_creation_date[front.language],
			 dataIndex: 'CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 width: '20%',
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_state[front.language],
			 dataIndex: 'FLOW_STATE',
			 sortable: false,
			 align:'center',
			 width: 65,
			 hidden: false,
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'list',
				 options: [[0,'Borrador'], [1,'Enviado'], [2,'Activo'], [3,'Respuesta Incompleta Recibida'], [4,'Respuesta Completa Recibida'], [5,'Cerrado'], [6,'Cancel Enviado'], [7,'Cerrado (Cancelado)'], [8,'Cerrado (Error)'],[11,'Cerrado (Rechazado)']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var flowState = record.get('FLOW_STATE_SHOW').replace(/\s+/g, '');
				 flowState = flowState.replace('(','');
				 flowState = flowState.replace(')','');
				 metadata.tdAttr = 'data-qtip="'+record.get('FLOW_STATE_SHOW')+'" ';
				 metadata.css = flowState.toLowerCase()+'RequestState';
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_data_type[front.language],
			 dataIndex: 'INPUT_FIELD_SHOW',
			 sortable: true,
			 align: 'center',
			 width: '20%',
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var input = record.get('INPUT_FIELD_SHOW');
				 metadata.tdAttr = 'data-qtip="'+input+'" ';
				 return value;
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_input_data[front.language],
			 dataIndex: 'DATO_APORTADO',
			 sortable: false,
			 align: 'center',
			 width: '20%',
			 hidden: false,
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var input = record.get('DATO_APORTADO');
				 metadata.tdAttr = 'data-qtip="'+input+'"';				 
				 return value;
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_warrant_number[front.language],
			 dataIndex: 'WARRANT_NUMBER',
			 sortable: true,
			 align: 'center',
			 width: '20%',
			 //hidden: true,
			 filter:  {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_cr_petition[front.language],
			 dataIndex: 'CR_DESCRIPTION',
			 sortable: false,
			 align:'center',
			 width: '13%',
			 hidden: false,
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var cspShow = record.get('CR_DESCRIPTION');				
				 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				 return value;
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_csp[front.language],
			 dataIndex: 'CSP_DESC',
			 sortable: true,
			 align:'center',
			 width: '18%',
			 hidden: false,
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var cspShow = record.get('CSP_DESC');				
				 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				 return value;
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_proc_number[front.language],
			 dataIndex: 'PROCEDURE_NUMBER',
			 sortable: true,
			 align: 'center',
			 width: '18%',
			 hidden: false,
			 filter:  {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 },
		
		 {
			 text: front.multilanguage.gridDuplicated.column_court[front.language],
			 dataIndex: 'COURT',
			 sortable: true,
			 align:'center',
			 width: '25%',
			 hidden: false,
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var cspShow = record.get('COURT');				
				 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				 return value;
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_province[front.language],
			 dataIndex: 'PROVINCE',
			 sortable: true,
			 align:'center',
			 width: '10%',
			 hidden: false,
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_town[front.language],
			 dataIndex: 'TOWN',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 width: '10%',
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 },
		 {
			 text:  front.multilanguage.gridDuplicated.column_user[front.language],
			 dataIndex: 'USER_NAME',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 },
		 {
			 text: front.multilanguage.gridDuplicated.column_start_date[front.language],
			 dataIndex: 'REQ_START_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: true,
			 width: '20%',
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 {
			 text:  front.multilanguage.gridDuplicated.column_end_date[front.language],
			 dataIndex: 'REQ_END_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: true,
			 width: '20%',
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 {
			 text:  front.multilanguage.gridDuplicated.column_warrant_date[front.language],
			 dataIndex: 'WARRANT_DOCUMENT_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 width: '20%',			 
			 format: 'd/m/Y',
			 filter: {
				 dbTable: 'DUPLICATED_REQ_DATA_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 }
		 ];

	return columnModel;
};

/*Definicion del plugin de filtrado para el grid*/
front.gridFilter = function getFilterPlugin(){

	plugins = Ext.create('Ext.grid.filters.Filters',{
		pluginId: 'frontPluginGridId',
		menuFilterText : 'Filtros'});

	return plugins;
};

/**
 * Custom grid que será el padre de todos los grids de aqui a futuro, se configurara dinamicamente haciendo uso de las 
 * configuraciones predefinidas en este mismo js como el columnModel, filtros etc...
 */
Ext.define('front.customGrid', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
		var grid = this;
		/*Solucion para los problemas de visualizacion de los Qtip*/
		if(Ext.isIE9) {
			Ext.override(Ext.layout.container.Auto, {
				measureContentWidth: function() {
					var width = this.callParent(arguments);
					return ++width;
				}
			});
		}

		Ext.apply(grid, {
			plugins: front.gridFilter(),
			reserveScrollbar: true,
			collapsible: false,
			autoScroll: true,
			loadMask: true,
			/*Utilizamos la propiedad enableTextSelection, para permitir a los
			usuarios seleccionar texto de las filas del grid*/
			viewConfig: {
				enableTextSelection: true
			},
			emptyText: 'No hay datos para mostrar',
			columns: front.duplicateReqColumnModel()
		});
		grid.callParent(arguments);
	}
});


/**
 * Funcion para inicializar el grid de peticiones duplicadas que existen para una peticion de Conservacion de datos.
 * @param form
 * @returns
 */
function getGridDuplicates(reqNumber){

	var store = Ext.create('front.drDuplicatedStore',{
		customAttr:{
			filterReqNumber: reqNumber
		}
	});
	var toolbar = Ext.create('Ext.PagingToolbar', {
		store: store,
		displayInfo: true
	});
	var grid = Ext.create('front.customGrid',{
		itemId: 'duplicateGrid',
		title: front.multilanguage.gridDuplicated.titleGrid[front.language],
		autoSizeColumn : true,
		store: store,
		bbar: toolbar
	});
	return grid;
}