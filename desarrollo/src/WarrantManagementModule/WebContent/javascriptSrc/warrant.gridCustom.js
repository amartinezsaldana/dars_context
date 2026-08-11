/**
 * Función para añadir las columnas al grid de mandamientos en el módulo de Mandamientos
 */
function getWarrantGridColumns() {	
	var columnsConfig;
	
	if(front.globalVariables.organization === 'GC'){
		columnsConfig = getGCConfigColumnsWarrant();
	}else if (front.globalVariables.organization === 'DGP'){
		columnsConfig = getCNPConfigColumnsWarrant();
	}else{
		columnsConfig = getCNPConfigColumnsWarrant();
	}
	return columnsConfig;
}

/**
 * Función para cargar las columnas en modo GC en el grid de mandamientos
 */
function getGCConfigColumnsWarrant() {
	var columnsConfig = [
		
		{
			text: "Original Recibido",
			dataIndex: 'ORIGINAL_WARRANT_DATE',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				dbTable: 'WARRANTS_GRID_VIEW',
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
		     text: "C&oacute;digo del Mandamiento",
		     dataIndex: 'WARRANT_ID_XML',
		     sortable: true,
		     align:'center',
		     //flex: 1,
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: false,
		     filter: {
		    	 dbTable: 'WARRANTS_GRID_VIEW',
		    	 type: 'frontFilterString'
//		    	 type: 'string',
//					fieldType: 'string',
//		            itemDefaults: {
//		                emptyText: ''
//		            }
		     }
		 },
		 {
		     text: "Juzgado",
		     dataIndex: 'COURT_DESC',
		     sortable: true,
		     align:'center',
		     //flex: 1,
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: false,
		     filter: {
		    	dbTable: 'WARRANTS_GRID_VIEW',
		    	type: 'frontFilterString'
//		    	type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
		     },
		     renderer: function(value, metadata, record, rowIndex, colIndex, store)
 			 {
 				var court = record.get('COURT_DESC');				
 				metadata.tdAttr = 'data-qtip="'+court+'" ';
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
				dbTable: 'WARRANTS_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
 	    {
			text: "Operadora",
			dataIndex: 'CSP_SHOW',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter:  {
				dbTable: 'WARRANTS_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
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
 	        text: "Fecha del Mandamiento",
 	        dataIndex: 'WARRANT_DOCUMENT_DATE',
 	        xtype: 'datecolumn',
 	        sortable: true,
 	        align:'center',
 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			hidden: false,
 	        format: 'd/m/Y',
 	        filter: {
 	        	dbTable: 'WARRANTS_GRID_VIEW',
 	        	type: 'date',
 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
 	        }
 	    },
 		{
 	        text: "Fecha de creaci\u00F3n en el Sistema",
 	        dataIndex: 'WARRANT_CREATION_DATE',
 	        xtype: 'datecolumn',
 	        sortable: true,
 	        align:'center',
 	        width: 220,
 			hidden: true,
 	        format: 'd/m/Y H:i:s',
 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 	        filter: {
 	        	dbTable: 'WARRANTS_GRID_VIEW',
 	        	type: 'date',
 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
 	        }
 	    },
 		{
 	        text: "Fecha de recepci\u00F3n del Mandamiento",
 	        dataIndex: 'ORIGINAL_WARRANT_DATE',
 	        xtype: 'datecolumn',
 	        sortable: true,
 	        align:'center',
 	        width: 220,
 			hidden: true,
 	        format: 'd/m/Y H:i:s',
 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 	        filter: {
 	        	dbTable: 'WARRANTS_GRID_VIEW',
 	        	type: 'date',
 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
 	        }
 	    },
		{
 			text: "N\u00ba de Procedimiento",
 			dataIndex: 'PROCEDURE_NUMBER',
 			sortable: true,
 			align: 'center',
 			hidden: false,
 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			filter: {
 				dbTable: 'WARRANTS_GRID_VIEW',
 				type: 'frontFilterString'
// 				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            } 	        
 	        }
 		},
		 {
		     text: "Tipo de procedimiento",
		     dataIndex: 'PROCEDURE_TYPE_DESC',
		     sortable: true,
		     align:'center',
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: false,
		     filter: {
		    	dbTable: 'WARRANTS_GRID_VIEW',
		    	type: 'frontFilterString'
//		    	type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
		     },
		     renderer: function(value, metadata, record, rowIndex, colIndex, store)
 			 {
 				var procType = record.get('PROCEDURE_TYPE_DESC');				
 				metadata.tdAttr = 'data-qtip="'+procType+'" ';
 				return value;
 			 }
		 },			 
 		{
 			text: "Tipo de peticiones",
 			dataIndex: 'WARRANT_REQUEST_TYPE_ID',
 			sortable: true,
 			align: 'center',
 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			hidden: false,
 			filter:  {
 				dbTable: 'WARRANTS_GRID_VIEW',
 				type: 'list',
		     	options: [[1,'CD'], [2,'ILC'], [3,'CD+ILC']]	
 	        },
 	        renderer: function(value, metadata, record, rowIndex, colIndex, store) {
 	        	var requestType = record.get('WARRANT_REQUEST_TYPE_NAME');
 	        	value = requestType;
 	        	return value;
 	        }
 		},
 		{
 			text: "Estado",
 			dataIndex: 'WARRANT_STATE_ID',
 			sortable: true,
 			align: 'center',
 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			hidden: false,
 			filter:  {
 				dbTable: 'WARRANTS_GRID_VIEW',
 				type: 'list',
		     	options: [[1,'Pendiente'], [2,'Pte. Por Rechazo'],[3, 'Tramitado']]	 	            
 	        },
 	        renderer: function(value, metadata, record, rowIndex, colIndex, store) {
 	        	var stateValue = record.get('WARRANT_STATE_NAME');
 	        	value = stateValue;
 	        	return value;
 	        }
 		}
		
	];
	return columnsConfig;
}

/**
 * Función para cargar las columnas en modo CNP del grid de mandamientos en el módulo de mandamientos
 * Se sigue el siguiente orden de columnas:
 * Original Recibido | Código de Grupo | Tipo de Petición | Estado | Nº de Procedimiento | Fecha del Mandamiento | 
 * Operadora | Código del Mandamiento | Juzgado | Fecha de Creación
 */
function getCNPConfigColumnsWarrant() {
	var columnsConfig = [
		// Original recibido
		{
			text: "Original Recibido",
			dataIndex: 'ORIGINAL_WARRANT_DATE',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				dbTable: 'WARRANTS_GRID_VIEW',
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
				dbTable: 'WARRANTS_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
		// tipo de peticiones
		{
 			text: "Tipo de peticiones",
 			dataIndex: 'WARRANT_REQUEST_TYPE_ID',
 			sortable: true,
 			align: 'center',
 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			hidden: false,
 			filter:  {
 				dbTable: 'WARRANTS_GRID_VIEW',
 				type: 'list',
		     	options: [[1,'CD'], [2,'ILC'], [3,'CD+ILC']]	
 	        },
 	        renderer: function(value, metadata, record, rowIndex, colIndex, store) {
 	        	var requestType = record.get('WARRANT_REQUEST_TYPE_NAME');
 	        	value = requestType;
 	        	return value;
 	        }
 		},
		// Estado
 		{
 			text: "Estado",
 			dataIndex: 'WARRANT_STATE_ID',
 			sortable: true,
 			align: 'center',
 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			hidden: false,
 			filter:  {
 				dbTable: 'WARRANTS_GRID_VIEW',
 				type: 'list',
		     	options: [[1,'Pendiente'], [2,'Pte. Por Rechazo'],[3, 'Tramitado']]	 	            
 	        },
 	        renderer: function(value, metadata, record, rowIndex, colIndex, store) {
 	        	var stateValue = record.get('WARRANT_STATE_NAME');
 	        	value = stateValue;
 	        	return value;
 	        }
 		},
 		// Nº de procedimiento
 		{
 			text: "N\u00ba de Procedimiento",
 			dataIndex: 'PROCEDURE_NUMBER',
 			sortable: true,
 			align: 'center',
 			hidden: false,
 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			filter: {
 				dbTable: 'WARRANTS_GRID_VIEW',
 				type: 'frontFilterString'
// 				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            } 	        
 	        }
 		},
 		// Fecha del mandamiento
 		{
 	        text: "Fecha del Mandamiento",
 	        dataIndex: 'WARRANT_DOCUMENT_DATE',
 	        xtype: 'datecolumn',
 	        sortable: true,
 	        align:'center',
 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 			hidden: false,
 	        format: 'd/m/Y',
 	        filter: {
 	        	dbTable: 'WARRANTS_GRID_VIEW',
 	        	type: 'date',
 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
 	        }
 	    },
 		// Operadora
 	    {
			text: "Operadora",
			dataIndex: 'CSP_SHOW',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter:  {
				dbTable: 'WARRANTS_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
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
		// Código del mandamiento
		{
		     text: "C&oacute;digo del Mandamiento",
		     dataIndex: 'WARRANT_ID_XML',
		     sortable: true,
		     align:'center',
		     //flex: 1,
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: false,
		     filter: {
		    	 dbTable: 'WARRANTS_GRID_VIEW',
		    	 type: 'frontFilterString'
//		    	 type: 'string',
//					fieldType: 'string',
//		            itemDefaults: {
//		                emptyText: ''
//		            }
		     }
		 },
		 // Juzgado
		 {
		     text: "Juzgado",
		     dataIndex: 'COURT_DESC',
		     sortable: true,
		     align:'center',
		     //flex: 1,
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: false,
		     filter: {
		    	dbTable: 'WARRANTS_GRID_VIEW',
		    	type: 'frontFilterString'
//		    	type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
		     },
		     renderer: function(value, metadata, record, rowIndex, colIndex, store)
 			 {
 				var court = record.get('COURT_DESC');				
 				metadata.tdAttr = 'data-qtip="'+court+'" ';
 				return value;
 			 }
		 },
		 // Fecha de creación
 		 {
 	        text: "Fecha de creaci\u00F3n en el Sistema",
 	        dataIndex: 'WARRANT_CREATION_DATE',
 	        xtype: 'datecolumn',
 	        sortable: true,
 	        align:'center',
 	        //width: 220,
 			//hidden: true,
 	        hidden : false,
 	        format: 'd/m/Y H:i:s',
 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 	        filter: {
 	        	dbTable: 'WARRANTS_GRID_VIEW',
 	        	type: 'date',
 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
 	        }
 	    },
 	    
 		{
 	        text: "Fecha de recepci\u00F3n del Mandamiento",
 	        dataIndex: 'ORIGINAL_WARRANT_DATE',
 	        xtype: 'datecolumn',
 	        sortable: true,
 	        align:'center',
 	        width: 220,
 			hidden: true,
 	        format: 'd/m/Y H:i:s',
 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
 	        filter: {
 	        	dbTable: 'WARRANTS_GRID_VIEW',
 	        	type: 'date',
 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
 	        }
 	    },
		
		 {
		     text: "Tipo de procedimiento",
		     dataIndex: 'PROCEDURE_TYPE_DESC',
		     sortable: true,
		     align:'center',
		     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			 hidden: true,
		     filter: {
		    	dbTable: 'WARRANTS_GRID_VIEW',
		    	type: 'frontFilterString'
//		    	type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
		     },
		     renderer: function(value, metadata, record, rowIndex, colIndex, store)
 			 {
 				var procType = record.get('PROCEDURE_TYPE_DESC');				
 				metadata.tdAttr = 'data-qtip="'+procType+'" ';
 				return value;
 			 }
		 }		 	
	];
	return columnsConfig;
}
