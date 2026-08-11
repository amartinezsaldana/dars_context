/**
 * Funci�n para agregar la columna de unidad y especialidad en los grid solo en GC
 * @param thisGrid
 * @param columnDataIndex
 */
function agregarUnidadEspecialidad(thisGrid, columnDataIndex){

	if( front.globalVariables.organization === 'GC'){
		//Utilizamos el visibleColumnManager para obtener las columnas del grid que son visibles para el usuario.
		//Si usamos el columnManager, trabajaremos con todas las columnas del grid.
		//conseguimos la posici�n de la columna a partir del dataIndex
		var index = thisGrid.visibleColumnManager.getHeaderByDataIndex(columnDataIndex).fullColumnIndex;		  
		//insertamos las columnas
		thisGrid.headerCt.insert(index, 
				Ext.create('Ext.grid.column.Column',
						{
					text: "Especialidad",
					dataIndex: 'ESPECIALIDAD',
					sortable: false,
					align: 'center',
					hidden: false,
					width: 150,
//					filter: {
//					dbTable: 'ESPECIALIDAD',
//					type: 'frontFilterString'   
//					}
						}
				)
		);

		thisGrid.headerCt.insert(index, 
				Ext.create('Ext.grid.column.Column',
						{
					text: "Unidad",
					dataIndex: 'UNIDAD',
					sortable: false,
					align: 'center',
					hidden: false,
					width: 150,
//					filter: {
//					dbTable: 'UNIDAD',
//					type: 'frontFilterString'   
//					}
						}
				)	
		);
		thisGrid.headerCt.insert(index, 
				Ext.create('Ext.grid.column.Column',
						{
					text: "Organizaci&oacute;n",
					dataIndex: 'ORGANIZACION',
					sortable: false,
					align: 'center',
					hidden: true,
					width: 160,
//					filter: {
//					dbTable: 'UNIDAD',
//					type: 'frontFilterString'   
//					}
						}
				)	
		);
	}
}


/*FIXME ticket 0003154 - Cargar la configuraci�n de una BBDD o similar*/
/**
 * Funcion para a�adir las columnas al grid de peticiones HIA del modulo de mandamientos
 * @returns
 */
function getWarrantDRGridColumns(){

	var columnsConfig;
	
	if(front.globalVariables.organization === 'GC'){
		columnsConfig = getGCConfigColumnDR();
	}else if (front.globalVariables.organization === 'DGP'){
		columnsConfig = getCNPConfigColumnDR();
	}else{
		columnsConfig = getCNPConfigColumnDR();
	}
	return columnsConfig;
}

/*FIXME ticket 0003154 - Cargar la configuraci�n de una BBDD o similar*/
/**
 * Funcion para cargar las columnas en modo GC  para HIA
 * @returns {Array}
 */
function getGCConfigColumnDR(){

	var columnsConfig = [

	                     {
	                    	 text: "Prioridad",
	                    	 dataIndex: 'PRIORITY_ID',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: false,
	                    	 //dbTable: 'SENT_REQUESTS',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 options: [[1,'Normal'], [2,'Urgente'], [3,'De emergencia']]
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var priorityShow = record.get('PRIORITY_DESC');				
	                    		 metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
	                    		 /*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
	                    		  * ID que hacemos a trav�s del dataIndex del store del grid.*/
	                    		 value=priorityShow;
	                    		 return value;
	                    	 }
	                     },
	                     {
	                    	 text: "Petici\u00F3n",
	                    	 dataIndex: 'CR_PREALTA',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 width: '16%',
	                    	 hidden: false,
	                    	 //dbTable: 'CATALOGUE_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var cspShow = record.get('CATALOGUE_REQUEST_SHOW');				
	                    		 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
	                    		 return value;
	                    	 }
	                     },   
	             		 {
		             			text: "Incidencias",
		             			dataIndex: 'INCIDENCE_COUNT',
		             			sortable: true,
		             			align: 'center',
		             			hidden: false,
		             			width: '13%',
		             			filter: {
		             				//DBtable -> tabla sobre la que realizar el filtrado
		             				dbTable: 'SENT_REQUEST_GRID_VIEW',
		                         	type: 'booleanNumber',	
		                         	noText: 'Sin incidencias',
		                         	yesText: 'Con incidencias',
		                         	defaultValue: null
		             			}
		             			/*
		             	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
		             			{
		             	        	//Comprobamos el valor de INCIDENCE_COUNT para mostrar un 'NO' si es 0 o un 'Si' en cualquier otro caso
		             				var hasIncidences = 'No';
		             				if(value > 0){
		             					hasIncidences = 'Si';
		             				}	
		             				return hasIncidences;
		             			}
		             			*/
	             		 },	                     
	                     {
	                    	 text: "Dato Aportado",
	                    	 dataIndex: 'INPUT_FIELD_VALUE',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 width: '20%',
	                    	 hidden: false,
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var input = record.get('QTIP');
	                    		 input = input.replace('(','');
	                    		 input = input.replace(')','');
	                    		 metadata.tdAttr = 'data-qtip="'+input+'" ';
	                    		 metadata.css = input.toLowerCase()+'InputField';
	                    		 return value;
	                    	 }
	                     },

	                     {
	                    	 text: "Tipo de Dato Aportado",
	                    	 dataIndex: 'IN_FIELD_TYPE_SHOW',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 width: '20%',
	                    	 hidden: false,
	                    	 //dbTable:'INPUT_FIELD_TYPES',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var input = record.get('IN_FIELD_TYPE_SHOW');
	                    		 metadata.tdAttr = 'data-qtip="'+input+'" ';
	                    		 return value;
	                    	 }
	                     },
	                     {
	                    	 text: "Operadora",
	                    	 dataIndex: 'CSP_SHOW',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 width: '13%',
	                    	 hidden: false,
	                    	 //dbTable: 'CSPS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var cspShow = record.get('CSP_SHOW');				
	                    		 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
	                    		 return value;
	                    	 }
	                     },
	                     {
	                    	 text: "Fecha de creaci\u00F3n",
	                    	 dataIndex: 'CREATION_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: true,
	                    	 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 width: '16%',
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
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
	                    	 hidden: false,
	                    	 width: '20%',
	                    	 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },
	                     {
	                    	 text: "Fecha de fin",
	                    	 dataIndex: 'END_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: false	,
	                    	 width: '20%',
	                    	 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },
	                     {
	                    	 text: "Fecha del mandamiento",
	                    	 dataIndex: 'WARRANT_DOCUMENT_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: false,
	                    	 width: '20%',
	                    	 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },
	                     {
	                    	 text: "C&oacute;digo de Grupo",
	                    	 dataIndex: 'READABLE_COD_GRUPO',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
	                    	 width: '18%',
	                    	 hidden: false,
	                    	 filter:  {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 }
	                     },
	                     {
	                    	 text: "Creada por </br> Usuario",
	                    	 dataIndex: 'USER_NAME',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: true,
	                    	 //dbTable: 'SENT_REQUESTS',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			fieldType: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 }
	                     },
	                     {
	                    	 text: "N\u00ba procedimiento",
	                    	 dataIndex: 'PROCEDURE_NUMBER',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
	                    	 width: '18%',
	                    	 hidden: false,
	                    	 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter:  {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			fieldType: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 }
	                     },
	                     {
	                    	 text: "Original </br> Mandamiento",
	                    	 dataIndex: 'ORIGINAL_WARRANT_DATE',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: true,
	                    	 //dbTable: 'WARRANTS',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'boolean',	
	                    		 noText: 'No',
	                    		 yesText: 'Si',
	                    		 defaultValue: null
	                    	 },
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
	                     /// A partir de aqui, las columnas ya no van a ser visibles
	                     {
	                    	 text: "N\u00ba referencia interna",
	                    	 dataIndex: 'NUM_REF_INTERNA',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 width: '20%',
	                    	 hidden: true,
	                    	 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter:  {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			fieldType: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 }
	                     },
	                     {
	                    	 text: "N\u00ba mandamiento judicial",
	                    	 dataIndex: 'WARRANT_ID_XML',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
	                    	 width: '20%',
	                    	 hidden: true,
	                    	 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter:  {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			fieldType: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 }
	                     },
	                     {
	                    	 text: "Fecha de Creaci&oacute;n del Mandamiento",
	                    	 dataIndex: 'WARRANT_CREATION_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: true,
	                    	 width: '20%',
	                    	 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },
	                     {
	                    	 text: "DR ID",
	                    	 dataIndex: 'REQUEST_NUMBER',
	                    	 sortable: true,
	                    	 //dbTable: 'SENT_REQUESTS',
	                    	 align: 'center',
	                    	 hidden: false,
	                    	 width: '25%',
	                    	 filter:  {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
	                    			 //			type: 'string',
	                    			 //			fieldType: 'string',
	                    			 //			itemDefaults: {
	                    			 //			emptyText: ''
	                    			 //			}
	                    	 }
	                     },
	                     {
	                    	 text: "Estado de</br>monitorizaci\u00f3n",
	                    	 dataIndex: 'RDHI_STATE',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 /*No esta incluido el estado 1: Borrador, ya que actualmente no tiene ning�n uso.*/
	                    		 options: [ [2,'Editando'], [3,'Enviado al Administrador'], [4,'Visto por Administrador'] ,[5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado']]
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var rdhiStatus = record.get('HI_STATE_SHOW');
	                    		 var rdhiStatusId = record.get('RDHI_STATE');
	                    		 metadata.tdAttr = 'data-qtip="'+rdhiStatus+'" ';
	                    		 metadata.css = 'rdhiStatus_'+rdhiStatusId;
	                    		 //return rdhiStatus;
	                    	 }

	                     },
	                     {
	                    	 text: "Estado",
	                    	 dataIndex: 'FLOW_STATE_ID',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 width: 65,
	                    	 hidden: true,
	                    	 //dbTable: 'FLOW_STATES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 options: [[0,'Borrador'], [1,'Enviado'], [2,'Activo'], [3,'Respuesta Incompleta Recibida'], [4,'Respuesta Completa Recibida'], [5,'Cerrado'], [6,'Cancel Enviado'], [7,'Cerrado (Cancelado)'], [8,'Cerrado (Error)'],[11,'Cerrado (Rechazado)']]//dynaFilters('FLOW_STATE')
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
	                    	 text: "Estado </br> solicitado",
	                    	 dataIndex: 'REQUEST_STATUS_ID',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 hidden: true,
	                    	 //dbTable: 'REQUEST_STATUS',
	                    	 filter: {
	                    		 dbTable: 'SENT_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 options: [[0,'Estado Solicitado'], [1,'Preparado'], [2,'Resultado Incompleto Preparado'], [3,'No Preparado'], [4,'Error'], [5,'En Entrega'], [6,'Request ID Invalido']]
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var StatusRequested = record.get('REQUEST_STATUS_SHOW').replace(/\s+/g, '');
	                    		 StatusRequested = StatusRequested.replace('(','');
	                    		 StatusRequested = StatusRequested.replace(')','');
	                    		 metadata.tdAttr = 'data-qtip="'+StatusRequested+'" ';
	                    		 metadata.css = StatusRequested.toLowerCase()+'StatusRequested';
	                    	 }
	                     },
//	             		{
//	             			text: "N.I.V.",
//	             			dataIndex: 'NIV',
//	             			sortable: true,
//	             			align: 'center',
//	             			autoSizeColumn : true, 
//	             			hidden: true,
//	             			filter:  {
//	             			dbTable: 'HI1_REQUEST_GRID_VIEW',
//	             			type: 'frontFilterString'
//	             		    }
//	             		}	
	                     ];
	
	return columnsConfig;

}


/*FIXME ticket 0003154 - Cargar la configuraci�n de una BBDD o similar*/
/**
 * Funcion para cargar las columnas en modo CNP para HIA
 * Se sigue el siguiente orden de columnas:
 * Estado de Monitorización  | Estado | Tipo de dato | Dato aportado | DRID | Petición |Nº Procedimiento | 
 * Fecha de Inicio | Fecha de Fin | Código de Grupo | Fecha de Creación | Fecha del Mandamiento Judicial | 
 * Operadora | Incidencias
 * @returns {Array}
 */
function getCNPConfigColumnDR(){

	var columnsConfig = [
		 // Estado de monitorización
		 {
			 text: "Estado de</br>monitorizaci\u00f3n",
			 dataIndex: 'RDHI_STATE',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'list',
				 /*No esta incluido el estado 1: Borrador, ya que actualmente no tiene ning�n uso.*/
				 options: [ [2,'Editando'], [3,'Enviado al Administrador'], [4,'Visto por Administrador'] ,[5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var rdhiStatus = record.get('HI_STATE_SHOW');
				 var rdhiStatusId = record.get('RDHI_STATE');
				 metadata.tdAttr = 'data-qtip="'+rdhiStatus+'" ';
				 metadata.css = 'rdhiStatus_'+rdhiStatusId;
				 //return rdhiStatus;
			 }
		 },
		 // Estado
		 {
			 text: "Estado",
			 dataIndex: 'FLOW_STATE_ID',
			 sortable: true,
			 align:'center',
			 autoSizeColumn : true,
			 hidden: false,
			 //dbTable: 'FLOW_STATES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'list',
				 options: [[0,'Borrador'], [1,'Enviado'], [2,'Activo'], [3,'Respuesta Incompleta Recibida'], [4,'Respuesta Completa Recibida'], [5,'Cerrado'], [6,'Cancel Enviado'], [7,'Cerrado (Cancelado)'], [8,'Cerrado (Error)'],[11,'Cerrado (Rechazado)']]//dynaFilters('FLOW_STATE')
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
		 // Tipo de dato
		 {
			 text: "Tipo de Dato Aportado",
			 dataIndex: 'IN_FIELD_TYPE_SHOW',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 //hidden: true,
			 hidden : false,
			 //dbTable:'INPUT_FIELD_TYPES',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var input = record.get('IN_FIELD_TYPE_SHOW');
				 metadata.tdAttr = 'data-qtip="'+input+'" ';
				 return value;
			 }
		 },
		 // Dato aportado
		 {
			 text: "Dato Aportado",
			 dataIndex: 'INPUT_FIELD_VALUE',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 hidden: false,
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var input = record.get('QTIP');
				 input = input.replace('(','');
				 input = input.replace(')','');
				 metadata.tdAttr = 'data-qtip="'+input+'" ';
				 metadata.css = input.toLowerCase()+'InputField';
				 return value;
			 }
		 },
		 // DRID
		 {
			 text: "DR ID",
			 dataIndex: 'REQUEST_NUMBER',
			 sortable: true,
			 //dbTable: 'SENT_REQUESTS',
			 align: 'center',
			 hidden: false,
			 autoSizeColumn : true,
			 filter:  {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 fieldType: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 }
		 },
		 // Petición
		 {
			 text: "Petici\u00F3n",
			 dataIndex: 'CR_PREALTA',
			 sortable: true,
			 align:'center',
			 autoSizeColumn : true,
			 hidden: false,
			 //dbTable: 'CATALOGUE_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var cspShow = record.get('CATALOGUE_REQUEST_SHOW');				
				 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				 return value;
			 }
		 },
		 // Nº de procedimiento
		 {
			 text: "N\u00ba procedimiento",
			 dataIndex: 'PROCEDURE_NUMBER',
			 sortable: true,
			 align: 'center',
			 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			 autoSizeColumn : true,
			 hidden: false,
			 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter:  {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 fieldType: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 }
		 },
		 // Fecha de inicio
		 {
			 text: "Fecha de inicio",
			 dataIndex: 'START_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: true,
			 hidden : false,
			 autoSizeColumn : true,
			 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Fecha de fin
		 {
			 text: "Fecha de fin",
			 dataIndex: 'END_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: true,
			 hidden : false,
			 autoSizeColumn : true,
			 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Código de grupo
		 {
			 text: "C&oacute;digo de Grupo",
			 dataIndex: 'READABLE_COD_GRUPO',
			 sortable: true,
			 align: 'center',
			 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			 autoSizeColumn : true,
			 hidden: false,
			 filter:  {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 }
		 },
		 // Fecha de creación 
		 {
			 text: "Fecha de creaci\u00F3n",
			 dataIndex: 'CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 //dbTable: 'SENT_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 autoSizeColumn : true,
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Fecha del mandamiento judicial
		 {
			 text: "Fecha del mandamiento",
			 dataIndex: 'WARRANT_DOCUMENT_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 autoSizeColumn : true,
			 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 format: 'd/m/Y',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Operadora
		 {
			 text: "Operadora",
			 dataIndex: 'CSP_SHOW',
			 sortable: true,
			 align:'center',
			 autoSizeColumn : true,
			 hidden: false,
			 //dbTable: 'CSPS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var cspShow = record.get('CSP_SHOW');				
				 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				 return value;
			 }
		 },
		 // Incidencias
		 {
				text: "Incidencias",
				dataIndex: 'INCIDENCE_COUNT',
				sortable: true,
				align: 'center',
				hidden: false,
				autoSizeColumn : true,
				filter: {
					//DBtable -> tabla sobre la que realizar el filtrado
					dbTable: 'SENT_REQUEST_GRID_VIEW',
		         	type: 'booleanNumber',	
		         	noText: 'Sin incidencias',
		         	yesText: 'Con incidencias',
		         	defaultValue: null
				}
				/*
		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
				{
		        	//Comprobamos el valor de INCIDENCE_COUNT para mostrar un 'NO' si es 0 o un 'Si' en cualquier otro caso
					var hasIncidences = 'No';
					if(value > 0){
						hasIncidences = 'Si';
					}	
					return hasIncidences;
				}
				*/
		 },
		 
		 {
			 text: "Prioridad",
			 dataIndex: 'PRIORITY_ID',
			 sortable: true,
			 align:'center',
			 //hidden: false,
			 hidden : true,
			 autoSizeColumn : true,
			 //dbTable: 'SENT_REQUESTS',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'list',
				 options: [[1,'Normal'], [2,'Urgente'], [3,'De emergencia']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var priorityShow = record.get('PRIORITY_DESC');				
				 metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
				 /*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
				  * ID que hacemos a trav�s del dataIndex del store del grid.*/
				 value=priorityShow;
				 return value;
			 }
		 },
		 
		 {
			 text: "Creada por </br> Usuario",
			 dataIndex: 'USER_NAME',
			 sortable: true,
			 align:'center',
			 //hidden: false,
			 hidden : true,
			 autoSizeColumn : true,
			 //dbTable: 'SENT_REQUESTS',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 fieldType: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 }
		 },
		 
		 {
			 text: "Original </br> Mandamiento",
			 dataIndex: 'ORIGINAL_WARRANT_DATE',
			 sortable: true,
			 align:'center',
			 //hidden: false,
			 hidden : true,
			 autoSizeColumn : true,
			 //dbTable: 'WARRANTS',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'boolean',	
				 noText: 'No',
				 yesText: 'Si',
				 defaultValue: null
			 },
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
		 
		 /// A partir de aqui, las columnas ya no van a ser visibles
		
		 {
			 text: "N\u00ba referencia interna",
			 dataIndex: 'NUM_REF_INTERNA',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 hidden: true,
			 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter:  {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 fieldType: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 }
		 },
		 {
			 text: "N\u00ba mandamiento judicial",
			 dataIndex: 'WARRANT_ID_XML',
			 sortable: true,
			 align: 'center',
			 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			 width: '20%',
			 hidden: true,
			 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter:  {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
		//	                    			 type: 'string',
		//	                    			 fieldType: 'string',
		//	                    			 itemDefaults: {
		//	                    			 emptyText: ''
		//	                    			 }
			 }
		 },    
		 
		 {
			 text: "Fecha de Creaci&oacute;n del Mandamiento",
			 dataIndex: 'WARRANT_CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: true,
			 width: '20%',
			 //dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 
		 {
			 text: "Estado </br> solicitado",
			 dataIndex: 'REQUEST_STATUS_ID',
			 sortable: true,
			 align: 'center',
			 hidden: true,
			 //dbTable: 'REQUEST_STATUS',
			 filter: {
				 dbTable: 'SENT_REQUEST_GRID_VIEW',
				 type: 'list',
				 options: [[0,'Estado Solicitado'], [1,'Preparado'], [2,'Resultado Incompleto Preparado'], [3,'No Preparado'], [4,'Error'], [5,'En Entrega'], [6,'Request ID Invalido']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var StatusRequested = record.get('REQUEST_STATUS_SHOW').replace(/\s+/g, '');
				 StatusRequested = StatusRequested.replace('(','');
				 StatusRequested = StatusRequested.replace(')','');
				 metadata.tdAttr = 'data-qtip="'+StatusRequested+'" ';
				 metadata.css = StatusRequested.toLowerCase()+'StatusRequested';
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
 ];

	return columnsConfig;
}


/*FIXME ticket 0003154 - Cargar la configuraci�n de una BBDD o similar*/
/**
 * Funcion para cargar las columnas del grid de peticiones de HI1 en el modulo de mandamientos.
 * @returns
 */
function getWarrantILCGridColumns(){

	var columnsConfig;
	
	if(front.globalVariables.organization === 'GC'){
		columnsConfig = getGCConfigColumnILC();
	}else if (front.globalVariables.organization === 'DGP'){
		columnsConfig = getCNPConfigColumnILC();
	}else{
		columnsConfig = getCNPConfigColumnILC();
	}
	return columnsConfig;
}


/*FIXME ticket 0003154 - Cargar la configuraci�n de una BBDD o similar*/
/**
 * Funcion para cargar las columnas en modo GC para HI1
 * @returns
 */
function getGCConfigColumnILC(){
	var columnsConfig = [
	                     {
	                    	 text: "Prioridad",
	                    	 dataIndex: 'HI1_PRIORITY_ID',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: false,
	                    	 filter: {
	                    		 //DBtable -> tabla sobre la que realizar el filtrado
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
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
	                    	 text: "Tipo de Archivo",
	                    	 dataIndex: 'HI1_FILE_TYPE_ID',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 hidden: false,
	                    	 width: '15%',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 options: [[1,'Alta'], [2,'Prorroga'], [3,'Cese']]
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var hi1FileDesc = record.get('HI1_FILE_TYPE_DESC');
	                    		 metadata.tdAttr = 'data-qtip="'+hi1FileDesc+'" ';
	                    		 //metadata.css = 'rdhiStatus_'+hiStatus;
	                    		 return hi1FileDesc;
	                    	 }
	                     },
	         	 		 {
	         	 			text: "Incidencias",
	         	 			dataIndex: 'INCIDENCE_COUNT',
	         	 			sortable: true,
	         	 			align: 'center',
	         	 			hidden: false,
	         	 			width: '13%',
	         	 			filter: {
	         	 				//DBtable -> tabla sobre la que realizar el filtrado
	         	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
	         	             	type: 'booleanNumber',	
	                         	noText: 'Sin incidencias',
	                         	yesText: 'Con incidencias',
	         	             	defaultValue: null
	         	 			}
	         	 			/*
	         	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
	         	 			{
	         	 				var hasIncidences = 'No';
	         	 				if(value > 0){
	         	 					hasIncidences = 'Si';
	         	 				}
	         	 	        	return hasIncidences;
	         	 			}
	         	 			*/
	         	 		 },
	                     {
	                    	 text: "Operadora",
	                    	 dataIndex: 'CSP_SHOW',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 width: '13%',
	                    	 hidden: false,
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var cspShow = record.get('CSP_SHOW');				
	                    		 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
	                    		 return value;
	                    	 }
	                     },
	                     {
	                    	 text: "Dato Aportado",
	                    	 dataIndex: 'INPUT_FIELD_VALUE',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 width: '20%',
	                    	 hidden: false,
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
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
	                    	 text: "Tipo de Dato Aportado",
	                    	 dataIndex: 'INTERCEPTION_CRITERIA_ID',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 hidden: false,
	                    	 width: '20%',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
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
	                    	 text: "Fecha de creaci\u00F3n",
	                    	 dataIndex: 'CREATION_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: true,
	                    	 width: '20%',
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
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
	                    	 hidden: false,
	                    	 width: '20%',
	                    	 //flex: 1,
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },
	                     {
	                    	 text: "Fecha de fin",
	                    	 dataIndex: 'END_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: false,
	                    	 width: '20%',
	                    	 //flex: 1,
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },
	                     {
	                    	 text: "N\u00ba referencia interna",
	                    	 dataIndex: 'NUM_REF_INTERNA',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 width: '20%',
	                    	 hidden: true,
	                    	 dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
	                    	 filter:  {
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 fieldType: 'string',
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
	                    	 }
	                     },
	                     {
	                    	 text: "N\u00ba mandamiento judicial",
	                    	 dataIndex: 'WARRANT_ID_XML',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 width: '20%',
	                    	 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
	                    	 hidden: true,
	                    	 filter:  {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 fieldType: 'string',
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
	                    	 }
	                     },
	                     {
	                    	 text: "Fecha de Creaci&oacute;n del Mandamiento",
	                    	 dataIndex: 'WARRANT_CREATION_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: true,
	                    	 width: '20%',
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },
	                     {
	                    	 text: "Fecha del mandamiento",
	                    	 dataIndex: 'WARRANT_DOCUMENT_DATE',
	                    	 xtype: 'datecolumn',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: false,
	                    	 width: '20%',
	                    	 format: 'd/m/Y H:i:s',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'date',
	                    		 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	                    	 }
	                     },

	                     {
	                    	 text: "Original </br> Mandamiento",
	                    	 dataIndex: 'ORIGINAL_WARRANT_DATE',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 hidden: true,
	                    	 filter: {
	                    		 //DBtable -> tabla sobre la que realizar el filtrado
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'boolean',	
	                    		 noText: 'No',
	                    		 yesText: 'Si',
	                    		 defaultValue: null
	                    	 },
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
	                    	 text: "C&oacute;digo de Grupo",
	                    	 dataIndex: 'READABLE_COD_GRUPO',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
	                    	 width: '18%',
	                    	 hidden: false,
	                    	 filter:  {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
	                    	 }
	                     },
	                     {
	                    	 text: "Creado por </br> Usuario",
	                    	 dataIndex: 'USER_NAME',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 hidden: true,
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 fieldType: 'string',
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
	                    	 }
	                     },
	                     {
	                    	 text: "Peticion",
	                    	 dataIndex: 'HI1_REQUEST_TYPE_ID',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 hidden: false,
	                    	 width: '20%',
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 options: [[1,'Email'], [2,'Internet'], [3,'Interceptacion Telefonica']]
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store){
	                    		 var input = record.get('HI1_REQUEST_TYPE_NAME');
	                    		 var catalog = record.get('CR_SHOW');
	                    		 metadata.tdAttr = 'data-qtip="'+catalog+'" ';
	                    		 metadata.css = input.toLowerCase()+'InputField';
	                    		 return input;
	                    	 }
	                     },  
	                     {
	                    	 text: "N\u00ba procedimiento",
	                    	 dataIndex: 'PROCEDURE_NUMBER',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 width: '18%',
	                    	 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
	                    	 hidden: false,
	                    	 filter:  {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 fieldType: 'string',
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
	                    	 }
	                     },
	                     {
	                    	 text: "LIID",
	                    	 dataIndex: 'FINAL_LIID',
	                    	 sortable: true,
	                    	 align: 'center',
	                    	 hidden: false,
	                    	 width: '25%',
	                    	 filter:  {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'frontFilterString'
//	                    			 type: 'string',
//	                    			 fieldType: 'string'
	                    			 //,
//	                    			 itemDefaults: {
//	                    			 emptyText: ''
//	                    			 }
	                    	 }
	                     },
	                     {
	                    	 text: "Integr.",
	                    	 dataIndex: 'API_STATUS_ID',
	                    	 sortable: false,
	                    	 align:'center',
	                    	 width: 65,
	                    	 hidden: false,
	                    	 //Deshabilita el menu para filtrar y ordenar
	                    	 //menuDisabled: true,
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 options: [[1,'Ok'], [2,'Pendiente'], [3,'Error']]//dynaFilters('FLOW_STATE')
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
	                    		 //return rdhiStatus;
	                    	 }
	                     },
	                     {
	                    	 text: "Estado",
	                    	 dataIndex: 'HI_STATE_ID',
	                    	 sortable: true,
	                    	 align:'center',
	                    	 width: 75,
	                    	 hidden: true,
	                    	 filter: {
	                    		 dbTable: 'HI1_REQUEST_GRID_VIEW',
	                    		 type: 'list',
	                    		 options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal']]
	                    	 },
	                    	 renderer: function(value, metadata, record, rowIndex, colIndex, store)
	                    	 {
	                    		 var rdhiStatus = record.get('HI_STATE_ID');
	                    		 var rdhiStatusShow = record.get('HI_STATE_SHOW');
	                    		 metadata.tdAttr = 'data-qtip="'+rdhiStatusShow+'" ';
	                    		 metadata.css = 'rdhiStatus_'+rdhiStatus;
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
//	     		 	    {
//	     					text: "N.I.V.",
//	     					dataIndex: 'NIV',
//	     					sortable: true,
//	     					align: 'center',
//	     					autoSizeColumn : true, 
//	     					hidden: true,
//	     					filter:  {
//	     						dbTable: 'HI1_REQUEST_GRID_VIEW',
//	     						type: 'frontFilterString'
//	     			        }
//	     				}
	                     ];
	
	return columnsConfig;
}

/*FIXME ticket 0003154 - Cargar la configuraci�n de una BBDD o similar*/
/**
 * Funcion para cargar las columnas en modo CNP para HI1
 * Se sigue el siguiente orden de columnas: 
 * Estado | Integración | Tipo de archivo | Tipo de dato | Dato aportado | LIID | Nº Procedimiento | 
 * Fecha de Inicio | Fecha de Fin | Código de Grupo | Fecha de Creación | Fecha del Mandamiento Judicial | 
 * Operadora | Petición | Incidencias 
 * @returns
 */
function getCNPConfigColumnILC(){
	var columnsConfig = [
		 // Estado
		 {
			 text: "Estado",
			 dataIndex: 'HI_STATE_ID',
			 sortable: true,
			 align:'center',
			 autoSizeColumn : true,
			 hidden: false,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'list',
				 options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var rdhiStatus = record.get('HI_STATE_ID');
				 var rdhiStatusShow = record.get('HI_STATE_SHOW');
				 metadata.tdAttr = 'data-qtip="'+rdhiStatusShow+'" ';
				 metadata.css = 'rdhiStatus_'+rdhiStatus;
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
		 // Integración
		 {
			 text: "Integr.",
			 dataIndex: 'API_STATUS_ID',
			 sortable: false,
			 align:'center',
			 width: 65,
			 hidden: false,
			 autoSizeColumn : true,
			 //Deshabilita el menu para filtrar y ordenar
			 //menuDisabled: true,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'list',
				 options: [[1,'Ok'], [2,'Pendiente'], [3,'Error']]//dynaFilters('FLOW_STATE')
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
				 //return rdhiStatus;
			 }
		 },
		 // Tipo de archivo
		 {
			 text: "Tipo de Archivo",
			 dataIndex: 'HI1_FILE_TYPE_ID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 autoSizeColumn : true,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'list',
				 options: [[1,'Alta'], [2,'Prorroga'], [3,'Cese']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var hi1FileDesc = record.get('HI1_FILE_TYPE_DESC');
				 metadata.tdAttr = 'data-qtip="'+hi1FileDesc+'" ';
				 //metadata.css = 'rdhiStatus_'+hiStatus;
				 return hi1FileDesc;
			 }
		 },
		 // Tipo de dato aportado
		 {
			 text: "Tipo de Dato Aportado",
			 dataIndex: 'INTERCEPTION_CRITERIA_ID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 autoSizeColumn : true,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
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
		 // Dato aportado
		 {
			 text: "Dato Aportado",
			 dataIndex: 'INPUT_FIELD_VALUE',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 hidden: false,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
//					 type: 'string',
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var input = record.get('INPUT_FIELD_VALUE');
				 metadata.tdAttr = 'data-qtip="'+input+'" ';
				 metadata.css = input.toLowerCase()+'InputField';
				 return value;
			 }
		 },
		 // LIID
		 {
			 text: "LIID",
			 dataIndex: 'FINAL_LIID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 autoSizeColumn : true,
			 filter:  {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
//					 type: 'string',
//					 fieldType: 'string'
//					 ,
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 }
		 },
		 // Nº de procedimiento
		 {
			 text: "N\u00ba procedimiento",
			 dataIndex: 'PROCEDURE_NUMBER',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			 //hidden: true,
			 hidden : false,
			 filter:  {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
//					 type: 'string',
//					 fieldType: 'string',
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 }
		 },
		 // Fecha de inicio
		 {
			 text: "Fecha de inicio",
			 dataIndex: 'START_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: true,
			 hidden : false,
			 autoSizeColumn : true,
			 //flex: 1,
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Fecha de fin
		 {
			 text: "Fecha de fin",
			 dataIndex: 'END_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 //hidden: true,
			 hidden : false,
			 autoSizeColumn : true,
			 //flex: 1,
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Código de grupo
		 {
			 text: "C&oacute;digo de Grupo",
			 dataIndex: 'READABLE_COD_GRUPO',
			 sortable: true,
			 align: 'center',
			 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			 autoSizeColumn : true,
			 hidden: false,
			 filter:  {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
//					 type: 'string',
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 }
		 },
		 // Fecha de creación
		 {
			 text: "Fecha de creaci\u00F3n",
			 dataIndex: 'CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 autoSizeColumn : true,
			 format: 'd/m/Y H:i:s',
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Fecha del mandamiento
		 {
			 text: "Fecha del mandamiento",
			 dataIndex: 'WARRANT_DOCUMENT_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: false,
			 autoSizeColumn : true,
			 format: 'd/m/Y',
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Operadora
		 {
			 text: "Operadora",
			 dataIndex: 'CSP_SHOW',
			 sortable: true,
			 align:'center',
			 autoSizeColumn : true,
			 hidden: false,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
//					 type: 'string',
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store)
			 {
				 var cspShow = record.get('CSP_SHOW');				
				 metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				 return value;
			 }
		 },
		 // Petición
		 {
			 text: "Peticion",
			 dataIndex: 'HI1_REQUEST_TYPE_ID',
			 sortable: true,
			 align: 'center',
			 hidden: false,
			 autoSizeColumn : true,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'list',
				 options: [[1,'Email'], [2,'Internet'], [3,'Interceptacion Telefonica']]
			 },
			 renderer: function(value, metadata, record, rowIndex, colIndex, store){
				 var input = record.get('HI1_REQUEST_TYPE_NAME');
				 var catalog = record.get('CR_SHOW');
				 metadata.tdAttr = 'data-qtip="'+catalog+'" ';
				 metadata.css = input.toLowerCase()+'InputField';
				 return input;
			 }
		 },
		 // Incidencias
		 {
 			text: "Incidencias",
 			dataIndex: 'INCIDENCE_COUNT',
 			sortable: true,
 			align: 'center',
 			hidden: false,
 			autoSizeColumn : true,
 			filter: {
 				//DBtable -> tabla sobre la que realizar el filtrado
 				dbTable: 'HI1_REQUEST_GRID_VIEW',
             	type: 'booleanNumber',	
             	noText: 'Sin incidencias',
             	yesText: 'Con incidencias',
             	defaultValue: null
 			}
 			/*
 	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
 			{
 				var hasIncidences = 'No';
 				if(value > 0){
 					hasIncidences = 'Si';
 				}
 	        	return hasIncidences;
 			}
 			*/
	 	 },
		 
		 {
			 text: "Creado por </br> Usuario",
			 dataIndex: 'USER_NAME',
			 sortable: true,
			 align: 'center',
			 //hidden: false,
			 hidden : true,
			 autoSizeColumn : true,
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
//					 type: 'string',
//					 fieldType: 'string',
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 }
		 },
		  
		 {
			 text: "N\u00ba referencia interna",
			 dataIndex: 'NUM_REF_INTERNA',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 hidden: true,
			 dbTable: 'WARRANTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
			 filter:  {
				 type: 'frontFilterString'
//					 type: 'string',
//					 fieldType: 'string',
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 }
		 },
		 
		 {
			 text: "Original </br> Mandamiento",
			 dataIndex: 'ORIGINAL_WARRANT_DATE',
			 sortable: true,
			 align:'center',
			 //hidden: false,
			 hidden : true,
			 autoSizeColumn : true,
			 filter: {
				 //DBtable -> tabla sobre la que realizar el filtrado
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'boolean',	
				 noText: 'No',
				 yesText: 'Si',
				 defaultValue: null
			 },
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
//		 {
//		 text: "C&oacute;digo de Grupo",
//		 dataIndex: 'COD_GRUPO',
//		 sortable: true,
//		 align: 'center',
//		 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//		 width: '18%',
//		 hidden: false,
//		 filter:  {
//		 dbTable: 'HI1_REQUEST_GRID_VIEW',
//		 type: 'string',
//		 itemDefaults: {
//		 emptyText: ''
//		 }
//		 }
//		 },
		 
		 {
			 text: "N\u00ba mandamiento judicial",
			 dataIndex: 'WARRANT_ID_XML',
			 sortable: true,
			 align: 'center',
			 autoSizeColumn : true,
			 //flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			 hidden: true,
			 filter:  {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'frontFilterString'
//					 type: 'string',
//					 fieldType: 'string',
//					 itemDefaults: {
//					 emptyText: ''
//					 }
			 }
		 },
		 
//		 {
//		 text: "Prioridad",
//		 dataIndex: 'HI1_PRIORITY_DESC',
//		 sortable: true,
//		 align:'center',
//		 hidden: true,
//		 dbTable: 'HI1_PRIORITIES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//		 filter: {
//		 type: 'list',
//		 options: [['Normal', 'Normal'], ['Urgente', 'Urgente']]
//		 },
//		 renderer: function(value, metadata, record, rowIndex, colIndex, store)
//		 {
//		 var priorityShow = record.get('HI1_PRIORITY_DESC');				
//		 metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//		 /*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//		 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//		 value=priorityShow;
//		 return value;
//		 }
//		 },
		 {
			 text: "Prioridad",
			 dataIndex: 'HI1_PRIORITY_ID',
			 sortable: true,
			 align:'center',
			 hidden: true,
			 autoSizeColumn : true,
			 filter: {
				 //DBtable -> tabla sobre la que realizar el filtrado
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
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
			 text: "Fecha de Creaci&oacute;n del Mandamiento",
			 dataIndex: 'WARRANT_CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: true,
			 autoSizeColumn : true,
			 format: 'd/m/Y H:i:s',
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
	];
	return columnsConfig;
}