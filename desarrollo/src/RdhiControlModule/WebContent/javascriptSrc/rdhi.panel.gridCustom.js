/**
 * Función para añadir las columnas al grid de peticiones HIA en el módulo de Conservación de datos 
 */
function getHIAGridColumns() {	
	var columnsConfig;
	
	if(front.globalVariables.organization === 'GC'){
		columnsConfig = getGCConfigColumnsHIA();
	}else if (front.globalVariables.organization === 'DGP'){
		columnsConfig = getCNPConfigColumnsHIA();
	}else{
		columnsConfig = getCNPConfigColumnsHIA();
	}
	return columnsConfig;
}

/**
 * Función para cargar las columnas en modo GC en el módulo de Conservación de datos
 */
function getGCConfigColumnsHIA() {
	var columnsConfig = [
		
		{
			text: "Estado de</br>monitorizaci\u00f3n",
			dataIndex: 'RDHI_STATE',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
	        text: "Fecha de creaci\u00F3n",
	        dataIndex: 'CREATION_DATE',
	        xtype: 'datecolumn',
	        sortable: true,
	        align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        format: 'd/m/Y H:i:s',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
	        	type: 'date',
	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
	        }
	    },
	    {
	        text: "Estado",
	        dataIndex: 'FLOW_STATE_ID',
	        sortable: true,
	        align:'center',
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
			text: "Dato Aportado",
			dataIndex: 'INPUT_FIELD_VALUE',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
			filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				itemDefaults: {
//	                emptyText: ''
//	            }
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
	        text: "Petici\u00F3n",
	        dataIndex: 'CR_PREALTA',
	        sortable: true,
	        align:'center',
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        },
	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
			{
				var cspShow = record.get('CATALOGUE_REQUEST_SHOW');				
				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				return value;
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
	        text: "Operadora",
	        dataIndex: 'CSP_SHOW',
	        sortable: true,
	        align:'center',
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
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
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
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
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
			filter:  {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
		{
	        text: "Prioridad",
	        dataIndex: 'PRIORITY_ID',
	        sortable: true,
	        align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
	        text: "Creada por </br> Usuario: ",
	        dataIndex: 'USER_NAME',
	        sortable: true,
	        align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//	        	type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        },sortchange: function(ct, column, direction){
	        	column = 'SENT_REQUEST_GRID_VIEW.'+column.dataIndex;
	        	return column;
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
	    {
			text: "DR ID",
			dataIndex: 'REQUEST_NUMBER',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter:{
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'string',
//				fieldType: 'string',
//				itemDefaults: {
//					emptyText: '',
//					//enableKeyEvents : false
//					//,
//					/*listeners : {
//						specialkey : function (field, e) {
//							if (e.getKey() === e.ENTER) {
//								var filterColumn = this.up('gridcolumn').filter;
//								//Asignando el valor del campo al filtro provocamos que el grid se recargue
//								filterColumn.setValue(field.getValue()); 
//							}
//						}
//					}*/
//				}
			}
	    
		},
		/// A partir de aqui, las columnas ya no van a ser visibles
		
		{
			text: "N\u00ba referencia interna",
			dataIndex: 'NUM_REF_INTERNA',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: true,
			filter:  {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},
		{
			text: "N\u00ba mandamiento judicial",
			dataIndex: 'WARRANT_ID_XML',
			sortable: true,
			align: 'center',
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: true,
			filter:  {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        }
		},    
		{
			text: "Tipo de Dato Aportado",
			dataIndex: 'IN_FIELD_TYPE_SHOW',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: true,
			filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        },
	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
			{
				var input = record.get('IN_FIELD_TYPE_SHOW');
				metadata.tdAttr = 'data-qtip="'+input+'" ';
				return value;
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
	        format: 'd/m/Y H:i:s',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
			hidden: true,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        format: 'd/m/Y H:i:s',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
	        	type: 'date',
	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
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
	        format: 'd/m/Y H:i:s',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        format: 'd/m/Y',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
		}
		
	];
	return columnsConfig;
}

/**
 * Función para cargar las columnas del grid en modo CNP para el módulo de conservación de datos
 * Se sigue el siguiente orden de columnas:
 * Estado  de Monitorización | Estado | Código de Grupo | Nº Procedimiento | Dato Aportado | Petición | 
 * DRID | Fecha de Creación | Fecha de Inicio | Fecha de Fin | Fecha del mandamiento | Operadora |Tipo de Dato Aportado | 
 * Creada por Usuario: | Nº Mandamiento Judicial | Incidencias | Original Mandamiento
 */
function getCNPConfigColumnsHIA() {
	var columnsConfig = [
		// Estado de monitorización
		{
			text: "Estado de</br>monitorizaci\u00f3n",
			dataIndex: 'RDHI_STATE',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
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
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
			filter:  {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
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
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				itemDefaults: {
//	                emptyText: ''
//	            }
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
		// Petición
		{
	        text: "Petici\u00F3n",
	        dataIndex: 'CR_PREALTA',
	        sortable: true,
	        align:'center',
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//	        	type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        },
	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
			{
				var cspShow = record.get('CATALOGUE_REQUEST_SHOW');				
				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
				return value;
			}
	    },
		// DRID
	    {
			text: "DR ID",
			dataIndex: 'REQUEST_NUMBER',
			sortable: true,
			align: 'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter:{
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'string',
//				fieldType: 'string',
//				itemDefaults: {
//					emptyText: '',
//					//enableKeyEvents : false
//					//,
//					/*listeners : {
//						specialkey : function (field, e) {
//							if (e.getKey() === e.ENTER) {
//								var filterColumn = this.up('gridcolumn').filter;
//								//Asignando el valor del campo al filtro provocamos que el grid se recargue
//								filterColumn.setValue(field.getValue()); 
//							}
//						}
//					}*/
//				}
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
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
	        	type: 'date',
	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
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
	        format: 'd/m/Y H:i:s',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        format: 'd/m/Y H:i:s',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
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
				//DBtable -> tabla sobre la que realizar el filtrado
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
	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: false,
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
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
	    // Tipo de dato aportado
	    {
			text: "Tipo de Dato Aportado",
			dataIndex: 'IN_FIELD_TYPE_SHOW',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			//hidden: true,
			hidden: false,
			filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        },
	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
			{
				var input = record.get('IN_FIELD_TYPE_SHOW');
				metadata.tdAttr = 'data-qtip="'+input+'" ';
				return value;
			}
		},
	    // Creada por usuario
		{
	        text: "Creada por </br> Usuario: ",
	        dataIndex: 'USER_NAME',
	        sortable: true,
	        align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//	        	type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
	        },sortchange: function(ct, column, direction){
	        	column = 'SENT_REQUEST_GRID_VIEW.'+column.dataIndex;
	        	return column;
	        }
	    },
		// Nº mandamiento judicial
	    {
			text: "N\u00ba mandamiento judicial",
			dataIndex: 'WARRANT_ID_XML',
			sortable: true,
			align: 'center',
			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			//hidden: true,
			hidden : false,
			filter:  {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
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
		// Original del mandamiento
		{
	        text: "Original </br> Mandamiento",
	        dataIndex: 'ORIGINAL_WARRANT_DATE',
	        sortable: true,
	        align:'center',
			hidden: false,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
	    
		{
	        text: "Prioridad",
	        dataIndex: 'PRIORITY_ID',
	        sortable: true,
	        align:'center',
			hidden: true,
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
	    
		/// A partir de aqui, las columnas ya no van a ser visibles
		
		{
			text: "N\u00ba referencia interna",
			dataIndex: 'NUM_REF_INTERNA',
			sortable: true,
			align: 'center',
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			hidden: true,
			filter:  {
				//DBtable -> tabla sobre la que realizar el filtrado
				dbTable: 'SENT_REQUEST_GRID_VIEW',
				type: 'frontFilterString'
//				type: 'string',
//				fieldType: 'string',
//	            itemDefaults: {
//	                emptyText: ''
//	            }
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
	        format: 'd/m/Y H:i:s',
	        filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
			filter: {
				//DBtable -> tabla sobre la que realizar el filtrado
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
