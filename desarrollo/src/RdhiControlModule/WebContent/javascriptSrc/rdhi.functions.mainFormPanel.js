/* CLASE QUE CONTIENE LAS FUNCIONES UTILIZADAS EN EL PANEL SECUNDARIO DE RDHI */

/**Funcion que recarga el formulario*/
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
		url : 'SearchInputFieldTypes?cr_id='+obj.getValue(),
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
				  id: fpId+'_inputForm_'+paramInputFieldTypeId.valor+'_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId,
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
				  //Almacenamos el id de los formularios añadidos para luego poder eliminarlos en el modo edicion del formulario
				  Ext.getCmp(fpId).attributes.formDateId = formDate.id;
			  }
			
			  //Almacenamos el id de los formularios añadidos para luego poder eliminarlos en el modo edicion del formulario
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

/** Funcion que resetea el formulario y lo devuelve a su configuracion inicial **/
function reloadRdhiMainForm(fpId) {
	if(!Ext.getCmp(fpId)){
		return;
	}
	Ext.getCmp(fpId+'_warrantFile').clearOnSubmit = true;  //Para que el reset afecte tambien al campo del fichero
	Ext.getCmp(fpId+'_additionalFile').clearOnSubmit = true;
	//Ocultamos los campos 'numero de peticiones' del mandamiento
	Ext.getCmp(fpId+'_numWarrantsContainer').hide();
	
	//Deshabilitamos los combos correspondientes
	Ext.getCmp(fpId+'_idComboServices').disable();
	Ext.getCmp(fpId+'_idComboServiceBlocks').disable();
	Ext.getCmp(fpId+'_idComboCatalogueRequests').disable();
	
	//Hacemos load de los stores de todos los combos para que se limpien los filtros que pudieran tener
	Ext.getCmp(fpId+'_idComboCSP').getStore().load();
	Ext.getCmp(fpId+'_idComboInputFieldTypes').getStore().load();
	Ext.getCmp(fpId+'_idComboRequestRspDataTypes').getStore().load();
	//Ext.getCmp(fpId+'_idComboPriorities').getStore().load();
	//Al resetear el formulario, ponemos el valor de la prioridad a 1 -'Normal' que es el valor por defecto.
	Ext.getCmp(fpId+'_idComboPriorities').setValue(1);
	//Ext.getCmp('idComboBeforeRequestId').getStore().load();
	//Ext.getCmp('idComboServices').getStore().load();
	//Ext.getCmp(fpId+'_idComboProvinces').getStore().load();
	//Ext.getCmp(fpId+'_idComboProcedureTypes').getStore().load();
	Ext.getCmp(fpId+'_idComboWarrants').getStore().load();
	
	/*Deshabilitamos los campos correspondientes para el formulario simple*/
	Ext.getCmp(fpId+'_idComboServices_simpleForm').disable();
	Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').disable();
	/*Recargamos los stores de los campos del formulario simple*/
	Ext.getCmp(fpId+'_idComboCSP_simpleForm').getStore().load();
	Ext.getCmp(fpId+'_idComboServices_simpleForm').getStore().load();
	Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').getStore().load();
	
	//Hacemos load de los stores de los combos existentes en los inputForms
	if(Ext.getCmp(fpId+'_inputFieldType_10_ComboSalutation_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_10_ComboSalutation_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).getStore().load();
	
	if(Ext.getCmp(fpId+'_inputFieldType_11_Province_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_11_Province_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).getStore().load();
	
	if(Ext.getCmp(fpId+'_inputFieldType_11_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_11_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).getStore().load();
	
	if(Ext.getCmp(fpId+'_inputFieldType_13_Province_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_13_Province_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).getStore().load();
	
	if(Ext.getCmp(fpId+'_inputFieldType_13_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_13_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).getStore().load();
	
	if(Ext.getCmp(fpId+'_inputFieldType_15_ComboMapDatum_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_15_ComboMapDatum_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).getStore().load();
	
	if(Ext.getCmp(fpId+'_inputFieldType_16_ComboType_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_16_ComboType_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).getStore().load();
	
	if(Ext.getCmp(fpId+'_inputFieldType_4_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_4_'+rdhi.globalVariables.rdhiUserTypeName+'_'+rdhi.globalVariables.rdhiRequestId).setFieldLabel('<b>IMEI</b>');
	
	Ext.getCmp(fpId+'_warrantFile').setRawValue("");
	Ext.getCmp(fpId+'_warrantFile').setValue("");
	Ext.getCmp(fpId+'_formWarrantAttachment').getForm().reset();
	Ext.getCmp(fpId+'_warrantAttachmentId').setValue(null);
	Ext.getCmp(fpId+'_modifyWarrantButton').setDisabled(true);

	Ext.getCmp(fpId+'_additionalAttachmentFieldContainer').setFieldLabel('<b>Archivo Adjunto</b>');
	Ext.getCmp(fpId+'_downloadAdditionalFile').setDisabled(true);
	Ext.getCmp(fpId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
	disableDownloadWarrantAttachment(fpId,true);
	//Mover el formulario con el comentario al fieldset attachmentsFieldset
	var formComments = Ext.getCmp(fpId+'_formCommentsId');	
	var fieldSet = Ext.getCmp(fpId+'_attachmentsFieldset');
	
	if (typeof fieldSet != 'undefined' && typeof formComments != 'undefined')
	{
		fieldSet.add(formComments);
	}	

	removeInputForm(fpId);
	Ext.getCmp(fpId).reset();
}

/**
 *  Funcion que se encarga de descargarse el fichero adjunto de una peticion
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
				/*Auditamos la accion de descarga*/
				 //rdhi.saveAudit(rdhi.globalVariables.auditExportResponse, sentRequestId);
				//window.open('DownloadAdditionalAttachment?additionalAttachmentId='+additionalAttachmentId+'&requestNumber='+requestNumber,'_blank');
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
					var windInfo = createWindowInfo(title, msgInfo , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.INFO);
					windInfo.show();
				}else if(attachmentId === 'true'){
					//Cuando no encontramos el fichero dentro del sistema de ficheros.
					var title = 'ERROR';
    			  	var msgError = 'No se ha encontrado el Archivo Adjunto en el sistema de ficheros.';
    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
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
    			  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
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
		  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+rdhi.globalVariables.formOrGrid, rdhi.globalVariables.ERROR);
		  	windError.show();
	 		
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAdditionalAttachment',
				method: 'POST'
			});  
			return;
		}
	}); 
	
}

/** Funcion que guarda la peticion en la base de datos y genera el xml **/
function sendRequest(fpId, combo)
{	
		var formWithoutFile = Ext.getCmp(fpId+'_formWithoutFile');
		//aNadimos el formulario con el campo de comentario al formulario principal formWithoutFile
		var formComments = Ext.getCmp(fpId+'_formCommentsId');
		formWithoutFile.add(formComments);
		
		var form = formWithoutFile.getForm();
		var ventanaGuardado = Ext.MessageBox.wait('Guardando Petici&oacuten en Base de Datos');
		form.submit({
			url: 'SaveNewRequest',
			params:{				
				//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
				user_HNode_PkId: front.globalVariables.adHierarchyNodeId
			},
			submitEmptyText: false,
            success: function(form, action) {
            	
            	ventanaGuardado.close();
            	var json = action.result;
            	
            	if(json.success)
				{
	                var sentRequestId = getParametro(json.parametros, "sentRequestId");
	                /*Auditamos la accion de generar peticion*/
	                callAuditCDModule(sentRequestId.valor, front.audit.actions.CDmodule.generateReq);
	                
	                Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=La peticion se ha guardado correctamente',
						method: 'POST'
					});
	                
	                var cspHostAlias = combo.getSelectedRecord().data.CSP_HOST_ALIAS;	                
	                generateRequestFile(fpId, sentRequestId, checkCspsIsOMV(combo.getSelectedRecord().data.CSP_STANDARD), checkIsOMVFte(cspHostAlias));
				}               
            },
            failure: function(form, action) {	
            	ventanaGuardado.close();
		       
		        var title = 'ERROR';
    			var msgError = 'No se ha podido guardar la petici&oacute;n en Base de Datos';
    			var windError = createWindowInfo(title, msgError , fpId, rdhi.globalVariables.ERROR);
			    windError.show();
		        
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error en la llamada al servlet SaveNewRequest',
					method: 'POST'
				});  
				return;	                        
            }
        });		
}


/****************************************************/
function generateRequestFile(fpId, sentRequestId, isOmv, isFte){
	var form = Ext.getCmp(fpId);
	var requestGenWindow = Ext.MessageBox.wait('Generando fichero con el contenido de la petici&oacute;n');
	/*Si el usuario que crea la peticion es un usuario administrador, además de crear la petición generaremos el XML de la misma y en 
     * caso de ser la ultima peticion confirmada/enviada del mandamiento, enviarlas todas.*/
    if (ad.actionVariables.MJConfirmarPetCd){
    	Ext.Ajax.request({
			url : 'SendRequestFile',
			method: 'POST',
			waitMsg : 'Generando Archivo de la petici&oacute;n...',
			timeout: 90000,
			params:{
				sent_request_id: sentRequestId.valor,
				is_omv: isOmv,
				is_fte: isFte
			},
			success: function (result,request)
	    		{
				requestGenWindow.close();
				  var json = doJSON(result.responseText);
	    		  if(json.success)
	    		  {
	    			  var generatedFile = getParametro(json.parametros, "generatedFile").valor;

	    			  var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
	    			  
	    			  /*Auditamos la accion de generar fichero de la peticion*/
	            	  callAuditCDModule(sentRequestId.valor, front.audit.actions.CDmodule.confirm);
	    			  
	    			  if (null != form.attributes.preAltaRequestId && typeof(form.attributes.preAltaRequestId) != 'undefined' && form.attributes.preAltaRequestId != 0){
	    				  updatePreAltaState(form.attributes.preAltaRequestId);
	    			  }
	    			  
	    			  var title = 'INFO';
	    			  var msgInfo = 'Se ha generado correctamente el archivo: <br>'+fileName+'<br>';
	    			  var windInfo = createWindowInfoWithPreAltas(title, msgInfo , fpId, rdhi.globalVariables.INFO, form.attributes.gridId, form.attributes.winId);
	    			  windInfo.show();
	    			 
	    			  Ext.Ajax.request({
							url : 'WriteLog?error_info=info&mensaje=Archivo '+generatedFile+' generado correctamente&audit=false',
							method: 'POST'
						});
	    			  //Reiniciamos la tarea de firma
	    			  //Ext.Ajax.request({
	    					//url : '/PeriodicalFileRelocator/ResetPeriodicalSignature',
	    					//method: 'POST',
	    					//waitMsg : 'Generando Archivo...',
	    					//timeout: 90000,
	    					//params:{
	    					//	sent_request_id: row.get('SENT_REQUEST_PK_ID'),
	    					//	is_omv: isOmv,
	    					//	is_fte: isFte
	    					//},success: function(){
	    					//	
	    					//},failure: function(result,request) {	    	 		
	    		    	 		//error = true;	    	 		 
	    		    	 		//Ext.Ajax.request({
	    					//		url : 'WriteLog?error_info=error&mensaje=Ha habido un error al reiniciar la tarea de firma',
	    					//		method: 'POST'
	    					//	});	
	    		    		//}
	    				//});
	    			  
					  reloadRdhiMainForm(fpId); //Llamamos a una funcion que resetea el formulario y deshabilita todos los campos necesarios
	    		  }
	    		  else
	    		  {
	    			  	//Limpiamos el formulario si se ha producido el error en la copia de xmls
	    			  	var reloadForm = getParametro(json.parametros, 'reloadForm');
	    			    if(reloadForm !== null)
	    			    {
	    			    	if (reloadForm.valor == 'true' && form.attributes.formMode === 'create')
		    			  	{
	    			    		reloadRdhiMainForm(fpId);//Llamamos a una funcion que resetea el formulario y deshabilita todos los campos necesarios
		    			  	}
	    			    }
	    			    
	    			    var title = 'ERROR';
		    			var msgError = 'Error al enviar el de la petici&oacute;n';
		    			var windError = createWindowInfo(title, msgError , fpId, rdhi.globalVariables.ERROR);
	    			    windError.show();
	    			    
	    			    Ext.Ajax.request({							
	    			    	url : 'WriteLog?error_info=error&mensaje=Error al generar el documento en la llamada SendFileRequest&audit=false',
							method: 'POST'
						});
	    		  }
	    	 	},
	    	 	failure: function (result,request)
	    		{	    	 		
	    	 		requestGenWindow.close();	
	    	 		
	    	 		var title = 'ERROR';
	    			var msgError = 'No se ha podido generar el archivo de la petici&oacute;n';
	    			var windError = createWindowInfo(title, msgError , fpId, rdhi.globalVariables.ERROR);
    			    windError.show();
	    	 		
	    	 		Ext.Ajax.request({						
	    	 			url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendFileRequest&audit=false',
						method: 'POST'
					});
	    	 		
	    		}				
			});
    }else{
    	requestGenWindow.close();	
		
		if (null != form.attributes.preAltaRequestId && typeof(form.attributes.preAltaRequestId) != 'undefined' && form.attributes.preAltaRequestId != 0){
			updatePreAltaState(form.attributes.preAltaRequestId);
		}
	
		var title = 'INFO';
		var msgInfo = 'La petici&oacute;n ha sido guardada correctamente.';
		var windInfo = createWindowInfoWithPreAltas(title, msgInfo , fpId, rdhi.globalVariables.INFO, form.attributes.gridId, form.attributes.winId);
		windInfo.show();
		 
		reloadRdhiMainForm(fpId); //Llamamos a una funcion que resetea el formulario y deshabilita todos los campos necesarios
    }                	
	
	
}

//funcion que actualiza la peticion de preAlta para indicar que es una peticion HIA
function updatePreAltaState(preAltaReqId){
	Ext.Ajax.request({
		url : '/RdhiPreAltaModule/UpdatePreAltaRequestState',
		method: 'POST',
		params:{
			preAltaReqId: preAltaReqId,
			new_flow_state_id: 1
		},
		waitMsg : 'Actualizando Pre-Alta...',
		timeout: 90000,
		success: function (result,request){
			var json = doJSON(result.responseText);
  		  	if(json.success)
  		  	{
//  		  	  var title = 'INFO';
//			  var msgInfo = 'Se ha generado correctamente el archivo XML: <br>'+fileName+'<br>';
//			  var windInfo = createWindowInfoOnWindow(title, msgInfo, winId, rdhi.globalVariables.INFO, gridId);
//			  windInfo.show();

			  Ext.Ajax.request({
				  url : 'WriteLog?error_info=info&mensaje=Estado de la petición actualziado correctamente',
				  method: 'POST'
			  });
  		  	}
  		  	else
  		  	{	
//	  		  	var title = 'INFO';
//				var msgError = 'No se ha podido actualizar el estado de la solicitud de Pre-Alta';
//				var windError = createWindowInfo(title, msgError , winId, rdhi.globalVariables.WARNING);
//			    windError.show();
//			    
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error al actualizar el estado de la petición de Pre-Alta UpdatePreAltaRequestState&audit=false',
					method: 'POST'
				}); 
  		  	}
	 	},
	 	failure: function (result,request)
		{	
//	 		var title = 'INFO';
//			var msgError = 'No se ha podido actualizar el estado de la solicitud de Pre-Alta';
//			var windError = createWindowInfo(title, msgError , winId, rdhi.globalVariables.WARNING);
//		    windError.show();
		    
	 		//Se escribe en los logs 
	 		Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet UpdatePreAltaRequestState&audit=false',
				method: 'POST'
			});
	 		return;
		}			
	});
}

/*Funcion que convierte el valor de la propiedad del fichero de configuracion que controla el formulario 
con los combos correspondientes */
function hiddeComplexForm(propertyParam){
	
	/*Propertyparam es la propiedad obtenida de hidden_complex_filtering, del fichero Configuration.properties*/
	/*if(propertyParam =='true'){
		return true;
	}	
	else{
		return false;
	}*/
	return true;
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
		url: 'UpdateRequestHIA',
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
                releaseLockEditUser(gridRecord.SENT_REQUEST_PK_ID,front.auditVariables.CD_MODULE,'desde el modulo de Conservacion de datos al editar la peticion de HIA con id: ');
                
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
