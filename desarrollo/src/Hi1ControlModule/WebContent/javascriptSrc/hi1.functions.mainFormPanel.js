/**
 * Diferentes funciones a la hora de generar una peticion HI1
 */

/**
 * Función para obtener el formulario y su id
 */
function getMainFormId(){
	return 'hi1MainFormPanel';
}

function getMainForm(){
	hi1MainFormPanel = Ext.create('hi1MainFormPanel', {
		/* Se aNade Ext.id() para que el main form panel siempre tenga un id dinamico.
		 * Esta funcion nos devolvera una secuencia de numeros que siempre será distinta en cada ejecucion.
		 * Esto nos resolvera el ticket 0002194*/
		id: Ext.id()+'_'+getMainFormId()
	});
	hi1MainFormPanel.attributes.formMode = front.globalVariables.formModeCreation;
	Ext.getCmp(Ext.id()+'_'+getMainFormId() + '_hi1MainFormPanelCodGrupo').setValue(front.globalVariables.codGrupo);
	return hi1MainFormPanel;
}

/**
 * Funcion que activa o desactiva el boton de Descargar Archivo ( de mandamiento)
 * */
function disableDownloadWarrantAttachment(fpId,event){
	Ext.getCmp(fpId+'_visualizeWarrantFileButtonId').setDisabled(event);
}	

/**
 * Función para habilitar o deshabilitar los componentes del formulario del mandamiento
 * se pasara por parametro el valor true para desabilitarlo, false, para habilitarlos
 **/
function disableWarrantFormFields(param,fpId){
	
	
	Ext.getCmp(fpId+'_idComboProvinces').setDisabled(param);
    Ext.getCmp(fpId+'_idComboTowns').setDisabled(param);     
    Ext.getCmp(fpId+'_idComboCourts').setDisabled(param);     
    Ext.getCmp(fpId+'_ProcedureNumber').setDisabled(param);
 	Ext.getCmp(fpId+'_idComboProcedureTypes').setDisabled(param);
 	Ext.getCmp(fpId+'_idComboLeasWarrant').setDisabled(param);
 	Ext.getCmp(fpId+'_warratDocumentDate').setDisabled(param);

	
}

/**
 * Funcion que resetea el archivo cargado 
 **/
function clearFileUpload(id,fpId){
    // get the file upload element
    fileField     = document.getElementById(fpId+'_'+id);
    // get the file upload parent element
    parentNod     = fileField.parentNode;
    // create new element
    tmpForm        = document.createElement("form");
    parentNod.replaceChild(tmpForm,fileField);
    tmpForm.appendChild(fileField);
    tmpForm.reset();
    parentNod.replaceChild(fileField,tmpForm);
    //Validamos el formulario para deshabilitar el boton en la peticion 9Z01. 
    //En esta peticion el fichero adicional es obligatorio y no se debe permitir enviar la peticion sin el fichero adicional
    if (id == 'additionalFile')
    	Ext.getCmp(fpId+'_'+id).validate();
    
    //Limpiamos los valores del fileField
    var fld = Ext.getCmp(fpId+'_'+id);
	Ext.form.field.File.superclass.setValue.call(fld, "");
	Ext.form.field.File.superclass.setRawValue.call(fld, "");
}

/**
 * Funcion utilizada para recargar el grid cuya id pasamos como parametro
 **/
function reloadGridByComponentId(gridId){

	Ext.getCmp(gridId).store.load();
}

/** Función que convierte el valor de la propiedad del fichero de configuracion 
 * pasado como parametro 
 * al correspondiente booleano
 **/
function convertStringToBoolean(propertyString){
	//Comparamos el valor que tiene la propiedad si es 'true', booleanProperty será true, en cualquier otro caso será false.
	var booleanProperty = (propertyString.toLowerCase() === 'true');
	return booleanProperty;
}

/** 
 * Función que guarda la peticion en la base de datos y genera el xml
 * @param fpId
 */
function sendRequest(fpId)
{
	/*Variable con el valor de rdhiStateId que obtenemos como constante, este valor podremos pasarlo a este punto como parametro 
	 * en funcion de como se defina la forma de crear peticiones.*/	
		var formWithoutFile = Ext.getCmp(fpId+'_formWithoutFile');
//		//aNadimos el formulario con el campo de comentario al formulario principal formWithoutFile
		var formComments = Ext.getCmp(fpId+'_formCommentsId');
		formWithoutFile.add(formComments);
		
		var form = formWithoutFile.getForm();
		var ventanaGuardado = Ext.MessageBox.wait('Guardando Petici&oacuten en Base de Datos');
		form.submit({
			url: 'Hi1SaveNewRequest',
			params:{				
				//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
				user_HNode_PkId: front.globalVariables.adHierarchyNodeId
			},
			submitEmptyText: false,
            success: function(form, action) {
            	
            	ventanaGuardado.close();
            	var json = action.result;
            	if(json.success) {
            	
            		var hi1RequestId = getParametro(json.parametros, "hi1RequestId");
            		
					Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=La peticion se ha guardado correctamente',
						method: 'POST'
					});
					
					if (ad.actionVariables.MJConfirmarPetIlc){
						var combo = Ext.getCmp(fpId+'_idComboCSP');    
						generateFile(fpId, hi1RequestId.valor, checkCspsIsOMV(combo.getSelectedRecord().data.CSP_STANDARD));

					} else {
						var title = 'INFO';
						var msgInfo =   'La petici&oacute;n se ha guardado correctamente';
						var windInfo = hi1CreateWindowInfo(title, msgInfo , fpId, front.globalVariables.INFO);
						windInfo.show();
					}
					
					reloadHi1MainForm(fpId); //Llamamos a una funcion que resetea el formulario y deshabilita todos los campos necesarios

				}
            },
            failure: function(form, action) {	
            	ventanaGuardado.close();		        
            	var title = 'ERROR';
				var msgError =   'No se ha podido guardar la petici&oacute;n en Base de Datos';
				var windError = hi1CreateWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
				windError.show();
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error en la llamada al servlet Hi1SaveNewRequest',
					method: 'POST'
				});  
				return;	                        
            }
        });			
}



/**
 * Funcion que llama a generar el XML
 * @param fpId
 * @param hi1RequestId
 */
function generateFile(fpId, hi1RequestId, isOmv){
		
		// Llamamos al servlet de creacion XML
		// Esta funcion solo es para cuando se crea una peticion por parte del Administrador, no sirve para nada mas
		Ext.Ajax.request({
			url : 'SendHi1FileRequest',
			method: 'POST',
			waitMsg : 'Generando Archivo...',
			timeout: 90000,
			params:{
				hi1_request_id: hi1RequestId,
				is_omv: isOmv
			},
			success: function (result,request) {
				
			  var json = doJSON(result.responseText);
    		  if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
    		  {
    			  var generatedFile = getParametro(json.parametros, "generatedFile").valor;
    			//Auditamos la peticion
//   			  	  switch (record.get('HI1_FILE_TYPE_ID')){
//   			  		case 1:
//   			  			callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.confirmReq);
//   			  			break;
//   			  		case 2:
//   			  			callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.confirmPro);
//   			  			break;
//   			  		case 3:
//   			  			callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.confirmCes);
//   			  			break;
//   			  	  }
    			  var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
    			  hi1.Message.slideInfoLong('Env&iacute;o del archivo correcto','El archivo <br>'+fileName+'<br> se ha generado correctamente', 4000);   			    			 
    			  
    		  } 
    		  else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
			  {
				showSessionExpiredWindow();
			  }
    		  else
    		  {
    			  	//Limpiamos el formulario si se ha producido el error en la copia de xmls
    			  	var reloadForm = getParametro(json.parametros, 'reloadForm');
    			    if(reloadForm !== null)
    			    {
    			    	if (reloadForm.valor == "true" && form.attributes.formMode === 'create')
	    			  	{
	    			  		reloadHi1MainForm(fpId); //Llamamos a una funcion que resetea el formulario y deshabilita todos los campos necesarios
	    			  	}
    			    }
    			    
    			  	//Al fallar la generación del XML, se borra la peticion insertada ahora mismo de BBDD.
	    	 		Ext.Ajax.request({
						url : 'DeleteHi1RequestServletByHi1RequestId?hi1_request_id='+hi1RequestId,
						method: 'POST'
					});	
	    	 		
	    	 		var title = 'ERROR';
					var msgError =  getParametro(json.parametros, 'msg').valor;		
					var windError = hi1CreateWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
					windError.show();
					
	    	 		
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet SendHi1FileRequest&audit=false',
						method: 'POST'
					}); 
    		  }
	    	},
	    	failure: function (result,request){
	    	 		
			  	//Al fallar la generación del XML, se borra la peticion insertada ahora mismo de BBDD.
    	 		Ext.Ajax.request({
					url : 'DeleteHi1RequestServletByHi1RequestId?hi1_request_id='+hi1RequestId,
					method: 'POST'
				});	
    	 		
    	 		var title = 'ERROR';
				var msgError =  'No se ha podido generar el archivo XML.';	
				var windError = hi1CreateWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
				windError.show();								
    	 		
    	 		//Se escribe en los logs 
    	 		Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendHi1FileRequest&audit=false',
					method: 'POST'
				});
	    	 		
	    	}	
				
		});
	
}

/** 
 * Funcion para editar los datos de la peticion en la BBDD
 **/
function editRequest(fpId, gridRecord){
	
    var gridId = Ext.getCmp(fpId).attributes.gridId;
	var idVentanaPeticion = gridId+'_datosPeticion';
	
	var formWithoutFile = Ext.getCmp(fpId+'_hi1MainFormPanel');
	//aNadimos el formulario con el campo de comentario al formulario principal formWithoutFile
	var formComments = Ext.getCmp(fpId+'_additionalForm');
	formWithoutFile.add(formComments);
	
	var form = formWithoutFile.getForm();
	var ventanaGuardado = Ext.MessageBox.wait('Actualizando Petici&oacuten de Intervenci&oacuten');
	
	var commentsToAdmin = Ext.getCmp(fpId+'_additionalForm' + '_commentstextareaToAdmin').getValue();
	var commentsToCsp = Ext.getCmp(fpId+'_additionalForm' + '_commentstextarea').getValue();
	
	form.submit({
		url: 'UpdateHi1Request',
		params:{
			//Pasamos los datos del registro del grid para no tener que realizar consultas adicionales a la BBDD
			hi1_request_pk_id: gridRecord.HI1_REQUEST_PK_ID,	
			hi1RequestType: gridRecord.HI1_REQUEST_TYPE_ID,
			commentsToAdmin: commentsToAdmin,
			commentsToCsp: commentsToCsp,
			'USER_ROLE_NAME': front.globalVariables.userRoleName,
			connectedUserName: front.globalVariables.connectedUserName
		},
		submitEmptyText: false,
        success: function(form, action) {
        	
        	ventanaGuardado.close();
        	var json = action.result;
        	if(json.success)
			{
                var hi1ReqPkId = getParametro(json.parametros, "hi1ReqPkId");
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
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=La peticion se ha actualizado correctamente',
					method: 'POST'
				});
				 /*Cuando confirmemos editar una peticion tendremos que cambiar el valor del campo oculto 
					 'prev_status', para no revertir a su valor inicial que pasará a ser pendiente de revisión.*/
   			
   			 	Ext.getCmp(gridId+'_hi1PrevStatus').setValue(0);
				//Desbloqueamos la petición
				releaseLockEditUser(hi1ReqPkId,front.auditVariables.ILC_MODULE,'desde el modulo de Intervencion al editar la peticion de HI1 con id: ');
				
				var title = 'INFO';
				var msgInfo = 'La petici&oacute;n ha sido actualizada.';
				var windInfo = hi1CreateWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
				windInfo.show();		

				
			}               
        },
        failure: function(form, action) {	
        	ventanaGuardado.close();
	        
        	var title = 'ERROR';
			var msgError =   'No se ha podido guardar la petici&oacute;n en Base de Datos';
			var windError = hi1CreateWindowInfo(title, msgError , idVentanaPeticion, front.globalVariables.ERROR);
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
 * Función para crear el backup del mandamiento a modificar.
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
 * Función para actualizar el mandamiento en la tabla de warrants.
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
 * Funcion para modificar la peticion en la tabla de hi1_requests y si tiene permiso para confirmar la modificación, la confirma.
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
	//actualizamos la petición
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
	        	//Confirmar modificación
	        	Ext.Ajax.request({
        			url : 'ConfirmModifyByRefused', 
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
							var windInfo = hi1CreateWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
							windInfo.show();
        	        	}else{
        	        		var title = 'INFO';
							var msgInfo = 'La petici&oacute;n queda pendiente de confirmaci&oacute;n. ';
							var windInfo = hi1CreateWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
							windInfo.show();
        	        	}
        	        }
	        	});
	        	
	        	}else{
	        	    var title = 'INFO';
					var msgInfo = 'La petici&oacute;n ha sido actualizada.';
					var windInfo = hi1CreateWindowInfoOnWindow(title, msgInfo , idVentanaPeticion, front.globalVariables.INFO, gridId);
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
/* Funcion que hace el formulario no editable */
function makeNoEditable(myForm, hi1RequestTypeId){
	
	for (var i=0; i<myForm.getForm().getFields().length; i++){
		var field = myForm.getForm().getFields().get(i);
		if (field.xtype == "checkboxfield"){
			field.setDisabled(true);
			if (hi1RequestTypeId == 2 || hi1RequestTypeId == 3 || hi1RequestTypeId == 4){
				field.setHidden(false);
			} else {
				field.setHidden(true);
			}
		} else {		
			field.setEditable(false);	
			field.setReadOnly(true);			
		}
	}
	
}