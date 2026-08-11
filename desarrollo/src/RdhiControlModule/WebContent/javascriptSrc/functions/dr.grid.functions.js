/**
 * Clase para implementar las funciones que ser�n usadas a partir del grid de peticiones.
 */

function deleteSentRequestFromGrid(gridRow, topPanel){

	var requestNumber= gridRow.get('REQUEST_NUMBER');
	var warrantIdXml = gridRow.get('WARRANT_ID_XML');
	var warrantPkId = gridRow.get('WARRANT_PK_ID');
	var sentReqPkId = gridRow.get('SENT_REQUEST_PK_ID');

	//Comprobamos si la petici�n esta bloqueada por alg�n otro usuario mediante edici�n o a trav�s el m�dulo de mandamientos.
	getEditingUserWarrant(warrantPkId).then(
			function(editingUser){			
				if(editingUser===''){
					//Comprobamos si hay un usuario modificando la petici�n a borrar
					getEditingUserReq(requestNumber).then(
							function(editingUser){
								//Si no hay ningun usuario editando la peticion
								if(editingUser ===''){
									//comprobamos si la peticion en BBDD permite hacer el cambio
									getHiAReqStateDB(sentReqPkId).then(
											function(){
												deleteRequestByReqNumber(requestNumber).then(
														function (){
															var checkWarReq = Ext.MessageBox.wait('Comprobando las peticiones de mandamiento...');
															getWarrantRequests(warrantPkId).then(
																	function(numReq){
																		checkWarReq.close();
																		if(numReq == 0){
																			console.log('consultamos al usuario');

																			Ext.Msg.show({
																				title:'Confirmaci&oacute;n',
																				message: 'El mandamiento se ha quedado sin peticiones &iquest; Quiere borrar el mandamiento?',
																				buttons: Ext.Msg.YESNO,
																				icon: Ext.Msg.WARNING,
																				closable: false,
																				closeAction: 'destroy',
																				draggable: false,
																				constrain: true,
																				fn: function(button) {
																					if (button === 'yes') {
																						//
																						var deleteWarrantWaitWindow = Ext.MessageBox.wait('Procesando borrado del mandamiento ...');
																						//
																						console.log('borramos mandamiento');
																						//borramos el mandamiento
																						deleteWarrantPromise(warrantPkId).then(
																							function(){
																									var title = 'INFO';
																										var msgInfo=  'Se han borrado los registros correctamente';
																										var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.INFO);
																										windInfo.show();
																										//Recargamos el grid de peticiones
																										reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
																							}
																						)
																						deleteWarrantWaitWindow.close();

																					}else{

																						var title = 'INFO';
																						var msgInfo=  'Se han borrado los registros correctamente';
																						var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.INFO);
																						windInfo.show();
																						//Recargamos el grid de peticiones
																						reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
																					}
																				}
																			})
																		}else{
																			var title = 'ALERTA';
																			var msgInfo=  'Si era la ultima petici&oacute;n a confirmar, se enviar&aacute;n las peticiones del mandamiento.';
																			var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.WARNING);
																			windInfo.show();																			
																			//Si hay peticiones del mandamiento, habr� que enviarlas en caso de ser aplicable
																			sendPendingRequests(warrantIdXml, warrantPkId);																			
																			//Recargamos el grid de peticiones
																			reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);

																		}
																	},
																	function rejected(){
																		checkWarReq.close();
																		
																		var title = 'INFO';
																		var msgInfo=  'La petici&oacute;n ha sido borrada correctamente';
																		var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.INFO);
																		windInfo.show();
																		//Recargamos el grid de peticiones
																		reloadGridByCompId('rdhiGridId'+rdhi.globalVariables.formOrGrid);
																	}
															)
														}
												)
											}, function rejected(){

												var title = 'ALERTA';
												var msgInfo=  'No se puede eliminar la petici&oacute;n. Tiene un estado de monitorizaci&oacute;n que no permite que la petici&oacute;n sea eliminada';
												var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.WARNING);
												windInfo.show();
											}
									);
								}else{
									var title = 'ALERTA';
									var msgInfo=  'No se puede eliminar la petici&oacute;n. Est&aacute; siendo modificada por el usuario: ' +editingUser;
									var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.WARNING);
									windInfo.show();
								}

							}, function rejected(editingUser){
								console.log('Error reject getEditingUserReq');
								var title = 'ALERTA';
								var msgInfo=  'No se puede eliminar la petici&oacute;n. Est&aacute; siendo modificada por el usuario: ' +editingUser;
								var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.WARNING);
								windInfo.show();
							}
					);

				}else{
					var title = 'ALERTA';
					var msgInfo=  'No se puede eliminar la petici&oacute;n. Est&aacute; siendo modificada por el usuario: ' +editingUser;
					var windInfo = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.WARNING);
					windInfo.show();
				}

			}
			//Ambas opciones de manejo de rechazo de promesas son v�lidas
			//Pero el catch tambien captura los errores js, impidiendo que se muestren por consola.
			,function (errorMsg){
				var title = 'ERROR';
				var msgError=  'Se ha producido un error al intentar el borrado de la petici�n';
				var windError = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.ERROR);
				windError.show();
			}
	).catch(
			function (errorMsg){
				var title = 'ERROR';
				var msgError=  'Se ha producido un error al intentar el borrado de la petici�n';
				var windError = createWindowInfo(title, msgInfo ,  topPanel.id, front.globalVariables.ERROR);
				windError.show();
			});
}
