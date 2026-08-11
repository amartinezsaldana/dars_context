/* Definicion del grid para HI1 */

/**hi1.globalVariables.formOrGrid variable global que usaremos para definir dinamicamente los ids tanto del grid, como de todos aquellos
 * componentes que est�n contenidos dentro del mismo, lo formaremos mediante concatenacion de ids.
 */

Ext.define('hi1.Grid', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			
			plugins:[ Ext.create('Ext.grid.filters.Filters',{
				pluginId: 'hi1PluginGridId'+hi1.globalVariables.formOrGrid,
				menuFilterText : 'Filtros'}),  {
		            ptype: 'customrowexpander',
		        }],//plugin para filtrar
			id: 'hi1GridId'+hi1.globalVariables.formOrGrid,
			tabIndex: 'hi1GridId'+hi1.globalVariables.formOrGrid,
		    anchor:'100% 100%',
		    collapsible: false,
		    //store: hi1.StoreGridSentRequests,
		    loadMask: true,
		    autoScroll: true,
		    region: 'center',
			bodyPadding: 10,
//			/*Utilizamos la propiedad enableTextSelection, para permitir a los
//			usuarios seleccionar texto de las filas del grid*/
//			viewConfig: {
//			    enableTextSelection: true
//			  },
			emptyText: 'No hay datos para mostrar',
			selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
				allowDeselect: true,
				mode: 'SINGLE',
				showHeaderCheckbox: false,
		        listeners: {
		            selectionchange: function(sm, selections) {
		            	var thisGrid = sm.view.ownerGrid;
		            	var buttonsToolbar = thisGrid.getComponent('hi1GridToolbarButton'+hi1.globalVariables.formOrGrid);
		            	//Habilitamos los botones solo si hay seleccionada una peticion
		            	if (selections.length === 1 && buttonsToolbar != null){		
		            	    
	            			buttonsToolbar.getComponent('hi1HistoricFlowStateViz'+hi1.globalVariables.formOrGrid).setDisabled(false);
	            			if(selections[0].getData().HI_STATE_ID == hi1.globalVariables.hiStateBorrador || selections[0].getData().HI_STATE_ID == hi1.globalVariables.hiStatePteValidar || selections[0].getData().HI_STATE_ID == hi1.globalVariables.hiStateVistoAdmin || selections[0].getData().HI_STATE_ID == hi1.globalVariables.hiStateRechazado ){
	            				if(ad.actionVariables.MJConfirmarPetIlc){
	            					buttonsToolbar.getComponent('hi1GridDeleteButton'+hi1.globalVariables.formOrGrid).setDisabled(false);
	            				} else {
	            					if (selections[0].getData().HI_STATE_ID == hi1.globalVariables.hiStateVistoAdmin){
	            						buttonsToolbar.getComponent('hi1GridDeleteButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
	            					} else {
	            						buttonsToolbar.getComponent('hi1GridDeleteButton'+hi1.globalVariables.formOrGrid).setDisabled(false);
	            					}
	            				}
		            		}else{
		            			buttonsToolbar.getComponent('hi1GridDeleteButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
		            		}
	            			if((selections[0].getData().CSP_STATUS_ID == hi1.globalVariables.cspStatusRejected || selections[0].getData().MC_STATUS_ID == 1 || selections[0].getData().WMS_STATUS_ID == 1)){
	            				//habilitamos el boton de creacion de prorrogas. Si se trata de una prorroga/cese por rechazo pasamos true como parametro
	            				checkLastHi1ByLIID(selections[0].getData().HI1_REQUEST_PK_ID, buttonsToolbar, selections, true);
	            			}		            			
	            			else if ( (selections[0].getData().CSP_STATUS_ID == hi1.globalVariables.cspStatusOk || selections[0].getData().CSP_STATUS_ID ==  hi1.globalVariables.cspStatusClosed)){
	            				//habilitamos el boton de creacion de prorrogas. Si se trata de una prorroga/cese normal pasamos false como parametro
	            				checkLastHi1ByLIID(selections[0].getData().HI1_REQUEST_PK_ID, buttonsToolbar, selections, false);
		                    }
	            			else{
		            			//No se podra generar un Cese o una Prorroga o Visualizar su historico de un tipo de fichero que no sea el Alta y haya sido enviado al CSP.
		            			buttonsToolbar.getComponent('hi1CessationRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
		            			buttonsToolbar.getComponent('hi1ExtensionRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
		            		}
	            			
	                		//Boton Ver Incidencias
	                		if(selections[0].getData().INCIDENCE_COUNT > 0){
	                			buttonsToolbar.getComponent('hi1ShowIncidences'+hi1.globalVariables.formOrGrid).setDisabled(false);
	                		}
	                		else{
	                			buttonsToolbar.getComponent('hi1ShowIncidences'+hi1.globalVariables.formOrGrid).setDisabled(true);
	                		}
		            	}
		            	else{
		            		buttonsToolbar.getComponent('hi1CessationRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
		            		buttonsToolbar.getComponent('hi1ExtensionRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
		            		buttonsToolbar.getComponent('hi1HistoricFlowStateViz'+hi1.globalVariables.formOrGrid).setDisabled(true);
	            			buttonsToolbar.getComponent('hi1GridDeleteButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
	            			buttonsToolbar.getComponent('hi1ShowIncidences'+hi1.globalVariables.formOrGrid).setDisabled(true);
		            	}
		            	gridChild = thisGrid.getRowCmp();
		            	
                    	if( gridChild != null && gridChild != undefined && selections.length > 0 ){
                    		gridChild.getSelectionModel().deselectAll();
                    		gridChild.getSelectionModel().clearSelections();
                    	}
		            }
		        }
		    }),
//		    columns:[
//		    	//Columna para emular el comportamiento del rowExpnder pero con una funcionalidad custom.
//		    	{
//		    		dataIndex: 'HI1_ROOT_ID',
//		    		xtype: 'actioncolumn',
//		    		width:20,
//		    		//configuracion necesario para ocultar/deshabilitar el expandir del rowexpander
//		    		//TODO revisar si esto podria moverse
//		    		items: [{
//		    			handler: function(grid, rowIndex, colIndex) {
//		    				//Solo realizaremos la accion de expandir y contraer en caso de que la peticion tenga peticiones hijas.
//		    				var record = grid.store.getAt(rowIndex);
//		    				if(record.data.HI1_ROOT_ID != 0 && record.data.HI1_ROOT_ID != undefined){
//		    					//rowexpander -> nombre del customrowExpander definido.
//		    					exp = me.getPlugin('rowexpander');
//		    					if(exp.isCollapsed(rowIndex)){
//		    						exp.expand(rowIndex);  
//		    					}else{
//		    						exp.collapse(rowIndex);
//		    					}
//		    				}
//		    			},
//		    			getClass: function(HI1_ROOT_ID) {
//		    				return HI1_ROOT_ID ? 'x-grid-row-expander' : 'remove';
//		    			}
//		    		}]
//		    	},
//			{
//			     text: "Estado",
//			     dataIndex: 'HI_STATE_ID',
//			     sortable: true,
//			     align:'center',
//			     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				 hidden: false,
//			     filter: {
//			    	dbTable: 'HI1_REQUEST_GRID_VIEW',
//			     	type: 'list',
//			     	options: [[2,'Editando'], [3,'Enviado a Admin'], [4,'Visto por Admin'], [5,'Confirmado'], [6,'Rechazado'], [7,'Enviado a Operadora'], [8,'Cerrado'], [9,'Cerrado temporal'], [13,'Cerrado por rechazo']]
//			     },
//			    renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var hiStatus = record.get('HI_STATE_ID');
//					var hiStatusShow = record.get('HI_STATE_SHOW');
//					metadata.tdAttr = 'data-qtip="'+hiStatusShow+'" ';
//					metadata.css = 'rdhiStatus_'+hiStatus;
//					if(front.globalVariables.isAPI==='false'){
//						//0003126: [Gaita] Cambiar filtro de estados para que modificaci�n por rechazo solo aparezca en gaita
//						columnIndexNumber = this.visibleColumnManager.getHeaderByDataIndex('HI_STATE_ID').fullColumnIndex;
//						this.columnManager.columns[columnIndexNumber].filter.options.push([10, 'Modificaci&oacute;n enviada a Admin']);
//						this.columnManager.columns[columnIndexNumber].filter.options.push([11, 'Modificaci&oacute;n Confirmada']);
//						this.columnManager.columns[columnIndexNumber].filter.options.push([12, 'Modificaci&oacute;n Rechazada']);
//					}
//					
//					
//					//return rdhiStatus;
//				}
//			 },
//			 {
//			     text: "Integr.",
//			     dataIndex: 'API_STATUS_ID',
//			     sortable: false,
//			     align:'center',
//			     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				 hidden: false,
//				 //Deshabilita el menu para filtrar y ordenar
//				 //menuDisabled: true,
//			     filter: {
//			    	dbTable: 'HI1_REQUEST_GRID_VIEW',
//			     	type: 'list',
//			     	options: [[1,'Ok'], [2,'Pendiente'], [3,'Error']]
//			     },
//			     renderer: function(value, metadata, record, rowIndex, colIndex, store)
//			     {
//			    	 var rootReceptionState = record.get('ROOT_RECEPTION_STATE');
//			    	 var apiStatus = record.get('API_STATUS_ID');
//
//			    	 var cspStatusShow = '';
//			    	 if( record.get('INT_CSP_MESSAGE')!='' && (record.get('CSP_STATUS_ID')==3 || record.get('CSP_STATUS_ID')==5)){
//			    		 cspStatusShow = record.get('INT_CSP_MESSAGE');
//			    	 }else{
//			    		 cspStatusShow = record.get('CSP_STATUS_SHOW');
//			    	 }
//			    	 
//			    	 var mcStatusShow = '';
//			    	 if( record.get('INT_MC_MESSAGE')!='' && record.get('MC_STATUS_ID')==1){
//			    		 mcStatusShow = record.get('INT_MC_MESSAGE');
//			    	 }else{
//			    		 mcStatusShow = record.get('MC_STATUS_SHOW');
//			    	 }
//			    	 
//			    	 var wmsStatusShow = '';
//			    	 if( record.get('INT_WMS_MESSAGE')!='' && record.get('WMS_STATUS_ID')==1){
//			    		 wmsStatusShow = record.get('INT_WMS_MESSAGE');
//			    	 }else{
//			    		 wmsStatusShow = record.get('WMS_STATUS_SHOW');
//			    	 }
//			    	 
//			    	 if(rootReceptionState != 0){
//			    		 metadata.css = 'apiRequestsStatus_'+rootReceptionState;
//			    	 }
//			    	 else{
//			    		 metadata.css = 'apiRequestsStatus_'+apiStatus;
//			    		 
//			    		 if(record.get('HI1_ROOT_ID') != record.get('HI1_REQUEST_PK_ID')){
//					    	 var qtip = "<b>Estado Operadora: </b>"+cspStatusShow+"</br><b>Estado WMS: </b>"+wmsStatusShow+"</br><b>Estado Centro de Monitorizaci&oacute;n: </b>"+mcStatusShow;
//					    	 metadata.tdAttr = 'data-qtip="'+qtip+'" '; 
//			    		 }
//			    	 }
//			    	 //return rdhiStatus;
//			     }
//			 },
//	 	    {
//				text: "LI ID",
//				dataIndex: 'FINAL_LIID',
//				sortable: true,
//				align: 'center',
//				hidden: false,
//				autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				filter:  {
//					dbTable: 'HI1_REQUEST_GRID_VIEW',
//					type: 'frontFilterString'
////					type: 'string',
////					fieldType: 'string'
//		        }
//			},
//			{
//	 			text: "Creado por </br> Usuario",
//	 			dataIndex: 'USER_NAME',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//			{
//	 			text: "Tipo de Archivo",
//	 			dataIndex: 'HI1_FILE_TYPE_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'list',
//			     	options: [[1,'Alta'], [2,'Prorroga'], [3,'Cese']]
//	 	        },
//	 	       renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var hi1FileDesc = record.get('HI1_FILE_TYPE_DESC');
//					metadata.tdAttr = 'data-qtip="'+hi1FileDesc+'" ';
//					//metadata.css = 'rdhiStatus_'+hiStatus;
//					return hi1FileDesc;
//				}
//	 		},
//	 		{
//	 			text: "Inci.",
//	 			dataIndex: 'INCIDENCE_COUNT',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			filter: {
//	 				//DBtable -> tabla sobre la que realizar el filtrado
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	             	type: 'booleanNumber',	
//	             	noText: 'Sin incidencias',
//	             	yesText: 'Con incidencias',
//	             	defaultValue: null
//	 			}
//	 			/*
//	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//	 			{
//	 				var hasIncidences = 'No';
//	 				if(value > 0){
//	 					hasIncidences = 'Si';
//	 				}
//	 	        	return hasIncidences;
//	 			}
//	 			*/
//	 		},
//	 		{
//	 			text: "N\u00ba referencia interna",
//	 			dataIndex: 'NUM_REF_INTERNA',
//	 			sortable: true,
//	 			align: 'center',
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			hidden: true,
//	 			filter:  {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//	 		{
//	 			text: "N\u00ba procedimiento",
//	 			dataIndex: 'PROCEDURE_NUMBER',
//	 			sortable: true,
//	 			align: 'center',
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//	 			hidden: true,
//	 			filter:  {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//			{
//		        text: "Original </br> Mandamiento",
//		        dataIndex: 'ORIGINAL_WARRANT_DATE',
//		        sortable: true,
//		        align:'center',
//				hidden: false,
//				autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				 filter: {
//						//DBtable -> tabla sobre la que realizar el filtrado
//						dbTable: 'HI1_REQUEST_GRID_VIEW',
//		            	type: 'boolean',	
//		            	noText: 'No',
//		            	yesText: 'Si',
//		            	defaultValue: null
//			        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//		        	//Comprobamos el valor de la fecha para devolver en el grid un si, en caso de que sea distinto de nulo, si no, devolveremos un no
//					var originalWarrant = 'No';
//					if(record.get('ORIGINAL_WARRANT_DATE')!=null){
//						originalWarrant = 'Si';
//					}					
//					return originalWarrant;
//				}
//		    },
//	 		{
//	 			text: "N\u00ba mandamiento judicial",
//	 			dataIndex: 'WARRANT_ID_XML',
//	 			sortable: true,
//	 			align: 'center',
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//	 			hidden: true,
//	 			filter:  {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////	 				fieldType: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        }
//	 		},
//	 	    {
//	 	        text: "Operadora",
//	 	        dataIndex: 'CSP_SHOW',
//	 	        sortable: true,
//	 	        align:'center',
//	 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			hidden: false,
//	 	        filter: {
//	 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	        	type: 'frontFilterString'
////	 	        	type: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        },
//	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//	 			{
//	 				var cspShow = record.get('CSP_SHOW');				
//	 				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//	 				return value;
//	 			}
//	 	    },
//	 	    {
//				text: "C&oacute;digo de Grupo",
//				dataIndex: 'READABLE_COD_GRUPO',
//				sortable: true,
//				align: 'center',
//				//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//				autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				hidden: false,
//				filter:  {
//					dbTable: 'HI1_REQUEST_GRID_VIEW',
//					type: 'frontFilterString'
////					type: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            }
//		        }
//			},
////		    {
////		        text: "Prioridad",
////		        dataIndex: 'HI1_PRIORITY_DESC',
////		        sortable: true,
////		        align:'center',
////				hidden: true,
////				//dbTable: 'HI1_PRIORITIES', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
////		        filter: {
////		        	dbTable: 'HI1_REQUEST_GRID_VIEW',
////		        	type: 'list',
////		        	options: [['Normal', 'Normal'], ['Urgente', 'Urgente']]
////		        },
////		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
////				{
////					var priorityShow = record.get('HI1_PRIORITY_DESC');				
////					metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
////					/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
////					 * ID que hacemos a trav�s del dataIndex del store del grid.*/
////					value=priorityShow;
////					return value;
////				}
////		    },
//			{
//		        text: "Prioridad",
//		        dataIndex: 'HI1_PRIORITY_ID',
//		        sortable: true,
//		        align:'center',
//				hidden: true,
//				autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//		        filter: {
//					//DBtable -> tabla sobre la que realizar el filtrado
//					dbTable: 'HI1_REQUEST_GRID_VIEW',
//	            	type: 'list',
//		        	options: [[0,'Normal'], [1,'Urgente']]
//		        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var priorityShow = record.get('HI1_PRIORITY_DESC');				
//					metadata.tdAttr = 'data-qtip="'+priorityShow+'" ';
//					/*Devolvemos el valor de la cadena en lugar de mostrar el numerico pero conservar el filtrado por
//					 * ID que hacemos a trav�s del dataIndex del store del grid.*/
//					value=priorityShow;
//					return value;
//				}
//		    },
//		    {
//	 			text: "Peticion",
//	 			dataIndex: 'HI1_REQUEST_TYPE_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'list',
//	 				options: [[1,'Email'], [2,'Internet'], [3,'Interceptacion Telefonica']]
//	 	        },
//	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store){
//					var input = record.get('CR_SHOW');
//					var valueShow = record.get('HI1_REQUEST_TYPE_NAME');
//					metadata.tdAttr = 'data-qtip="'+input+'" ';
//					metadata.css = input.toLowerCase()+'CrShow';
//					return valueShow;
//	 	        }
//	 		},   
//	 	   {
//	 			text: "Tipo de Dato Aportado",
//	 			dataIndex: 'INTERCEPTION_CRITERIA_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			filter: {
//	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				type: 'list',
//	 				options: [[524288,'Email'], [1048576,'Internet'], [1,'Fijo'],[2,'IMSI'], [4,'IMEI'], [8,'Movil']]
//	 	        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var input = record.get('INPUT_FIELD_TYPE_VALUE');
//					metadata.tdAttr = 'data-qtip="'+input+'" ';
//					//metadata.css = input.toLowerCase()+'InputField';
//					return input;
//				}
//	 		},
//	 	   {
//	 			text: "Dato Aportado",
//	 			dataIndex: 'INPUT_FIELD_VALUE',
//	 			sortable: true,
//	 			align: 'center',
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			hidden: false,
//	 	        filter: {
//	 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	        	type: 'frontFilterString'
////	 	        	type: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
//	 	        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//					var input = record.get('INPUT_FIELD_VALUE');
//					metadata.tdAttr = 'data-qtip="'+input+'" ';
//					metadata.css = input.toLowerCase()+'InputField';
//					return value;
//				}
//	 		},
//	 		{
//	 	        text: "Fecha de creaci\u00F3n",
//	 	        dataIndex: 'CREATION_DATE',
//	 	        xtype: 'datecolumn',
//	 	        sortable: true,
//	 	        align:'center',
//	 			hidden: false,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 	        format: 'd/m/Y H:i:s',
//	 	        filter: {
//	 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	        	type: 'date',
//	 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	        }
//	 	    },
//	 	    {
//	 	        text: "Fecha de inicio",
//	 	        dataIndex: 'START_DATE',
//	 	        xtype: 'datecolumn',
//	 	        sortable: true,
//	 	        align:'center',
//	 			hidden: true,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 	        //flex: 1,
//	 	        format: 'd/m/Y H:i:s',
//	 	        filter: {
//	 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	        	type: 'date',
//	 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	        }
//	 	    },
//	 	    {
//	 	        text: "Fecha de fin",
//	 	        dataIndex: 'END_DATE',
//	 	        xtype: 'datecolumn',
//	 	        sortable: true,
//	 	        align:'center',
//	 			hidden: true,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 	        //flex: 1,
//	 	        format: 'd/m/Y H:i:s',
//	 	        filter: {
//	 	        	dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 	        	type: 'date',
//	 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	        }
//	 	    },
////	 	    {
////	 			text: "C\u00F3digo de Grupo",
////	 			dataIndex: 'COD_GRUPO',
////	 			sortable: false,
////	 			align: 'center',
////	 			width: '20%',
////	 			hidden: true,
////	 			//dbTable: 'HI1_REQUESTS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
////	 			filter: {
////	 				dbTable: 'HI1_REQUEST_GRID_VIEW',
////	 	        	type: 'string',
////	 	            itemDefaults: {
////	 	                emptyText: ''
////	 	            }
////	 	        }
////	 		 }, 
//	 		 {
//	 			 text: "Fecha de creaci&oacute;n del mandamiento",
//	 			 dataIndex: 'WARRANT_CREATION_DATE',
//	 			 xtype: 'datecolumn',
//	 			 sortable: true,
//	 			 align:'center',
//	 			 hidden: true,
//	 			 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			 format: 'd/m/Y H:i:s',
//	 			 filter: {
//	 				 dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				 type: 'date',
//	 				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 			 }
//	 		 },
//	 		 {
//	 			 text: "Fecha del mandamiento",
//	 			 dataIndex: 'WARRANT_DOCUMENT_DATE',
//	 			 xtype: 'datecolumn',
//	 			 sortable: true,
//	 			 align:'center',
//	 			 hidden: false,
//	 			 autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			 format: 'd/m/Y',
//	 			 filter: {
//	 				 dbTable: 'HI1_REQUEST_GRID_VIEW',
//	 				 type: 'date',
//	 				 fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 			 }
//	 		 },
//		 	    {
//					text: "N.I.V.",
//					dataIndex: 'NIV',
//					sortable: true,
//					align: 'center',
//					autoSizeColumn : true,
//					hidden: true,
//					filter:  {
//						dbTable: 'HI1_REQUEST_GRID_VIEW',
//						type: 'frontFilterString'
//			        }
//				}
//	 	    ],
		    columns : getILCGridColumns(me),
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
		             	   reloadGridByComponentId('hi1GridId'+hi1.globalVariables.formOrGrid);
		                }
		            },
		            {
		                type:'clearFilter',
		                tooltip: 'Limpiar filtros',
		                handler: function () { 
		             	   Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).filters.clearFilters();
		             	  reloadGridByComponentId('hi1GridId'+hi1.globalVariables.formOrGrid);//Cargamos de nuevo los datos para mostrar solo los correspondientes a esa pagina
		                }
		            }
		        ],
			dockedItems: [
	                  {
	                 	itemId : 'hi1GridToolbarButton'+hi1.globalVariables.formOrGrid, 
	             	    xtype: 'toolbar',
	             	    dock: 'left',
	             	    padding: '10 0 0 0',
	             	    items: [ 
	                            //Bot�n para cesar peticiones de HI1
	                             Ext.create('front.button', {
             		            	itemId:'hi1CessationRequestButton'+hi1.globalVariables.formOrGrid, 
             		        		iconCls:'gridCessationRequest', 
             		        		scale: 'large', 
             		        		disabled: true,
             		        		tooltip: 'Cesar una petici&oacute;n',
             		        		hidden: !ad.actionVariables.ILCCrearCese,
             		        		handler : function() {
             		        			var row = Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).getSelection()[0];
             		        			var id = Ext.id();
             		        			
             		        			getRejection(row.get('HI1_REQUEST_PK_ID')).then(
             		        					//RESOLVE
             		        					function(rejection){
             		        						var rejectTitle = rejection == "true" ? ' rechazada' : '';
             		        						
                         		        			cessationWindow = Ext.create('Ext.window.Window',{	
                         		        				title: 'Cese de la petici&oacute;n'+rejectTitle+': '+row.get('LIID'),
                         			         		    id: id + 'hi1GridId'+hi1.globalVariables.formOrGrid + '_ceseWindow',
                         			         		    renderTo: Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).up('panel').id,
                         			         		    closeAction:'destroy',
                         			         		    maximized : true,
                       			         		        layout: 'fit',
                         			         		    resizable: false,
                         			         		    maximizable: false,
                         			         		    draggable:false,
                         			         		    monitorResize:true,
            	             			         		attributes: {
            	           		        					gridId: 'hi1GridId'+hi1.globalVariables.formOrGrid,
            	           		        					warrantIdFilter: row.get('WARRANT_ID'), 
            		           		        			},
            	           			         		    items: [
            	           			         		          getCessationFormPanel(row, id + 'hi1GridId'+hi1.globalVariables.formOrGrid+'_ceseWindow', rejection),	             			         		          
            	           			         		    ],
            	           		        				listeners:{
            	      	        	        				beforeclose: function(panel,eOpts){
            	      	        	        					me.unmask();
            	      	        	        				},
            	      	        	        				beforerender:function(panel,eOpts){
            	      	        	        					me.mask();	      	        	        					
            	      	        	        				}        	        	        		
            	      	        	        			}
                         		        			});
            	             		        			
            	             		        		isCeseExist(row.get('LIID'), 'hi1GridId'+hi1.globalVariables.formOrGrid, cessationWindow, 1);
             		        					},
             		        					//REJECT
             		        					function(){
             		        						callWritelogError(front.modules.cd_module, 'No se ha podido comprobar si la petición esta rechazada', false);
             		        					}
             		        			);  		  
	                 		        }
	                            }), 			                 	
	                         	//Bot�n para prorrogar la peticion 
	                             Ext.create('front.button', {
             		            	itemId:'hi1ExtensionRequestButton'+hi1.globalVariables.formOrGrid, 
             		        		iconCls:'gridExtensionRequest', 
             		        		scale: 'large', 
             		        		disabled: true,
             		        		tooltip: 'Prorrogar una petici&oacute;n',
             		        		hidden: !ad.actionVariables.ILCCrearProrroga,
             		        		handler : function() {
         								var row = Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).getSelection()[0];
         								var id = Ext.id();
         								
             		        			getRejection(row.get('HI1_REQUEST_PK_ID')).then(
             		        					//RESOLVE
             		        					function(rejection){
             		        						var rejectTitle = rejection == "true" ? ' rechazada' : '';
             		        						
                         		        			var prorrogaWindow = Ext.create('Ext.window.Window',{
                         			         		    title: 'Pr&oacute;rroga de la petici&oacute;n'+rejectTitle+': '+row.get('LIID'),
                         			         		    id: id+ 'hi1GridId'+hi1.globalVariables.formOrGrid+'_prorrogaWindow',
                         			         		    renderTo: Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).up('panel').id,
                         			         		    closeAction:'destroy',
                         			         		    maximized : true,
                         			         		    layout: 'fit',
                         			         		    resizable: false,
                         			         		    maximizable: false,
                         			         		    draggable:false,
                         			         		    monitorResize:true,
            	             			         		attributes: {
            	           		        					gridId: 'hi1GridId'+hi1.globalVariables.formOrGrid,
            	           		        					warrantIdFilter: row.get('WARRANT_ID')
            	           		        				},
                         			         		    items: [
                         			         		          getExtensionFormPanel(row, id+'hi1GridId'+hi1.globalVariables.formOrGrid+'_prorrogaWindow', rejection)	             			         		          
                         			         		    ],
                         		        				listeners:{
                    	        	        				beforeclose: function(panel,eOpts){
                    	        	        					me.unmask();
                    	        	        				},
                    	        	        				beforerender:function(panel,eOpts){
                    	        	        					me.mask();
                    	        	        				}        	        	        		
                    	        	        			}       	        	        			
                         		        			});
                         		        			
            	             		        		isCeseExist(row.get('LIID'), id+'hi1GridId'+hi1.globalVariables.formOrGrid, prorrogaWindow, 1);
             		        					},
             		        					//REJECT
             		        					function(){
             		        						callWritelogError(front.modules.cd_module, 'No se ha podido comprobar si la petición esta rechazada', false);
             		        					}
             		        			);
             		        			
	                 		           }
	                             	}),
	                             	 Ext.create('front.button',
	                                 		{
	                                     		itemId:'hi1GridDeleteButton'+hi1.globalVariables.formOrGrid, 
	                                     		iconCls:'gridDeleteRequest', 
	                                     		scale: 'large', 
	                                     		disabled: true, 
	                                     		hidden: !ad.actionVariables.ILCBorrarPet,
	                                     		tooltip: 'Eliminar petici&oacute;n',
	                                     		handler : function()
	                                     	    {
	                                     			
	                                     			var row = Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).getSelection()[0];
	                         						var hi1RequestPkId= row.get('HI1_REQUEST_PK_ID');
	                                        		var editingUserName = '';	
	                                        		/*Comprobamos si hay algun usuario editando la peticion actualmente*/
	                                        		Ext.Ajax.request({
	                                        			url : "GetHi1RequestEditingUser" ,
	                                        			method: 'POST',
	                                        			params: {
	                                        				hi1RequestPkId: row.get('HI1_REQUEST_PK_ID')
	                                        			},
	                                        			success: function(result,request){
	                                        				var json = doJSON(result.responseText);
	                                        				if(json.success)
	                                        				{
	                                        					editingUserName = getParametro(json.parametros, "editingUserName");
	                                        				}										
	                                        			},
	                                        			failure: function (result,request){
	                                        				Ext.Ajax.request({
	                                        					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al cambiar el usuario propietario&audit=false',
	                                        					method: 'POST'
	                                        				});
	                                        			}, 
	                                        			callback: function(result,request){
	                                        				//Comprobamos si se ha encontrado algun usuario
	                                        				if(editingUserName===''){
	                                        					Ext.Ajax.request({
	                                        						url : "/WarrantManagementModule/GetWarrantEditingUser" ,
	                                        						method: 'POST',
	                                        						params: {
	                                        							warrant_pk_id: row.get('WARRANT_ID'),
	                                        							userName: front.globalVariables.userName
	                                        						},
	                                        						success: function(response){			
	                                        							var json = doJSON(response.responseText);			
	                                        							if(json.success){
	                                        								editingUserName = getParametro(json.parametros, "editingUserName");
	                                        							}
	                                        						},
	                                        						failure: function (response){	
	                                        							ventanaGuardado.close();
	                                        							Ext.Ajax.request({
	                                        								url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
	                                        								method: 'POST'
	                                        							}); 
	                                        						}, 
	                                        						callback: function(result,request){
	                                        							if(editingUserName === ''){	
							                                     			/*Mostramos una ventana de aviso para que el usuario confirme si desea borrar la peticion*/
							                								Ext.Msg.show({
							                									title:'Confirmaci&oacute;n',
							                									message: '&iquest; Est&aacute; seguro que desea eliminar la petici&oacute;n seleccionada ?',
							                									buttons: Ext.Msg.YESNO,
							                									icon: Ext.Msg.WARNING,
							                									closable: false,
							                									closeAction: 'destroy',
							                									draggable: false,
							                									constrain: true,
							                									renderTo: me.id,
							                									fn: function(button) {
							                										if (button === 'yes') { 
							        	                         						var ventanaGuardado = Ext.MessageBox.wait('Procesando ...');
							        	                         						Ext.Ajax.request({
							    	                         							url : 'DeleteHi1RequestServletByHi1RequestId?hi1_request_id='+hi1RequestPkId,
							    	                         							method: 'POST',
							    	                         							timeout: 90000,
							    	                         							success: function (result,request)
							    	                         					    		{
							    	                         					    		  ventanaGuardado.close();
							    	                         								  var json = doJSON(result.responseText);
							    	                         					    		  if(json.success)
							    	                         					    		  {
							    	                         					    			//Auditamos la peticion
							    	                         					    			  	switch (row.get('HI1_FILE_TYPE_ID')){
							    	                         					    			  		case 1:
							    	                         					    			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.deleteReq);
							    	                         					    			  			break;
							    	                         					    			  		case 2:
							    	                         					    			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.deletePro);
							    	                         					    			  			break;
							    	                         					    			  		case 3:
							    	                         					    			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.deleteCes);
							    	                         					    			  			break;
							    	                         					    			  	}
							    	                         					    			  	var title = 'INFO';
							    	                         					    			  	var msgInfo = 'La peticion ha sido eliminada. ';
							    	                         					    			  	var windInfo = createWindowInfo(title, msgInfo , 'hi1GridId'+hi1.globalVariables.formOrGrid, front.globalVariables.INFO);
							    	                         					    			  	windInfo.show();
							    	                         					    			  	reloadGridByComponentId('hi1GridId'+hi1.globalVariables.formOrGrid);

							    	                         					    			  	Ext.Ajax.request({
							    	                         					    			  		url : 'WriteLog?error_info=info&mensaje=La peticion se ha eliminado correctamente',
							    	                         					    			  		method: 'POST'
							    	                         					    			  	});
							    	                         					    		  }
							    	                         					    		  else
							    	                         					    		  {
							    	                         										var title = 'ERROR';
							    	                         					    			  	var msgError = getParametro(json.parametros, 'msg').valor;
							    	                         					    			  	var windError = createWindowInfo(title, msgError , 'hi1GridId'+hi1.globalVariables.formOrGrid, front.globalVariables.ERROR);
							    	                         					    			  	windError.show();
							    	                         										
							    	                         										Ext.Ajax.request({
							    	                         											url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet DeleteRequest&audit=false',
							    	                         											method: 'POST'
							    	                         										}); 
							    	                         					    		  }
							    	                         					    	 	},
							    	                         					    	 	failure: function (result,request)
							    	                         					    		{
							    	                         					    	 		ventanaGuardado.close();
							    	                         					    	 		
							    	                         					    	 		var title = 'ERROR';
							    	                         				    			  	var msgError = 'No se ha podido eliminar la petici&oacute;n.';
							    	                         				    			  	var windError = createWindowInfo(title, msgError , 'hi1GridId'+hi1.globalVariables.formOrGrid, front.globalVariables.ERROR);
							    	                         				    			  	windError.show();
							    	                         					    	 		
							    	                         					    	 		Ext.Ajax.request({
							    	                         										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet DeleteRequest&audit=false',
							    	                         										method: 'POST'
							    	                         									});  
							    	                         					    		}	
							    	                         								
							    	                         							});	
									                											
									                								}
									                							}
									                						});
	                                        							} else {
	                                        								var title = 'ALERTA';
	        	                                        					var msgInfo=  'No se puede eliminar la petici&oacute;n. Est&aacute; siendo modificada por el usuario: ' +editingUserName.valor;
	        	                                        					var windInfo = createWindowInfo(title, msgInfo , 'hi1GridId'+hi1.globalVariables.formOrGrid, front.globalVariables.WARNING);
	        	                                        					windInfo.show();
	                                        							}
	                                        						}
	                                        					});
	                                        				} else {
	                                        					var title = 'ALERTA';
	                                        					var msgInfo=  'No se puede eliminar la petici&oacute;n. Est&aacute; siendo modificada por el usuario: ' +editingUserName.valor;
	                                        					var windInfo = createWindowInfo(title, msgInfo , 'hi1GridId'+hi1.globalVariables.formOrGrid, front.globalVariables.WARNING);
	                                        					windInfo.show();
	                                        				}
	                                        			}
	                                        		});
	
	                                     	    }
	                                 		}
	                                     ),
		                    	    //Bot�n para visualizar el historico de una peticion
		                    	    Ext.create('front.button',{
	        			            	itemId:'hi1HistoricFlowStateViz'+hi1.globalVariables.formOrGrid,
	        			        		scale: 'large', 
	        		        			iconCls:'gridShowHistorical', 
	        		        			disabled: true,
	        		        			hidden: !ad.actionVariables.ILCVerHistorico,
	        			        		tooltip: 'Visualizaci&oacute;n de hist&oacute;rico',
            			        		handler : function()
            			        	    {		
            			        			var thisGrid = Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid);
            			        			var row;
            			        			if(thisGrid.getSelectionModel().hasSelection()){
            			        				row = thisGrid.getSelection()[0];
            			        			}else{
            			        				row = thisGrid.getRowCmp().getSelection()[0];
            			        			}
                							var requestNumber = row.get('LIID');
                							var hi1RequestPkId = row.get('HI1_REQUEST_PK_ID');
                							
            			        			Ext.Ajax.request({
            									url : 'LoadHi1HistoricalFlowState?hi1_request_pk_id='+hi1RequestPkId,
            									method: 'POST',
            									timeout: 90000,
            									success: function (result,request)
            							    		{
            										  var json = doJSON(result.responseText);
            										  
            							    		  if(json.success)
            							    		  {
            							    			  showHistorical('hi1GridId',json,requestNumber,me.id);
            							    		  }
            							    		  else
            							    		  {
        							    			      var title = 'ERROR';
          				                				  var msgError = 'No se ha podido consultar el Hist&oacute;rico de la petici&oacute;n seleccionada';
                										  var windError = hi1CreateWindowInfo(title, msgError , 'hi1GridId' + hi1.globalVariables.formOrGrid, front.globalVariables.ERROR);
          				                				  windError.show();
          												  Ext.Ajax.request({
          													  url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet LoadHi1HistoricalFlowState&audit=false',
          													  method: 'POST'
          												  }); 
            							    		  }
            							    	 	},
            							    	 	failure: function (result,request)
            							    		{
            							    	 		var title = 'ERROR';
            											var msgError = 'No se ha podido validar la identidad del usuario.';
            											var windError = hi1CreateWindowInfo(title, msgError , 'hi1GridId' + hi1.globalVariables.formOrGrid, front.globalVariables.ERROR);
            											windError.show();
            					     			 		
            					     					Ext.Ajax.request({
            					     						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadHi1HistoricalFlowState',
            					     						method: 'POST'
            					     					});  
            					     					return;
            							    		}	
            									});	
            			        	    }
		                    	    }),
		                    	    
		            	    		//Boton para visualizar incidencias
		            	    		Ext.create('front.button',
		            	            		{
		            			            	itemId:'hi1ShowIncidences'+hi1.globalVariables.formOrGrid,
		            			        		scale: 'large', 
		            		        			iconCls:'gridShowIncidences', 
		            		        			disabled: true,
		            			        		tooltip: 'Ver incidencias',
		                		        		hidden: !ad.actionVariables.ADActionVerTodasIncSGI,
		            			        		handler : function()
		            			        	    {		
		            			        			var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;
		            			        			var grid = Ext.getCmp(gridId);
		            			        			var row = Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).getSelection()[0];
		                							var requestId = row.get('HI1_REQUEST_PK_ID');

		                							sgi.openIncidenceWindowHI1(grid, requestId, true);
		                						
		            			        	    }
		            	    		}),
		                    	    
			               ]
			          // Se terminan los dockedItems
			    }], 
	        listeners:{
	        	afterrender: function(grid, ops){
                    grid.getColumnManager().getColumns()[0].setVisible(false);
                },
	        	beforeRender: function(){
					  agregarUnidadEspecialidad(me, 'READABLE_COD_GRUPO');
				  },
	         	rowdblclick: function(grid, record, trElement, rowIndex, evt){				//Evento del doble click en el grid
	         		
	         		//Marcamos la fila seleccionada para no perdir el checkbox tras hacer dobleclick
	         		grid.getSelectionModel().select(rowIndex);
	         		var gridId = grid.id;
	         		//Tras mostrar la ventana si el estado de la peticion es 'Enviada al administrador' si el usuario
	         		//que visualiza a peticion es un administrador, la actualizarmos a vista por admin.
             		if(record.data.HI_STATE_ID==hi1.globalVariables.hiStatePteValidar){
             			if(ad.actionVariables.MJConfirmarPetIlc){
             				actualizarHi1State(record.data.HI1_REQUEST_PK_ID, hi1.globalVariables.hiStateVistoAdmin);
             			}
             		}
             		//Definimos la ventana de visualizacion de datos de las peticiones
	         		Ext.create('Ext.window.Window',{
	         		    title: 'Datos de la Petici&oacute;n: '+record.data.LIID,
	         		    id: grid.id+'_datosPeticion',
	         		    closeAction:'destroy',
	         		   /*renderizamos la ventana contra el panel completo del grid en lugar del panel interior de las filas*/
	        		    renderTo: grid.up('panel').id,
	         		    resizable: false,
	         		    maximizable: false,
	         		    draggable:false,
	         		    monitorResize:true,
	         		    layout: 'border',
	         		    items: [
         		            //Va a tener 3 elementos adicionales
         		            //El formulario con sus datos
         		            getHi1DataFormPanel(record, gridId, grid.id+'_datosPeticion'),
         		            //El campo de texto para Rechazar en caso de que le damos al boton de Rechazar
         		            rejectComment = Ext.create('hi1RejectFormPanel', {
         		            	id:grid.id+'_rejectFormPanel',
         		            	region: 'south',
         		            	attributes:{
         		            		gridId: grid.id
         		            	}
         		            }),
        		    		Ext.create( 'front.panel.PDF',{
        		    			id: grid.id+'_PDF_panel',
        		    			region: 'south',
        		    			height: '35%',
    				        	attributes:{
    				        		//Pasamos como parametro el warrant_attach_id
    				        		warrant_id: record.data.WARRANT_ATTACHMENT_ID
    				        	} 
    				        }),
         		            //Un campo oculto que nos dara el ESTADO PREVIO
         		            {
	   		        			 xtype: 'numberfield',
	   		        			 id: grid.id+'_hi1PrevStatus',
	   		        			 name: 'PREV_STATUS',
	   		        			 labelSeparator : "",
	   		        			 hidden: true,
	   		        			 allowBlank: true
   		    				 }        		            
	         		      ],       
	         		    listeners:{
	         			    beforeclose: function(window,eOpts){	
	         					//Al cerrar la ventana, si devolvemos la peticion a su estado anterior en caso de haber cambiado su estado a editando.
	        					var reqState = Ext.getCmp(grid.id+'_hi1PrevStatus').getValue();


	        					//Si estaba siendo editada la movemos a pendiente validar.
//	        					if(reqState===hi1.globalVariables.hiStateEditando){
//	        						
//	        						reqState = hi1.globalVariables.hiStatePteValidar;
//	        					}esto para que?
	        					//Si el estado es Pendiente Validar y el usuario es administrador cambiaremos el estado a Visto por el Admin.
//	        					if (reqState == hi1.globalVariables.hiStatePteValidar && ad.actionVariables.MJConfirmarPetIlc){
//	        						actualizarHi1State(record.data.HI1_REQUEST_PK_ID, hi1.globalVariables.hiStateVistoAdmin);
//	        					}
        						if(reqState >= hi1.globalVariables.hiStateEditando && reqState <= hi1.globalVariables.hiStateModificacionRechazada){
        							rollbackHiState(record.data.HI1_REQUEST_PK_ID, front.auditVariables.ILC_MODULE);
            					}
        						
	            				grid.unmask();
	            				//Refrescamos el grid
	            				Ext.getCmp('hi1GridId'+hi1.globalVariables.formOrGrid).getStore().load();
	         				},
	         				beforerender:function(window,eOpts){
	         					if (record.data.HI1_FILE_TYPE_DESC == "Prorroga"){
	         						this.setTitle('Datos de la prorroga: '+record.data.LIID);
	         					} else if (record.data.HI1_FILE_TYPE_DESC == "Cese"){
	         						this.setTitle('Datos del cese: '+record.data.LIID);
	         					}

	         					grid.mask();
	         					window.setWidth((hi1.globalVariables.windowsWidth *9.5)/10);
	         					window.setHeight((hi1.globalVariables.windowsHeight*9.5)/10);
	         					
	         					if(record.data.HI_STATE_ID != hi1.globalVariables.hiStateRechazado){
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
	},
	
    initEvents: function() {
        this.callParent();
        //console.log('grid ' + this.id);
        //anything that might refresh the grid goes here... overkill
        this.getStore().on({
            beforeload: this.collapseAll,
            beforesort: this.collapseAll,
            beforeprefetch: this.collapseAll,
            beforesync: this.collapseAll,
            update: this.collapseAll,
            scope: this
        });

        this.getView().on({
            expandbody: this.onExpandBody,
            collapsebody: this.onCollapseBody,
            scope: this
        });
    },
    
    rowCmp: null,
    
    getRowCmp: function(hi1PkId) {
    	var me = this;
    	
    	if(hi1PkId == null || hi1PkId == undefined){
    		return this.rowCmp;
    	}else{
    		//if(!this.rowCmp) {
            	
            	var childStore = Ext.create('hi1Child.store',{
    	            filters: [{
    	            	property: 'HI1_ROOT_ID',
    	            	operator: '=',
    	            	value: hi1PkId,
    	            	anyMatch: true,
    	            	dbTable: 'HI1_REQUEST_GRID_VIEW',
    	            	type: 'NUMERIC'
    	             }]
            	});
        	
            	childStore.load();
            	
                this.rowCmp = Ext.create('gridPequenio', {
                	autoScroll: true,
                	height: 150,
                    store: childStore,
                    sm: {singleSelect:true},
                    selModel: { 
                		allowDeselect: false,
                		mode: 'SINGLE',
                		showHeaderCheckbox: true,
                        listeners: {
                            selectionchange: function(sm, selections) {
                            	if(selections.length>0){
                            		gridParent = me;
                            		gridParent.getSelectionModel().deselectAll();
                            		gridParent.getSelectionModel().clearSelections();
                            		
                            		var buttonsToolbar = gridParent.getComponent('hi1GridToolbarButton'+hi1.globalVariables.formOrGrid);
                            		buttonsToolbar.getComponent('hi1HistoricFlowStateViz'+hi1.globalVariables.formOrGrid).setDisabled(false);
                            	}else{
                            		if(!me.getSelectionModel().hasSelection()){
                            			var buttonsToolbar = me.getComponent('hi1GridToolbarButton'+hi1.globalVariables.formOrGrid);
                            			buttonsToolbar.getComponent('hi1HistoricFlowStateViz'+hi1.globalVariables.formOrGrid).setDisabled(true);
                            		}
                            	}
                            }
                        }
                    },
                    hidden: true,
                    renderTo: this.getEl()
                });
                
            /*} else{

            	this.rowCmp.getStore().clearFilter(true);
            	
            	this.rowCmp.getStore().addFilter(
            			Ext.create('Ext.util.Filter',{
        	            	property: 'HI1_ROOT_ID',
        	            	operator: '=',
        	            	value: hi1PkId,
        	            	anyMatch: true,
        	            	dbTable: 'HI1_REQUEST_GRID_VIEW',
        	            	type: 'NUMERIC'
            			})
            	);
            	
            }*/
            return this.rowCmp;
    	}
        
    },
    
    onExpandBody: function(node, record, eNode) {
        var rowBody = Ext.get(eNode).down('.x-grid-rowbody');
        
		//Obtenemos el rowExpander del grid para cerrar las filas expandidas
        var exp = this.getPlugin('rowexpander');
        exp.closeAllExcept(record);
        
        //Creamos un nuevo grid (rowCmp) cada vez que expandimos
        var cmp = this.getRowCmp(record.data.HI1_REQUEST_PK_ID);
        
        //some magic constants to account for scrollbar and padding...
        cmp.setWidth(this.getWidth()*2 - 12 - 20);        
        rowBody.appendChild(cmp.getEl());        
        cmp.setVisible(true);
    },

    onCollapseBody:  function(node, record, eNode) {
    	//Destruimos el componente hijo (rowCmp) al colapsar
    	var rowBody = Ext.get(eNode).down('.x-grid-rowbody');
    	//var store = this.grid.getStore();
    	var cmp = this.getRowCmp(null);
    	cmp.store.proxy.abort();
    	//rowBody.getFirstChild().destroy();
    	cmp.destroy();
    },

    collapseAll: function() {
        var exp = this.getPlugin('rowexpander');
        exp.closeAllExcept(null);
    }
});