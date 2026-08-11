function getWarrantFormPanel(cspId, selections, pendientes, id){
	
	var dinamicId = id +'_warrantPanelForm';
	
	var warrantForm = Ext.create('Ext.panel.Panel',{
    	autoScroll: true,
		items: [			    
				Ext.create('front.warrantFormPanel',{
					id: dinamicId,
					bodyPadding: 10,
            		itemId: 'container_attr_panel',
            		attributes: {
            			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
            	 		* se usara para comprobaciones en el combo de sistema de monitorizacion*/
            			formMode: front.globalVariables.formModeCreation,
            			fpId: dinamicId,
            			module: front.auditVariables.CD_MODULE
            		}
				})						
			],
			buttons: [			
					saveButton = Ext.create('front.button', {
						id: Ext.id()+'_generarWarrantButtonId',
						text: 'Generar',
						handler : function(){
							if (Ext.getCmp(dinamicId + '_warrantFormWithoutFile').isValid()){
								var formId = this.up('panel').id;
								var windowId = this.up('window').id;
								Ext.getCmp(windowId).mask();
								saveWarrant(formId, cspId, selections, pendientes, windowId, dinamicId);
							} else {
								//TODO Mostrar mensaje de que hay algun campo inv�lido o vac�o
							}
						}
					})	
			],
			listeners: {
				beforerender: function(){
					/*Bot�n EDITAR del Mandamiento Judicial*/
					var editButton = Ext.getCmp(dinamicId + '_editButtonId');
					editButton.hide();
					/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
					 * correspondiente al boton de Editar*/
					var warrantForm = Ext.getCmp(dinamicId);
					warrantForm.dockedItems.getAt(0).hide();
				},
				afterrender: function() {
					var cspCombo = Ext.getCmp(dinamicId + '_idComboCSPWarrant');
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
				}
			}
	});
	return warrantForm;
}

/**
 * Funcion que guarda el Mandamiento Judicial
 * @param formPanelId
 */
function saveWarrant(formPanelId, cspId, selections, pendientes, windowId, fpId){
	
	ventanaGuardado = Ext.MessageBox.wait('Generando las peticiones, por favor espere...');
	var leaId = Ext.getCmp(fpId+'_idComboLeasWarrant').getValue();
	var courtId = Ext.getCmp(fpId+'_idComboCourts').getValue();
	var procedureNumber = Ext.getCmp(fpId+'_ProcedureNumber').getValue();
	var procedureType = Ext.getCmp(fpId+'_idComboProcedureTypes').getValue();
	var warrantDocumentDate = Ext.Date.format(Ext.getCmp(fpId + '_warrantDocumentDate').value,'d/m/Y');
	var warrantAttachmentId = Ext.getCmp(fpId+'_warrantAttachmentId').getValue();
	var comboCsp = Ext.getCmp(fpId + '_idComboCSPWarrant');
	var numRefInterna = Ext.getCmp(fpId + '_numRefInternaId').getValue();
	var cspId = comboCsp.getValue();
	var userCodGrupo = Ext.getCmp(fpId + '_idComboUserGroupsWarrant');
	var isOmv = checkCspsIsOMV(comboCsp.getSelectedRecord().data.CSP_STANDARD);
	var isFte = checkIsOMVFte(comboCsp.getSelectedRecord().data.CSP_HOST_ALIAS);
	
	Ext.Ajax.request({
		url: '/FrontDAPI/SaveNewWarrant',
		method: 'POST',
		params: {
			'PROCEDURE_TYPE_ID' : procedureType,
    		'PROCEDURE_NUMBER' : procedureNumber,
    		'NUM_CONTAINED_REQUESTS' : pendientes,
    		'COURT_ID' : courtId,
    		'CSP_ID': cspId,
    		'SYSTEM': leaId,
    		'WARRANT_ATTACHMENT_ID' : warrantAttachmentId,
    		'WARRANT_DOCUMENT_DATE': warrantDocumentDate,
    		'NUM_REF_INTERNA': numRefInterna,
    		'USER_COD_GRUPO': userCodGrupo.value,
    		'MODULE_ID': front.auditVariables.PREALTA_MODULE
		},
        success: function(result, request) {       	
        	var json = doJSON(result.responseText);
        	if(json.success)
			{
        		//Recogemos el parametro idNewWarrant para determinar el WARRANT_PK_ID del WARRANT que se ha modificado.
               	var idWarrant = getParametro(json.parametros, 'warrantIdInserted').valor;
        		
               	//Auditamos la creacion del mandamiento
               	callAuditWarrant(idWarrant, front.audit.actions.warrantModule.create);
               	
        		Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=El mandamiento se ha guardado correctamente',
					method: 'POST'
				});
        		saveHIAPetitions(formPanelId, idWarrant, warrantAttachmentId, ventanaGuardado, selections, windowId, isOmv, isFte);
			}
        },
        failure: function(result, request){
        	ventanaGuardado.close();
        	Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=Error en la llamada al servlet SaveWarrant',
				method: 'POST'
			});  
			return;	
        	
        }
	});
	
}

/**
 * Funcion que genera la funcion e inicializa el contador para realizar las peticiones recursivas
 * @param idWarrant
 * @param ventanaGuardado
 */
function saveHIAPetitions(formPanelId, idWarrant, warrantAttachmentId, ventanaGuardado, selections, windowId, isOmv, isFte){
	//Contador del registro actual
	var index = 0;
	//Variable que nos dira las peticiones a guardar (las que esten en estado PENDIENTE)
	var numRecords = 0;
	for (var i=0; i<selections.length; i++){
		var row = selections[i];
		if (row.get('PREALTA_REQUEST_STATE_ID') === preAltas.globalVariables.prealtaRequestPendiente){
			numRecords++;
		}
	}
	//Variable utilizado como flag  que advierte que una solicitud de CD no ha sido enviada y por ello se debe advertir al usuario que debe confirmarlas.
	var isSendingOk = true;
	iterateHIAPetitions(index, numRecords, selections, idWarrant, warrantAttachmentId, formPanelId, windowId, isOmv, isFte, isSendingOk);
	
}

/**
 * Funcion que hace la llamada al servlet para guardar las peticiones en su correspondiente SENT_REQUESTS
 */
function iterateHIAPetitions(index, numRecords, selections, idWarrant, warrantAttachmentId, formPanelId, windowId, isOmv, isFte,isSendingOk){
	
	var panelPrincipal = Ext.getCmp('preAltasMainPanel'+preAltas.globalVariables.formOrGrid);
	var panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
	//Recuperamos la cadena identificativa de la preAlta para limpiar el editinUser
	var gridPreAltaReq = Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid);
	var parentPreAltaData = gridPreAltaReq.getSelection()[0].data;
	
	var row = selections[index];
	var prealtaId = row.get('PREALTA_ID');
	var failPetitions = 0;
	var window = Ext.getCmp(windowId);
	var sentRequestPkId = 0;
	var warrantId = idWarrant;
	//Si la seleccionada esta en Pendiente, guardamos HIA Request
	if (row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestPendiente){
				//Si la peticion esta Pendiente, guardamos la peticion HIA
				Ext.Ajax.request({
					url: 'SaveNewHIAPetition',
					method: 'POST',
					params: {
						prealtaRequestId: row.get('PREALTA_REQUEST_ID'),
						prealtaId: row.get('PREALTA_ID'),
						idWarrant: idWarrant,
						warrantAttachmentId: warrantAttachmentId,
						user_cod_grupo: Ext.getCmp(windowId).down('component[itemId="ComboCodGrupo"]').value,
						user_HNode_PkId: front.globalVariables.adHierarchyNodeId
					},
					success: function (result, request){
						var json = doJSON(result.responseText);
						if(json.success){
							sentRequestPkId = getParametro(json.parametros, "sentRequestPkId");
							//Auditamos la creacion de la peticion HIA:
							callAuditCDModule(sentRequestPkId, front.audit.actions.preAlta.generateReq);
							
							Ext.Ajax.request({
								url : 'WriteLog?error_info=info&mensaje=La peticion se ha guardado correctamente',
								method: 'POST',
							});
						} else {
							failPetitions++;
						}
					},
					failure: function (result, request){				
						ventanaGuardado.close();
						Ext.Ajax.request({
							url : 'WriteLog?error_info=error&mensaje=ERROR al guardar la peticion&audit=false',
							method: 'POST'
						});
						failPetitions++;			
					},
					callback: function (result, request){
						//Si no hay ningun error en la generacion de solicitudes
						if (failPetitions === 0){
							//Si eres Admin, se genera el archivo
							if (ad.actionVariables.MJConfirmarPetCd) {
								var failSend = 0;
								Ext.Ajax.request({
									url : 'GenerateRequest',
									method: 'POST',
									waitMsg : 'Generando Archivo...',
									timeout: 90000,
									params:{
										sent_request_id: sentRequestPkId.valor,
										prealtaRequestId: row.get('PREALTA_REQUEST_ID'),
										is_omv: isOmv,
										is_fte: isFte
									},
									success: function (result,request) {
										var json = doJSON(result.responseText);
										if(json.success) {
											var generatedFile = getParametro(json.parametros, "generatedFile").valor;
											Ext.Ajax.request({
												url : 'WriteLog?error_info=info&mensaje=Archivo XML '+generatedFile+' generado correctamente&audit=false',
												method: 'POST'
											});      								    			  
										} else {	 
											isSendingOk = false;
											Ext.Ajax.request({
												url : 'WriteLog?error_info=error&mensaje=ERROR al generar o mover el XML de la peticion. En la llamada GenerateRequest&audit=false',
												method: 'POST'
											}); 
										}
									},
									failure: function (result,request) {	    	
										failSend++;
										Ext.Ajax.request({
											url : 'WriteLog?error_info=error&mensaje=ERROR al generar o mover el XML de la peticion. En la llamada GenerateRequest&audit=false',
											method: 'POST'
										});						    	 		
									},
									callback: function (result, request){
										//Si no se produce ningun error al generar el archivo de la peticion
										if (failSend == 0){
											index++;
											if (index<selections.length){
												iterateHIAPetitions(index, numRecords, selections, idWarrant, warrantAttachmentId, formPanelId, windowId, isOmv, isFte,isSendingOk);
											} else if(!isSendingOk){
												//Si falla la generacion del archivo
												ventanaGuardado.close();
												var buttonFunction =  function(button, event)
												{ 
													Ext.getCmp(panelPrincipalId+'_msgInfo'+'_'+front.globalVariables.ERROR+'_errSendWindow').close();
													window.unmask();
													Ext.getCmp(panelPrincipalId).mask();
												};
												var title = "ERROR";
												var msg = "Se ha producido un error al enviar las peticiones. Debe de confirmar las peticiones. ";
												var errorMessageSendWindow = Ext.create('front.customMessageWindow2',{
													id: panelPrincipalId+'_msgInfo'+'_'+front.globalVariables.ERROR+'_errSendWindow',
													attributes:{
														title: title,
														value: msg,
														compId: panelPrincipalId,
														windowId: panelPrincipalId,
														windType: preAltas.globalVariables.ERROR,
														buttFunc: buttonFunction,
														msgWindowId: panelPrincipalId+'_msgInfo'+'_'+front.globalVariables.ERROR+'_errSendWindow'
													}
												});
												errorMessageSendWindow.show();
											}else{
												ventanaGuardado.close();
												updatePrealtaState(prealtaId,2);
												Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).store.load();
												Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid).store.load();
												/*Mirarlo 14/10/2016*/
												Ext.getCmp(windowId).destroy();
												var title = "INFO";
												var msg = "Se han enviado las peticiones al Administrador correctamente.";
												var msgInfo = createWindowInfo(title, msg, panelPrincipalId, front.globalVariables.INFO);
												msgInfo.show();
												//Liberamos el EDITING_USER de la preAlta generada
												releaseLockEditUser(parentPreAltaData.PREALTA_ID,front.auditVariables.PREALTA_MODULE,'desde el modulo de Pre-Altas al editar la peticion de HIA con id: ');
											}
										} else {
											//Si falla la generacion del archivo
											ventanaGuardado.close();
											var buttonFunction =  function(button, event)
											{ 
												Ext.getCmp(panelPrincipalId+'_msgInfo'+'_'+front.globalVariables.ERROR+'_errSendWindow').close();
												window.unmask();
												Ext.getCmp(panelPrincipalId).mask();
											};
											var title = "ERROR";
											var msg = "Se ha producido un error al generar las peticiones. Vuelva a intentarlo. ";
											var errorMessageSendWindow = Ext.create('front.customMessageWindow2',{
												id: panelPrincipalId+'_msgInfo'+'_'+front.globalVariables.ERROR+'_errSendWindow',
												attributes:{
													title: title,
													value: msg,
													compId: panelPrincipalId,
													windowId: panelPrincipalId,
													windType: preAltas.globalVariables.ERROR,
													buttFunc: buttonFunction,
													msgWindowId: panelPrincipalId+'_msgInfo'+'_'+front.globalVariables.ERROR+'_errSendWindow'
												}
											});
											errorMessageSendWindow.show();
											
										}
									}
								});
							//Si eres usuario Operador
							} else {
								index++;
								if (index<selections.length){
									iterateHIAPetitions(index, numRecords, selections, idWarrant, warrantAttachmentId, formPanelId, windowId, isOmv, isFte);
								} else {
									//Si hemos terminado de recorrer el array de seleccionadas y todas son correctas
									ventanaGuardado.close();
									updatePrealtaState(prealtaId, 2);
									Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).store.load();
									Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid).store.load();
									
									/*Mirarlo 14/10/2016*/
									Ext.getCmp(windowId).destroy();
									var title = "INFO";
									var msg = "Se han enviado las peticiones al Administrador correctamente ";
									var msgInfo = createWindowInfo(title, msg, panelPrincipalId, front.globalVariables.INFO);
									msgInfo.show();
							
									//Liberamos el EDITING_USER de la preAlta generada
									releaseLockEditUser(parentPreAltaData.PREALTA_ID,front.auditVariables.PREALTA_MODULE,'desde el modulo de Pre-Altas al editar la peticion de HIA con id: ');
								}				
							}
						//Cuando se genera un error
						} else {
							//Hacemos rollback y borramos datos. Tanto las de SENT_REQUEST como el WARRANT
							rollbackPrealtaRequestGeneration( warrantId, row.get('PREALTA_ID') );

							var buttonFunction =  function(button, event)
							{ 
								Ext.getCmp(panelPrincipalId+'_msgInfo'+'_'+preAltas.globalVariables.ERROR+'_errSendWindow').close();
								window.close();
								panelPrincipal.unmask();
							};
							var title = "ERROR";
							var msg = "Se ha producido un error al guardar las peticiones. Vuelva a intentarlo. ";
							var errorMessageSendWindow = Ext.create('front.customMessageWindow2',{
								id: panelPrincipalId+'_msgInfo'+'_'+preAltas.globalVariables.ERROR+'_errSendWindow',
								attributes:{
									title: title,
									value: msg,
									compId: panelPrincipalId,
									windowId: windowId,
									windType: preAltas.globalVariables.ERROR,
									buttFunc: buttonFunction,
									msgWindowId: panelPrincipalId+'_msgInfo'+'_'+preAltas.globalVariables.ERROR+'_errSendWindow'
								}
							});
							errorMessageSendWindow.show();
						}
					}
				});
	//Si la peticion esta en estado "Rechazada", sumamos uno al indice y volvemos a empezar
	} else {
		index++;
		if (index<selections.length){
			iterateHIAPetitions(index, numRecords, selections, idWarrant, warrantAttachmentId, formPanelId, windowId, isOmv, isFte);
		} else {
			//Cuando la ultima peticion de las seleccionadas esta Rechazada
			ventanaGuardado.close();
			updatePrealtaState(prealtaId, 2);
			Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).store.load();
			Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid).store.load();
			window.destroy();
			//Cambio de ventana de informaci�n
			var title = "INFO";
			var msg = "Se han generado todas las peticiones correctamente";
			var msgInfo = createWindowInfo(title, msg, panelPrincipalId, front.globalVariables.INFO);
			msgInfo.show();
			
			//Liberamos el EDITING_USER de la preAlta generada
			releaseLockEditUser(parentPreAltaData.PREALTA_ID,front.auditVariables.PREALTA_MODULE,'desde el modulo de Pre-Altas al editar la peticion de HIA con id: ');
			
		}
		
	}
	
}
/**
 * Funcion que pasa warrantId y prealtaId al servlet de rollback
 * ticket: 	0003185: rollback de preAlta no funciona correctamente
 * @param warrantId
 * @param preAltaId
 */
function rollbackPrealtaRequestGeneration(warrantId, preAltaId){
	
	Ext.Ajax.request({
		url: 'RollbackFromPreAltaHiaWarrant',
		params:{
			warrantId: warrantId,
			preAltaId: preAltaId
		},
		success: function (result, request) {
			Ext.Ajax.request({
				url : 'WriteLog?error_info=info&mensaje=La peticiones se han borrado correctamente',
				method: 'POST',
			});
		},
		failure: function (result, request) {
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al guardar la peticion&audit=false',
				method: 'POST'
			});
		},
		callback: function(result, request){
			ventanaGuardado.close();
		}
	});
	
}

/**
 * Funcion que sirve para rechazar peticiones. Como tiene que ser recursivamente, las peticiones se realizan una detras de la otra.
 */
function rechazarPeticionesPreAlta(selectionModel){
	
	ventanaRechazo = Ext.MessageBox.wait('Rechazando peticiones...');
	//Contador del registro actual.
	var contIndex = 0;
	var numRecords = selectionModel.getSelection().length;
	/*Variable que usaremos en funcion de si se ha producido o no un error realizar una acci�n u otra.*/
	var failIndex = null;
	rechazarPeticion(contIndex, numRecords, selectionModel, failIndex);
		
}

/**
 * Funcion que hace la llamada Ajax para rechazar la peticion
 * @param contIndex
 * @param numRecords
 * @param selectionModel
 * @param failIndex
 */
function rechazarPeticion(contIndex, numRecords, selectionModel, failIndex){
	
	var selections = selectionModel;
	var panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
	var row  = selections.getSelection()[contIndex];
	
	Ext.Ajax.request({
		url: 'RejectPreAltaRequest',
		params:{
			preAltaRequestId: row.get('PREALTA_REQUEST_ID'),
			prealtaId: row.get('PREALTA_ID')
		},
		success: function(result, request) {
			var json = doJSON(result.responseText);
			if(json.success){
				
				/*Auditoria de la informacion adicional de preAlta*/
//				Ext.Ajax.request({
//					 url : '/DpControlModule/GetServerTime',
//					 method: 'POST',
//					 success: function (result,request){
//						 var json = doJSON(result.responseText);
//						 if (json.success){
							 front.AuditPreAlta(front.audit.actions.preAlta.reject , front.globalVariables.connectedUserName,  row.get('PREALTA_REQUEST_ID'), front.globalVariables.codGrupo);
//						 }
//					 }
//				});
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=La peticion se ha rechazado correctamente',
					method: 'POST',
				});
				
			} else {
				ventanaRechazo.close();
				failIndex = index;
			}
		},
		failure: function(result, request) {
			ventanaRechazo.close();
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al rechazar las peticiones&audit=false',
				method: 'POST'
			});
			failIndex = index;
			return;
		},
		callback: function (result, request){
			
			contIndex++;
			if (contIndex<numRecords){	
				rechazarPeticion(contIndex, numRecords, selections, failIndex);
			} else {
				
				if(failIndex!=null){
					
					ventanaRechazo.close();
					
					var title = "ERROR";
					var msg = "Se ha producido un error al rechazar alguna de las peticiones";
					var msgInfo = createWindowInfo(title, msg, panelPrincipalId, front.globalVariables.ERROR);
					msgInfo.show();			
					
				}else{
					
					ventanaRechazo.close();
					var grid = Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid);
					/*Vaciamos el grid de abajo de Peticiones de PreAlta*/
					var gridPreAltaReq = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid);
					gridPreAltaReq.store.removeAll();
	            	gridPreAltaReq.store.clearFilter(true);
	            	/*Actualizamos el grid de Solicitudes de PreAlta, una vez hayamos rechazado peticiones
					Se realiza para que aparezca el estado actualizado de la PreAlta*/
					grid.store.load();
					
					var title = "INFO";
					var msg = "Se ha realizado el rechazo correctamente.";
					var msgInfo = createWindowInfo(title, msg, panelPrincipalId, front.globalVariables.INFO);
					msgInfo.show();
					
            	   //Liberamos el EDITING_USER de la preAlta generada
            	   if(grid.getSelection()[0] != null &&  grid.getSelection()[0] != undefined){
            		   var rowData = grid.getSelection()[0].data;
            		   releaseLockEditUser(rowData.PREALTA_ID,front.auditVariables.PREALTA_MODULE,'desde el modulo de Pre-Altas al editar la peticion de HIA con id: ');
            	   }   
						
				}
			}
		}
	});
	
}

/**
 * Funcion que actualiza el estado de la PREALTA_REQUEST
 * @param prealtaId
 * @param prealtaState
 */
function updatePrealtaState(prealtaId, prealtaState){
	
	Ext.Ajax.request({
		url: 'UpdatePrealtaState',
		params:{
			prealtaPkId: prealtaId,
			prealtaState: prealtaState
		},
		success: function(result, request){
			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=info&mensaje=La Prealta se ha actualizado correctamente',
				method: 'POST',
			});
		
		},
		failure: function(result, request){
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar la Prealta&audit=false',
				method: 'POST'
			});
		}
	});
	
}
