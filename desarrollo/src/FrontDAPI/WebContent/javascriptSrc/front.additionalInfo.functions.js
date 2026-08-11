/** 
 * Funcion que resetea el archivo cargado
 */ 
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
 * Funcion que resetea el archivo cargado
 */ 
function clearFileUploadItemDown(obj){
//    //Limpiamos los valores del fileField
	obj.down('component[itemId/="front.panel.warrant.form.warrantFileForm.field.warrantFileName"]').reset();
    var fld = obj.down('component[itemId/="front.panel.warrant.form.warrantFileForm.field.warrantFileName"]');
    
	Ext.form.field.File.superclass.setValue.call(fld, "");
	Ext.form.field.File.superclass.setRawValue.call(fld, "");
	
}
/**
 * Funcion que carga el fichero seleccionado en Additional File
 */
function loadAdditionalFile(fpId){
    Ext.getCmp(fpId+'_additionalFile').clearOnSubmit = false; //Por si venimos de un envio previo de otra solicitud
    var form = Ext.getCmp(fpId+'_formAdditionalAttachment').getForm();
    if(form.isValid()){
        form.submit({
            url: '/FrontDAPI/GetAdditionalFileContent',
            waitMsg: 'Cargando Fichero...',
            success: function(form, action) 
            {				                          
              var json = action.result;
              var filenameAdditionalAttachment = getParametro(json.parametros,'additionalAttachmentFileName').valor;
              var additionalAttachmentId = getParametro(json.parametros,'additionalAttachmentId').valor;
              
			  if(json.success)
			  {			
				  Ext.getCmp(fpId+'_additionalAttachmentId').setValue(additionalAttachmentId);
				  Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Archivo '+filenameAdditionalAttachment+' guardado en base de datos&audit=false',
						method: 'POST'
					});  
				  
				  front.Message.slideInfo('INFO','Archivo '+filenameAdditionalAttachment+' cargado satisfactoriamente');
				  Ext.getCmp(fpId+'_additionalAttachmentFieldContainer').setFieldLabel('<b>Archivo Adicional  </b><img src=images/tick.png>');
				  Ext.getCmp(fpId+'_downloadAdditionalFile').setDisabled(!ad.actionVariables.DescargarAdjAdicional);
			  }
			  else
			  {
					Ext.getCmp(fpId+'_additionalFile').setRawValue("");
					Ext.getCmp(fpId+'_downloadAdditionalFile').setDisabled(true);
					var title = 'ERROR';
			 		var msgError = getParametro(json.parametros, 'msg').valor;
					var windError = createWindowInfo(title, msgError , fpId, "error");
				 	windError.show();
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=Success False en la llamada al Servlet GetAdditionalFileContent&audit=false',
						method: 'POST'
					}); 
			  }
            },
            failure: function(form, action)  
            {
            	var title = 'ERROR';
                var json = action.result;
		 		var msgError = getParametro(json.parametros, 'msg').valor;
				var windError = createWindowInfo(title, msgError , fpId, "error");
			 	windError.show();
                Ext.getCmp(fpId+'_additionalFile').setRawValue("");
            }
        });
        }
}

/**
 * Funcion para descargar el archivo adicional
 * @param fpId
 * @param additionalAttachmentId
 */
function downloadAdditionalAttachment(fpId, additionalAttachmentId, formOrGrid){
	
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
					front.Message.slideInfo('INFO', 'La peticion no tiene ficheros adjuntos');
				}else if(attachmentId === 'true'){
					//Cuando no encontramos el fichero dentro del sistema de ficheros.
					front.Message.slideInfo('ERROR', 'No se ha encontrado el fichero adjunto');
    			  	
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAdditionalAttachment: No se ha encontrado el Archivo Adjunto en el sistema de ficheros.',
						method: 'POST'
					});  
				}
				else{
					//Ext.create('rdhi.errorMessage').show('Error RDHI', 'Se ha producido un error al recuperar los ficheros excel');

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
		  	var windError = createWindowInfo(title, msgError , 'rdhiGridId'+formOrGrid, front.globalVariables.ERROR);
		  	windError.show();
	 		
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet DownloadAdditionalAttachment',
				method: 'POST'
			});  
			return;
		}
	}); 
	
}

/**
 * Funcion en el que obtenemos el panel y el formulario de Informacion Adicional. 
 * Se procesa de forma diferente a la Pre-Alta la entrada del usuario debido a que esta informacion es para todas las peticiones y no para las seleccionadas. 
 */
function getAdditionalInfoFormCd(fpId, selections){
	
	index = 0;
	
	additionalInfo = Ext.create('front.additionalInfoForm',{
		id: Ext.id()+'_additionalForm',
		buttons: [
			     saveButton = Ext.create('front.button', {
					id: Ext.id()+'_saveButtonId',
					text: 'Guardar',
					handler : function(){
						
						var additionalFormId = this.up('panel').id;
						var commentsToCsp = Ext.getCmp(additionalFormId+'_commentstextarea').getValue();
						var commentsToAdmin = Ext.getCmp(additionalFormId+'_commentstextareaToAdmin').getValue();
						var additionalAttachmentId = Ext.getCmp(additionalFormId+'_additionalAttachmentId').getValue();
						var panelPrincipal = Ext.getCmp(fpId + '_formWithoutFile').up();
						var window = Ext.getCmp(fpId + '_additionalInfoWindow');

						/* Se hace un trim del valor del textArea de datos adicionales para posteriormente verificar si
						 * la cadena del textarea es vacia o no, impidiendo que el usuario introduzca espacios en 
						 * blanco en el campo*/						
						commentsToCsp = commentsToCsp.trim();
						commentsToAdmin = commentsToAdmin.trim();							

							
						if (canSendComentToCsp(front.auditVariables.CD_MODULE)){
							if (additionalAttachmentId == null && commentsToCsp == ""){
								var title = 'ERROR';
				    			var msgError = 'No ha introducido Informaci&oacute;n Adicional.';
				    			var windError = createWindowInfo(title, msgError , additionalFormId, front.globalVariables.ERROR);
							    windError.show();
							} else {
								for (var i=0;i<selections.length;i++){
									selections[i].set('COMMENTS', commentsToCsp);
									selections[i].set('ADDITIONAL_ATTACHMENT_ID', additionalAttachmentId);
								} 
								panelPrincipal.unmask();
								 window.destroy();
								 var title = 'INFO';
					    		 var msgInfo = 'Se ha guardado la Informaci&oacute;n Adicional correctamente.';
					    		 var infoMsg = createWindowInfo(title, msgInfo , fpId, front.globalVariables.INFO);
					    		 infoMsg.show();
							}
						} else {
							if (additionalAttachmentId == null && commentsToAdmin == ""){
								var title = 'ERROR';
				    			var msgError = 'No ha introducido Informaci&oacute;n Adicional.';
				    			var windError = createWindowInfo(title, msgError , additionalFormId, front.globalVariables.ERROR);
							    windError.show();
							} else {
								for (var i=0;i<selections.length;i++){
									selections[i].set('COMMENTS_TO_ADMIN', commentsToAdmin);
									selections[i].set('ADDITIONAL_ATTACHMENT_ID', additionalAttachmentId);
								} 
								 panelPrincipal.unmask();
								 window.destroy();
								 var title = 'INFO';
				    			 var msgInfo = 'Se ha guardado la Informaci&oacute;n Adicional correctamente.';
				    			 var infoMsg = createWindowInfo(title, msgInfo , fpId, front.globalVariables.INFO);
				    			 infoMsg.show();
							}
						}		
					}
			     })	
			 ]
	});
	return additionalInfo;
}
/**
 * Funcion en el que obtenemos el panel y el formulario de Informacion Adicional. 
 * Informacion adicional para las filas seleccionadas. 
 */
function getAdditionalInfoFormPreAlta(fpId, selections, windowId){
	
	var num = selections.length;
	index = 0;
	
	additionalInfo = Ext.create('front.additionalInfoForm',{
		id: Ext.id()+'_additionalForm',
		buttons: [
			     saveButton = Ext.create('front.button', {
					id: Ext.id()+'_saveButtonId',
					text: 'Guardar',
					handler : function(){ 	
						var additionalFormId = this.up('panel').id;
						var windowId = this.up('window').id;
						//var panelPrincipalId =  Ext.getCmp('preAltasMainPanel'+preAltas.globalVariables.formOrGrid);
						var commentsToCsp = Ext.getCmp(additionalFormId+'_commentstextarea').getValue();
						var commentsToAdmin = Ext.getCmp(additionalFormId+'_commentstextareaToAdmin').getValue();
						var additionalAttachmentId = Ext.getCmp(additionalFormId+'_additionalAttachmentId').getValue();
						
						/* Se hace un trim del valor del textArea de datos adicionales para posteriormente verificar si
						 * la cadena del textarea es vacia o no, impidiendo que el usuario introduzca espacios en 
						 * blanco en el campo*/						
						commentsToCsp = commentsToCsp.trim();
						commentsToAdmin = commentsToAdmin.trim();
						
						if (canSendComentToCsp(front.auditVariables.CD_MODULE)){
							if (additionalAttachmentId == null && commentsToCsp == ""){
								var title = 'ERROR';
				    			var msgError = 'No ha introducido Informacion Adicional.';
				    			var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
							    windError.show();
							} else {
								iterateAdditionalInfo(index, selections, commentsToCsp, commentsToAdmin, additionalAttachmentId, num, windowId);
							}
						} else {
							if (additionalAttachmentId == null && commentsToAdmin == ""){
								var title = 'ERROR';
				    			var msgError = 'No ha introducido Informacion Adicional.';
				    			var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
							    windError.show();
							} else {
								iterateAdditionalInfo(index, selections, commentsToCsp, commentsToAdmin, additionalAttachmentId, num, windowId);
							}
						}		
					}
			     })	
			 ]
	});
	return additionalInfo;
}