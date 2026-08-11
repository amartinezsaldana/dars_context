/**
 * Funcion que comprueba si el valor seleccionado del combo de csp pasado es una operadora
 * virtual o no.
 * @param cspCombo
 * @returns {Boolean}
 */
function checkCspsIsOMV(csp_standar_value){
	var isOmv = false;
	
	if(csp_standar_value == 0){
		isOmv = true;
	}
	return isOmv;
}


/**
 * Funcion que comprueba si el csp host de una operadora es FTE
 * @param cspAlias
 * @returns {Boolean}
 */
function checkIsOMVFte(cspAlias){
	var isOmvFte = false;
	
	if(cspAlias==='FTE'){
		isOmvFte = true;
	}
	return isOmvFte;
}

/**
 * funcion para comprobar si usar el combo de CSP simple o complejo.
 */
function checkUsingCombo(idCombo1, idCombo2){
	var varComboTocheck;
	
	if(Ext.getCmp(idCombo1).getSelectedRecord()!=null){
		varComboTocheck = Ext.getCmp(idCombo1);
	}else{
		varComboTocheck = Ext.getCmp(idCombo2);
	}
    	
	return varComboTocheck;
}

/**
 * funcion para comprobar si debemos deshabilitar el combo de LEAS en funcion de la organizacion y permisos de usuario 
 **/
function checkComboLeaEditable(){
	var userPerm = ad.actionVariables.MJVerComboSistema;
	var editable = true;
	
	//Si el usuario no tiene permisos
	if(!userPerm){
		editable = false;
	}
	return editable;
}


function loadLeaComboByUserGroup(comboLea){
	
		Ext.Ajax.request({
			 url : '/FrontDAPI/GetLeaFromUserGroup',
			 method: 'POST',
			 	params:{
			 		cod_grupo:  front.globalVariables.codGrupo
			 		//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			 		//cod_grupo:  front.globalVariables.adHierarchyNodeCode
			 	},
			 	success: function(response){
					var json = doJSON(response.responseText);
					if(json.success){
						var lea_alias = getParametro(json.parametros, "lea_alias");
						
						/*Si tenemos datos de lea en el directorio activo, los cargamos en el combo y verificamos
						con la configuracion del directorio activo si el usuario tiene permiso para editar o no el combo*/
						if(lea_alias.valor!='' && lea_alias.valor!=null){
							/*Cargamos el combo de leas y le asignamos el valor recuperado del directorio activo*/
							comboLea.store.load({
								callback : function(records, options, success) {
									comboLea.setValue(lea_alias.valor);
								}
							});							
	        				var comboIsEdit = checkComboLeaEditable();
	        				comboLea.setReadOnly(!comboIsEdit);
	        				comboLea.setEditable(comboIsEdit);
						}else{
							comboLea.store.load();
						}
						
					}else{
						Ext.Ajax.request({
							url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
							method: 'POST'
						});
					}

				},
				failure: function (response){							        			
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
						method: 'POST'
					});
				}
		});
		
		
}
/**
*funcion que carga el combo de leas mediante itemDown
*/
function loadLeaComboByUserGroupItemDown(comboLea){
	
	Ext.Ajax.request({
		 url : '/FrontDAPI/GetLeaFromUserGroup',
		 method: 'POST',
		 	params:{
		 		cod_grupo:  front.globalVariables.codGrupo
		 	},
		 	success: function(response){
				var json = doJSON(response.responseText);
				if(json.success){
					var lea_alias = getParametro(json.parametros, "lea_alias");
					
					/*Si tenemos datos de lea en el directorio activo, los cargamos en el combo y verificamos
					con la configuracion del directorio activo si el usuario tiene permiso para editar o no el combo*/
					if(lea_alias.valor!='' && lea_alias.valor!=null){
						/*Cargamos el combo de leas y le asignamos el valor recuperado del directorio activo*/
						comboLea.store.load({
							callback : function(records, options, success) {
								comboLea.setValue(lea_alias.valor);
							}
						});							
        				var comboIsEdit = checkComboLeaEditable();
        				comboLea.setReadOnly(!comboIsEdit);
        				comboLea.setEditable(comboIsEdit);
					}else{
						comboLea.store.load();
					}
					
				}else{
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
						method: 'POST'
					});
				}

			},
			failure: function (response){							        			
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al recuperar el lea_alias del grupo del usuario en el AD&audit=false',
					method: 'POST'
				});
			}
	});
	
	
}

/**
 * Funci�n que cambia el estado de la columna WARRANT_STATE_ID
 * @param warrantPkId
 * @param stateId
 */
function updateWarrantStateId(warrantPkId, stateId){
	
	Ext.Ajax.request({
		 url : '/FrontDAPI/UpdateWarrantState',
		 method: 'POST',
		 	params:{
		 		warrantPkId:  warrantPkId,
		 		stateId: stateId
		 	},
		 	success: function(response){
				var json = doJSON(response.responseText);
				if(json.success){
					Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Se ha cambiado el estado de la columna WARRANT_STATE_ID correctamente',
						method: 'POST'
					});
				}else{
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al cambiar el estado de la columna WARRANT_STATE_ID',
						method: 'POST'
					});
				}
			},
			failure: function (response){							        			
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al cambiar el estado de la columna WARRANT_STATE_ID',
					method: 'POST'
				});
			}
	});
	
}

/**
 * Funcion que cambia la columna de WARRANT_REQUEST_TYPE_ID
 * @param warrantPkId
 * @param requestTypeId
 */
function updateWarrantRequestTypeId(warrantPkId, moduleId){
	
	Ext.Ajax.request({
		 url : '/FrontDAPI/UpdateWarrantRequestType',
		 method: 'POST',
		 	params:{
		 		warrantPkId:  warrantPkId,
		 		moduleId: moduleId
		 	},
		 	success: function(response){
				var json = doJSON(response.responseText);
				if(json.success){
					Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Se ha cambiado el estado de la columna WARRANT_REQUEST_TYPE_ID correctamente',
						method: 'POST'
					});
				}else{
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR al cambiar el estado de la columna WARRANT_REQUEST_TYPE_ID',
						method: 'POST'
					});
				}
			},
			failure: function (response){							        			
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al cambiar el estado de la columna WARRANT_REQUEST_TYPE_ID',
					method: 'POST'
				});
			}
	});
	
}

/**
 * Funcion para borrar los adjuntos adiciones
 */
function callDeleteAttachmntServlet(attachId){
	
	Ext.Ajax.request({
		url: '/FrontDAPI/DeleteAttachmentsList',
		params: {
			attach_id: attachId
		},
		success: function(result, request) {
			var json = doJSON(result.responseText);
			if (json.success) {
				Ext.Ajax.request({
					url: 'WriteLog?error_info=info&mensaje=Se han eliminado correctamente los adjuntos asociados a las peticiones',
					method: 'POST'
				});
			}else{
				Ext.Ajax.request({
					url: 'WriteLog?error_info=error&mensaje=Error al eliminar los ficheros adjuntos',
					method: 'POST'
				});
			}
		},
		failure: function(result, request) {
			Ext.Ajax.request({
				url: 'WriteLog?error_info=error&mensaje=Error al eliminar los ficheros adjuntos',
				method: 'POST'
			});
		},
	});	
	
}


/**
 * Funcion para comprobar si deben eliminarse los adjuntos de las peticiones borradas del grid 
 */
function deleteAdditionalAttach(selection, store){
	var deleteAttachList = [];
	var exit;
	var pos;
	/*Comprobamos si hay alguna peticion que tenga el mismo adjunto que alguna de las que se van a eliminar*/
	for(var selectItems = 0; selectItems < selection.length; selectItems++){
		var attachmentToCheck = selection[selectItems].data.ADDITIONAL_ATTACHMENT_ID;
		
		if(attachmentToCheck!=0){
			deleteAttachList.push(selection[selectItems].data.ADDITIONAL_ATTACHMENT_ID);
			/*Inicializamos la variable con cada registro a eliminar*/
			exit = false;
			pos = 0;
			/*Si encontramos alguna coincidencia saldremos del bucle.*/
			while(pos<store.data.items.length && !exit ){
				var itemToCompare = store.data.items[pos];
				
				if(attachmentToCheck === itemToCompare.data.ADDITIONAL_ATTACHMENT_ID){
					/*Eliminamos el ultimo elemento de la lista, que sera el ultimo que hemos a�adido*/
					deleteAttachList.pop();
					exit = true;
				}
				pos++;
			}
		}
	}
	
	//Llamamos al servlet si tenemos adjuntos que eliminar
	/*Por cada id de adjunto realizamos una llamada al servlet*/
	deleteAttachList.forEach(callDeleteAttachmntServlet);
	
}

/*funcion para actualizar el estado de las peticiones del grid cuando son vistas por un administrador*/
function actualizarRdhiStatus(requestNumber, rdhiState){
	
		Ext.Ajax.request({
			url : "/RdhiControlModule/UpdateRequestRdhiState" ,
			method: 'POST',
			params: {
				request_number: requestNumber,
				rdhi_state: rdhiState
		    },
			success: function(response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=INFO estado actualizado',
					method: 'POST'
				}); 
			},
			failure: function (response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la petici&oacute;n&audit=false',
					method: 'POST'
				});  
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


/** 
 * Funcion para actualizar el estado de las peticiones del grid 
 * cuando son vistas por un administrador
 **/
function actualizarHi1State(hi1RequestId, hi1State){
	
		Ext.Ajax.request({
			url : "/Hi1ControlModule/UpdateRequestHi1State" ,
			method: 'POST',
			params: {
				hi1_state: hi1State,
				hi1RequestId: hi1RequestId
		    },
			success: function(response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=INFO estado actualizado',
					method: 'POST'
				}); 
			},
			failure: function (response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado HI1 de la peticion&audit=false',
					method: 'POST'
				});  
			}

		});
	
}

/*Funcion que comprueba el nombre del fichero de un mandamiento o el archivo adjunto*/
function validateFileName(nombreFichero){
	
	/*Ya que la funcion js -> 'include' no esta soportado en navegadores antiguos, es necesario modificarlo para
	 * usar el indexOf*/
	if (nombreFichero.split('.').length != 2 || nombreFichero.indexOf(' ') >=0){
		return false;
	}
	else{
   		return true;
	}
}

