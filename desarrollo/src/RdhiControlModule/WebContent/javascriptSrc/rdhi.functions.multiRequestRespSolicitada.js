/*En este fichero tendremos que incluir aquellas funciones que usaremos en las ventanas del grid de generacion de peticiones multiples.*/

/*Funcion que guarda la peticion en la base de datos y genera el xml*/
function sendNewMultiRequest(result, request, jsonRequestData, windowId)
{

	ventanaGuardadoMasiva = Ext.MessageBox.wait('Generando las peticiones de la lista, por favor espere...');
	//Contador del registro actual.
	var contIndex = 0;
	/*Cargamos los valores del grid para poder procesarlos.*/
	var gridRecords = Ext.getCmp(windowId+'_idGridWinRespSolicitada').getStore();
	var numRecords = gridRecords.getCount();
	/*Variable que usaremos en funcion de si se ha producido o no un error realizar una acción u otra.*/
	var failIndex = null;
	iterateAjaxRequestRespSolicitada(contIndex, numRecords,result, request, jsonRequestData, failIndex, windowId);

}

function iterateAjaxRequestRespSolicitada(index, numRecords, result, request, jsonRequestData, failIndex, windowId)
{		
	//Variable que usaremos para verificar si el insert de la petición en la BBDD ha sido correcto o no
	var failInsert = false;
	var gridId = windowId+'_idGridWinRespSolicitada';
	var gridRecords = Ext.getCmp(gridId).getStore();
	var newRequestToInsert = gridRecords.getAt(index);
	var sentRequestPkId = 0;

	/*Comprobamos el estado de las peticiones del grid para enviarlas*/
	if(newRequestToInsert.get('status')==rdhi.globalVariables.multiRequestStatusPending || newRequestToInsert.get('status')==rdhi.globalVariables.multiRequestStatusFail){

		var catalogRequestId = newRequestToInsert.get('catalogRequestId');
		var inputFieldTypeId = newRequestToInsert.get('inFieldTypeId');
		//var warrantAttachmentId = newRequestToInsert.get('warrantAttachmentId'); 
		Ext.Ajax.request({
			url : 'SaveMultiRequest',
			method: 'POST',
			params: 
			{ 
				jsonRequestData: Ext.util.JSON.encode(jsonRequestData),
				newRequestCatalogId: catalogRequestId,
				inFieldTypeId: inputFieldTypeId
				//warrantAttachmentId: warrantAttachmentId
			},
			success: function (result,request){   
				var json = doJSON(result.responseText);
				if(json.success)
				{
					sentRequestPkId = getParametro(json.parametros, "sentRequestPkId");
					Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=La peticion '+sentRequestPkId.valor+' se ha guardado correctamente',
						method: 'POST',
					});
					gridRecords.getAt(index).set('status', rdhi.globalVariables.multiRequestStatusSent);

				}
				else{
					failInsert = true;
					ventanaGuardadoMasiva.close();
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al insertar los datos en la BBDD&audit=false',
						method: 'POST'
					});

					gridRecords.getAt(index).set('status', rdhi.globalVariables.multiRequestStatusFail);
					failIndex = index;
				}
			},
			failure: function(result,request) {
				failInsert = true;

				ventanaGuardadoMasiva.close();

				var title = 'ERROR';
				var msgError= 'Se ha producido un error con las peticiones marcadas como fallidas.';
				var windError = createWindowInfo(title, msgError , windowId, rdhi.globalVariables.ERROR);
				windError.show();

				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al insertar los datos en la BBDD&audit=false',
					method: 'POST',
				});

				gridRecords.getAt(index).set('status', rdhi.globalVariables.multiRequestStatusFail);
				failIndex = index;
				return;	 
			},
			//
			callback: function (result, request){

				/* Si no se ha producido un error al insertar la petición en BBDD y el usuario es administrador, 
				generaremos los XML de las peticiones y en caso de que esten todas las del mandamiento las enviaremos.*/
				if(!failInsert && ad.actionVariables.MJConfirmarPetCd){
						Ext.Ajax.request({
							url : 'SendXmlRequest?sent_request_id='+sentRequestPkId.valor,
							method: 'POST',
							waitMsg : 'Generando Archivo XML...',
							timeout: 90000,
							success: function (result,request)
							{
								var json = doJSON(result.responseText);
								if(json.success)
								{
									var generatedFile = getParametro(json.parametros, "generatedFile").valor;
									rdhi.saveAudit(rdhi.globalVariables.auditSendNewRequest, sentRequestPkId.valor);

									Ext.Ajax.request({
										url : 'WriteLog?error_info=info&mensaje=Archivo XML '+generatedFile+' generado correctamente&audit=false',
										method: 'POST'
									});      								    			  
								}
								else
								{	 
									//Marcamos la peticion como fallida
									gridRecords.getAt(index).set('status', rdhi.globalVariables.multiRequestStatusFail);
									failIndex = index;
									Ext.Ajax.request({
										url : 'WriteLog?error_info=error&mensaje=ERROR al generar o mover el XML de la peticion. En la llamada SendXmlRequest&audit=false',
										method: 'POST'
									}); 
								}
							},
							failure: function (result,request)
							{	    	
								//Marcamos la peticion como fallida
								gridRecords.getAt(index).set('status', rdhi.globalVariables.multiRequestStatusFail);
								failIndex = index;
								//Se escribe en los logs 
								Ext.Ajax.request({
									url : 'WriteLog?error_info=error&mensaje=ERROR al generar o mover el XML de la peticion. En la llamada SendXmlRequest&audit=false',
									method: 'POST'
								});						    	 		
							},
							callback: function (result, request){

								index++;
								if(index<numRecords){
									iterateAjaxRequestRespSolicitada(index, numRecords, result, request, jsonRequestData, failIndex, windowId);
								}else{
									ventanaGuardadoMasiva.close();
									if(failIndex!=null){
										if(gridRecords.getAt(failIndex).get('status')==rdhi.globalVariables.multiRequestStatusFail){

											var title = 'ERROR';
											var msgError= 'Se ha producido un error con las peticiones marcadas como fallidas.';
											var windError = createWindowInfo(title, msgError , windowId, rdhi.globalVariables.ERROR);
											windError.show();
										}
									}else{					
										var title = 'INFO';
										var msgInfo= 'La lista de peticiones masivas se ha generado correctamente.';
										var windInfo = createWindowInfoOnWindow(title, msgInfo , windowId, rdhi.globalVariables.INFO, gridId);
										windInfo.show();
									}
								}			

							}
						});
					}
					else{
						index++;
						if(index<numRecords){
							iterateAjaxRequestRespSolicitada(index, numRecords, result, request, jsonRequestData, failIndex, windowId);
						}else{
							ventanaGuardadoMasiva.close();
							if(failIndex!=null){
								if(gridRecords.getAt(failIndex).get('status')==rdhi.globalVariables.multiRequestStatusFail){

									var title = 'ERROR';
									var msgError= 'Se ha producido un error con las peticiones marcadas como fallidas.';
									var windError = createWindowInfo(title, msgError , windowId, rdhi.globalVariables.ERROR);
									windError.show();
								}
							}else{					
								var title = 'INFO';
								var msgInfo= 'La lista de peticiones masivas se ha generado correctamente.';
								var windInfo = createWindowInfoOnWindow(title, msgInfo , windowId, rdhi.globalVariables.INFO, gridId);
								windInfo.show();
							}
						}			
					}
			}
		});

	}else{
		/*Incrementamos el contador para acceder al siguiente registro del store,
		 Ya que no llegamos a realizar la llamada al servlet debido a que no se cumple la condicion 
		 de estado de la peticion*/
		index++;
		if(index<numRecords){
			iterateAjaxRequestRespSolicitada(index, numRecords, result, request, jsonRequestData, failIndex, windowId);
		}else{
			ventanaGuardadoMasiva.close();
			if(failIndex!=null){
				if(gridRecords.getAt(failIndex).get('status')==rdhi.globalVariables.multiRequestStatusFail){
					var title = 'ERROR';
					var msgError= 'Se ha producido un error con las peticiones marcadas como fallidas';
					var windError = createWindowInfo(title, msgError , windowId, rdhi.globalVariables.ERROR);
					windError.show();					
				}
			}else{			
				var title = 'INFO';
				var msgInfo= 'La lista de peticiones masivas se ha generado correctamente.';
				var windInfo = createWindowInfoOnWindow(title, msgInfo , windowId, rdhi.globalVariables.INFO, gridId);
				windInfo.show();
			}
		}
	}


}


//Funciones de la ventana
function catalogueRequestfilterRespSolicitada(combo, windowId) {

	//Cargamos los valores de la fila del grid que hemos seleccionado
	var inpFieldId = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0].get('IN_FIELD_TYPE_ID');
	var cspId = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0].get('CSP_ID');
	var comboValue = combo.getValue();

	/*Filtramos los valores del combo de peticiones en función del combo 
	 * Dato aportado, Respuesta solicitada y el CSP_ID*/
	var catalogueRequest = Ext.getCmp(windowId+'_idComboCatalogRequest');
	catalogueRequest.getStore().load({
		params: {
			'input_field_type_id': inpFieldId,
			'request_rsp_data_type_id': comboValue,
			'csp_id': cspId
		}
	});		    

	catalogueRequest.enable();
	catalogueRequest.clearValue();
	catalogueRequest.clearInvalid();
	catalogueRequest.store.clearFilter(true);

}

//Funcion que realizara una llamada ajax para recuperar los datos de la peticion padre
function generateRequestNewRespuestaSolicitada(result,request, requestNumber, windowId){

	Ext.Ajax.request({
		url : 'LoadSentRequest',
		method: 'POST',
		params: 
		{ 
			requestNumberParent: requestNumber
		},
		success: function (result,request){     			

			var jsonRequestData = doJSON(result.responseText);
			if(jsonRequestData!=null)
			{
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se ha recuperado correctamente los datos de la petici&oacute;n Padre',
					method: 'POST',
				});

				sendNewMultiRequest(result, request, jsonRequestData, windowId); 				

			}

		},
		failure: function(result,request) {	
			var title = 'ERROR';
			var msgError = 'Se ha producido un error al recuperar los datos de la petici&oacute;n original.';
			var windError = createWindowInfo(title, msgError , windowId, rdhi.globalVariables.ERROR);
			windError.show();

			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet updateContainedRequestNumber&audit=false',
				method: 'POST'
			});

			return;	                        
		}

	});
}

//Función que realizara una llama ajax a un servlet para actualizar el numero de peticiones del mandamiento.
function updateWarrantContainedReqNum(result, request, warranIdUpt, newNumContainedReq, requestNumber, windowId){

	Ext.Ajax.request({
		url : 'UpdateWarrantContainedNumber',
		method: 'POST',
		params: 
		{ 
			warranIdToUpdate: warranIdUpt,
			newNumContainedRequest: newNumContainedReq
		},
		success: function (result,request){     			

			var json = doJSON(result.responseText);
			if(json.success)
			{
				//Procedemos a generar las peticiones masivas
				generateRequestNewRespuestaSolicitada(result,request, requestNumber, windowId);

			}
		},
		failure: function(result,request) {	

			var title = 'ERROR';
			var msgError ='No se ha podido actualizar el mandamiento.';
			var windError = createWindowInfo(title, msgError , windowId, rdhi.globalVariables.ERROR);
			windError.show();
			//Se escribe en los logs 
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet updateContainedRequestNumber&audit=false',
				method: 'POST'
			});

			return;	                        
		}
	});		
}

