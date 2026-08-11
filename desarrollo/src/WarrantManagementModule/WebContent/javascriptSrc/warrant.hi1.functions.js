/**
 * Funcion que nos muestra el panel principal de Hi1
 */

function getHi1MainFormPanel(id, row){
	
	hi1MainPanel = Ext.create('Ext.panel.Panel',{
		id: id + '_warrantModuleHi1Main',
     	layout:'border',
     	items: [    
				//Panel con los 3 elementos
				Ext.create('Ext.panel.Panel',{
					region: 'center',
	            	autoScroll: true,	            	
	            	items: [
	            	        //Panel con los 2 primeros elementos. Formulario del Mandamiento y formulario de HI1
							Ext.create('Ext.panel.Panel',{
								items: [
								        //Datos del Mandamiento Judicial
										Ext.create('front.warrantFormPanel',{
											id: id+'_warrantFormPanel',			                                		
	                                		itemId: 'container_attr_panel',
	                                		attributes: {
	                                			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
											    * se usara para comprobaciones en el combo de sistema de monitorizacion en DGP*/
	                                			formMode: front.globalVariables.formModeView,
	                                			fpId: id,
	                                			module: front.auditVariables.ILC_MODULE
	                                		}
										}),											
				            	        //Formulario de HI1
				            	        Ext.create('front.hi1PanelForm',{
											id: id+'_hi1MainFormPanel',
											listeners: {
									     		beforerender: function(){
									     			//Inicializamos el modo del formulario como creacion
									     			Ext.getCmp(id + '_hi1MainFormPanel').attributes.formMode = front.globalVariables.formModeCreation;
								     				Ext.getCmp(id + '_hi1MainFormPanel' + '_hi1PanelFormCodGrupo').setValue(front.globalVariables.codGrupo);
									     		}
									     	}
				            	        })
				            	  ],
				            	  buttons: {
						    			 xtype: 'toolbar',
						    			 weight: -1,
						    			 items: [
												Ext.create('front.button', {
													id: id+'anadirButtonId',
													text:  front.multilanguage.hi1ControlModule.form.buttonAnadir[front.language],
													formBind: true,
													disabled: false,
													handler : function() {
														if(Ext.getCmp(id + '_hi1MainFormPanel').isValid() == true){
															onButtonAnadirClickedHi1Requests(this, id);
														} else {
															var title = 'INFO';
	    							    					var msgInfo=  'Hay algun campo vacio o invalido.';
	    							    					var windInfo = createWindowInfo(title, msgInfo , id + '_addHi1RequestsWindow', 'info');
	    							    					windInfo.show();														
														}
													}
												})
						    			 ]
									}
							}),
	            	        //Panel con el grid de peticiones a enviar
	            	        Ext.create('Ext.panel.Panel',{	            	        	
	        	            	items: [
			            	        Ext.create('front.hi1RequestsGrid',{
			            	        	id: id + '_gridHi1Requests',
			            	        	title: front.multilanguage.hi1ControlModule.hi1Requestsgrid.titleGrid[front.language],
			            	        	region: 'center',
			            	        	height: warrant.globalVariables.windowsHeight/3,
			            	            selModel: Ext.create('Ext.selection.CheckboxModel', {		
			            		    		mode:'SIMPLE',
			            		    		ignoreRightMouseSelection: true,
			            			        sortable: false,
			            			        checkOnly: false,
			            			        listeners: {
			            			        	selectionchange: function(sm, selections) {
			            			        		var cantidad = this.getStore().getCount();
			            			            	var thisGrid = sm.view.ownerGrid;
			            			            	var buttonsToolbar = thisGrid.getComponent('hi1RequestsPanelToolbar');
			            			            	var sendButton = Ext.getCmp(id + 'sendButtonId');
			            			            	if (selections.length != 0){	
		            			            			buttonsToolbar.getComponent('deleteHi1Requests').setDisabled(false);
		            			            			buttonsToolbar.getComponent('addAdditionalInfo').setDisabled(false);
		            			            			if (selections.length == cantidad){
		            			            				sendButton.setDisabled(false);
		            			            			} else {
		            			            				sendButton.setDisabled(true);
		            			            			}
		            			            			
			            			            	} else {
		            			            			buttonsToolbar.getComponent('deleteHi1Requests').setDisabled(true);
		            			            			buttonsToolbar.getComponent('addAdditionalInfo').setDisabled(true);
		            			            			sendButton.setDisabled(true);
			            			            	}			            			            
			            			        	}
			            			        }
			            				}),
			            				tools:[
		            			            {
		            			                type:'clearFilter',
		            			                tooltip: front.multilanguage.hi1ControlModule.hi1Requestsgrid.filters[front.language],
		            			                handler: function () { 
		            			             	   Ext.getCmp(id + '_gridHi1Requests').filters.clearFilters();		            			             	   
		            			                }
		            			            }
			            			    ],
			            	            dockedItems: [
			            	                          
			            			                  {
			            			                 	itemId : 'hi1RequestsPanelToolbar', 
			            			             	    xtype: 'toolbar',
			            			             	    dock: 'left',
			            			             	    padding: '10 0 0 0',
			            			             	    items: [ 
															//Boton de eliminar peticiones
															Ext.create('front.button',{
																	itemId: 'deleteHi1Requests', 
																	iconCls: 'deleteHiaPetition', 
																	scale: 'large', 
																	disabled: true, 
																	tooltip: front.multilanguage.hi1ControlModule.hi1Requestsgrid.buttonDelete[front.language],
																	handler : function(){
																		var selections = Ext.getCmp(id + '_gridHi1Requests').getSelectionModel().getSelection();
																		var panelPrincipalId = id + '_warrantModuleHi1Main';
																		onButtonDelete(id, selections, panelPrincipalId, id + '_gridHi1Requests');
																    }
															}),    
			            									//Botones de a�adir Informacion Adicional
			            									Ext.create('front.button',{
			            											itemId: 'addAdditionalInfo', 
			            											iconCls:'addAdditionalInfo', 
			            											scale: 'large', 
			            											disabled: true, 
			            											tooltip: front.multilanguage.hi1ControlModule.hi1Requestsgrid.addInfoButton[front.language],
			            											handler : function(){		            											
			            												var panelPrincipalId = id + '_warrantModuleHi1Main';
			            												var panelPrincipal = Ext.getCmp(panelPrincipalId);
			            												var selections = Ext.getCmp(id + '_gridHi1Requests').getSelectionModel().getSelection();
			            												//Formulario de Informacion Adicional
			            												var informacionAdicionalWindow = Ext.create('Ext.window.Window',{
		            									         		    title: front.multilanguage.hi1ControlModule.hi1Requestsgrid.addInfoTitle[front.language],
		            									         		    id: id + '_additionalInfoWindow',
		            									         		    renderTo: panelPrincipalId,
		            									         		    width: '70%',
		            									         		    height: '30%',
		            									         		    closeAction:'destroy',
		            									         		    resizable: false,
		            									         		    maximizable: false,
		            									         		    draggable:false,
		            									         		    monitorResize:true,
		            									         		    layout: 'fit',
		            									         		    bodyPadding: '10%',
		            									         		    closable: true,
		            									         		    items: [
		            									         		         //Llamamos al formulario de informacion Adicional que tenemos en el FrontDAPI		            									         		        
		            									         		         getAdditionalInfoForm(id, selections, id+'_additionalInfoWindow', panelPrincipalId),
		            									         		     ],
		            									         		    listeners: {
		            									         		    	beforeclose: function(panel ,eOpts){
		            									         		    		panelPrincipal.unmask();
		            				      	        	        				},
		            				      	        	        				beforerender:function(panel,eOpts){
		            				      	        	        					panelPrincipal.mask();	      	        	        					
		            				      	        	        				} 
		            									         		    }
			            												});
			            												informacionAdicionalWindow.show();
			            												
			            										    }
			            									})			            		             	            
			            			                      ]
			            			                  }
			            			            ],
										buttons: {
							    			 xtype: 'toolbar',
							    			 weight: -1,
							    			 items: [
													validButton = Ext.create('front.button', {
														 id: id + '_validateButon',
														 text: 'Validar Datos',
														 disabled: false,
														 handler : function()
														 {
															 if(!Ext.getCmp(id + '_warrantFile').isValid()){
																 Ext.getCmp(id + '_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento  </b><img src=images/error.png>');
															 }
															 if(Ext.getCmp(id + '_warrantFormPanel').isValid() && Ext.getCmp(id+'_hi1MainFormPanel').isValid()){			        			        			 
																 var title = 'INFO';
																 var msgInfo=  'El formulario es v&aacute;lido.';
																 //var windInfo = createWindowInfo(title, msgInfo , 'hi1MainPanelForm', front.globalVariables.INFO);
																 var windInfo = createWindowInfo(title, msgInfo , id + '_warrantModuleHi1Main', front.globalVariables.INFO);
																 windInfo.show();
															 } else {
																 var title = 'ERROR';
																 var msgInfo=  'El formulario NO es v&aacute;lido. Hay alg&uacute;n campo que no es correcto o esta vac&iacute;o. ';
																 //var windInfo = createWindowInfo(title, msgInfo , 'hi1MainPanelForm', front.globalVariables.INFO);																 
																 var windInfo = createWindowInfo(title, msgInfo , id + '_warrantModuleHi1Main', front.globalVariables.INFO);
																 windInfo.show();
															 }
														 }
													}),
													Ext.create('front.button', {
														id: id + 'sendButtonId',
														text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.sendButton[front.language],
														//formBind: true,
														disabled: true,
														handler : function(){
															var warrantFormPanel = Ext.getCmp(id + '_warrantFormPanel');
															var topPanelId = id + '_warrantModuleHi1Main';
															if(warrantFormPanel.isValid()){			        			        			 
																var ventanaGuardado = Ext.MessageBox.wait('Guardando peticiones...');
																var index = 0;
																var hi1RequestsGrid = Ext.getCmp(id + '_gridHi1Requests');
																var store = hi1RequestsGrid.getStore();
																
																//Comprobamos si es modo API o no a la hora de generar por un metodo u otro las peticiones.
																if(front.globalVariables.isAPI==='true'){
																	var userCodGrupo = warrantFormPanel.down('*[id$=_idComboUserGroupsWarrant]').value;
																	processAddHi1Request(warrantFormPanel, topPanelId, hi1RequestsGrid,/**/ row.get('WARRANT_PK_ID'), row.get('CSP_ID'), userCodGrupo, id);																	
																}else{
																	//console.log('prueba a�adir hi1');
																	saveHi1RequestsWarrant(row.get('WARRANT_PK_ID'), store, index, id, ventanaGuardado);
																}													
																
																
															 } else {
																 var title = 'ERROR';
																 var msgInfo=  'El formulario NO es v&aacute;lido. Hay alg&uacute;n campo que no es correcto o esta vac&iacute;o. ';
																 //var windInfo = createWindowInfo(title, msgInfo , 'hi1MainPanelForm', front.globalVariables.INFO);
																 var windInfo = createWindowInfo(title, msgInfo , id + '_warrantModuleHi1Main', front.globalVariables.INFO);
																 windInfo.show();
															 }
																												
														}
													})
							    			 ]
										}
			            	        })
			            	   ]
	            	        })
	            	   ]
				}),
     	    	//Panel con la visualizacion del PDF
     	    	Ext.create( 'front.panel.PDF',{
	    			id: id + '_PDF_panel',
	    			region: 'south',
	    			height: '33%',
		        	attributes:{
		        		//Pasamos como parametro el warrant_attach_id
		        		warrant_id: row.get('WARRANT_ATTACHMENT_ID')
		        	}
		        })	
     	],
     	listeners: {
     		beforeRender: function (myForm){
     			/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
				 * correspondiente al boton de Editar*/
				var warrantForm = Ext.getCmp(id+'_warrantFormPanel');
				warrantForm.dockedItems.getAt(0).hide();
     			
     			Ext.getCmp(id + '_idComboTowns').setDisabled(false);
				Ext.getCmp(id + '_idComboCourts').setDisabled(false);
				Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboCSP').setHidden(true);
	  
				//Cargamos los datos del Mandamiento Judicial
				  Ext.Ajax.request({
						url : "LoadWarrantData" ,
						method: 'POST',
						params: {
							warrantPkId: row.get('WARRANT_PK_ID')						
					    },
					    success: function (result, request) {
					    	
					    	var json = doJSON(result.responseText);
					    	var keys = [];
							for(var key in json){
								keys.push(key);
							}

							for(keyPosition in keys){
								var value = json[keys[keyPosition]];
								if (row.data[keys[keyPosition]] == undefined){
									row.data[keys[keyPosition]]=value;
								}
							}
					    	showOriginalWarrantLabel(id, row.get("ORIGINAL_WARRANT_DATE"), id + '_warrantFormPanel');
							
							disableWarrant(id);
							
							Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboCSP').setValue(json.CSP_ID);
					    	
							
							//TODO, cargar tambien el ID del adjunto del mandamiento
							//console.log('valor del adjunto del mandamiento: '+  json.WARRANT_ATTACHMENT_ID);
					    	loadWarrant(id, row.get('WARRANT_PK_ID'), json.COURT_ID, row.get('PROCEDURE_NUMBER'), 
					    			json.PROCEDURE_TYPE_ID, json.CSP_ID, row.get('WARRANT_DOCUMENT_DATE'), json.WARRANT_FILENAME, json.WARRANT_ID_XML, json.COD_GRUPO, json.NUM_REF_INTERNA,
					    			json.WARRANT_ATTACHMENT_ID);
					    		
					    }
				  });
     		}
     	}
     		
     });
	
	return hi1MainPanel;
}

/**
 * Funcion que elimina una peticion del grid de Hi1 del panel principal
 */
function onButtonDelete(id, selections, panelPrincipalId, gridId){
	
	var hi1RequestsGrid = Ext.getCmp(id + '_gridHi1Requests');	//Grid con las peticiones a enviar
	hi1RequestsGrid.getStore().remove(selections);
	
	Ext.getCmp(panelPrincipalId).mask();
	
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_deleteHi1Requests'+'_msgWindow').close();
		Ext.getCmp(panelPrincipalId).unmask();
	};
	var title = "INFO";
	var msg = "Se han borrado las peticiones.";
	var messageWindow = Ext.create('front.customMessageWindow',{
		id: id+'_deleteHi1Requests'+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: panelPrincipalId,
			windType: 'info',
			buttFunc: buttonFunction,
			msgWindowId: id+'_deleteHi1Requests'+'_msgWindow'
		}
	});
	messageWindow.show();
}

/**
 * Funcion en el que obtenemos el panel y el formulario de Informacion Adicional
 */
function getAdditionalInfoForm(id, selections, windowId, panelPrincipalId){
	
	additionalInfo = Ext.create('front.hi1AdditionalInfoForm',{
		id: id +'_additionalForm',
		bodyPadding: 10,
		buttons: [
			     saveButton = Ext.create('front.button', {
					id: id +'_saveButtonId',
					formBind: true,
					text: 'Guardar',
					handler : function(){ 	
						var additionalFormId = id + '_additionalForm';
						var commentsToCsp = Ext.getCmp(additionalFormId+'_commentstextarea').getValue();
						var commentsToAdmin = Ext.getCmp(additionalFormId+'_commentstextareaToAdmin').getValue();
						
						if (ad.actionVariables.ILCEnviarComentarioCsp){	
							if ( commentsToCsp == ""){
								front.Message.slideInfo('ERROR', 'No ha introducido Informacion Adicional.');
							} else {
								for (var i=0;i<selections.length;i++){
									selections[i].set('COMMENTS_TO_CSP', commentsToCsp);
								}								
								Ext.getCmp(windowId).mask();
								//Mensaje de informaci�n
								var buttonFunction =  function(button, event) { 
										Ext.getCmp(id+'_msgInfo'+'_msgSendWindow').close();
										Ext.getCmp(windowId).close();
										Ext.getCmp(panelPrincipalId).unmask();
										//Deseleccionar las seleccionadas
									};
							    var title = "INFO";
								var msg = "Se ha guardado el comentario correctamente. ";
								var messageWindow = Ext.create('front.customMessageWindow2',{
									id: id+'_msgInfo'+'_msgSendWindow',
									attributes:{
										title: title,
										value: msg,
										compId: panelPrincipalId,
										windowId: panelPrincipalId,
										windType: 'info',
										buttFunc: buttonFunction,
										msgWindowId: id+'_msgInfo'+'_msgSendWindow'
									}
								});
								messageWindow.show();		
							}							 
						} else {
							if (commentsToAdmin == "" ){
								front.Message.slideInfo('ERROR', 'No ha introducido Informacion Adicional.');
							} else {
								for (var i=0;i<selections.length;i++){
									selections[i].set('COMMENTS_TO_ADMIN', commentsToAdmin);
									Ext.getCmp(windowId).mask();
									//Mensaje de informaci�n
									var buttonFunction =  function(button, event) { 
											Ext.getCmp(id+'_msgInfo'+'_msgSendWindow').close();
											Ext.getCmp(windowId).close();
											Ext.getCmp(panelPrincipalId).unmask();
											//Deseleccionar las seleccionadas
										};
								    var title = "INFO";
									var msg = "Se ha guardado el comentario correctamente. ";
									var messageWindow = Ext.create('front.customMessageWindow2',{
										id: id+'_msgInfo'+'_msgSendWindow',
										attributes:{
											title: title,
											value: msg,
											compId: panelPrincipalId,
											windowId: panelPrincipalId,
											windType: 'info',
											buttFunc: buttonFunction,
											msgWindowId: id+'_msgInfo'+'_msgSendWindow'
										}
									});
									messageWindow.show();
								}
							}
						}
												
						
					}
			     })
			     //Se elimina el boton y en su lugar se habilita el tooltip close de la ventana.
//			     ,
//			     cancelButton = Ext.create('front.button', {
//						id: id +'_cancelButtonId',
//						text: 'Cancelar',
//						handler : function(){ 	
//							Ext.getCmp(windowId).close();
//							Ext.getCmp(panelPrincipalId).unmask();
//						}
//			     })
			 ]
	});
	
	return additionalInfo;
}

/**
 * Funcion que guarda las peticiones que cuelgan del Mandamiento Judicial
 */
function saveHi1RequestsWarrant(warrantId, store, index, id, ventanaGuardado){
	
	//console.log('save request prueba saveHi1Requests');
	var hi1RequestsData = [];
	var storeProcesadas = [];
	var hi1RequestsGrid = Ext.getCmp(id + '_gridHi1Requests');
	
	var warrantFormId = id + '_warrantFormPanel';
	var warrantFormPanel = Ext.getCmp(warrantFormId);
	
	//TODO revisar que la funcion no se este utilizando en otro lugar
	//frontFunctionSaveHi1RequestsAPI( warrantId, store, index, id, ventanaGuardado, hi1RequestsData, warrantFormPanel, hi1RequestsGrid, storeProcesadas );
	
	//FIXME FCG habilitamos este código que ejecutaremos solamente para añadir una peticion en modo GAITA a un mandamiento
	var record = store.getAt(index);
	var num = store.getCount();
	var processingHasFailed = false;
	var hi1RequestId = '';
	var hi1RequestsData = [];
	var idMainPanel = id + '_warrantModuleHi1Main';
	var userCodGrupo = Ext.getCmp(id + '_idComboUserGroupsWarrant');

	var comboCsp = Ext.getCmp(id + '_idComboCSPWarrant');
	var cspId = comboCsp.getValue();
	var isOmv = checkCspsIsOMV(comboCsp.getSelectedRecord().data.CSP_STANDARD);
	
	var liidFormat = record.get('LIID_FORMAT');
	var manualLiid = null;
	
	if(liidFormat == 2){
		manualLiid = record.get('MANUAL_LIID');
	}
	
	Ext.Ajax.request({
		url: '/FrontDAPI/SaveHi1Request',
		submitEmptyText: false,
		method: 'POST',
		params: {
			'START_DATE': record.get('START_DATE'),
			'END_DATE': record.get('END_DATE'),
			'START_HOUR': record.get('START_HOUR'),
			'END_HOUR': record.get('END_HOUR'),
			'CSP_ID': cspId, 
			'CODIGO_GRUPO': userCodGrupo.value,
			'CONNECTED_USER_NAME': front.globalVariables.connectedUserName,
			'USER_ROLE_NAME': front.globalVariables.userRoleName,
			'WARRANT_ID_HIDDEN': warrantId,
			'COMMENTS_TO_CSP': record.get('COMMENTS_TO_CSP'),
			'COMMENTS_TO_ADMIN': record.get('COMMENTS_TO_ADMIN'),
			'HI1_REQUEST_TYPE_ID': record.get('HI1_REQUEST_TYPE_ID'),
			'INTERCEPTION_MODE_ID': record.get('INTERCEPTION_MODE_ID'),
			'INTERCEPTION_CRITERIA_ID': record.get('INTERCEPTION_CRITERIA_ID'),
			'HI1_PRIORITY_ID': record.get('HI1_PRIORITY_ID'),
			'HI1_DELIVERY_AUDIO_TYPE_ID': record.get('HI1_DELIVERY_AUDIO_TYPE'),
			'INPUT_FIELD_VALUE': record.get('INPUT_FIELD_VALUE'),
			'NETWORK_ID': record.get('NETWORK_ID'),
			'COUNTRY_ID': record.get('COUNTRY_ID'),
			'LIID_FORMAT': liidFormat,
			'MANUAL_LIID': manualLiid,
			'NIV': record.get('NIV')
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			,user_HNode_PkId: front.globalVariables.adHierarchyNodeId
		},
		success: function (result, request){
			var json = doJSON(result.responseText);
			if (json.success){
				hi1RequestId = getParametro(json.parametros, 'hi1RequestId').valor;
				hi1RequestsData.push(getParametro(json.parametros, 'hi1RequestId').valor);
				//Auditamos la accion de CREAR una petici�n	de HI1
				callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.generateReq);
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=La peticion con id: '+hi1RequestId+' se ha guardado correctamente',
					method: 'POST'
				});
			} else {
				processingHasFailed = true;
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=La peticion no se ha guardado correctamente',
					method: 'POST'
				});
			}
		}, 
		failure: function (result, request){
			processingHasFailed = true;
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=La peticion no se ha guardado correctamente',
				method: 'POST'
			});
		}, 
		callback: function(result, request){
			if (processingHasFailed == false){
				//Todo ha salido bien tenemos que generar el archivo XML
				if (ad.actionVariables.MJConfirmarPetIlc){
					//Si el usuario es Administrador generamos el archivo
					Ext.Ajax.request({
						url: 'SendHi1FileFromWarrantModule',
						method: 'POST',
						waitMsg : 'Generando Archivo...',
						timeout: 90000,
						params:{
							hi1_request_id: hi1RequestId,
							is_omv: isOmv						
						},
						success: function (result,request) {					
						  var json = doJSON(result.responseText);
			    		  if(json.success){
			    			  var generatedFile = getParametro(json.parametros, "generatedFile").valor;
			    			  var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
			    			  //Auditamos la peticion
			   			  	  switch (record.get('HI1_FILE_TYPE_ID')){
			   			  		case 1:
			   			  			callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.confirmReq);
			   			  			break;
			   			  		case 2:
			   			  			callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.confirmPro);
			   			  			break;
			   			  		case 3:
			   			  			callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.confirmCes);
			   			  			break;
			   			  	  }
			    			  Ext.Ajax.request({
			    				url : 'WriteLog?error_info=info&mensaje=Se ha guardado el archivo. Nombre del archivo: '+fileName,
								method: 'POST'
			    			  });				    			  
			    		  } else {
			    			  processingHasFailed = true;
			    			  Ext.Ajax.request({								
			    				url : 'WriteLog?error_info=error&mensaje=Se ha generado un error al generar el archivo.',
								method: 'POST'
			    			  });
			    		  }
						},
						failure: function (result,request) {	    	
							processingHasFailed = true;
							Ext.Ajax.request({								
								url : 'WriteLog?error_info=error&mensaje=Se ha generado un error al generar el archivo.',
								method: 'POST'
							});						    	 		
						},
						callback: function (result, request){
							if (processingHasFailed == false) {
								index++;
								if (index<num){
									saveHi1RequestsWarrant(warrantId, store, index, id, ventanaGuardado);
								} else {
									ventanaGuardado.close();
									//Se han enviado todas las peticiones					
									var title = 'INFO';
									var msgInfo = 'Se han enviado todas las peticiones.';
									var windInfo = createWindowInfo(title, msgInfo , idMainPanel, 'info');
									windInfo.show();
									//Limpiar Formulario
									reloadHi1MainFormPanelForWarrantModule(id);
								}
							} else {
								ventanaGuardado.close();
								var title = 'ERROR';
								var msgError = 'No se han podido enviar las peticiones.';
								var windError = createWindowInfo(title, msgError , idMainPanel, 'error');
								windError.show();
							}
						}	
					});
				} else {
					//Si el usuario no es Administrador
					index++;
					if (index<num){
						saveHi1RequestsWarrant(warrantId, store, index, id, ventanaGuardado);
					} else {
						ventanaGuardado.close();
						//Se han enviado todas las peticiones					
						var title = 'INFO';
						var msgInfo = 'Se han guardado todas las peticiones correctamente.';
						var windInfo = createWindowInfo(title, msgInfo , idMainPanel, 'info');
						windInfo.show();
						//Limpiar Formulario
						reloadHi1MainFormPanelForWarrantModule(id);
					}
				}
			} else {
				// Hacemos rollback de peticiones Hi1
				doRollbackHi1Requests(hi1RequestsData, warrantId);
				// Ha habido algun error en el guardado de las peticiones
				ventanaGuardado.close();
				var title = 'ERROR';
				var msgError = 'No se han podido guardar las peticiones.';
				var windError = createWindowInfo(title, msgError , idMainPanel, front.globalVariables.ERROR);
			    windError.show();
			}
		}
	});	
}



/**
*funcion que comprueba si un mandamiento contiene altas de hi1
*/
function checkIfContainsAltas(warrant_pk_id, btn){
	
	Ext.Ajax.request({
		url : '/Hi1ControlModule/CheckIfWarrantContainsAltas',
		method: 'POST',
		params: {
    		'warrant_pk_id' : warrant_pk_id,
		},
		timeout: 90000,
		success: function (result,request)
    		{
			
        },
        failure: function(form, action) {	
        	return false;        
        },
        callback: function(Opts,success, response){
        	var json = doJSON(response.responseText);
        	if(json.success){
        		var param = getParametro(json.parametros, "containsAlta").valor;
				if(param === 'true'){
					btn.setDisabled(false);
				}else{
					btn.setDisabled(true);
				}
        	}
        	
        }
    });
	
}

