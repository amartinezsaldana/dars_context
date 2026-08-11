/* Definicion del grid para RDHI */

/**rdhi.globalVariables.formOrGrid variable global que usaremos para definir dinamicamente los ids tanto del grid, como de todos aquellos
 * componentes que est�n contenidos dentro del mismo, lo formaremos mediante concatenacion de ids.
 */
Ext.define('rdhi.Grid', {
	extend: 'Ext.grid.Panel',
initComponent: function () {
	var me = this;
	/*Solucion para los problemas de visualizacion de los Qtip*/
	if(Ext.isIE9) {    
	     Ext.override(Ext.layout.container.Auto, {
	        measureContentWidth: function() {
	            var width = this.callParent(arguments);
	            return ++width;
	        }
	    });
	}
	Ext.apply(me, {
	plugins: Ext.create('Ext.grid.filters.Filters',{
		pluginId: 'rdhiPluginGridId'+rdhi.globalVariables.formOrGrid,
		menuFilterText : 'Filtros'}), //plugin para filtrar
	id: 'rdhiGridId'+rdhi.globalVariables.formOrGrid,
	tabIndex: 'rdhiGridId'+rdhi.globalVariables.formOrGrid,
    anchor:'100% 100%',
    collapsible: false,
    loadMask: true,
    autoScroll: true,
    region: 'center',
	bodyPadding: 10,
//	/*Utilizamos la propiedad enableTextSelection, para permitir a los
//	usuarios seleccionar texto de las filas del grid*/
//	viewConfig: {
//	    enableTextSelection: true
//	  },
	emptyText: 'No hay datos para mostrar',	
	selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
		allowDeselect: true,
		mode: 'SINGLE',
		showHeaderCheckbox: false,
        listeners: {
            selectionchange: function(sm, selections) {
            	var thisGrid = sm.view.ownerGrid;
            	var buttonsToolbar = thisGrid.getComponent('rdhiGridToolbarButton'+rdhi.globalVariables.formOrGrid);
            	//Habilitamos los botones solo si hay seleccionada una peticion
            	if (selections.length === 1 && buttonsToolbar != null)
            	{
            		//Al cambiar de seleccion deshabilitamos los botones de generaci�n masiva.
            		buttonsToolbar.getComponent('rdhiAddNewRequestRD'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiAddNewRequestAD'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiExportAttachmentButton'+rdhi.globalVariables.formOrGrid).setDisabled(false);
            		buttonsToolbar.getComponent('rdhiExportExcelButton'+rdhi.globalVariables.formOrGrid).setDisabled(false);
            		buttonsToolbar.getComponent('rdhiHistoricFlowStateViz'+rdhi.globalVariables.formOrGrid).setDisabled(false);
            		
            		//Boton de eliminar peticion.
            		if(selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.borrador && (selections[0].getData().RDHI_STATE == rdhi.globalVariables.hiStatePteValidar || selections[0].getData().RDHI_STATE == rdhi.globalVariables.hiStateRechazado || (selections[0].getData().RDHI_STATE == rdhi.globalVariables.hiStateVistoAdmin && ad.actionVariables.MJConfirmarPetCd))){
            			buttonsToolbar.getComponent('rdhiGridDeleteButton'+rdhi.globalVariables.formOrGrid).setDisabled(false);
            		}else{
            			buttonsToolbar.getComponent('rdhiGridDeleteButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		}
            		
            		if (selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.borrador)
                    {
            			buttonsToolbar.getComponent('rdhiGridGetStatusButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            			buttonsToolbar.getComponent('rdhiGridCancelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            			buttonsToolbar.getComponent('rdhiExportAttachmentButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            			buttonsToolbar.getComponent('rdhiExportExcelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);

                    }
                    else if(selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.activo){
                    	buttonsToolbar.getComponent('rdhiGridGetStatusButton'+rdhi.globalVariables.formOrGrid).setDisabled(false);
                        buttonsToolbar.getComponent('rdhiGridCancelButton'+rdhi.globalVariables.formOrGrid).setDisabled(false);
                        buttonsToolbar.getComponent('rdhiExportAttachmentButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                		buttonsToolbar.getComponent('rdhiExportExcelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                        
                    }
                    else if (selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.enviado){
                    	buttonsToolbar.getComponent('rdhiGridGetStatusButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                        buttonsToolbar.getComponent('rdhiGridCancelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                        buttonsToolbar.getComponent('rdhiExportAttachmentButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                		buttonsToolbar.getComponent('rdhiExportExcelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);                       
                        
                    }
                    else if(selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.cerrado || selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.cerradoError
                    	|| selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.cancelEnviado || selections[0].getData().FLOW_STATE_ID == rdhi.globalVariables.cerradoCancelado ){
                    	buttonsToolbar.getComponent('rdhiGridGetStatusButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                        buttonsToolbar.getComponent('rdhiGridCancelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                    }
                    else
                    {
                    	buttonsToolbar.getComponent('rdhiGridGetStatusButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                        buttonsToolbar.getComponent('rdhiGridCancelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
                    }
            		
            		//Si el input id del padre es 21 o 22, no habilitaremos los botones de generacion masiva
            		if(selections[0].getData().IN_FIELD_TYPE_ID != 21 && selections[0].getData().IN_FIELD_TYPE_ID != 22 
            				&& selections[0].getData().IN_FIELD_TYPE_ID!=99){
	            		buttonsToolbar.getComponent('rdhiAddNewRequestRD'+rdhi.globalVariables.formOrGrid).setDisabled(false);
	            		buttonsToolbar.getComponent('rdhiAddNewRequestAD'+rdhi.globalVariables.formOrGrid).setDisabled(false);
            		}
            		
            		//Boton Ver Incidencias
            		if(selections[0].getData().INCIDENCE_COUNT > 0){
            			buttonsToolbar.getComponent('rdhiShowIncidences'+rdhi.globalVariables.formOrGrid).setDisabled(false);
            		}
            		else{
            			buttonsToolbar.getComponent('rdhiShowIncidences'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		}
            	}
            	else
            	{
            		buttonsToolbar.getComponent('rdhiGridGetStatusButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiGridCancelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiGridDeleteButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		
            		buttonsToolbar.getComponent('rdhiAddNewRequestRD'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiAddNewRequestAD'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiExportAttachmentButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiExportExcelButton'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiHistoricFlowStateViz'+rdhi.globalVariables.formOrGrid).setDisabled(true);
            		buttonsToolbar.getComponent('rdhiShowIncidences'+rdhi.globalVariables.formOrGrid).setDisabled(true);

            	}
            }
        }
    }),
//    columns:[
//		{
//			text: "Estado de</br>monitorizaci\u00f3n",
//			dataIndex: 'RDHI_STATE',
//			sortable: true,
//			align: 'center',
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//		    	type: 'list',
//		    	/*No esta incluido el estado 1: Borrador, ya que actualmente no tiene ning�n uso.*/
//		    	options: [ [2,'Editando'], [3,'Enviado al Administrador'], [4,'Visto por Administrador'] ,[5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado']]
//		    },
//		    renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var rdhiStatus = record.get('HI_STATE_SHOW');
//				var rdhiStatusId = record.get('RDHI_STATE');
//				metadata.tdAttr = 'data-qtip="'+rdhiStatus+'" ';
//				metadata.css = 'rdhiStatus_'+rdhiStatusId;
//				//return rdhiStatus;
//			}
//		
//		},
//		{
//	        text: "Fecha de creaci\u00F3n",
//	        dataIndex: 'CREATION_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Estado",
//	        dataIndex: 'FLOW_STATE_ID',
//	        sortable: true,
//	        align:'center',
//	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: false,
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'list',
//	        	options: [[0,'Borrador'], [1,'Enviado'], [2,'Activo'], [3,'Respuesta Incompleta Recibida'], [4,'Respuesta Completa Recibida'], [5,'Cerrado'], [6,'Cancel Enviado'], [7,'Cerrado (Cancelado)'], [8,'Cerrado (Error)'],[11,'Cerrado (Rechazado)']]//dynaFilters('FLOW_STATE')
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var flowState = record.get('FLOW_STATE_SHOW').replace(/\s+/g, '');
//				flowState = flowState.replace('(','');
//				flowState = flowState.replace(')','');
//				metadata.tdAttr = 'data-qtip="'+record.get('FLOW_STATE_SHOW')+'" ';
//				metadata.css = flowState.toLowerCase()+'RequestState';
//			}
//	    },
//	    {
//			text: "Dato Aportado",
//			dataIndex: 'INPUT_FIELD_VALUE',
//			sortable: true,
//			align: 'center',
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: false,
//			filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var input = record.get('QTIP');
//				input = input.replace('(','');
//				input = input.replace(')','');
//				metadata.tdAttr = 'data-qtip="'+input+'" ';
//				metadata.css = input.toLowerCase()+'InputField';
//				return value;
//			}
//		},
//		{
//	        text: "Petici\u00F3n",
//	        dataIndex: 'CR_PREALTA',
//	        sortable: true,
//	        align:'center',
//	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: false,
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////	        	type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var cspShow = record.get('CATALOGUE_REQUEST_SHOW');				
//				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//				return value;
//			}
//	    },
//		{
//			text: "Inci.",
//			dataIndex: 'INCIDENCE_COUNT',
//			sortable: true,
//			align: 'center',
//			hidden: false,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//            	type: 'booleanNumber',	
//             	noText: 'Sin incidencias',
//             	yesText: 'Con incidencias',
//            	defaultValue: null
//			}
//			/*
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//	        	//Comprobamos el valor de INCIDENCE_COUNT para mostrar un 'NO' si es 0 o un 'Si' en cualquier otro caso
//				var hasIncidences = 'No';
//				if(value > 0){
//					hasIncidences = 'Si';
//				}	
//				return hasIncidences;
//			}
//			*/
//		},
//		{
//	        text: "Operadora",
//	        dataIndex: 'CSP_SHOW',
//	        sortable: true,
//	        align:'center',
//	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: false,
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////	        	type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var cspShow = record.get('CSP_SHOW');				
//				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//				return value;
//			}
//	    },
//	    {
//			text: "C&oacute;digo de Grupo",
//			dataIndex: 'READABLE_COD_GRUPO',
//			sortable: true,
//			align: 'center',
//			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: false,
//			filter:  {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},
//	    {
//			text: "N\u00ba procedimiento",
//			dataIndex: 'PROCEDURE_NUMBER',
//			sortable: true,
//			align: 'center',
//			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: false,
//			filter:  {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},
//		{
//	        text: "Prioridad",
//	        dataIndex: 'PRIORITY_ID',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//            	type: 'list',
//	        	options: [[1,'Normal'], [2,'Urgente'], [3,'De emergencia']]
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var priorityShow = record.get('PRIORITY_DESC');				
//				metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//				/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//				 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//				value=priorityShow;
//				return value;
//			}
//	    },
//	    {
//	        text: "Creada por </br> Usuario: ",
//	        dataIndex: 'USER_NAME',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////	        	type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        },sortchange: function(ct, column, direction){
//	        	column = 'SENT_REQUEST_GRID_VIEW.'+column.dataIndex;
//	        	return column;
//	        }
//	    },
//		{
//	        text: "Original </br> Mandamiento",
//	        dataIndex: 'ORIGINAL_WARRANT_DATE',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//            	type: 'boolean',	
//            	noText: 'No',
//            	yesText: 'Si',
//            	defaultValue: null
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//	        	//Comprobamos el valor de la fecha para devolver en el grid un si, en caso de que sea distinto de nulo, si no, devolveremos un no
//				var originalWarrant = 'No';
//				if(record.get('ORIGINAL_WARRANT_DATE')!=null){
//					originalWarrant = 'Si';
//				}	
//				return originalWarrant;
//			}
//	    },
//	    {
//			text: "DR ID",
//			dataIndex: 'REQUEST_NUMBER',
//			sortable: true,
//			align: 'center',
//			hidden: false,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			filter:{
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
//				//DBtable -> tabla sobre la que realizar el filtrado
////				dbTable: 'SENT_REQUEST_GRID_VIEW',
////				type: 'string',
////				fieldType: 'string',
////				itemDefaults: {
////					emptyText: '',
////					//enableKeyEvents : false
////					//,
////					/*listeners : {
////						specialkey : function (field, e) {
////							if (e.getKey() === e.ENTER) {
////								var filterColumn = this.up('gridcolumn').filter;
////								//Asignando el valor del campo al filtro provocamos que el grid se recargue
////								filterColumn.setValue(field.getValue()); 
////							}
////						}
////					}*/
////				}
//			}
//	    
//		},
//		/// A partir de aqui, las columnas ya no van a ser visibles
//		
//		{
//			text: "N\u00ba referencia interna",
//			dataIndex: 'NUM_REF_INTERNA',
//			sortable: true,
//			align: 'center',
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: true,
//			filter:  {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},
//		{
//			text: "N\u00ba mandamiento judicial",
//			dataIndex: 'WARRANT_ID_XML',
//			sortable: true,
//			align: 'center',
//			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: true,
//			filter:  {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////				fieldType: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        }
//		},    
//		{
//			text: "Tipo de Dato Aportado",
//			dataIndex: 'IN_FIELD_TYPE_SHOW',
//			sortable: true,
//			align: 'center',
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			hidden: true,
//			filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//				type: 'frontFilterString'
////				type: 'string',
////	            itemDefaults: {
////	                emptyText: ''
////	            }
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var input = record.get('IN_FIELD_TYPE_SHOW');
//				metadata.tdAttr = 'data-qtip="'+input+'" ';
//				return value;
//			}
//		},
//		
//	    {
//	        text: "Fecha de inicio",
//	        dataIndex: 'START_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: true,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Fecha de fin",
//	        dataIndex: 'END_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: true,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Fecha de creaci&oacute;n del mandamiento",
//	        dataIndex: 'WARRANT_CREATION_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: true,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        format: 'd/m/Y H:i:s',
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//	        text: "Fecha del mandamiento",
//	        dataIndex: 'WARRANT_DOCUMENT_DATE',
//	        xtype: 'datecolumn',
//	        sortable: true,
//	        align:'center',
//			hidden: false,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	        format: 'd/m/Y',
//	        filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'date',
//	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	        }
//	    },
//	    {
//			text: "Estado </br> solicitado",
//			dataIndex: 'REQUEST_STATUS_ID',
//			sortable: true,
//			align: 'center',
//			hidden: true,
//			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//			filter: {
//				//DBtable -> tabla sobre la que realizar el filtrado
//				dbTable: 'SENT_REQUEST_GRID_VIEW',
//	        	type: 'list',	        	
//	        	options: [[0,'Estado Solicitado'], [1,'Preparado'], [2,'Resultado Incompleto Preparado'], [3,'No Preparado'], [4,'Error'], [5,'En Entrega'], [6,'Request ID Invalido']]
//	        },
//	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			{
//				var StatusRequested = record.get('REQUEST_STATUS_SHOW').replace(/\s+/g, '');
//				StatusRequested = StatusRequested.replace('(','');
//				StatusRequested = StatusRequested.replace(')','');
//				metadata.tdAttr = 'data-qtip="'+StatusRequested+'" ';
//				metadata.css = StatusRequested.toLowerCase()+'StatusRequested';
//			}
//		}
//    ],
    	columns : getHIAGridColumns(),
 // ACTUALIZADO para el ticket 4839
	   viewConfig : {
		   /*Utilizamos la propiedad enableTextSelection, para permitir a los
			usuarios seleccionar texto de las filas del grid*/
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
    tools:[
       {
           type:'refresh',
           tooltip: 'Actualizar',
           handler: function () {
        	   reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
           }
       },
       {
           type:'clearFilter',
           tooltip: 'Limpiar filtros',
           handler: function () { 
        	   Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).filters.clearFilters();     	   
           }
       }
   ],
   dockedItems: [
     {
    	itemId : 'rdhiGridToolbarButton'+rdhi.globalVariables.formOrGrid, 
	    xtype: 'toolbar',
	    dock: 'left',
	    padding: '10 0 0 0',
	    items: [
            Ext.create('front.button',
        		{
        			itemId:'rdhiGridCancelButton'+rdhi.globalVariables.formOrGrid, 
        			iconCls:'gridCancelRequest', 
        			scale: 'large', 
        			disabled: true, 
        			tooltip: 'Cancelar petici\u00f3n',
        			hidden: !ad.actionVariables.CDCrearCancel,
        			handler : function()
        		    { 	
						//Obtenemos la fila seleccionada
						var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
						var requestNumberToCancel= row.get('REQUEST_NUMBER');
						var ventanaGuardado = Ext.MessageBox.wait('Procesando ...');
						Ext.Ajax.request({
							url : 'SaveCancelRequest?request_number='+requestNumberToCancel,
							method: 'POST',
							timeout: 90000,
							success: function (result,request)
					    		{
					    		  ventanaGuardado.close();
								  var json = doJSON(result.responseText);
					    		  if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
					    		  {
					    			  var cancelRequestId = getParametro(json.parametros, "cancelRequestId");
					    			      			  
					    			  Ext.Ajax.request({
										url : 'WriteLog?error_info=info&mensaje=La peticion se ha guardado correctamente',
										method: 'POST'
									});
									
									var ventanaGeneracionXML = Ext.MessageBox.wait('Generando XML de la petici&oacute;n de cancelaci&oacute;n');
									
									//Generamos el XML de la peticion
									Ext.Ajax.request({
										url : 'SendCancelRequest?cancel_request_id='+cancelRequestId.valor,
										method: 'POST',
										waitMsg : 'Generando Archivo XML...',
										timeout: 90000,
										success: function (result,request)
								    		{
								    		  ventanaGeneracionXML.close();
											  var json = doJSON(result.responseText);
								    		  if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
								    		  {
								    			  var sentRequestId = getParametro(json.parametros, "sentRequestId").valor;
								    			  var generatedFile = getParametro(json.parametros, "generatedFile").valor;
								    			  var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
								    			 
								    			  /*Auditamos la accion de la peticion de cancelacion*/
									               
								    			  front.AuditDataRetention(front.audit.actions.CDmodule.cancel, front.globalVariables.connectedUserName, requestNumberToCancel, front.globalVariables.codGrupo);
								    			  
								    			  rdhi.Message.slideInfoLong('Env&iacute;o del archivo correcto','El archivo XML '+fileName+' se ha generado correctamente', 4000);
								    			  Ext.Ajax.request({
														url : 'WriteLog?error_info=info&mensaje=Archivo XML '+generatedFile+' generado correctamente&audit=false',
														method: 'POST'
													});  
								    			  
								    			  Ext.Ajax.request({
														url : 'UpdateFlowState?sent_request_id='+sentRequestId+'&new_flow_state_id='+rdhi.globalVariables.cancelEnviado,
														method: 'POST',
														success: function (result,request)
											    		{
															reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
											    		}
													});  
								    		  }
								    		  else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
											  {
												showSessionExpiredWindow();
											  }
								    		  else
								    		  {
								    		  		reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
								    		  
													var msg = getParametro(json.parametros, 'msg').valor;
													var title = 'ERROR';
					                				var windError = createWindowInfo(title, msg , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
					                				windError.show();
					                				   
													Ext.Ajax.request({
														url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SendCancelRequest&audit=false',
														method: 'POST'
													}); 
								    		  }
								    	 	},
								    	 	failure: function (result,request)
								    		{
								    			reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
								    		
								    	 		ventanaGeneracionXML.close();
								    	 		var title = 'ERROR';
				                				var msgError = 'No se ha podido generar el archivo XML.';
				                				var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
				                				windError.show();
				                				
								    	 		Ext.Ajax.request({
													url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendCancelRequest&audit=false',
													method: 'POST'
												});  
								    		}	
											
										});
					    		  }
					    		  else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
								  {
									showSessionExpiredWindow();
								  }
					    		  else if(result.responseText.match("No es posible realizar cancelaciones de peticiones no activas") != null)
					    		  {
					    		  	  reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
					    		  
					    			  var title = 'WARNING';
					    			  var msgWarning = getParametro(json.parametros, 'msg').valor;
					    			  var windWarning = createWindowInfo(title, msgWarning , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.WARNING);
					    			  windWarning.show();
					    			  
									  Ext.Ajax.request({
										 url : 'WriteLog?error_info=info&mensaje=Se ha intentado hacer una cancelaci�n de una petici�n no activa&audit=false',
										 method: 'POST'
									  });     							    			  
					    		  }
					    		  else
					    		  {
					    		  		reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
					    		  
										var msg = getParametro(json.parametros, 'msg').valor;
										var title = 'ERROR';
		                				var windError = createWindowInfo(title, msg, 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
		                				windError.show();
										Ext.Ajax.request({
											url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SendCancelRequest&audit=false',
											method: 'POST'
										}); 
					    		  }
					    	 	},
					    	 	failure: function (result,request)
					    		{
					    			reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
					    		
					    	 		ventanaGuardado.close();
					    	 		var title = 'ERROR';
	                				var msgError = 'No se ha podido generar el archivo XML.';
	                				var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
	                				windError.show();
	                				
					    	 		Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendCancelRequest&audit=false',
										method: 'POST'
									});  
					    		}	
							});	
        		}}
            ), 
            Ext.create('front.button',
        		{
            		itemId:'rdhiGridGetStatusButton'+rdhi.globalVariables.formOrGrid, 
            		iconCls:'gridGetStatusRequest', 
            		scale: 'large', 
            		disabled: true, 
            		tooltip: 'Solicitar estado',
        			hidden: !ad.actionVariables.CDCrearSolEst,
            		handler : function()
            	    { 	
						var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
						var requestNumberToGetStatus= row.get('REQUEST_NUMBER');
						var ventanaGuardado = Ext.MessageBox.wait('Procesando ...');
						Ext.Ajax.request({
							url : 'SaveGetStatusRequest?request_number='+requestNumberToGetStatus,
							method: 'POST',
							timeout: 90000,
							success: function (result,request)
					    		{
					    		  ventanaGuardado.close();
								  var json = doJSON(result.responseText);
					    		  if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
					    		  {		  
					    			  var getStatusRequestId = getParametro(json.parametros, "getStatusRequestId").valor;
			    			      			  
					    			  Ext.Ajax.request({
										url : 'WriteLog?error_info=info&mensaje=La peticion se ha guardado correctamente',
										method: 'POST'
									});
									
									var ventanaGeneracionXML = Ext.MessageBox.wait('Generando XML de la petici&oacuten de Solicitud de Estado');
									
									//Generamos el XML de la peticion
									Ext.Ajax.request({
										url : 'SendGetStatusRequest?get_status_request_id='+getStatusRequestId,
										method: 'POST',
										waitMsg : 'Generando Archivo XML...',
										timeout: 90000,
										success: function (result,request)
								    		{
								    		  ventanaGeneracionXML.close();
											  var json = doJSON(result.responseText);
								    		  if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
								    		  {
								    			  var generatedFile = getParametro(json.parametros, "generatedFile").valor;
								    			  var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
								    			 
								    			  /*Auditamos la accion de la peticion de solicitud de estado*/
									             
								    			  front.AuditDataRetention(front.audit.actions.CDmodule.getStatus, front.globalVariables.connectedUserName, requestNumberToGetStatus, front.globalVariables.codGrupo);
													
								    			  rdhi.Message.slideInfoLong('Env&iacute;o del archivo correcto','El archivo XML '+fileName+' se ha generado correctamente', 4000);
								    			  Ext.Ajax.request({
														url : 'WriteLog?error_info=info&mensaje=Archivo XML '+generatedFile+' generado correctamente&audit=false',
														method: 'POST'
													});  
								    			  reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
								    		  }
								    		  else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
											  {
												showSessionExpiredWindow();
											  }
								    		  else
								    		  {
								    		  	 reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
								    		  
													var title = 'ERROR';
					                				var msgError = getParametro(json.parametros, 'msg').valor;
					                				var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
					                				windError.show();
					                				
													Ext.Ajax.request({
														url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SendGetStatusRequest&audit=false',
														method: 'POST'
													}); 
								    		  }
								    	 	},
								    	 	failure: function (result,request)
								    		{
								    	 		ventanaGeneracionXML.close();
								    	     	reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
								    	 		
								    	 		var title = 'ERROR';
				                				var msgError = 'No se ha podido generar el archivo XML.';
				                				var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
				                				windError.show();
								    	 		
								    	 		Ext.Ajax.request({
													url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendGetStatusRequest&audit=false',
													method: 'POST'
												});  
								    		}	
											
										});
					    		  }
					    		  else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
								  {
									showSessionExpiredWindow();
								  }
					    		  else if(result.responseText.match("No es posible realizar") != null)
					    		  {
					    		  	  reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
					    		  
					    			  var title = 'WARNING';
					    			  var msgWarning = getParametro(json.parametros, 'msg').valor;
					    			  var windWarning = createWindowInfo(title, msgWarning , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.WARNING);
					    			  windWarning.show();
									  //Ext.create('rdhi.infoMessage').show('WARNING', msg);
					    			  
									  Ext.Ajax.request({
										 url : 'WriteLog?error_info=info&mensaje=Se ha intentado hacer una solicitud de estado de una petici�n no activa&audit=false',
										 method: 'POST'
									  });     							    			  
					    		  }
					    		  else
					    		  {
					    		  		reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
					    		  
					    			  	var title = 'ERROR';
					    			  	var msgError = getParametro(json.parametros, 'msg').valor;
					    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
					    			  	windError.show();
										
										Ext.Ajax.request({
											url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SendGetStatusRequest&audit=false',
											method: 'POST'
										}); 
					    		  }
					    	 	},
					    	 	failure: function (result,request)
					    		{
					    	 		ventanaGuardado.close();
					    	 		reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
					    	 		
					    	 		var title = 'ERROR';
				    			  	var msgError = 'No se ha podido generar el archivo XML.';
				    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
				    			  	windError.show();
				    			  	
					    	 		Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendGetStatusRequest&audit=false',
										method: 'POST'
									});  
					    		}	
    						});
    					}
				}
            ), 
//            Ext.create('front.button',
//            		{
//            	itemId:'rdhiGridDeleteButton'+rdhi.globalVariables.formOrGrid, 
//            	iconCls:'gridDeleteRequest', 
//            	scale: 'large', 
//            	disabled: true, 
//            	tooltip: 'Eliminar petici&oacute;n',
//            	hidden: !ad.actionVariables.CDBorrarPet,
//            	handler : function()
//            	{
//            		var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
//            		var editingUserName = '';
//            		var rdhiState = -1;
//            		//Comprobamos el sistema de monitorizacion real en BBDD.
//            		Ext.Ajax.request({
//    					url: "/FrontDAPI/LoadRdhiState",
//    					//Pasamos como parametro el PkId del mandamiento seleccionado
//    					method: 'POST',
//    					params: {
//    							sentRequestId: row.get('SENT_REQUEST_PK_ID')
//    						},
//    						success: function (result)
//    						{
// 								rdhiState = result.responseText;
//    						},
//    						callback: function(result){
//    							if(rdhiState == rdhi.globalVariables.hiStateBorrador ||
//    							   rdhiState == rdhi.globalVariables.hiStateEditando ||
//    							   rdhiState == rdhi.globalVariables.hiStateRechazado ||
//    							   rdhiState == rdhi.globalVariables.hiStatePteValidar||
//    							   (rdhiState == rdhi.globalVariables.hiStateVistoAdmin && ad.actionVariables.MJConfirmarPetCd) ){
//    								
//       							 	/*Comprobamos si hay algun usuario editando la peticion actualmente para indicarlo por pantalla*/
//    								Ext.Ajax.request({
//    			            			url : "GetRequestEditingUser" ,
//    			            			method: 'POST',
//    			            			params: {
//    			            				request_number: row.get('REQUEST_NUMBER')
//    			            			},
//    			            			success: function(result,request){
//    			            				var json = doJSON(result.responseText);
//    			            				if(json.success)
//    			            				{
//    			            					editingUserName = getParametro(json.parametros, "editingUserName");
//    			            				}										
//    			            			},
//    			            			failure: function (result,request){
//    			            				Ext.Ajax.request({
//    			            					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al cambiar el usuario propietario&audit=false',
//    			            					method: 'POST'
//    			            				});
//    			            			},
//    			            			callback: function(result,request){
//    			            				//Comprobamos si se ha encontrado algun usuario
//    		                				if(editingUserName===''){
//    		                					Ext.Ajax.request({
//    		                						url : "/WarrantManagementModule/GetWarrantEditingUser" ,
//    		                						method: 'POST',
//    		                						params: {
//    		                							warrant_pk_id: row.get('WARRANT_PK_ID'),
//    		                							userName: front.globalVariables.userName
//    		                						},
//    		                						success: function(response){			
//    		                							var json = doJSON(response.responseText);			
//    		                							if(json.success){
//    		                								editingUserName = getParametro(json.parametros, "editingUserName");
//    		                							}
//    		                						},
//    		                						failure: function (response){	
//    		                							ventanaGuardado.close();
//    		                							Ext.Ajax.request({
//    		                								url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
//    		                								method: 'POST'
//    		                							}); 
//    		                						}, 
//    		                						callback: function(result,request){
//    		                							if(editingUserName === ''){	
//
//    		                								/*Mostramos una ventana de aviso para que el usuario confirme si desea borrar la peticion*/
//    		                								Ext.Msg.show({
//    		                									title:'Confirmaci&oacute;n',
//    		                									message: '&iquest; Est&aacute; seguro que desea eliminar la petici&oacute;n seleccionada ?',
//    		                									buttons: Ext.Msg.YESNO,
//    		                									icon: Ext.Msg.WARNING,
//    		                									closable: false,
//    		                									closeAction: 'destroy',
//    		                									draggable: false,
//    		                									constrain: true,
//    		                									renderTo: me.id,
//    		                									fn: function(button) {
//    		                										if (button === 'yes') {            			        	
//    		                											//Obtener request_number de la peticion
//    		                											var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
//    		                											var requestNumberToDelete= row.get('REQUEST_NUMBER');
//    		                											var warrantIdXml = row.get('WARRANT_ID_XML');
//    		                											var warrantPkId = row.get('WARRANT_PK_ID');
//    		                											var rdhiState = row.get('RDHI_STATE');
//    		                											var deleteOk = false;
//    		                											var ventanaGuardado = Ext.MessageBox.wait('Procesando ...');
//
//    		                											Ext.Ajax.request({
//    		                												url : 'DeleteSentRequest',
//    		                												method: 'POST',
//    		                												timeout: 90000,
//    		                												params:{
//    		                													request_number: requestNumberToDelete
//    		                												},
//    		                												success: function (result,request)
//    		                												{
//    		                													ventanaGuardado.close();
//    		                													var json = doJSON(result.responseText);
//    		                													if(json.success)
//    		                													{
//    		                														deleteOk = true;
//    		                														var title = 'INFO';
//    		                														var msgInfo = 'La petici&oacuten '+requestNumberToDelete+' se ha eliminado correctamente';
//    		                														var windInfo = createWindowInfo(title, msgInfo , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.INFO);
//    		                														windInfo.show();
//
//    		                														/*Auditamos la accion de eliminar peticion*/    
//    		                														Ext.Ajax.request({
//    		                															 url : '/DpControlModule/GetServerTime',
//    		                															 method: 'POST',
//    		                															 success: function (result,request){
//    		                																 var json = doJSON(result.responseText);
//    		                																 if (json.success){
//    		                																	front.AuditDataRetention(json.audit_date, front.audit.actions.CDmodule.deleteReq, front.globalVariables.connectedUserName, requestNumberToDelete, front.globalVariables.codGrupo);
//    		                																 }
//    		                															 }
//    		                														});
//
//    		                														Ext.Ajax.request({
//    		                															url : 'WriteLog?error_info=info&mensaje=La peticion se ha eliminado correctamente',
//    		                															method: 'POST'
//    		                														});
//    		                													}
//    		                													else
//    		                													{
//    		                														var title = 'ERROR';
//    		                														var msgError = getParametro(json.parametros, 'msg').valor;
//    		                														var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
//    		                														windError.show();
//
//    		                														Ext.Ajax.request({
//    		                															url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet DeleteRequest&audit=false',
//    		                															method: 'POST'
//    		                														}); 
//    		                													}
//    		                												},
//    		                												failure: function (result,request)
//    		                												{
//    		                													ventanaGuardado.close();
//
//    		                													var title = 'ERROR';
//    		                													var msgError = 'No se ha podido eliminar la petici&oacute;n.';
//    		                													var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
//    		                													windError.show();
//
//    		                													Ext.Ajax.request({
//    		                														url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet DeleteRequest&audit=false',
//    		                														method: 'POST'
//    		                													});  
//    		                												},
//    		                												callback: function(result,request){
//    		                													//Si el estado de la peticion borrada es "Rechazada" vamos a comprobar si tenemos que actualizar el Mandamiento o no
//    		                													//En caso de que no haya mas peticiones Rechazadas, el Mandamiento pasar� a estar Pendiente
//    		                													if (rdhiState==6){
//    		                														var updateStatus = false;
//    		                														Ext.Ajax.request({
//    		                						            						url : "/WarrantManagementModule/GetRejectedRequests" ,
//    		                						            						method: 'POST',
//    		                						            						params: {
//    		                						            							warrantPkId: row.get('WARRANT_PK_ID'),
//    		                						            						},
//    		                						            						success: function(response){	
//    		                						            							var json = doJSON(response.responseText);
//    		                            													if(json.success)
//    		                            													{
//    		                            														var rejected = getParametro(json.parametros, "rejected");
//    		                            														if (rejected.valor == "0"){
//    		                            															//Esto significa que NO hay mas peticiones rechazadas por lo que actualizamos
//    		                            															//el estado del Mandamiento a "Pendiente"
//    		                            															updateStatus = true;
//    		                            														}
//    		                            														Ext.Ajax.request({
//    		                            															url : 'WriteLog?error_info=info&mensaje=El estado del Mandamiento se ha actualizado correctamente',
//    		                            															method: 'POST'
//    		                            														});
//    		                            													} else {
//    		                            														Ext.Ajax.request({
//    		                            															url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet GetRejectedRequests&audit=false',
//    		                            															method: 'POST'
//    		                            														}); 
//    		                            													}
//    		                						            						},
//    		                						            						failure: function (response){
//    		                        														Ext.Ajax.request({
//    		                        															url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet GetRejectedRequests&audit=false',
//    		                        															method: 'POST'
//    		                        														}); 
//    		                						            						},
//    		                						            						callback: function (response){
//    		                						            							if (updateStatus == true){
//    		                						            								/*Actualizamos el estado del Mandamiento Judicial a Pendiente por Rechazo*/ 
//    		                						            								updateWarrantStateId(row.get('WARRANT_PK_ID'), front.globalVariables.warrantStatePendiente);
//    		                						            							}
//    		                						            						}
//    		                														});
//    		                													}
//    		                													/*Si realiza correctamente el borrado de la peticion, comprobamos si debemos enviar las peticiones del mandamiento*/
//    		                													if(deleteOk){
//    		                														sentWarrantReqFiles(warrantIdXml);
//    		                													}
//    		                													reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
//    		                												}
//    		                											});	
//    		                										}
//    		                									}
//    		                								});
//    		                							}else{
//    		            									reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
//
//    		                								var title = 'ALERTA';
//    		                								var msgInfo=  'No se puede eliminar la petici&oacute;n. El mandamiento judicial de la petici&oacute;n esta siendo modificado por el usuario: ' +editingUserName.valor;
//    		                								var windInfo = createWindowInfo(title, msgInfo ,  'rdhiGridId'+rdhi.globalVariables.formOrGrid, front.globalVariables.WARNING);
//    		                								windInfo.show();
//    		                							}
//    		                						}
//    		                					});
//    		                				}else{
//    											reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
//
//    		                					var title = 'ALERTA';
//    		                					var msgInfo=  'No se puede eliminar la petici&oacute;n. Est&aacute; siendo modificada por el usuario: ' +editingUserName.valor;
//    		                					var windInfo = createWindowInfo(title, msgInfo ,  'rdhiGridId'+rdhi.globalVariables.formOrGrid, front.globalVariables.WARNING);
//    		                					windInfo.show();
//    		                				}		
//    			            			}
//    			            		});
//    							}else{
//    					         	reloadGridByCompId('rdhiGridId' + rdhi.globalVariables.formOrGrid);
//
//    								var title = 'ALERTA';
//                					var msgInfo=  'No se puede eliminar la petici&oacute;n. Tiene un estado de monitorizaci&oacute;n que no permite que la petici&oacute;n sea eliminada';
//                					var windInfo = createWindowInfo(title, msgInfo ,  'rdhiGridId'+rdhi.globalVariables.formOrGrid, front.globalVariables.WARNING);
//                					windInfo.show();
//    							}
//    						}
//            		});
//            	  }
//    	      }
//            ),
            Ext.create('front.button',
            		{
            	itemId:'rdhiGridDeleteButton'+rdhi.globalVariables.formOrGrid, 
            	iconCls:'gridDeleteRequest', 
            	scale: 'large', 
            	disabled: true, 
            	tooltip: 'Eliminar petici&oacute;n',
            	hidden: !ad.actionVariables.CDBorrarPet,
            	handler : function()
            	{
            		var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
            		//var topPanel = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).up('panel').up('panel');
            		var topPanel = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid);
            		deleteSentRequestFromGrid(row, topPanel);

            	  }
    	      }
            ),
            //Bot�n para descargar ficheros adjuntos.
            Ext.create('front.button',
            		{
		            	itemId:'rdhiExportAttachmentButton'+rdhi.globalVariables.formOrGrid, 
		        		iconCls:'gridDownloadAttachment', 
		        		scale: 'large', 
		        		disabled: true,
		        		tooltip: 'Descargar los ficheros adjuntos',
		        		hidden: !ad.actionVariables.CDDescargarAdj,
		        		handler : function()
		        	    {
		        			var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
							var requestNumber= row.get('REQUEST_NUMBER');
		        			var waitDownloadWindow = Ext.MessageBox.wait('Descargando ...');		        			
		        			
		        			Ext.Ajax.request({
		        				url : 'SearchResponsesAttachment',
		        				method: 'POST',
		        				params: 
							  	  { 
					      			requestNumber: requestNumber
							  	  },
		        				success: function (result, request)
		        				{
		        					var json = doJSON(result.responseText);
		        					if(json.success){
		        						var attachmentsIdList = getParametro(json.parametros, 'attachmentsIdList').valor;
		        						var sentRequestId = getParametro(json.parametros, 'sentRequestId').valor;
		        						
		        						/*Auditamos la accion de descarga de ficheros adjuntos de la respuesta*/		 
//		        						 Ext.Ajax.request({
//											 url : '/DpControlModule/GetServerTime',
//											 method: 'POST',
//											 success: function (result,request){
//												 var json = doJSON(result.responseText);
//												 if (json.success){
													front.AuditDataRetention(front.audit.actions.CDmodule.downloadAtt, front.globalVariables.connectedUserName, requestNumber, front.globalVariables.codGrupo);
//												 }
//											 }
//										});
  			    			  		  	
		        						
		    							//Para descargar el fichero adjunto crearemos un iframe oculto, que ejecutara la llamada al servlet
		            		            try {
		            		                Ext.destroy(Ext.get('downloadIframe'));
		            		            }
		            		            catch(e) {}
		            		            
		            		         // Se cambian los corchetes por su escape para una URL
		            		            var cadenaAdjun = attachmentsIdList
		            		            cadenaAdjun = cadenaAdjun.replace('[','%5B')
		            		            cadenaAdjun = cadenaAdjun.replace(']','%5D')
		            		            
		            		            Ext.DomHelper.append(document.body, {
		            		                tag: 'iframe',
		            		                id:'downloadIframe',
		            		                frameBorder: 0,
		            		                width: 0,
		            		                height: 0,
		            		                css: 'display:none;visibility:hidden;height:0px;',
		            		                src: 'DownloadAddittionalInformation?requestNumber='+requestNumber+'&attachmentsIdList='+cadenaAdjun
		            		                //src: 'DownloadAddittionalInformation?requestNumber='+requestNumber+'&attachmentsIdList='+attachmentsIdList
		            		            });
		        						
		        					}else{
		        						var noAttachFound = getParametro(json.parametros, 'noAttachFound').valor;
		        						if(noAttachFound === 'true'){
		        							var title = 'INFO';
		        							var msgInfo=  'La petici&oacute;n no tiene ficheros adjuntos';
		        							var windInfo = createWindowInfo(title, msgInfo , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.INFO);
		        							windInfo.show();
		        						}
		        						else{
		        							var title = 'ERROR';
						    			  	var msgError = 'Se ha producido un error al recuperar el adjunto.';
						    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
						    			  	windError.show();
						    			  	
				        					Ext.Ajax.request({
				        						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAddittionalInformation',
				        						method: 'POST'
				        					});  
		        						}
		        						
		        					}
		        					waitDownloadWindow.close();

		        			 	},
		        			 	failure: function (result,request){
		        			 		waitDownloadWindow.close();
		        			 		var title = 'ERROR';
				    			  	var msgError = 'Se ha producido un error al recuperar el adjunto.';
				    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
				    			  	windError.show();
				    			  	
		        					Ext.Ajax.request({
		        						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAddittionalInformation',
		        						method: 'POST'
		        					});  
		        					return;
		        				}
		        			});  
		        	 }
            	}), 	
	
            	//Bot�n para descargar ficheros excel.
                Ext.create('front.button',
                		{
    		            	itemId:'rdhiExportExcelButton'+rdhi.globalVariables.formOrGrid, 
    		        		iconCls:'gridDownloadExcel', 
    		        		scale: 'large', 
    		        		disabled: true,
    		        		tooltip: 'Descargar los ficheros excel',
    		        		hidden: !ad.actionVariables.CDDescargarXls,
    		        		handler : function()
    		        	    {
    		        			var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
    							var requestNumber= row.get('REQUEST_NUMBER');
    		        			var waitDownloadWindow = Ext.MessageBox.wait('Descargando ...');		        			
    		        			
    		        			Ext.Ajax.request({
    		        				url : 'SearchResponsesGeneratedExcel',
    		        				method: 'POST',
    		        				params: 
    							  	  { 
    					      			requestNumber: requestNumber
    							  	  },
    		        				success: function (result, request)
    		        				{
    		        					var json = doJSON(result.responseText);
    		        					if(json.success){
    		        						var excelIdList = getParametro(json.parametros, 'excelIdList').valor;
    		        						var sentRequestId = getParametro(json.parametros, 'sentRequestId').valor;
    		        						
    		        						/*Auditamos la accion de descarga*/		        						            			    			  		 
//    		        						Ext.Ajax.request({
//    											 url : '/DpControlModule/GetServerTime',
//    											 method: 'POST',
//    											 success: function (result,request){
//    												 var json = doJSON(result.responseText);
//    												 if (json.success){
    													front.AuditDataRetention(front.audit.actions.CDmodule.downloadExcel, front.globalVariables.connectedUserName, requestNumber, front.globalVariables.codGrupo);
//    												 }
//    											 }
//    										});
      			    			  		  	
    		        						 
    		    							//Para descargar el fichero excel crearemos un iframe oculto, que ejecutara la llamada al servlet
    		            		            try {
    		            		                Ext.destroy(Ext.get('downloadExcelIframe'));
    		            		            }
    		            		            catch(e) {}
    		            		            
    		            		            // Se cambian los corchetes por su escape para una URL
    		            		            var cadenaExcel = excelIdList
    		            		            cadenaExcel = cadenaExcel.replace('[','%5B')
    		            		            cadenaExcel = cadenaExcel.replace(']','%5D')
    		            		            
    		            		            Ext.DomHelper.append(document.body, {
    		            		                tag: 'iframe',
    		            		                id:'downloadExcelIframe',
    		            		                frameBorder: 0,
    		            		                width: 0,
    		            		                height: 0,
    		            		                css: 'display:none;visibility:hidden;height:0px;',
    		            		                //src: 'DownloadExcelFiles?requestNumber='+requestNumber+'&excelIdList='+excelIdList
    		            		                src: 'DownloadExcelFiles?requestNumber='+requestNumber+'&excelIdList='+cadenaExcel
    		            		            });
    		        						
    		        					}else{
    		        						var noExcelFound = getParametro(json.parametros, 'noExcelFound').valor;
    		        						if(noExcelFound === 'true'){
    		        							var title = 'INFO';
    		        							var msgInfo=  'La petici&oacute;n no tiene ficheros excel.';
    		        							var windInfo = createWindowInfo(title, msgInfo , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.INFO);
    		        							windInfo.show();
    		        						}
    		        						else{
    		        							var title = 'ERROR';
    						    			  	var msgError = 'Se ha producido un error al recuperar el adjunto.';
    						    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
    						    			  	windError.show();
    						    			  	
    	    		        					Ext.Ajax.request({
    	    		        						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAddittionalInformation',
    	    		        						method: 'POST'
    	    		        					});  
    		        						}
    		        						
    		        					}
    		        					waitDownloadWindow.close();

    		        			 	},
    		        			 	failure: function (result,request){
    		        			 		waitDownloadWindow.close();
    		        			 		var title = 'ERROR';
					    			  	var msgError =  'Se ha producido un error al recuperar los ficheros excel.';
					    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
					    			  	windError.show();
    		        			 		
    		        					Ext.Ajax.request({
    		        						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAddittionalInformation',
    		        						method: 'POST'
    		        					});  
    		        					return;
    		        				}
    		        			});  
    		        	 }
                	}), 
            	
	    		//Bot�n para generar peticiones masivas en las que modificaremos el dato solicitado.
	    		Ext.create('front.button',
	            		{
			            	itemId:'rdhiAddNewRequestRD'+rdhi.globalVariables.formOrGrid,
			        		iconCls:'gridAddNewRequestSD', 
			        		scale: 'large', 
			        		disabled: true,
			        		tooltip: 'Generaci&oacute;n de peticiones con diferente respuesta solicitada',
			        		hidden: true,
			        		handler : function()
			        	    {
			        			var windowRespSolicitada = Ext.create('rdhi.window.multiRequestRespSolicitada', {
			        				id: Ext.id(),
			        				attributes:{
			        					gridId: me.id
			        				}
			        			});
			        			windowRespSolicitada.show();
			        	    }
			    		}),
	    		//Bot�n para generar peticiones masivas en las que modificaremos el dato aportado
	    		Ext.create('front.button',
	            		{
			            	itemId:'rdhiAddNewRequestAD'+rdhi.globalVariables.formOrGrid,
			        		iconCls:'gridAddNewRequestAD', 
			        		scale: 'large', 
			        		disabled: true,
			        		tooltip: 'Generaci&oacute;n de peticiones con diferente dato aportado',
			        		hidden:true,
			        		handler : function()
			        	    {
			        			//generamos un id dinamico con Ext.id que usaremos en el id del componente para evitar problemas de duplicidad.
			        			var idWarrantAttachmenteFormId = Ext.id();
			        			var windowDatoAportado = Ext.create('rdhi.window.multiRequestDatoAportado', {
			        				id: Ext.id(),
			        				attributes:{
			        					gridId: me.id,
			        					idWarrantAttachmenteFormId: idWarrantAttachmenteFormId
			        				}
			        			});
			        			windowDatoAportado.show();
			        	    }
	    		}),
	    		//Bot�n para visualizar el historico de una peticion
	    		Ext.create('front.button',
	            		{
			            	itemId:'rdhiHistoricFlowStateViz'+rdhi.globalVariables.formOrGrid,
			        		scale: 'large', 
		        			iconCls:'gridShowHistorical', 
		        			disabled: true,
			        		tooltip: 'Visualizaci&oacute;n de hist&oacute;rico',
    		        		hidden: false,
			        		handler : function()
			        	    {						
			        			var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
    							var requestNumber= row.get('REQUEST_NUMBER');
    							
			        			Ext.Ajax.request({
									url : 'LoadHistoricalFlowState?request_number='+requestNumber,
									method: 'POST',
									timeout: 90000,
									success: function (result,request)
							    		{
										  var json = doJSON(result.responseText);
										  
							    		  if(json.success)
							    		  {
							    			  showHistorical('rdhiGridId',json,requestNumber,me.id);
							    		  }
							    		  else
							    		  {
												var title = 'ERROR';
				                				var msgError = 'No se ha podido consultar el Hist&oacute;rico de la petici&oacute;n seleccionada';
				                				var windError = createWindowInfo(title, msgError, 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
				                				windError.show();
												Ext.Ajax.request({
													url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet LoadHistoricalFlowState&audit=false',
													method: 'POST'
												}); 
							    		  }
							    	 	},
							    	 	failure: function (result,request)
							    		{
							    	 		var title = 'ERROR';
			                				var msgError = 'No se ha podido consultar el Hist&oacute;rico de la petici&oacute;n seleccionada';
			                				var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
			                				windError.show();
			                				
							    	 		Ext.Ajax.request({
												url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet LoadHistoricalFlowState&audit=false',
												method: 'POST'
											});  
							    		}	
									});	
			        	    }
	    		}),
	    		
	    		//Boton para visualizar incidencias
	    		Ext.create('front.button',
	            		{
			            	itemId:'rdhiShowIncidences'+rdhi.globalVariables.formOrGrid,
			        		scale: 'large', 
		        			iconCls:'gridShowIncidences', 
		        			disabled: true,
			        		tooltip: 'Ver incidencias',
    		        		hidden: !ad.actionVariables.ADActionVerTodasIncSGI,
			        		handler : function()
			        	    {		
			        			var gridId = 'rdhiGridId'+rdhi.globalVariables.formOrGrid;
			        			var grid = Ext.getCmp(gridId);
			        			var row = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
    							var requestId = row.get('SENT_REQUEST_PK_ID');
    							
    							sgi.openIncidenceWindowHIA(grid, requestId, true);
    						
			        	    }
	    		}),
        ]
	}],
    listeners:{
    	beforeRender: function(){
			  agregarUnidadEspecialidad(me, 'READABLE_COD_GRUPO');
		  },
    	rowdblclick: function(grid, record, trElement, rowIndex, evt){				//Evento del doble click en el grid
    		
    		//Marcamos la fila seleccionada para no perdir el checkbox tras hacer dobleclick
    		grid.getSelectionModel().select(rowIndex);

    		//Tras mostrar la ventana si el estado de la peticion es 'Enviada al administrador' si el usuario
    		//que visualiza a peticion es un administrador, la actualizarmos a vista por admin.
    		if(record.data.RDHI_STATE==rdhi.globalVariables.hiStatePteValidar){
    			if(ad.actionVariables.MJConfirmarPetCd){
    				actualizarRdhiStatus(record.data.REQUEST_NUMBER, rdhi.globalVariables.hiStateVistoAdmin);
    			}
    		}
    		
    		Ext.create('Ext.window.Window',{
    		    title: 'Datos de la Petici&oacute;n: '+record.data.REQUEST_NUMBER,
    		    id: grid.id+'_datosPeticion',
    		    closeAction:'destroy',
    		    /*renderizamos la ventana contra el panel completo del grid 
    		     * en lugar del panel interior de las filas*/
    		    renderTo: grid.up('panel').id,
    		    resizable: false,
    		    maximizable: false,
    		    draggable:false,
    		    monitorResize:true,
    		    layout: 'border',
    		    items: [    
    		            getDataFormPanel(record, grid.id)
    		            ,
    		            rejectComment = Ext.create('rejectFormPanel', {
    		    			id:grid.id+'_rejectFormPanel',
    		    			region: 'south',
		    				attributes:{
		    					 gridId: grid.id
		    				}	
    		    		}),
    		    		Ext.create( 'front.panel.PDF',{
    		    			id: grid.id+'_PDF_panel',
    		    			region: 'south',
							resizable: true,
							resizeHandles:'n',
    		    			height: '35%',
				        	attributes:{
				        		//Pasamos como parametro el warrant_attach_id
				        		warrant_id: record.get('WARRANT_ATTACHMENT_ID')
				        	} 
				        }),
		        		 {
		        			 xtype: 'numberfield',
		        			 id: grid.id+'_prevStatus',
		        			 name: 'PREV_STATUS',
		        			 labelSeparator : "",
		        			 hidden: true,
		        			 allowBlank: true
		        		 }
    		            ],       
    		    listeners:{
    			    beforeclose: function(window,eOpts){
    					//Al cerrar la ventana, si devolvemos la peticion a su estado anterior en caso de haber cambiado su estado a editando.
    					var reqState = Ext.getCmp(grid.id+'_prevStatus').getValue();
    					if(reqState===rdhi.globalVariables.hiStateEditando){
    						reqState=rdhi.globalVariables.hiStatePteValidar;
    					}
    					
    					//Si el estado es Pendiente Validar y el usuario es administrador cambiaremos el estado a Visto por el Admin.
    					if (reqState == rdhi.globalVariables.hiStatePteValidar && ad.actionVariables.MJConfirmarPetCd){
							reqState = rdhi.globalVariables.hiStateVistoAdmin;
    					}
    					
    					if(reqState>=2 && reqState<=9){
//        					actualizarRdhiStatus(record.data.REQUEST_NUMBER, reqState);
//        					console.log(record.data);
        					rollbackHiState(record.data.SENT_REQUEST_PK_ID, front.auditVariables.CD_MODULE);
        					
    					}
    					grid.unmask();
    					
    					//Refrescamos el grid
    					reloadGridByCompId(grid.id);
    				},
    				beforerender:function(window,eOpts){
    					grid.mask();
    					window.setWidth((rdhi.globalVariables.windowsWidth *9.5)/10);
    					window.setHeight((rdhi.globalVariables.windowsHeight*9.5)/10);
    					
    					if(record.data.RDHI_STATE!=rdhi.globalVariables.hiStateRechazado){
    						//Si el estado es distinto de rechazado el panel de rechazo no aparecer� para ningun usuario
    						rejectComment.collapse();   
    		    		}else{
    		    			//Si el estado es rechazado mostraremos el panel en modo lectura y sin boton de enviado.
    		    			rejectComment.expand();
    		    			Ext.getCmp(rejectComment.id+'_rejectTextArea').setEditable(false);
    		    			Ext.getCmp(rejectComment.id+'_rejectTextArea').setReadOnly(true);
    		    			Ext.getCmp(rejectComment.id+'_aceptarRechazo').hide();
    		    		}
    				}
    		    }
    		}).show();
    	}
    }
	});
	me.callParent(arguments);
	}
});