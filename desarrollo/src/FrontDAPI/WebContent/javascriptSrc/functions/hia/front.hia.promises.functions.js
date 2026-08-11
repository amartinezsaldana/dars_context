/**
 * Funcion que recupera el valor de RDHI_STATE de una peticion de HIA
 * 
 * @param sentRequestPkId
 * @returns
 */
function loadHiaState(sentRequestPkId){
	var rdhiState = -1;
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
			url: "/FrontDAPI/LoadRdhiState",
			//Pasamos como parametro el PkId del mandamiento seleccionado
			method: 'POST',
			params: {
					sentRequestId: sentRequestPkId
				},
				success: function (result)
				{
					rdhiState = result.responseText;
					if(rdhiState == 3 ||rdhiState == 4){
						var correctMsg = "La peticion de HIA con id: "+sentRequestPkId+" se puede confirmar";
						callWritelogInfo(front.modules.warrant_module, correctMsg, false);
						resolve();
					}else{
						var errorMsg = "La peticion de HIA con id: "+sentRequestPkId+" no se encuentra en un estado que permita su confirmacion";
						reject(errorMsg);
					}
				},
				failure: function (response){
					reject("Se ha producido un error en la llamada al servlet LoadRdhiState");
				}
		});
	});
}



/**
 * Funcion que actualiza el estado de una peticion de HIA a Confirmado
 * 
 * @param sentRequestPkId
 * @returns
 */
function updateHiaState(sentRequestPkId){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
			url : "/RdhiControlModule/UpdateHiaRequest" ,
			method: 'POST',
			params: {
				sentRequestId: sentRequestPkId,
				rdhi_state: 5
		    },
			success: function(response){				
				var json = doJSON(response.responseText);
				
				if(json.success){
					var correctMsg = "Estado actualizado correctamente para la peticion de HIA con id: "+sentRequestPkId;
				  	callWritelogInfo(front.modules.warrant_module, correctMsg, false);
				  	resolve();
				}else{
					var errorMsg = "No se ha podido actualizar el estado de la peticion de HIA con id: "+sentRequestPkId;
					reject(errorMsg);
				}
			},
			failure: function (response){
				reject("Se ha producido un error en la llamada al servlet UpdateRequestRdhiState");
			}
		});
	});
}



/**
 * Funcion encargada de llamar a la generacion del fichero de la peticion
 * 
 * @param sentRequestPkId
 * @returns
 */
function generateHiaFile(sentRequestPkId){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
			url : '/WarrantManagementModule/SendRequestFileFromWarrantModule',
			method: 'POST',
			waitMsg : 'Generando Archivo...',
			timeout: 90000,
			params:{
				sent_request_id: sentRequestPkId
			},
			success: function (result,request) {
			  var json = doJSON(result.responseText);
			  if(json.success) {        						            			    			  		 
				  callAuditCDModule(sentRequestPkId, front.audit.actions.CDmodule.confirm);  
				  var correctMsg = "Se ha generado correctamente el fichero de la peticion de HIA con id: "+sentRequestPkId;
				  callWritelogInfo(front.modules.warrant_module, correctMsg, false);
				  resolve();
			  }else{
				  var errorMsg = "Se ha producido un error al generar el fichero de la peticion de HIA con id: "+sentRequestPkId;
				  reject(errorMsg);
			  } 
	    	},
		 	failure: function (result,request) {	
		 		 reject("Se ha producido un error en la llamada al servlet SendRequestFileFromWarrantModule");
			}
		});
	});
}



/**
 * Funcion que obtiene las peticiones de HIA de un Mandamiento que pueden ser confirmadas
 * 
 * @param warrantPkId
 * @returns
 */
function getHiaRequestsFromWarrant(warrantPkId){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
 			url : "/RdhiControlModule/GetHiaRequestsFromWarrant" ,
 			method: 'POST',
 			params: {
 				warrant_pk_id: warrantPkId
 			},
 			success: function(response){
 				var json = doJSON(response.responseText);
 				
 				if(json.success){
 					var correctMsg = "Se han recuperado con exito las peticiones de HIA para el Mandamiento con id: "+warrantPkId;
 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
 					
 					requestPkIdList = getParametro(json.parametros, "request_pk_id_list").valor;
 					resolve(requestPkIdList);
 				}else{
 					var errorMsg = "Se ha producido un error al recuperar las peticiones de HIA para el Mandamiento con id: "+warrantPkId;
 					reject(errorMsg);
 				}
 			},
 			failure: function (response){
 				reject("Se ha producido un error en la llamada al servlet GetHiaRequestsFromWarrant");
 			}
 		});	
	});
}



/**
 * Funcion que engloba todas las tareas para la confirmacion de una peticion de HIA
 * 
 * @param sentRequestPkId
 * @returns
 */
function confirmHiaRequest(sentRequestPkId){
	
	return new Promise(function(resolve, reject){
		loadHiaState(sentRequestPkId).then(
				//RESOLVE
				function(){
					updateHiaState(sentRequestPkId).then(
							//RESOLVE
							function(){
								generateHiaFile(sentRequestPkId).then(
										//RESOLVE
										function(){
											resolve();
										},
										//REJECT
										function(error){
											reject(error)
										}
								);
							},
							//REJECT
							function(error){			
								reject(error);
							}
					)
				},
				//REJECT
				function(error){				
					reject(error);
				}
		);
	});
}



/**
 * Funcion que recorre el array de peticiones de HIA y las confirma
 * 
 * @param index
 * @param requestPkIdArray
 * @returns
 */
function iterateConfirmHiaRequest(index, requestPkIdArray){
	
	return new Promise(function(resolve, reject){
			confirmHiaRequest(requestPkIdArray[index]).then(
					//RESOLVE
					function(){
						var correctMsg = "Se ha confirmado con exito la peticion de HIA con id: "+requestPkIdArray[index];
						callWritelogInfo(front.modules.warrant_module, correctMsg, false);
						
						if(index < requestPkIdArray.length-1){
							var newIndex = index + 1;
							resolve(iterateConfirmHiaRequest(newIndex, requestPkIdArray));
						}else{
							resolve();							
						}
					},
					//REJECT
					function(error){	
						reject(error);
					}
			);
	});
}