/**
 * Funcion en el que obtenemos el panel y el formulario de Informacion Adicional
 */
function getAdditionalInfoForm(fpId, selections, windowId){
	
	var num = selections.length;
	index = 0;
	
	additionalInfo = Ext.create('front.additionalInfoForm',{
		id: Ext.id()+'_additionalForm',
		buttons: [
			     saveButton = Ext.create('front.button', {
					id: Ext.id()+'_saveButtonId',
					text: 'Guardar',
					handler : function(){ 	
						//Se a�ade ventana de Guardado para en el caso de que haya muchas peticiones y el sistema tarde en guardarlo.
						
						
						var additionalFormId = this.up('panel').id;
						var windowId = this.up('window').id;
						//var panelPrincipalId =  Ext.getCmp('preAltasMainPanel'+preAltas.globalVariables.formOrGrid);
						var commentsToCsp = Ext.getCmp(additionalFormId+'_commentstextarea').getValue();
						var commentsToAdmin = Ext.getCmp(additionalFormId+'_commentstextareaToAdmin').getValue();
						var additionalAttachmentId = Ext.getCmp(additionalFormId+'_additionalAttachmentId').getValue();
						var panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
						
						/* Se hace un trim del valor del textArea de datos adicionales para posteriormente verificar si
						 * la cadena del textarea es vacia o no, impidiendo que el usuario introduzca espacios en 
						 * blanco en el campo*/						
						commentsToCsp = commentsToCsp.trim();
						commentsToAdmin = commentsToAdmin.trim();
						
						//Si lo que se ve es "Comentario para la Operadora"
						if (ad.actionVariables.CDEnviarComentarioCsp){
							if ((additionalAttachmentId == null && commentsToCsp == "") || (additionalAttachmentId == 0 && commentsToCsp == "") ){
								//Mensaje que te indica que no has introducido la Info Adicional													
								var buttonFunction =  function(button, event) { 
									Ext.getCmp(windowId+'_msgInfo'+'_msgErrorWindow').close();
									Ext.getCmp(windowId).unmask();
								};
							    var title = "ERROR";
								var msg = "No ha introducido la Informaci&oacute;n Adicional";
								var messageWindow = Ext.create('front.customMessageWindow2',{
									id: windowId+'_msgInfo'+'_msgErrorWindow',
									attributes:{
										title: title,
										value: msg,
										compId: windowId,
										windowId: panelPrincipalId,
										windType: front.globalVariables.ERROR,
										buttFunc: buttonFunction,
										msgWindowId: windowId+'_msgInfo'+'_msgErrorWindow'
									}
								});
								messageWindow.show();
							} else {
								var ventanaGuardado = Ext.MessageBox.wait('Guardando Informaci&oacute;n Adicional... ');
								iterateAdditionalInfo(index, selections, commentsToCsp, commentsToAdmin, additionalAttachmentId, num, windowId, ventanaGuardado);
							}
						//Si lo que se ve es "Comentario para el Admin"	
						} else {
							if ((additionalAttachmentId == null && commentsToAdmin == "") || (additionalAttachmentId == 0 && commentsToAdmin == "") ){
								//Mensaje que te indica que no has introducido la Info Adicional													
								var buttonFunction =  function(button, event) { 
									Ext.getCmp(windowId+'_msgInfo'+'_msgErrorWindow').close();
									Ext.getCmp(windowId).unmask();
								};
							    var title = "ERROR";
								var msg = "No ha introducido la Informaci&oacute;n Adicional";
								var messageWindow = Ext.create('front.customMessageWindow2',{
									id: windowId+'_msgInfo'+'_msgErrorWindow',
									attributes:{
										title: title,
										value: msg,
										compId: windowId,
										windowId: panelPrincipalId,
										windType: front.globalVariables.ERROR,
										buttFunc: buttonFunction,
										msgWindowId: windowId+'_msgInfo'+'_msgErrorWindow'
									}
								});
								messageWindow.show();
							} else {
								var ventanaGuardado = Ext.MessageBox.wait('Guardando Informaci&oacute;n Adicional... ');
								iterateAdditionalInfo(index, selections, commentsToCsp, commentsToAdmin, additionalAttachmentId, num, windowId, ventanaGuardado);
							}
						}
								
						
					}
			     })	
			 ]
	});
	
	return additionalInfo;
}

/**
 * Funcion de iteraccion de informacion Adicional
 */
function iterateAdditionalInfo(index, selections, commentsToCsp, commentsToAdmin, additionalAttachmentId, num, windowId, ventanaGuardado){
	
	var failIndex = 0;
	var row = selections[index];
	var prealtaRequestId = row.data.PREALTA_REQUEST_ID;
	
	if(row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestPendiente){
		//HAcemos una llamada al servlet donde cogemos los datos del formulario y los gurdamos en la tabla PREALTA_REQUESTS
		Ext.Ajax.request({
			 url : 'SaveAdditionalInfo',
			 params: {
				 prealtaRequestId: prealtaRequestId,
				 commentsToCsp: commentsToCsp,
				 commentsToAdmin: commentsToAdmin,
				 additionalAttachmentId: additionalAttachmentId
			 },
			 method: 'POST',
			 success: function (result,request){
				 var json = doJSON(result.responseText);
				 if (json.success){
					 
					 /*Auditoria de la informacion adicional de preAlta*/
//					 Ext.Ajax.request({
//						 url : '/DpControlModule/GetServerTime',
//						 method: 'POST',
//						 success: function (result,request){
//							 var json = doJSON(result.responseText);
//							 if (json.success){
								 front.AuditPreAlta(front.audit.actions.preAlta.addInfo , front.globalVariables.connectedUserName, prealtaRequestId, front.globalVariables.codGrupo);
//							 }
//						 }
//					});
					 
					 Ext.Ajax.request({
							url : 'WriteLog?error_info=info&mensaje=INFO de Informacion Adicional actualizado',
							method: 'POST'
						}); 
				 }
			 },
			 failure: function (result,request){
				 failIndex++;
				 Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=Error al actualizar la Informacion Adicional',
						method: 'POST'
					});
			 },
			 callback: function (result, request){
				 //Si todo sale OK
				 if (failIndex == 0){
					 index++;
					 if (index < num){
						 iterateAdditionalInfo(index, selections, commentsToCsp, commentsToAdmin, additionalAttachmentId, num, windowId, ventanaGuardado);
					 } else {
						 var panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
						 Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).store.load();
						 //Mensaje que te indica que se ha introducido SATISFACTORIAMENTE la Informacion Adicional					 
						 /*BUG: se oculta la ventana de info*/
						 Ext.getCmp(windowId).destroy();
						 ventanaGuardado.close();
						 var title = 'INFO';
			    		 var msgInfo = 'Se ha guardado la Informaci&oacute;n Adicional correctamente.';
			    		 var infoMsg = createWindowInfo(title, msgInfo , panelPrincipalId, front.globalVariables.INFO);
			    		 infoMsg.show();
					 }
				 // Si algo FALLA
				 } else {
					 ventanaGuardado.close();
					 var panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
					 Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).store.load();
					 /*BUG: se oculta la ventana de info*/
					 var buttonFunction =  function(button, event) { 
							Ext.getCmp(windowId+'_msgInfo'+'_msgErrorWindow').close();
							Ext.getCmp(windowId).unmask();
						};
					    var title = "ERROR";
						var msg = "Ha habido un error al guardar la Informaci&oacute;n Adicional";
						var messageWindow = Ext.create('front.customMessageWindow2',{
							id: windowId+'_msgInfo'+'_msgErrorWindow',
							attributes:{
								title: title,
								value: msg,
								compId: windowId,
								windowId: panelPrincipalId,
								windType: front.globalVariables.ERROR,
								buttFunc: buttonFunction,
								msgWindowId: windowId+'_msgInfo'+'_msgErrorWindow'
							}
						});
						messageWindow.show();
				 }
			 }
		});	
	} else {
		index++;
		if (index<num){
			iterateAdditionalInfo(index, selections, commentsToCsp, commentsToAdmin, additionalAttachmentId, num, windowId, ventanaGuardado);
		} else {
			var panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
			 Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).store.load();
			 Ext.getCmp(windowId).destroy();
			 ventanaGuardado.close();
			 var title = 'INFO';
    		 var msgInfo = 'Se ha guardado la Informaci&oacute;n Adicional correctamente.';
    		 var infoMsg = createWindowInfo(title, msgInfo , panelPrincipalId, front.globalVariables.INFO);
    		 infoMsg.show();
		}
	}
	
}
