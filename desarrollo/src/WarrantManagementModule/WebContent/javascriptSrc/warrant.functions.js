/**
 * Funcion para rechazar peticiones HIA desde el grid de Mandaminetos Judiciales
 */

function rejectRequestHIA(panelId, selections, rejectComment, warrantWindowId, rejectWindowId, gridHIAId, warrantPkId){

	index = 0;
	var num = selections.length;
	
	iterateRejectRequestsHIA(index, selections, rejectComment, num, warrantWindowId, rejectWindowId, gridHIAId, warrantPkId);
	
}

/**
 * Funcion de iteracion para el rechazo de peticiones de HIA
 */
function iterateRejectRequestsHIA(index, selections, rejectComment, num, warrantWindowId, rejectWindowId, gridHIAId, warrantPkId){
	
	var failIndex = 0;
	var row = selections[index];
	var requestNumber = row.data.REQUEST_NUMBER;
	var statusOk = false;
	var rdhiState = -1;
	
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
					if(rdhiState == 3 || rdhiState == 4){
						statusOk = true;
					}
			},
			failure: function (response){
				statusOk = false;
	
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR consultando el estado de la peticion',
					method: 'POST'
				});
			}, 
			callback: function(result){
				if(statusOk){
					//Hacemos una llamada al servlet donde se rechaza una petici�n y se inserta el rechazo en el historico
					Ext.Ajax.request({
						 url : 'RejectRequestHIA',
						 params: {
							 requestNumber: requestNumber,
							 rejectCause: rejectComment
						 },
						 method: 'POST',
						 success: function (result,request){
							 var json = doJSON(result.responseText);
							 if (json.success){
								/*Auditamos la accion de rechazo de la peticion*/		        						            			    			  		 
//					  		  	Ext.Ajax.request({
//									 url : '/DpControlModule/GetServerTime',
//									 method: 'POST',
//									 success: function (result,request){
//										 var json = doJSON(result.responseText);
//										 if (json.success){
											 front.AuditDataRetention(front.audit.actions.CDmodule.reject, front.globalVariables.connectedUserName, requestNumber, front.globalVariables.codGrupo);
//										 }
//									 }
//								});
					  		  
								 Ext.Ajax.request({
										url : 'WriteLog?error_info=info&mensaje=Peticion rechazada correctamente',
										method: 'POST'
									}); 
							 }
						 },
						 failure: function (result,request){
							 failIndex++;
							 Ext.Ajax.request({
									url : 'WriteLog?error_info=error&mensaje=Error al rechazar la peticion',
									method: 'POST'
								});
						 },
						 callback: function (result, request){
							 //Si todo sale OK
							 if (failIndex == 0){
								 index++;
								 if (index < num){
									 iterateRejectRequestsHIA(index, selections, rejectComment, num, warrantWindowId, rejectWindowId, gridHIAId, warrantPkId);
								 } else {
									/*Actualizamos el estado del Mandamiento Judicial a Pendiente por Rechazo*/ 
									updateWarrantStateId(warrantPkId, front.globalVariables.warrantStatePtePorRechazo);
				
									var title = "INFO";
									var msg = "Se han rechazado las peticiones correctamente. ";
									var window = createWindowInfo(title, msg, warrantWindowId, front.globalVariables.INFO);
									window.show();
									Ext.getCmp(rejectWindowId).close();
									Ext.getCmp(warrantWindowId).mask();
									reloadGridByComponentId(gridHIAId);
								 }
							 // Si algo FALLA
							 } else {
								//Como ha fallado se va revertir el cambio de estado.
								updateHIAState(requestNumber,4);
								var buttonFunction =  function(button, event) { 
									Ext.getCmp(warrantWindowId+'_msgInfo'+'_msgSendWindow').close();
									Ext.getCmp(rejectWindowId).close();
									Ext.getCmp(warrantWindowId).unmask();
								  };
							 	var title = "ERROR";
								var msg = "Se ha producido un error en el rechazo de las peticiones ";
								var messageWindow = Ext.create('front.customMessageWindow2',{
									id: warrantWindowId+'_errInfo'+'_msgSendWindow',
									attributes:{
										title: title,
										value: msg,
										compId: rejectWindowId,
										windowId: warrantWindowId,
										windType: 'error',
										buttFunc: buttonFunction,
										msgWindowId: warrantWindowId+'_errInfo'+'_msgSendWindow'
									}
								});
								messageWindow.show();
								reloadGridByComponentId(gridHIAId);
							 }
						 }
					});	
	
				}else{
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al cambiar el estado de la petici&oacute;n a confirmado &audit=false',
						method: 'POST'
					}); 
					var title = 'ERROR';
	    			var msgError = 'Se ha producido un error al actualizar el estado de la petici&oacute;n.';
	    			var windError = createWindowInfo(title, msgError , warrantWindowId, 'error');
	    			windError.show();
				}
			}
	});
}

/**
 * Funcion para rechazar peticiones HIA desde el grid de Mandaminetos Judiciales
 */

function rejectRequestHI1(panelId, selections, warrantWindowId, rejectWindowId, gridHI1Id){

	var rejectComment = Ext.getCmp(panelId+'_rejectTextArea').getValue();
	index = 0;
	var num = selections.length;
	
	iterateRejectRequestsHI1(index, selections, rejectComment, num, warrantWindowId, rejectWindowId, gridHI1Id);
	
}

/**
 * Funcion de iteracion para el rechazo de peticiones de HI1
 */
function iterateRejectRequestsHI1(index, selections, rejectComment, num, warrantWindowId, rejectWindowId, gridHI1Id){
	
	var fail = false;
	var row = selections[index];
	var hi1RequestPkId = row.data.HI1_REQUEST_PK_ID;

	//Hacemos una llamada al servlet donde se rechaza una petici�n y se inserta el rechazo en el historico
	Ext.Ajax.request({
		 url : 'RejectRequestHI1',
		 params: {
			 hi1RequestPkId: hi1RequestPkId,
			 rejectCause: rejectComment
		 },
		 method: 'POST',
		 success: function (result,request){
			 var json = doJSON(result.responseText);
			 if (json.success){
				 /*Auditamos la peticion*/
  			  	  switch (row.data.HI1_FILE_TYPE_ID){
  			  		case 1:
  			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.rejectReq);
  			  			break;
  			  		case 2:
  			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.rejectPro);
  			  			break;
  			  		case 3:
  			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.rejectCes);
  			  			break;
  			  	  }
				 Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Peticion rechazada correctamente',
						method: 'POST'
					}); 
			 }else{
				 fail=true;
			 }
		 },
		 failure: function (result,request){
			 fail=true;
			 Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error al rechazar la peticion',
					method: 'POST'
				});
		 },
		 callback: function (result, request){
			 //Si todo sale OK
			 if (fail == false){
				 index++;
				 if (index < num){
					 iterateRejectRequestsHI1(index, selections, rejectComment, num, warrantWindowId, rejectWindowId, gridHI1Id);
				 } else {
					 /*Cerramos la ventana de rechazo*/
					 Ext.getCmp(rejectWindowId).close();
					 /*Mostramos mensaje de info*/
				 	 var title = 'INFO';
        			 var msgInfo = 'Se han rechazado las peticiones correctamente.';
        			 var windInfo = createWindowInfo(title, msgInfo , warrantWindowId, 'info');
        			 windInfo.show();
        			 /*Actualizamos el grid*/
					 reloadGridByComponentId(gridHI1Id);
				 }
			 // Si algo FALLA
			 } else {
				 //Como ha fallado se va revertir el cambio de estado.
				 updateHI1State(hi1RequestPkId,4);
				 /*Cerramos la ventana de rechazo*/
				 Ext.getCmp(rejectWindowId).close();
				 /*Mostramos mensaje de info*/
			 	 var title = 'ERROR';
    			 var msgInfo = 'Ha habido un problema al rechazar las peticiones.';
    			 var windInfo = createWindowInfo(title, msgInfo , warrantWindowId, 'error');
    			 windInfo.show();
    			 /*Actualizamos el grid*/
				 reloadGridByComponentId(gridHI1Id);
			 }
		 }
	});	
	
	
}


function updateHIAState(requestNumber, rdhiState){
	//Hacemos una llamada al servlet para cambiar el estado de una peticion
	Ext.Ajax.request({
		url : "UpdateRequestRdhiState" ,
		method: 'POST',
		params: {
			request_number: requestNumber,
			rdhi_state: rdhiState
	    },
		success: function(response){
			
			var json = doJSON(response.responseText);
			if(json.success){
			Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Estado actualizado correctamente',
					method: 'POST'
				});
			}else{
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR actualizando el estado de la peticion',
					method: 'POST'
				});
			}
		},
		failure: function (response){
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR actualizando el estado de la peticion',
				method: 'POST'
			});
		}
	});
}
function updateHI1State(hi1RequestPkId,hi1_state){
	Ext.Ajax.request({
		url : "/WarrantManagementModule/UpdateRequestHi1State" ,
		method: 'POST',
		params: {
			hi1RequestId: hi1RequestPkId,
			hi1_state: hi1_state
	    },
		success: function(response){
			statusOk = true;
			Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Estado actualizado correctamente',
					method: 'POST'
				});
		},
		failure: function (response){
			statusOk = false;
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR actualizando el estado de la peticion',
				method: 'POST'
			});
		}
	});
}


/**
 * Funcion para confirmar peticiones HI1 desde la ventana de Mandamiento Judiciales
 * @param selections
 * @param warrantWindowId
 * @param gridHIAId
 */
function confirmListRequestsHI1(warrantPkId, selections, warrantWindowId, gridHI1Id){
	
	index = 0;
	var num = selections.length;
	var confirmed = 0;
	
	iterateConfirmRequestsHI1(index, selections, num, warrantWindowId, gridHI1Id, confirmed);
	
}

/**
 * Funcion de iteracion para la confirmacion de peticiones de HI1
 * @param index
 * @param selections
 * @param num
 * @param warrantWindowId
 * @param gridHIAId
 */
function iterateConfirmRequestsHI1(index, selections, num, warrantWindowId, gridHI1Id, confirmed){
	
	var row = selections[index];
	var hi1RequestPkId = row.data.HI1_REQUEST_PK_ID;
	var error = false;	//Variable de error para verificar si la geeracion del fichero ha fallado o no
	var isOmv = checkCspsIsOMV(row.data.CSP_STANDARD);
	var waitFileWindow = Ext.MessageBox.wait('Generando el fichero con el contenido la petici&oacute;n');
	
	if (row.data.HI1_FILE_TYPE_ID == 2){
		
		Ext.Ajax.request({
			url : "/FrontDAPI/CheckIfCeseExist" ,
			method: 'POST',
			params: {
				liid: row.data.LIID,
				caso: 2 
		    },
			success: function(response){
				var json = doJSON(response.responseText);
				if(json.success){														
					ceseExist = getParametro(json.parametros, "ceseExist");											
				}
			},
			failure: function (response){
				var title = 'ERROR';
				var msgError = 'Se ha producido un error al comprobar si existe un CESE de la peticion.';
				var windError = createWindowInfo(title, msgError , me.attributes.gridId, front.globalVariables.ERROR);
				windError.show();
	        			
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar si existe cese de la peticion '+liid+ '&audit=false',
					method: 'POST'
				});
			},
			callback: function(response){
				//Si no existe un cese confirmaremos y enviaremos la prorroga
				if (ceseExist.valor == '0'){
					
					//Confirmamos la peticion y la enviamos
					Ext.Ajax.request({
						url: 'SendHi1FileFromWarrantModule',
						method: 'POST',
						waitMsg : 'Generando Archivo...',
						timeout: 90000,
						params:{
							hi1_request_id: hi1RequestPkId,
							is_omv: isOmv						
						},
						success: function (result,request) {
							  var json = doJSON(result.responseText);
				    		  if(json.success) {
				    			  var ficheroGenerado = getParametro(json.parametros, "generatedFile");
				    			  //Auditamos la peticion
				   			  	  switch (row.data.HI1_FILE_TYPE_ID){
				   			  		case 1:
				   			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmReq);
				   			  			break;
				   			  		case 2:
				   			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmPro);
				   			  			break;
				   			  		case 3:
				   			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmCes);
				   			  			break;
				   			  	  }
				   			  	  confirmed++;
				      	 		  //Se escribe en los logs 
				      	 		  Ext.Ajax.request({
				  					url : 'WriteLog?error_info=info&mensaje=Se ha generado el archivo '+ficheroGenerado+'correctamente',
				  					method: 'POST'
				  				  });
				    		  }
				    		  else{
				    				error = true;	    	 		 
				    		 		Ext.Ajax.request({
				    					url : 'WriteLog?error_info=error&mensaje=Ha habido un error al generar el archivo',
				    					method: 'POST'
				    				});	
				    		  }
				    	},
					 	failure: function (result,request) {	    	 		
					 		error = true;	    	 		 
					 		Ext.Ajax.request({
								url : 'WriteLog?error_info=error&mensaje=Ha habido un error al generar el archivo',
								method: 'POST'
							});	
						}, 
						callback: function (result, request){
							//Si la generacion del archivo se realiza bien
							if (error == false){
								index++;
								if (index<num){
									iterateConfirmRequestsHI1(index, selections, num, warrantWindowId, gridHI1Id, confirmed);
								} else {
									reloadGridByComponentId(gridHI1Id);
									waitFileWindow.close();
									var title = 'INFO';
				        			var msgInfo = 'Se han generado los archivos correctamente.';
				        			var windError = createWindowInfo(title, msgInfo , warrantWindowId, 'info');
				        			//Ocultamos el boton de editar mandamiento		            			
									/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
									 * correspondiente al boton de Editar*/
				        			var warrantForm = Ext.getCmp(warrantWindowId+'_warrantFormPanel');
									var editButton = warrantForm.down('button[itemId=warrantEditButton]');
									editButton.setHidden(true);
									warrantForm.dockedItems.getAt(0).hide();
				        			windError.show();
								}
							//Si ha habido algun error en la generacion del archivo	
							} else if (error == true){
								//Como ha fallado se va revertir el cambio de estado.
								updateHI1State(hi1RequestPkId, 4);
								
								reloadGridByComponentId(gridHI1Id);
								waitFileWindow.close();
								var title = 'ERROR';
				    			var msgError = 'Se ha producido un error al generar el archivo.';
				    			var windError = createWindowInfo(title, msgError , warrantWindowId, 'error');
				    			windError.show();
							}
							
						}
						
					});	
					
				} else {
					//No se puede confirmar la peticion
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=No se puede confirmar la prorroga '+row.data.LIID+' debido a que existe un cese para el Alta ya confirmado.',
						method: 'POST'
					});
					reloadGridByComponentId(gridHI1Id);
					waitFileWindow.close();
					var title = 'ERROR';
					var msgInfo = 'No se puede confirmar la prorroga '+row.data.LIID+' debido a que existe un cese para el Alta ya confirmado.';
					var windError = createWindowInfo(title, msgInfo , warrantWindowId, 'error');
					windError.show();
				}
			}
		});
		
	} else {
		//Como no necesitamos hacer ninguna comprobacion, confirmamos y enviamos
		Ext.Ajax.request({
			url: 'SendHi1FileFromWarrantModule',
			method: 'POST',
			waitMsg : 'Generando Archivo...',
			timeout: 90000,
			params:{
				hi1_request_id: hi1RequestPkId,
				is_omv: isOmv						
			},
			success: function (result,request) {
				  var json = doJSON(result.responseText);
	    		  if(json.success) {
	    			  var ficheroGenerado = getParametro(json.parametros, "generatedFile");
	    			  //Auditamos la peticion
	   			  	  switch (row.data.HI1_FILE_TYPE_ID){
	   			  		case 1:
	   			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmReq);
	   			  			break;
	   			  		case 2:
	   			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmPro);
	   			  			break;
	   			  		case 3:
	   			  			callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmCes);
	   			  			break;
	   			  	  }
	   			  	  confirmed++;
	      	 		  //Se escribe en los logs 
	      	 		  Ext.Ajax.request({
	  					url : 'WriteLog?error_info=info&mensaje=Se ha generado el archivo '+ficheroGenerado+'correctamente',
	  					method: 'POST'
	  				  });
	    		  }
	    		  else{
	    				error = true;	    	 		 
	    		 		Ext.Ajax.request({
	    					url : 'WriteLog?error_info=error&mensaje=Ha habido un error al generar el archivo',
	    					method: 'POST'
	    				});	
	    		  }
	    	},
		 	failure: function (result,request) {	    	 		
		 		error = true;	    	 		 
		 		Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Ha habido un error al generar el archivo',
					method: 'POST'
				});	
			}, 
			callback: function (result, request){
				//Si la generacion del archivo se realiza bien
				if (error == false){
					index++;
					if (index<num){
						iterateConfirmRequestsHI1(index, selections, num, warrantWindowId, gridHI1Id, confirmed);
					} else {
						reloadGridByComponentId(gridHI1Id);
						waitFileWindow.close();
						var title = 'INFO';
	        			var msgInfo = 'Se han generado los archivos correctamente.';
	        			var windError = createWindowInfo(title, msgInfo , warrantWindowId, 'info');
	        			//Ocultamos el boton de editar mandamiento		            			
						/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
						 * correspondiente al boton de Editar*/
	        			var warrantForm = Ext.getCmp(warrantWindowId+'_warrantFormPanel');
						var editButton = warrantForm.down('button[itemId=warrantEditButton]');
						editButton.setHidden(true);
						warrantForm.dockedItems.getAt(0).hide();
	        			windError.show();
					}
				//Si ha habido algun error en la generacion del archivo	
				} else if (error == true){
					//Como ha fallado se va revertir el cambio de estado.
					updateHI1State(hi1RequestPkId, 4);
					
					reloadGridByComponentId(gridHI1Id);
					waitFileWindow.close();
					var title = 'ERROR';
	    			var msgError = 'Se ha producido un error al generar el archivo.';
	    			var windError = createWindowInfo(title, msgError , warrantWindowId, 'error');
	    			windError.show();
				}
				
			}
			
		});	
	}
	
	
	
			
					
		
}

/**
 * Funcion que actualiza la columna EDITING_USER_ID de los WARRANTS.
 * @param warrantPkId
 * @param warrantFormMode
 */
function updateWarrantEditUser(warrantPkId){
	
	Ext.Ajax.request({
		url : 'UpdateWarrantEditingUser',
		method: 'POST',
		params: {
			warrant_pk_id: warrantPkId,
			userName: front.globalVariables.userName
	    },
		success: function (result,request)
		{
			var json = doJSON(result.responseText);
			if(json.success)
			{
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se ha actualizado correctamente el editing_user_id del mandamiento con pk_id: '+ warrantPkId,
					method: 'POST'
				});  
			}
		},
	    failure: function (result, request){
	    	Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=Error al actualizar el editing_user_id del mandamiento: '+ warrantPkId,
				method: 'POST'
			});
		},
		callback: function(result,request){
			return
		}
	});
	
}

function loadWarrantByRow(row,myForm,fpId){
	//Cargamos los datos del Mandamiento Judicial
	  Ext.Ajax.request({
			url : "LoadWarrantData" ,
			method: 'POST',
			params: {
				warrantPkId: row.get('WARRANT_PK_ID')						
		    },
		    success: function (result, request) {
		    	
		    	var json = doJSON(result.responseText);
		    	var keys = [];
				for(var key in json){
					keys.push(key);
				}

				for(keyPosition in keys){
					var value = json[keys[keyPosition]];
					if (row.data[keys[keyPosition]] == undefined){
						row.data[keys[keyPosition]]=value;
					}
				}
				disableWarrant(fpId);
				
				Ext.getCmp(fpId + '_warrantHiddenId').setValue(row.get('WARRANT_PK_ID'));
				
		    	loadWarrant(fpId, row.get('WARRANT_PK_ID'), json.COURT_ID, row.get('PROCEDURE_NUMBER'), 
		    			json.PROCEDURE_TYPE_ID, json.CSP_ID, row.get('WARRANT_DOCUMENT_DATE'), json.WARRANT_FILENAME, json.WARRANT_ID_XML,json.COD_GRUPO, json.NUM_REF_INTERNA,
		    			json.WARRANT_ATTACHMENT_ID);

		    	//Carga del Warrant attachment id en el campo oculto
		    	Ext.getCmp(fpId + '_warrantAttachmentId').setValue(row.get('WARRANT_ATTACHMENT_ID'));
		    	
		    	//Funcion para mostrar el label de mandamiento original recibido.
				showOriginalWarrantLabel(fpId, row.get('ORIGINAL_WARRANT_DATE'), fpId);
		    	
		    	//Carga de la Operadora en el front.petition 
		    	Ext.getCmp(fpId + '_idComboCSP_simpleForm').setValue(json.CSP_ID);
				var service = Ext.getCmp(fpId + '_idComboServices_simpleForm');
				service.enable();				
				service.getStore().load({
					params: {
						'csp_id': json.CSP_ID
					}
				});
		    }
	  });		  
}

/**
 * Funcion para marcar el Original del Mandamiento Recibido
 **/
function markOriginalWarrant(warrantPkId, gridId){
	
	
	Ext.Ajax.request({
		url : "MarkOriginalWarrant" ,
		method: 'POST',
		params: {
			warrantPkId: warrantPkId			
	    },
		success: function(response){
			
			var json = doJSON(response.responseText);
			
			if(json.success){

				//var fechaRecepcion = getParametro(json.parametros, "fechaRecepcionMandamiento");
				/*Auditamos la recepcion del mandamiento original*/
				callAuditWarrant(warrantPkId, front.audit.actions.warrantModule.markOriginal);
				var title = 'INFO';
				var msgInfo = 'Se ha marcardo el mandamiento original recibido.';
				var windInfo = createWindowInfoOnGrid(title, msgInfo , gridId, front.globalVariables.INFO);
				windInfo.show();
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=INFO Marcado el Mandamiento Judicial Original como recibido.',
					method: 'POST'
				});
			}
			 
		},
		failure: function (response){
			
			var title = 'ERROR';
			var msgError = 'Se ha producido un error al marcar el original del mandamiento.';
			var windError = createWindowInfo(title, msgError , gridId, front.globalVariables.ERROR);
			windError.show();
        			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al marcar el original del mandamiento.',
				method: 'POST'
			});

			return;	   
		}

	});	

}