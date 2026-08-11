/**
 * Clase para implementar las promesas que usaremos como core de las funcionalidades del modulo de conservaci�n de datos.
 */

/**
 * Funcion para comprobar si un mandamiento esta libre de peticiones de CD e ILC
 * @returns
 */
function getWarrantRequests(warrantPkId){
	
	var numRequests = 0;
	
	return new Promise (function (resolve, reject){
		Ext.Ajax.request({
			url : '/WarrantManagementModule/GetWarrantReq',
			method: 'POST',
			timeout: 90000,
			params:{
				warrant_Id: warrantPkId
			},
			success: function (result,request)
			{
				var json = doJSON(result.responseText);
				if(json.success)
				{					
					numRequests = getParametro(json.parametros, "numRequest").valor;
					callWritelogInfo(front.modules.cd_module, 'Recuperadas el numero de peticione del mandamiento.', false);
					resolve(numRequests);
				}
				else
				{
					//Resolvemos la promesa con failure, para que la ejecuci�n no continue
					reject(numRequests);
				}
			},
			failure: function (result,request)
			{
				callWritelogError(front.modules.cd_module, 'ERROR en la llamada al Servlet GetWarrantReq', false);
				//Resolvemos la promesa con failure, para que la ejecuci�n no continue
				reject(numRequests);
			}
		})
	})	
}

/**
 * Funcion para borrar un mandamiento usando promesas 
 * @param warrantPkId
 * @returns
 */
function deleteWarrantPromise(warrantPkId){

	return new Promise (function (resolve, reject){
		Ext.Ajax.request({
			url : '/WarrantManagementModule/DeleteWarrant',
			method: 'POST',
			timeout: 90000,
			params:{
				warrant_Id: warrantPkId
			},
			success: function (result,request)
			{

				var json = doJSON(result.responseText);
				if(json.success)
				{					
					callWritelogInfo(front.modules.cd_module, 'El borrado logico del mandamiento se ha realizado correctamente.', false);
					resolve();
				}
				else
				{
					//Resolvemos la promesa con failure, para que la ejecuci�n no continue
					reject();
				}
			},
			failure: function (result,request)
			{
				callWritelogError(front.modules.cd_module, 'ERROR en la llamada al Servlet DeleteWarrant', false);
				//Resolvemos la promesa con failure, para que la ejecuci�n no continue
				reject();
			}
		})
	})
}	

/**
 * Funcion para borrar una petici�n usando promesas 
 * @param hiAReqNumber
 * @returns
 */
function deleteRequestByReqNumber(hiAReqNumber){

	return new Promise(function (resolve, reject){
			/*Mostramos una ventana de aviso para que el usuario confirme si desea borrar la peticion*/
			Ext.Msg.show({
				title:'Confirmaci&oacute;n',
				message: '&iquest; Est&aacute; seguro que desea eliminar la petici&oacute;n seleccionada ?',
				buttons: Ext.Msg.YESNO,
				icon: Ext.Msg.WARNING,
				closable: false,
				closeAction: 'destroy',
				draggable: false,
				constrain: true,
				//renderTo: me.id,
				fn: function(button) {
					if (button === 'yes') {
						var ventanaGuardado = Ext.MessageBox.wait('Procesando ...');

						Ext.Ajax.request({
							url : 'DeleteSentRequest',
							method: 'POST',
							timeout: 90000,
							params:{
								request_number: hiAReqNumber
							},
							success: function (result,request)
							{
								
								var json = doJSON(result.responseText);
								if(json.success)
								{					

									/*Auditamos la accion de eliminar peticion*/    
//									Ext.Ajax.request({
//										url : '/DpControlModule/GetServerTime',
//										method: 'POST',
//										success: function (result,request){
//											var json = doJSON(result.responseText);
//											if (json.success){
												front.AuditDataRetention(front.audit.actions.CDmodule.deleteReq, front.globalVariables.connectedUserName, hiAReqNumber, front.globalVariables.codGrupo);
//											}
//										}
//									});
									callWritelogInfo(front.modules.cd_module, 'La peticion se ha eliminado correctamente.', false);
									ventanaGuardado.close();
									resolve();
								}
								else
								{
									//Resolvemos la promesa con failure, para que la ejecuci�n no continue
									ventanaGuardado.close();
									callWritelogError(front.modules.cd_module, 'ERROR al realizar el borrado l�gico de la petici�n', false);
									reject();
								}
							},
							failure: function (result,request)
							{
								ventanaGuardado.close();
								callWritelogError(front.modules.cd_module, 'ERROR en la llamada al Servlet DeleteRequest', false);
								//Resolvemos la promesa con failure, para que la ejecuci�n no continue
								reject();
							}
						});	
					}
				}
			}
			);
//		}else{
//			reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
//
//			var title = 'ALERTA';
//			var msgInfo=  'No se puede eliminar la petici&oacute;n. El mandamiento judicial de la petici&oacute;n esta siendo modificado por el usuario: ' +editingUserName.valor;
//			var windInfo = createWindowInfo(title, msgInfo ,  'rdhiGridId'+rdhi.globalVariables.formOrGrid, front.globalVariables.WARNING);
//			windInfo.show();
//		}
	});


}




/**
 * Funcion para recuperar el editing user de un mandamiento usando promesas
 * @param warrantPkId
 * @returns
 */
function getEditingUserWarrant(warrantPkId){
	
	return new Promise(function(resolve, reject){
		
			Ext.Ajax.request({
				url : "/RdhiControlModule/GetWarrantEditingUser",
				method: 'POST',
				params: {
					warrant_pk_id: warrantPkId,
					userName: front.globalVariables.userName
				},
				success: function(response){			
					var json = doJSON(response.responseText);			
					if(json.success){
						editUserObj = getParametro(json.parametros, "editingUserName");
						resolve(editUserObj.valor);
					}else{
						resolve("");
					}
				},
				failure: function (response){
					callWritelogError(front.modules.cd_module, 'ERROR al comprobar el estado de las peticiones del mandamiento.', false);
					//Resolvemos la promesa con failure, para que la ejecuci�n no continue					
					reject("Error al comprobar edici�n por otro usuario");
				}
			});
//		}else{
//			reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
//
//			var title = 'ALERTA';
//			var msgInfo=  'No se puede eliminar la petici&oacute;n. Est&aacute; siendo modificada por el usuario: ' +editingUserName.valor;
//			var windInfo = createWindowInfo(title, msgInfo ,  'rdhiGridId'+rdhi.globalVariables.formOrGrid, front.globalVariables.WARNING);
//			windInfo.show();
//		}
	});
}

/**
 * Funcion para recuperar el editing user de una petici�n usando promesas
 * @param hiaReqNumber
 * @returns
 */
function getEditingUserReq(hiaReqNumber){

	return new Promise (function(resolve, reject){
		/*Comprobamos si hay algun usuario editando la peticion actualmente para indicarlo por pantalla*/
		Ext.Ajax.request({
			url : "GetRequestEditingUser",
			method: 'POST',
			params: {
				request_number: hiaReqNumber
			},
			success: function(result,request){
				var json = doJSON(result.responseText);
				if(json.success)
				{
					editUserObj = getParametro(json.parametros, "editingUserName");
					//Resolvemos la promesa y devolvemos el nombre de usuario
					resolve(editUserObj.valor);
				}
				else{
					//Resolvemos con usuario vacioya que succes false implica que no se ha encontrado usuario				
					resolve("");
				}									
			},
			failure: function (result,request){
				
				callWritelogError(front.modules.cd_module, 'ERROR al actualizar el estado RDHI de la peticion al cambiar el usuario propietario.', false);
				//Resolvemos la promesa con failure, para que la ejecuci�n no continue
				reject("Error al comprobar edici�n por otro usuario");
			}
		});
	});
	
}

/**
 * Funcion para obtener el estado de una petici�n de BBDD
 * @param sentReqPkId
 * @returns
 */
function getHiAReqStateDB(sentReqPkId){

	var rdhiState = 0;
	return new Promise(function(resolve, reject){
		//Comprobamos el sistema de monitorizacion real en BBDD.
		Ext.Ajax.request({
			url: "/FrontDAPI/LoadRdhiState",
			//Pasamos como parametro el PkId del mandamiento seleccionado
			method: 'POST',
			params: {
				sentRequestId: sentReqPkId
			},
			success: function (result)
			{
				rdhiState = result.responseText;
				if(rdhiState == rdhi.globalVariables.hiStateBorrador ||
						rdhiState == rdhi.globalVariables.hiStateEditando ||
						rdhiState == rdhi.globalVariables.hiStateRechazado ||
						rdhiState == rdhi.globalVariables.hiStatePteValidar||
						(rdhiState == rdhi.globalVariables.hiStateVistoAdmin && ad.actionVariables.MJConfirmarPetCd) ){
					
					resolve(rdhiState);

				}else{
					reject(rdhiState);					
				}
			},
			failure: function(result){
				reject('Error al cargar el estado de la peticion LoadRdhiState');
			}
		});

	});
}


/**
 * Funcion para enviar las peticiones de un mandamiento si hemos borrado la ultima.
 * @returns
 */
function sendPendingRequests(warrantIdXml, warrantPkId){
	/*Si realiza correctamente el borrado de la peticion, comprobamos si debemos enviar las peticiones del mandamiento*/
	sentWarrantReqFiles(warrantIdXml, warrantPkId);
}