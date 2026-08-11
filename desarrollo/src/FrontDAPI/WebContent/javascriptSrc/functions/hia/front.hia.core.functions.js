/**
 * Funcion para confirmar las peticiones seleccionadas en el grid de peticiones de un Mandamiento
 * 
 * @param requestPkIdArray
 * @param warrantWindowId
 * @param gridHIAId
 * @returns
 */
function gridConfirmHiaRequests(requestPkIdArray, warrantWindowId, gridHIAId){
	var index = 0;
	var waitFileWindow = Ext.MessageBox.wait('Generando fichero con el contenido de la petici&oacute;n');
	
	iterateConfirmHiaRequest(index, requestPkIdArray).then(
			//RESOLVE
			function(){
				var correctMsg = "Se han confirmado con exito las peticiones";
				callWritelogInfo(front.modules.warrant_module, correctMsg, false);
				
				waitFileWindow.close();
				reloadGridByComponentId(gridHIAId);

    			//Ocultamos el boton de editar mandamiento
				/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
				 * correspondiente al boton de Editar*/
				var warrantForm = Ext.getCmp(warrantWindowId+'_warrantFormPanel');
				var editButton = warrantForm.down('button[itemId=warrantEditButton]');
				editButton.setHidden(true);
				warrantForm.dockedItems.getAt(0).hide();
				
				var title = 'INFO';
    			var msgInfo = 'Se han generado los archivos correctamente.';
    			var windInfo = createWindowInfo(title, msgInfo , warrantWindowId, front.globalVariables.INFO);
				windInfo.show();
			},
			//REJECT
			function(error){
				var errorMsg = "ERROR al realizar la confirmacion de peticiones -- "+error;
				callWritelogError(front.modules.warrant_module, errorMsg, false);
				
				waitFileWindow.close();
				reloadGridByComponentId(gridHIAId);
				
				var title = 'ERROR';
    			var msgError = 'Se ha producido un error en la confirmacion de peticiones.';
    			var windError = createWindowInfo(title, msgError , warrantWindowId, front.globalVariables.ERROR);
    			windError.show();
    			
    			var requestPkIdList = requestPkIdArray.toString();
    			
				rollbackHiaRequests(requestPkIdList);
			}
	);
}



/**
 * Funcion para confirmar una peticion desde el propio formulario de informacion de la peticion
 * 
 * @param sentRequestPkId
 * @param warrantWindowId
 * @param gridHIAId
 * @returns
 */
function formConfirmHiaRequest(sentRequestPkId, warrantWindowId, gridHIAId){
	var waitFileWindow = Ext.MessageBox.wait('Generando fichero con el contenido de la petici&oacute;n');
	
	confirmHiaRequest(sentRequestPkId).then(
			//RESOLVE
			function(){
				var correctMsg = "Se ha confirmado con exito la peticion con id: "+sentRequestPkId;
				callWritelogInfo(front.modules.warrant_module, correctMsg, false);
				
				waitFileWindow.close();
				reloadGridByComponentId(gridHIAId);
				
				var title = 'INFO';
    			var msgInfo = 'Se ha generado el archivo correctamente.';
    			var windInfo = createWindowInfoOnWindow(title, msgInfo , warrantWindowId, front.globalVariables.INFO, gridHIAId);
				windInfo.show();
			},
			//REJECT
			function(error){
				var errorMsg = "ERROR al confirmar la peticion -- "+error;
				callWritelogError(front.modules.warrant_module, errorMsg, false);
				
				waitFileWindow.close();
				reloadGridByComponentId(gridHIAId);
				
				var title = 'ERROR';
    			var msgError = 'Se ha producido un error al confirmar la petici&oacute;n.';
    			var windError = createWindowInfo(title, msgError , warrantWindowId, front.globalVariables.ERROR);
    			windError.show();
    			
				rollbackHiaRequests(sentRequestPkId);
			}
	);
}



/**
 * Funcion que itera entre las peticiones de HIA de los Mandamientos y realiza su confirmacion
 * 
 * @param index
 * @param warrantPkIdArray
 * @returns
 */
function iterateConfirmHiaRequestsFromWarrantPkIdArray(index, warrantPkIdArray){
	
	return new Promise(function(resolve, reject){
		getHiaRequestsFromWarrantPkIdArray(index, warrantPkIdArray).then(
				//RESOLVE
				function(requestPkIdList){				
					if(requestPkIdList.length == 0){						
						if(index < warrantPkIdArray.length-1){
							var newIndex = index + 1;
							resolve(iterateConfirmHiaRequestsFromWarrantPkIdArray(newIndex, warrantPkIdArray));
						}else{
							resolve();
						}
					}else{		
						var requestPkIdArray = requestPkIdList.split(",");
						
						iterateConfirmHiaRequest(0, requestPkIdArray).then(
								//RESOLVE
								function(){
									if(index < warrantPkIdArray.length-1){
										var newIndex = index + 1;
										resolve(iterateConfirmHiaRequestsFromWarrantPkIdArray(newIndex, warrantPkIdArray));
									}else{					 					
										resolve();
									}
								},
								//REJECT
								function(error){
									rollbackHiaRequests(requestPkIdList);
									reject(error);
								}
						);
					}
				},
				//REJECT
				function(error){
					reject(error);
				}			
		);
	});
}



/**
 * Funcion que devuelve una lista con las peticiones de HIA del Mandamiento en el que se encuentre el indice
 * 
 * @param index
 * @param warrantPkIdArray
 * @returns
 */
function getHiaRequestsFromWarrantPkIdArray(index, warrantPkIdArray){
	
	return new Promise(function(resolve, reject){
		getHiaRequestsFromWarrant(warrantPkIdArray[index]).then(
				//RESOLVE
				function(requestPkIdList){
					resolve(requestPkIdList);
				},
				//REJECT
				function(error){
					reject(error);
				}
		);
	});
}



/**
 * Funcion que devolvera al estado inicial a cada peticion de HIA de la lista
 * 
 * @param requestPkIdList
 * @returns
 */
function rollbackHiaRequests(requestPkIdList){
	
		Ext.Ajax.request({
			url : '/RdhiControlModule/RollbackHiaRequests',
			method: 'POST',
			params:{
				request_pk_id_list: requestPkIdList
			},
			success: function (result,request) {
			  var json = doJSON(result.responseText);
			  if(json.success) {
				  var correctMsg = "Se ha realizado con exito el rollback de las peticiones de HIA";
				  callWritelogInfo(front.modules.warrant_module, correctMsg, false);
			  }else{
				  var errorMsg = "Se ha producido un error al realizar el rollback de las peticiones de HIA";
				  callWritelogError(front.modules.warrant_module, errorMsg, false);
			  } 
	    	},
		 	failure: function (result,request) {	
		 		var errorMsg = "Se ha producido un error en la llamada al servlet RollbackHiaRequests";
		 		callWritelogError(front.modules.warrant_module, errorMsg, false);
			}
		});
}
