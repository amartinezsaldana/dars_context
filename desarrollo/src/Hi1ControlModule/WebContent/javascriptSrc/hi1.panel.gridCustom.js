/**
 * Función para añadir las columnas al grid de peticiones Hi1 del módulo de Intervención
 */
function getILCGridColumns(me) {
	
	var columnsConfig;
	
	if(front.globalVariables.organization === 'GC'){
		columnsConfig = getGCConfigColumnsILC(me);
	}else if (front.globalVariables.organization === 'DGP'){
		columnsConfig = getCNPConfigColumnsILC(me);
	}else{
		columnsConfig = getCNPConfigColumnsILC(me);
	}
	return columnsConfig;
}

/**
* Función para cargar las columnas en modo GC para el módulo de Intervención
*/
function getGCConfigColumnsILC(me) {
	
	var columnsConfig = [
		
		//Columna para emular el comportamiento del rowExpnder pero con una funcionalidad custom.
    	{
    		dataIndex: 'HI1_ROOT_ID',
    		xtype: 'actioncolumn',
    		width:20,
    		//configuracion necesario para ocultar/deshabilitar el expandir del rowexpander
    		//TODO revisar si esto podria moverse
    		items: [{
    			handler: function(grid, rowIndex, colIndex) {
    				//Solo realizaremos la accion de expandir y contraer en caso de que la peticion tenga peticiones hijas.
    				var record = grid.store.getAt(rowIndex);
    				if(record.data.HI1_ROOT_ID != 0 && record.data.HI1_ROOT_ID != undefined){
    					//rowexpander -> nombre del customrowExpander definido.
    					exp = me.getPlugin('rowexpander');
    					if(exp.isCollapsed(rowIndex)){
    						exp.expand(rowIndex);  
    					}else{
    						exp.collapse(rowIndex);
    					}
    				}
    			},
    			getClass: function(HI1_ROOT_ID) {
    				return HI1_ROOT_ID ? 'x-grid-row-expander' : 'remove';
    			}
    		}]
    	},
	{
	     text: "Estado",
	     dataIndex: 'HI_STATE_ID',
	     sortable: true,
	     align:'center',
	     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		 hidden: false,
	     filter: {
	    	dbTable: 'HI1_REQUEST_GRID_VIEW',
	     	type: 'list',
	     	options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal'], [13,'Cerrado por rechazo']]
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
		 //Deshabilita el menu para filtrar y ordenar
		 //menuDisabled: true,
	     filter: {
	    	dbTable: 'HI1_REQUEST_GRID_VIEW',
	     	type: 'list',
	     	options: [[1,'Ok'], [2,'Pendiente'], [3,'Error']]
	     },
	     renderer: function(value, metadata, record, rowIndex, colIndex, store)
	     {
	    	 var rootReceptionState = record.get('ROOT_RECEPTION_STATE');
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
	    	 
	    	 if(rootReceptionState != 0){
	    		 metadata.css = 'apiRequestsStatus_'+rootReceptionState;
	    	 }
	    	 else{
	    		 metadata.css = 'apiRequestsStatus_'+apiStatus;
	    		 
	    		 if(record.get('HI1_ROOT_ID') != record.get('HI1_REQUEST_PK_ID')){
			    	 var qtip = "<b>Estado Operadora: </b>"+cspStatusShow+"</br><b>Estado WMS: </b>"+wmsStatusShow+"</br><b>Estado Centro de Monitorizaci&oacute;n: </b>"+mcStatusShow;
			    	 metadata.tdAttr = 'data-qtip="'+qtip+'" '; 
	    		 }
	    	 }
	    	 //return rdhiStatus;
	     }
	 },
	    {
		text: "LI ID",
		dataIndex: 'FINAL_LIID',
		sortable: true,
		align: 'center',
		hidden: false,
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		filter:  {
			dbTable: 'HI1_REQUEST_GRID_VIEW',
			type: 'frontFilterString'
//			type: 'string',
//			fieldType: 'string'
        }
	},
	{
			text: "Creado por </br> Usuario",
			dataIndex: 'USER_NAME',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
	{
			text: "Tipo de Archivo",
			dataIndex: 'HI1_FILE_TYPE_ID',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			text: "Inci.",
			dataIndex: 'INCIDENCE_COUNT',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			text: "N\u00ba referencia interna",
			dataIndex: 'NUM_REF_INTERNA',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: true,
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
		{
			text: "N\u00ba procedimiento",
			dataIndex: 'PROCEDURE_NUMBER',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			hidden: true,
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
	{
        text: "Original </br> Mandamiento",
        dataIndex: 'ORIGINAL_WARRANT_DATE',
        sortable: true,
        align:'center',
		hidden: false,
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			text: "N\u00ba mandamiento judicial",
			dataIndex: 'WARRANT_ID_XML',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			hidden: true,
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
	    {
	        text: "Operadora",
	        dataIndex: 'CSP_SHOW',
	        sortable: true,
	        align:'center',
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
	        	type: 'frontFilterString'
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        },
	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
			{
				var cspShow = record.get('CSP_SHOW');				
				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				return value;
			}
	    },
	    {
		text: "C&oacute;digo de Grupo",
		dataIndex: 'READABLE_COD_GRUPO',
		sortable: true,
		align: 'center',
		//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
		hidden: false,
		filter:  {
			dbTable: 'HI1_REQUEST_GRID_VIEW',
			type: 'frontFilterString'
//			type: 'string',
//            itemDefaults: {
//                emptyText: ''
//            }
        }
	},
//    {
//        text: "Prioridad",
//        dataIndex: 'HI1_PRIORITY_DESC',
//        sortable: true,
//        align:'center',
//		hidden: true,
//		//dbTable: 'HI1_PRIORITIES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//        filter: {
//        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//        	type: 'list',
//        	options: [['Normal', 'Normal'], ['Urgente', 'Urgente']]
//        },
//        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//		{
//			var priorityShow = record.get('HI1_PRIORITY_DESC');				
//			metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//			/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//			 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//			value=priorityShow;
//			return value;
//		}
//    },
	{
        text: "Prioridad",
        dataIndex: 'HI1_PRIORITY_ID',
        sortable: true,
        align:'center',
		hidden: true,
		autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			text: "Peticion",
			dataIndex: 'HI1_REQUEST_TYPE_ID',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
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
		},   
	   {
			text: "Tipo de Dato Aportado",
			dataIndex: 'INTERCEPTION_CRITERIA_ID',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			text: "Dato Aportado",
			dataIndex: 'INPUT_FIELD_VALUE',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
	        	type: 'frontFilterString'
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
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
	        text: "Fecha de creaci\u00F3n",
	        dataIndex: 'CREATION_DATE',
	        xtype: 'datecolumn',
	        sortable: true,
	        align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			hidden: true,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			hidden: true,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        //flex: 1,
	        format: 'd/m/Y H:i:s',
	        filter: {
	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
	        	type: 'date',
	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	        }
	    },
//	    {
//			text: "C\u00F3digo de Grupo",
//			dataIndex: 'COD_GRUPO',
//			sortable: false,
//			align: 'center',
//			width: '20%',
//			hidden: true,
//			//dbTable: 'HI1_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//			filter: {
//				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
//	        }
//		 }, 
		 {
			 text: "Fecha de creaci&oacute;n del mandamiento",
			 dataIndex: 'WARRANT_CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: true,
			 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 format: 'd/m/Y',
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 }
// 	    {
//			text: "N.I.V.",
//			dataIndex: 'NIV',
//			sortable: true,
//			align: 'center',
//			autoSizeColumn : true, 
//			hidden: true,
//			filter:  {
//				dbTable: 'HI1_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
//	        }
//		}
		
	];
	return columnsConfig;
}

/**
* Función para cargar las columnas en modo CNP para el módulo de Intervención
* Se sigue el siguiente orden de columnas:
* Estado | Integración | Código de Grupo | Nº procedimiento | Tipo de Archivo | Tipo de Dato  Aportado | 
* Dato Aportado | LIID | Fecha de Inicio | Fecha de Fin | Fecha de Creación | Fecha de Mandamiento | 
* Nº Mandamiento Judicial | Operadora | Incidencias |Creado por usuario |Petición | Original Mandamiento Recibido
*/
function getCNPConfigColumnsILC(me) {
	
	var columnsConfig = [
		
		//Columna para emular el comportamiento del rowExpnder pero con una funcionalidad custom.
    	{
    		dataIndex: 'HI1_ROOT_ID',
    		xtype: 'actioncolumn',
    		width:20,
    		//configuracion necesario para ocultar/deshabilitar el expandir del rowexpander
    		//TODO revisar si esto podria moverse
    		items: [{
    			handler: function(grid, rowIndex, colIndex) {
    				//Solo realizaremos la accion de expandir y contraer en caso de que la peticion tenga peticiones hijas.
    				var record = grid.store.getAt(rowIndex);
    				if(record.data.HI1_ROOT_ID != 0 && record.data.HI1_ROOT_ID != undefined){
    					//rowexpander -> nombre del customrowExpander definido.
    					exp = me.getPlugin('rowexpander');
    					if(exp.isCollapsed(rowIndex)){
    						exp.expand(rowIndex);  
    					}else{
    						exp.collapse(rowIndex);
    					}
    				}
    			},
    			getClass: function(HI1_ROOT_ID) {
    				return HI1_ROOT_ID ? 'x-grid-row-expander' : 'remove';
    			}
    		}]
    	},
    	// Estado
		{
		     text: "Estado",
		     dataIndex: 'HI_STATE_ID',
		     sortable: true,
		     align:'center',
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: false,
		     filter: {
		    	dbTable: 'HI1_REQUEST_GRID_VIEW',
		     	type: 'list',
		     	options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal'], [13,'Cerrado por rechazo']]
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
		 // Integración
		 {
		     text: "Integr.",
		     dataIndex: 'API_STATUS_ID',
		     sortable: false,
		     align:'center',
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: false,
			 //Deshabilita el menu para filtrar y ordenar
			 //menuDisabled: true,
		     filter: {
		    	dbTable: 'HI1_REQUEST_GRID_VIEW',
		     	type: 'list',
		     	options: [[1,'Ok'], [2,'Pendiente'], [3,'Error']]
		     },
		     renderer: function(value, metadata, record, rowIndex, colIndex, store)
		     {
		    	 var rootReceptionState = record.get('ROOT_RECEPTION_STATE');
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
		    	 
		    	 if(rootReceptionState != 0){
		    		 metadata.css = 'apiRequestsStatus_'+rootReceptionState;
		    	 }
		    	 else{
		    		 metadata.css = 'apiRequestsStatus_'+apiStatus;
		    		 
		    		 if(record.get('HI1_ROOT_ID') != record.get('HI1_REQUEST_PK_ID')){
				    	 var qtip = "<b>Estado Operadora: </b>"+cspStatusShow+"</br><b>Estado WMS: </b>"+wmsStatusShow+"</br><b>Estado Centro de Monitorizaci&oacute;n: </b>"+mcStatusShow;
				    	 metadata.tdAttr = 'data-qtip="'+qtip+'" '; 
		    		 }
		    	 }
		    	 //return rdhiStatus;
		     }
		 },
		 // Código de grupo
		 {
			text: "C&oacute;digo de Grupo",
			dataIndex: 'READABLE_COD_GRUPO',
			sortable: true,
			align: 'center',
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
		// Nº de procedimiento
		{
			text: "N\u00ba procedimiento",
			dataIndex: 'PROCEDURE_NUMBER',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			//hidden: true,
			hidden : false,
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
		// Tipo de archivo
		{
			text: "Tipo de Archivo",
			dataIndex: 'HI1_FILE_TYPE_ID',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
	        	type: 'frontFilterString'
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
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
			text: "LI ID",
			dataIndex: 'FINAL_LIID',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
	//			type: 'string',
	//			fieldType: 'string'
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        //flex: 1,
	        format: 'd/m/Y H:i:s',
	        filter: {
	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
	        	type: 'date',
	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
			 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 format: 'd/m/Y',
			 filter: {
				 dbTable: 'HI1_REQUEST_GRID_VIEW',
				 type: 'date',
				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 }
		 },
		 // Nº mandamiento judicial
		 {
			text: "N\u00ba mandamiento judicial",
			dataIndex: 'WARRANT_ID_XML',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			//hidden: true,
			hidden : false,
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//					type: 'string',
//					fieldType: 'string',
//		            itemDefaults: {
//		                emptyText: ''
//		            }
	        }
		},
		// Operadora
		{
	        text: "Operadora",
	        dataIndex: 'CSP_SHOW',
	        sortable: true,
	        align:'center',
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
	        	type: 'frontFilterString'
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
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
			text: "Inci.",
			dataIndex: 'INCIDENCE_COUNT',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
		// Creado por Usuario
		{
			text: "Creado por </br> Usuario",
			dataIndex: 'USER_NAME',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
		// Petición
		{
			text: "Peticion",
			dataIndex: 'HI1_REQUEST_TYPE_ID',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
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
		},   
		// Original del mandamiento recibido
		{
	        text: "Original </br> Mandamiento",
	        dataIndex: 'ORIGINAL_WARRANT_DATE',
	        sortable: true,
	        align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
		// Nº de referencia interna
		{
			text: "N\u00ba referencia interna",
			dataIndex: 'NUM_REF_INTERNA',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: true,
			filter:  {
				dbTable: 'HI1_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
	    
//    {
//        text: "Prioridad",
//        dataIndex: 'HI1_PRIORITY_DESC',
//        sortable: true,
//        align:'center',
//		hidden: true,
//		//dbTable: 'HI1_PRIORITIES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//        filter: {
//        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//        	type: 'list',
//        	options: [['Normal', 'Normal'], ['Urgente', 'Urgente']]
//        },
//        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//		{
//			var priorityShow = record.get('HI1_PRIORITY_DESC');				
//			metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//			/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//			 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//			value=priorityShow;
//			return value;
//		}
//    },
		{
	        text: "Prioridad",
	        dataIndex: 'HI1_PRIORITY_ID',
	        sortable: true,
	        align:'center',
			hidden: true,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
     
//	    {
//			text: "C\u00F3digo de Grupo",
//			dataIndex: 'COD_GRUPO',
//			sortable: false,
//			align: 'center',
//			width: '20%',
//			hidden: true,
//			//dbTable: 'HI1_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
//			filter: {
//				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
//	        }
//		 }, 
		 {
			 text: "Fecha de creaci&oacute;n del mandamiento",
			 dataIndex: 'WARRANT_CREATION_DATE',
			 xtype: 'datecolumn',
			 sortable: true,
			 align:'center',
			 hidden: true,
			 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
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
