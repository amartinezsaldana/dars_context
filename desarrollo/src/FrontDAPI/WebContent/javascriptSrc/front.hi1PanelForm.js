/** 
 * Definicion del formulario principal de Intervencion (HI1)
 **/

Ext.define('front.hi1PanelForm', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			anchor:'100% 100%',
			bodyPadding: '10%',
			fieldDefaults: {
				labelAlign: 'top'
			},
			//autoScroll: true,
			region: 'center',
			//atributos utilizados para almacenar los ids de los formularios de input field que a�adimos.
			attributes:{
				formToAddId:'', 
				formDateId:'',
				gridId:'',
				formMode:''
			},
			// Items TOTALES del FORMULARIO DE HI1 
			 items: [	
			    		
			    	 	{
			    	 		xtype: 'customFieldset',
			    	 		id: me.id+'_requestFieldset',
			    	 		title: front.multilanguage.frontDAPI.hi1Form.titleForm[front.language],
			    	 		bodyPadding: 10,
			    	 		items: 
			    	 		[
			    	 		 	{
			    	 		 		// linea 1 --> 2 columnas, comboCsps y comboTipoPeticion
			    	 		 		
			    	 		 		 xtype: 'form',
	        			        	 layout: {
	        			        		 type: 'table',
	        			        		 // The total column count must be specified here
	        			        		 columns: 6
	        			        	 },
	        			        	 defaults: {
	        			        		 // applied to each contained panel
	        			        		 labelAlign: 'top',
	        			        		 width: '95%'
	        			        	 },
	        			        	 items: [			
        			        	         	// Combo de CSPs
	        			        	         Ext.create('front.ComboCsps', {
	        			        	        	 store: Ext.create('front.StoreCsps.Pagin', {
	        	        	        	        		id: me.id + '_StoreCsps'
	        	        	        	         }),
	        	        	        	         pageSize: 15,
	        			        	        	 id: me.id+'_idComboCSP',					
	        			        	        	 name: 'CSP_ID',
	        			        	        	 labelSeparator : "",
	        			        	        	 emptyText:'Seleccione Operadora...',
	        			        	        	 disabled: true,
	        			        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.csp[front.language]+'</b>',
	        			        	        	 anchor: '97.5%',
	        			        	        	 hidden: false,
	        			        	        	 allowBlank: true      			        	        	 
	        			        	         }),
	        			        	         
	        			        	         //Combo de Formato de Liid
	        			        	         {
	        			        	        	 xtype: 'front.hi1ComboLiidFormat',
	        			        	        	 itemId: 'front.combos.hi1LiidFormat',
	        			        	        	 name: 'LIID_FORMAT',
	        			        	        	 allowBlank: false,
	        			        	        	 disabled: false,
	        			        	        	 hidden: !ad.actionVariables.ILCFormatoLiid,
	        			        	        	 labelSeparator : "",      
	        			        	        	 colspan: 3,
	        			        	        	 listeners:{
	        			        	        		 select: function(){
	        			        	        			 var manualLiidTxt = this.up().down('component[itemId="front.field.manualLiid"]');
	        			        	        			 
	        			        	        			 if(this.value == 2){
	        			        	        				 manualLiidTxt.setDisabled(false);
	        			        	        			 }else{
	        			        	        				 manualLiidTxt.setDisabled(true);
	        			        	        				 manualLiidTxt.setValue("");
	        			        	        			 }
	        			        	        		 }
	        			        	        	 }
	        			        	         },
	        			        	         
	        			        	         //Campo de texto de Liid Manual
	        			        	         {
	        			        	        	 xtype: 'textfield',
	        			        	        	 itemId: 'front.field.manualLiid',
	        			        	        	 fieldLabel: 'Liid Manual',
	        			        	        	 labelAlign: 'top',
	        			        	        	 labelClsExtra: 'label_bold_style',
	        			        	        	 colspan: 3,
	        			        	        	 name: 'MANUAL_LIID',
	        			        	        	 hidden: !ad.actionVariables.ILCFormatoLiid,
	        			        	        	 disabled: true,
	        			        	        	 labelSeparator : "",
	        			        	        	 allowBlank: false,
	        			        	        	 maxLength: 23,
	        			  			    	   	 enforceMaxLength: true,
	        			        	        	 vtype: 'hi1ManualLiidValidator'	        			        	        	 
	        			        	         },  
	        			        	         
	        			        	         //Campo de texto NIV
	        			        	         {
	        			        	        	 xtype: 'textfield',
	        			        	        	 itemId: 'front.field.NIV',
	        			        	        	 fieldLabel: 'N.I.V.',
	        			        	        	 labelAlign: 'top',
	        			        	        	 labelClsExtra: 'label_bold_style',
	        			        	        	 colspan: 6,
	        			        	        	 name: 'NIV',
	        			        	        	 hidden: !ad.actionVariables.ILCActivarNIV,
	        			        	        	 disabled: !ad.actionVariables.ILCActivarNIV,
	        			        	        	 labelSeparator : "",
	        			        	        	 allowBlank: false,
	        			        	        	 maxLength: 10,
	        			  			    	   	 enforceMaxLength: true,
	        			        	        	 vtype: 'fieldNivValidator'
	        			        	         },  
	        			        	         
	        			        	         // Combo de Prioridad
	        			        	         Ext.create('front.ComboPriorities', {
	        			        	        	 store: Ext.create('front.StorePrioritiesILC', {
			     		                            id: me.id + '_StorePriorities'
			     		                         }),
	        			        	        	 id: me.id+'_idComboPriorities',
	        			        	        	 itemId: 'priorityCombo',
	        			        	        	 name: 'HI1_PRIORITY_ID',
	        			        	        	 labelSeparator : "",
	        			        	        	 emptyText:'Seleccione Prioridad..',
	        			        	        	 colspan: 2,
	        			        	        	 value: 0,
	        			        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.priority[front.language]+'</b>',
	        			        	        	 allowBlank: !ad.actionVariables.ILCModificarPrioridadPet,
	        			        	        	 hidden: !ad.actionVariables.ILCModificarPrioridadPet
	        			        	        	 
	        			        	        	 
	        			        	         }),
		        			        	         
	        			        	         //Combo de Peticion
	        			        	         Ext.create('front.hi1ComboTipoPeticion', {
	        			        	        	 store: Ext.create('front.StoreHi1RequestType', {
		     		                                id: me.id + '_StoreHi1RequestType'
		     		                             }),
	        			        	        	 id: me.id+'_idComboTipoPeticion',
	        			        	        	 name: 'HI1_REQUEST_TYPE_ID',
	        			        	        	 labelSeparator : "",
	        			        	        	 emptyText:'Seleccione el tipo de Peticion...',
	        			        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.tipoPeticion[front.language]+'</b>',
	        			        	        	 allowBlank: false,
	        			        	        	 colspan: 2,
	        			        	        	 listeners:{
	        			        	        		 select: function(){ 
	        			        	        			 //Una vez que los dos combos se seleccionan, se debera cargar un formulario segun el tipo de peticion que se haya seleccionado
	        			        	        			 onTipoDePeticionSelect(this, me.id);
	        			        	        		 }
			        			        	         /*Siempre precargaremos en el combo como valor por defecto el tipo 3 -> 'interceptacion telefonica'
			        			        	          * tal como se indica en el requisito [CR-0046]*/
			        			        	         ,
			        			        	         afterrender: function(combo){ 
			        			        	        	 //Si el modo del formulario es creacion, precargaremos el combo con el valor ''
			        			        	        	 if(me.attributes.formMode === front.globalVariables.formModeCreation){
			        			        	        		 this.setValue(3);
			        			        	        		 //Una vez que los dos combos se seleccionan, se debera cargar un formulario segun el tipo de peticion que se haya seleccionado
			        			        	        		 onTipoDePeticionSelect(this, me.id);
			        			        	        	 }
			        			        	         }
	        			        	        	 }
	        			        	       
	        			        	         }),
	        			        	         Ext.create('front.hi1ComboInterceptionCriteriaId', {
	        									 store: Ext.create('front.StoreInterceptionCriteriaId', {
	        				        	        		id: me.id + '_StoreInterceptionCriteriaId'				        	        		
	        				        	        	}),
	        			        	        	 id: me.id+'_interceptionCriteriaId',
	        			        	        	 name: 'INTERCEPTION_CRITERIA_ID',
	        			        	        	 anchor: '95%',
	        			        	        	 labelSeparator : "",
	        			        	        	 emptyText:'Seleccione Tipo de Dato Aportado...',
	        			        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.tipoDato[front.language]+'</b>',
	        			        	        	 allowBlank: false,
	        			        	        	 disabled: true,
	        			        	        	 colspan: 2,
	        			        	        	 listeners:{
	        			        	        		 select: function(){
	        			        	        			 onDatoSeleccionado(this, me.id);
	        			        	        		 }
	        			        	        	 }  	 
	        			        	         }),             	         	        	         
	        			        	         {
	    					        			 xtype: 'textfield',
	    					        			 id: me.id+'_hi1PanelFormCodGrupo',
	    					        			 name: 'CODIGO_GRUPO',
	    					        			 labelSeparator : "",
	    					        			 hidden: true,
	    					        			 allowBlank: false
	    					        		 }
	        			        	     ]
			    	 		 		}
			    	 		 	
			    	 		]
			    	 	}			    	 						        		 				        		
			]
	        
		});
		me.callParent(arguments);
	}
});

/** 
 * Definicion del formulario principal ILC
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
                      		formMode: front.globalVariables.formModeView,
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
									var windInfo = createWindowInfo(title, msgInfo , me.id, front.globalVariables.INFO);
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
						
								var gridOrigin = Ext.ComponentQuery.query('grid[itemId='+me.attributes.originalGrid+']')[0];
								openSgiWindowOnModule(gridOrigin, sgi.incTypes.inc_ilc, selGridRecord.HI1_REQUEST_PK_ID);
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
    							sgi.openIncidenceWindowHI1(gridOrigin, selGridRecord.HI1_REQUEST_PK_ID, false);
							}
						}),
						
						sendButton = Ext.create('front.button', {
							id: me.id+'sendButtonId',
							text: 'Enviar',
							formBind: true,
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
					        			 Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(0);
					        			 editRequestHi1(me.id, selGridRecord);
					        		 }else{
					        			 var title = 'INFO';
				        				 var msgInfo = 'No se han modificado los datos de la petici&oacute;n.';
				        				 var windInfo = createWindowInfo(title, msgInfo , me.id, front.globalVariables.INFO);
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
					        		 /*Comprobamos si hay algun usuario editando la peticion actualmente*/
					        		 var userName = null;
						        	 var editable = 'true';
						        	 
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
		        								if(editable != null && editable === 'true'){
					        									
						        					 makeEditableHi1(me, selectRecord.data.HI1_FILE_TYPE_ID);
						        					 makeEditable(me);
						        					 disableWarrant(me.id);					        					 
						        					 Ext.getCmp(me.id+'_warrantFile').button.disable();
						        					 Ext.getCmp(me.id+'_resetWarrantFileButtonId').setDisabled(true);
						        					 //Permitimos que el administrador vea el campo de comentarios para el, pero no le permitimos editarlo.
						        					 var commentsToAdmin = Ext.getCmp(me.id + '_additionalForm' + '_commentstextareaToAdmin');
						        					 var boolean = ad.actionVariables.ILCEnviarComentarioAdmin;
						        					 if (boolean == true){
						        						 commentsToAdmin.setDisabled(!boolean);
						        						 commentsToAdmin.setReadOnly(!boolean); 
						        					 } else if (boolean == false){
						        						 commentsToAdmin.setDisabled(boolean);
						        						 commentsToAdmin.setReadOnly(!boolean);
						        					 }
						        					 
						        					 //Ocultamos los botones de rechazo y confirmacion
						        					 confirmButtonHi1.setHidden(true);
						        					 rejectButtonHi1.setHidden(true);
	 
						        					 editButton.setHidden(true);
						        					 confirmEditButton.setHidden(false);
						        					 validButton.setHidden(false);
						        					 validButton.enable();
						        					 
						        					 /*Almacenamos en un campo oculto el estado anterior de la peticion*/
						        					 Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(selectRecord.data.HI_STATE_ID);
						        					 actualizarHi1State(selectRecord.data.HI1_REQUEST_PK_ID, front.globalVariables.hiStateEditando);
					        					 
		        								} else {
					        					 
						        					 var title = 'INFO';
			        			        			 var msgInfo=  'La petici&oacute;n esta siendo modificada por el usuario: ' +userName;
			        			        			 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.INFO);
			        			        			 windInfo.show();
		        			        			 
					        				 }															
					        			 }
		
					        		 });
		
					        	 }
		   			         }),
		   			         confirmButtonHi1 = Ext.create('front.button',{
								itemId:'confirmRequestIlc',
								text: 'Confirmar Petici&oacute;n',
								id: me.id+'_confirmHi1Button',
								hidden: !ad.actionVariables.MJConfirmarPetIlc,
								listeners:{
									click: function() {
										var warrantWindow = this.up('window');
										//var gridHi1Id = Ext.ComponentQuery.query('grid[itemId=warrantRequestGridHI1]')[0].id;
										var gridHi1Id = me.attributes.gridId;
										var hi1PetitionSelected = Ext.getCmp(gridHi1Id).getSelectionModel().getSelection()[0];
										
										//console.log('llamamos al confirmar de FUERA de la organizacion de carpetas');
										
										//Si la revision de duplicidades esta activada
										if(ad.actionVariables.ADActionCheckReqExistsHi1){
											
											var formularioDatos = me.up('panel');
							        		var tabPanel = formularioDatos.down('component[itemId="info.hi1request.TabPanel"]');
							        		var gridDuplicates = tabPanel.down('grid[itemId="duplicateGridHi1"]');
							        		
							        		var auxfunc = function(){
												confirmHi1RequestFromWarrant(front.globalVariables.isAPI, hi1PetitionSelected.data.HI1_REQUEST_PK_ID, warrantWindow, gridHi1Id);
											};
											checkIfHi1RequestExist(warrantWindow, hi1PetitionSelected.data.HI1_REQUEST_PK_ID, auxfunc, tabPanel, gridDuplicates, me);

										}else{
											confirmHi1RequestFromWarrant(front.globalVariables.isAPI, hi1PetitionSelected.data.HI1_REQUEST_PK_ID, warrantWindow, gridHi1Id);
										}									
									}
								}
							 }),							
						 continueConfirmButton = Ext.create('front.button',{
								itemId:'confirmHi1Request_beforeDuplicate',
								id: me.id+'_confirmHi1Button_continue',
								text: 'Continuar Confirmaci&oacute;n',
								hidden: true,
								listeners:{
									click: function() {
										
										var warrantWindowId = this.up('window').id;
										//var gridHI1Id = Ext.ComponentQuery.query('grid[itemId=warrantRequestGridHI1]')[0].id;
										//var gridHi1Id = warrantWindow.down('grid[itemId=warrantRequestGridHI1]').id;
										var gridHi1Id = me.attributes.gridId;
										var hi1PetitionSelected = Ext.getCmp(gridHI1Id).getSelectionModel().getSelection()[0];
										if (hi1PetitionSelected.data.HI1_FILE_TYPE_ID == 2){
											var ceseExist = 0;
											Ext.Ajax.request({
												url : "/FrontDAPI/CheckIfCeseExist" ,
												method: 'POST',
												params: {
													liid: hi1PetitionSelected.data.LIID,
													caso: 2 
											    },
												success: function(response){
													var json = doJSON(response.responseText);
													if(json.success){														
														ceseExist = getParametro(json.parametros, "ceseExist");											
													}
												},
												failure: function (response){
													var title = 'ERROR';
													var msgError = 'Se ha producido un error al comprobar si existe un CESE de la peticion.';
													var windError = hi1CreateWindowInfo(title, msgError , me.attributes.gridId, front.globalVariables.ERROR);
													windError.show();
										        			
													Ext.Ajax.request({
														url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar si existe cese de la peticion '+liid+ '&audit=false',
														method: 'POST'
													});
												},
												callback: function(response){
													if (ceseExist.valor == '1'){
														var title = 'ERROR';
														var msgError = 'No se puede confirmar la prorroga porque ya hay un CESE confirmado de esta peticion.';
														var windError = createWindowInfo(title, msgError , warrantWindowId, front.globalVariables.ERROR);
														windError.show();
													} else {
														//VERSION 2.2.0
														//confirmRequestHI1(hi1PetitionSelected, warrantWindowId, gridHI1Id);
														//generateHi1Request(front.globalVariables.isAPI, hi1PetitionSelected, warrantWindow, gridHi1Id);
														confirmHi1RequestFromWarrant(front.globalVariables.isAPI, hi1PetitionSelected.data.HI1_REQUEST_PK_ID, warrantWindow, gridHi1Id);
													}
												}
											});
										} else {
											//VERSION 2.2.0
											//confirmRequestHI1(hi1PetitionSelected, warrantWindowId, gridHI1Id);
											//generateHi1Request(front.globalVariables.isAPI, hi1PetitionSelected, warrantWindow, gridHi1Id);
											confirmHi1RequestFromWarrant(front.globalVariables.isAPI, hi1PetitionSelected.data.HI1_REQUEST_PK_ID, warrantWindow, gridHi1Id);
										}
									}
								}
							 }),
							rejectButtonHi1 = Ext.create('front.button',{
								itemId:'rejectRequestHI1_Front',
								id: me.id+'_rejectHi1Button',
								//iconCls : 'rejectRequestHIA',
								//tooltip: 'Rechazar Petici&oacute;n',
								text: 'Rechazar Petici&oacute;n',
								hidden: !ad.actionVariables.MJRechazarPetIlc,
								//scale: 'large',
								//hidden: true,
								//disabled: true,
								listeners:{
									click: function() {
										var warrantWindowId = this.up('window').id;
										var warrantWindow = Ext.getCmp(warrantWindowId);
										//var gridId = Ext.ComponentQuery.query('grid[itemId=warrantRequestGridHI1]')[0].id;
										//var gridHi1Id = warrantWindow.down('grid[itemId=warrantRequestGridHI1]').id;
										var gridId = me.attributes.gridId;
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
																		rejectRequestHI1_Front(selectedReq, warrantWindowId, gridId, rejectWindowId, rejectComment, selectedReq.data.WARRANT_PK_ID);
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
					        		var userName = null;
					        		var editable = 'true';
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
		   			         }),
							confirmChangeForRefusedButton = Ext.create('front.button', {
					        	 id: me.id+'_confirmChangeForRefusedButtonId',
					        	 text: front.multilanguage.hi1ControlModule.form.confirmChangeForRefusedButton[front.language],
					        	 cls:'warrant.form.hi1MainFormPanel.btn.btnConfirmarModificacionDeRechazo',
					        	 hidden: true,
					        	 handler : function(button, event)
					        	 { 	
					        		 var selectRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0];
					        		 processingHasFailed = false;
					        	        	Ext.Ajax.request({
					                			url : '/Hi1ControlModule/ConfirmModifyByRefused', 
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
					                					var windInfo = createWindowInfoOnWindow(title, msgInfo , me.up('window').id, front.globalVariables.INFO, me.attributes.gridId);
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
					        	 cls:'warrant.form.hi1MainFormPanel.btn.btnRechazarModificacionDeRechazo',
					        	 hidden: true,
					        	 handler : function(button, event)
					        	 { 	
					        		 var selectRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0];
					        		 processingHasFailed = false;
					        	        	Ext.Ajax.request({
					                			url : '/Hi1ControlModule/RejectModifyByRefused', 
					                			method: 'POST',
					                			params: {
					                				'hi1_Pk_Id': selectRecord.data.HI1_REQUEST_PK_ID,
					                				'connectedUserName': front.globalVariables.connectedUserName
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
					                					var windInfo = createWindowInfoOnWindow(title, msgInfo , me.up('window').id, front.globalVariables.INFO, me.attributes.gridId);
					                					windInfo.show();
					                	        	}else{
					                	        		var windError = createWindowInfo('Error', 'Error al rechazar la modificaci&oacute;n ' , me.up('window').id, front.globalVariables.ERROR);        	
					                	        		windError.show();
					                					return true;
					                	        	}
					                	        }
					        	        	});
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