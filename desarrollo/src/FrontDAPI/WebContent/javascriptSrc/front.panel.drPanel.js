Ext.define('drPanel', {
    extend: 'Ext.form.Panel',
    initComponent: function() {
        var me = this;
        Ext.apply(me, {
            title: front.multilanguage.frontDAPI.drPanel.titleForm[front.language],
            anchor: '100% 100%',
            fieldDefaults: {
                labelAlign: 'top'
            },
            autoScroll: true,
            region: 'center',
           
            items: [{
                    xtype: 'form',
                    id: me.attributes.fpId + '_formWithoutFile',
                    items: [{
                                xtype: 'fieldcontainer',
                                id: me.attributes.fpId + '_warrantPanelbox',
                                layout: 'table',
                                width: '100%',
                                items: [
                                    Ext.create('front.warrantFormPanel', {
                                        id: me.attributes.fpId + '_warrantPanelForm',
                                		itemId: 'container_attr_panel',
                                		attributes: {
                                			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
						                	 * se usara para comprobaciones en el combo de sistema de monitorizacion en DGP*/
                                			formMode: me.attributes.warrantFormMode,
                                			fpId: me.attributes.fpId,
                                			module: front.auditVariables.CD_MODULE
                                		}
                                    })
                                 ]
                        }, {
                                xtype: 'fieldcontainer',
                                id: me.attributes.fpId + '_petitionFormPanelbox',
                                layout: 'table',
                                width: '100%',
                                items: [
                                    Ext.create('front.peticionesForm', {
                                        id: me.attributes.fpId + '_datosPeticionForm',
                                        attributes: {
                                            fpId: me.attributes.fpId,
                                            //No tenemos sesion en el Front por lo que tenemos que pasarlo como parametro.
                                        },
                                        listeners: {
                                        	beforerender: function() {
                                            	Ext.getCmp(me.attributes.fpId + '_idComboCSP_simpleForm').setHidden(true);
                                        	}
                                        }
                                    })
                                ]                        
                        }, {
                            xtype: 'numberfield',
                            id: me.attributes.fpId + '_additionalAttachmentVal',
                            name: 'ADDITIONAL_ATTACHMENT_ID',
                            labelSeparator: "",
                            hidden: true,
                            allowBlank: true
                        }, {
                            xtype: 'textfield',
                            id: me.attributes.fpId + '_commentstext',
                            name: 'COMMENTS',
                            labelSeparator: "",
                            hidden: true,
                            allowBlank: true
                        }, {
                            xtype: 'textfield',
                            id: me.attributes.fpId + '_commentToAdmin',
                            name: 'COMMENTS_TO_ADMIN',
                            labelSeparator: "",
                            hidden: true,
                            allowBlank: true
                        }, {
                            xtype: 'numberfield',
                            id: me.attributes.fpId + '_warrantAttachmentId',
                            name: 'WARRANT_ATTACHMENT_ID',
                            labelSeparator: "",
                            hidden: true,
                            allowBlank: false
                        },

                        {
                            xtype: 'numberfield',
                            id: me.attributes.fpId + '_warrantHiddenId',
                            name: 'WARRANT_ID_HIDDEN',
                            labelSeparator: "",
                            hidden: true,
                            allowBlank: true
                        },
                        /*Campo oculto que utilizaremos para almacenar el valor del mandamiento que queremos filtrar */
                        {
                            xtype: 'numberfield',
                            id: me.attributes.fpId + '_warrantEditingIdFilter',
                            name: 'WARRANT_EDITING_ID_TO_FILTER',
                            labelSeparator: "",
                            hidden: true,
                            allowBlank: true
                        }
                    ]
                },

                {
                    xtype: 'form',
                    id: me.attributes.fpId + '_formAdditionalAttachment',
                    bodyPadding: 10,
                    items: [

                        // Catalogo de Peticiones HIA
                        {
                            xtype: 'customFieldset',
                            id: me.attributes.fpId + '_HIAfieldset',
                            disabled: true,
                            title: front.multilanguage.frontDAPI.drPanel.hiaCatalogue[front.language],
                            items: [{
                                xtype: 'form',
                                defaults: {
                                    // applied to each contained panel
                                    labelAlign: 'top',
                                    width: '100%'
                                },
                                items: [
                                    Ext.create('Ext.grid.Panel', {
                                        id: me.attributes.fpId + '_HIAgrid',
                                        store: Ext.create('front.StoreCatalogueRequestsMultiRequestGrid', {}),
                                        enableColumnHide: false,
                                        selModel: Ext.create('Ext.selection.CheckboxModel', {
                                            mode: 'SIMPLE',
                                            ignoreRightMouseSelection: true,
                                            sortable: false,
                                            checkOnly: true,
                                            listeners: {
                                                selectionchange: function(sm, selections) {
                                                    var thisGrid = sm.view.ownerGrid;
                                                    //Habilitamos los botones solo si hay seleccionada una peticion
                                                    var buttonsToolbar = thisGrid.getComponent(me.attributes.fpId + '_addButtonToolbar');
                                                    if (selections.length != 0 && buttonsToolbar != null) {
                                                        buttonsToolbar.getComponent(me.attributes.fpId + 'addButtonId').setDisabled(false);
                                                    } else {
                                                        buttonsToolbar.getComponent(me.attributes.fpId + 'addButtonId').setDisabled(true);
                                                    }
                                                }
                                            }
                                        }),
                                        columns: [{
                                            text: 'Seleccione una petici&oacute;n del cat&aacute;logo',
                                            dataIndex: 'CATALOGUE_REQUEST_SHOW',
                                            width: '98%',
                                            sortable: true,
                                            align: 'left'
                                        }],
                                        height: 270,
                                        buttons: {
                                            xtype: 'toolbar',
                                            id: me.attributes.fpId + '_addButtonToolbar',
                                            weight: -1,
                                            items: [
                                                Ext.create('front.button', {
                                                    id: me.attributes.fpId + 'addButtonId',
                                                    text: 'A&ntilde;adir',
                                                    width: 160,
                                                    disabled: true,
                                                    handler: function() {
                                                        if (validarFormulario(me.attributes.fpId) == true) {
                                                            onButtonAnadirClicked(this, me.attributes.fpId);
                                                        } else {
                                                            Ext.Msg.show({
                                                                title: 'INFO',
                                                                message: 'No se han introducido todos los datos o hay alg&uacute;n dato inv&aacute;lido',
                                                                closable: true,
                                                                buttons: Ext.Msg.YES,
                                                                buttonText: {
                                                                    yes: 'Aceptar'
                                                                },
                                                                icon: Ext.Msg.INFO
                                                            });
                                                        }
                                                    }
                                                })
                                            ]
                                        }
                                    }),

                                ]
                            }]
                        }                        
                    ]
                },          
                	// Peticiones de Conservacion de Datos a Enviar
                Ext.create('front.drPetitionsGrid.gridPeticionesCdEnviar', {
                        region: 'south',
                        layout: 'fit',
                        autoScroll: true,
                        border: true,
                        collapsible: false,
                        height: me.attributes.gridCompHeight,
                        attributes: {
                            fpId: me.attributes.fpId
                        }
                    })
            ],
            buttons: {
                xtype: 'toolbar',
                weight: -1,
                items: [
					/* Boton del formulario */
					validButton = Ext.create('front.button', {
						 id: me.attributes.fpId + '_validateButon',
						 text: 'Validar Datos',
						 disabled: false,
						 handler : function()
						 {
							 if(!Ext.getCmp(me.attributes.fpId + '_warrantFile').isValid()){
								 Ext.getCmp(me.attributes.fpId + '_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento  </b><img src=images/error.png>');
							 }
							 var formularioId = Ext.getCmp(me.attributes.fpId + '_warrantPetitionsForm').attributes.formToAddId;		//Id del formulario segun el catalogueRequest
							 var formInputField = Ext.getCmp(formularioId);
							 var formularioFecha = Ext.getCmp(me.attributes.fpId + '_warrantPetitionsForm').attributes.formDateId;	//Id del formulario de fechas y horas
							 var dateForm = Ext.getCmp(formularioFecha);
							 
							 /*Comprobamos si los adjuntos estan a�adidos para el tipo 99*/
							 var adjuntosOk = false;
							 adjuntosOk = checkAttachments(me.attributes.fpId);
							 if(adjuntosOk){
								 //Hay dos maneras de validar el formulario
								 //Primero, si el formulario a�adido y el de las fechas no existe
								 if(formInputField == undefined && dateForm == undefined){
									 if (Ext.getCmp(me.attributes.fpId + '_datosPeticionForm').getForm().isValid() == true && Ext.getCmp(me.attributes.fpId + '_warrantPanelForm').isValid() == true){
										 var title = 'ERROR';
										 var msgInfo=  'El formulario es inv&aacute;lido o faltan campos por rellenar.';
										 var windInfo = createWindowInfo(title, msgInfo , me.attributes.fpId, front.globalVariables.ERROR);
										 windInfo.show();  
									 }
								 } else {
									 if (validarFormulario(me.attributes.fpId) == true && Ext.getCmp(me.attributes.fpId + '_warrantPanelForm').isValid()){
										 Ext.getCmp(me.attributes.fpId + '_peticionCdCatalogue_grid').getSelectionModel().deselectAll();
										 var title = 'INFO';
										 var msgInfo=  'El formulario es v&aacute;lido.';
										 var windInfo = createWindowInfo(title, msgInfo , me.attributes.fpId, front.globalVariables.INFO);
										 windInfo.show(); 
									 } else {
										 Ext.getCmp(me.attributes.fpId + '_peticionCdCatalogue_grid').getSelectionModel().deselectAll();
										 var title = 'ERROR';
										 var msgInfo=  'El formulario es inv&aacute;lido o faltan campos por rellenar.';
										 var windInfo = createWindowInfo(title, msgInfo , me.attributes.fpId, front.globalVariables.ERROR);
										 windInfo.show(); 
									 }
								 }		
							 }
						 }
					}),    
                    /* Boton del formulario */
                    sendButton = Ext.create('front.button', {
                        id: me.attributes.fpId + '_sendButtonCd',
                        text: 'Enviar solicitudes',
                        disabled: true,
                        handler: function() {
                        	var combo = checkUsingCombo(me.attributes.fpId + '_idComboCSPWarrant', me.attributes.fpId + '_idComboCSPWarrant');
                        	var isOmv = checkCspsIsOMV(combo.getSelectedRecord().data.CSP_STANDARD);
                        	var isFte = checkIsOMVFte(combo.getSelectedRecord().data.CSP_HOST_ALIAS);
                        	//Si el formulario no es valido no generaremos las peticiones
                        	if(Ext.getCmp(me.attributes.fpId + '_warrantPetitionsForm').isValid()){
                        		me.attributes.onButtonClickedFunction(me.attributes.fpId, isOmv, isFte);
                        	}else{
                        		var title = 'INFO';
								var msgInfo=  'El formulario no es v&aacute;lido. Revise los datos introducidos';
								var windInfo = createWindowInfo(title, msgInfo , me.attributes.fpId, front.globalVariables.INFO);
								windInfo.show(); 
                        	}
                        }
                    })               
                ]
            }
        });
        me.callParent(arguments);
    }
});

/* Definicion del formulario principal RDHI */

/* formulario principal */
Ext.define('drMainFormPanel', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			title: 'Solicitud de Conservaci&oacute;n de Datos',
			anchor:'100% 100%',
			fieldDefaults: {
				labelAlign: 'top',
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: '10%',
			//atributos utilizados para almacenar los ids de los formularios de input field que anadimos.
			attributes:{
				formToAddId:'',
				formDateId:'',
				gridId:'',
				formMode: front.globalVariables.formModeView,
				warrantIdXml:'',
				originalGrid:''
			},
//			style: {
//	            zIndex: '80000'
//	        },
			items: [
			         //Formulario de Mandamiento Judicial
	        		 Ext.create('front.warrantFormPanel',{
						 id: me.id+'_warrantFormPanel',
						 bodyPadding: '10%',                        		
	                     itemId: 'container_attr_panel',
	                     attributes: {
	                    			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
	                	 			* se usara para comprobaciones en el combo de sistema de monitorizacion*/
	                    			formMode: front.globalVariables.formModeView,
	                    			fpId: me.id,
	                    			module: front.auditVariables.CD_MODULE
	                    		}
					 }),	
					 //Datos de la Peticion
					 Ext.create('front.peticionesForm',{
						 id: me.id + '_peticionesForm',
						 attributes: {
	        				 fpId: me.id,
	        				 formMode: front.globalVariables.formModeView
	        			 }
					 }),
					 
                     /**Definicion de campos ocultos con el id/reqNumber de la peticion*/
         	        {
         	        	xtype: 'numberfield',
         	        	itemId: 'field.sentReqPkid',
         	        	name: 'HIDDEN_REQUEST_PK_ID',
         	        	labelSeparator: "",
         	        	hidden: true,
         	        	allowBlank: true,
         	        	mouseWheelEnabled:false
         	        }
         	        ,
         	        {
         	        	xtype: 'textfield',
         	        	itemId: 'field.reqNumber',
         	        	name: 'HIDDEN_REQUEST_NUMBER',
         	        	labelSeparator: "",
         	        	hidden: true,
         	        	allowBlank: true
         	        },
	        		 //INFORMACION ADICIONAL
	        		 Ext.create('front.additionalInfoForm',{
	        			 id: me.id + '_additionalForm',
	        			 listeners: {
	        			 }
	        		 })
			 ],
			buttons: {
				xtype: 'toolbar',
				weight: -1,
				items: [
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

				        		var gridOrigin = Ext.ComponentQuery.query('grid[itemId='+me.attributes.originalGrid+']')[0];
				        		openSgiWindowOnModule(gridOrigin, sgi.incTypes.inc_cd, selGridRecord.SENT_REQUEST_PK_ID);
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
								var grid = Ext.getCmp(me.attributes.gridId);				        		
								var selGridRecord = grid.getSelectionModel().getSelection()[0].data;
								
								var gridOrigin = Ext.ComponentQuery.query('grid[itemId='+me.attributes.originalGrid+']')[0];
								sgi.openIncidenceWindowHIA(gridOrigin, selGridRecord.SENT_REQUEST_PK_ID, false);
							}
						}),
			         /* Boton del formulario */
			         validButton = Ext.create('front.button', {
			        	 id: me.id+'_validateButon',
			        	 text: 'Verificar Datos',
			        	 disabled: false,
			        	 handler : function() {
			        		 if(!Ext.getCmp(me.id+'_warrantFile').isValid()){
			        			 Ext.getCmp(me.id+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento  </b><img src=images/error.png>');
			        		 }
			        		 if(Ext.getCmp(me.id).isValid()){			        			        			 
			        			 var title = 'INFO';
			        			 var msgInfo=  'El formulario es v&aacute;lido puede continuar con la petici&oacute;n';
			        			 var windInfo = createWindowInfo(title, msgInfo , me.id, front.globalVariables.INFO);
			        			 windInfo.show();
			        		 }
			        	 }
			         }),
			         sendButton = Ext.create('front.button', {
			        	 id: me.id+'sendButtonId',
			        	 text: 'Enviar',
			        	 formBind: true,
			        	 disabled: false,
			        	 handler : function()
			        	 { 			        		 
			        		 var warrant_hidden = Ext.getCmp(me.id+'_warrantHiddenId').value;

			        		 Ext.Ajax.request({
			        			 url : "CheckMaxWarrantRequest" ,
			        			 method: 'POST',
			        			 params: {
			        				 warrant_pk_id: warrant_hidden
			        			 },
			        			 success: function(result,request){
			        				 var json = doJSON(result.responseText);

        							 if(json.success)
        							 {
    									 sendRequest(me.id,  checkUsingCombo(me.id+'_idComboCSP_simpleForm', me.id+'_idComboCSP' ));	        								 
        							 }
        							 else{				
        								 var title = 'INFO';
        			        			 var msgInfo=  'El mandamiento ha alcanzado el maximo de peticiones. No se puede generar la petici&oacute;n';
        			        			 var windInfo = createWindowInfo(title, msgInfo , me.id, front.globalVariables.INFO);
        			        			 windInfo.show();   
    								 }
        						 },
        						 failure: function (result,request){
        							 Ext.Ajax.request({
        								 url : 'WriteLog?error_info=error&mensaje=ERROR al generar la petici&oacute;n&audit=false',
        								 method: 'POST'
        							 });
        						 }
        					 });
			        	 }
			         }),			        			         						        			        
			         /* Boton del formulario */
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
			        			 Ext.getCmp(me.attributes.gridId+'_prevStatus').setValue(0);
			        			 editRequestHIA(me.id, selGridRecord);
			        		 }else{
			        			 //Ext.create('rdhi.infoMessage').show('INFO', 'No se ha modificado la peticion');
			        			 var title = 'INFO';
			        			 var msgInfo=  'No se ha modificado ningun dato de la peticion';
			        			 var windInfo = createWindowInfo(title, msgInfo , me.attributes.gridId+'_datosPeticion', front.globalVariables.INFO);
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
			        		 var validState = false;
			        		 
			        		 Ext.Ajax.request({
			 					url: "/FrontDAPI/LoadRdhiState",
			 					//Pasamos como parametro el PkId del mandamiento seleccionado
			 					method: 'POST',
			 					params: {
			 							sentRequestId: selectRecord.get('SENT_REQUEST_PK_ID')
			 						},
			 						success: function (result)
			 						{
				 						/*En funcion del estado de la peticion y comprobando si el user es admin o no, permitimos la edici�n*/
										if(result.responseText == front.globalVariables.hiStateRechazado || result.responseText == front.globalVariables.hiStatePteValidar || (result.responseText == front.globalVariables.hiStateVistoAdmin && ad.actionVariables.MJConfirmarPetCd)){
											validState = true;
										}				
			 						},
			 						callback: function(result)
			 						{
				        		 	 if(validState){
						        		 /*Comprobamos si hay algun usuario editando la peticion actualmente*/ 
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
			        								var userName = null;
			       						        	 var editable = 'true';
			       						        	 
			       		        					 //Comprobamos si algun usuario esta editando el Mandamiento Judicial
			       		        					 Ext.Ajax.request({
			       						            		url: '/FrontDAPI/LockItemEditUser',
			       						            		method: 'POST',
			       						            		params: {
			       						            			'sentRequestPkId' : selectRecord.get('SENT_REQUEST_PK_ID'),
			       						                		'module_id': front.auditVariables.CD_MODULE,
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
			       		        								if(editable != null && editable === 'true'){
						       					        									
						       						        				
						        									
						        									 //Se habilita el formulario para modificar el Mandamiento		   			
						        									 makeEditable(me);
										        					 disableWarrant(me.id);
										        					 			        			        					 
										        					 Ext.getCmp(me.id+'_additionalForm'+'_additionalFile').button.enable();
										        					 Ext.getCmp(me.id+'_additionalForm'+'resetAttachmentId').setDisabled(false);
										        					 
										        					 //Ocultamos los botones de rechazo y confirmacion
										        					 confirmButton.setHidden(true);
										        					 rejectButton.setHidden(true);
										        					 continueConfirmButton.setHidden(true);
							
										        					 confirmEditButton.setHidden(false);
										        					 confirmEditButton.setDisabled(false);
										        					 validButton.setHidden(false);
										        					 validButton.enable();
										        					 button.setHidden(true);
										        					 //Comentario al Administrador
										        					 var commentsToAdmin = Ext.getCmp(me.id + '_additionalForm' + '_commentstextareaToAdmin');
										        					 var boolean = ad.actionVariables.CDEnviarComentarioAdmin;
										        					 if (boolean == true){
										        						 commentsToAdmin.setDisabled(!boolean);
										        						 commentsToAdmin.setReadOnly(!boolean); 
										        					 } else if (boolean == false){
										        						 commentsToAdmin.setDisabled(boolean);
										        						 commentsToAdmin.setReadOnly(!boolean);
										        					 }
							
										        					 //Validar campos de DNI, CIF,Pasaporte o NIE
										        					 validateFields(me.id, selectRecord);
							
										        					 //Almacenamos en un campo oculto el estado anterior de la peticion
										        					 Ext.getCmp(me.attributes.gridId+'_prevStatus').setValue(selectRecord.data.RDHI_STATE);
										        					 actualizarRdhiStatus(selectRecord.data.REQUEST_NUMBER, front.globalVariables.hiStateEditando);
										        					 
																	}else{
																		 var title = 'ALERTA';
																		 var msgInfo=  'No se puede realizar esta acci&oacute;n. La petici&oacute;n esta siendo modificada por el usuario: ' +userName;
																		 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
																				 windInfo.show();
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
						        				 
				        		 		}else{
				        		 			 var title = 'ALERTA';
				        					 var msgInfo=  'No se puede realizar esta acci&oacute;n. La petici&oacute;n tiene un Estado de Monitorizaci&oacute;n no editable';
				        					 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
				        					 windInfo.show();
				        		 		}
			        	 		}
			        	 	});
			         	}
					}),			
			         confirmButton = Ext.create('front.button',{
						itemId:'confirmRequestHIA_Front',
						id: me.id+'_confirmButton',
						text: 'Confirmar Petici&oacute;n',
						hidden: true,
						listeners:{
							click: function() {
								//Funcion para confirmar peticiones
								//var warrantWindowId = this.up('window').id;
								var warrantWindow = this.up('window');
								//var gridHIAId = Ext.ComponentQuery.query('grid[itemId=warrantRequestGridHIA]')[0].id;
								//var gridHIAId = warrantWindow.down('grid[itemId=warrantRequestGridHIA]').id;
								var gridHIAId = me.attributes.gridId;
								var hiaPetitionSelected = Ext.getCmp(gridHIAId).getSelectionModel().getSelection()[0];
								var sentRequestPkId = hiaPetitionSelected.get('SENT_REQUEST_PK_ID');

								if(ad.actionVariables.ADActionCheckReqExists){
									//Paamos la funcion de confirmar peticiones como una funcion auxiliar.
									var auxfunc = function(){formConfirmHiaRequest(sentRequestPkId, warrantWindow.id, gridHIAId);};
									
									//Preparamos los parametros a usar en la funcion de comprobacion
									var formularioDatos = me.up('panel');
					        		var tabPanel = formularioDatos.down('component[itemId="info.request.TabPanel"]');
					        		var gridDuplicates = tabPanel.down('grid[itemId="duplicateGrid"]');
									
									//Revision de peticiones duplicadas.
									var hiddenFieldReqNumber =  me.down('component[itemId="field.reqNumber"]');
									checkIfRequestExist(warrantWindow, hiddenFieldReqNumber.getValue(), auxfunc, tabPanel, gridDuplicates, me);
								}else{
									formConfirmHiaRequest(sentRequestPkId, warrantWindow.id, gridHIAId);
								}
								
							}
						}
					 }),
					 continueConfirmButton = Ext.create('front.button',{
							itemId:'confirmRequest_beforeDuplicate',
							id: me.id+'_confirmButton_continue',
							text: 'Continuar Confirmaci&oacute;n',
							hidden: true,
							listeners:{
								click: function() {
									//Funcion para confirmar peticiones
									var warrantWindowId = this.up('window').id;
									//var gridHIAId = Ext.ComponentQuery.query('grid[itemId=warrantRequestGridHIA]')[0].id;
									//var gridHIAId = warrantWindow.down('grid[itemId=warrantRequestGridHIA]').id;
									var gridHIAId = me.attributes.gridId;
									var hiaPetitionSelected = Ext.getCmp(gridHIAId).getSelectionModel().getSelection()[0];
									var sentRequestPkId = hiaPetitionSelected.get('SENT_REQUEST_PK_ID');
									panelConfirmRequest(sentRequestPkId, warrantWindow.id, gridHIAId);
	
								}
							}
						 }),
					 rejectButton = Ext.create('front.button',{
							itemId:'rejectRequestHIA_Front',
							id: me.id+'_rejectButton',
							//iconCls : 'rejectRequestHIA',
							//tooltip: 'Rechazar Petici&oacute;n',
							text: 'Rechazar Petici&oacute;n',
							//scale: 'large',
							hidden: true,
							//disabled: true,
							listeners:{
								click: function() {
									var warrantWindowId = this.up('window').id;
									var warrantWindow = Ext.getCmp(warrantWindowId);
									//var gridId = Ext.ComponentQuery.query('grid[itemId=warrantRequestGridHIA]')[0].id;
									//var gridHIAId = warrantWindow.down('grid[itemId=warrantRequestGridHIA]').id;
									var gridHIAId = me.attributes.gridId;
									selectedReq = Ext.getCmp(gridId).getSelectionModel().getSelection()[0];																				
									
									//Formulario de Panel de Rechazo
									var rejectPanelWindow = Ext.create('Ext.window.Window',{
						         		    title: 'Introducir Motivo del Rechazo',
						         		    renderTo: this.up('window').id,
						         		    width: '75%',
						         		    height: '25%',
						         		    closeAction:'destroy',
						         		    resizable: false,
						         		    maximizable: false,
						         		    draggable:false,
						         		    monitorResize:true,
						         		    layout: 'border',
						         		    items: [
												Ext.create('front.rejectPanel',{
												 	buttons: {
												    	xtype: 'toolbar',
														weight: -1,
														items: [
														    rejectButton = Ext.create('front.button', {
														    	text: 'Rechazar',
														    	formBind: true,
														    	handler : function()
														    	{
														    		var rejectWindowId = this.up('window').id;
														    		var panelId = this.up('panel').id;	
														    		var rejectComment = Ext.getCmp(panelId+'_rejectTextArea').getValue();
														    		rejectRequestHIA_Front(selectedReq, warrantWindowId, gridId, rejectWindowId, rejectComment, selectedReq.data.WARRANT_PK_ID);
														    	}
														    })
														  ]
												 	   }
												  })  
						         		    ],
						         		    listeners: {
						         		    	beforerender: function() {
						         		    		warrantWindow.mask();
						         		    	},
						         		    	beforeclose: function() {
						         		    		warrantWindow.unmask();
						         		    	}
						         		    }
									});
									rejectPanelWindow.show();
								}
							}
						})	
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