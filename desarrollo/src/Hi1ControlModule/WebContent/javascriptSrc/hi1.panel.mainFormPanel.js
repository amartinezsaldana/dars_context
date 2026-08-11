/** 
 * Definicion del formulario principal RDHI 
 **/

Ext.define('hi1MainFormPanel', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			title: 'Solicitud de Interceptaci&oacute;n de Datos',
			anchor:'100% 100%',
			fieldDefaults: {
				labelAlign: 'top',
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: 10,
			//atributos utilizados para almacenar los ids de los formularios de input field que a�adimos.
			attributes:{
				formToAddId:'', 
				formDateId:'',
				gridId:'',
				formMode:front.globalVariables.formModeView
			},
			// Items TOTALES del FORMULARIO DE HI1 
			 items: [			    	 	
					 //Nuevos datos del Mandamiento Judicial
					 Ext.create('front.warrantFormPanel',{
						id: me.id+'_warrantFormPanel',
						bodyPadding: 10,
                		itemId: 'container_attr_panel',
                      	attributes: {
							/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
							* se usara para comprobaciones en el combo de sistema de monitorizacion en DGP*/
                      		formMode: me.attributes.formMode,
							fpId: me.id,
							module: front.auditVariables.ILC_MODULE
                         }
					 }),	
			    	 // Formulario.
			    	 //	Lo separamos por una parte los DATOS DE LA PETICION y por otro lado los 3 datos hidden: 
			    	 // ADDITIONAL_ATTACHMENT_ID, WARRANT_ATTACHMENT_ID, WARRANT_ID_HIDDEN
			    	 	{ 
				        	xtype: 'form',
				        	id: me.id+'_formWithoutFile',
				        	items:
				        		[
									//Formulario de HI1
									Ext.create('front.hi1PanelForm',{
										id: me.id+'_hi1MainFormPanel'
									}),
					        		{
					        			 xtype: 'numberfield',
					        			 id: me.id+'_warrantAttachmentId',
					        			 name: 'WARRANT_ATTACHMENT_ID',
					        			 labelSeparator : "",
					        			 hidden: true,
					        			 allowBlank: false
					        		 },		        		 
					        		 /*Campo oculto que utilizaremos para almacenar el valor del mandamiento que queremos filtrar */
					        		 {
					        			 xtype: 'numberfield',
					        			 id: me.id+'_warrantIdHidden',
					        			 name: 'WARRANT_ID_HIDDEN',
					        			 labelSeparator : "",
					        			 hidden: true,
					        			 allowBlank: true
					        		 }
								]
			    	 	},
			    	 	//Formulario de informacion adicional
			    	 	Ext.create('front.hi1AdditionalInfoForm',{
			    			id: me.id + '_additionalForm'
			    	 	})
			    	],
			 buttons: {
    			 xtype: 'toolbar',
    			 weight: -1,
    			 itemId: 'botonera_hi1',
    			 items: [

    			        /* Boton del formulario */
						validButton = Ext.create('front.button', {
							id: me.id+'_validateButon',
							text: 'Verificar Datos',
							disabled: false,
							handler : function()
							{
								if(!Ext.getCmp(me.id+'_warrantFile').isValid()){
									Ext.getCmp(me.id+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento  </b><img src=images/error.png>');
								}	
								if(Ext.getCmp(me.id).isValid()){
						
									var title = 'INFO';
									var msgInfo = 'El formulario es v&aacute;lido puede continuar con la petici&oacute;n.';
									var windInfo = hi1CreateWindowInfo(title, msgInfo , me.id, front.globalVariables.INFO);
									windInfo.show();
								}									
						
							}
						}),
						//Boton para abrir la ventana de creacion de incidencias a partir de una peticion de conservacion de datos.
						incButton = Ext.create('front.button',{
							text: 'Nueva Incidencia',
							tooltip: 'Crear una incidencia sobre la petici&oacute;n',			        		
							itemId: 'sgi.create.button',
							hidden: true,
							handler : function()
							{
								var grid = Ext.getCmp(me.attributes.gridId);				        		
								var selGridRecord = grid.getSelectionModel().getSelection()[0].data;

								openSgiWindowOnModule(grid.up('panel').up(), sgi.incTypes.inc_ilc, selGridRecord.HI1_REQUEST_PK_ID);
							}
						}),
						//Boton para mostrar las incidencias relacionadas con la peticion
						showIncButton = Ext.create('front.button',{
							text: 'Ver Incidencias',
							tooltip: 'Mostrar las incidencias de la petici&oacute;n',			        		
							itemId: 'sgi.showIncidences',
							hidden: true,
							handler : function()
							{		
								//La variable grid se refiere al componente gridView
								var grid = Ext.getCmp(me.attributes.gridId);				        		
								var selGridRecord = grid.getSelectionModel().getSelection()[0].data;
								var renderCmp = grid.up('panel').up();

    							sgi.openIncidenceWindowHI1(renderCmp, selGridRecord.HI1_REQUEST_PK_ID, false);
							}
						}),
						
						sendButton = Ext.create('front.button', {
							id: me.id+'sendButtonId',
							text: 'Enviar',
							formBind: true,
							hidden: true,
							disabled: false,
							handler : function()
								{ 	
									sendRequest(me.id);
								}
							}),						
					     confirmEditButton = Ext.create('front.button', {
					        	 id: me.id+'_confirmEditButtonId',
					        	 text: 'Aceptar',
					        	 formBind: true,
					        	 disabled: false,
					        	 hidden: true,
					        	 handler : function(button, event)
					        	 { 	
					        		 var selGridRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0].data;
					        		 //Llamamos a la funcion que actualizara los datos de la peticion en BBDD
					        		 /*comprobamos si los valores iniciales del formulario han sido cambiados,
									 si es asi realizaremos la llamada al servlet que actualizara los datos del formulario. */
					        		 if(me.isDirty()){
					        			 /*Cuando confirmemos editar una peticion tendremos que cambiar el valor del campo oculto 
			  							 'prev_status', para no revertir a su valor inicial que pasar� a ser pendiente de revisi�n.*/
					        			 //si se hace aqu� y la edici�n falla, se quedar�a la petici�n en "editando" hasta que se inicie sesion nuevamente
					        			 //Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(0);
					        			 editRequest(me.id, selGridRecord);
					        		 }else{
					        			 var title = 'INFO';
				        				 var msgInfo = 'No se han modificado los datos de la petici&oacute;n.';				        				 
				        				 var windInfo = createWindowInfo(title, msgInfo , me.up('window').id, front.globalVariables.INFO);
				        				 windInfo.show();
					        		 }	
					        	 }
					         }),
					         editButton = Ext.create('front.button',{
					        	 id: me.id+'_editButton',
					        	 text: 'Editar',
					        	 hidden: true,
					        	 handler: function(button, event){
					        		 
					        		 var selectRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0];
					        		 var editingUserName = '';
				        		 
					        		 var userName = null;
						        	 var editable = 'true';
						        	 Ext.Ajax.request({
		        							url : "/WarrantManagementModule/GetWarrantEditingUser" ,
		        							method: 'POST',
		        							params: {
		        								warrant_pk_id: selectRecord.data.WARRANT_PK_ID,
		        								userName: front.globalVariables.userName
		        							},
		        							success: function(response){			
		        								var json = doJSON(response.responseText);			
		        								if(json.success){
		        									editingUserName = getParametro(json.parametros, "editingUserName");
		        								}
		        							},
		        							failure: function (response){	
		        								Ext.Ajax.request({
		        									url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
		        									method: 'POST'
		        								}); 
		        							}, 
		        							callback: function(result,request){
		        								if(editingUserName === ''){	
					        					 //Comprobamos si algun usuario esta editando el Mandamiento Judicial
					        					 Ext.Ajax.request({
									            		url: '/FrontDAPI/LockItemEditUser',
									            		method: 'POST',
									            		params: {
									            			'hi1RequestPkId' : selectRecord.data.HI1_REQUEST_PK_ID,
									                		'module_id': front.auditVariables.ILC_MODULE,
									                		'connected_user': front.globalVariables.userName
									            		},
					        							success: function(response){			
					        								var json = doJSON(response.responseText);			
					        								if(json.success){
					        									//Recuperamos los parametros de control.
									                    		userName = getParametro(json.parametros, "editUserName").valor;
									                    		editable = getParametro(json.parametros, "editable").valor;
					        								}
					        							},
					        							failure: function (response){	
					        								Ext.Ajax.request({
					        									url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
					        									method: 'POST'
					        								}); 
					        							}, 
					        							callback: function(result,request){

									        				 //Comprobamos si se ha encontrado algun usuario
					        								if(editable != null && editable === 'false'){		                    		
									                    		
									                    		//Mostramos una ventana al usuario informando que hay otro usuario editando:
									                    		var title = 'INFO';
						        			        			 var msgInfo=  'La petici&oacute;n esta siendo modificada por el usuario: ' +userName;
						        			        			 var windInfo = hi1CreateWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.INFO);
						        			        			 windInfo.show();
									    			    		 //Deshabilitamos el grid inferior.                   		
									                    	}else{									        				
									        					 makeEditableHi1(me, selectRecord.data.HI1_FILE_TYPE_ID);
									        					 makeEditable(me);
									        					 disableWarrant(me.id);									        					 
									        					 //Ext.getCmp(me.id+'_warrantFile').button.enable();
									        					 Ext.getCmp(me.id+'_resetWarrantFileButtonId').setDisabled(true);
				 
									        					 editButton.setHidden(true);
									        					 confirmEditButton.setHidden(false);
									        					 validButton.setHidden(false);
									        					 validButton.enable();
									        					 
									        					 /*Almacenamos en un campo oculto el estado anterior de la peticion*/
									        					 Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(selectRecord.data.HI_STATE_ID);
									        					 actualizarHi1State(selectRecord.data.HI1_REQUEST_PK_ID, front.globalVariables.hiStateEditando);
									        					 
									        				 }
					        							}
						        				 });
								        	 }
											else{
												var title = 'ALERTA';
					        					 var msgInfo=  'No se puede realizar esta acci&oacute;n. El mandamiento judicial esta siendo modificado por el usuario: ' +editingUserName.valor;
					        					 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
					        					 windInfo.show();
											}
							}
						});
		
					        	 }
		   			         }),
		   			      aceptChangeForRefusedButton = Ext.create('front.button', {
					        	 id: me.id+'_aceptChangeForRefusedButtonId',
					        	 text: front.multilanguage.hi1ControlModule.form.aceptChangeForRefusedButton[front.language],
					        	 cls:'hi1.form.hi1MainFormPanel.btn.btnAceptarCambios',
					        	 formBind: true,
					        	 disabled: false,
					        	 hidden: true,
					        	 handler : function(button, event)
					        	 { 	
					        		 var selGridRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0].data;
					        		 if(me.isDirty()){
					        			 modifyRefusedRequest(me.id, selGridRecord);
					        		 }else{
					        			 var title = 'INFO';
				        				 var msgInfo = 'No se han modificado los datos de la petici&oacute;n.';				        				 
				        				 var windInfo = createWindowInfo(title, msgInfo , me.up('window').id, front.globalVariables.INFO);
				        				 windInfo.show();
					        		 }	
					        	 }
					         }),
		   			         //Boton para modificar una peticion rechazada por la operadora
		   			         changeForRefusedButton = Ext.create('front.button',{
					        	 id: me.id+'_modifyRefusedButton',
					        	 text: front.multilanguage.hi1ControlModule.form.changeForRefusedButton[front.language],
					        	 cls:'hi1.form.hi1MainFormPanel.btn.btnModificarRechazado',
					        	 hidden: true,
					        	 handler: function(button, event){
					        		 
					        		var selectRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0];
					        		var editingUserName = '';
					        		var userName = null;
					        		var editable = 'true';
					        		Ext.Ajax.request({
		        							url : "/WarrantManagementModule/GetWarrantEditingUser" ,
		        							method: 'POST',
		        							params: {
		        								warrant_pk_id: selectRecord.data.WARRANT_PK_ID,
		        								userName: front.globalVariables.userName
		        							},
		        							success: function(response){			
		        								var json = doJSON(response.responseText);			
		        								if(json.success){
		        									editingUserName = getParametro(json.parametros, "editingUserName");
		        								}
		        							},
		        							failure: function (response){	
		        								Ext.Ajax.request({
		        									url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
		        									method: 'POST'
		        								}); 
		        							}, 
		        							callback: function(result,request){
		        								if(editingUserName === ''){	
									            	Ext.Ajax.request({
									            		url: '/FrontDAPI/LockItemEditUser',
									            		method: 'POST',
									            		params: {
									            			'hi1RequestPkId' : selectRecord.data.HI1_REQUEST_PK_ID,
									                		'module_id': front.auditVariables.ILC_MODULE,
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
									            					url : 'WriteLog?error_info=info&mensaje=Se ha verificado correctamente el editing user de hi1&audit=false',
									            					method: 'POST'
									            				});  
									                    		
									            			}else{
									            				Ext.Ajax.request({
									            					url : 'WriteLog?error_info=error&mensaje=ERROR al verificar el editing user de las hi1',
									            					method: 'POST'
									            				});
									            			}
									                    }, failure: function (result, request){
									                    	Ext.Ajax.request({
								            					url : 'WriteLog?error_info=error&mensaje=ERROR al verificar el editing user de las Pre-Altas',
								            					method: 'POST'
								            				});
									                    }, callback: function (success, request, result){
									                    	
									                    	if(editable != null && editable === 'false'){		                    		
									                    		Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(0);
									                    		//Mostramos una ventana al usuario informando que hay otro usuario editando:
									                    		var title = 'INFO';
						        			        			 var msgInfo=  'La petici&oacute;n esta siendo modificada por el usuario: ' +userName;
						        			        			 var windInfo = hi1CreateWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.INFO);
						        			        			 windInfo.show();
									    			    		 //Deshabilitamos el grid inferior.                   		
									                    	}else{
									                    		Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(selectRecord.data.HI_STATE_ID);
									                    		actualizarHi1State(selectRecord.data.HI1_REQUEST_PK_ID, front.globalVariables.hiStateEditando);
									        					 makeEditableHi1(me, selectRecord.data.HI1_FILE_TYPE_ID);
									        					 makeEditable(me);
									        					 
									        					 	Ext.getCmp(me.id + '_idComboUserGroupsWarrant').setReadOnly(true);
									        						Ext.getCmp(me.id + '_idComboUserGroupsWarrant').setEditable(false);
									        						Ext.getCmp(me.id + '_idComboCSPWarrant').setReadOnly(true);
									        						Ext.getCmp(me.id + '_idComboCSPWarrant').setEditable(false);
									        						Ext.getCmp(me.id + '_idComboLeasWarrant').setReadOnly(true);
									        						Ext.getCmp(me.id + '_idComboLeasWarrant').setEditable(false);
									        						Ext.getCmp(me.id + '_warrantFile').setReadOnly(true);
									        						Ext.getCmp(me.id + '_warrantFile').setEditable(false);
									        						processingHasFailed = false;
									        						Ext.Ajax.request({
									        							url : '/Hi1ControlModule/CheckIfWarrantExistInTmp',
									        							method: 'POST',
									        							params: {
									        								warrant_Pk_Id: selectRecord.data.WARRANT_ID
									        							},
									        							timeout: 90000,
									        							success: function (result,request)
									        					    		{
									        					        	var json = JSON.parse(result.responseText);
									        					        	
									        					        	if(json.success)
									        								{
									        					        		callWritelogInfo(front.modules.hi1_module, '-- registro insertado correctamente en warrants_original_tmp ', false);
									        					    		}else{
									        					    			callWritelogError(front.modules.hi1_module, '-- Error al insertar en warrants_original_tmp ', false);
									        					    			processingHasFailed = true;
									        					    		}
									        					        },
									        					        failure: function(form, action) {
									        					        	callWritelogError(front.modules.hi1_module, '-- Error en la llamada al servlet SaveWarrantOriginalTmp ', false);
									        					        	processingHasFailed = true;
									        					        },
									        					        callback: function(result,request,response){
									        					        	if(processingHasFailed===false){
									        					        		var json = JSON.parse(response.responseText);
									        					        		var existe = getParametro(json.parametros, "existe").valor == 'true';
									        					        		if(existe){
									        					        			disableWarrant(me.id);
														        					 Ext.getCmp(me.id+'_resetWarrantFileButtonId').setDisabled(true);
									        					        		}
									        					        	}
									        					        }
									        					    });
				 
									        					 changeForRefusedButton.setHidden(true);
									        					 aceptChangeForRefusedButton.setHidden(false);
									        					 aceptChangeForRefusedButton.enable();
									        					 incButton.setHidden(true);
									                    	}
									                    }
									            	});
		        								}
			        								else{
			        									var title = 'ALERTA';
							        					 var msgInfo=  'No se puede realizar esta acci&oacute;n. El mandamiento judicial esta siendo modificado por el usuario: ' +editingUserName.valor;
							        					 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
							        					 windInfo.show();
			        								}
			        							}
			        						});
					        	 }
		   			         }),
		   			      confirmChangeForRefusedButton = Ext.create('front.button', {
					        	 id: me.id+'_confirmChangeForRefusedButtonId',
					        	 text: front.multilanguage.hi1ControlModule.form.confirmChangeForRefusedButton[front.language],
					        	 cls:'hi1.form.hi1MainFormPanel.btn.btnConfirmarModificacionDeRechazo',
					        	 hidden: true,
					        	 handler : function(button, event)
					        	 { 	
					        		 var selectRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0];
					        		 processingHasFailed = false;
					        	        	Ext.Ajax.request({
					                			url : 'ConfirmModifyByRefused', 
					                			method: 'POST',
					                			params: {
					                				'hi1_Pk_Id': selectRecord.data.HI1_REQUEST_PK_ID
					                			},
					                			success: function (result,request)
					                	    		{
					                	        	var json = JSON.parse(result.responseText);
					                	        	
					                	        	if(json.success)
					                				{
					                	        		callWritelogInfo(front.modules.hi1_module, '-- peticion confirmada correctamente', false);
					                	    		}else{
					                	    			callWritelogError(front.modules.hi1_module, '-- Error al confirmar la peticion', false);
					                	    			processingHasFailed = true;
					                	    		}
					                	        },
					                	        failure: function(form, action) {
					                	        	callWritelogError(front.modules.hi1_module, '-- Error en la llamada al servlet ConfirmModifyByRefused', false);
					                	        	processingHasFailed = true;
					             	        },
					              	        callback: function(result,request,response){
					                	        	if(!processingHasFailed){
					                	        		callAuditILCModule(selectRecord.data.HI1_REQUEST_PK_ID, front.audit.actions.ILCmodule.confirmRefusedReq);
					                	        		var title = 'INFO';
					                					var msgInfo = 'Se ha confirmado la petici&oacute;n correctamente. ';
					                					var windInfo = hi1CreateWindowInfoOnWindow(title, msgInfo , me.up('window').id, front.globalVariables.INFO, me.attributes.gridId);
					                					windInfo.show();
					                	        	}else{
					                	        		var windError = createWindowInfo('Error', 'Error al confirmar la modificaci&oacute;n ' , me.up('window').id, front.globalVariables.ERROR);        	
					                	        		windError.show();
					                					return true;
					                	        	}
					                	        }
					        	        	});
					        	 }
					         }),
					         rejectChangeForRefusedButton = Ext.create('front.button', {
					        	 id: me.id+'_rejectChangeForRefusedButtonId',
					        	 text: front.multilanguage.hi1ControlModule.form.rejectChangeForRefusedButton[front.language],
					        	 cls:'hi1.form.hi1MainFormPanel.btn.btnRechazarModificacionDeRechazo',
					        	 hidden: true,
					        	 handler : function(button, event)
					        	 { 	
					        		 var selectRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0];
					        		 processingHasFailed = false;
					        	        	Ext.Ajax.request({
					                			url : 'RejectModifyByRefused', 
					                			method: 'POST',
					                			params: {
					                				'hi1_Pk_Id': selectRecord.data.HI1_REQUEST_PK_ID,
					                				'connectedUserName': front.globalVariables.connectedUserName,
					                			},
					                			success: function (result,request)
					                	    		{
					                	        	var json = JSON.parse(result.responseText);
					                	        	
					                	        	if(json.success)
					                				{
					                	        		callWritelogInfo(front.modules.hi1_module, '-- peticion confirmada correctamente', false);
					                	    		}else{
					                	    			callWritelogError(front.modules.hi1_module, '-- Error al confirmar la peticion', false);
					                	    			processingHasFailed = true;
					                	    		}
					                	        },
					                	        failure: function(form, action) {
					                	        	callWritelogError(front.modules.hi1_module, '-- Error en la llamada al servlet ConfirmModifyByRefused', false);
					                	        	processingHasFailed = true;
					             	        },
					              	        callback: function(result,request,response){
					                	        	if(!processingHasFailed){
					                	        		callAuditILCModule(selectRecord.data.HI1_REQUEST_PK_ID, front.audit.actions.ILCmodule.rejectRefusedReq);
					                	        		var title = 'INFO';
					                					var msgInfo = 'Se ha rechazado la petici&oacute;n correctamente. ';
					                					var windInfo = hi1CreateWindowInfoOnWindow(title, msgInfo , me.up('window').id, front.globalVariables.INFO, me.attributes.gridId);
					                					windInfo.show();
					                	        	}else{
					                	        		var windError = createWindowInfo('Error', 'Error al rechazar la modificaci&oacute;n ' , me.up('window').id, front.globalVariables.ERROR);        	
					                	        		windError.show();
					                					return true;
					                	        	}
					                	        }
					        	        	});
					        	 }
					         }),
		   			         
    			  ]
	        },
	        listeners: {
				  afterRender: function(form){   //Se recomienda a partir de ExtJS 4.1 no utilizar el listener render, sino el beforeRender o afterRender

	    				 /*Si el formulario de la peticion esta en modo VISUALIZACION, ocultaremos el campo de
	    				 comentarios para el administrador.*/
	    				 if (form.attributes.formMode===front.globalVariables.formModeView) {
	    					 Ext.getCmp(me.id+'_additionalForm'+'_commentstextareaToAdmin').setHidden(ad.actionVariables.canSeeAdminContent);
	    					 Ext.getCmp(me.id+'_additionalForm'+'_commentstextareaToAdmin').setDisabled(ad.actionVariables.canSeeAdminContent);
	    					 Ext.getCmp(me.id+'_additionalForm'+'_commentstextareaToAdmin').setReadOnly(!ad.actionVariables.canSeeAdminContent);
	    				 }
	    			 }
			  }
		});
		me.callParent(arguments);
	}
});