/**
 * Definicion del grid para el m�dulo de MAndamientos Judiciales 
 **/

Ext.define('warrant.Grid', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			plugins: Ext.create('Ext.grid.filters.Filters',{
				pluginId: 'warrantPluginGridId'+warrant.globalVariables.formOrGrid,
				menuFilterText : 'Filtros'}), //plugin para filtrar
			id: 'warrantGridId'+warrant.globalVariables.formOrGrid,
			tabIndex: 'warrantGridId'+warrant.globalVariables.formOrGrid,
		    anchor:'100% 100%',
		    collapsible: false,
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
				mode: 'MULTI',
				showHeaderCheckbox: true,
		        listeners: {
		            selectionchange: function(sm, selections) {
		            	var thisGrid = sm.view.ownerGrid;
		            	var buttonsToolbar = thisGrid.getComponent('warrantGridToolbarButton'+warrant.globalVariables.formOrGrid);
		            	var row = Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).getSelection()[0];
		            	//Habilitamos los botones solo si hay seleccionada una peticion
		            	if (selections.length === 1 && buttonsToolbar != null){
		            		buttonsToolbar.getComponent('warrantNewRequestsCd'+warrant.globalVariables.formOrGrid).setDisabled(false);
		            		buttonsToolbar.getComponent('addHi1Requests'+warrant.globalVariables.formOrGrid).setDisabled(false);
		            		if(row.get('ORIGINAL_WARRANT_DATE') != null){
			            		buttonsToolbar.getComponent('warrantModuleOriginalWarrant' + warrant.globalVariables.formOrGrid).setDisabled(true);
		            		} else {
			            		buttonsToolbar.getComponent('warrantModuleOriginalWarrant' + warrant.globalVariables.formOrGrid).setDisabled(false);
		            		}
		            		if(ad.actionVariables.MJCopiarPeticionesILC){
		            			checkIfContainsAltas(row.get('WARRANT_PK_ID'), me.down('component[itemId/="hi1CopyRequestButton"]'));
		            		}
		            	} else {
		            		buttonsToolbar.getComponent('warrantNewRequestsCd'+warrant.globalVariables.formOrGrid).setDisabled(true);
		            		buttonsToolbar.getComponent('addHi1Requests'+warrant.globalVariables.formOrGrid).setDisabled(true);
		            		buttonsToolbar.getComponent('warrantModuleOriginalWarrant' + warrant.globalVariables.formOrGrid).setDisabled(true);
		            		me.down('component[itemId/="hi1CopyRequestButton"]').setDisabled(true);
		            		
		            	}
		            	
		            	if(selections.length > 0 && buttonsToolbar != null){
		            		me.down('component[itemId/="warrantConfirmationButton"]').setDisabled(false);

		            	}else{
		            		me.down('component[itemId/="warrantConfirmationButton"]').setDisabled(true);
		            	}
		            	
		            }
		        }
		    }),
//			columns:[
//			{
//				text: "Original Recibido",
//				dataIndex: 'ORIGINAL_WARRANT_DATE',
//				sortable: true,
//				align: 'center',
//				hidden: false,
//				autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				filter: {
//					dbTable: 'WARRANTS_GRID_VIEW',
//	            	type: 'boolean',	
//	            	noText: 'No',
//	            	yesText: 'Si',
//	            	defaultValue: null
//		        },
//			    renderer: function(value, metadata, record, rowIndex, colIndex, store)
//				{
//			    	//Comprobamos el valor de la fecha para devolver en el grid un si, en caso de que sea distinto de nulo, si no, devolveremos un no
//					var originalWarrant = 'No';
//					if(record.get('ORIGINAL_WARRANT_DATE')!=null){
//						originalWarrant = 'Si';
//					}
//					return originalWarrant;
//				}
//			},        
//			{
//			     text: "C&oacute;digo del Mandamiento",
//			     dataIndex: 'WARRANT_ID_XML',
//			     sortable: true,
//			     align:'center',
//			     //flex: 1,
//			     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				 hidden: false,
//			     filter: {
//			    	 dbTable: 'WARRANTS_GRID_VIEW',
//			    	 type: 'frontFilterString'
////			    	 type: 'string',
////						fieldType: 'string',
////			            itemDefaults: {
////			                emptyText: ''
////			            }
//			     }
//			 },
//			 {
//			     text: "Juzgado",
//			     dataIndex: 'COURT_DESC',
//			     sortable: true,
//			     align:'center',
//			     //flex: 1,
//			     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				 hidden: false,
//			     filter: {
//			    	dbTable: 'WARRANTS_GRID_VIEW',
//			    	type: 'frontFilterString'
////			    	type: 'string',
////					fieldType: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            }
//			     },
//			     renderer: function(value, metadata, record, rowIndex, colIndex, store)
//	 			 {
//	 				var court = record.get('COURT_DESC');				
//	 				metadata.tdAttr = 'data-qtip="'+court+'" ';
//	 				return value;
//	 			 }
//			 },
//			 {
//				text: "C&oacute;digo de Grupo",
//				dataIndex: 'READABLE_COD_GRUPO',
//				sortable: true,
//				align: 'center',
//				//flex: 1, //Eliminamos la propiedad flex porque da problemas en la cabecera al mostrar la columna. Ocurre al estar configurado el parametro hidden a true
//				autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				hidden: false,
//				filter:  {
//					dbTable: 'WARRANTS_GRID_VIEW',
//					type: 'frontFilterString'
////					type: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            }
//		        }
//			},
//	 	    {
//				text: "Operadora",
//				dataIndex: 'CSP_SHOW',
//				sortable: true,
//				align: 'center',
//				hidden: false,
//				autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				filter:  {
//					dbTable: 'WARRANTS_GRID_VIEW',
//					type: 'frontFilterString'
////					type: 'string',
////					fieldType: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            }
//		        },
//		        renderer: function(value, metadata, record, rowIndex, colIndex, store)
//	 			{
//	 				var cspShow = record.get('CSP_SHOW');				
//	 				metadata.tdAttr = 'data-qtip="'+cspShow+'" ';
//	 				return value;
//	 			}
//			},
//			{
//	 	        text: "Fecha del Mandamiento",
//	 	        dataIndex: 'WARRANT_DOCUMENT_DATE',
//	 	        xtype: 'datecolumn',
//	 	        sortable: true,
//	 	        align:'center',
//	 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			hidden: false,
//	 	        format: 'd/m/Y',
//	 	        filter: {
//	 	        	dbTable: 'WARRANTS_GRID_VIEW',
//	 	        	type: 'date',
//	 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	        }
//	 	    },
//	 		{
//	 	        text: "Fecha de creaci\u00F3n en el Sistema",
//	 	        dataIndex: 'WARRANT_CREATION_DATE',
//	 	        xtype: 'datecolumn',
//	 	        sortable: true,
//	 	        align:'center',
//	 	        width: 220,
//	 			hidden: true,
//	 	        format: 'd/m/Y H:i:s',
//	 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 	        filter: {
//	 	        	dbTable: 'WARRANTS_GRID_VIEW',
//	 	        	type: 'date',
//	 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	        }
//	 	    },
//	 		{
//	 	        text: "Fecha de recepci\u00F3n del Mandamiento",
//	 	        dataIndex: 'ORIGINAL_WARRANT_DATE',
//	 	        xtype: 'datecolumn',
//	 	        sortable: true,
//	 	        align:'center',
//	 	        width: 220,
//	 			hidden: true,
//	 	        format: 'd/m/Y H:i:s',
//	 	        autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 	        filter: {
//	 	        	dbTable: 'WARRANTS_GRID_VIEW',
//	 	        	type: 'date',
//	 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
//	 	        }
//	 	    },
//			{
//	 			text: "N\u00ba de Procedimiento",
//	 			dataIndex: 'PROCEDURE_NUMBER',
//	 			sortable: true,
//	 			align: 'center',
//	 			hidden: false,
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			filter: {
//	 				dbTable: 'WARRANTS_GRID_VIEW',
//	 				type: 'frontFilterString'
////	 				type: 'string',
////					fieldType: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            } 	        
//	 	        }
//	 		},
//			 {
//			     text: "Tipo de procedimiento",
//			     dataIndex: 'PROCEDURE_TYPE_DESC',
//			     sortable: true,
//			     align:'center',
//			     autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//				 hidden: false,
//			     filter: {
//			    	dbTable: 'WARRANTS_GRID_VIEW',
//			    	type: 'frontFilterString'
////			    	type: 'string',
////					fieldType: 'string',
////		            itemDefaults: {
////		                emptyText: ''
////		            }
//			     },
//			     renderer: function(value, metadata, record, rowIndex, colIndex, store)
//	 			 {
//	 				var procType = record.get('PROCEDURE_TYPE_DESC');				
//	 				metadata.tdAttr = 'data-qtip="'+procType+'" ';
//	 				return value;
//	 			 }
//			 },			 
//	 		{
//	 			text: "Tipo de peticiones",
//	 			dataIndex: 'WARRANT_REQUEST_TYPE_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			hidden: false,
//	 			filter:  {
//	 				dbTable: 'WARRANTS_GRID_VIEW',
//	 				type: 'list',
//			     	options: [[1,'CD'], [2,'ILC'], [3,'CD+ILC']]	
//	 	        },
//	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store) {
//	 	        	var requestType = record.get('WARRANT_REQUEST_TYPE_NAME');
//	 	        	value = requestType;
//	 	        	return value;
//	 	        }
//	 		},
//	 		{
//	 			text: "Estado",
//	 			dataIndex: 'WARRANT_STATE_ID',
//	 			sortable: true,
//	 			align: 'center',
//	 			autoSizeColumn : true, // ACTUALIZADO para el ticket 4839
//	 			hidden: false,
//	 			filter:  {
//	 				dbTable: 'WARRANTS_GRID_VIEW',
//	 				type: 'list',
//			     	options: [[1,'Pendiente'], [2,'Pte. Por Rechazo'],[3, 'Tramitado']]	 	            
//	 	        },
//	 	        renderer: function(value, metadata, record, rowIndex, colIndex, store) {
//	 	        	var stateValue = record.get('WARRANT_STATE_NAME');
//	 	        	value = stateValue;
//	 	        	return value;
//	 	        }
//	 		}	 	    
//	 	    ],
		columns : getWarrantGridColumns(),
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
		             	   reloadGridByComponentId('warrantGridId'+warrant.globalVariables.formOrGrid);
		                }
		            },
		            {
		                type:'clearFilter',
		                tooltip: 'Limpiar filtros',
		                handler: function () { 
		             	   Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).filters.clearFilters();
		             	  reloadGridByComponentId('warrantGridId'+warrant.globalVariables.formOrGrid);//Cargamos de nuevo los datos para mostrar solo los correspondientes a esa pagina
		                }
		            }
		        ],
			dockedItems: [
	                  {
	                 	itemId : 'warrantGridToolbarButton'+warrant.globalVariables.formOrGrid, 
	             	    xtype: 'toolbar',
	             	    dock: 'left',
	             	    padding: '10 0 0 0',
	             	    items: [ 
	             	            //Bot�n para la visualizacion del Mandamiento Judicial
	             	            /*Se sustituye el boton para a�adir la funcionalidad en la funcion doble click de la fila*/

	             	            //Boton para a�adir solicitudes de Conservacion de Datos
	             	            Ext.create('front.button',{
	             	            	itemId:'warrantNewRequestsCd'+warrant.globalVariables.formOrGrid, 
	             	            	iconCls:'newCdRequestButton', 
	             	            	scale: 'large', 
	             	            	disabled: true, 
	             	            	tooltip: front.multilanguage.warrantModule.grid.buttonAddHia[front.language],
	             	            	hidden: !ad.actionVariables.MJAnadirPetCd,
	             	            	handler : function()
	             	            	{
	             	            		var row = Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).getSelection()[0];
	             	            		
	             	            		//Modifica la validacion del numero de mandamiento
	             	            		var tipoPeticion = row.get('WARRANT_REQUEST_TYPE_NAME');
	             	            		
		          						  if(tipoPeticion != 'ILC'){
		        							  front.globalVariables.validatorModifier = front.globalVariables.ModuleId;
		        						  }
		        						  else{
		        							  front.globalVariables.validatorModifier = front.auditVariables.ILC_MODULE;
		        						  }
	             	            		
	             	            		var gridId = 'warrantGridId'+warrant.globalVariables.formOrGrid;
	             	            		var grid = Ext.getCmp(gridId);
	             	            		var warrantPkId = row.get('WARRANT_PK_ID');
	             	            		var isCorrectLea = false;
	             	            		var editingUserName = '';
	             	            		/*Comprobamos si hay algun usuario editando la peticion actualmente*/
	             	            		Ext.Ajax.request({
	             	            			url : "GetWarrantEditingUser" ,
	             	            			method: 'POST',
	             	            			params: {
	             	            				warrant_pk_id: warrantPkId,
	             	            				userName: front.globalVariables.userName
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
	             	            					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al editar cambiar el usuario propietario&audit=false',
	             	            					method: 'POST'
	             	            				});  
	             	            			}, 
	             	            			callback: function(result,request){
	             	            				//0003115: Se puede añadir una petición a un LEA que no le corresponde
	             	            				var warrantPkId = row.get('WARRANT_PK_ID');

	             	            				//Comprobamos que con el LEA del mandamiento se puedan realizar peticiones de Conservacion de Datos.
	             	            				Ext.Ajax.request({
	             	            					url : "CheckLEAModuleId" ,
	             	            					method: 'POST',
	             	            					params: {
	             	            						warrantPkId: warrantPkId
	             	            					},
	             	            					success: function(result,request){
	             	            						var json = doJSON(result.responseText);

	             	            						if(json.success)
	             	            						{
	             	            							var moduleId = getParametro(json.parametros, "leaModuleId");
	             	            							if(moduleId.valor.indexOf(front.auditVariables.CD_MODULE) > 0 || moduleId.valor.indexOf(0) > 0){
	             	            								isCorrectLea = true;
	             	            							}
	             	            						}

	             	            					},
	             	            					failure: function (result,request){
	             	            						Ext.Ajax.request({
	             	            							url : 'WriteLog?error_info=error&mensaje=ERROR al consultar Module_Id del LEA del Mandamiento Judicial.&audit=false',
	             	            							method: 'POST'
	             	            						});  
	             	            					},
	             	            					callback: function(result,request){
	             	            						//Comprobamos si se ha encontrado algun usuario
	             	            						if(isCorrectLea && (editingUserName === '')){	
	             	            							front.globalVariables.LEAcomboModuleId = front.auditVariables.CD_MODULE;
	             	            							updateWarrantEditUser(warrantPkId);    	   							    									
	             	            							var dynamicId = Ext.id() + '_ventanaCD';
	             	            							//Definir la ventana donde se ver�n los datos del Mandamiento Judicial
	             	            							Ext.create('Ext.window.Window',{
	             	            								id: dynamicId,
	             	            								title: 'A&ntilde;adir Solicitudes de Conservaci&oacute;n de Datos',
	             	            								closeAction:'destroy',
	             	            								width: '95%',
	             	            								height: '95%',
	             	            								renderTo: grid.up('panel').id,
	             	            								resizable: false,
	             	            								maximizable: false,
	             	            								draggable:false,
	             	            								monitorResize:true,
	             	            								layout: 'border',
	             	            								closable : true,
	             	            								attributes: {
	             	            									warrantPkId: row.get('WARRANT_PK_ID')
	             	            								},
	             	            								items: [
	             	            								        Ext.create('drPanel', {
	             	            								        	id: dynamicId + '_warrantPetitionsForm',
	             	            								        	region: 'center',
	             	            								        	header: false,
	             	            								        	attributes: {
	             	            								        		fpId: dynamicId,
	             	            								        		onButtonClickedFunction : onButtonGuardarClicked,
	             	            								        		module: front.auditVariables.CD_MODULE,
	             	            								        		formToAddId: '',
	             	            								        		formDateId: '',
	             	            								        		gridId: '',
	             	            								        		formMode: warrant.globalVariables.formModeCreation,
	             	            								        		gridCompHeight: warrant.globalVariables.windowsHeight/3,
	             	            								        		/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
	             	            								        		 * se usara para comprobaciones en el combo de sistema de monitorizacion en DGP*/
	             	            								        		warrantFormMode: warrant.globalVariables.formModeView

	             	            								        	}
	             	            								        }),
	             	            								        Ext.create('front.panel.PDF', {
	             	            								        	id: dynamicId + '_PDF_panel',
	             	            								        	region: 'south',
	             	            								        	height: '25%',
	             	            								        	attributes:{
	             	            								        		warrant_id: row.get('WARRANT_ATTACHMENT_ID')
	             	            								        	}
	             	            								        })                            		                		            
	             	            								        ],       
	             	            								        listeners:{
	             	            								        	beforeclose: function(window,eOpts){  		                        	         			    	
	             	            								        		grid.unmask();
	             	            								        		updateWarrantEditUser(warrantPkId);  
	             	            								        		grid.getStore().load();
	             	            								        	},
	             	            								        	beforerender:function(window,eOpts){
	             	            								        		/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
	             	            												 * correspondiente al boton de Editar*/
	             	            												var warrantForm = Ext.getCmp(dynamicId+'_warrantPanelForm');
	             	            												warrantForm.dockedItems.getAt(0).hide();
	             	            								        		grid.mask();     	         					
	             	            								        	},
	             	            								        	afterRender: function(window,eOpts){   
	             	            								        		loadWarrantByRow(Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).getSelection()[0],window,dynamicId);
	             	            								        	}
	             	            								        }
	             	            							}).show();
	             	            						} else if(!isCorrectLea) {
	             	            							var title = 'INFO';
	             	            							var msgInfo=  'El Sistema de Monitorizaci&oacute;n de este Mandamiento Judicial no admite peticiones de Conservaci&oacute;n de Datos.';
	             	            							var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.INFO);
	             	            							windInfo.show();
	             	            						} else {
	             	            							var title = 'ALERTA';
	             	            							var msgInfo=  'No se puede realizar esta acci&oacute;n. El Mandamiento esta siendo modificada por el usuario: ' +editingUserName.valor;
	             	            							var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.WARNING);
	             	            							windInfo.show();							    						
	             	            						}															
	             	            					}
	             	            				});													
	             	            			}

	             	            		});

	             	            	}
	             	            }
	             	            ),
	             	            //Boton a�adir peticiones ILC
	             	            Ext.create('front.button',{
	             	            	itemId:'addHi1Requests'+warrant.globalVariables.formOrGrid, 
	             	            	iconCls:'addHi1Requests', 
	             	            	scale: 'large', 
	             	            	disabled: true, 
	             	            	tooltip: front.multilanguage.warrantModule.grid.buttonAddHi1[front.language],
	             	            	hidden: !ad.actionVariables.MJAnadirPetIlc,
	             	            	handler : function()
	             	            	{
	             	            		
	             	            		//Ventana donde se visualizar� el panle principal de Hi1, con sus formularios y su grid
	             	            		//Definir la ventana donde se ver�n los datos del Mandamiento Judicial
	             	            		
	             	            		var row = Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).getSelection()[0];
	             	            		
	             	            		//Modifica la validacion del numero de mandamiento
	             	            		var tipoPeticion = row.get('WARRANT_REQUEST_TYPE_NAME');
	             	            		
		          						  if(tipoPeticion != 'ILC'){
		        							  front.globalVariables.validatorModifier = front.globalVariables.ModuleId;
		        						  }
		        						  else{
		        							  front.globalVariables.validatorModifier = front.auditVariables.ILC_MODULE;
		        						  }
	             	            		
	             	            		var id = Ext.id();
	             	            		var gridId = 'warrantGridId'+warrant.globalVariables.formOrGrid;
	             	            		var grid = Ext.getCmp(gridId);                         			
	             	            		var warrantPkId = row.get('WARRANT_PK_ID');
	             	            		var cspId = row.get('CSP_ID');
	             	            		var procNumber = row.get('PROCEDURE_NUMBER');
	             	            		var isCorrectLea = false;
	             	            		var editingUserName = '';
	             	            		/*Comprobamos si hay algun usuario editando la peticion actualmente*/
	             	            		Ext.Ajax.request({
	             	            			url : "GetWarrantEditingUser" ,
	             	            			method: 'POST',
	             	            			params: {
	             	            				warrant_pk_id: warrantPkId,
	             	            				userName: front.globalVariables.userName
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
	             	            					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al editar cambiar el usuario propietario&audit=false',
	             	            					method: 'POST'
	             	            				});  
	             	            			}, 
	             	            			callback: function(result,request){
	             	            				//0003115: Se puede añadir una petición a un LEA que no le corresponde
	             	            				var warrantPkId = row.get('WARRANT_PK_ID');
	             	            				//Comprobamos que con el LEA del mandamiento se puedan realizar peticiones de ILC.
	             	            				Ext.Ajax.request({
	             	            					url : "CheckLEAModuleId" ,
	             	            					method: 'POST',
	             	            					params: {
	             	            						warrantPkId: warrantPkId
	             	            					},
	             	            					success: function(result,request){
	             	            						var json = doJSON(result.responseText);

	             	            						if(json.success)
	             	            						{
	             	            							var moduleId = getParametro(json.parametros, "leaModuleId");
	             	            							if(moduleId.valor.indexOf(front.auditVariables.ILC_MODULE) > 0 || moduleId.valor.indexOf(0) > 0){
	             	            								isCorrectLea = true;
	             	            							}
	             	            						}
	             	            					},
	             	            					failure: function (result,request){
	             	            						Ext.Ajax.request({
	             	            							url : 'WriteLog?error_info=error&mensaje=ERROR al consultar Module_Id del LEA del Mandamiento Judicial.&audit=false',
	             	            							method: 'POST'
	             	            						});  
	             	            					},
	             	            					callback: function(result,request){
	             	            						//Comprobamos si se ha encontrado algun usuario
	             	            						if(isCorrectLea && (editingUserName === '')){
	             	            							updateWarrantEditUser(warrantPkId);
	             	            							front.globalVariables.LEAcomboModuleId = front.auditVariables.ILC_MODULE;	             	            							
	             	            							
	             	            							if(!checkValidatorConditions(cspId, procNumber))
	             	            							{
	             	            								var title = front.multilanguage.warrant.window.titleWarning[front.language];
	             	            								var msg = front.multilanguage.warrant.window.textInfoWindowProcValidator[front.language];
	             	            								
	             	            								createMsgWindow(title, msg, gridId, front.windowsType.warning);
	             	            							}
	             	            							else{
		             	            							Ext.create('Ext.window.Window',{
		             	            								title: front.multilanguage.warrantModule.grid.buttonAddHi1[front.language],
		             	            								id: id + '_addHi1RequestsWindow',
		             	            								closeAction:'destroy',
		             	            								width: '95%',
		             	            								height: '95%',
		             	            								renderTo: grid.up('panel').id,
		             	            								resizable: false,
		             	            								maximizable: false,
		             	            								draggable:false,
		             	            								monitorResize:true,
		             	            								layout: 'fit',
		             	            								items: [
		             	            								        getHi1MainFormPanel(id, row)
		             	            								        ],
		             	            								        listeners: {
		             	            								        	beforeRender: function(){
		             	            								        		grid.mask();
		             	            								        	}, 
		             	            								        	beforeclose: function() {
		             	            								        		Ext.getCmp(id + '_gridHi1Requests').getStore().removeAll();	  
		             	            								        		grid.unmask();
		             	            								        		updateWarrantEditUser(warrantPkId);  
		             	            								        		grid.getStore().load();  		
		             	            								        	}
		             	            								        }               		    
		             	            							}).show();
	             	            							}
	             	            							
	             	            						}else if(!isCorrectLea){
	             	            							var title = 'INFO';
	             	            							var msgInfo=  'El Sistema de Monitorizaci&oacute;n de este Mandamiento Judicial no admite peticiones de Intervenci&oacute;n.';
	             	            							var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.INFO);
	             	            							windInfo.show();

	             	            						}else{
	             	            							var title = 'ALERTA';
	             	            							var msgInfo=  'No se puede realizar esta acci&oacute;n. El Mandamiento esta siendo modificada por el usuario: ' +editingUserName.valor;
	             	            							var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.WARNING);
	             	            							windInfo.show();
	             	            						}
	             	            					}
	             	            				});}
	             	            		});
	             	            	}
	             	            }),
	             	            //Bot�n para marcar el Original del Mandamiento Recibido  		
	             	            Ext.create('front.button',{
	             	            	itemId:'warrantModuleOriginalWarrant' + warrant.globalVariables.formOrGrid,
	             	            	iconCls:'gridButtonOriginalWarrant', 
	             	            	scale: 'large', 
	             	            	disabled: true,
	             	            	tooltip: 'Marcar mandamiento original recibido',
	             	            	hidden: !ad.actionVariables.MJMarcarOriginal,
	             	            	handler : function()
	             	            	{
	             	            		var gridId = 'warrantGridId'+warrant.globalVariables.formOrGrid;
	             	            		var row = Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).getSelection()[0];
	             	            		var editingUserName = '';
	             	            		//Verificamos si hay algun usuario modificando la peticion
	             	            		Ext.Ajax.request({
	             	            			url : "GetWarrantEditingUser" ,
	             	            			method: 'POST',
	             	            			params: {
	             	            				warrant_pk_id: row.get('WARRANT_PK_ID'),
	             	            				userName: front.globalVariables.userName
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
	             	            					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al editar cambiar el usuario propietario&audit=false',
	             	            					method: 'POST'
	             	            				});  
	             	            			},
	             	            			callback: function (reuslt, request){

	             	            				if (editingUserName === ''){
	             	            					markOriginalWarrant(row.get('WARRANT_PK_ID'), gridId);
	             	            				} else {

	             	            					var title = 'ALERTA';
	             	            					var msgInfo=  'No se puede realizar esta acci&oacute;n. El Mandamiento esta siendo modificada por el usuario: ' +editingUserName.valor;
	             	            					var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.WARNING);
	             	            					windInfo.show();

	             	            				}
	             	            			}
	             	            		});	
	             	            	}
	             	            }),
	                    	    Ext.create('front.button', {
             		            	itemId:'hi1CopyRequestButton', 
             		        		iconCls:'gridButtonCopyHi1Warrant', 
             		        		scale: 'large', 
             		        		disabled: true,
             		        		tooltip: 'Copiar petici&oacute;n',
             		        		cls: 'warrant.grid.button.btnCopyRequest',
             		        		hidden: false,
             		        		handler : function() {
             		        			var row = Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).getSelection()[0];
            							
             		        			//Modifica la validacion del numero de mandamiento
             		        			var tipoPeticion = row.get('WARRANT_REQUEST_TYPE_NAME');
	             	            		
		          						  if(tipoPeticion != 'ILC'){
		        							  front.globalVariables.validatorModifier = front.globalVariables.ModuleId;
		        						  }
		        						  else{
		        							  front.globalVariables.validatorModifier = front.auditVariables.ILC_MODULE;
		        						  }
             		        			
             		        			
             		        			var warrantPkId = row.get('WARRANT_PK_ID');
            							
             		        			var wind = copyWarrantHi1RequestWindow(warrantPkId, me);
                        				wind.show();
             		        		}
	                            }),
	                            
	                            /* Boton para la confirmacion de peticiones de varios Mandamientos */
	                    	    Ext.create('front.button', {
             		            	itemId:'warrantConfirmationButton', 
             		        		iconCls:'gridButtonWarrantConfirmation', 
             		        		scale: 'large', 
             		        		disabled: true,
             		        		tooltip: front.multilanguage.warrantModule.grid.buttonWarrantConfirmation[front.language],
             		        		cls: 'warrant.grid.btn.WarrantConfirmation',
             		        		hidden: (!ad.actionVariables.MJConfirmarPetCd && !ad.actionVariables.MJConfirmarPetIlc) ? true : false,
             		        		handler : function() {
	             	            		var gridId = 'warrantGridId'+warrant.globalVariables.formOrGrid;
	             	            		var rows = Ext.getCmp(gridId).getSelection();   
	             	            		
	             	            		confirmWarrantConfirmation(rows, gridId, front.globalVariables.userName);
             		        		}
	                            })
	             	            
	             	            //FCG INI TODO FIXME
	             	            /*0002901: REQ-0009 (C.D.): Copiar Peticiones a partir de una dada
	             	             * Se deja en espera este ticket que ser� necesario continuar m�s adelante*/
	             	            //Boton para copiar las peticiones del mandamiento.
//	             	            , Ext.create('front.button',{
//	             	            	//itemId:'warrantModuleOriginalWarrant' + warrant.globalVariables.formOrGrid,
//	             	            	itemId:'copy.warrat.button',
//	             	            	iconCls:'gridButton_copyWarrant', 
//	             	            	scale: 'large', 
//	             	            	//disabled: true,
//	             	            	tooltip: front.multilanguage.warrantModule.grid.buttonCopyWarrant[front.language],
//	             	            	hidden: !ad.actionVariables.ADActionCopyWarrantRequests,
//	             	            	handler : function(button){
//	             	            			//grid -> me
//	             	            			var record = me.getSelection()[0];
//	             	            			openCopyWarrantWindow(me, record, '85%', '85%');
//	             	            		}
//	             	            	})
	             	            	//FCG FIN

	             	            ]
	                  // Se terminan los dockedItems
	                  }],
			  /*Se modificado la funcionalidad de ver datos del mandamiento para el evento dobleClick en lugar de usar un boton.*/  
			  listeners:{
				  beforeRender: function(){
					  agregarUnidadEspecialidad(me, 'READABLE_COD_GRUPO');
				  },
				  rowdblclick: function(grid, record, trElement, rowIndex, evt){				//Evento del doble click en el grid
					  //Marcamos la fila seleccionada para no perdir el checkbox tras hacer dobleclick
					  grid.getSelectionModel().select(rowIndex);	    		
					  if(ad.actionVariables.MJVisualizarPeticiones){
						  var row = Ext.getCmp('warrantGridId'+warrant.globalVariables.formOrGrid).getSelection()[0];
						  /** ticket -- 0002956*/
						  var tipoPeticion = row.get('WARRANT_REQUEST_TYPE_NAME');

						  //Ponemos un IF ya que en CNP no tenemos distincion por MODULO
						  if(front.globalVariables.organization === 'GC'){
							  if(tipoPeticion != 'ILC'){
								  front.globalVariables.LEAcomboModuleId = front.auditVariables.CD_MODULE;
							  }else{
								  front.globalVariables.LEAcomboModuleId = front.auditVariables.ILC_MODULE;
							  }
						  }
						  
						//Modifica la validacion del numero de mandamiento 
						  if(tipoPeticion != 'ILC'){
							  front.globalVariables.validatorModifier = front.globalVariables.ModuleId;
						  }
						  else{
							  front.globalVariables.validatorModifier = front.auditVariables.ILC_MODULE;
						  }
						  
						  var gridId = 'warrantGridId'+warrant.globalVariables.formOrGrid;
						  var grid = Ext.getCmp(gridId);
						  var windowId = gridId+'_datosMandamiento';
						  var warrantPkId = row.get('WARRANT_PK_ID');
						  var id = Ext.id();

						  var editingUserName = '';
						  /*Comprobamos si hay algun usuario editando la peticion actualmente*/
						  Ext.Ajax.request({
							  url : "GetWarrantEditingUser" ,
							  method: 'POST',
							  params: {
								  warrant_pk_id: warrantPkId,
								  userName: front.globalVariables.userName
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
									  url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al editar cambiar el usuario propietario&audit=false',
									  method: 'POST'
								  });  
							  }, 
							  callback: function(result,request){
								  //Comprobamos si se ha encontrado algun usuario
								  if(editingUserName === '' ){
									  updateWarrantEditUser(warrantPkId);    								    					
									  //Definir la ventana donde se ver�n los datos del Mandamiento Judicial
									  Ext.create('Ext.window.Window',{
										  title: front.multilanguage.warrantModule.confirmForm.titleWindow[front.language]+": "+row.get('WARRANT_ID_XML'),
										  id: id,
										  closeAction:'destroy',
										  width: '98%',
										  height: '98%',
										  renderTo: grid.up('panel').id,
										  resizable: false,
										  maximizable: false,
										  draggable:false,
										  monitorResize:true,
										  layout: 'border',
										  attributes: {
											  warrantPkId: row.get('WARRANT_PK_ID')
										  },
										  items: [
										          //Va a tener 3 elementos
										          //El formulario con los datos
										          Ext.create('Ext.panel.Panel',{
										        	  region: 'center',
										        	  //height: '67%',
										        	  height: '100%',
										        	  overflowY: 'auto',
										        	  layout: 'border',
										        	  
										        	  items: [					        	          
										        	          Ext.create('Ext.panel.Panel',{
										        	        	  region: 'north',
										        	        	  height: '33%',
										        	        	  overflowY: 'auto',
										        	        	  constraintTo: id,
										        	        	  resizable: true,
													        	  resizeHandles:'s',
										        	        	  items: [
									        	        	          getWarrantDataPanel(row, gridId, windowId, id),
									        	        	         
								        	        	          ]
										        	          }),
										        	          //Pasamos el itemId del grid de mandamientos
										        	          //Las dos pesta�as con los dos grids
										        	          getRequestsPanel(this.id, warrantPkId, grid.up('panel').id, grid.itemId)
										        	       ]
										          }),						   
//										          //Visualizacion del Mandamiento
										          Ext.create( 'front.panel.PDF',{
										        	  id: gridId+'_PDF_panel',										        	  
										        	  region: 'south',
										        	  constraintTo: id,
										        	  resizable: true,
										        	  resizeHandles:'n',
										        	  height: '33%',
										        	  attributes:{
										        		  //Pasamos como parametro el warrant_attach_id
										        		  warrant_id: row.get('WARRANT_ATTACHMENT_ID')
										        	  } 
										          })                               		                		            
										          ],       
										          listeners:{
										        	  beforeclose: function(window,eOpts){  		                        	         			    	
										        		  grid.unmask();
										        		  updateWarrantEditUser(warrantPkId);  
										        		  grid.getStore().load();
										        	  },
										        	  beforerender:function(window,eOpts){
										        		  grid.mask();
										        	  }
										          }
									  }).show();


								  } else {
									  var title = 'ALERTA';
									  var msgInfo=  'No se puede realizar esta acci&oacute;n. El Mandamiento esta siendo modificada por el usuario: ' +editingUserName.valor;
									  var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.WARNING);
									  windInfo.show();					    						
								  }															
							  }
						  });
					  }
				  }
			  }	
		});
		me.callParent(arguments);
	}
});

/*Funcion utilizada para recargar el grid cuya id pasamos como parametro*/
function reloadGridByComponentId(gridId){

	Ext.getCmp(gridId).store.load();
}