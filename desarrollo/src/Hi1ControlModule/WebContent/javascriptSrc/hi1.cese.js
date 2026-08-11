/**
 * Definicion del formulario de CESE
 */
Ext.define('ilcCesePanel', {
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
										id: me.attributes.fpId + '_hi1ObjetivoFormPanelCeseBox',
										layout: 'table',
										bodyPadding: '10%',
										width: '100%',
										items: [
												Ext.create('front.hi1PanelForm',{
													id: me.id+'_hi1ObjetivoFormPanelCese'
												})
										        
										        ]
									},
								{
									xtype: 'fieldcontainer',
									id: me.attributes.fpId + '_endDatePanelBox',
									layout: 'table',
									width: '100%',
									items: [									        
										Ext.create('Ext.panel.Panel',{
										    bodyPadding:'10%',
										    items: [											
												{
													  xtype: 'customFieldset',
													  id: me.attributes.fpId + '_endDateFieldset',
													  width: '100%',
													  title: 'Datos de Fecha Final',
													  items: [ 										        					                                        
																{
																	 xtype: 'form',
																	 layout: {
																		 type: 'table',
																		 columns: 4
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
																					 id: me.attributes.fpId+'_startDateAlta',
																					 name: 'START_DATE_ALTA',
																					 labelSeparator : "",
																					 fieldLabel: '<b>Fecha Inicial</b>',																			 
																					 value: me.attributes.fechaFinalAlta,
																					 endDateField: me.attributes.fpId+'_cessationDate',
																					 vtype: 'daterange_cese',
																					 startDay : 1,
																					 dateRangeMax: '', //necesario para el validador de fechas
																					 hidden: true
																				},
																				{
															        	        	 xtype: 'timefield',		//2.HoraInicial
															        	        	 id: me.attributes.fpId+'_fromHourAlta',
															        	        	 name: 'START_HOUR_ALTA',
															        	        	 labelSeparator : "",
															        	        	 fieldLabel: '<b>Hora Inicial</b>',
															        	        	 startDateField: me.attributes.fpId+'_startDateAlta',
															        	        	 endDateField: me.attributes.fpId+'_cessationDate',
															        	        	 endTimeField: me.attributes.fpId+'_cessationHour',
															        	        	 vtype: 'timerange_inicial',
															        	        	 vtypeText:'La hora es inv&aacute;lida',
															        	        	 format: 'H:i:s',
															        	        	 value: '00:00:00',
															        	        	 minValue: '00:00:00',
															        	        	 maxValue: '23:59:59',
															        	        	 disabled: false,															        	        	 
															        	        	 hidden: true
															        	        },
																				{
																					 xtype: 'datefield',		//3. FechaFinal
																					 id: me.attributes.fpId+'_cessationDate',
																					 name: 'CESSATION_DATE',
																					 labelSeparator : "",
																					 fieldLabel: '<b>Fecha Final</b>',
																					 vtype: 'daterange_cese',
																					 emptyText:'Seleccione Fecha Final...',
																					 startDateField: me.attributes.fpId+'_startDateAlta',
																					 startDay : 1,
																					 dateRangeMin: '', //necesario para el validador de fechas
																					 allowBlank: false,
																					 listeners:
																					 {
																						 focus: function(datefield,event,eOpts)
																						 {
																							 if(!datefield.readOnly && datefield.editable ){
																								 datefield.expand();
																								 Ext.getCmp(me.attributes.fpId+'_cessationHour').setDisabled(false);
																					    		}
																						 }
																					 }
																				}, 
																				{
																					 xtype: 'timefield',		//4. HoraFinal
																					 id: me.attributes.fpId+'_cessationHour',
																					 name: 'CESSATION_HOUR',
																					 labelSeparator : "",
																					 fieldLabel: '<b>Hora Final</b>',
																					 format: 'H:i:s',
																					 startDateField: me.attributes.fpId+'_startDateAlta',
															        	        	 endDateField: me.attributes.fpId+'_cessationDate',
															        	        	 startTimeField: me.attributes.fpId+'_fromHourAlta',
																					 minValue: '00:00:00',
																					 maxValue: '23:59:59',
																					 value: '23:59:59',
																					 disabled: true,
																					 allowBlank: false,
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
																							this.validate();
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
									id: me.attributes.fpId+'sendCessationButtonId',
									text: front.multilanguage.hi1ControlModule.form.sendButton[front.language],
									disabled: false,
									handler : function() {
										
										if (Ext.getCmp(me.attributes.fpId+ '_warrantFormPanel').isValid() &&
												Ext.getCmp(me.attributes.fpId+ '_cessationDate').getRawValue() != "" &&
												Ext.getCmp(me.attributes.fpId + '_cessationHour').isValid()){																		
											//0003196: Fechas de mandamiento err�neas en pr�rrogas y ceses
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
											
											var ventanaGuardado = Ext.MessageBox.wait('Generando peticion de cese ...');
											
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
														saveCessationRequest(me.attributes.fpId, me.attributes.hi1PkId, me.attributes.windowId, me.attributes.isRejected, newWarrantId, isOmv, ventanaGuardado, me);
													} else {
														ventanaGuardado.close();
														var buttonFunction =  function(button, event)
										        		{ 
															Ext.getCmp(me.attributes.fpId+'_saveCessationMsg'+'_msgWindow').close();
															Ext.getCmp(me.attributes.windowId).unmask();
										        			Ext.getCmp(me.attributes.gridId).mask();
										        		};
										        		var title = "ERROR";
										        		var msg = " Se ha producido un error al guardar la petici&oacute;n.";
										        		var messageWindow = Ext.create('front.customMessageWindow2',{
										        			id: me.attributes.fpId+'_saveCessationMsg'+'_msgWindow',
										        			attributes:{
										        				title: title,
										        				value: msg,
										        				compId: me.attributes.windowId,
										        				windowId: me.attributes.gridId,
										        				windType: 'error',
										        				buttFunc: buttonFunction,
										        				msgWindowId: me.attributes.fpId+'_saveCessationMsg'+'_msgWindow'
										        			}
										        		});
										        		messageWindow.show(); 
													}
												},
												failure: function (response){
													ventanaGuardado.close();
													var buttonFunction =  function(button, event)
									        		{ 
														Ext.getCmp(me.attributes.fpId+'_saveCessationMsg'+'_msgWindow').close();
														Ext.getCmp(me.attributes.windowId).unmask();
									        			Ext.getCmp(me.attributes.gridId).mask();
									        		};
									        		var title = "ERROR";
									        		var msg = " Se ha producido un error al guardar el Mandamiento Judicial.";
									        		var messageWindow = Ext.create('front.customMessageWindow2',{
									        			id: me.attributes.fpId+'_saveExtensionMsg'+'_msgWindow',
									        			attributes:{
									        				title: title,
									        				value: msg,
									        				compId: me.attributes.windowId,
									        				windowId: me.attributes.gridId,
									        				windType: 'error',
									        				buttFunc: buttonFunction,
									        				msgWindowId: me.attributes.fpId+'_saveCessationMsg'+'_msgWindow'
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
												Ext.getCmp(me.attributes.fpId+'_saveCessationMsg'+'_msgWindow').close();
												Ext.getCmp(me.attributes.windowId).unmask();
							        			Ext.getCmp(me.attributes.gridId).mask();
							        		};
							        		var title = "ERROR";
							        		var msg = " El formulario no es v&aacute;lido.";
							        		var messageWindow = Ext.create('front.customMessageWindow2',{
							        			id: me.attributes.fpId+'_saveCessationMsg'+'_msgWindow',
							        			attributes:{
							        				title: title,
							        				value: msg,
							        				compId: me.attributes.windowId,
							        				windowId: me.attributes.gridId,
							        				windType: 'error',
							        				buttFunc: buttonFunction,
							        				msgWindowId: me.attributes.fpId+'_saveCessationMsg'+'_msgWindow'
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
									warrantPkId: me.attributes.warrantId,
									hi1PkId: me.attributes.hi1PkId
							    },
							    success: function (result, request) {	
							    	
							    	var json = doJSON(result.responseText);
							    	//Funcion que carga los datos en el formulario
							    	loadWarrantFromHi1(me.attributes.fpId, json.COURT_ID, json.WARRANT_PK_ID, json.PROCEDURE_NUMBER, json.PROCEDURE_TYPE_ID, json.CSP_ID,  me.attributes.leaAlias, json.COD_GRUPO);
								    //Funcion que deshabilita los campos que no sean editables
									disableWarrantFromHi1(me.attributes.fpId);						    	
						
							    }
						  });
						  /*****************CARGAMOS LOS DATOS DEL OBJETIVO***************************/
						  //0003128: [HI1] Visualizaci�n de objetivo en ceses y prorrogas
						  var hi1FormId = me.id+'_hi1ObjetivoFormPanelCese';
						  datosPeticionProrrogasCeses(hi1FormId, me.attributes.hi1PkId, true);
					}
			}
		});
		me.callParent(arguments);
	}
});	

/**
 * Llamada del formulario de CESE
 * @param record
 * @param gridId
 */
function getCessationFormPanel(row, windowId, rejection){
	
	var id = Ext.id();
	var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;
	
	ceseForm = Ext.create('Ext.panel.Panel',{
		layout: 'border',
		items: [
		     		//Panel del formulario de CESE		   						
					Ext.create('ilcCesePanel',{
						id: id + '_ilcCesePanel',
						layout: 'fit',
						attributes: {
							fpId: id,
							warrantId: row.data.WARRANT_ID,
							warrantRootId: row.data.WARRANT_ROOT_ID,
							numRefInterna: row.data.NUM_REF_INTERNA,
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
		    			region: 'south',
		    			resizable: true,
		    			height: '33%',
			        	attributes:{
			        		//Pasamos como parametro el warrant_attach_id
			        		warrant_id: null
			        	}
			        })
			  ]
	});
	
	return ceseForm;
}

/**
 * Funcion en la que llamamos al servlet para realizar el CESE de una peticion
 * 
 */
function saveCessationRequest(formId, oldHi1RequestId, windowId, isRejected, newWarrantId, isOmv, ventanaGuardado, me){

	var cessationDate = Ext.getCmp(formId + '_cessationDate').getValue();
	var cessationHour = Ext.getCmp(formId + '_cessationHour').getValue();
	var userCodGrupo = Ext.getCmp(formId + '_idComboUserGroupsWarrant');
	var priorityId = me.down('component[itemId=priorityCombo]').getValue();
	var niv = me.down('component[itemId=front.field.NIV]').getValue();
	cessationDate =  formatExtJsDateStr(cessationDate);
	cessationHour =  formatExtJsHourStr(cessationHour);
	
	var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;	
		
		Ext.Ajax.request({
		url : 'SaveHi1CessationRequest',
		method: 'POST',
		params: {
			fileTypeId : hi1.globalVariables.fileTypeCese,
			oldHi1RequestId : oldHi1RequestId,
			warrantId: newWarrantId,
			cessationDate: cessationDate,
			cessationHour: cessationHour,
			priorityId: priorityId,
			niv: niv,
			//0003140: Error en el c�digo de grupo al crear ceses y pr�rrogas
			//pasamos el codigo de grupo seleccionado en el combo
			'CODIGO_GRUPO': userCodGrupo.value,
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			user_HNode_PkId: front.globalVariables.adHierarchyNodeId,
			rejected: isRejected
	  	  },
		success: function (result, request){	
			var json = doJSON(result.responseText);
			if(json.success){
				var hi1CessationId = getParametro(json.parametros, 'hi1CessationId').valor;			 
				//Auditamos la accion de cesar una petici�n
				 if(isRejected == "true"){
					 callAuditILCModule(hi1CessationId, front.audit.actions.ILCmodule.generateCesRej);
				 }else{
					 callAuditILCModule(hi1CessationId, front.audit.actions.ILCmodule.generateCes);
				 }
				//###MULTI ---quitar esto para que funcione bien
				if(front.globalVariables.isAPI==='true'){
					autoGeneracionCeseAPI(formId, oldHi1RequestId, windowId, newWarrantId, isOmv, ventanaGuardado, me, hi1CessationId);
				}else{
					if (ad.actionVariables.MJConfirmarPetIlc){
						sendCessationRequest(windowId, hi1CessationId, isOmv, ventanaGuardado, windowId);
					} else {
						ventanaGuardado.close(); 
						
						var buttonFunction =  function(button, event)
		        		{ 
							Ext.getCmp(id+'_saveCessationMsg'+'_msgWindow').close();
		        			Ext.getCmp(windowId).destroy();
		        			Ext.getCmp(gridId).unmask();
		        			Ext.getCmp(gridId).store.load();
		        		};
		        		var title = "INFO";
		        		var msg = " La petici&oacute;n de CESE se ha guardado correctamente.";
		        		var messageWindow = Ext.create('front.customMessageWindow2',{
		        			id: id+'_saveCessationMsg'+'_msgWindow',
		        			attributes:{
		        				title: title,
		        				value: msg,
		        				compId: windowId,
		        				windowId: gridId,
		        				windType: 'info',
		        				buttFunc: buttonFunction,
		        				msgWindowId: id+'_saveCessationMsg'+'_msgWindow'
		        			}
		        		});
		        		messageWindow.show();  				
					}
				}
			} else {
				ventanaGuardado.close();
				var buttonFunction =  function(button, event)
        		{ 
					Ext.getCmp(id+'_saveCessationMsg'+'_msgWindow').close();
					Ext.getCmp(windowId).unmask();
        			Ext.getCmp(gridId).mask();
        		};
        		var title = "ERROR";
        		var msg = " Se ha producido un error al guardar la petici&oacute;n.";
        		var messageWindow = Ext.create('front.customMessageWindow2',{
        			id: id+'_saveCessationMsg'+'_msgWindow',
        			attributes:{
        				title: title,
        				value: msg,
        				compId: windowId,
        				windowId: gridId,
        				windType: 'error',
        				buttFunc: buttonFunction,
        				msgWindowId: id+'_saveCessationMsg'+'_msgWindow'
        			}
        		});
        		messageWindow.show();
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveHi1CessationRequest',
					method: 'POST'
				});  
				return;
			} 			
	 	},
	 	failure: function (result,request){	
	 		ventanaGuardado.close();
	 		var buttonFunction =  function(button, event)
    		{ 
				Ext.getCmp(id+'_saveCessationMsg'+'_msgWindow').close();
				Ext.getCmp(windowId).unmask();
    			Ext.getCmp(gridId).mask();
    		};
    		var title = "ERROR";
    		var msg = " Se ha producido un error al guardar la petici&oacute;n.";
    		var messageWindow = Ext.create('front.customMessageWindow2',{
    			id: id+'_saveCessationMsg'+'_msgWindow',
    			attributes:{
    				title: title,
    				value: msg,
    				compId: windowId,
    				windowId: gridId,
    				windType: 'error',
    				buttFunc: buttonFunction,
    				msgWindowId: id+'_saveCessationMsg'+'_msgWindow'
    			}
    		});
    		messageWindow.show();
			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveHi1CessationRequest',
				method: 'POST'
			});  
			return;
		}
	}); 
	
}

/**
 * Funcion utilizada para genera el archivo XML de la peticion de CESE 
 */
function sendCessationRequest(fpId, hi1CessationId, isOmv, ventanaGuardado, windowId){
	
	var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;
	
	// Llamamos al servlet de creacion del archivo de CESE de XML
	Ext.Ajax.request({
		url : 'SendHi1FileRequest',
		method: 'POST',
		waitMsg : 'Generando Archivo...',
		timeout: 90000,
		params:{
			hi1_request_id: hi1CessationId,
			is_omv: isOmv
		},
		success: function (result,request) {
			  var json = doJSON(result.responseText);
    		  if(json.success)
    		  {
    			  ventanaGuardado.close();
    			  //var generatedFile = getParametro(json.parametros, "generatedFile").valor;
    			  //Auditamos la peticion
   			  	  callAuditILCModule(hi1CessationId, front.audit.actions.ILCmodule.confirmCes);
    			  //var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
    			  var buttonFunction =  function(button, event) { 
    				  Ext.getCmp(windowId+'_saveCessationMsg'+'_msgWindow').close();
    				  Ext.getCmp(windowId).destroy();
    				  Ext.getCmp(gridId).unmask();
    				  Ext.getCmp(gridId).store.load();
    			  };
    			  var title = "INFO";
    			  var msg = "Se ha generado la petici&oacute;n correctamente.";
    			  var messageWindow = Ext.create('front.customMessageWindow2',{
	        			id: windowId+'_saveCessationMsg'+'_msgWindow',
	        			attributes:{
	        				title: title,
	        				value: msg,
	        				compId: windowId,
	        				windowId: gridId,
	        				windType: 'info',
	        				buttFunc: buttonFunction,
	        				msgWindowId: windowId+'_saveCessationMsg'+'_msgWindow'
	        			}
    			  });
    			  messageWindow.show();
    		  } else {
    			  ventanaGuardado.close();
    			  var title = 'ERROR';
    			  var msgError = getParametro(json.parametros, 'msg').valor;
    			  var windError = hi1CreateWindowInfo(title, msgError , windowId, front.globalVariables.ERROR);
    			  windError.show();
				
    			  Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SendHi1FileRequest al generar un cese&audit=false',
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
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendHi1FileRequest al generar un cese&audit=false ',
					method: 'POST'
				});    	 		
    		}				
		});
	
}

/**
 * Funcion utilizada para comprobar si existe el cese de una peticion o no.
 * @param hi1RequestNumber
 * @param gridId
 * @param window
 */
function isCeseExist(liid, gridId, window, caso){
	
	Ext.Ajax.request({
		url : "/FrontDAPI/CheckIfCeseExist" ,
		method: 'POST',
		params: {
			liid: liid,
			caso: caso 
	    },
		success: function(response){
			var json = doJSON(response.responseText);
			if(json.success){
				
				var ceseExist = getParametro(json.parametros, "ceseExist");
				var valor = ceseExist.valor;
				
				if (valor == "1"){
	 				var title = 'INFO';
					var msgInfo = 'Ya se ha creado el CESE de esta peticion: '+liid;
					var windInfo = hi1CreateWindowInfo(title, msgInfo , 'hi1GridId' + hi1.globalVariables.formOrGrid, front.globalVariables.INFO);
					windInfo.show();
				} else {
					window.show();
				}
			}

		},
		failure: function (response){
			var title = 'ERROR';
			var msgError = 'Se ha producido un error al comprobar si existe un CESE de la peticion.';
			var windError = hi1CreateWindowInfo(title, msgError , gridId, front.globalVariables.ERROR);
			windError.show();
        			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar si existe cese de la peticion '+liid+ '&audit=false',
				method: 'POST'
			});
		}
	});
	
}

function autoGeneracionCeseAPI(formId, oldHi1RequestId, windowId, newWarrantId, isOmv, ventanaGuardado, me, newHi1RequestId){
	
	var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;
	Ext.Ajax.request({
		url : '/FrontDAPI/CheckSpecialCaseApiHi1',
		method: 'POST',
		waitMsg : 'Generando Archivo...',
		timeout: 90000,
		params:{
			hi1PkId: newHi1RequestId					
		},
		success: function (result,request) {
			var json = doJSON(result.responseText);
			var jsonListaCsps = getParametro(json.parametros, "jsonCspsList").valor;

			listaCsps = JSON.parse(jsonListaCsps);
			listaCsps = listaCsps.cspIdList;
			
			if(listaCsps.length>0){
				
				autoGenerationCessation(formId, oldHi1RequestId, windowId, newWarrantId, isOmv, ventanaGuardado, me, newHi1RequestId);
				
			}else{
			
				if (ad.actionVariables.MJConfirmarPetIlc){
					sendCessationRequest(windowId, newHi1RequestId, isOmv, ventanaGuardado, windowId);
				} else {
					ventanaGuardado.close(); 
					
					var buttonFunction =  function(button, event)
	        		{ 
						Ext.getCmp(id+'_saveCessationMsg'+'_msgWindow').close();
	        			Ext.getCmp(windowId).destroy();
	        			Ext.getCmp(gridId).unmask();
	        			Ext.getCmp(gridId).store.load();
	        		};
	        		var title = "INFO";
	        		var msg = " La petici&oacute;n de CESE se ha guardado correctamente.";
	        		var messageWindow = Ext.create('front.customMessageWindow2',{
	        			id: id+'_saveCessationMsg'+'_msgWindow',
	        			attributes:{
	        				title: title,
	        				value: msg,
	        				compId: windowId,
	        				windowId: gridId,
	        				windType: 'info',
	        				buttFunc: buttonFunction,
	        				msgWindowId: id+'_saveCessationMsg'+'_msgWindow'
	        			}
	        		});
	        		messageWindow.show();  				
				}
			
				
				
				
			}
		}
		});
}

function autoGenerationCessation(formId, oldHi1RequestId, windowId, newWarrantId, isOmv, ventanaGuardado, me, newHi1RequestId){
	
	
	selections = [{data:{HI1_REQUEST_PK_ID:oldHi1RequestId}}];
	
	
	//-------------------------------------------------------
	var fnsaveWarrantAutoGen = function (selections){
		
		//quitamos la petici�n padre antig�a
		selections = selections.reverse();
		selections.shift();
		
		saveWarrantAutoGen( selections, formId, windowId, newWarrantId, isOmv, ventanaGuardado, me, newHi1RequestId );
	};
	
	var fnErrorCheckHijas = function (){
		
		var winError = createWindowInfo('Error', 'Se ha producido un error al generar el archivo.' , warrantWindowId, front.globalVariables.ERROR);
		winError.show();
	};
		
	checkIfContainChild(fnsaveWarrantAutoGen, fnsaveWarrantAutoGen, fnErrorCheckHijas, selections);
	
	
}

function confirmCessation(formId, oldHi1RequestId, windowId, newWarrantId, isOmv, ventanaGuardado, me, newHi1RequestId){	
	
	ad
	
	//-------------------------------------------------------
	var fnsaveWarrantAutoGen = function (selections){
		
		//quitamos la petici�n padre antig�a
		selections = selections.reverse();
		selections.shift();
		
		saveWarrantAutoGen( selections, formId, windowId, newWarrantId, isOmv, ventanaGuardado, me, newHi1RequestId );
	};
	
	var fnErrorCheckHijas = function (){
		
		var winError = createWindowInfo('Error', 'Se ha producido un error al generar el archivo.' , warrantWindowId, front.globalVariables.ERROR);
		winError.show();
	};
		
	checkIfContainChild(fnsaveWarrantAutoGen, fnsaveWarrantAutoGen, fnErrorCheckHijas, selections);
	
	
}





function saveWarrantAutoGen( selections, formId, windowId, newWarrantId, isOmv, ventanaGuardado, me, newHi1RequestId ){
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
					saveExtensionRequest(me.attributes.fpId, me.attributes.hi1PkId, me.attributes.windowId, newWarrantId, isOmv, ventanaGuardado, me);												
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
}

function saveCessationRequestAutoGen(formId, windowId, newWarrantId, isOmv, ventanaGuardado, me, arrayOlds, arrayProcessed){//arrayOlds y arrayProcesadas

	var cessationDate = Ext.getCmp(formId + '_cessationDate').getValue();
	var cessationHour = Ext.getCmp(formId + '_cessationHour').getValue();
	var userCodGrupo = Ext.getCmp(formId + '_idComboUserGroupsWarrant');
	var priorityId = me.down('component[itemId=priorityCombo]').getValue();
	cessationDate =  formatExtJsDateStr(cessationDate);
	cessationHour =  formatExtJsHourStr(cessationHour);
	
	var gridId = 'hi1GridId'+hi1.globalVariables.formOrGrid;	

	oldHi1RequestId = arrayOlds.shift();
	
		Ext.Ajax.request({
		url : 'SaveHi1CessationRequest',
		method: 'POST',
		params: {
			fileTypeId : hi1.globalVariables.fileTypeCese,
			oldHi1RequestId : oldHi1RequestId,
			warrantId: newWarrantId,
			priorityId: priorityId,
			cessationDate: cessationDate,
			cessationHour: cessationHour,
			//0003140: Error en el c�digo de grupo al crear ceses y pr�rrogas
			//pasamos el codigo de grupo seleccionado en el combo
			'CODIGO_GRUPO': userCodGrupo.value,
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			user_HNode_PkId: front.globalVariables.adHierarchyNodeId
	  	  },
		success: function (result, request){	
			var json = doJSON(result.responseText);
			if(json.success){
				var hi1CessationId = getParametro(json.parametros, 'hi1CessationId').valor;			 
				//Auditamos la accion de cesar una petici�n
				callAuditILCModule(hi1CessationId, front.audit.actions.ILCmodule.generateCes);
				arrayProcessed.unshift(hi1CessationId);
				if(arrayOlds.length > 0){
					saveCessationRequestAutoGen(formId, windowId, newWarrantId, isOmv, ventanaGuardado, me, arrayOlds, arrayProcessed);
				}else{
					
					
					
					//confirmar etc
					if (ad.actionVariables.MJConfirmarPetIlc){
						sendCessationRequest(windowId, hi1CessationId, isOmv, ventanaGuardado, windowId);
					} else {
						ventanaGuardado.close(); 
						
						var buttonFunction =  function(button, event)
		        		{ 
							Ext.getCmp(id+'_saveCessationMsg'+'_msgWindow').close();
		        			Ext.getCmp(windowId).destroy();
		        			Ext.getCmp(gridId).unmask();
		        			Ext.getCmp(gridId).store.load();
		        		};
		        		var title = "INFO";
		        		var msg = " La petici&oacute;n de CESE se ha guardado correctamente.";
		        		var messageWindow = Ext.create('front.customMessageWindow2',{
		        			id: id+'_saveCessationMsg'+'_msgWindow',
		        			attributes:{
		        				title: title,
		        				value: msg,
		        				compId: windowId,
		        				windowId: gridId,
		        				windType: 'info',
		        				buttFunc: buttonFunction,
		        				msgWindowId: id+'_saveCessationMsg'+'_msgWindow'
		        			}
		        		});
		        		messageWindow.show();  				
					}
				}
			} else {
				ventanaGuardado.close();
				var buttonFunction =  function(button, event)
        		{ 
					Ext.getCmp(id+'_saveCessationMsg'+'_msgWindow').close();
					Ext.getCmp(windowId).unmask();
        			Ext.getCmp(gridId).mask();
        		};
        		var title = "ERROR";
        		var msg = " Se ha producido un error al guardar la petici&oacute;n.";
        		var messageWindow = Ext.create('front.customMessageWindow2',{
        			id: id+'_saveCessationMsg'+'_msgWindow',
        			attributes:{
        				title: title,
        				value: msg,
        				compId: windowId,
        				windowId: gridId,
        				windType: 'error',
        				buttFunc: buttonFunction,
        				msgWindowId: id+'_saveCessationMsg'+'_msgWindow'
        			}
        		});
        		messageWindow.show();
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveHi1CessationRequest',
					method: 'POST'
				});  
				return;
			} 			
	 	},
	 	failure: function (result,request){	
	 		ventanaGuardado.close();
	 		var buttonFunction =  function(button, event)
    		{ 
				Ext.getCmp(id+'_saveCessationMsg'+'_msgWindow').close();
				Ext.getCmp(windowId).unmask();
    			Ext.getCmp(gridId).mask();
    		};
    		var title = "ERROR";
    		var msg = " Se ha producido un error al guardar la petici&oacute;n.";
    		var messageWindow = Ext.create('front.customMessageWindow2',{
    			id: id+'_saveCessationMsg'+'_msgWindow',
    			attributes:{
    				title: title,
    				value: msg,
    				compId: windowId,
    				windowId: gridId,
    				windType: 'error',
    				buttFunc: buttonFunction,
    				msgWindowId: id+'_saveCessationMsg'+'_msgWindow'
    			}
    		});
    		messageWindow.show();
			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveHi1CessationRequest',
				method: 'POST'
			});  
			return;
		}
	}); 
	
}