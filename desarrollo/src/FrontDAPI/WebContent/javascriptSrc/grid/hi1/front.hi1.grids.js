/**Funcion custom para la ordenacion de las columnas del grid de duplicados de hi1*/
//front.orderColumnFnc =  function() {
////console.log('prueba override ordenacion');
//var me = this;
//me.sortState = me.sortState === 'ASC' ? 'DESC' : 'ASC';
//var grid = me.up('tablepanel'); 
//var dataStore = grid.store;
//var field = this.getSortParam();
//var table = this.sortTable;
//var property = table +'.'+field;
//dataStore.sort({
//property: property,
//direction: me.sortState,
//mode : grid.multiColumnSort ? 'multi' : 'replace'
//});
//};
/**-----------------------------------------------------*/

/*Funcion para recuperar la configuracion de las columnas del grid */
front.duplicateHi1ReqColumnModel = function getDuplicateHi1GridDataColumns(){
	var columnModel = 
		[
		 {
			 //sortTable: 'HI1_REQUESTS',			
			 text: "Estado",
			 dataIndex: 'HI_STATE_ID',				
			 sortable: true,
			 align:'center',
			 width: 75,
			 hidden: false,
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'list',
				 options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var hiStatus = record.get('HI_STATE_ID');
				 var hiStatusShow = record.get('HI_STATE_SHOW');
				 metadata.tdAttr = 'data-qtip="'+hiStatusShow+'" ';
				 metadata.css = 'rdhiStatus_'+hiStatus;
				 if(front.globalVariables.isAPI==='false'){
					//0003126: [Gaita] Cambiar filtro de estados para que modificaci�n por rechazo solo aparezca en gaita
						columnIndexNumber = this.visibleColumnManager.getHeaderByDataIndex('HI_STATE_ID').fullColumnIndex;
						this.columnManager.columns[columnIndexNumber].filter.options.push([10, 'Modificaci&oacute;n enviada a Admin']);
						this.columnManager.columns[columnIndexNumber].filter.options.push([11, 'Modificaci&oacute;n Confirmada']);
						this.columnManager.columns[columnIndexNumber].filter.options.push([12, 'Modificaci&oacute;n Rechazada']);
					}
			 },
			 //FIXME cambiar por un override de la columna, para pasar como parametro la tabla a backend.
//			 sort: function() {
//				 //console.log('prueba override ordenacion');
//				 var me = this;
//				 me.sortState = me.sortState === 'ASC' ? 'DESC' : 'ASC';
//				 var grid = me.up('tablepanel'); 
//				 var dataStore = grid.store;
//				 var field = this.getSortParam();
//				 var table = this.sortTable;
//				 var property = table +'.'+field;
//				 dataStore.sort({
//					 property: property,
//					 direction: me.sortState,
//					 mode : grid.multiColumnSort ? 'multi' : 'replace'
//				 });
//			 }
		 },
		 {
			 text: "Integr.",
			 dataIndex: 'API_STATUS_ID',
			 sortable: false,
			 align:'center',
			 width: 65,
			 hidden: false,
			 //Deshabilita el menu para filtrar y ordenar
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'list',
				 options: [[1,'Ok'], [2,'Pendiente'], [3,'Error']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var apiStatus = record.get('API_STATUS_ID');
		    	 var cspStatusShow = '';
		    	 if( record.get('INT_CSP_MESSAGE')!='' && (record.get('CSP_STATUS_ID')==3 || record.get('CSP_STATUS_ID')==5)){
		    		 cspStatusShow = record.get('INT_CSP_MESSAGE');
		    	 }else{
		    		 cspStatusShow = record.get('CSP_STATUS_SHOW');
		    	 }
		    	 
		    	 var mcStatusShow = '';
		    	 if( record.get('INT_MC_MESSAGE')!='' && record.get('MC_STATUS_ID')==1){
		    		 mcStatusShow = record.get('INT_MC_MESSAGE');
		    	 }else{
		    		 mcStatusShow = record.get('MC_STATUS_SHOW');
		    	 }
		    	 
		    	 var wmsStatusShow = '';
		    	 if( record.get('INT_WMS_MESSAGE')!='' && record.get('WMS_STATUS_ID')==1){
		    		 wmsStatusShow = record.get('INT_WMS_MESSAGE');
		    	 }else{
		    		 wmsStatusShow = record.get('WMS_STATUS_SHOW');
		    	 }
				 var qtip = "<b>Estado Operadora: </b>"+cspStatusShow+"</br><b>Estado WMS: </b>"+wmsStatusShow+"</br><b>Estado Centro de Monitorizaci&oacute;n: </b>"+mcStatusShow;
				 metadata.tdAttr = 'data-qtip="'+qtip+'" ';
				 metadata.css = 'apiRequestsStatus_'+apiStatus;
			 }
		 },
		 {
			 //sortTable: 'HI1_REQUESTS',
			 text: "LI ID",
			 dataIndex: 'FINAL_LIID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 width: '23%',
			 filter:  {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string'
			 }
		 	//FIXME cambiar por un override de la columna, para pasar como parametro la tabla a backend.
//			 ,sort: function() {
//				 //console.log('prueba override ordenacion');
//				 var me = this;
//				 me.sortState = me.sortState === 'ASC' ? 'DESC' : 'ASC';
//				 var grid = me.up('tablepanel'); 
//				 var dataStore = grid.store;
//				 var field = this.getSortParam();
//				 var table = this.sortTable;
//				 var property = table +'.'+field;
//				 dataStore.sort({
//					 property: property,
//					 direction: me.sortState,
//					 mode : grid.multiColumnSort ? 'multi' : 'replace'
//				 });
//			 }
		 },
		 {
			 //sortTable: 'HI1_REQUESTS',
			 text: "Creado por </br> Usuario",
			 dataIndex: 'USER_NAME',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 fieldType: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 	//FIXME cambiar por un override de la columna, para pasar como parametro la tabla a backend.
//			 ,sort: function() {
//				 //console.log('prueba override ordenacion');
//				 var me = this;
//				 me.sortState = me.sortState === 'ASC' ? 'DESC' : 'ASC';
//				 var grid = me.up('tablepanel'); 
//				 var dataStore = grid.store;
//				 var field = this.getSortParam();
//				 var table = this.sortTable;
//				 var property = table +'.'+field;
//				 dataStore.sort({
//					 property: property,
//					 direction: me.sortState,
//					 mode : grid.multiColumnSort ? 'multi' : 'replace'
//				 });
//			 }
		 
		 },
		 {
			 //sortTable: 'HI1_REQUESTS',
			 text: "Tipo de Archivo",
			 dataIndex: 'HI1_FILE_TYPE_ID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 width: '15%',
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'list',
				 options: [[1,'Alta'], [2,'Prorroga'], [3,'Cese']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var hi1FileDesc = record.get('HI1_FILE_TYPE_DESC');
				 metadata.tdAttr = 'data-qtip="'+hi1FileDesc+'" ';
				 return hi1FileDesc;
			 }
			 //FIXME cambiar por un override de la columna, para pasar como parametro la tabla a backend.
//			 ,sort: function() {
//				 //console.log('prueba override ordenacion');
//				 var me = this;
//				 me.sortState = me.sortState === 'ASC' ? 'DESC' : 'ASC';
//				 var grid = me.up('tablepanel'); 
//				 var dataStore = grid.store;
//				 var field = this.getSortParam();
//				 var table = this.sortTable;
//				 var property = table +'.'+field;
//				 dataStore.sort({
//					 property: property,
//					 direction: me.sortState,
//					 mode : grid.multiColumnSort ? 'multi' : 'replace'
//				 });
//			 }
		 },
//		 {
//		 text: "N\u00ba referencia interna",
//		 dataIndex: 'NUM_REF_INTERNA',
//		 sortable: true,
//		 align: 'center',
//		 width: '20%',
//		 hidden: true,
//		 filter:  {
//		 dbTable: 'WARRANTS',
//		 type: 'string',
//		 fieldType: 'string',
//		 itemDefaults: {
//		 emptyText: ''
//		 }
//		 }
//		 },
//		 {
//		 text: "N\u00ba procedimiento",
//		 dataIndex: 'PROCEDURE_NUMBER',
//		 sortable: true,
//		 align: 'center',
//		 width: '18%',				
//		 hidden: true,
//		 filter:  {
//		 dbTable: 'PROCEDURES',
//		 type: 'string',
//		 fieldType: 'string',
//		 itemDefaults: {
//		 emptyText: ''
//		 }
//		 }
//		 },
//		 {
//		 text: "Original </br> Mandamiento",
//		 dataIndex: 'ORIGINAL_WARRANT_DATE',
//		 sortable: true,
//		 align:'center',
//		 hidden: false,
//		 filter: {
//		 //DBtable -> tabla sobre la que realizar el filtrado
//		 dbTable: 'WARRANTS',
//		 type: 'boolean',	
//		 noText: 'No',
//		 yesText: 'Si',
//		 defaultValue: null
//		 },
//		 renderer: function(value, metadata, record, rowIndex, colIndex, store)
//		 {
//		 //Comprobamos el valor de la fecha para devolver en el grid un si, en caso de que sea distinto de nulo, si no, devolveremos un no
//		 var originalWarrant = 'No';
//		 if(record.get('ORIGINAL_WARRANT_DATE')!=null){
//		 originalWarrant = 'Si';
//		 }					
//		 return originalWarrant;
//		 }
//		 },
//		 {
//		 text: "N\u00ba mandamiento judicial",
//		 dataIndex: 'WARRANT_ID_XML',
//		 sortable: true,
//		 align: 'center',
//		 width: '20%',
//		 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//		 hidden: true,
//		 filter:  {
//		 dbTable: 'WARRANTS',
//		 type: 'string',
//		 fieldType: 'string',
//		 itemDefaults: {
//		 emptyText: ''
//		 }
//		 }
//		 },
//		 {
//		 text: "Operadora",
//		 dataIndex: 'CSP_SHOW',
//		 sortable: true,
//		 align:'center',
//		 width: '13%',
//		 hidden: false,
//		 filter: {
//		 dbTable: 'CSPS',
//		 type: 'string',
//		 itemDefaults: {
//		 emptyText: ''
//		 }
//		 },
//		 renderer: function(value, metadata, record, rowIndex, colIndex, store)
//		 {
//		 var cspShow = record.get('CSP_SHOW');				
//		 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//		 return value;
//		 }
//		 },
		 {
			 text: "C&oacute;digo de Grupo",
			 dataIndex: 'READABLE_COD_GRUPO',
			 sortable: true,
			 align: 'center',
			 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			 width: '18%',
			 hidden: false,
			 filter:  {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 }
		 },
		 {
			 //sortTable: 'HI1_REQUESTS',
			 text: "Prioridad",
			 dataIndex: 'PRIORITY_ID',
			 sortable: true,
			 align:'center',
			 hidden: true,
			 filter: {
				 //DBtable -> tabla sobre la que realizar el filtrado
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'list',
				 options: [[0,'Normal'], [1,'Urgente']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var priorityShow = record.get('HI1_PRIORITY_DESC');				
				 metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
				 /*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
				  * ID que hacemos a trav�s del dataIndex del store del grid.*/
				 value=priorityShow;
				 return value;
			 }
		 },
		 {
			 //sortTable: 'HI1_REQUEST_TYPE',
			 text: "Peticion",
			 dataIndex: 'HI1_REQUEST_TYPE_ID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 width: '20%',
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'list',
				 options: [[1,'Email'], [2,'Internet'], [3,'Interceptacion Telefonica']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store){
				 var input = record.get('CR_SHOW');
				 var valueShow = record.get('HI1_REQUEST_TYPE_NAME');
				 metadata.tdAttr = 'data-qtip="'+input+'" ';
				 metadata.css = input.toLowerCase()+'CrShow';
				 return valueShow;
			 }
			 //FIXME cambiar por un override de la columna, para pasar como parametro la tabla a backend.
//			 ,sort: function() {
//				 //console.log('prueba override ordenacion');
//				 var me = this;
//				 me.sortState = me.sortState === 'ASC' ? 'DESC' : 'ASC';
//				 var grid = me.up('tablepanel'); 
//				 var dataStore = grid.store;
//				 var field = this.getSortParam();
//				 var table = this.sortTable;
//				 var property = table +'.'+field;
//				 dataStore.sort({
//					 property: property,
//					 direction: me.sortState,
//					 mode : grid.multiColumnSort ? 'multi' : 'replace'
//				 });
//			 }
		 },   
		 {
			 text: "Tipo de Dato Aportado",
			 dataIndex: 'INTERCEPTION_CRITERIA_ID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 width: '20%',
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'list',
				 options: [[524288,'Email'], [1048576,'Internet'], [1,'Fijo'],[2,'IMSI'], [4,'IMEI'], [8,'Movil']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var input = record.get('INPUT_FIELD_TYPE_VALUE');
				 metadata.tdAttr = 'data-qtip="'+input+'" ';
				 //metadata.css = input.toLowerCase()+'InputField';
				 return input;
			 }
		 },
		 {
			 //sortTable: 'HI1_INPUT_FIELD_VALUES',
			 text: "Dato Aportado",
			 dataIndex: 'INPUT_FIELD_VALUE',
			 sortable: true,
			 align: 'center',
			 width: '20%',
			 hidden: false,
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'frontFilterString'
//				 type: 'string',
//				 itemDefaults: {
//					 emptyText: ''
//				 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var input = record.get('INPUT_FIELD_VALUE');
				 metadata.tdAttr = 'data-qtip="'+input+'" ';
				 metadata.css = input.toLowerCase()+'InputField';
				 return value;
			 }
		 },
		 {
			 //sortTable: 'HI1_REQUESTS',
			 text: "Fecha de creaci\u00F3n",
			 dataIndex: 'CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: false,
			 width: '20%',
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }		 
		 },
		 {
			 text: "Fecha de inicio",
			 dataIndex: 'START_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: true,
			 width: '20%',
			 //flex: 1,
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 {
			 //sortTable: 'HI1_REQUESTS',
			 text: "Fecha de fin",
			 dataIndex: 'END_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: true,
			 width: '20%',
			 //flex: 1,
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'HI1_DUPLICATED_DATA_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 }
//		 ,
//		 {
//		 text: "Fecha de creaci&oacute;n del mandamiento",
//		 dataIndex: 'WARRANT_CREATION_DATE',
//		 xtype: 'datecolumn',
//		 sortable: true,
//		 align:'center',
//		 hidden: true,
//		 width: '20%',
//		 format: 'd/m/Y H:i:s',
//		 filter: {
//		 dbTable: 'WARRANTS',
//		 type: 'date',
//		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//		 }
//		 },
//		 {
//		 text: "Fecha del mandamiento",
//		 dataIndex: 'WARRANT_DOCUMENT_DATE',
//		 xtype: 'datecolumn',
//		 sortable: true,
//		 align:'center',
//		 hidden: false,
//		 width: '20%',
//		 format: 'd/m/Y H:i:s',
//		 filter: {
//		 dbTable: 'WARRANTS',
//		 type: 'date',
//		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//		 }
//		 }	 	
		 ];

	return columnModel;
};


/**
 * Custom grid que ser� el padre de todos los grids de aqui a futuro, se configurara dinamicamente haciendo uso de las 
 * configuraciones predefinidas en este mismo js como el columnModel, filtros etc...
 */
Ext.define('front.hi1customGrid', {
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
			columns: front.duplicateHi1ReqColumnModel(),
			listeners:{
         	   beforeRender: function(){
					  agregarUnidadEspecialidad(grid,'READABLE_COD_GRUPO');
         	   }
	        }
		});
		grid.callParent(arguments);
	}
});


/**
 * Funcion para inicializar el grid de peticiones duplicadas que existen para una peticion de Conservacion de datos.
 * @param form
 * @returns
 */
function getHi1GridDuplicates(hi1PkId){

	var store = Ext.create('front.hi1DuplicatedStore',{
		customAttr:{
			filterHi1PkId: hi1PkId
		}
	});
	var toolbar = Ext.create('Ext.PagingToolbar', {
		store: store,
		displayInfo: true
	});
	var grid = Ext.create('front.hi1customGrid',{
		itemId: 'duplicateGridHi1',
		title: front.multilanguage.gridDuplicated.titleGrid[front.language],
		autoSizeColumn : true,
		store: store,
		bbar: toolbar
	});
	return grid;
}
/**
 * Funcion para inicializar el grid de peticiones para copia de peticiones
 * @param warrantPkId
 * @param warrantPanel
 * @returns
 */
function getGidCopyHi1Req(warrantPkId, warrantPanel){
	var storeVar = Ext.create('front.store.grid.hi1.copiar',{
		filters: [{
	    	property: 'WARRANT_ID',
	    	operator: '=',
	    	value: warrantPkId,
	    	dbTable: 'HI1_REQUEST_GRID_VIEW',
	    	type: 'NUMERIC'
	     }
	     ]
	});
	
	var grid = Ext.create('Ext.grid.Panel', {
		autoScroll: true,
		itemId: 'gridCopyHi1Req',
		padding: '0 10 0 10',
//		plugins: 'gridfilters',
		plugins: Ext.create('Ext.grid.filters.Filters',{
				itemId: 'gridHi1Filter',
				menuFilterText : 'Filtros'}),
	    title: 'Peticiones HI1',
	    loadMask: true,
	    cls: 'front.grid.gridCopyHi1Req',
	    
	    selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
			allowDeselect: false,
			mode: 'SIMPLE',
			showHeaderCheckbox: true,
	        listeners: {
	            selectionchange: function(sm, selections) {
	        		buttonOff = grid.down('component[itemId/="addWarrantToWarrantGrid"]');
	        		var checkedRows = grid.getSelectionModel().getSelection();
	        		var disable = false; 
	        		
	        		if(checkedRows.length > 0){
	        			for(var i = 0; i < checkedRows.length; i++){
	        				if(checkedRows[i].getData().LI_LIID_FORMAT_ID == 1 || checkedRows[i].getData().LI_LIID_FORMAT_ID == 2){
	        					disable = true;
	        				}
	        			}
	        		}else{
	        			disable = true;
	        		}
	        		
	        		buttonOff.setDisabled(disable)
	            }
	        }
	    }),
	    store: storeVar,
	    columns:[
			 	    {
						text: "LI ID",
						dataIndex: 'FINAL_LIID',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '23%',
						cls: 'front.grid.gridCopyHi1Req.column.LIID',
						filter:  {
							dbTable: 'HI1_REQUEST_GRID_VIEW',
							type: 'frontFilterString'
//							type: 'string',
//							fieldType: 'string'
				        }
					},
					{
			 			text: "Tipo de Archivo",
			 			dataIndex: 'HI1_FILE_TYPE_ID',
			 			sortable: true,
			 			align: 'center',
			 			hidden: false,
			 			width: '15%',
			 			cls: 'front.grid.gridCopyHi1Req.column.Tipo_de_Archivo',
			 			filter: {
			 				dbTable: 'HI1_REQUEST_GRID_VIEW',
			 				type: 'list',
					     	options: [[1,'Alta'], [2,'Prorroga'], [3,'Cese']]
			 	        },
			 	       renderer: function(value, metadata, record, rowIndex, colIndex, store)
						{
							var hi1FileDesc = record.get('HI1_FILE_TYPE_DESC');
							return hi1FileDesc;
						}
			 		},
			 	    {
			 	        text: "Operadora",
			 	        dataIndex: 'CSP_SHOW',
			 	        sortable: true,
			 	        align:'center',
			 	        width: '13%',
			 			hidden: false,
			 			cls: 'front.grid.gridCopyHi1Req.column.Operadora',
			 	        filter: {
			 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
			 	        	type: 'frontFilterString'
//			 	        	type: 'string',
//			 	            itemDefaults: {
//			 	                emptyText: ''
//			 	            }
			 	        },
			 	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 			{
			 				var cspShow = record.get('CSP_SHOW');
			 				return value;
			 			}
			 	    },
			 	    {
						text: "C&oacute;digo de Grupo",
						dataIndex: 'READABLE_COD_GRUPO',
						sortable: true,
						align: 'center',
				        width: '18%',
						hidden: false,
						cls: 'front.grid.gridCopyHi1Req.column.Codigo_de_Grupo',
						filter:  {
							dbTable: 'HI1_REQUEST_GRID_VIEW',
							type: 'frontFilterString'
//							type: 'string',
//				            itemDefaults: {
//				                emptyText: ''
//				            }
				        }
					},
					{
			 			text: "Peticion",
			 			dataIndex: 'HI1_REQUEST_TYPE_ID',
			 			sortable: true,
			 			align: 'center',
			 			hidden: false,
			 			width: '20%',
			 			cls: 'front.grid.gridCopyHi1Req.column.Peticion',
			 			filter: {
			 				dbTable: 'HI1_REQUEST_GRID_VIEW',
			 				type: 'list',
			 				options: [[1,'Email'], [2,'Internet'], [3,'Interceptacion Telefonica']]
			 	        },
			 	        renderer: function(value, metadata, record, rowIndex, colIndex, store){
							var valueShow = record.get('HI1_REQUEST_TYPE_NAME');
								return valueShow;
			 	        }
			 		},   
			 	   {
			 			text: "Tipo de Dato Aportado",
			 			dataIndex: 'INTERCEPTION_CRITERIA_ID',
			 			sortable: true,
			 			align: 'center',
			 			hidden: false,
			 			width: '20%',
			 			cls: 'front.grid.gridCopyHi1Req.column.Tipo_de_Dato_Aportado',
			 			filter: {
			 				dbTable: 'HI1_REQUEST_GRID_VIEW',
			 				type: 'list',
			 				options: [[524288,'Email'], [1048576,'Internet'], [1,'Fijo'],[2,'IMSI'], [4,'IMEI'], [8,'Movil']]
			 	        },
				        renderer: function(value, metadata, record, rowIndex, colIndex, store)
						{
							var input = record.get('INPUT_FIELD_TYPE_VALUE');
							return input;
						}
			 		},
			 	   {
			 			text: "Dato Aportado",
			 			dataIndex: 'INPUT_FIELD_VALUE',
			 			sortable: true,
			 			align: 'center',
			 			width: '20%',
			 			hidden: false,
			 			cls: 'front.grid.gridCopyHi1Req.column.Dato_Aportado',
			 	        filter: {
			 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
			 	        	type: 'frontFilterString'
//			 	        	type: 'string',
//			 	            itemDefaults: {
//			 	                emptyText: ''
//			 	            }
			 	        },
				        renderer: function(value, metadata, record, rowIndex, colIndex, store)
						{
							var input = record.get('INPUT_FIELD_VALUE');
							return value;
						}
			 		},
			 		{
			 	        text: "Fecha de creaci\u00F3n",
			 	        dataIndex: 'CREATION_DATE',
			 	        xtype: 'datecolumn',
			 	        sortable: true,
			 	        align:'center',
			 			hidden: false,
			 			width: '20%',
			 	        format: 'd/m/Y H:i:s',
			 	       cls: 'front.grid.gridCopyHi1Req.column.fecha_de_creacion',
			 	        filter: {
			 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
			 	        	type: 'date',
			 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 	        }
			 	    },
			 	    {
						text: "N.I.V.",
						dataIndex: 'NIV',
						sortable: true,
						align: 'center',
						autoSizeColumn : true, 
						hidden: true,
						filter:  {
							dbTable: 'HI1_REQUEST_GRID_VIEW',
							type: 'frontFilterString'
				        }
					}
			 	    ],
				    tools:[
				            {
				                type:'refresh',
				                tooltip: 'Actualizar',
				                cls: 'front.grid.gridCopyHi1Req.btn.refresh',
				                handler: function () {
				             	   reloadGridByComponentId(grid.id);
				                }
				            },
				            {
				                type:'clearFilter',
				                tooltip: 'Limpiar filtros',
				                cls: 'front.grid.gridCopyHi1Req.btn.clearFilter',
				                handler: function () { 
				             	   grid.filters.clearFilters();
				             	  reloadGridByComponentId(grid.id);//Cargamos de nuevo los datos para mostrar solo los correspondientes a esa pagina
				                }
				            }
				        ],
				    buttons:[
				               
				               Ext.create('front.button', {
             		            	itemId:'addWarrantToWarrantGrid', 
             		        		text:'A&ntilde;adir Mandamiento', 
             		        		scale: 'small', 
             		        		cls: 'front.grid.gridCopyHi1Req.btn.Anadir_Mandamiento',
             		        		disabled: true,
             		        		hidden: false,
             		        		handler : function() {
             		        			if(!warrantPanel.down('component[itemId/="WARRANT_FILE_FORM"]').isValid()){
             		        				warrantPanel.down('component[itemId/="WARRANT_FILE_CONTAINER"]').setFieldLabel(front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language]+' <img src=images/error.png>');
             		        				var windInfo = createWindowInfo(front.multilanguage.copyRequest.titleFormNoValido[front.language], front.multilanguage.copyRequest.textFormNoValido[front.language] , grid.up('component[itemId/="warrantWindow"]').id, front.globalVariables.INFO);
	    									windInfo.show();
             		        			}else{
             		        				if(warrantPanel.up().isValid()){
		         		        				arrAux = [];
		         		        				for(var arr=0; arr<grid.getSelection().length;arr++){
		         		        					arrAux.push(grid.getSelection()[arr].data.INTERCEPTION_CRITERIA_ID);
		             		        			}	
		         		        				selected_CSP = warrantPanel.down('component[itemId/="front.panel.warrant.combo.csp"]').getValue();
		         		        				//arrAux = arrAux.uniques();
		         		        				//esto sirve para hacer borrar las duplicidades dentro del array
		         		        				arrAux = Array.from(new Set([arrAux]));
		         		        				arrAuxString = arrAux.toString();
		         		        				//Se comprueba que las peticiones existen en el catalogo del CSP seleccionado
		         		        				Ext.Ajax.request({
		         		       					url : '/FrontDAPI/LoadCSPImplementCRHI1',
		         		       					method: 'POST',
		         		       					waitMsg : 'comprobandoCSPS catalog',
		         		       					timeout: 90000,
		         		       					params:{
		         		       						selected_csp: selected_CSP,
		         		       						arrCR_ID: arrAuxString						
		         		       					},
		         		       					success: function (result,request) {
		         		       						
		         		       					},
		         		       					failure: function (result,request) {
		         		       						processingHasFailed = true;
		         		       						callWritelogInfo(front.modules.warrant_module, '-- Se ha generado un error al intentar comprobar el catalogo del csp.', false);
		         		       					},
		         		       					callback: function (success, request, result){
		             		       					var json = doJSON(result.responseText);
		             		       					
		             		       					var catalogoCorrecto = (getParametro(json.parametros, "csp_imp_catalog").valor === 'true');
		             		       				
		             		       					var comboProvinces = warrantPanel.down('component[itemId/="panel.warrant.combo.provincies"]');
		             		       					var comboTowns = warrantPanel.down('component[itemId/="panel.warrant.combo.towns"]');
		             		       					var comboCourts = warrantPanel.down('component[itemId/="front.panel.warrant.combo.courts"]');
		             		       					var comboCsp = warrantPanel.down('component[itemId/="front.panel.warrant.combo.csp"]');
		             		       					var comboProcedureType = warrantPanel.down('component[itemId/="front.panel.warrant.combo.procedureTypes"]');
		             		       					
		             		       					//si todas las peticiones tienen  catalog permitidos por esa operadora se a�ade el mandamiento con ellas
		             		       					if(success && !catalogoCorrecto){
		             		       						modelWarrantCopyGrid = Ext.create('front.grid.gridCopyWarrantReq.model', {
		             		       							hi1_pk_ids: [],
		             		       							Juzge: comboCourts.getRawValue(),
		             		       							Group: warrantPanel.down('component[itemId/="front.panel.warrant.combo.group"]').getRawValue(),
		             		       							CSP: comboCsp.getRawValue(),
		             		       							//FIXME TODO unificar el atributo warrant_doc_date en todas las funcionalidades (copia, a�adir peticion, creacion...)
		             		       							WarrantDate: warrantPanel.down('component[itemId/="front.panel.warrant.field.warrantDocumentDate"]').getValue(),
		             		       							WARRANT_DOCUMENT_DATE: warrantPanel.down('component[itemId/="front.panel.warrant.field.warrantDocumentDate"]').getValue(),
		             		       							//
		             		       							//FIXME TODO unificar el atributo numero de procedimiento en todas las funcionalidades (copia, a�adir peticion, creacion...)
		             		       							ProcedureNumber: warrantPanel.down('component[itemId/="PROCEDURE_NUMBER"]').getValue(),			                 		             		    
		             		       							PROCEDURE_NUMBER: warrantPanel.down('component[itemId/="PROCEDURE_NUMBER"]').getValue(),
		             		       							//
		             		       							ProcedureType: comboProcedureType.getRawValue(),
		             		       							PetitionType: grid.getSelection()[0].data.PETITION_TYPE,
		             		       							CSP_ID: selected_CSP,
		             		       							PROCEDURE_TYPE_ID: comboProcedureType.getValue(),
		             		       							COURT_ID: comboCourts.getValue(),
		             		       							LEA_ALIAS: warrantPanel.down('component[itemId/="front.panel.warrant.combo.leas"]').getValue(),
		             		       							NUM_REF_INTERNA: warrantPanel.down('component[itemId/="front.panel.warrant.field.numRefInterna"]').getValue(),
		             		       							//FIXME TODO unificar el atributo COD_GRUPO en todas las funcionalidades (copia, a�adir peticion, creacion...)
		             		       							USER_COD_GRUPO: warrantPanel.down('component[itemId/="front.panel.warrant.combo.group"]').getValue(),
		             		       							COD_GRUPO: warrantPanel.down('component[itemId/="front.panel.warrant.combo.group"]').getValue(),
		             		       							//
		             		       							WARRANT_ATTACHMENT_ID: warrantPanel.down('component[itemId/="front.panel.warrant.combo.warrantAttachmentId"]').getRawValue(),
		             		       							WARRANT_ID_XML: warrantPanel.down('component[itemId/="front.panel.warrant.field.warrantIdXml"]').getValue(),
		             		       							NUM_CONTAINED_REQUESTS:0,
		             		       							UNIDAD:'',
		             		       							ESPECIALIDAD:''
		             		       						});

		             		        					if( front.globalVariables.organization === 'GC'){
		             		        						cadCodGrupo = warrantPanel.down('component[itemId/="front.panel.warrant.combo.group"]').getValue();
		             		        						modelWarrantCopyGrid.set('UNIDAD', cadCodGrupo.split(',')[1].split('=')[1]);
		             		        						modelWarrantCopyGrid.set('ESPECIALIDAD', cadCodGrupo.split(',')[2].split('=')[1]);
		             		        					}
		             		        					modelWarrantCopyGrid.commit();
		             		        					modelWarrantCopyGrid.set('NUM_CONTAINED_REQUESTS', grid.getSelection().length);
		                     		        			//recogemos las hi1_request_pk_id de las peticiones seleccionadas y las insertamos en el modelo del grid de mandamientos
		                     		        			for(var arr=0; arr<grid.getSelection().length;arr++){
		                     		        				modelWarrantCopyGrid.data.hi1_pk_ids.push(grid.getSelection()[arr].data.HI1_REQUEST_PK_ID);
		                     		        			}
		                     		        			warrantPanel.down('component[itemId/="front.panel.warrant.combo.group"]').getRawValue();
		                     		        			warrantPanel.down('component[itemId/="front.panel.warrant.combo.csp"]').setValue(0);
		                     		        			
		                     		        			pdfPanel=warrantPanel.up('component[itemId/="warrantWindow"]').down('component[itemId/="PDF.panel"]');
		                     		        			if(pdfPanel != null){
		        	        	        					resetPDFPanel(pdfPanel);
		        	        	        				}
		                     		        			clearFileUploadItemDown(warrantPanel);
		    	        	        	        		warrantPanel.down('component[itemId/="front.panel.warrant.combo.warrantAttachmentId"]').setValue(0);
		    	        	        	        		warrantPanel.down('component[itemId/="WARRANT_FILE_CONTAINER"]').setFieldLabel(front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language]);
		    	        	        	        		
		                     		        			grid.getSelectionModel().deselectAll();
		                     	                        grid.getSelectionModel().clearSelections();
		                     	                        //limpiar filtros de los combos
		                     	                        comboProvinces.store.clearFilter();
		                     	                        comboTowns.store.clearFilter();
		                     	                        comboCourts.store.clearFilter();
		                     	                        comboCsp.store.clearFilter();
		                     	                        comboProcedureType.store.clearFilter();
		                     	                        comboProvinces.store.load();
		                     	                        comboTowns.store.load();
		                     	                        comboCourts.store.load();
		                     	                        comboCsp.store.load();
		                     	                        comboProcedureType.store.load();
		                     	                        
		                     	                        
		                     	                        
		                    	                        	warrantPanel.up().down('component[itemId/="gridCopyWarrant"]').getStore().add(modelWarrantCopyGrid);
		                    	                        	btnCopy = warrantPanel.up('component[itemId/="warrantWindow"]').down('component[itemId/="copy.warrant.buttonCopy"]');
		                    	                        	btnCopy.enable();
		             		        				}else{
		             		        					var windInfo = createWindowInfo(front.multilanguage.copyRequest.titleFueraDeCatalogo[front.language], front.multilanguage.copyRequest.textFueraDeCatalogo[front.language] , grid.up('component[itemId/="warrantWindow"]').id, front.globalVariables.WARNING);
		            									windInfo.show();
		             		        				}
		         		       					}	
		         		       				});
		         		        				
		         		        				
		        	                        }else{
		        	                        	var windInfo = createWindowInfo(front.multilanguage.copyRequest.titleFormNoValido[front.language], front.multilanguage.copyRequest.textFormNoValido[front.language] , grid.up('component[itemId/="warrantWindow"]').id, front.globalVariables.INFO);
		    									windInfo.show();
		        	                        }
             		        			}
             		        			
		         		        			
             		        			
             		        		}
	                            })
				               ],
				               listeners:{
				            	   beforeRender: function(){
				            		   agregarUnidadEspecialidad(grid,'READABLE_COD_GRUPO');
				            	   }
				               },
				               height: 300,
	});
	
	return grid;
}


function getGridPendientes(){
	/*Grid filtrado por defecto con estado (3 , 4) visto por administrador*/
	storeGridPending = Ext.create('hi1.store',{
		filters: [{
			property: 'HI_STATE_ID',
			operator: 'IN',
			value: '3,4',
			anyMatch: true,
			dbTable: 'HI1_REQUEST_GRID_VIEW',
			type: 'list'
		}]
	});

	hi1GridStateSentAdmin = Ext.create('hi1.Grid', {
		store: storeGridPending,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'hi1GridPaginationId'+hi1.globalVariables.formOrGrid,
			store: storeGridPending,
			displayInfo: true
		})
	});

	overrideRDHIStateFilter(hi1GridStateSentAdmin);

	return hi1GridStateSentAdmin;
}



Ext.define('gridPequenio', {
	extend: 'Ext.grid.Panel',
	//anchor:'10% 10%',
    collapsible: false,
    //store: hi1.StoreGridSentRequests,
    loadMask: true,
    autoScroll: true,
    region: 'right',
	//bodyPadding: 10,
	columns: [
	{
		dataIndex: 'HI1_ROOT_ID',
	    xtype: 'actioncolumn',
	    autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	    items: [{
		        handler: function(grid, rowIndex, colIndex) {
		        }
	        }] 
	 },
	{
     text: "Estado",
     dataIndex: 'HI_STATE_ID',
     sortable: true,
     align:'right',
     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	 hidden: false,
     filter: {
    	dbTable: 'HI1_REQUEST_GRID_VIEW',
     	type: 'list',
     	options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal']]
     },
    renderer: function(value, metadata, record, rowIndex, colIndex, store)
	{
		var hiStatus = record.get('HI_STATE_ID');
		var hiStatusShow = record.get('HI_STATE_SHOW');
		metadata.tdAttr = 'data-qtip="'+hiStatusShow+'" ';
		metadata.css = 'rdhiStatus_'+hiStatus;
		if(front.globalVariables.isAPI==='false'){
			//0003126: [Gaita] Cambiar filtro de estados para que modificaci�n por rechazo solo aparezca en gaita
			columnIndexNumber = this.visibleColumnManager.getHeaderByDataIndex('HI_STATE_ID').fullColumnIndex;
			this.columnManager.columns[columnIndexNumber].filter.options.push([10, 'Modificaci&oacute;n enviada a Admin']);
			this.columnManager.columns[columnIndexNumber].filter.options.push([11, 'Modificaci&oacute;n Confirmada']);
			this.columnManager.columns[columnIndexNumber].filter.options.push([12, 'Modificaci&oacute;n Rechazada']);
		}
		
		
		//return rdhiStatus;
	}
 },
 {
     text: "Integr.",
     dataIndex: 'API_STATUS_ID',
     sortable: false,
     align:'center',
     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	 hidden: false,
     renderer: function(value, metadata, record, rowIndex, colIndex, store)
     {
    	 var apiStatus = record.get('API_STATUS_ID');
    	 var cspStatusShow = '';
    	 if( record.get('INT_CSP_MESSAGE')!='' && (record.get('CSP_STATUS_ID')==3 || record.get('CSP_STATUS_ID')==5)){
    		 cspStatusShow = record.get('INT_CSP_MESSAGE');
    	 }else{
    		 cspStatusShow = record.get('CSP_STATUS_SHOW');
    	 }
    	 
    	 var mcStatusShow = '';
    	 if( record.get('INT_MC_MESSAGE')!='' && record.get('MC_STATUS_ID')==1){
    		 mcStatusShow = record.get('INT_MC_MESSAGE');
    	 }else{
    		 mcStatusShow = record.get('MC_STATUS_SHOW');
    	 }
    	 
    	 var wmsStatusShow = '';
    	 if( record.get('INT_WMS_MESSAGE')!='' && record.get('WMS_STATUS_ID')==1){
    		 wmsStatusShow = record.get('INT_WMS_MESSAGE');
    	 }else{
    		 wmsStatusShow = record.get('WMS_STATUS_SHOW');
    	 }
    	 
    	 var qtip = "<b>Estado Operadora: </b>"+cspStatusShow+"</br><b>Estado WMS: </b>"+wmsStatusShow+"</br><b>Estado Centro de Monitorizaci&oacute;n: </b>"+mcStatusShow;
    	 metadata.tdAttr = 'data-qtip="'+qtip+'" ';
    	 metadata.css = 'apiRequestsStatus_'+apiStatus;
    	 //return rdhiStatus;
     }
 },
 {
		text: "C&oacute;digo de Grupo",
		dataIndex: 'READABLE_COD_GRUPO',
		sortable: true,
		align: 'center',
		//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		hidden: false
	},
	{
		text: "N\u00ba procedimiento",
		dataIndex: 'PROCEDURE_NUMBER',
		sortable: true,
		align: 'center',
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
		hidden: false
	},
	
	{
		text: "Tipo de Archivo",
		dataIndex: 'HI1_FILE_TYPE_ID',
		sortable: true,
		align: 'center',
		hidden: false,
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		renderer: function(value, metadata, record, rowIndex, colIndex, store)
		{
			var hi1FileDesc = record.get('HI1_FILE_TYPE_DESC');
			metadata.tdAttr = 'data-qtip="'+hi1FileDesc+'" ';
			//metadata.css = 'rdhiStatus_'+hiStatus;
			return hi1FileDesc;
		}
	},
	
	{
		text: "Tipo de Dato Aportado",
		dataIndex: 'INTERCEPTION_CRITERIA_ID',
		sortable: true,
		align: 'center',
		hidden: false,
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	    renderer: function(value, metadata, record, rowIndex, colIndex, store)
		{
			var input = record.get('INPUT_FIELD_TYPE_VALUE');
			metadata.tdAttr = 'data-qtip="'+input+'" ';
			//metadata.css = input.toLowerCase()+'InputField';
			return input;
		}
	},
	{
		text: "Dato Aportado",
		dataIndex: 'INPUT_FIELD_VALUE',
		sortable: true,
		align: 'center',
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		hidden: false,
	    renderer: function(value, metadata, record, rowIndex, colIndex, store)
		{
			var input = record.get('INPUT_FIELD_VALUE');
			metadata.tdAttr = 'data-qtip="'+input+'" ';
			metadata.css = input.toLowerCase()+'InputField';
			return value;
		}
	},
	 {
		text: "LI ID",
		dataIndex: 'FINAL_LIID',
		sortable: true,
		align: 'center',
		hidden: false,
		autoSizeColumn : true // ACTUALIZADO para el ticket 4839
	},
	{
	     text: "Fecha de inicio",
	     dataIndex: 'START_DATE',
	     xtype: 'datecolumn',
	     sortable: true,
	     align:'center',
	     hidden: false,
	     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	     //flex: 1,
	     format: 'd/m/Y H:i:s'
	 },
	 {
	     text: "Fecha de fin",
	     dataIndex: 'END_DATE',
	     xtype: 'datecolumn',
	     sortable: true,
	     align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	     //flex: 1,
	     format: 'd/m/Y H:i:s'
	 },	 
	 {
	     text: "Fecha de creaci\u00F3n",
	     dataIndex: 'CREATION_DATE',
	     xtype: 'datecolumn',
	     sortable: true,
	     align:'center',
		hidden: false,
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	     format: 'd/m/Y H:i:s'
	 },	  
	 {
		 text: "Fecha del mandamiento",
		 dataIndex: 'WARRANT_DOCUMENT_DATE',
		 xtype: 'datecolumn',
		 sortable: true,
		 align:'center',
		 hidden: false,
		 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		 format: 'd/m/Y'
	 }, 	
	 {
			text: "N\u00ba mandamiento judicial",
			dataIndex: 'WARRANT_ID_XML',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			hidden: false,
		},
		{
		     text: "Operadora",
		     dataIndex: 'CSP_SHOW',
		     sortable: true,
		     align:'center',
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		     hidden: false,
		     renderer: function(value, metadata, record, rowIndex, colIndex, store)
				{
					var cspShow = record.get('CSP_SHOW');				
					metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
					return value;
				}
		 },
		 {
			text: "Creado por </br> Usuario",
			dataIndex: 'USER_NAME',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false
		},		 
		{
			text: "Peticion",
			dataIndex: 'HI1_REQUEST_TYPE_ID',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			renderer: function(value, metadata, record, rowIndex, colIndex, store){
				var input = record.get('CR_SHOW');
				var valueShow = record.get('HI1_REQUEST_TYPE_NAME');
				metadata.tdAttr = 'data-qtip="'+input+'" ';
				metadata.css = input.toLowerCase()+'CrShow';
				return valueShow;
		     }
		},   
		{
		    text: "Original </br> Mandamiento",
		    dataIndex: 'ORIGINAL_WARRANT_DATE',
		    sortable: true,
		    align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		    renderer: function(value, metadata, record, rowIndex, colIndex, store)
			{
		    	//Comprobamos el valor de la fecha para devolver en el grid un si, en caso de que sea distinto de nulo, si no, devolveremos un no
				var originalWarrant = 'No';
				if(record.get('ORIGINAL_WARRANT_DATE')!=null){
					originalWarrant = 'Si';
				}					
				return originalWarrant;
			}
		},
	{
		text: "N\u00ba referencia interna",
		dataIndex: 'NUM_REF_INTERNA',
		sortable: true,
		align: 'center',
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		hidden: true
	},
	
//{
//    text: "Prioridad",
//    dataIndex: 'HI1_PRIORITY_DESC',
//    sortable: true,
//    align:'center',
//	hidden: true,
//	//dbTable: 'HI1_PRIORITIES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//    filter: {
//    	dbTable: 'HI1_REQUEST_GRID_VIEW',
//    	type: 'list',
//    	options: [['Normal', 'Normal'], ['Urgente', 'Urgente']]
//    },
//    renderer: function(value, metadata, record, rowIndex, colIndex, store)
//	{
//		var priorityShow = record.get('HI1_PRIORITY_DESC');				
//		metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//		/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//		 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//		value=priorityShow;
//		return value;
//	}
//},
{
    text: "Prioridad",
    dataIndex: 'HI1_PRIORITY_ID',
    sortable: true,
    align:'center',
	hidden: true,
	autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
    renderer: function(value, metadata, record, rowIndex, colIndex, store)
	{
		var priorityShow = record.get('HI1_PRIORITY_DESC');				
		metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
		/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
		 * ID que hacemos a trav�s del dataIndex del store del grid.*/
		value=priorityShow;
		return value;
	}
},
	 {
		 text: "Fecha de creaci&oacute;n del mandamiento",
		 dataIndex: 'WARRANT_CREATION_DATE',
		 xtype: 'datecolumn',
		 sortable: true,
		 align:'center',
		 hidden: true,
		 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		 format: 'd/m/Y H:i:s'
	 }
],
//ACTUALIZADO para el ticket 4839
 viewConfig : {
	 enableTextSelection: true,
	    listeners : {
	     refresh : function (dataview) {
	      Ext.each(dataview.panel.columns, function (column) {
	       if (column.autoSizeColumn === true)
	        column.autoSize();
	      })
	     }
	    }
	   },
//this captures all the view events to prevent them from reaching the outer grid view handlers
initEvents: function() {
	this.callParent();

	var f = function(e) {
		//e.stopEvent();
		if(e.type != "mouseover"){

			e.stopEvent();

		}
	},
	el = this.getView().getEl();

	Ext.Object.each(el.hasListeners, function(key) {
		el.on(key, f);
	});
}});

