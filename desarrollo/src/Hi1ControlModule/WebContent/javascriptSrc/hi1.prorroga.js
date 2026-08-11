/**
 * Definicion del formulario de 
 */

//Panel con los 3 elementos
Ext.define('ilcProrrogaPanel', {
	extend: 'Ext.form.Panel',
	initComponent: function() {
		var me = this;
		Ext.apply(me, {
            anchor: '100% 100%',
			fieldDefaults: {
                labelAlign: 'top'
            },
            region: 'center',
			items: [
        	        //Panel con los 2 primeros elementos. Formulario del Mandamiento y formulario de HI1
					{
	                    xtype: 'form',
	                    id: me.attributes.fpId + '_formWithoutFile',
	                    bodyPadding: '10%',
	                    autoScroll: true,
	                    items: [
	                            {
									xtype: 'fieldcontainer',
									id: me.attributes.fpId + '_warrantPanelbox',
									layout: 'table',
									width: '100%',
									items: [
									        //Formulario del Mandamiento Judicial
												Ext.create('front.warrantFormPanel',{
													id: me.attributes.fpId+'_warrantFormPanel',                     		
							                		itemId: 'container_attr_panel',
							                		attributes: {
							                			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
														* se usara para comprobaciones en el combo de sistema de monitorizacion en DGP*/
							                			formMode: front.globalVariables.formModeEdit,
							                			fpId: me.attributes.fpId,
							                			module: front.auditVariables.ILC_MODULE
							                		}
												})								          			
											]
						          },
						          {
										//	0003128: [HI1] Visualizaci�n de objetivo en ceses y prorrogas
										xtype: 'fieldcontainer',
										id: me.attributes.fpId + '_hi1ObjetivoFormPanelProrrogaBox',
										layout: 'table',
										bodyPadding: '10%',
										width: '100%',
										items: [
												Ext.create('front.hi1PanelForm',{
													id: me.id+'_hi1ObjetivoFormPanelProrroga'
												})
										        
										        ]
									},
								{
									xtype: 'fieldcontainer',
									id: me.attributes.fpId + '_endDatePanelBox',
									layout: 'table',
									bodyPadding: '10%',
									width: '100%',
									items: [
									        
									    Ext.create('Ext.panel.Panel',{
									        bodyPadding:'10%',
									        items: [
												{
													  xtype: 'customFieldset',
													  id: me.attributes.fpId + '_endDateFieldset',
													  width: '100%',
													  //Peticion [CR-0032]
													  title: 'Datos de Fecha',
													  items: [ 										        					                                        
															{
																 xtype: 'form',
																 layout: {
																	 type: 'table',
																	 columns: 2
																 },
																 bodyPadding: '10%',
																 defaults: {
																	 // applied to each contained panel
																	 labelAlign: 'top',
																	 width: '95%'
																 },
																 items: [																	         
																			{
																				 xtype: 'datefield',		//1. FechaInicial
																				 id: me.attributes.fpId+'_startDateProrroga',
																				 name: 'START_DATE_PRORROGA',
																				 labelSeparator : "",
																				 fieldLabel: '<b>Fecha Inicial</b>',
																				 emptyText:'Seleccione Fecha Inicial...',
																				 endDateField: me.attributes.fpId+'_prorrogaDate',
																				 vtype: 'daterange_hi1',
																				 startDay : 1,
																				 dateRangeMax: '', //necesario para el validador de fechas
																				  //Peticion [CR-0032]
																				 allowBlank: false,
																				 /*Atributos necesarios para la validacion de horas*/
														        	        	 listeners:
																				 {
																					 focus: function(datefield,event,eOpts)
																					 {
																						 if(!datefield.readOnly && datefield.editable ){
																							 datefield.expand();																							
																				    	}
																					 },
														        	        		 select: function()
														        	        		 {					
																						 Ext.getCmp(me.attributes.fpId+'_startHourProrroga').setDisabled(false);
														        	        			 Ext.getCmp(me.attributes.fpId+'_startHourProrroga').validate();
														        	        			 Ext.getCmp(me.attributes.fpId+'_prorrogaHour').validate();
														        	        		 }
																				 }
																			},
																			{
																				 xtype: 'timefield',		//2.HoraInicial
																				 id: me.attributes.fpId+'_startHourProrroga',
																				 name: 'START_HOUR_PRORROGA',
																				 labelSeparator : "",
																				 fieldLabel: '<b>Hora Inicial</b>',
																				 startDateField: me.attributes.fpId+'_startDateProrroga',
																				 endDateField: me.attributes.fpId+'_prorrogaDate',
																				 endTimeField: me.attributes.fpId+'_prorrogaHour',
																				 vtype: 'timerange_inicial',
																				 vtypeText:'La hora es inv&aacute;lida',
																				 format: 'H:i:s',
																				 value: '00:00:00',
																				 minValue: '00:00:00',
																				 maxValue: '23:59:59',
																				 disabled: true,
																				  //Peticion [CR-0032]
																				 allowBlank: false
																				 //hidden: true
																				 ,
																				 listeners: 
																				 {   								    	
																					 focus: function(timefield,event,eOpts)
																					 {
																						 if(!timefield.readOnly && timefield.editable ){
																							 timefield.expand();
																						 }
																					 },
																					 select: function()
														        	        		 {
														        	        			 if (Ext.getCmp(me.attributes.fpId+'_startHourProrroga')<=Ext.getCmp(me.attributes.fpId+'_prorrogaHour')){
														        	        				 Ext.getCmp(me.attributes.fpId+'_prorrogaHour').clearInvalid();
														        	        				 this.validate();
														        	        			 }
														        	        		 }
																				 }
																			},
																			{
																				 xtype: 'datefield',		//3. FechaFinal
																				 id: me.attributes.fpId+'_prorrogaDate',
																				 name: 'PRORROGA_DATE',
																				 labelSeparator : "",
																				 fieldLabel: '<b>Fecha Final</b>',
																				 vtype: 'daterange_hi1',
																				 vtypeText:'La fecha es inv&aacute;lida',
																				 startDateField: me.attributes.fpId+'_startDateProrroga',
																				 emptyText:'Seleccione Fecha Final...',
																				 startDay: 1,
																				 dateRangeMin: '', //necesario para el validador de fechas
																				 allowBlank: false,
																				 listeners:
																				 {
																					 focus: function(datefield,event,eOpts)
																					 {
																						 if(!datefield.readOnly && datefield.editable ){
																							 datefield.expand();
																				    	}
																					 },																					 
														        	        		 select: function()
														        	        		 {
																						 Ext.getCmp(me.attributes.fpId+'_prorrogaHour').setDisabled(false);
														        	        			 Ext.getCmp(me.attributes.fpId+'_startHourProrroga').validate();
														        	        			 Ext.getCmp(me.attributes.fpId+'_prorrogaHour').validate();
														        	        		 }
																				 }
																			}, 
																			{
																				 xtype: 'timefield',		//4. HoraFinal
																				 id: me.attributes.fpId+'_prorrogaHour',
																				 name: 'PRORROGA_HOUR',
																				 labelSeparator : "",
																				 fieldLabel: '<b>Hora Final</b>',
																				 format: 'H:i:s',
																				 minValue: '00:00:00',
																				 maxValue: '23:59:59',
																				 value: '23:59:59',
																				 disabled: true,
																				 allowBlank: false,
																				 vtypeText:'La hora es inv&aacute;lida',
																				 /*Atributos necesarios para la validacion de horas*/
																				 startDateField: me.attributes.fpId+'_startDateProrroga',
														        	        	 endDateField: me.attributes.fpId+'_prorrogaDate',
														        	        	 startTimeField: me.attributes.fpId+'_startHourProrroga',
														        	        	 vtype: 'timerange_final',
																				 listeners: 
																				 {   								    	
																					 focus: function(timefield,event,eOpts)
																					 {
																						 if(!timefield.readOnly && timefield.editable ){
																							 timefield.expand();
																				    		}
																					 },
																					 select: function()
														        	        		 {
														        	        			 if (Ext.getCmp(me.attributes.fpId+'_startHourProrroga')<=Ext.getCmp(me.attributes.fpId+'_prorrogaHour')){
														        	        				 Ext.getCmp(me.attributes.fpId+'_startHourProrroga').clearInvalid();
														        	        				 this.validate();
														        	        			 }
														        	        		 }
																				 }
																			}
																		]
																	}
										            
															]
														}
													]
												
									    		})
	
										]
								}
		            	  ],	           
					},
        	   ],
        	   buttons: {
	    			 xtype: 'toolbar',
	    			 weight: -1,
	    			 items: [
							Ext.create('front.button', {
								id: me.attributes.fpId+'sendExtensionButtonId',
								text: front.multilanguage.hi1ControlModule.form.sendButton[front.language],
								disabled: false,
								handler : function() {
									
									var niv = me.down('component[itemId="front.field.NIV"]');
									
									if (Ext.getCmp(me.attributes.fpId+ '_warrantFormPanel').isValid() &&
											Ext.getCmp(me.attributes.fpId+ '_prorrogaDate').getRawValue() != "" &&
											Ext.getCmp(me.attributes.fpId + '_prorrogaHour').isValid()
											//a�adimos las validaciones del campo fecha inicial
											&& Ext.getCmp(me.attributes.fpId+ '_startDateProrroga').getRawValue() != "" &&
											Ext.getCmp(me.attributes.fpId + '_startHourProrroga').isValid() &&
											niv.isValid()
											){
																		
											var ventanaGuardado = Ext.MessageBox.wait('Generando peticion de prorroga... ');
											
											var warrantDocumentDate = Ext.Date.format(Ext.getCmp(me.attributes.fpId + '_warrantDocumentDate').value,'d/m/Y');
											var warrantAttachmentId = Ext.getCmp(me.attributes.fpId + '_warrantAttachmentId').getValue();
											var provinceId = Ext.getCmp(me.attributes.fpId + '_idComboProvinces').getValue();
											var townId = Ext.getCmp(me.attributes.fpId + '_idComboTowns').getValue();
											var courtId = Ext.getCmp(me.attributes.fpId + '_idComboCourts').getValue();
											var procedureTypeId = Ext.getCmp(me.attributes.fpId + '_idComboProcedureTypes').getValue();
											var procedureNumber = Ext.getCmp(me.attributes.fpId + '_ProcedureNumber').getValue();
											var codGrupo = Ext.getCmp(me.attributes.fpId + '_idComboUserGroupsWarrant').getValue();
											var sistema = Ext.getCmp(me.attributes.fpId + '_idComboLeasWarrant');
			
												var isOmv = checkCspsIsOMV(me.attributes.cspStandard);
												
												//Hacemos la llamada al Servlet para generar el nuevo mandamiento
												//Para solucionar el ticket 0004061 se ha cambiado la llamada al servlet GetNewWarrantId por SaveNewWarrant,
												//unificando la creacion de mandamientos de altas. prorrogas y ceses
												Ext.Ajax.request({
													url : "/FrontDAPI/SaveNewWarrant" ,
													method: 'POST',
													params: {
														'PROCEDURE_TYPE_ID': procedureTypeId,
														'PROCEDURE_NUMBER': procedureNumber,
														'NUM_CONTAINED_REQUESTS': 0,
														'COURT_ID': courtId,
														'CSP_ID': me.attributes.cspId,
														'SYSTEM': sistema.value,
														'WARRANT_ATTACHMENT_ID': warrantAttachmentId,
														'WARRANT_DOCUMENT_DATE': warrantDocumentDate,
														'NUM_REF_INTERNA': me.attributes.numRefInterna,
														'USER_COD_GRUPO': codGrupo,
														'MODULE_ID': front.auditVariables.ILC_MODULE,
														'WARRANT_ROOT_ID' : me.attributes.warrantRootId	
												    },
													success: function(response){
														var json = doJSON(response.responseText);
														if(json.success)
														{
															var newWarrantId = getParametro(json.parametros,'warrantIdInserted').valor;
															/*Insertamos la accion de auditoria de creacion de mandamiento*/
															callAuditWarrant(newWarrantId, front.audit.actions.warrantModule.create);
															//saveExtensionRequest(me.attributes.fpId, me.attributes.hi1PkId, me.attributes.windowId, newWarrantId, isOmv, ventanaGuardado);												
															saveExtensionRequest(me.attributes.fpId, me.attributes.hi1PkId, me.attributes.windowId, me.attributes.isRejected, newWarrantId, isOmv, ventanaGuardado, me);
														}else{
															//Se pone este tipo de mensaje debido a que si renderizamos a la ventana de la prorroga se descuadra, 
															//por lo que hay que renderizarlo al grid de detras y que enmascare la ventana
															ventanaGuardado.close();
															var buttonFunction =  function(button, event)
											        		{ 
																Ext.getCmp(me.attributes.fpId+'_extensionMsg'+'_msgWindow').close();
											        			Ext.getCmp(me.attributes.windowId).destroy();							        			
											        		};
											        		var title = "ERROR";
											        		var msg = " Ha habido un error al guardar la prorroga.";
											        		var messageWindow = Ext.create('front.customMessageWindow2',{
											        			id: me.attributes.fpId+'_extensionMsg'+'_msgWindow',
											        			attributes:{
											        				title: title,
											        				value: msg,
											        				compId: me.attributes.windowId,
											        				windowId: me.attributes.gridId,
											        				windType: 'error',
											        				buttFunc: buttonFunction,
											        				msgWindowId: me.attributes.fpId+'_extensionMsg'+'_msgWindow'
											        			}
											        		});
											        		messageWindow.show();
															
															Ext.Ajax.request({
																url : 'WriteLog?error_info=error&mensaje=ERROR en la obtencion de datos del Warrant',
																method: 'POST'
															}); 
														}
													},
													failure: function (response){
														ventanaGuardado.close();
														var buttonFunction =  function(button, event)
										        		{ 
															Ext.getCmp(me.attributes.fpId+'_extensionMsg'+'_msgWindow').close();
										        			Ext.getCmp(me.attributes.windowId).destroy();
										        		};
										        		var title = "ERROR";
										        		var msg = "Ha habido un error al guardar la prorroga.";
										        		var messageWindow = Ext.create('front.customMessageWindow2',{
										        			id: id+'_extensionMsg'+'_msgWindow',
										        			attributes:{
										        				title: title,
										        				value: msg,
										        				compId: me.attributes.windowId,
										        				windowId: me.attributes.gridId,
										        				windType: 'error',
										        				buttFunc: buttonFunction,
										        				msgWindowId: me.attributes.fpId+'_extensionMsg'+'_msgWindow'
										        			}
										        		});
										        		messageWindow.show();
														
														Ext.Ajax.request({
															url : 'WriteLog?error_info=error&mensaje=ERROR en la obtencion de datos del Warrant',
															method: 'POST'
														});  
													}	
												});
										} else {
											
											var buttonFunction =  function(button, event)
							        		{ 
												Ext.getCmp(me.attributes.fpId+'_saveExtensionMsg'+'_msgWindow').close();
												Ext.getCmp(me.attributes.windowId).unmask();
							        			Ext.getCmp(me.attributes.gridId).mask();
							        		};
							        		var title = "ERROR";
							        		var msg = " El formulario no es v&aacute;lido.";
							        		var messageWindow = Ext.create('front.customMessageWindow2',{
							        			id: me.attributes.fpId+'_saveExtensionMsg'+'_msgWindow',
							        			attributes:{
							        				title: title,
							        				value: msg,
							        				compId: me.attributes.windowId,
							        				windowId: me.attributes.gridId,
							        				windType: 'error',
							        				buttFunc: buttonFunction,
							        				msgWindowId: me.attributes.fpId+'_saveExtensionMsg'+'_msgWindow'
							        			}
							        		});
							        		messageWindow.show();
											
										}
											
									}
							})
						]
				},
			   listeners: {
					beforeRender: function(){
						/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
						 * correspondiente al boton de EDITAR*/
						var warrantForm = Ext.getCmp(me.attributes.fpId + '_warrantFormPanel');
						warrantForm.dockedItems.getAt(0).hide();
						//Cargamos los datos del Mandamiento Judicial
						  Ext.Ajax.request({
								url : "LoadWarrantData" ,
								method: 'POST',
								params: {
									warrantPkId: me.attributes.warrantId				
							    },
							    success: function (result, request) {
							    	
							    	var json = doJSON(result.responseText);
		
									//Funcion que carga los datos en el formulario
							    	loadWarrantFromHi1(me.attributes.fpId, json.COURT_ID, json.WARRANT_PK_ID, json.PROCEDURE_NUMBER, json.PROCEDURE_TYPE_ID, json.CSP_ID, me.attributes.leaAlias, json.COD_GRUPO);
							    	
							    	//Funcion que deshabilita los campos que no sean editables
									disableWarrantFromHi1(me.attributes.fpId);
							    }
						  });
						  /********CARGAMOS LA FECHA DEL ULTIMO ALTA O PRORROGA**********/
						  Ext.Ajax.request({
								url : "LoadLastILCDate" ,
								method: 'POST',
								params: {
									hi1_Req_PkId: me.attributes.hi1PkId 
							    },
							    success: function (result, request) {
							    	var json = doJSON(result.responseText);
							    	if(json.success){
							    		var finalDate = getParametro(json.parametros, 'last_final_date').valor;
							    		var myDate = Ext.Date.parse(finalDate, 'dmY');
							    		Ext.getCmp(me.attributes.fpId+ '_startDateProrroga').setValue(myDate);
							    		Ext.getCmp(me.attributes.fpId+'_startHourProrroga').setDisabled(false);
							    	}									
							    }, 
							    failure: function(result, request) {
									Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadLastILCRequestDate',
										method: 'POST'
									}); 
							    }							    
						  });
						  /*****************CARGAMOS LOS DATOS DEL OBJETIVO***************************/
						  //0003128: [HI1] Visualizaci�n de objetivo en ceses y prorrogas
						  var hi1FormId = me.id+'_hi1ObjetivoFormPanelProrroga';
						  datosPeticionProrrogasCeses(hi1FormId, me.attributes.hi1PkId, false);	  
					}
			}
		});
		
		me.callParent(arguments);
	}
});	

/**
 * Llamada del formulario de PRORROGA
 * @param record
 * @param gridId
 */
function getExtensionFormPanel(row, windowId, rejection){
	
	var id = Ext.id();
	var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;
	
	//Panel con los 2 primeros elementos. Formulario del Mandamiento y formulario de HI1
	prorrogaForm = Ext.create('Ext.panel.Panel',{
		layout: 'border',
		items: [
		     				   						
					Ext.create('ilcProrrogaPanel',{
						id: id + '_ilcProrrogaPanel',
						layout: 'fit',
						attributes: {
							fpId: id,
							warrantId: row.data.WARRANT_ID,
							cspId: row.data.CSP_ID,
							cspStandard: row.data.CSP_STANDARD,
							hi1PkId: row.data.HI1_REQUEST_PK_ID,
							windowId: windowId,
							gridId: gridId,
							leaAlias: row.data.LEA_ALIAS,
							fechaFinalAlta: row.data.START_DATE,
							isRejected: rejection
						}								
					})
					,
					//Archivo del Mandamiento Judicial
					Ext.create( 'front.panel.PDF',{
		    			id: id + '_PDF_panel',
		    			resizable: true,
		    			region: 'south',
		    			height: '33%',
			        	attributes:{
			        		//Pasamos como parametro el warrant_attach_id
			        		warrant_id: null
			        	}
			        })
			  ]
		});	
	return prorrogaForm;
}


function onFechaFinalHi1(obj, fpId){
	
	var horaFinal = Ext.getCmp(fpId+'_toHour');
	horaFinal.enable();
	
}

/**
 * Funci�n a la que llamamos al servlet para guardar la petici�n de PRORROGAS
 * 
 */
function saveExtensionRequest(formId, oldHi1RequestId, windowId, isRejected, newWarrantId, isOmv, ventanaGuardado, parentPanel){
	
	var prorrogaDate = Ext.getCmp(formId+'_prorrogaDate').getValue();
	var prorrogaHour = Ext.getCmp(formId+'_prorrogaHour').getValue();
	var priorityId = parentPanel.down('component[itemId=priorityCombo]').getValue();
	
	//Peticion [CR-0032] -- Se a�ade la fecha inicio de la prorroga como par�metro
	var prorrogaStartDate = Ext.getCmp(formId+'_startDateProrroga').getValue();
	var prorrogaStartHour = Ext.getCmp(formId+'_startHourProrroga').getValue();
	var userCodGrupo = Ext.getCmp(formId + '_idComboUserGroupsWarrant');
	var niv = parentPanel.down('component[itemId=front.field.NIV]').getValue();
	//Formateamos las fechas
	prorrogaStartDate =  formatExtJsDateStr(prorrogaStartDate);
	prorrogaDate =  formatExtJsDateStr(prorrogaDate);
	//Formateamos las horas
	prorrogaStartHour =  formatExtJsHourStr(prorrogaStartHour);
	prorrogaHour =  formatExtJsHourStr(prorrogaHour);
	
	
	Ext.Ajax.request({
		url : 'SaveHi1ExtensionRequest',
		method: 'POST',
		params: 
	  	  { 
			fileTypeId: hi1.globalVariables.fileTypeProrroga,
			oldHi1RequestId : oldHi1RequestId,
			warrantId : newWarrantId,
			prorrogaDate: prorrogaDate,
			prorrogaHour: prorrogaHour,
			priorityId: priorityId,
			niv: niv,
			//0003140: Error en el c�digo de grupo al crear ceses y pr�rrogas
			//cogemos el codigo de grupo seleccionado en el combo
			'CODIGO_GRUPO': userCodGrupo.value,
			//Peticion [CR-0032]
			prorrogaStartDate: prorrogaStartDate,
			prorrogaStartHour: prorrogaStartHour
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			,user_HNode_PkId: front.globalVariables.adHierarchyNodeId,
			rejected: isRejected
	  	  },
		success: function (result, request)
		{
			var json = doJSON(result.responseText);
			if(json.success){
				 var hi1ExtensionId = getParametro(json.parametros, 'hi1ExtensionId').valor;
				 //Auditamos la accion de prorrogar una petici�n	
				 if(isRejected == "true"){
					 callAuditILCModule(hi1ExtensionId, front.audit.actions.ILCmodule.generateProRej);
				 }else{
					 callAuditILCModule(hi1ExtensionId, front.audit.actions.ILCmodule.generatePro);
				 }
				 
				 if (ad.actionVariables.MJConfirmarPetIlc){				 
					 sendExtensionRequest(windowId, hi1ExtensionId, isOmv, ventanaGuardado);
				 } else {			
					ventanaGuardado.close(); 
					var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;	
					var buttonFunction =  function(button, event)
	        		{ 
						Ext.getCmp(id+'_saveExtensionMsg'+'_msgWindow').close();
	        			Ext.getCmp(windowId).destroy();
	        			Ext.getCmp(gridId).unmask();
	        			Ext.getCmp(gridId).store.load();
	        		};
	        		var title = "INFO";
	        		var msg = " La peticion de Prorroga se ha guardado correctamente.";
	        		var messageWindow = Ext.create('front.customMessageWindow2',{
	        			id: id+'_saveExtensionMsg'+'_msgWindow',
	        			attributes:{
	        				title: title,
	        				value: msg,
	        				compId: windowId,
	        				windowId: gridId,
	        				windType: 'info',
	        				buttFunc: buttonFunction,
	        				msgWindowId: id+'_saveExtensionMsg'+'_msgWindow'
	        			}
	        		});
	        		messageWindow.show();

				 }				 
			}else{
				ventanaGuardado.close();
				var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;	
				var buttonFunction =  function(button, event)
        		{ 
					Ext.getCmp(id+'_saveExtensionMsg'+'_msgWindow').close();
					Ext.getCmp(windowId).unmask();
        			Ext.getCmp(gridId).mask();
        		};
        		var title = "ERROR";
        		var msg = " Se ha producido un error al guardar la petici&oacute;n.";
        		var messageWindow = Ext.create('front.customMessageWindow2',{
        			id: id+'_saveExtensionMsg'+'_msgWindow',
        			attributes:{
        				title: title,
        				value: msg,
        				compId: windowId,
        				windowId: gridId,
        				windType: 'error',
        				buttFunc: buttonFunction,
        				msgWindowId: id+'_saveExtensionMsg'+'_msgWindow'
        			}
        		});
        		messageWindow.show();
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveHi1ExtensionRequest',
					method: 'POST'
				});  
			} 	
	 	},
	 	failure: function (result,request){
	 		ventanaGuardado.close();
	 		var title = 'ERROR';
			var msgError = 'Se ha producido un error al guardar la petici&oacute;n.';
			var windError = hi1CreateWindowInfo(title, msgError , 'hi1GridId'+front.globalVariables.formOrGrid , front.globalVariables.ERROR);
			windError.show();
			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveHi1ExtensionRequest',
				method: 'POST'
			});  
			return;
		}
	});

}

/**
 * Funcion que llamamos para generar el archivo XML de la PRORROGA
 */
function sendExtensionRequest(windowId, hi1ExtensionId, isOmv, ventanaGuardado){
	
	var gridId = 'hi1GridId' + hi1.globalVariables.formOrGrid;
	
	// Llamamos al servlet de creacion del archivo de CESE
	Ext.Ajax.request({
		url : 'SendHi1FileRequest',
		method: 'POST',
		waitMsg : 'Generando Archivo...',
		timeout: 90000,
		params: {
			hi1_request_id: hi1ExtensionId,
			is_omv: isOmv
		},
		success: function (result,request)
    		{
			  var json = doJSON(result.responseText);
    		  if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
    		  {
    			  ventanaGuardado.close();
    			  //var generatedFile = getParametro(json.parametros, "generatedFile").valor;
    			  //var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
    			  //Auditamos la peticion
   			  	  callAuditILCModule(hi1ExtensionId, front.audit.actions.ILCmodule.confirmPro);  			  	
    			  var buttonFunction =  function(button, event)
	        		{ 
						Ext.getCmp(windowId+'_saveExtensionMsg'+'_msgWindow').close();
	        			Ext.getCmp(windowId).destroy();
	        			Ext.getCmp(gridId).unmask();
	        			Ext.getCmp(gridId).store.load();
	        		};
	        		var title = "INFO";
	        		var msg = "Se ha generado la petici&oacute;n correctamente.";
	        		var messageWindow = Ext.create('front.customMessageWindow2',{
	        			id: windowId+'_saveExtensionMsg'+'_msgWindow',
	        			attributes:{
	        				title: title,
	        				value: msg,
	        				compId: windowId,
	        				windowId: gridId,
	        				windType: 'info',
	        				buttFunc: buttonFunction,
	        				msgWindowId: windowId+'_saveExtensionMsg'+'_msgWindow'
	        			}
	        		});
	        		messageWindow.show();

    		  }
    		  else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
			  {
				showSessionExpiredWindow();
			  }
    		  else
    		  {	    	 
    			  	ventanaGuardado.close();
					var title = 'ERROR';
					var msgError = getParametro(json.parametros, 'msg').valor;
					var windError = hi1CreateWindowInfo(title, msgError , windowId, front.globalVariables.ERROR);
					windError.show();
					
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SendHi1FileRequest al generar una prorroga&audit=false',
						method: 'POST'
					}); 
    		  }

    	 	},
    	 	failure: function (result,request)
    		{
    	 		ventanaGuardado.close();
    	 		var title = 'ERROR';
				var msgError = 'No se ha podido generar el archivo.';
				var windError = hi1CreateWindowInfo(title, msgError , windowId, front.globalVariables.ERROR);
				windError.show();
    	 		
    	 		//Se escribe en los logs 
    	 		Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendHi1FileRequest al generar una prorroga&audit=false',
					method: 'POST'
				});
    	 		
    		}	
			
		});
	
}

/**
 * Funcion que carga los datos del Mandamiento (los que se necesiten para prorrogas y ceses)
 */
function loadWarrantFromHi1(fpId, courtId, warrantId, procedureNumber, procedureTypeId, cspId, leaAlias, codGrupo){
	
	initCourtCombos(courtId, warrantId, fpId);
	
	Ext.getCmp(fpId+'_ProcedureNumber').setValue(procedureNumber);
	Ext.getCmp(fpId+'_idComboProcedureTypes').setValue(procedureTypeId);
	var cspCombo = Ext.getCmp(fpId + '_idComboCSPWarrant');
	cspCombo.store.load({
		params: {
			'csp_id': cspId
		},
		callback: function(records, operation, success){
			if (success == true) {
	    		cspCombo.setReadOnly(true);
				cspCombo.setValue(cspId);
	    		cspCombo.setEditable(false);
	        } 
		}
	});
	
	//Cargamos el combo de leas. Se le tiene que pasar el LEA_ALIAS de la peticion de ALTA.
	var comboLeas = Ext.getCmp(fpId+'_idComboLeasWarrant');
	comboLeas.setValue(leaAlias);
	comboLeas.setReadOnly(false);
	comboLeas.setEditable(true);
	
	//Cargamos el combo de grupo con los datos del mandamiento
	var comboCodGrupo = Ext.getCmp(fpId + '_idComboUserGroupsWarrant');
	comboCodGrupo.store.load({
		params:{
			'userName': front.globalVariables.userName,
			'codGrupo': front.globalVariables.codGrupo
		},
		callback : function(records, options, success) {
			comboCodGrupo.setValue(codGrupo);
	    }
	});
}

/**
 * Funcion que deshabilita campos del formulario de prorroga de Hi1
 */
function disableWarrantFromHi1(fpId){
	
	Ext.getCmp(fpId+'_idComboCSPWarrant').setReadOnly(true);
	Ext.getCmp(fpId+'_idComboCSPWarrant').setEditable(false);
	//Ext.getCmp(fpId+'_idComboLeasWarrant').setReadOnly(true);
	//Ext.getCmp(fpId+'_idComboLeasWarrant').setEditable(false);
	
}



/**
 * Funcion que devuelve un boolean para saber si la peticion ha sido rechazada
 * @param hi1PkId
 * @returns
 */
function getRejection(hi1PkId){
	
	return new Promise(function (resolve, reject){
		Ext.Ajax.request({
			url : 'GetRejection',
			method: 'POST',
			timeout: 90000,
			params:{
				hi1_pk_id: hi1PkId
			},
			success: function (result,request)
			{
				var json = doJSON(result.responseText);
				if(json.success)
				{		
					var rejection = getParametro(json.parametros, "hi1_rejection").valor
					resolve(rejection);
				}
				else
				{
					reject();
				}
			},
			failure: function (result,request)
			{
				callWritelogError(front.modules.cd_module, 'ERROR en la llamada al Servlet GetRejection', false);
				reject();
			}
		});
	});
}