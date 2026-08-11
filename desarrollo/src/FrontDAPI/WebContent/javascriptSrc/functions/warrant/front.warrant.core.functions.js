/**
 * Funcion que comenzara la confirmacion de todos los Mandamientos seleccionados
 * 
 * @param warrantPkIdArray
 * @param userName
 * @param gridId
 * @returns
 */
function startWarrantConfirmation(warrantPkIdArray, userName, gridId){
	var startMsg = "*** Comienza la confirmacion de Mandamientos ***";
	callWritelogInfo(front.modules.warrant_module, startMsg, false);
	
	var userMsg = "";
			
	var warrantPkIdList = warrantPkIdArray.toString();
	var waitFileWindow = Ext.MessageBox.wait('Comprobando disponibilidad de los Mandamientos');
	
		//Comprobamos si los Mandamientos estan siendo editados por otro usuario, 
		//si no es asi se bloquean con el nombre del usuario que confirma
		getMultipleWarrantsEditingUser(warrantPkIdArray, userName).then(
 				//RESOLVE
 				function(lockedWarrants){
 					if(lockedWarrants == ""){
 						waitFileWindow.close();
 						
 						//Comienza la confirmacion de Mandamientos de HIA
 						warrantHiaConfirmation(warrantPkIdArray).then(
 								//RESOLVE
 								function(hiaCorrectMsg){
 									userMsg += hiaCorrectMsg;
 									
 									//Comienza la confirmacion de HI1
 									warrantHi1Confirmation(warrantPkIdArray).then(
 											//RESOLVE
 											function(hi1CorrectMsg){
 							 					var correctMsg = "*** Se ha completado satisfactoriamente la confirmacion de Mandamientos ***";
 							 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
 							 					
 							 					userMsg += hi1CorrectMsg;
 												userMsg += GlobalAux.warrantConfProMsg;
 							 					
 							 					GlobalAux.warrantConfProMsg = "";
 							 						
 												var title = 'INFO';
 							 					var windInfo = createWindowInfoOnGrid(title, userMsg , gridId, front.globalVariables.INFO);
 							 					windInfo.show();
 							 					
 												unlockWarrantsAfterConfirmation(warrantPkIdList, userName);
 											},
 											//REJECT
 											function(error){
 			 									var errorMsg = "ERROR en la confirmacion de Mandamientos -- "+error;
 			 									callWritelogError(front.modules.warrant_module, errorMsg, false);	
 			 									
 			 									var title = 'ERROR';
 			 				 					var msgError=  'Se ha producido un error durante la confirmaci&oacute;n de Mandamientos';
 			 				 					var windError = createWindowInfoOnGrid(title, msgError , gridId, front.globalVariables.ERROR);
 			 				 					windError.show();
 			 				 					
 			 				 					//Desbloqueamos los Mandamientos si se produce un error
 			 				 					unlockWarrantsAfterConfirmation(warrantPkIdList, userName);
 											}
 									);
 									
 								
 								},
 								//REJECT
 								function(error){
 									var errorMsg = "ERROR en la confirmacion de Mandamientos -- "+error;
 									callWritelogError(front.modules.warrant_module, errorMsg, false);	
 									
 									var title = 'ERROR';
 				 					var msgError=  'Se ha producido un error durante la confirmaci&oacute;n de Mandamientos';
 				 					var windError = createWindowInfo(title, msgError , gridId, front.globalVariables.ERROR);
 				 					windError.show();
 				 					
 				 					//Desbloqueamos los Mandamientos si se produce un error
 				 					unlockWarrantsAfterConfirmation(warrantPkIdList, userName);
 								}
 						);
 					}else{
 						    waitFileWindow.close();
 						    
        					var title = 'ALERTA';
        					var msgInfo=  'No se puede realizar esta acci&oacute;n. Los siguientes Mandamientos est&aacute;n siendo editados por otros usuarios: '+lockedWarrants;
        					var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.WARNING);
        					windInfo.show();
 					}
 				},
 				//REJECT
 				function(error){
 					waitFileWindow.close();
 					
 					var errorMsg = "ERROR en la confirmacion de Mandamientos -- "+error;
 					callWritelogError(front.modules.warrant_module, errorMsg, false);
 					
 					var title = 'ERROR';
 					var msgInfo=  'Se ha producido un error durante la confirmaci&oacute;n de Mandamientos';
 					var windInfo = createWindowInfo(title, msgInfo , gridId, front.globalVariables.ERROR);
 					windInfo.show();
 				}
 		);	
}





/**
 * Funcion que preguntara al usuario si quiere continuar con la confirmacion de Mandamientos
 * 
 * Adicionalmente tambien mostrara un mensaje si el usuario esta intentando confirmar peticiones 
 * sobre las que no tiene permiso de confirmacion
 * 
 * @param rows
 * @param gridId
 * @param userName
 * @returns
 */
function confirmWarrantConfirmation(rows, gridId, userName){
		var warrantPkIdArray = [];
 		
		//Recogemos en el array el id de los Mandamientos a confirmar
 		for(var i = 0; i < rows.length; i++){
 			warrantPkIdArray.push(rows[i].get('WARRANT_PK_ID'));
 		}
	
 	
	Ext.Msg.show({
		title:'Confirmaci&oacute;n de Mandamientos',
		message: '&iquest;Desea confirmar todas las peticiones de los Mandamientos seleccionados?',
		buttons: Ext.Msg.YESNO,
		icon: Ext.Msg.WARNING,
		closable: false,
		closeAction: 'destroy',
		draggable: false,
		constrain: true,
		renderTo: gridId,
		fn: function(button) {
			if (button === 'yes') {
				var hasIlc = false;
				var hasCd = false;
				
				//Comprobamos que tipos de peticiones contienen los Mandamientos seleccionados (CD, ILC)
				Ext.iterate(rows, function(row, index){
					var warrantTypeId = row.get("WARRANT_REQUEST_TYPE_ID");
					
					switch(warrantTypeId){
						case 1:   
							hasCd = true;
						break;
						
						case 2:   
							hasIlc = true;
						break;
						
						case 3:   
							hasCd = true;
							hasIlc = true;
						break;
					}
				});
				
				//Comprobamos si el usuario esta intentando confirmar alguna peticion sobre la que no tiene permisos de confirmacion
				//y mostramos el mensaje correspondiente
				if((hasCd && !ad.actionVariables.MJConfirmarPetCd) || (hasIlc && !ad.actionVariables.MJConfirmarPetIlc)){
					var windowMsg = "En los Mandamientos seleccionados existen peticiones sobre las que su usuario no tiene permisos de confirmaci&oacute;n."
						   + " Su usuario posee los siguientes permisos de confirmaci&oacuten: </br></br>";
	
					if(ad.actionVariables.MJConfirmarPetCd){
						windowMsg += "- Permisos de confirmaci&oacute;n para Conservaci&oacute;n de Datos </br>";
					}
					if(ad.actionVariables.MJConfirmarPetIlc){
						windowMsg += "- Permisos de confirmaci&oacute;n para Intervenci&oacute;n </br>";
					}
					
					windowMsg += "</br>&iquest;Desea continuar y confirmar &uacute;nicamente aquellas peticiones para las que tiene permisos?";
							
					Ext.Msg.show({
						title:'Permisos de Confirmaci&oacute;n',
						message: windowMsg,
						buttons: Ext.Msg.YESNO,
						icon: Ext.Msg.WARNING,
						closable: false,
						closeAction: 'destroy',
						draggable: false,
						constrain: true,
						renderTo: gridId,
						fn: function(button) {
							if (button === 'yes') {
								//Comenzamos la confirmacion de Mandamientos
								startWarrantConfirmation(warrantPkIdArray, userName, gridId);
							}
						}
					});
				}else{
					//Comenzamos la confirmacion de Mandamientos
					startWarrantConfirmation(warrantPkIdArray, userName, gridId);
				}						
			}
		}
	});
}




/**
 * Funcion para habilitar de nuevo los Mandamientos bloqueados durante la Confirmacion de Mandamientos
 * 
 * @param warrantPkIdList
 * @param userName
 * @returns
 */
function unlockWarrantsAfterConfirmation(warrantPkIdList, userName){
	
		Ext.Ajax.request({
			url : "/WarrantManagementModule/UnlockWarrants" ,
			method: 'POST',
			params: {
				warrant_pk_id_list: warrantPkIdList,
				user_name: userName
			},
			success: function(response){
				var json = doJSON(response.responseText);
				
				if(json.success){
					var correctMsg = "Se han desbloqueado todos los Mandamientos correctamente";
 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
				}else{
					var errorMsg = "Se han desbloqueado todos los Mandamientos correctamente";
					callWritelogError(front.modules.warrant_module, errorMsg, false);
				}
			},
			failure: function (response){
				var errorMsg = "Se ha producido un error en la llamada al servlet UnlockWarrants";
				callWritelogError(front.modules.warrant_module, errorMsg, false);
			}
		});
}