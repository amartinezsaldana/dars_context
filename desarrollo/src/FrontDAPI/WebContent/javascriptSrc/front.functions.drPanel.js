/* CLASE QUE CONTIENE LAS FUNCIONES UTILIZADAS EN EL PANEL PRINCIPAL DE RDHI */
function onServiceSelectFormModeView (obj, fpId){
	
	var inputFieldTypeId = Ext.getCmp(fpId + '_idComboInputFieldTypes_simpleForm');
	var crId = Ext.getCmp(fpId + '_idComboCatalogueRequests');
	
	//eliminar el formulario que hubiese
	removeInputFormHIA(fpId);

	inputFieldTypeId.getStore().load({
		params: {
			'service_id': obj.getValue(),
			'csp_id': Ext.getCmp(fpId+'_idComboCSP_simpleForm').getValue()
		}
	});
	
	crId.getStore().load({
		params : {
			'service_id' : Ext.getCmp(fpId+'_idComboServices_simpleForm').getValue(),
			'input_field_type_id' : Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').getValue()
		}
	});
	
	inputFieldTypeId.enable();
	inputFieldTypeId.clearValue();
	inputFieldTypeId.clearInvalid();
	inputFieldTypeId.store.clearFilter(false);
	
	crId.disable();
	crId.clearValue();
	crId.clearInvalid();
	crId.store.clearFilter(false);
	
}

function comprobarFechasYFormulario(fpId){		// Si devuelve TRUE, todo esta correcto

	var formularioFecha = Ext.getCmp(fpId + '_warrantPetitionsForm').attributes.formDateId;	//Id del formulario de fechas y horas
	var dateForm = Ext.getCmp(formularioFecha);
	
	var cspCombo = Ext.getCmp(fpId+'_idComboCSPWarrant');
	var serviceCombo = Ext.getCmp(fpId+'_idComboServices_simpleForm');
	var inputFieldCombo = Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm');
	
	var nivField = Ext.getCmp(fpId).down('component[itemId="front.field.NIV"]');

	var formularioValid = false;
	//Validamos el formulario de las fechas
	if (dateForm.isValid() == false){
		return formularioValid;
	} else if (cspCombo.getValue() == null || cspCombo.getValue() == ""){
		if (cspCombo.validate() != true){
			return formularioValid;
		}
	} else if (serviceCombo.getValue() == null || serviceCombo.getValue() == ""){
		if (serviceCombo.validate() != true){
			return formularioValid;
		}
	} else if (inputFieldCombo.getValue() == null || inputFieldCombo.getValue() == ""){
		if (inputFieldCombo.validate() != true){
			return formularioValid;
		}
		
	} else if(nivField.getValue() == null || nivField.getValue() == ""){ 
		if(ad.actionVariables.CDActivarNIV){
			if(nivField.validate() != true){
				return formularioValid;
			}
		}else{
			formularioValid = true;
		}
	} else {
		if (dateForm.getForm().getFields().get(0).validate() == true && dateForm.getForm().getFields().get(1).validate() == true 
				&& dateForm.getForm().getFields().get(2).validate() == true && dateForm.getForm().getFields().get(3).validate() == true){
			if(ad.actionVariables.CDActivarNIV && nivField.validate() == true){
				formularioValid = true;
			}else if(!ad.actionVariables.CDActivarNIV){			
				formularioValid = true;
			}
		} 
	}
	return formularioValid;
}

/** Funcion que filtra el combo de catalogRequest en funcion del valor del combo de Servicio y el inputFieldType
 * Esta funcion se utiliza en el modo EDICION y VISUALIZACION de una peticion, ya que en este panel no tenemos grid*/
function onCatalogueRequestSelect(obj,fpId) {
	
	var crId = Ext.getCmp(fpId + '_idComboCatalogueRequests');
	
	//Llamamos a al funcion que obtiene el parametro de entrada requerido y modifica el fieldlabel del formulario
    obtainInputFieldHIA(obj,fpId);
}

/**
 * Funcion que obtiene el parametro de entrada requerido y modifica el fieldlabel del formulario
 **/
function obtainInputFieldHIA(obj,fpId) {
	
    Ext.Ajax.request({
		url : '/RdhiControlModule/SearchInputFieldTypes?cr_id='+obj.getValue(),
		method: 'POST',
		success: function (result,request)
		{
		  var json = doJSON(result.responseText);
		  if(json.success)
		  {
			  var paramInputFieldTypeId = getParametro(json.parametros, "inputFieldTypeId");
			  
			  /**Limpiamos cualquier formulario que hubiese*/
			  removeInputFormHIA(fpId);
			  
			  //Para la peticion no estructurada 9Z01 el fichero adicional es obligatorio
			  if (paramInputFieldTypeId.valor == 99) // 99 => ID de este tipo de input field en la tabla INPUT_FIELD_TYPES
			  {
				  Ext.getCmp(fpId+'_additionalForm'+'_additionalFile').allowBlank = false;
				  //Validamos para comprobar si el fichero se ha aNadido y activar o desactivar el boton de envio
				  Ext.getCmp(fpId+'_additionalForm'+'_additionalFile').validate();
			  }
			  else{
				  Ext.getCmp(fpId+'_additionalForm'+'_additionalFile').allowBlank = true;
			  }
			  //aNadimos el formulario correspondiente al inputFieldType obtenido
			  formType = 'front.inputForm_'+paramInputFieldTypeId.valor;
			  formToAdd = Ext.create(formType, {
				  id: fpId+'_inputForm_'+paramInputFieldTypeId.valor+'_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId,
				  attributes:{
					  fpId: fpId
				  }
			  });
			  
			  Ext.getCmp(fpId+'_datosPeticion').add(formToAdd);
			  
			  /*Anadimos el formulario que contiene los combos de fechas y horas salvo para los tipos 21 y 22*/
			  if(paramInputFieldTypeId.valor != 21 && paramInputFieldTypeId.valor != 22){
				  formDate = Ext.create('front.dateForm', {
					  id: fpId+'_dateForm'+'_inputForm_'+paramInputFieldTypeId.valor,
					  attributes:{
						  fpId: fpId
					  }
				  });
				  Ext.getCmp(fpId+'_datosPeticion').add(formDate);
				  //Almacenamos el id de los formularios a�adidos para luego poder eliminarlos en el modo edicion del formulario
				  Ext.getCmp(fpId).attributes.formDateId = formDate.id;
			  }
			
			  //Almacenamos el id de los formularios a�adidos para luego poder eliminarlos en el modo edicion del formulario
			  Ext.getCmp(fpId).attributes.formToAddId = formToAdd.id;
			  
			  Ext.getCmp(fpId+'_datosPeticion').updateLayout();	
		  }
		  else
		  {
			  var title = 'ERROR';
			  var msgError =  getParametro(json.parametros, 'msg').valor;
			  var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
			  windError.show();
			  
			  Ext.Ajax.request({
				  url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al servlet SearchInputFieldTypes',
				  method: 'POST'
			  });
			  
		  }
		  
	 	},
	 	failure: function (result,request){	 		
	 		 var title = 'ERROR';
	 		 var msgError = 'No se han podido cargar los datos del formulario.';
			 var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
		 	 windError.show();
	 		  Ext.Ajax.request({
				  url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SearchInputFieldTypes',
				  method: 'POST'
			  });
		}
	});
	
}

/** 
 *Funcion que elimina el formulario que habia, si estaba definido.
 *formToAdd contendra el formulario que se esta mostrando
 **/
function removeInputFormHIA(fpId){
	if(Ext.getCmp(fpId).attributes.formToAddId!=''){
		var inputFormToAddId = Ext.getCmp(fpId).attributes.formToAddId;
		if(Ext.getCmp(fpId).attributes.formDateId!=''){
			var formDateId = Ext.getCmp(fpId).attributes.formDateId;
			Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(formDateId), true);
		}
		Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(inputFormToAddId));
		Ext.getCmp(fpId+'_datosPeticion').updateLayout();
	}
}

/**Funcion que carga los tipos de CATALOGUE_REQUEST segun el tipo de Servicio y de Dato Aportado*/
function onInputFieldTypeIdSelect(obj, fpId){
	
	//eliminar el formulario que hubiese
	removeInputFormHIA(fpId);
	
	var crId = Ext.getCmp(fpId + '_idComboCatalogueRequests');
	
	crId.getStore().load({
		params : {
			'service_id' : Ext.getCmp(fpId+'_idComboServices_simpleForm').getValue(),
			'input_field_type_id' : Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').getValue()
		}
	});
	
	crId.enable();
	crId.clearValue();
	crId.clearInvalid();
	crId.store.clearFilter(false);

}

/**
 * Funcion para comprobar si estan todos los campos del formulario rellenos
 * @param fpId
 */
function validarFormulario(fpId){

	var formularioId = Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId;		//Id del formulario segun el catalogueRequest
	var formInputField = Ext.getCmp(formularioId);	

	//Obtener el inputFieldId
	var id = formularioId.split("_");
	var inputFieldId = id[id.length-2];

	// Validar cada tipo de formulario


	// Grupo A --> el campo necesario es el 0
	if (inputFieldId == 3 || inputFieldId == 4 || inputFieldId == 5 
			|| inputFieldId == 12 || inputFieldId == 14 || inputFieldId == 17 || inputFieldId == 19 || inputFieldId == 20) {
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (formInputField.getForm().getFields().get(0).validate() == true ){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		} else {
			return false;
		}
		// Grupo B --> El campo necesario es el 0 y 1		
	} else if (inputFieldId == 1 || inputFieldId == 2 || inputFieldId == 6 || inputFieldId == 7 || inputFieldId == 8 || inputFieldId == 9 || inputFieldId == 16 || inputFieldId == 18 ){
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (formInputField.getForm().getFields().get(0).validate() == true && formInputField.getForm().getFields().get(1).validate() == true){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		}
		// Grupo C --> El campo necesario es el 1 y 3
	} else if (inputFieldId == 10){
		if (formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""
			|| formInputField.getForm().getFields().get(3).getValue() != null || formInputField.getForm().getFields().get(3).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		} else {
			return false;
		}
		// Grupo D --> Los campos necesarios en el formulario son 0, 6, 7 y 8
	} else if (inputFieldId == 11 || inputFieldId == 13){
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(6).getValue() != null || formInputField.getForm().getFields().get(6).getValue() != ""
				|| formInputField.getForm().getFields().get(7).getValue() != null || formInputField.getForm().getFields().get(7).getValue() != ""
					|| formInputField.getForm().getFields().get(8).getValue() != null || formInputField.getForm().getFields().get(8).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		} else {
			return false;
		}
		// Grupo F --> Los campos necesarios son el 0, 1, 2 y 3
	} else if (inputFieldId == 21 || inputFieldId == 22) {
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""
				|| formInputField.getForm().getFields().get(2).getValue() != null || formInputField.getForm().getFields().get(2).getValue() != ""
					|| formInputField.getForm().getFields().get(3).getValue() != null || formInputField.getForm().getFields().get(3).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				// PAra este tipo de peticion no se tiene formulario de fecha y hora
				return true;
			} else {
				return false;
			}
		}
		// Grupo E --> Los campos necesario son el 0, 1 y 3
	} else if (inputFieldId == 15) {
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""
				|| formInputField.getForm().getFields().get(3).getValue() != null || formInputField.getForm().getFields().get(3).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				} else {
					return false;
				}
			} else {
				return false;
			}
		}
	} else if (inputFieldId == 99){
		// El campo de texto nos da igual que este relleno o no. Comprobamos fechas, horas y demas
		if (comprobarFechasYFormulario(fpId) == true){
			return true;
		} else {
			return false;
		}
	} else {
		return false;
	}

}

function disableDownloadWarrantAttachment(fpId,event){
	Ext.getCmp(fpId+'_visualizeWarrantFileButtonId').setDisabled(event);
}

/* Funcion que se encarga de descargarse el fichero adjunto de una peticion
 * 
 */
function downloadAdditionalAttachment(fpId, additionalAttachmentId){
	
	var waitDownloadWindow = Ext.MessageBox.wait('Descargando ...');	
	
	Ext.Ajax.request({
		url : '/FrontDAPI/SearchAdditionalAttachmentId',
		method: 'POST',
		params: 
	  	  { 
			additionalAttachmentId: additionalAttachmentId
	  	  },
		success: function (result, request)
		{
			
			var json = doJSON(result.responseText);
			if(json.success){
				var additionalAttachmentId = getParametro(json.parametros, 'attachmentId').valor;
				//Para descargar el fichero excel crearemos un iframe oculto, que ejecutara la llamada al servlet
	            try {
	                Ext.destroy(Ext.get('downloadAdditionalAttachmentIframe'));
	            }
	            catch(e) {}
	            
	            Ext.DomHelper.append(document.body, {
	                tag: 'iframe',
	                id:'downloadAdditionalAttachmentIframe',
	                frameBorder: 0,
	                width: 0,
	                height: 0,
	                css: 'display:none;visibility:hidden;height:0px;',
	                src: '/FrontDAPI/DownloadAdditionalAttachment?additionalAttachmentId='+additionalAttachmentId
	            });
				
			}else{
				var noAttachmentFound = getParametro(json.parametros, 'noAttachmentFound') == null ? 'false' : getParametro(json.parametros, 'noAttachmentFound').valor;
				var attachmentId =  getParametro(json.parametros, 'notExist') == null ? 'false' : getParametro(json.parametros, 'notExist').valor;
				
				if(noAttachmentFound === 'true'){
					//Cuando no tiene archivos adjuntos
					var title = 'INFO';
					var msgInfo=  'La petici&oacute;n no tiene ficheros adjuntos.';
					var windInfo = createWindowInfo(title, msgInfo , 'rdhiGridId'+front.globalVariables.formOrGrid, front.globalVariables.INFO);
					windInfo.show();
				}else if(attachmentId === 'true'){
					//Cuando no encontramos el fichero dentro del sistema de ficheros.
					var title = 'ERROR';
    			  	var msgError = 'No se ha encontrado el Archivo Adjunto en el sistema de ficheros.';
    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+front.globalVariables.formOrGrid, front.globalVariables.ERROR);
    			  	windError.show();
    			  	
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAdditionalAttachment: No se ha encontrado el Archivo Adjunto en el sistema de ficheros.',
						method: 'POST'
					});  
				}
				else{
					//Ext.create('rdhi.errorMessage').show('Error RDHI', 'Se ha producido un error al recuperar los ficheros excel');
					var title = 'ERROR';
    			  	var msgError = 'Se ha producido un error al descargar el adjunto.';
    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+front.globalVariables.formOrGrid, front.globalVariables.ERROR);
    			  	windError.show();
    			  	
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAdditionalAttachment',
						method: 'POST'
					});  
				}
				
			}
			waitDownloadWindow.close();

	 	},
	 	failure: function (result,request){
	 		waitDownloadWindow.close();
	 		//Ext.create('rdhi.errorMessage').show('Error RDHI', 'Se ha producido un error al recuperar los ficheros excel');
	 		var title = 'ERROR';
		  	var msgError =  'Se ha producido un error al descargar los ficheros adjuntos.';
		  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+front.globalVariables.formOrGrid, front.globalVariables.ERROR);
		  	windError.show();
	 		
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAdditionalAttachment',
				method: 'POST'
			});  
			return;
		}
	}); 
	
}

/*Funcion para borrar las Solicitudes de Conservacion de Datos insertados en BBDD en caso de que se produzca un error*/
function rollbackCD(rdhiData, warrantId, totalRecords){

	//var deleteNumContained = false;

	/*Variable para almacenar los datos de aquellos items de los que tenemos que hacer rollback de la accion de auditoria*/
	var auditDataToRollback = '';

	Ext.Ajax.request({
		url : 'DeleteSentRequestsFromRollback',
		method : 'POST',
		params : {
			jsonArray: rdhiData
			,warrant_Id: warrantId
			,num_total_req: totalRecords
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se han eliminado correctamente las peticiones de Conservacion de Datos de la BBDD.&audit=false',
					method: 'POST'
				});  
				//deleteNumContained = true;
				/*Hacemos rollback de los registros insertados en la auditoria relacionados con los borrados.*/
				if(getParametro(json.parametros, 'jsonData')!=null){
					auditDataToRollback = Ext.util.JSON.decode(getParametro(json.parametros, 'jsonData').valor);				
					rollBackAuditData(auditDataToRollback.request_number_list, front.audit.actions.CDmodule.generateReq, front.auditVariables.CD_MODULE);
					rollBackAuditData(auditDataToRollback.warrant_id_xml, front.audit.actions.warrantModule.create, front.auditVariables.WARRANT_MODULE);
				}

			}
		},
		failure: function(result){
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al eliminar las peticiones de Conservacion de Datos de la BBDD',
				method: 'POST'
			});  			
			//Si falla el borrado de una peticion, entonces significa que aun se mantiene por lo que no hace falta disminuir el NUM_CONTAINED_REQUEST del WARRANT
			//deleteNumContained = false;
		}

//		,
//		callback: function (result){
//			if (deleteNumContained == true){
//				//Procedemos a borrar del num_Contained_request del warrant
//				Ext.Ajax.request({
//					url : '/FrontDAPI/DecreaseNumContainedRequests',
//					method : 'POST',
//					params : {
//						jsonLength: rdhiData.length,
//						warrantId: warrantId
//					},
//					success : function(result) {
//						Ext.Ajax.request({
//							url : 'WriteLog?error_info=info&mensaje=Se ha decrementado correctamente el NUM_CONTAINED_REQUEST del Mandamiento.&audit=false',
//							method: 'POST'
//						});
//					}, 
//					failure: function (result, request){
//						Ext.Ajax.request({
//							url : 'WriteLog?error_info=error&mensaje=Ha habido un error al decrementar el NUM_CONTAINED_REQUEST del Mandamiento.&audit=false',
//							method: 'POST'
//						});
//					}
//				});
//			}
//		}
	});
}

function sendRequestCD(view, cdReqData, numRecords, index, fpId, progWindow, doRollback, store, isOmv, isFte, isSendingOk){

	var record = store.getAt(index);
	var dataJson = Ext.util.JSON.encode(record.data);
	var comments = record.data.COMMENTS;
	var commentsToAdmin = record.data.COMMENTS_TO_ADMIN;
	var additionalAttachmentId = record.data.ADDITIONAL_ATTACHMENT_ID;
	var sentRequestId = 0;
	var warrantPkId = Ext.getCmp(fpId + '_warrantHiddenId').getValue();
	var userCodGrupo = Ext.getCmp(fpId + '_idComboUserGroupsWarrant');

	Ext.Ajax.request({
		url: '/FrontDAPI/SaveNewRequest',
		submitEmptyText: false,
		method: 'POST',
		timeout: 90000,
		params: {
			'WARRANT_ATTACHMENT_ID': Ext.getCmp(fpId + '_warrantAttachmentId').getValue(),
			'WARRANT_ID_HIDDEN': Ext.getCmp(fpId + '_warrantHiddenId').getValue(),
			'CODIGO_GRUPO': userCodGrupo.value,
			'CONNECTED_USER_NAME': front.globalVariables.connectedUserName,
			'USER_ROLE_NAME': front.globalVariables.userRoleName,
			'COMMENTS':  comments,
			'COMMENTS_TO_ADMIN':  commentsToAdmin,
			'ADDITIONAL_ATTACHMENT_ID': additionalAttachmentId,
			dataJson: dataJson
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			,user_HNode_PkId: front.globalVariables.adHierarchyNodeId
		},
		success: function(result) {
			var json = JSON.parse(result.responseText);

			if (json.success) {
				sentRequestId = getParametro(json.parametros, "sentRequestId").valor;
				callAuditCDModule(sentRequestId, front.audit.actions.CDmodule.generateReq);
				/*Anadimos al array de peticiones los datos de la peticion insertada. Este array se usara en caso de que se produzca 
				 un error durante la generacion de peticiones para realizar un borrado de los registros insertados.*/
				cdReqData.push(sentRequestId);

				Ext.Ajax.request({
					url: 'WriteLog?error_info=info&mensaje=La peticion se ha guardado correctamente',
					method: 'POST'
				});
				
			} else {
				Ext.Ajax.request({
					url: 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveNewRequest',
					method: 'POST'
				});
				doRollback = true;
			}
		},
		failure: function(result) {
			Ext.Ajax.request({
				url: 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet SaveNewRequest',
				method: 'POST'
			});
			doRollback = true;
		}, 
		callback: function(result, request){

			if (ad.actionVariables.MJConfirmarPetCd && sentRequestId!=0){
				generateRequestXmlCD(view, cdReqData, numRecords, index, fpId, progWindow, doRollback, store,sentRequestId, isOmv, isFte, warrantPkId);
			}else{
				index++;
				if (index < numRecords && !doRollback) {
					sendRequestCD(view, cdReqData, numRecords, index, fpId, progWindow, doRollback, store, isOmv, isFte,isSendingOk);
				}else {
					if (doRollback) {
						progWindow.close();
						rollbackCD(cdReqData, Ext.getCmp(fpId + '_warrantHiddenId').getValue(), numRecords);
						var title = 'ERROR';
						var msgError = 'No se han podido generar las peticiones, pruebe de nuevo, si el problema persiste contacte con el equipo de soporte.';
						var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
						windError.show();
						
					}else if(!isSendingOk){
						progWindow.close();
						
						var title = 'ERROR';
						var msgError = 'No se han podido enviar las peticiones, deber&aacute;n ser confirmadas de nuevo, si el problema persiste contacte con el equipo de soporte.';
						var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
						windError.show();
						reloadRdhiMainFormCD(fpId);

					}else {
						progWindow.close();
						Ext.Ajax.request({
							url: 'WriteLog?error_info=info&mensaje=Peticiones de Conservacion de Datos guardadas en BBDD correctamente.&audit=false',
							method: 'POST'
						});
						var title = 'INFO';
						var msgInfo = 'Se han generado las peticiones de Conservacion de Datos correctamente';
						var windInfo = createWindowInfo(title, msgInfo , fpId, front.globalVariables.INFO);
						windInfo.show();
						reloadRdhiMainFormCD(fpId);
					}
				}
			}
		}		
	});
}

function validateFields(id, record){
	
	inputFieldTypeId = record.get('IN_FIELD_TYPE_ID');
	if (inputFieldTypeId == 6 || inputFieldTypeId == 7 || inputFieldTypeId == 8 || inputFieldTypeId == 9){
		
		var inputForm = Ext.getCmp(id+'_inputForm_'+record.get('IN_FIELD_TYPE_ID')+'_'+front.globalVariables.rdhiRequestId);
		
		var country = inputForm.getForm().getFields().get(0).getValue();
		var field = inputForm.getForm().getFields().get(1);
		
		if(country == "ES"){
			switch(inputFieldTypeId){
				case 6:
					Ext.apply(field,{ vtype :'dniValidator'});
					break;
				case 7:
					Ext.apply(field,{ vtype :'cifValidator'});
					break;
				case 8:
					Ext.apply(field,{ vtype :'passportValidator'});
					break;
				case 9:
					Ext.apply(field,{ vtype :'nieValidator'});
					break;
			}
		}else{
			switch(inputFieldTypeId){
				case 6:
					Ext.apply(field,{ vtype :'dniNonValidator'});
					break;
				case 7:
					Ext.apply(field,{ vtype :'cifNonValidator'});
					break;
				case 8:
					Ext.apply(field,{ vtype :'passportNonValidator'});
					break;
				case 9:
					Ext.apply(field,{ vtype :'nieNonValidator'});
					break;
			}
		}
		field.validate();
		
	}
	
}

function makeEditable(myForm){
	
	for (var i=0; i<myForm.getForm().getFields().length; i++){
		var field = myForm.getForm().getFields().get(i);
		field.setEditable(true);	
		field.setReadOnly(false);
		/*reseteamos el valor inicial de los campo al valor que hemos cargado de BD 
		para poder comprobar si el formulario ha cambiado*/		
		field.resetOriginalValue();
	}	
}


function makeNoEditable(myForm){
	
	for (var i=0; i<myForm.getForm().getFields().length; i++){
		var field = myForm.getForm().getFields().get(i); 
		field.setEditable(false);	
		field.setReadOnly(true);			
	}
	
}

function showOriginalWarrantLabel(fpId, fechaMandamientoOriginal, formId){	
	//fpId sera el ID para coger los componentes del formulario
	//formId sera el ID del formulario en global ---- Habra en sitios que los dos IDs coincidan, en otros no
	//En caso de tener fecha de mandamiento original la mostraremos en el formulario con un check verdesino mostraremos un check rojo
	Ext.getCmp(fpId+'_originalWarrantCheckForm').setHidden(false);	//Si lo vamos a mostrar, lo primero que debemos hacer el formulario visible
	if(null!=fechaMandamientoOriginal && fechaMandamientoOriginal!=''){	//Si se ha recibido el Original del Mandamiento
		fechaMandamientoOriginal = Ext.Date.format(fechaMandamientoOriginal, 'd/m/Y H:i:s');
		Ext.getCmp(fpId+'_originalWarrantText').setText('<b>Original del Mandamiento Recibido: </b><img src=images/original_warrant.png>' ,false);
		//Ext.getCmp(fpId+'_originalWarrantDate').setText('<b>Fecha de Recepci&oacute;n: '+ fechaMandamientoOriginal ,false);
		Ext.getCmp(fpId+'_originalWarrantDate').setText('<b>' + fechaMandamientoOriginal + '</b>' ,false);
		Ext.getCmp(formId).doLayout();							
	}else{
		Ext.getCmp(fpId+'_originalWarrantText').setText('<b>Original del Mandamiento Recibido: </b><img src=images/no_original.png>' ,false);
		Ext.getCmp(fpId+'_originalWarrantDate').setHidden(true);
		Ext.getCmp(formId).doLayout();	
	}

}
//Funcion que resetea el formulario y lo devuelve a su configuracion inicial
function reloadRdhiMainFormCD(fpId) {
	if(!Ext.getCmp(fpId)){
		return;
	}
	Ext.getCmp(fpId+'_warrantFile').clearOnSubmit = true;  //Para que el reset afecte tambien al campo del fichero

	//Deshabilitamos los combos correspondientes
	Ext.getCmp(fpId+'_idComboServices_simpleForm').disable();

	/*Front Warrant*/
	Ext.getCmp(fpId + '_idComboProvinces').clearValue();
	Ext.getCmp(fpId + '_idComboProvinces').getStore().clearFilter();
	Ext.getCmp(fpId + '_idComboProvinces').getStore().load();
	Ext.getCmp(fpId + '_idComboTowns').clearValue();
	Ext.getCmp(fpId + '_idComboTowns').getStore().clearFilter();
	Ext.getCmp(fpId + '_idComboTowns').setDisabled(true);
	Ext.getCmp(fpId + '_idComboCourts').clearValue();
	Ext.getCmp(fpId + '_idComboCourts').getStore().clearFilter();
	Ext.getCmp(fpId + '_idComboCourts').setDisabled(true);
	Ext.getCmp(fpId + '_idComboProcedureTypes').clearValue();
	Ext.getCmp(fpId + '_idComboProcedureTypes').getStore().clearFilter();
	Ext.getCmp(fpId + '_idComboProcedureTypes').getStore().load();
	Ext.getCmp(fpId + '_ProcedureNumber').setValue("");
	Ext.getCmp(fpId + '_idComboLeasWarrant').clearValue();
	Ext.getCmp(fpId + '_numRefInternaId').setValue("");
	Ext.getCmp(fpId + '_warrantDocumentDate').setValue("");
	Ext.getCmp(fpId + '_idDiligPrevHidden').setValue("");
	Ext.getCmp(fpId + '_idComboCSPWarrant').setDisabled(false);

	/*Front petition */
	Ext.getCmp(fpId + '_idComboPriorities').setValue(1);
	Ext.getCmp(fpId + '_idBeforeRequestIdText').setValue("");
	Ext.getCmp(fpId + '_DeliveryPointHIA').setValue("");
	Ext.getCmp(fpId + '_DeliveryPointHIB').setValue("");
	Ext.getCmp(fpId + '_idComboCSP_simpleForm').clearValue();
	Ext.getCmp(fpId + '_idComboServices_simpleForm').clearValue();
	Ext.getCmp(fpId + '_idComboInputFieldTypes_simpleForm').clearValue();
	
	/*Deshabilitamos los campos correspondientes para el formulario simple*/
	Ext.getCmp(fpId+'_idComboServices_simpleForm').disable();
	Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').disable();
	
	/*Recargamos los stores de los campos del formulario simple*/
	Ext.getCmp(fpId+'_idComboCSPWarrant').getStore().load();
	Ext.getCmp(fpId+'_idComboCSP_simpleForm').getStore().load();
	Ext.getCmp(fpId+'_idComboServices_simpleForm').getStore().load();
	Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').getStore().load();

	//Hacemos load de los stores de los combos existentes en los inputForms
	if(Ext.getCmp(fpId+'_inputFieldType_10_ComboSalutation_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_10_ComboSalutation_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_11_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_11_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_11_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_11_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_13_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_13_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_13_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_13_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_15_ComboMapDatum_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_15_ComboMapDatum_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_16_ComboType_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_16_ComboType_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_4_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_4_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).setFieldLabel('<b>IMEI</b>');

	Ext.getCmp(fpId+'_warrantFile').setRawValue("");
	Ext.getCmp(fpId+'_warrantFile').setValue("");
	Ext.getCmp(fpId+'_formWarrantAttachment').getForm().reset();
	Ext.getCmp(fpId+'_warrantAttachmentId').setValue(null);

	Ext.getCmp(fpId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
	Ext.getCmp(fpId + '_sendButtonCd').setDisabled(true);
	//Grid de Peticiones de Convervacion de Datos a Enviar
	Ext.getCmp(fpId + '_peticionCdCatalogue_grid').store.removeAll();
	//Catalogo de peticiones
	Ext.getCmp(fpId + '_HIAgrid').store.removeAll();
	//Mover el formulario con el comentario al fieldset attachmentsFieldset
	var formComments = Ext.getCmp(fpId+'_formCommentsId');	
	var fieldSet = Ext.getCmp(fpId+'_attachmentsFieldset');

	if (typeof fieldSet != 'undefined' && typeof formComments != 'undefined')
	{
		fieldSet.add(formComments);
	}	

	removeInputFormPetitionsForm(fpId);
	Ext.getCmp(fpId + '_warrantPetitionsForm').reset();
	Ext.getCmp(fpId + '_PDF_panel').collapse();
	Ext.getCmp(fpId + '_PDF_panel').remove(Ext.getCmp(fpId + '_PDF_panel').items.get(0));
	
	Ext.getCmp(fpId + '_formWithoutFile').reset();
	/*En entorno DGP recargaremos el valor del combo de sistema a partir del grupo del usuario conectado*/
	//Comprobacion para la recarga del combo de sistema de monitorizacion.
	loadLeaComboByUserGroup(Ext.getCmp(fpId + '_idComboLeasWarrant'));
	
	//Recarga del combo Grupo
	Ext.getCmp(fpId + '_idComboUserGroupsWarrant').getStore().load({
		params:{
			'userName': front.globalVariables.userName,
			'codGrupo': front.globalVariables.codGrupo
		},
		callback : function(records, options, success) {
				Ext.getCmp(fpId + '_idComboUserGroupsWarrant').setValue(front.globalVariables.codGrupo);
	    }
	});

	Ext.getCmp(fpId + '_formWithoutFile').doLayout();
}

/*Funcion para editar los datos de la peticion en la BBDD*/
function editRequestHIA(fpId, gridRecord){
	
    var gridId = Ext.getCmp(fpId).attributes.gridId;
    var idVentanaPeticion = gridId+'_datosPeticion';
	var formWithoutFile = Ext.getCmp(fpId);
	//aNadimos el formulario con el campo de comentario al formulario principal formWithoutFile
	var formComments = Ext.getCmp(fpId+'_additionalForm');
	formWithoutFile.add(formComments);
	
	var form = Ext.getCmp(fpId+'_peticionesForm').getForm();
	var ventanaGuardado = Ext.MessageBox.wait('Actualizando Petici&oacuten en Base de Datos');

	var commentsToAdmin = Ext.getCmp(fpId+'_additionalForm' + '_commentstextareaToAdmin').getValue();
	var commentsToCsp = Ext.getCmp(fpId+'_additionalForm' + '_commentstextarea').getValue();
	var additionalAttachmentId = Ext.getCmp(fpId+'_additionalForm' + '_additionalAttachmentId').getValue();
	
	if (gridRecord.IN_FIELD_TYPE_ID == 99){
		if (additionalAttachmentId == 0){
			
			ventanaGuardado.close();
			
			var title = 'ERROR';
			var msgError = 'Hay que introducir Informaci&oacuten Adicional a la petici&oacuten.';
			var windError = createWindowInfo(title, msgError , idVentanaPeticion, front.globalVariables.ERROR);
			windError.show();
			
			return;
		}
	}
	
	form.submit({
		url: '/RdhiControlModule/UpdateRequestHIA',
		params:{
			//Pasamos los datos del registro del grid para no tener que realizar consultas adicionales a la BBDD
			sent_request_pk_id: gridRecord.SENT_REQUEST_PK_ID,
			warrantPkId: gridRecord.WARRANT_ID,	//Es el WARRANT_PK_ID
			commentsToAdmin: commentsToAdmin,
			commentsToCsp: commentsToCsp,
			additionalAttachmentId: additionalAttachmentId,
			connectedUserName: front.globalVariables.connectedUserName,
			'USER_ROLE_NAME': front.globalVariables.userRoleName

		},
		submitEmptyText: false,
        success: function(form, action) {
        	var json = action.result;       	
        	if(json.success)
			{
                var newRequestNumber = getParametro(json.parametros, "requestNumber");
                ventanaGuardado.close();
                releaseLockEditUser(gridRecord.SENT_REQUEST_PK_ID,front.auditVariables.CD_MODULE,'desde el modulo de mandamientos al editar la peticion de HIA con id: ');
                
    			var title = 'INFO';
				var msg = 'La peticion '+newRequestNumber.valor+' se ha actualizado correctamente.';
				var windInfo = createWindowInfoOnWindow(title, msg , idVentanaPeticion, front.globalVariables.INFO, gridId);
				windInfo.show();
				
				/*Auditamos la edicion de la peticion*/
				callAuditCDModule(gridRecord.SENT_REQUEST_PK_ID, front.audit.actions.CDmodule.edit);
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se ha guardado correctamente la Informacion Adicional',
					method: 'POST'
				});
				
			}  else {
				var title = 'ERROR';
    			var msgError = 'No se ha podido actualizar la petici&oacute;n en la Base de Datos';
    			var windError = createWindowInfo(title, msgError , idVentanaPeticion, front.globalVariables.ERROR);
    			windError.show();
			}             
        },
        failure: function(form, action) {
        	ventanaGuardado.close();
			
			var title = 'ERROR';
			var msgError = 'No se ha podido actualizar la petici&oacute;n en la Base de Datos';
			var windError = createWindowInfo(title, msgError , idVentanaPeticion, front.globalVariables.ERROR);
			windError.show();
			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=Se ha producido un error en UpdateAdditionalInfo',
				method: 'POST'
			});
			//Vamos a dejar el formulario bien para que cuando de error se pueda cerrar sin que haya ningun problema.		
			var formComments = Ext.getCmp(fpId+'_formCommentsId');	
			var fieldSet = Ext.getCmp(fpId+'_attachmentsFieldset');
			if (typeof fieldSet != 'undefined' && typeof formComments != 'undefined')
			{
				fieldSet.add(formComments);
			}
             
        }
    });		
	
}


function rejectRequestHIA_Front(row, requestWindowId, gridHiaId, rejectWindowId, rejectComment, warrantPkId){
	var requestNumber = row.data.REQUEST_NUMBER;
	var error = false;	//variable de error para la generacion del archivo, si es TRUE es que ha fallado. Si es FALSE es que no a fallado
	var statusOk = false;
	

	//Comprobamos el sistema de monitorizacion real en BBDD.
	Ext.Ajax.request({
		url: "/FrontDAPI/LoadRdhiState",
		//Pasamos como parametro el PkId del mandamiento seleccionado
		method: 'POST',
		params: {
				sentRequestId: row.get('SENT_REQUEST_PK_ID')
			},
			success: function (result)
			{
					rdhiState = result.responseText;
					if(rdhiState == 3 ||rdhiState == 4){
						statusOk = true;
					}
			},
			failure: function (response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR consultando el estado de la peticion',
					method: 'POST'
				});
			}, 
			callback: function(result){
				if(statusOk){
						//Hacemos una llamada al servlet donde se rechaza una petici�n y se inserta el rechazo en el historico
						Ext.Ajax.request({
							 url : '/WarrantManagementModule/RejectRequestHIA',
							 params: {
								 requestNumber: requestNumber,
								 rejectCause: rejectComment
							 },
							 method: 'POST',
							 success: function (result,request){
								 var json = doJSON(result.responseText);
								 if (json.success){
									 error = false;
									 /*Auditamos la accion de rechazo de la peticion*/		        						            			    			  		 
//									Ext.Ajax.request({
//										 url : '/DpControlModule/GetServerTime',
//										 method: 'POST',
//										 success: function (result,request){
//											 var json = doJSON(result.responseText);
//											 if (json.success){
						  		  					front.AuditDataRetention(front.audit.actions.CDmodule.reject, front.globalVariables.connectedUserName, requestNumber, front.globalVariables.codGrupo);
//											 }
//										 }
//									});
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
										var window = createWindowInfoOnWindow(title, msg, requestWindowId, front.globalVariables.INFO, gridHiaId);	  
										window.show();
										Ext.getCmp(rejectWindowId).close();
										Ext.getCmp(requestWindowId).mask();
								 // Si algo FALLA
								 } else {
									//Como ha fallado se va revertir el cambio de estado.
									updateHIAState(requestNumber,4);
									var buttonFunction =  function(button, event) { 
										Ext.getCmp(requestWindowId+'_msgInfo'+'_msgSendWindow').close();
										Ext.getCmp(rejectWindowId).close();
										Ext.getCmp(requestWindowId).unmask();
									  };
								 	var title = "ERROR";
									var msg = "Se ha producido un error en el rechazo de las peticiones ";
									var messageWindow = Ext.create('front.customMessageWindow2',{
										id: requestWindowId+'_msgInfo'+'_msgSendWindow',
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
									reloadGridByComponentId(gridHiaId);
								 }
							 }
					});	
				}else{
					var buttonFunction =  function(button, event) { 
						Ext.getCmp(requestWindowId+'_msgInfo'+'_msgSendWindow').close();
						Ext.getCmp(rejectWindowId).close();
						Ext.getCmp(requestWindowId).unmask();
					  };
				 	var title = "ERROR";
					var msg = "Se ha producido un error en el rechazo de las peticiones. Una petici&oacute;n tiene un Estado de Monitorizaci&oacute;n que no permite el rechazo ";
					var messageWindow = Ext.create('front.customMessageWindow2',{
						id: requestWindowId+'_msgInfo'+'_msgSendWindow',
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
					reloadGridByComponentId(gridHiaId);
				}
			}
	});
}

/*Funcion utilizada para recargar el grid cuya id pasamos como parametro*/
function reloadGridByComponentId(gridId){

	Ext.getCmp(gridId).store.load();
}
