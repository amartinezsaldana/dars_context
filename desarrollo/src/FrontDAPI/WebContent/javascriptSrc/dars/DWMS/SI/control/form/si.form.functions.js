/************************/
/*******INCIDENCIAS******/
/************************/

/**
 * Funcion para crear una incidencia nueva en BBDD.
 */
function createTicket(mainIncform, attachGrid){

	var okFlag = true;
	var incId = 0;
	
	var incGroup = mainIncform.down('component[itemId=sgi.form.inc.field.codGrupo]');
	
	/**Formamos un objeto Json que pasaremos como parametro para evitar problemas con los submit de campos tipo file.*/
	//form.getValues() --> devuelve una cadena con cada nombre de campo del formulario y el valor del mismo.
	var jsonData = Ext.JSON.encode(mainIncform.getValues());
	var rootComponent = mainIncform;
	if (typeof mainIncform.up('window') != 'undefined' && mainIncform.up('window')!= null){
		rootComponent = mainIncform.up('window');
	}
	mainIncform.mask('Creando la incidencia, por favor espere...');

	Ext.Ajax.request({
		url : '/SGIControlModule/SaveNewInc',
		method : 'POST',
		params : {
			dataJson: jsonData,
			user_group: front.globalVariables.adHierarchyNodeCode,
			h_node_str: incGroup.getValue()
		},
		success: function(result,request){     			

			var json = doJSON(result.responseText);
			if(json.success)
			{
				incId = getParametro(json.parametros, 'incId').valor;
				/*Si el usuario tiene permisos para confirmar incidencias, entendemos que es admin, por lo que actualizamos el estado de la incidencia*/
				if(isSgiAdmin()){
					sgi.updateOpenByAdmin(mainIncform);
				}
			}
			else{
				okFlag = false;
				callWritelogError(front.modules.sgi_module, '-- Error al crear una incidencia', false);				
			}
		},
		failure: function (result, request){
			okFlag = false;
			callWritelogError(front.modules.sgi_module, '-- Error al crear una incidencia (llamada servlet SaveNewInc)', false);
			
			var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			var msgError = front.multilanguage.sgi.messages.windowText.msg_inc_creation_fail[front.language];
			createMsgWindow(title, msgError ,mainIncform.id, front.windowsType.error);
		}, 
		callback: function (){
			/*Si tenemos algun fichero adjunto en la incidencia, iremos actualizando los datos de dichos adjuntos a�adiendo el id
			 * de la incidencia a la que pertencen y moviendolos a la ruta correspondiente.*/
			if(attachGrid.store.data.length > 0){
				//Movemos y actualizamos los adjuntos de 1 en 1
				var callbackFunc = function(){resetFormConfig (mainIncform, rootComponent, okFlag);};
				moveAttachments(mainIncform, incId, attachGrid, 0, attachGrid.store.data.length, false, callbackFunc);
			}else{
				resetFormConfig (mainIncform, rootComponent, okFlag);
			}
			//insertamos la auditoria si se ha creado la incidencia correctamente
			if(incId!=0){
				callAuditSgi(incId, front.audit.actions.sgiModule.createTicket);
			}
		}
	});

}

/**
 * Funcion para gestion del cierre y reseteo del formulario
 * @param mainForm
 * @param rootComp
 */
function resetFormConfig (mainForm, rootComp, okFlag){
	mainForm.unmask();
	//Si todo ha ido ok:
	if(okFlag){
		
		callWritelogInfo(front.modules.sgi_module, '-- Incidencia generada correctamente. ', false);
		
		//Mostramos mensaje al usuario
		if (typeof mainForm.up('window') != 'undefined' && mainForm.up('window')!= null){
			
			var title = front.multilanguage.sgi.messages.windowText.title_info[front.language];
			var msgInfo = front.multilanguage.sgi.messages.windowText.msg_inc_creation_ok[front.language];
			createMsgWindowOnWindow(title, msgInfo ,mainForm.id, front.windowsType.info, rootComp.id);
			
		}else{					
			var title = front.multilanguage.sgi.messages.windowText.title_info[front.language];
			var msgInfo = front.multilanguage.sgi.messages.windowText.msg_inc_creation_ok[front.language];
			createMsgWindow(title, msgInfo ,mainForm.id, front.windowsType.info);
			
			sgiResetForm(mainForm);
		}
	}else{
		callWritelogError(front.modules.sgi_module, '-- Error al crear la incidencia', false);
		
		var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
		var msgError = front.multilanguage.sgi.messages.windowText.msg_inc_creation_fail[front.language];
		createMsgWindow(title, msgError ,mainForm.id, front.windowsType.error);
	}
}


/**
 * Funcion para editar una incidencia existente en BBDD.
 */
function updateTicket(form){

	//Al confirmar los cambios la incidencia pasara a estado abierto.
	form.down('component[itemId/=".field.incState"]').setValue(2);
	
	/**Formamos un objeto Json que pasaremos como parametro para evitar problemas con los campos tipo file.*/
	//form.getValues() --> devuelve una cadena con cada nombre de campo del formulario y el valor del mismo.
	var jsonData = Ext.JSON.encode(form.getValues());
	var rootComponent = form.up('window');

	rootComponent.mask('Modificando los datos de la incidencia, por favor espere...');
	Ext.Ajax.request({
		url : '/SGIControlModule/UpdateIncData',
		method : 'POST',
		params : {
			dataJson: jsonData,
			user_code: front.globalVariables.userName,
			user_group:	front.globalVariables.codGrupo
		},
		success: function(result,request){     			

			var json = doJSON(result.responseText);
			if(json.success)
			{
				callAuditSgi(form.getValues().INC_PK_ID, front.audit.actions.sgiModule.updateTicket);
				
				var title = front.multilanguage.sgi.messages.windowText.title_info[front.language];
				var msgInfo = front.multilanguage.sgi.messages.windowText.msg_inc_edit_ok[front.language];
				createMsgWindowOnWindow(title, msgInfo ,form.id, front.windowsType.info, rootComponent.id);

				callWritelogInfo(front.modules.sgi_module, '-- Incidencia modificada correctamente', false);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al modificar la incidencia', false);

				var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
				var msgError = front.multilanguage.sgi.messages.windowText.msg_inc_edit_fail[front.language];
				createMsgWindow(title, msgError ,form.id, front.windowsType.error);
			}
		},
		failure: function (result, request){
			callWritelogError(front.modules.sgi_module, '-- Error al modificar la incidencia', false);

			var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			var msgError = front.multilanguage.sgi.messages.windowText.msg_inc_edit_fail[front.language];
			createMsgWindow(title, msgError ,form.id, front.windowsType.error);
		}, 
		callback: function (){
			rootComponent.unmask();
			/*Si el usuario tiene permisos para confirmar incidencias, entendemos que es admin,
			 * y ademas el estado de la incidencia es abierta actualizamos el estado de la incidencia*/
			var status = form.down('component[itemId/=".field.incState"]').getValue();

			/**Comprobar el estado en la BBDD en lugar de con el record*/
			if( isSgiAdmin() && (status == sgi.states.open) ){				
				//actualizamos el estado de la incidencia a tramitada directamente
				updateIncState(form.getItemToLoadId(), sgi.states.checked);
			}	
		}
	});
}


/*********************/
/***GESTION BLOQUEO***/
/*********************/
/**
 * Funcion para desbloquear una incidencia bloqueada por un usuario
 */
function releaseLockUser(form, incPkId){
	Ext.Ajax.request({
		url : '/SGIControlModule/ReleaseLockIncEditUser',
		method : 'POST',
		params : {
			inc_pk_id: incPkId,
			connected_user: front.globalVariables.userName				
		},success: function(result,request){     			

			var json = doJSON(result.responseText);
			if(json.success)
			{
				callWritelogInfo(front.modules.sgi_module, '-- EditingUser de la incidencia liberado correctamente', false);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al liberar la incidencia', false);
			}
		},
		failure: function (result, request){
			callWritelogError(front.modules.sgi_module, '-- Error al liberar la incidencia', false);
		}
	});
}

/**
 * Funcion para comprobar si una incidencia esta bloqueada por un usuario.
 * Si esta bloqueada, se mostrara un mensaje, si no, se bloqueara por el usuario actual y
 * se lanzar� la funcion pasada como parametro.
 * @param callbackFunc -> funcion ya parametrizada a ejecutar en el caso de que no haya ningun usuario bloqueando la incidencia.
 * si recibimos un null, es que no necesitamos ejecutar una funcion en el callback.
 * 
 * Para m�s info ver el siguient enlace:
 * http://stackoverflow.com/questions/13286233/pass-a-javascript-function-as-parameter
 */
function checkEditingUser(form, incPkId, callbackFunc){
	form.mask('cargando, por favor espere');
	
	Ext.Ajax.request({
		url : '/SGIControlModule/LockIncEditingUser',
		method : 'POST',
		params : {
			inc_pk_id: incPkId,
			connected_user: front.globalVariables.userName				
		},success: function(result,request){     			

			var json = doJSON(result.responseText);
			if(json.success)
			{
				var lock_user = getParametro(json.parametros, 'edit_user_name').valor;
				//Si el valor es la cadena true, la variable editable tendra ese valor, sino, sera false
				var editable = (getParametro(json.parametros, 'editable').valor == 'true');

				if(editable){
					//Funcion de callback a ejecutar si no hay ningun usuario ya realizando modificaciones sobre la incidencia
					if(callbackFunc != null){
						callbackFunc();
					}
				}else{
					callWritelogInfo(front.modules.sgi_module, '--la incidencia esta siendo modificada por el usuario ' + lock_user, false);
				}
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al bloquear la incidencia', false);
			}
		},
		failure: function (result, request){
			callWritelogError(front.modules.sgi_module, '-- Error al bloquear la incidencia', false);
		},
		callback: function(){
			form.unmask();
		}
	});
}



/************************/
/*******ADJUNTOS*********/
/************************/

/**
 * Funcion para a�adir un registro al grid de adjuntos.
 */
function addAttachToGrid(grid, beanAttach){
	//Store del grid de adjuntos.
	var attachStore = grid.store;
	var record = Ext.create('front.sgi.attachGrid.records',{
		ATTACH_PK_ID: beanAttach.ATTACH_PK_ID,
		ATTACH_FILE_NAME: beanAttach.ATTACH_FILE_NAME,
		ATTACH_PATH: beanAttach.ATTACH_PATH,
		ATTACH_TYPE_ID: beanAttach.ATTACH_TYPE_ID,
		ATTACH_EXTENSION: beanAttach.ATTACH_FILE_NAME.split('.').pop(),
		ATTACH_ERROR: false
	});
	record.commit();
	//Anadimos el registro en la ultima posicion.
	attachStore.insert(attachStore.length+1, record);
	//Recargamos el grid.
	grid.updateLayout();
}

/**
 * Funcion para dejar el adjunto a�adido a la incidencia en la ruta correspondiente.
 * Esta funcion solo la utilizaremos para el modo creacion del formulario
 */
function updloadAttachmentToGrid(form, gridAttach){
	//Rcuperamos el formulario general de incidencia.
	var sgiForm = form.up('component[itemId="sgi.form.inc"]');

	form.submit({
		waitMsg: 'Subiendo fichero...',
		url: '/SGIControlModule/UploadAttachment',
		success: function(form, action) {
			var json = action.result;
			if(json.success)
			{
				var attach = getParametro(json.parametros, 'bean').valor;
				var beanAttach = Ext.JSON.decode(attach);
				//A�adimos el registro al grid de adjuntos de la incidencia.
				addAttachToGrid(gridAttach, beanAttach);

				if(sgiForm.getFormMode() === 'edit'){
					callWritelogInfo(front.modules.sgi_module, '-- Como el formulario esta en modo edicion al a�adir un adjunto, '+ 
							' lo moveremos directamente a la carpeta correspondiente ' +incPkId, false);
					var incPkId = sgiForm.down('component[itemId=".field.incPkId"]').getValue();

					//A�adimos el adjunto a la carpeta y la icnidencia que corresponde 
					Ext.Ajax.request({
						url : '/SGIControlModule/MoveUpdateIncAttachment',
						params: {
							inc_pk_id: incPkId,
							user_code: front.globalVariables.userName,
							user_group:	front.globalVariables.codGrupo,
							attach_pk_id: beanAttach.ATTACH_PK_ID,
							attach_type_id: beanAttach.ATTACH_TYPE_ID
						},
						method: 'POST',
						success: function (result,request){
							var json = doJSON(result.responseText);
							if (json.success){
								loadIncAttachGrid(sgiForm,  incPkId);
								//Insertamos el registro de auditoria
								callAuditSgi(incPkId, front.audit.actions.sgiModule.addAttach);

								callWritelogInfo(front.modules.sgi_module, '-- Adjunto movido/actualizado correctamente para la incidencia: ' +incPkId, false);
							}else{
								callWritelogError(front.modules.sgi_module, '-- Error al mover/actualizar el adjunto de la incidencia: ' +incPkId, false);
								
								var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
								var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
								createMsgWindow(title, msgError ,sgiForm.id, front.windowsType.error);
							}
						},
						failure: function (){
							callWritelogError(front.modules.sgi_module, '-- Error al mover/actualizar el adjunto de la incidencia: ' +incPkId, false);
							
							var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
							var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
							createMsgWindow(title, msgError ,sgiForm.id, front.windowsType.error);
						}
					});

				}

			}else{
				var msg = getParametro(json.parametros, 'msg').valor;
				var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
				if(msg!=null && msg != ''){
					msgError = msg;
				}
				callWritelogError(front.modules.sgi_module, '-- Error al subir el adjunto de la incidencia: '+ msg , false);

				var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
				//var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
				createMsgWindow(title, msgError ,sgiForm.id, front.windowsType.error);
			}
		},
		failure: function (form, action){
			//callWritelogError(front.modules.sgi_module, '-- Error al subir el adjunto de la incidencia.', false);
			var json = action.result;
			var msg = getParametro(json.parametros, 'msg').valor;
			var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
			if(msg!=null && msg != ''){
				msgError = msg;
			}
			callWritelogError(front.modules.sgi_module, '-- Error al subir el adjunto de la incidencia: '+ msg , false);

			var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			//var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
			createMsgWindow(title, msgError ,sgiForm.id, front.windowsType.error);
		}
	});
}

/**
 * Funcionpara a�adir adjuntos a la incidencia para el rechazo y cierre de peticiones.
 * @param form
 */
function updloadAttachment(form, hiddenField, fileField){

	//form -> formulario general de la incidencia
	form.submit({
		waitMsg: 'Subiendo fichero...',
		url: '/SGIControlModule/UploadAttachment',
		success: function(f, action) {
			var json = action.result;
			if(json.success)
			{
				var attach = getParametro(json.parametros, 'bean').valor;
				var beanAttach = Ext.JSON.decode(attach);
				//asignamos el valor al campo oculto para al realizar la accion modificar los datos del adjunto.
				hiddenField.setValue(beanAttach.ATTACH_PK_ID);
				callWritelogError(front.modules.sgi_module, '-- Se ha subido correctamente el adjunto con id: '+ attach , false);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Se ha producido un error al mover los adjuntos de la incidencia ', false);
			}
		},
		failure: function (f, action){
			if(typeof action.result != 'undefined' && action.result!=null){
				var json = action.result;				
				var msg = getParametro(json.parametros, 'msg').valor;
				var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
				if(msg!=null && msg != ''){
					msgError = msg;
				}
				callWritelogError(front.modules.sgi_module, '-- Error al subir el adjunto de la incidencia: '+ msg , false);
				var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
				//var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_upload_fail[front.language];
				createMsgWindow(title, msgError ,form.id, front.windowsType.error);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Se ha producido un error al subir los adjuntos de la incidencia (Servlet o timeout error)', false);	
			}
			//Seteamos el campo del adjunto a vacio
			fileField.setRawValue("");
			fileField.setValue("");
			/*Ext.form.field.File.superclass.setValue.call(fld, "");
			Ext.form.field.File.superclass.setRawValue.call(fld, "");*/
		}
	});
}

/**
 * Funcion para actualizar los adjuntos en BBDD a�adiendo el id de la incidencia que les corresponde.
 */
//De momento no se utiliza
//function updateAttachments(){
//
//}

/**
 * Funcion para mover los adjuntos a la la ruta definitiva tras crearse la incidencia.
 */
function moveAttachments(form, incId, attachGrid, index, totalRecords, flagFailure /**/, callbackFunc){

	var record = attachGrid.getStore().getAt(index);

	Ext.Ajax.request({
		url : '/SGIControlModule/MoveUpdateIncAttachment',
		params: {
			inc_pk_id: incId,
			user_code: front.globalVariables.userName,
			user_group:	front.globalVariables.codGrupo,
			attach_pk_id: record.get('ATTACH_PK_ID'),
			attach_type_id: record.get('ATTACH_TYPE_ID')
		},
		method: 'POST',
		success: function (result,request){
			var json = doJSON(result.responseText);
			if (!json.success){
				callWritelogError(front.modules.sgi_module, '-- Se ha producido un error al mover los adjuntos de la incidencia ', false);
				flagFailure = true;
			}
		},
		failure: function (){
			callWritelogError(front.modules.sgi_module, '-- Se ha producido un error al mover los adjuntos de la incidencia (Servlet o timeout error)', false);
			flagFailure = true;
		},
		callback: function(result, request){
			index++;
			if (index < totalRecords){

				moveAttachments(form, incId, attachGrid, index, totalRecords, flagFailure /**/, callbackFunc);
			} else {
				//Si es true, se ha producido un error en algun adjunto.
				if(flagFailure){
					//Mostrar mensaje
					callWritelogInfo(front.modules.sgi_module, '-- Incidencia creada pero se han producido errores con los adjuntos: '+incId, false);
					
					var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
					var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_move_fail[front.language];
					createMsgWindow(title, msgError ,form.id, front.windowsType.error);
				}else{
					//Mostrar mensaje todo OK
					callWritelogInfo(front.modules.sgi_module, '-- Incidencia creada correctamente incluyendo los ficheros adjuntos -- id: '+incId, false);
					
					//var title = front.multilanguage.sgi.messages.windowText.title_info[front.language];
					//var msgInfo = front.multilanguage.sgi.messages.windowText.---[front.language];
					//createMsgWindow(title, msgInfo ,form.id, front.windowsType.info);
					
				}
				callbackFunc();
			}
		}
	});

}

/**
 * Funcion para borrar un adjunto de su ruta y de bbdd y posteriormente eliminarlo del grid.
 * @param grid
 * @param rowIndex
 */
function deleteAttachment(grid, rowIndex){

	var record = grid.getStore().getAt(rowIndex);
	var attachId = record.get('ATTACH_PK_ID');
	
	Ext.Ajax.request({
		url : '/SGIControlModule/DeleteAttachment',
		method : 'POST',
		params : {
			attach_pk_id: attachId
		},
		success: function(result,request){

			var json = doJSON(result.responseText);
			if(json.success)
			{
				callWritelogInfo(front.modules.sgi_module, '-- Se ha borrado correctamente el fichero: '+attachId, false);
				//Eliminamos el registro del grid
				removeAttachForms(grid, record);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Fallo en el borrado del fichero con id: '+attachId, false);
				
				var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
				var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_delete_fail[front.language];
				createMsgWindow(title, msgError ,mainForm.id, front.windowsType.error);
			}
		},failure: function(){
			var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_delete_fail[front.language];
			createMsgWindow(title, msgError ,mainForm.id, front.windowsType.error);
			
			callWritelogError(front.modules.sgi_module, '-- Fallo en el borrado del fichero (Servlet o timeout error) con id:'+attachId, false);
		}
	});
}

/**
 * Funcion para descargar un archivo adjunto de una incidencia desde el grid de adjuntos contenido en el formulario.
 * @param grid
 * @param rowIndex
 */
function downloadAttachment(attachPkId){

	try {
		Ext.destroy(Ext.get('sgi.download.attach'));
	}
	catch(e) {}
	//FIXME A�ADIR COMPROBACION ANTES DE DESCARGAR EL FICHERO
	Ext.DomHelper.append(document.body, {
		tag: 'iframe',
		id:'sgi.download.attach',
		frameBorder: 0,
		width: 0,
		height: 0,
		css: 'display:none;visibility:hidden;height:0px;',
		src: '/SGIControlModule/SgiDownloadAttachment?attach_pk_id='+attachPkId
	});
}

/**
 * Funcion para eliminar adjunto del grid de adjuntos cuando aun no se ha creado la incidencia.
 * @param incForm
 */
function removeAttachForms(grid,record){
	grid.store.remove(record);
	grid.updateLayout();
}




/************************/
/***GESTION DE ESTADOS***/
/************************/

/**
 * Funcion para rechazar una incidencia del sistema
 * @param incPkId
 */
sgi.rejectInc = function rejectInc(incPkId, rejectForm, form){

	var hiddenAttIdField = rejectForm.down('component[itemId/=".field.rejectAttachId"]');
	var commentField = rejectForm.down('component[itemId/=".field.rejectTextArea"]');
	var rootWindow = sgi.getFormParentWindow(form);
	
	Ext.Ajax.request({
		url : '/SGIControlModule/RejectInc',
		method : 'POST',
		params : {
			inc_pk_id: incPkId,
			user_code: front.globalVariables.userName,
			user_group:	front.globalVariables.codGrupo,
			INC_REJECT_COMMENTS: commentField.getValue(),
			INC_REJECT_ATTACH_ID: hiddenAttIdField.getValue()
		},
		success: function(result, request){
			var json = doJSON(result.responseText);
			if(json.success)
			{
				callWritelogInfo(front.modules.sgi_module, '-- Incidencia con id: '+incPkId+' rechazada correctamente. ', false);
				callAuditSgi(incPkId, front.audit.actions.sgiModule.rejectTicket);
				
				//Cerramos la ventana de rechazo
				rejectForm.up('window').close();
				
				var title = front.multilanguage.sgi.messages.windowText.title_info[front.language];
				var msgInfo = front.multilanguage.sgi.messages.windowText.msg_reject_inc_ok[front.language];
				createMsgWindowOnWindow(title, msgInfo ,form.id, front.windowsType.info, rootWindow.id);
				
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al rechazar la incidencia con id: '+incPkId , false);
				
				var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
				var msgError = front.multilanguage.sgi.messages.windowText.msg_reject_inc_fail[front.language];
				createMsgWindow(title, msgError ,rejectForm.id, front.windowsType.error);
			}
		},
		failure: function(result,request){
			callWritelogError(front.modules.sgi_module, '-- Error al rechazar la incidencia (Servlet o timeout error) ', false);
			
			var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			var msgError = front.multilanguage.sgi.messages.windowText.msg_reject_inc_fail[front.language];
			createMsgWindow(title, msgError ,rejectForm.id, front.windowsType.error);
		}
	});
};

/**
 * Funcion para cerrar una incidencia del sistema
 * @param incPkId
 */
sgi.closeInc = function closeInc(incPkId, closeForm, form){

	var hiddenAttIdField = closeForm.down('component[itemId/=".field.closeAttachId"]');
	var commentField = closeForm.down('component[itemId/=".field.closeTextArea"]');
	var rootWindow = sgi.getFormParentWindow(form);
	
	Ext.Ajax.request({
		url : '/SGIControlModule/CloseInc',
		method : 'POST',
		params : {
			inc_pk_id: incPkId,
			user_code: front.globalVariables.userName,
			user_group:	front.globalVariables.codGrupo,
			INC_CLOSE_COMMENTS: commentField.getValue(),
			INC_CLOSE_ATTACH_ID: hiddenAttIdField.getValue()
		},
		success: function(result, request){
			var json = doJSON(result.responseText);
			if(json.success)
			{
				callWritelogError(front.modules.sgi_module, '-- Incidencia con id: '+incPkId+' cerrada correctamente. ', false);
				callAuditSgi(incPkId, front.audit.actions.sgiModule.closeTicket);		
				
				//Cerramos la ventana de cierre de la incidencia
				closeForm.up('window').close();
				
				var title = front.multilanguage.sgi.messages.windowText.title_info[front.language];
				var msgInfo = front.multilanguage.sgi.messages.windowText.msg_close_inc_ok[front.language];
				createMsgWindowOnWindow(title, msgInfo ,form.id, front.windowsType.info, rootWindow.id);
				
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al cerrar la incidencia con id:'+incPkId, false);
				
				var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
				var msgError = front.multilanguage.sgi.messages.windowText.msg_close_inc_fail[front.language];
				createMsgWindow(title, msgError ,closeForm.id, front.windowsType.error);
			}
		},
		failure: function(result,request){
			callWritelogError(front.modules.sgi_module, '-- Error al cerrar la incidencia (Servlet o timeout error) ', false);
			
			var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			var msgError = front.multilanguage.sgi.messages.windowText.msg_close_inc_fail[front.language];
			createMsgWindow(title, msgError ,closeForm.id, front.windowsType.error);
		}
	});
};


/**
 * Funcion para cambiar el estado de una incidencia a procesada.
 * @param incPkId
 */
sgi.processInc = function processInc(incPkId, form){
	
	var rootWindow = sgi.getFormParentWindow(form);
	
	/** Es posible que el dia de ma�ana pidan mas datos a la hora de confirmar una incidencia, por lo que se deja
	 * solamente la llamada al update a la espera de requerimientos.*/
	Ext.Ajax.request({
		url : '/SGIControlModule/UpdateIncState',
		method : 'POST',
		params : {
			inc_pk_id: incPkId,
			new_state_id: sgi.states.confirmed
		},
		success: function(result, request){
			var json = doJSON(result.responseText);
			if(json.success)
			{
				callWritelogInfo(front.modules.sgi_module, '-- Incidencia confirmada correctamente. ', false);
				callAuditSgi(incPkId, front.audit.actions.sgiModule.confirmTicket);
				
				var title = front.multilanguage.sgi.messages.windowText.title_info[front.language];
				var msgInfo = front.multilanguage.sgi.messages.windowText.msg_confirm_inc_ok[front.language];
				createMsgWindowOnWindow(title, msgInfo ,form.id, front.windowsType.info, rootWindow.id);
				
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al confirmar la incidencia. ', false);
				
				var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
				var msgError = front.multilanguage.sgi.messages.windowText.msg_confirm_inc_fail[front.language];
				createMsgWindow(title, msgError ,form.id, front.windowsType.error);
			}
		},
		failure: function(result,request){
			callWritelogError(front.modules.sgi_module, '-- Error al confirmar la incidencia (Servlet o timeout error) ', false);
			
			var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			var msgError = front.multilanguage.sgi.messages.windowText.msg_confirm_inc_fail[front.language];
			createMsgWindow(title, msgError ,form.id, front.windowsType.error);
		}
	});
};



/**
 * Funcion para actualizar estados de la incidencia necesaria para el funcionamiento de la aplicacion.
 * @param incPkId
 * @param newStateId
 */
function updateIncState(incPkId, newStateId){
	Ext.Ajax.request({
		url : '/SGIControlModule/UpdateIncState',
		method : 'POST',
		params : {
			inc_pk_id: incPkId,
			new_state_id: newStateId	
		},
		success: function(result, request){
			var json = doJSON(result.responseText);
			if(json.success)
			{
				callWritelogInfo(front.modules.sgi_module, '-- Cambio de estado de la incidencia realizado correctamente ', false);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al cambiar el estado de la incidencia ', false);
			}
		},
		failure: function(result,request){
			callWritelogError(front.modules.sgi_module, '-- Error al cambiar el estado de la incidencia (Servlet o timeout error) ', false);
		}
	});
}

/**
 * Funcion para actualizar una incidencia a vista por administrador en el caso de que un usuario con ciertos permisos
 * abra la ventana de visualizacion.
 */
sgi.updateOpenByAdmin = function updateOpenByAdmin(form){
	updateIncState(form.getItemToLoadId(), sgi.states.checked);
};


/************************/
/*****CONFIGURACION******/
/************************/
/**
 * Funcion para devolver la ventana que contiene en formulario en caso de que exista
 */
sgi.getFormParentWindow = function getFormParentWindow(form){
	
	if (typeof form.up('window') != 'undefined' && form.up('window')!= null){
		return form.up('window');
	}
};

function unlockUpdate(incForm){
	incForm.down('component[itemId/=".field.incState"]').setValue(1);
	incForm.setFormMode(front.globalVariables.formModeEdit);
}
/**
 * Funcion para procesar el formulario cuando el modo es vista
 * @param form
 */
sgi.processFormView = function processFormView(form){
	front.makeFormEditable(form, false);

	form.down('component[itemId/="field.date"]').setHidden(false);
	form.down('component[itemId/="field.hour"]').setHidden(false);

	//Deshabilitamos el boton del grid de para a�adir y eliminar adjuntos
	form.down('component[itemId/="add.file.button"]').disable();
	form.down('component[itemId/="sgi.form.inc.delete.file.button"]').setDisabled(true);
	form.down('component[itemId/="sgi.form.inc.delete.file.button"]').setHidden(true);

	//Reconfiguramos el formulario en funcion del estado de la incidencia
	configFormByIncStatus(form);

};

/**
 * Funcion para procesar el formulario cuando el modo es creacion
 * @param form
 */
sgi.processFormCreation = function processFormCreation(form){

	form.down('component[itemId/=".field.incState"]').setHidden(true);
	if(form.getIncTypeParam()!=0 /* && form.getItemToLoadId()!=0*/){
		/*Al heredar los datos de un item (peticion, etc...) deshabilitaremos el formulario y posteriormente habilitaremos
		 * unicamente los campos que puedan ser modificados.*/
		front.makeFormEditable(form, false);
		enableFieldsSgiForm(form);
		
		//El usuario podra seleccionar el Codigo de Grupo.
		var userGroupField = form.down('component[itemId/=".field.codGrupo"]');
		userGroupField.setReadOnly(false);
		userGroupField.setEditable(true);

	}else{
		//En este caso estaremos creando una incidencia nueva desde 0, sin heredar datos de ningun item.
		front.makeFormEditable(form, true);
		/*Los campos codGrupo y userCode deber�n deshabilitarse ya que se cargan automaticamente con los datos del usuario 
		 * conectado al crear una incidencia.*/
		var userGroupField = form.down('component[itemId/=".field.codGrupo"]');
		var userCodeField = form.down('component[itemId/=".field.codUser"]');
		
		userGroupField.setReadOnly(false);
		userGroupField.setEditable(true);
		userCodeField.setReadOnly(false);
		userCodeField.setEditable(true);
	}

};

/**
 * Funcion para procesar el formulario cuando el modo es edicion
 * @param form
 */
sgi.processFormEdit = function processFormEdit(form){
	//Deshabilitamos todos los campos
	front.makeFormEditable(form, false);
	//Habilitamos unicamente aquellos campos que vayan a poder ser editados
	enableFieldsSgiForm(form);
	//Reconfiguramos el formulario en funcion del estado de la incidencia
	configFormByIncStatus(form);
};


function enableFieldsSgiForm(form){
	var fieldPhone = form.down('component[itemId/="field.contactPhone"]');
	var fieldMail = form.down('component[itemId/="field.contactMail"]');
	var fieldSummary = form.down('component[itemId/="field.summaryTextArea"]');
	var fieldComments = form.down('component[itemId/="field.commentTextArea"]');

	var addFileButton = form.down('component[itemId/="add.file.button"]');
	var gridDeleteButton = form.down('component[itemId/="sgi.form.inc.delete.file.button"]');
	
	gridDeleteButton.enable();
	gridDeleteButton.setHidden(false);
	addFileButton.enable();

	fieldPhone.setReadOnly(false);
	fieldPhone.setEditable(true);
	fieldMail.setReadOnly(false);
	fieldMail.setEditable(true);
	fieldSummary.setReadOnly(false);
	fieldSummary.setEditable(true);
	fieldComments.setReadOnly(false);
	fieldComments.setEditable(true);
}

/**
 * Funcion para configurar funcionalidad del formulario dependiendo del estado en que se encuentre la incidencia
 * y los permisos del usuario conectado.
 * @param form
 */
function configFormByIncStatus(form){

	var incState = form.down('component[itemId/=".field.incState"]').getValue();
	var editButton = form.down('component[itemId/="button.edit"]');
	var confirmEditButton = form.down('component[itemId/=".confirm.edit"]');
	var processButton = form.down('component[itemId/="button.process"]');
	var rejectButton = form.down('component[itemId/="button.reject"]');
	var closeButton = form.down('component[itemId/="button.close"]');
	var createButton = form.down('component[itemId/="button.create"]');

	var rejectDataFieldSet = form.down('component[itemId/=".fieldset.incReject"]');
	var closeDataFieldSet = form.down('component[itemId/=".fieldset.incClose"]');
	/*Habilitamos los botones y los fieldSet de visualizacion de los datos de rechazo y cierre de editar en funcion de los permisos 
	 * definidos del usuario conectado y el estado de la incidencia*/
	createButton.setHidden(true);
	switch(incState){
	case sgi.states.editing:
		confirmEditButton.setHidden(false);
		editButton.setHidden(true);
		break;
	case sgi.states.open:
		editButton.setHidden(!ad.actionVariables.ADActionEditIncidenciaSGI);
		processButton.setHidden(!ad.actionVariables.ADActionTramitarIncidenciaSGI);
		rejectButton.setHidden(!ad.actionVariables.ADActionRechazarIncidenciaSGI);
		break;
	case sgi.states.confirmed:
		closeButton.setHidden(!ad.actionVariables.ADActionCerrarIncidenciaSGI);
		break;
	case sgi.states.rejected:
		editButton.setHidden(!ad.actionVariables.ADActionEditIncidenciaSGI);
		rejectDataFieldSet.setHidden(false);
		break;
	case sgi.states.closed:
		/*Mostramos los datos del cierre de la incidencia.*/
		closeDataFieldSet.setHidden(false);

		/*Ocultamos todos los botones.*/
		editButton.setHidden(true);
		processButton.setHidden(true);
		rejectButton.setHidden(true);
		closeButton.setHidden(true);
		createButton.setHidden(true);
		break;
	case sgi.states.checked:
		processButton.setHidden(!ad.actionVariables.ADActionTramitarIncidenciaSGI);
		rejectButton.setHidden(!ad.actionVariables.ADActionRechazarIncidenciaSGI);
		editButton.setHidden(!isSgiAdmin());
		break;
	}

}

/**
 * Metodo para reconfigurar
 * @param form
 */
function sgiResetForm(form){
	
	form.reset(true);
	var fieldSet = form.down('component[itemId/="fieldset.incData"]');
	var dataFields = form.down('component[itemId/="panel.inc_type"]');
	//Eliminamos el panel de datos
	if(dataFields != null && typeof dataFields != 'undefined'){
		fieldSet.remove(dataFields, true);
		fieldSet.updateLayout();
	}

	//Eliminamos los valores del combo
	var comboTypes = form.down('component[itemId/="field.incType"]');
	comboTypes.reset();
	//Resetamos el grid de adjuntos.
	var gridAttach = form.down('component[itemId/="sgi.form.inc.grid.data.attachment"]');
	gridAttach.store.removeAll();
}




/************************/
/*****CARGA DE DATOS*****/
/************************/
/**
 * Funcion para realizar la carga inicial de los combos del formulario tras la carga de los datos recuperados del item correspondiente.
 */
function initialComboLoad(form, rowData, incType){

	/*Solo cargaremos los datos de los combos para los tipos de incidencia que corresponda.*/
	if(incType==sgi.incTypes.inc_ilc || incType==sgi.incTypes.inc_cd){

		var comboCourts = form.down('component[itemId/="field.court"]');	
		var comboProcedureTypes = form.down('component[itemId/="field.procTypes"]');
		var comboCsps = form.down('component[itemId/="field.csp"]');
		var comboLeas = form.down('component[itemId/="field.system"]');

		comboCourts.store.load({
			params: {
				'court_id': rowData.get('INC_COURT_ID')
			},
			/* Tras realizar la carga asignamos el valor para segurarnos 
        	de que el store tiene los valores necesarios */
			callback: function(){
				comboCourts.setValue(rowData.get('INC_COURT_ID'));
			}
		});

		comboCsps.store.load({
			params: {
				'csp_id': rowData.get('INC_CSP_ID')
			},
			/* Tras realizar la carga asignamos el valor para segurarnos 
        	de que el store tiene los valores necesarios */
			callback: function(){
				comboCsps.setValue(rowData.get('INC_CSP_ID'));
			}
		});

		comboLeas.store.load({
			params: {
				'lea_id': rowData.get('INC_LEA_ID')
			},
			/* Tras realizar la carga asignamos el valor para segurarnos 
        	de que el store tiene los valores necesarios */
			callback: function(){
				comboLeas.setValue(rowData.get('INC_LEA_ID'));
			}
		});

		comboProcedureTypes.store.load({
			params: {
				'proc_type_id': rowData.get('INC_PROCEDURE_TYPE')
			},
			/* Tras realizar la carga asignamos el valor para segurarnos 
        	de que el store tiene los valores necesarios */
			callback: function(){
				comboProcedureTypes.setValue(rowData.get('INC_PROCEDURE_TYPE'));
			}
		});

	}
	//Cargamos el combo del codigo de grupo
	var comboGrupo = form.down('component[itemId/="field.codGrupo"]');
	comboGrupo.getStore().load({
		params:{
			'userName': front.globalVariables.userName,
			'codGrupo': rowData.get('CREATION_COD_GRUPO')
		},
		callback : function(records, options, success) {
			comboGrupo.setValue(rowData.get('CREATION_COD_GRUPO'));
		}
	});
}

/*****************CARGA DEL FORMULARIO DE INCIDENCIA DESDE ALGUN MODULO************************/
sgi.loadDataFromModule = function loadDataFromModule(form){

	Ext.Ajax.request({
		url : '/FrontDAPI/LoadDwmsDataFromItem',
		method : 'POST',
		params : {
			inc_type_id: form.getIncTypeParam(),
			item_id: form.getItemToLoadId()
		},
		success: function(result, request){
			var json = doJSON(result.responseText);
			if(json.success)
			{
				var bean = getParametro(json.parametros, 'json_bean').valor;
				/**Creamos un record a partir de los datos del json de la response*/
				var data = Ext.JSON.decode(bean);
				/**Creamos un objeto datamodel a partir del record*/
				var row = Ext.create('front.itemData', data);
				form.loadRecord(row);
				/**Procesamos la edici�n de los campos del formulario.*/
				initialComboLoad(form, row, form.getIncTypeParam());
				sgi.processFormCreation(form);
				
				callWritelogInfo(front.modules.sgi_module, '-- Se han cargado datos de la incidencia correctamente desde una peticion relacionada. ', false);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al cargar los datos iniciales de la incidencia desde una peticion relacionada. ', false);
			}
		},
		failure: function(result,request){
			callWritelogInfo(front.modules.sgi_module, '-- Error al cargar los datos iniciales de la incidencia desde una peticion relacionada. (Servlet o timeout error) ', false);
		}
	});

};

/***********************CARGA DE LOS CAMPOS TIPO FILEFIELD DEL FORMULARIO***************************/
/**
 * Funcion para cargar los datos de los campos de rechazo y cierre de la peticion en los campos del formulario
 */
sgi.loadFileFields = function loadFileFields(form, data){

	var rejectFileField = form.down('component[itemId/=".field.rejectFile"]');
	var closeFileField = form.down('component[itemId/=".field.closeFile"]');
	var downloadRejectButton = form.down('component[itemId/=".button.download.rejectAttach"]');
	var downloadCloseButton = form.down('component[itemId/=".button.download.closeAttach"]');

	if(data.get('INC_REJECT_FILE')!= null && data.get('INC_REJECT_FILE')!= ''){
		rejectFileField.setRawValue(data.get('INC_REJECT_FILE'));
		downloadRejectButton.enable();
	}
	rejectFileField.button.disable();
		
	
	if(data.get('INC_CLOSE_FILE')!= null && data.get('INC_CLOSE_FILE')!= ''){
		closeFileField.setRawValue(data.get('INC_CLOSE_FILE'));
		downloadCloseButton.enable();
	}
	closeFileField.button.disable();
};


/************CARGA DEL FORMULARIO DE INCIDENCIA DESDE SGI*****************/
/**
 * Funcion para cargar el grid de adjuntos de una incidencia.
 */
function loadIncAttachGrid(sgiForm, incPkId){

	/**Cargamos el grid de adjuntos de la incidencia*/
	sgiForm.down('grid').store.load(
			{params: {
				'inc_pk_id': incPkId
			}}
	);
}

/**
 * Funcion para cargar los datos de la incidencia de la BBDD
 */
sgi.loadDataFromInc = function loadDataFromInc(form){

	Ext.Ajax.request({
		url : '/SGIControlModule/LoadIncData',
		method : 'POST',
		params : {
			inc_pk_id: form.getItemToLoadId(),
			inc_type_id: form.getIncTypeParam()
		},
		success: function(result, request){
			var json = doJSON(result.responseText);
			if(json.success)
			{
				var bean = getParametro(json.parametros, 'json_bean').valor;
				var data = Ext.JSON.decode(bean);
				/**Creamos un nuevo record a partir del bean obtenido de la response de la llamada servlet*/
				var row = Ext.create('sgi.incData', data);
				form.loadRecord(row);

				//Cargamos los adjuntos del grid de la incidencia
				loadIncAttachGrid(form,  row.get('INC_PK_ID'));
				//Cargamos los datos de los formularios de incidencia rechazada/cerrada
				sgi.loadFileFields(form, row);

				//Procesamos la edici�n de los campos del formulario.
				initialComboLoad(form, row, form.getIncTypeParam());
				sgi.processFormView(form);
				callWritelogInfo(front.modules.sgi_module, '-- Se han cargado datos de la incidencia correctamente. ', false);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al cargar los datos de la incidencia', false);
			}
		},
		failure: function(result,request){
			callWritelogError(front.modules.sgi_module, '-- Error al cargar los datos de la incidencia (servletError)', false);
		},
		callback: function(){
			/*Si el usuario tiene permisos para confirmar incidencias, entendemos que es admin,
			 * y ademas el estado de la incidencia es abierta actualizamos el estado de la incidencia*/
			var status = form.down('component[itemId/=".field.incState"]').getValue();
			if( isSgiAdmin() && (status == sgi.states.open) ){
				//actualizamos el estado de la incidencia a tramitada directamente
				sgi.updateOpenByAdmin(form);
			}
		}
	});

};

/**
 * Funcion para inicializar el formulario de incidencia con los datos correspodientes
 * @param form
 */
function initializeForm(form){

	//Inicializamos el combo de tipo de incidencia y cargamos el formulario correspondiente.
	if(form.getIncTypeParam()!=0){
		var comboTypes = form.down('component[itemId/="field.incType"]');
		loadFieldsByIncType(form, form.getIncTypeParam());
		comboTypes.setValue(form.getIncTypeParam());
	}

	/**Si no precargarmos ningun parametro, estaremos en el modo de creacion de incidencias
	 * por defecto, por lo que no es necesario reconfigurar el formulario.*/
	if(form.getFormMode() === 'create' && form.getIncTypeParam()!=0){
		//Cargar datos inciales a partir de los datos de la peticion de un modulo
		sgi.loadDataFromModule(form);
	}
	else if(form.getFormMode() === 'view'){
		//Cargar los datos de la incidencia
		sgi.loadDataFromInc(form);
	}
}

sgi.processFormMode = function processFormMode(form){
	if(form.getFormMode() === 'create'){
		sgi.processFormCreation(form);
	}else if(form.getFormMode() === 'edit'){
		sgi.processFormEdit(form);
	}else if(form.getFormMode() === 'view'){
		sgi.processFormView(form);
	}
};
