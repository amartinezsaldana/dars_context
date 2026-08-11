Ext.define('rdhi.GridPreAltas', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
	var me = this;
		Ext.apply(me, {
			plugins: Ext.create('Ext.grid.filters.Filters',{
				pluginId: 'rdhiPluginPreAltaGridId'+preAltas.globalVariables.formOrGrid,
				menuFilterText : 'Filtros',
				emptyText: ''}), //plugin para filtrar
			id: 'gridPreAltasId'+preAltas.globalVariables.formOrGrid,
			title: 'Solicitudes de Pre-Alta',
			//tabIndex: 'rdhiGridId',
		    anchor:'100% 100%',
		    collapsible: false,
		    loadMask: true,
		    //autoScroll: true,
			bodyPadding: 10,
			/*Utilizamos la propiedad enableTextSelection, para permitir a los
			usuarios seleccionar texto de las filas del grid*/
			viewConfig: {
			    enableTextSelection: true
			},
			emptyText: 'No hay datos para mostrar',	
			selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
				allowDeselect: true,
				mode: 'SINGLE',
				showHeaderCheckbox: false,
		        listeners: {
		        	select: function(comp, record, index){
		        		var buttonsToolbar = me.up('panel').getComponent('rdhiGridPreAltasToolbarButton'+preAltas.globalVariables.formOrGrid);
		        		buttonsToolbar.getComponent('rdhiGridGenerateDocButton'+preAltas.globalVariables.formOrGrid).setDisabled(false);
	            		
		        		//Boton de generacion de prealtas a partir de excel.
		        		if(record.getData().PREALTA_STATE_NAME != preAltas.globalVariables.prealtaCompleta && record.getData().PREALTA_STATE_NAME != preAltas.globalVariables.prealtaRechazada){
		        			buttonsToolbar.getComponent('prealta.excel.generation.button').setDisabled(false);
		        		}else{
		        			buttonsToolbar.getComponent('prealta.excel.generation.button').setDisabled(true);
		        		}
	            		
		        		var gridPreAltaReq = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid);
		        		gridPreAltaReq.setDisabled(false);
		        		gridPreAltaReq.store.clearFilter(true);

		        		var userName = null;
		        		var editable = 'true';
		            	Ext.Ajax.request({
		            		url: '/FrontDAPI/LockItemEditUser',
		            		method: 'POST',
		            		params: {
		            			'pre_alta_id' : record.data.PREALTA_ID,
		                		'module_id': front.auditVariables.PREALTA_MODULE,
		                		'connected_user': front.globalVariables.userName
		            		},
		                    success: function(result, request) {       	
		                    	var json = doJSON(result.responseText);
		                    	if(json.success)
		            			{	
		                    		//Recuperamos los parametros de control.
		                    		userName = getParametro(json.parametros, "editUserName").valor;
		                    		editable = getParametro(json.parametros, "editable").valor;
		                    		
		                    		Ext.Ajax.request({
		            					url : 'WriteLog?error_info=info&mensaje=Se ha verificado correctamente el editing user de la preAlta&audit=false',
		            					method: 'POST'
		            				});  
		                    		
		            			}else{
		            				Ext.Ajax.request({
		            					url : 'WriteLog?error_info=error&mensaje=ERROR al verificar el editing user de las Pre-Altas',
		            					method: 'POST'
		            				});
		            			}
		                    }, failure: function (result, request){
		                    	Ext.Ajax.request({
	            					url : 'WriteLog?error_info=error&mensaje=ERROR al verificar el editing user de las Pre-Altas',
	            					method: 'POST'
	            				});
		                    }, callback: function (result, request){
		                    	if(editable != null && editable === 'false'){		                    		
		                    		//Mostramos una ventana al usuario informando que hay otro usuario editando:
		                    		 var title = 'ALERTA';
		                    		 var msgInfo=  'No se puede visualizar los datos. La petici&oacute;n esta siendo modificada por el usuario: ' +userName +'. Intentelo m&aacute;s tarde o contacte con el usuario.';
		    			    		 var infoMsg = createWindowInfo(title, msgInfo , me.up('panel').up('panel').id, front.globalVariables.WARNING);
		    			    		 infoMsg.show();
		    			    		 //Deshabilitamos el grid inferior.
		    			    		 gridPreAltaReq.setDisabled(true);		                    		
		                    	}
		                    	gridPreAltaReq.getStore().load({
	    	            	        params: {
	    	            	        	'prealta_pk_id': record.data.PREALTA_PK_ID
	    	            	        }
	    	            		});
		                    }
		            	});
		        		
		        	},
		            beforedeselect: function(comp, record, index){
		            	var buttonsToolbar = me.up('panel').getComponent('rdhiGridPreAltasToolbarButton'+preAltas.globalVariables.formOrGrid);
	            		buttonsToolbar.getComponent('rdhiGridGenerateDocButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
	            		//Boton de generacion de prealtas a partir de excel.
	            		buttonsToolbar.getComponent('prealta.excel.generation.button').setDisabled(true);
	            		var gridPreAltaReq = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid);
	            		gridPreAltaReq.store.removeAll();
	            		gridPreAltaReq.store.clearFilter(true);
	            		gridPreAltaReq.setDisabled(false);
	            		
	            		//Deshabilitar el boton
	            		
	            		releaseLockEditUser(record.data.PREALTA_ID,front.auditVariables.PREALTA_MODULE,'desde el modulo de Pre-Altas al editar la peticion de HIA con id: ');
	            		
		            }
		        }
			}),
		    columns:[     
				{
					text: "ID",
					dataIndex: 'PREALTA_ID',
					sortable: true,
					align: 'center',
					//flex: 1,
					width: '25%',
					dbTable: 'PREALTAS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
					filter: {
						type: 'frontFilterString'
//			        	type: 'string',
//			            itemDefaults: {
//			                emptyText: ''
//			            }
			        }
				},
				{
				    text: "Estado",
				    dataIndex: 'PREALTA_STATE_NAME',
				    sortable: true,
				    align:'center',
					hidden: false,
				    dbTable: 'PREALTAS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
				    //flex: 2,
				    width: '25%',
				    filter: {
				    	type: 'list',
				    	options: [['Pendiente','Pendiente'],['Completa','Completa'],['Rechazada','Rechazada']]
				    }
				},
				{
				    text: "Fecha de creaci\u00F3n",
				    dataIndex: 'CREATION_DATE',
				    xtype: 'datecolumn',
				    sortable: true,
				    align:'center',
					hidden: false,
				    dbTable: 'PREALTAS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
				    //flex: 2,
				    width: '25%',
				    format: 'd/m/Y H:i:s',
				    filter: {
				    	type: 'date',
				    	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
				    }
				},
				{
				    text: "C\u00F3digo de grupo",
				    dataIndex: 'COD_GRUPO',
				    sortable: true,
				    align:'center',
					hidden: false,
				    dbTable: 'PREALTAS', //Indica la tabla de la base de datos en la que tenemos que consultar para ordenar el grid
				    //flex: 1,
				    width: '25%',
				    filter: {
				    	type: 'frontFilterString'
//				    	type: 'string',
//				    	itemDefaults: {
//			                emptyText: ''
//			            }
				    }
				},
		    ],
		    listeners:{
	         	   beforeRender: function(grid){
						  agregarUnidadEspecialidad(grid,'COD_GRUPO');
	         	   }
		        },
		    tools:[
	           {
	               type:'refresh',
	               tooltip: 'Actualizar',
	               handler: function () {
	            	   var grid = Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid); 
	            	   var gridPreAltaReq = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid);
	            	   gridPreAltaReq.store.removeAll();
	            	   gridPreAltaReq.store.clearFilter(true);
	            	   //Liberamos el EDITING_USER de la preAlta generada
	            	   if(grid.getSelection()[0] != null &&  grid.getSelection()[0] != undefined){
	            		   var rowData = grid.getSelection()[0].data;
	            		   releaseLockEditUser(rowData.PREALTA_ID,front.auditVariables.PREALTA_MODULE,'desde el modulo de Pre-Altas al editar la peticion de HIA con id: ');
	            	   }    			   
	       			   //recargamos el grid
	            	   grid.store.load();
	               }
	           },
	           {
	               type:'clearFilter',
	               tooltip: 'Limpiar filtros',
	               handler: function () { 
	            	   var grid = Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid);
	            	   var gridPreAltaReq = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid);
	            	   gridPreAltaReq.store.removeAll();
	            	   gridPreAltaReq.store.clearFilter(true);
	            	   //Liberamos el EDITING_USER de la preAlta generada
	            	   if(grid.getSelection()[0] != null &&  grid.getSelection()[0] != undefined){
	            		   var rowData = grid.getSelection()[0].data;
	            		   releaseLockEditUser(rowData.PREALTA_ID,front.auditVariables.PREALTA_MODULE,'desde el modulo de Pre-Altas al editar la peticion de HIA con id: ');
	            	   }	            	  
	       			   //recargamos el grid.
	            	   grid.filters.clearFilters();
	            	   grid.store.load();	            	  
	               }
	           }
	       ]
		});
		me.callParent(arguments);
	}
});

Ext.define('rdhi.GridPreAltaReqs', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
	var me = this;
		Ext.apply(me, {
			plugins: Ext.create('Ext.grid.filters.Filters',{
				pluginId: 'rdhiPluginGridPreAltaReqId'+preAltas.globalVariables.formOrGrid,
				menuFilterText : 'Filtros',
				emptyText: ''}), //plugin para filtrar
			id: 'gridPreAltaReqId'+preAltas.globalVariables.formOrGrid,
			title: 'Peticiones de la Pre-Alta',
			//tabIndex: 'rdhiGridPreAltaReqId',
		    anchor:'100% 100%',
		    //width: '70%',
		    collapsible: false,
		    loadMask: true,
		    //autoScroll: true,
		    //region: 'center',
			bodyPadding: 10,
			/*Utilizamos la propiedad enableTextSelection, para permitir a los
			usuarios seleccionar texto de las filas del grid*/
			viewConfig: {
			    enableTextSelection: true
			},
			emptyText: 'No hay datos para mostrar',	
			selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
				allowDeselect: true,
				mode: 'SIMPLE',
				showHeaderCheckbox: true,
		        listeners: {
		            selectionchange: function(sm, selections) {
		            	var cantidad = this.getStore().getCount();
		            	var thisGrid = sm.view.ownerGrid;
		            	var buttonsToolbar = thisGrid.up('panel').getComponent('rdhiGridPreAltasRequestToolbarButton'+preAltas.globalVariables.formOrGrid);
		            	if (selections.length != 0 && buttonsToolbar != null){	
		            		var longitud = selections.length;
		            		if (longitud > 1){
		            			//Implementar la logica para los botones de seleccion multiple
		            			var pendientes = 0;
		            			var rechazadas = 0;

		            			for(var i=0;i<longitud;i++){
		            				if (selections[i].getData().PREALTA_REQUEST_STATE_ID === preAltas.globalVariables.prealtaRequestPendiente){
		            					pendientes++;
		            				} else if (selections[i].getData().PREALTA_REQUEST_STATE_ID === preAltas.globalVariables.prealtaRequestRechazada){
		            					rechazadas++;
		            				}
		            			}
		            			// Si entre las seleccionadas hay alguna rechazada
		            			if (rechazadas != 0){	
		            				if (pendientes !=0 ){
		            					// Si entre las seleccionadas hay alguna rechazada y alguna pendiente
		            					buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            			buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            			//Si hemos seleccionado todas aunque haya rechazadas
				            			if (selections.length === cantidad){
				            				buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			} else {
				            				buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            			}
		            				} else {
		            					//Si entre las seleccionadas son todas rechazadas
		            					buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            			buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            			buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            			
		            				}
			            		//Si entre las seleccionadas no hay ninguna rechazada
		            			} else {
		            				if (pendientes !=0){
		            					//Si entre las seleccionadas hay alguna pendiente
		            					buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			if (selections.length === pendientes && pendientes === cantidad){
				            				//Si lo que hemos seleccionado es igual a la cantidad de records que hay
					            			buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			} else {
				            				buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            			}
		            				} 
		            			}	
		            		} else {
		            			//Si solo seleccionamos una y solo hay una de
			            		if (selections.length === cantidad){
			            			//Si la seleccionada es la unica que existe
			            			if (selections[0].getData().PREALTA_REQUEST_STATE_ID == preAltas.globalVariables.prealtaRequestPendiente){
				            			//Si la que seleccionamos esta en estado PENDIENTE
				            			buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            		} else {
				            			//Si la que seleccionamos esta en cualquier otro estado
				            			buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
					            		buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(true);		        
					            		buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            		}
			            		} else {
			            			//Si la seleccionada NO es la unica que existe
			            			if (selections[0].getData().PREALTA_REQUEST_STATE_ID == preAltas.globalVariables.prealtaRequestPendiente){
				            			//Si la que seleccionamos esta en estado PENDIENTE
				            			buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(false);
				            			buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            		} else {
				            			//Si la que seleccionamos esta en cualquier otro estado
				            			buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
					            		buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(true);		        
					            		buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
				            		}
			            		}		
		            		}
		            	} else {
		            		buttonsToolbar.getComponent('rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
		            		buttonsToolbar.getComponent('rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid).setDisabled(true);		        
		            		buttonsToolbar.getComponent('rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid).setDisabled(true);
		            	}
		            }
		        }
			}),
		    columns: getPreAltaGridColumns(),
		    tools:[
	           {
	               type:'refresh',
	               tooltip: 'Actualizar',
	               handler: function () {
	            	   Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).store.load();
	               }
	           },
	           {
	               type:'clearFilter',
	               tooltip: 'Limpiar filtros',
	               handler: function () { 
	            	   var grid = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid); 
	            	   grid.filters.clearFilters();
	            	   grid.store.load();        	   
	               }
	           }
	       ]
		});
		me.callParent(arguments);
	}
});

function getGridPreAltas(compId){
	defaultStore = Ext.create('rdhi.storePreAltas',{});
	
	gridPreAltas = Ext.create('rdhi.GridPreAltas', {
		store: defaultStore,
		attributes:{
			fpId: compId
		},
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'rdhiGridPreAltaPagId'+preAltas.globalVariables.formOrGrid,
		    store: defaultStore,
		    displayInfo: true
		})
	});
	
	return gridPreAltas;
}

function getGridPreAltaReq(compId){
	storePreAltaReq = Ext.create('rdhi.StoreVisualizacionPreAltaRequest',{});
	
	gridPreAltaReq = Ext.create('rdhi.GridPreAltaReqs', {
		store: storePreAltaReq,
		attributes:{
			fpId: compId
		}//,
//		bbar: Ext.create('Ext.PagingToolbar', {
//			id:'rdhiGridPreAltaReqPagId'+preAltas.globalVariables.formOrGrid,
//			store: storePreAltaReq,
//		    displayInfo: true
//	   })
	});
	
	return gridPreAltaReq;
}

function getGridPreAltaReqId(){
	return 'gridPreAltaReqId'+preAltas.globalVariables.formOrGrid;
}

function getGridPreAltaId(){
	return 'gridPreAltasId'+preAltas.globalVariables.formOrGrid;
}