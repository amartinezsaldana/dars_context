/** 
 * Funcion para editar los datos de la peticion en la BBDD
 **/
function editRequestHi1(fpId, gridRecord){
	
    var gridId = Ext.getCmp(fpId).attributes.gridId;
	var idVentanaPeticion = gridId+'_datosPeticion';
	
	var formWithoutFile = Ext.getCmp(fpId+'_hi1MainFormPanel');
	//aNadimos el formulario con el campo de comentario al formulario principal formWithoutFile
	var formComments = Ext.getCmp(fpId+'_additionalForm');
	formWithoutFile.add(formComments);
	
	var form = formWithoutFile.getForm();
	var ventanaGuardado = Ext.MessageBox.wait('Actualizando Petici&oacuten de Intervenci&oacuten... ');
	
	var commentsToAdmin = Ext.getCmp(fpId+'_additionalForm' + '_commentstextareaToAdmin').getValue();
	var commentsToCsp = Ext.getCmp(fpId+'_additionalForm' + '_commentstextarea').getValue();
	
	form.submit({
		url: '/Hi1ControlModule/UpdateHi1Request',
		params:{
			//Pasamos los datos del registro del grid para no tener que realizar consultas adicionales a la BBDD
			hi1_request_pk_id: gridRecord.HI1_REQUEST_PK_ID,	
			hi1RequestType: gridRecord.HI1_REQUEST_TYPE_ID,
			commentsToAdmin: commentsToAdmin,
			commentsToCsp: commentsToCsp,
			'USER_ROLE_NAME': front.globalVariables.userRoleName,
			connectedUserName: front.globalVariables.connectedUserName,
		},
		submitEmptyText: false,
        success: function(form, action) {
        	
        	ventanaGuardado.close();
        	var json = action.result;
        	if(json.success)
			{
                var hi1ReqPkId = getParametro(json.parametros, "hi1ReqPkId");
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=La peticion se ha actualizado correctamente',
					method: 'POST'
				});
				/*Auditamos la accion*/
				switch(gridRecord.HI1_FILE_TYPE_ID){
					case 1:
						callAuditILCModule(hi1ReqPkId, front.audit.actions.ILCmodule.editReq);
						break;
					case 2:
						callAuditILCModule(hi1ReqPkId, front.audit.actions.ILCmodule.editPro);
						break;
					case 3:
						callAuditILCModule(hi1ReqPkId, front.audit.actions.ILCmodule.editCes);
						break;
				}
				releaseLockEditUser(hi1ReqPkId,front.auditVariables.ILC_MODULE,'desde el modulo de mandamientos al editar la peticion de HI1 con id: ');
				
				var title = 'INFO';
				var msgInfo = 'La petici&oacute;n ha sido actualizada.';
				var windInfo = createWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
				windInfo.show();		

			}               
        },
        failure: function(form, action) {	
        	ventanaGuardado.close();
	        
        	var title = 'ERROR';
			var msgError =   'No se ha podido guardar la petici&oacute;n en Base de Datos';
			var windError = createWindowInfo(title, msgError , idVentanaPeticion, front.globalVariables.ERROR);
			windError.show();
			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=Error en la llamada al servlet SaveNewHi1Request',
				method: 'POST'
			});  
			return;	                        
        }
    });		
	
}

/**
 * funcion que crea una backUp de la peticion que va a ser modificada
 * @param fpId
 * @param gridRecord
 */
function modifyRefusedRequest(fpId, gridRecord){
	var formWarrant = Ext.getCmp(fpId+'_warrantFormPanel');
	var formHi1 = Ext.getCmp(fpId+'_hi1MainFormPanel');
	if(formWarrant.isValid() && formHi1.isValid()){
		var hi1PkId = gridRecord.HI1_REQUEST_PK_ID;
		processingHasFailed=false;
		var me = Ext.getCmp(fpId);
		
		 me.up('window').mask('generando copia de seguridad');
		
		Ext.Ajax.request({
			url : '/Hi1ControlModule/SaveHi1OriginalTmp',
			method: 'POST',
			params: {
				hi1_request_pk_id: hi1PkId,
				hi_state_id: Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').getValue(),
			},
			timeout: 90000,
			success: function (result,request)
	    		{
	        	var json = JSON.parse(result.responseText);
	        	
	        	if(json.success)
				{
	        		callWritelogInfo(front.modules.hi1_module, '-- registro insertado correctamente en hi1_requests_original_tmp', false);
	    		}else{
	    			callWritelogError(front.modules.hi1_module, '-- Error al insertar en hi1_requests_original_tmp', false);
	    			processingHasFailed = true;
	    		}
	        },
	        failure: function(form, action) {
	        	callWritelogError(front.modules.hi1_module, '-- Error en la llamada al servlet SaveHi1OriginalTmp', false);
	        	processingHasFailed = true;
	        },
	        callback: function(result,request,response){
	        	 me.up('window').unmask();
	        	if(processingHasFailed===false){
	        		if(formWarrant.isDirty()){ //se comprueba si se ha modificado el mandamiento
	        			createWarrantBackup(fpId, gridRecord);
	        		}else{
	        			updateHi1RequestRefused(fpId, gridRecord);
	        		}
	        	}else{
	        		rollbackModifyByRefused(fpId, gridRecord);
	        	}
	        	
	        }
	    });
	}else{
		var windInfo = createWindowInfo('Error', 'El formulario no es v&aacute;lido   ' , Ext.getCmp(fpId).up('window').id, front.globalVariables.INFO);        	
		windInfo.show();
		return true;
	}
		
	
}
/**
 * Funci�n para crear el backup del mandamiento a modificar.
 * @param fpId
 * @param gridRecord
 */
function createWarrantBackup(fpId, gridRecord){
	
		var warrantPkId = gridRecord.WARRANT_ID;
		Ext.getCmp(fpId).up('window').mask('generando copia de seguridad');
		Ext.Ajax.request({
			url : '/Hi1ControlModule/SaveWarrantOriginalTmp',
			method: 'POST',
			params: {
				warrant_Pk_Id: warrantPkId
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
	        	Ext.getCmp(fpId).up('window').unmask();
	        	if(processingHasFailed===false){
	        		var json = JSON.parse(response.responseText);
	        		var creado = getParametro(json.parametros, "creado").valor == 'true';
	        		if(creado){
	        			updateHi1RefusedWarrant(fpId, gridRecord);
	        		}else{
	        			var windInfo = createWindowInfo('Error', 'el mandamiento de esta petici&oacute;n ya est&aacute; en espera de ser confirmado por el administrador ' , Ext.getCmp(fpId).up('window').id, front.globalVariables.INFO);        	
	        			windInfo.show();
	        			return true;
	        		}
	        		
	        	}else{
	        		rollbackModifyByRefused(fpId, gridRecord);
	        	}
	        	
	        }
	    });
	
}
/**
 * Funci�n para actualizar el mandamiento en la tabla de warrants.
 * @param fpId
 * @param gridRecord
 */
function updateHi1RefusedWarrant(fpId, gridRecord){
	var formWarrant = Ext.getCmp(fpId+'_warrantFormPanel');
	var warrantAttatchmentId = Ext.getCmp(fpId+'_warrantAttachmentId').getValue();
	var warrantPkId = gridRecord.WARRANT_ID;
	Ext.getCmp(fpId).up('window').mask('modificando mandamiento');
	Ext.Ajax.request({
		url : '/Hi1ControlModule/UpdateWarrantRefused',
		method: 'POST',
		params: {
			warrant_Pk_Id: warrantPkId,
    		PROCEDURE_TYPE_ID : formWarrant.getValues().PROCEDURE_TYPE_ID,
    		PROCEDURE_NUMBER : formWarrant.getValues().PROCEDURE_NUMBER,
    		COURT_ID : formWarrant.getValues().COURT_ID,
    		WARRANT_ATTACHMENT_ID : warrantAttatchmentId,
    		WARRANT_DOCUMENT_DATE: formWarrant.getValues().WARRANT_DOCUMENT_DATE,
    		NUM_REF_INTERNA: formWarrant.getValues().NUM_REF_INTERNA,
    		USER_COD_GRUPO: formWarrant.getValues().USER_GROUPS,
    		MODULE_ID: formWarrant.getValues()
		},
		timeout: 90000,
		success: function (result,request)
    		{
        	var json = JSON.parse(result.responseText);
        	
        	if(json.success)
			{
        		callWritelogInfo(front.modules.hi1_module, '-- mandamiento modificado correctamente', false);
    		}else{
    			callWritelogError(front.modules.hi1_module, '-- Error al modificar el mandamiento', false);
    			processingHasFailed = true;
    		}
        },
        failure: function(form, action) {
        	callWritelogError(front.modules.hi1_module, '-- Error en la llamada al servlet UpdateWarrantRefused', false);
        	processingHasFailed = true;
        },
        callback: function(result,request,response){
        	Ext.getCmp(fpId).up('window').unmask();
        	if(processingHasFailed===false){
        		updateHi1RequestRefused(fpId, gridRecord);
        	}else{
        		rollbackModifyByRefused(fpId, gridRecord);
        	}
        	
        }
    });
}

/**
 * Funcion para modificar la peticion en la tabla de hi1_requests y si tiene permiso para confirmar la modificaci�n, la confirma.
 * @param fpId
 * @param gridRecord
 */
function updateHi1RequestRefused(fpId, gridRecord){
	var gridId = Ext.getCmp(fpId).attributes.gridId;
	var idVentanaPeticion = gridId+'_datosPeticion';
	
	var formWithoutFile = Ext.getCmp(fpId+'_hi1MainFormPanel');
	var hi1PkId = gridRecord.HI1_REQUEST_PK_ID;
	
	var startDate = formWithoutFile.getValues().START_DATE;
	var endDate = formWithoutFile.getValues().END_DATE;
	var startHour = formWithoutFile.getValues().START_HOUR;
	var endHour = formWithoutFile.getValues().END_HOUR;
	var commentsToCsp = formWithoutFile.getValues().COMMENTS_TO_CSP;
	var commentsToAdmin = formWithoutFile.getValues().COMMENTS_TO_ADMIN;
	var hi1RequestTypeId = formWithoutFile.getValues().HI1_REQUEST_TYPE_ID;
	var interceptionModeId = formWithoutFile.getValues().INTERCEPTION_MODE_ID;
	var interceptionCriteriaId = formWithoutFile.getValues().INTERCEPTION_CRITERIA_ID;
	var hi1DeliveryAudioTypeId = formWithoutFile.getValues().HI1_DELIVERY_AUDIO_TYPE_ID;
	var inputFieldValue = formWithoutFile.getValues().INPUT_FIELD_VALUE;
	var networkId = formWithoutFile.getValues().NETWORK_ID;
	var countryId = formWithoutFile.getValues().countryCode;
	Ext.getCmp(fpId).up('window').mask('modificando petici&oacute;n');
	//actualizamos la petici�n
	Ext.Ajax.request({
		url : '/Hi1ControlModule/UpdateHi1RefusedRequest', 
		method: 'POST',
		params: {
			hi1PkId: hi1PkId,
			START_DATE: startDate,
			END_DATE: endDate,
			START_HOUR: startHour,
			END_HOUR: endHour,
			COMMENTS_TO_CSP: commentsToCsp,
			COMMENTS_TO_ADMIN: commentsToAdmin,
			HI1_REQUEST_TYPE_ID: hi1RequestTypeId,
			INTERCEPTION_MODE_ID: interceptionModeId,
			INTERCEPTION_CRITERIA_ID: interceptionCriteriaId,
			HI1_DELIVERY_AUDIO_TYPE_ID: hi1DeliveryAudioTypeId,
			INPUT_FIELD_VALUE: inputFieldValue,
			NETWORK_ID: networkId,
			COUNTRY_ID: countryId,
			connectedUserName: front.globalVariables.connectedUserName
		},
		timeout: 90000,
		success: function (result,request)
    		{
        	var json = JSON.parse(result.responseText);
        	
        	if(json.success)
			{
        		callWritelogInfo(front.modules.hi1_module, '-- peticion modificada correctamente', false);
    		}else{
    			callWritelogError(front.modules.hi1_module, '-- Error al modificar el mandamiento', false);
    			processingHasFailed = true;
    		}
        },
        failure: function(form, action) {
        	callWritelogError(front.modules.hi1_module, '-- Error en la llamada al servlet UpdateHi1RefusedRequest', false);
        	processingHasFailed = true;
        },
        callback: function(result,request,response){
        	Ext.getCmp(fpId).up('window').unmask();
        	if(processingHasFailed===false){
        		//Desbloqueamos la peticion
        		releaseLockEditUser(hi1PkId,front.auditVariables.ILC_MODULE, 'desde el modulo de Intervencion al modificar la peticion de HI1 con id: ');
        		
        		var me = Ext.getCmp(fpId);
        		Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(0);
//        	        		actualizarHi1State(hi1PkId, front.globalVariables.hiStateModificacionPtevalidar);
	        	callAuditILCModule(hi1PkId, front.audit.actions.ILCmodule.modifyRefusedReq);
	        	if (ad.actionVariables.ADActionConfirmarCambioPorRechazoILC){ 
	        		Ext.getCmp(fpId).up('window').mask();
	        	//Confirmar modificaci�n
	        	Ext.Ajax.request({
        			url : '/Hi1ControlModule/ConfirmModifyByRefused', 
        			method: 'POST',
        			params: {
        				'hi1_Pk_Id': hi1PkId
        			},
        			timeout: 90000,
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
        	        	Ext.getCmp(fpId).up('window').unmask();
        	        	if(!processingHasFailed){
        	        		callAuditILCModule(hi1PkId, front.audit.actions.ILCmodule.confirmRefusedReq);
        	        		var title = 'INFO';
							var msgInfo = 'La petici&oacute;n ha sido actualizada.';
							var windInfo = createWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
							windInfo.show();
        	        	}else{
        	        		var title = 'INFO';
							var msgInfo = 'La petici&oacute;n queda pendiente de confirmaci&oacute;n. ';
							var windInfo = createWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
							windInfo.show();
        	        	}
        	        }
	        	});
	        	
	        	}else{
	        	    var title = 'INFO';
					var msgInfo = 'La petici&oacute;n ha sido actualizada.';
					var windInfo = createWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
					windInfo.show();
	        	}
        	
        	
        	}else{
        		rollbackModifyByRefused(fpId, gridRecord);
        	}
        }
    });
}

/**
 * Funcion para resturar el estado anterior a la modificacion por rechazo si ocurre un error en este proceso
 * @param fpId
 * @param gridRecord
 */
function rollbackModifyByRefused(fpId, gridRecord){
	var hi1PkId = gridRecord.HI1_REQUEST_PK_ID;
	var me = Ext.getCmp(fpId);
	
	processingHasFailed = false;
	//Se hace rollback de la peticion llamando al servlet de rechazo y se le cambia el estado al anterior
	Ext.Ajax.request({
		url : 'RejectModifyByRefused', 
		method: 'POST',
		params: {
			'hi1_Pk_Id': hi1PkId,
		},
		timeout: 90000,
		success: function (result,request)
    		{
        	var json = JSON.parse(result.responseText);
        	
        	if(json.success)
			{
        		callWritelogInfo(front.modules.hi1_module, '-- rollback ejecutado correctamente', false);
    		}else{
    			callWritelogError(front.modules.hi1_module, '-- Error al ejecutar rollback', false);
    			processingHasFailed = true;
    		}
        },
        failure: function(form, action) {
        	callWritelogError(front.modules.hi1_module, '-- Error en la llamada al servlet RejectModifyByRefused', false);
        	processingHasFailed = true;
     },
      callback: function(result,request,response){
    	  actualizarHi1State(hi1PkId, front.globalVariables.hiStateEditando);
    	  var title = 'ERROR';
			var msgError =  'No se ha podido modificar la petici&oacute;n.';	
			var windError = hi1CreateWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
			windError.show();
        	
        }
	});
}
function confirmRequestHI1(hi1RequestPkId, requestWindowId, gridHi1Id){
	var waitFileWindow = Ext.MessageBox.wait('Generando fichero con el contenido de la petici&oacute;n');
	var error = false;	//variable de error para la generacion del archivo, si es TRUE es que ha fallado. Si es FALSE es que no a fallado
	
	//Si la actualizacion del estado es satisfactoria
	Ext.Ajax.request({
		url : '/WarrantManagementModule/SendHi1FileFromWarrantModule',
		method: 'POST',
		waitMsg : 'Generando Archivo...',
		timeout: 90000,
		params:{
			hi1_request_id: hi1RequestPkId
		},
		success: function (result,request) {
		  var json = doJSON(result.responseText);
		  if(json.success) {
			  //Auditamos la peticion
			  callAuditConfirmHi1(hi1RequestPkId);
			//Se escribe en los logs 
			Ext.Ajax.request({
				url : 'WriteLog?error_info=info&mensaje=Se ha generado el archivo correctamente',
				method: 'POST'
			});
		  }else{ 
			  error = true;
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Ha habido un error al generar el archivo',
					method: 'POST'
				});
		  } 
		},
		failure: function (result,request) {	    	 		
			error = true;	    	 		 
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=Ha habido un error al generar el archivo',
				method: 'POST'
			});	
		}, 
		callback: function (result, request){
			//Si la generacion del archivo es correcta eso significa que no ha fallado
			if (error == false){
				//reloadGridByComponentId(gridHiaId);
				waitFileWindow.close();
				var title = 'INFO';
				var msgInfo = 'Se han generado los archivos correctamente.';
				var windInfo = createWindowInfoOnWindow(title, msgInfo , requestWindowId, 'info', gridHi1Id);
				//Ocultamos el boton de editar mandamiento
				/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
				 * correspondiente al boton de Editar*/
				//TODO ocultar botones?
				/*var requestForm = Ext.getCmp(warrantWindowId);
				var confirmButton = requestForm.down('button[itemId=confirmRequestHIA_Front]');
				confirmButton.setHidden(true);
				requestForm.dockedItems.getAt(0).hide();*/
				windInfo.show();
				
			//Si ha habido algun error en la generacion del archivo, eso significa que ha fallado
			} else if (error == true){
				
				//Como ha fallado se va revertir el cambio de estado.
				updateHI1State(hi1RequestPkId, 4);
				
				//reloadGridByComponentId(gridHiaId);
				waitFileWindow.close();
				var title = 'ERROR';
				var msgError = 'Se ha producido un error al generar el archivo.';
				var windError = createWindowInfoOnWindow(title, msgError , requestWindowId, 'error', gridHi1Id);
				windError.show();
			}
		}
	});

}

function rejectRequestHI1_Front(row, requestWindowId, gridHi1Id, rejectWindowId, rejectComment, warrantPkId){
	var hi1RequestPkId = row.data.HI1_REQUEST_PK_ID;
	var error = false;	//variable de error para la generacion del archivo, si es TRUE es que ha fallado. Si es FALSE es que no a fallado
	
	Ext.Ajax.request({
		 url : '/WarrantManagementModule/RejectRequestHI1',
		 params: {
			 hi1RequestPkId: hi1RequestPkId,
			 rejectCause: rejectComment
		 },
		 method: 'POST',
		 success: function (result,request){
			 var json = doJSON(result.responseText);
			 if (json.success){
				 /*Auditamos la accion*/
				switch(row.data.HI1_FILE_TYPE_ID){
					case 1:
						callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.rejectReq);
						break;
					case 2:
						callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.rejectPro);
						break;
					case 3:
						callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.rejectCes);
						break;
				}
				 Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Peticion rechazada correctamente',
						method: 'POST'
					}); 
			 }
		 },
		 failure: function (result,request){
			 error = true;
			 Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error al rechazar la peticion',
					method: 'POST'
				});
		 },
		 callback: function (result, request){
			 //Si todo sale OK
			 if (error == false){
					/*Actualizamos el estado del Mandamiento Judicial a Pendiente por Rechazo*/ 
					updateWarrantStateId(warrantPkId, front.globalVariables.warrantStatePtePorRechazo);
					
					var title = "INFO";
					var msg = "Se han rechazado las peticiones correctamente. ";
					var window = createWindowInfoOnWindow(title, msg, requestWindowId, front.globalVariables.INFO, gridHi1Id);	  
					window.show();
					Ext.getCmp(rejectWindowId).close();
					Ext.getCmp(requestWindowId).mask();
			 // Si algo FALLA
			 } else {
				//Como ha fallado se va revertir el cambio de estado.
				updateHI1State(hi1RequestPkId,4);
				var buttonFunction =  function(button, event) { 
					Ext.getCmp(requestWindowId+'_msgInfo'+'_msgSendWindow').close();
					Ext.getCmp(rejectWindowId).close();
					Ext.getCmp(requestWindowId).unmask();
				  };
			 	var title = "ERROR";
				var msg = "Se ha producido un error en el rechazo de las peticiones ";
				var messageWindow = Ext.create('front.customMessageWindow2',{
					id: requestWindowId+'_errInfo'+'_msgSendWindow',
					attributes:{
						title: title,
						value: msg,
						compId: rejectWindowId,
						windowId: requestWindowId,
						windType: 'error',
						buttFunc: buttonFunction,
						msgWindowId: requestWindowId+'_errInfo'+'_msgSendWindow'
					}
				});
				messageWindow.show();
				reloadGridByComponentId(gridHi1Id);
			 }
		 }
	});	
}