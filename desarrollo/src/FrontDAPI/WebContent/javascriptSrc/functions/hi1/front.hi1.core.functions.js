/*
 * Clase que contiene todas las funciones relacionadas con al generacion de peticiones y mandamientos de Hi1
 * Nueva clase que hace uso de la tecnologia js de promesas
 * */

/**
 * Funcion para procesar el formulario de creacion de peticiones y crear el mandamiento y las peticiones en el sistema a partir de los datos.
Resumen de pasos de la generacion
	//Paso 1 creacion del mandamiento
	//Paso 2 creacion de la peticion (iteracion) A
	//Paso 3 comprobacion de casos especiales 
	//Paso 4 generacion de casos especiales A1,A2,A3
	//paso 4.1 mandamiento de la hija del caso especial
	//paso 4.2 peticion de la hija del caso especial
	//Paso 5 confirmacion de peticion y casos especiales(iteracion) (A)
	//Paso 6 llamada al servlet de la tarea periodica
 */
function processCreationForm(warrantFormPanel, idMainPanel, hi1RequestsGrid) {

	//Paso 1 creacion del mandamiento
	if (warrantFormPanel.isValid()) {
		var mainPanel = Ext.getCmp(idMainPanel);
		var gridHi1Store = hi1RequestsGrid.getStore();
		var checkLiidWindow = Ext.MessageBox.wait('Comprobando si alguno de los Liids introducidos ya existe...');
		
		iterateCheckLiidExists(gridHi1Store.getData().items, 0).then(
				//RESOLVE
				function(){
					checkLiidWindow.close();
					startCreationProcess(warrantFormPanel, idMainPanel, hi1RequestsGrid);
				},
				//REJECT
				function(errorMsg){
					checkLiidWindow.close();
					
					var title = 'ERROR';
					var windInfo = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
					windInfo.show();
				}
		);
	} else {
		var title = 'INFO';
		var msgInfo = 'El formulario no es v&aacute;lido. Revise los datos introducidos';
		var windInfo = createWindowInfo(title, msgInfo, idMainPanel, front.globalVariables.INFO);
		windInfo.show();
	}
};


/**
 * Funcion que recorre los records de una store comprobando si existe alguno de los Liids intoducidos
 * 
 * @param recordArray
 * @param index
 * @returns
 */
function iterateCheckLiidExists(recordArray, index){
	var record = recordArray[index];
	
	return new Promise(function(resolve, reject){
		checkLiidExists(record.data.MANUAL_LIID).then(
				//RESOLVE
				function(){
					index++;
					
					if(index < recordArray.length){
						 resolve(iterateCheckLiidExists(recordArray, index));
					}else{
						resolve();
					}
				},
				//REJECT
				function(errorMsg){
					reject(errorMsg);
				}
		);
	});
}


/**
 * Funcion que comprueba si el Liid introducido ya existe
 * 
 * @param manualLiid
 * @returns
 */
function checkLiidExists(manualLiid){
	return new Promise(function (resolve, reject) {
		Ext.Ajax.request({
			url: '/Hi1ControlModule/CheckLiidExists',
			submitEmptyText: false,
			method: 'POST',
			params: {
				'manual_liid': manualLiid,
			},
			success: function (result, request) {
				var json = doJSON(result.responseText);
				if (json.success) {
					var liidExists = getParametro(json.parametros, 'liidExists').valor;
				
					if(liidExists == "true"){
						reject("El Liid "+manualLiid+" ya existe");
					}else{
						resolve();
					}			
				} else {
					callWritelogError(front.modules.front_dapi, 'Se ha producido un error al intentar comprobar la existencia del Liid', false);
					reject("Se ha producido un error al intentar comprobar la existencia del Liid");
				}
			},
			failure: function (result, request) {
				callWritelogError(front.modules.front_dapi, 'Error al intentar conectar con el servlet CheckLiidExists', false);
				reject("Error en la comprobacion del Liid");
			}
		});
	});
}



function startCreationProcess(warrantFormPanel, idMainPanel, hi1RequestsGrid){
	var gridHi1Store = hi1RequestsGrid.getStore();
	var warrantWindow = Ext.MessageBox.wait('Guardando mandamiento...');

	//Obtenemos el cspsId del mandamiento
	var cspId = warrantFormPanel.down('*[id$=_idComboCSPWarrant]').value;
	var userCodGrupo = warrantFormPanel.down('*[id$=_idComboUserGroupsWarrant]').value;
	

	//Obtenemos los datos del mandamiento del formulario
	getWarrantFormData(warrantFormPanel, 0).then(								
			function (warrantFields) {
				//Generamos el mandamiento
				warrantData = warrantFields[0].data;
				frontSaveWarrant(warrantData , 0).then(
						function(warrantPkId){
							//Paso 2 creacion de la peticion (iteracion) A
							//Inicializamos los parametros.
							var hi1RootId = 0;
							var index = 0;
							//Lista para almacenar las peticiones generadas
							var resultIdList = [];
							warrantWindow.close();
							var requestWindow = Ext.MessageBox.wait('Guardando peticiones...');
							iterateSaveHi1Request(gridHi1Store, warrantPkId, cspId, userCodGrupo, hi1RootId, index, resultIdList).then(
									function (hi1IdList) {

										//Hacemos una copia de las peticiones para un posible rollback
										var rollbackList = [];
										rollbackList = hi1IdList.slice();
										//Si el usuario tiene permiso para confirmar generaremos sus peticiones hijas y adem�ss confirmaremos todas.
										if (ad.actionVariables.MJConfirmarPetIlc){

											//Lista para almacenar las peticiones generadas
											var auxResultList = [];
											var initIndex = 0;
											//cerramos la ventana
											requestWindow.close();
											var reqCasesWindow = Ext.MessageBox.wait('Guardando casos especiales de peticiones...');
											//Por cada peticion creada, comprobaremos si tiene casos especiales y de tenerlos generaremos nuevo mandamiento+peticion por cada CSP del caso especial								
											//iterateSpecialCases(hi1IdList, warrantPkId, warrantFormPanel, idMainPanel , userCodGrupo ,gridHi1Store , initIndex ,auxResultList).then(
											iterateSpecialCases(hi1IdList, warrantPkId, warrantData, idMainPanel , userCodGrupo ,gridHi1Store , initIndex ,auxResultList).then(
													function(pendingRequestList){

														reqCasesWindow.close();
														var generationWindow = Ext.MessageBox.wait('Generando los ficheros de las peticiones...');
														iterateGenerationHi1XmlAPI(pendingRequestList).then(
																function(/* Parametro a definir  */){															
																	generationWindow.close();
																	reloadHi1MainFormPanel(idMainPanel);
																	var title = 'INFO';
																	var msgInfo = 'Se han generado las peticiones correctamente.';
																	var windInfo = createWindowInfo(title, msgInfo , idMainPanel, front.globalVariables.INFO);
																	windInfo.show();
																}
																//).catch(function(error){
																//Alternativa al catch
																,function(error) {
																	generationWindow.close();
																	var title = 'ERROR';
																	errorMsg = 'Error al generar los ficheros de las peticiones. Intente confirmarlas de nuevo';
																	var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
																	windError.show();
																});

													}	
											//).catch(function(error){
											,function(error){													
												reqCasesWindow.close();
												//Borraremos las peticiones adicionales creadas y dejaremos el estado de la peticion padre como pendiente.													
												callWritelogError(front.modules.front_dapi, 'Error al comprobar los casos especiales de la peticion', false);
												
												//Limpiamos el formulario ya que las peticiones padres se deberian de haber generado
												reloadHi1MainFormPanel(idMainPanel);													
												var title = 'ERROR';
												var errorMsg = 'Se ha producido un error al generar las peticiones, pruebe a confirmarlas de nuevo y si el problema persiste contacte con el equipo de soporte.';
												var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
												windError.show();
												
												//ROLLBACK PETICIONES HIJAS BORRADO MANDAMIENTO + PETICIONES HIJAS Y ESTADO PADRE RESTAURADO 
												//Borramos las peticiones hijas
												rollbackGenerationXmlAPI(rollbackList);
											});
										}
										//Si el usuario no tiene permisos para generar las peticiones, mostraremos mensaje de finalizacion y limpiaremos el formulario.
										else{
											requestWindow.close();												
											//Se han enviado todas las peticiones					
											var title = 'INFO';
											var msgInfo = 'Se han guardado todas las peticiones correctamente.';
											var windInfo = createWindowInfo(title, msgInfo , idMainPanel, front.globalVariables.INFO);
											windInfo.show();
											//Limpiar Formulario
											reloadHi1MainFormPanel(idMainPanel);
										}
									}
							).catch(
									function (errorMsg){
										requestWindow.close();
										var title = 'ERROR';
										errorMsg = 'error al guardar la lista de peticiones.';
										var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
										windError.show();
										//Realizamos el rollback del mandamiento y sus peticiones
										rollbackCreation(warrantPkId);
									});
						}
				).catch(
						function (msgError) {
							warrantWindow.close();
							var title = 'ERROR';
							var windError = createWindowInfo(title, msgError, idMainPanel, front.globalVariables.ERROR);
							windError.show();
						});
			}
	).catch(
			function (msgError) {
				warrantWindow.close();
				var title = 'ERROR';
				var windError = createWindowInfo(title, msgError, idMainPanel, front.globalVariables.ERROR);
				windError.show();
			});
}



/**
 * Funcion para procesar una lista de peticiones y añadirlas a un mandamiento
 * Iteraremos las peticiones del store para insertarlas en la BBDD
 * @returns
 */
function processAddHi1Request(warrantFormPanel, idMainPanel, hi1RequestsGrid,/**/ warrantPkId, cspId, userCodGrupo, prefixId){
	var mainPanel = Ext.getCmp(idMainPanel);

	getWarrantFormData(warrantFormPanel, 0).then(								
			function (warrantFields) {
				//Generamos el mandamiento
				warrantData = warrantFields[0].data;
				var gridHi1Store = hi1RequestsGrid.getStore();
				var hi1RootId = 0;
				var index = 0;
				var rollbackIdList = [];
				
				//Lista para almacenar las peticiones generadas
				var resultIdList = [];
				var requestWindow = Ext.MessageBox.wait('Creando nuevas peticiones para mandamiento');
				iterateSaveHi1Request(gridHi1Store, warrantPkId, cspId, userCodGrupo, hi1RootId, index, resultIdList).then(
						function (hi1IdList) {
							
							//Si el usuario tiene permiso para confirmar
							if (ad.actionVariables.MJConfirmarPetIlc){
								//Lista para almacenar las peticiones generadas
								var auxResultList = [];								
								//Guardamos las peticiones en la lista auxiliar //usamos la funcin slice apra hacer una copia, no una referencia
								rollbackIdList = hi1IdList.slice();
								var initIndex = 0;
								requestWindow.close();
								var reqCasesWindow = Ext.MessageBox.wait('Guardando casos especiales de peticiones...');
								//Por cada peticion creada, comprobaremos si tiene casos especiales y de tenerlos generaremos nuevo mandamiento+peticion por cada CSP del caso especial								
								//iterateSpecialCases(hi1IdList, warrantPkId, warrantFormPanel, idMainPanel , userCodGrupo ,gridHi1Store , initIndex ,auxResultList).then(
								iterateSpecialCases(hi1IdList, warrantPkId, warrantData, idMainPanel , userCodGrupo ,gridHi1Store , initIndex ,auxResultList).then(
										function(pendingRequestList){
											reqCasesWindow.close();
											var generationWindow = Ext.MessageBox.wait('Generando los ficheros de las peticiones...');
											iterateGenerationHi1XmlAPI(pendingRequestList).then(
													function(/* Parametro a definir  */){
														generationWindow.close();
														var title = 'INFO';
														var msgInfo = 'Se han generado las peticiones correctamente.';
														var windInfo = createWindowInfo(title, msgInfo , idMainPanel, front.globalVariables.INFO);
														windInfo.show();
														//Limpiamos el Formulario de peticiones
														reloadHi1MainFormPanelForWarrantModule(prefixId);
													}
													//).catch(function(error){
													,function(error){		
														generationWindow.close();
														
														//Si falla la generacion de peticiones, hacemos rollback del estado, para que el usuario pueda volver a confirmarlas
														reloadHi1MainFormPanelForWarrantModule(prefixId);
														var title = 'ERROR';
														var errorMsg = 'Se ha producido un error al generar las peticiones, pruebe a confirmarlas de nuevo y si el problema persiste contacte con el equipo de soporte.';
														var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
														windError.show();
														
														//BORRAMOS LAS PETICIONES HIJAS Y LOS MANDAMIENTOS HIJOS DE AQUELLAS PETICIONES QUE NO HAYAN SIDO ENVIADAS 
														rollbackGenerationXmlAPI(rollbackIdList);
													});

										}	
								).catch(
										function(error){
											reqCasesWindow.close();
											//Borraremos de BBDD unicamente las peticiones de la lista
											rollbackAddHi1APIReq(rollbackIdList); 
											var title = 'ERROR';
											var errorMsg = 'Error al guardar las peticiones.';
											var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
											windError.show();
										});
							}else{
								requestWindow.close();
								//Se han enviado todas las peticiones					
								var title = 'INFO';
								var msgInfo = 'Se han guardado todas las peticiones correctamente.';
								var windInfo = createWindowInfo(title, msgInfo , idMainPanel, front.globalVariables.INFO);
								windInfo.show();
								//Limpiamos el Formulario de peticiones
								reloadHi1MainFormPanelForWarrantModule(prefixId);
							}
						}
				).catch(
						function (errorMsg){
							requestWindow.close();
							var title = 'ERROR';
							errorMsg = 'error al guardar la lista de peticiones.';
							var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
							windError.show();
						});

			}).catch(
					function (errorMsg){
						requestWindow.close();
						var title = 'ERROR';
						errorMsg = 'error al guardar la lista de peticiones.';
						var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
						windError.show();
					});
}


/**
 * Funcion para crear nuevas peticiones y mandamientos a partir de las peticiones de un mandamiento ya existente en el sistema
 * @returns
 */
function processCopyHi1Form(warrantStore, idMainPanel){

	//Lanzamos la promesa
	copyHi1Warrants(warrantStore, idMainPanel).then(
			function(){
				//recargamos los campos del formulario y los
				var title = 'INFO';
				var msgInfo = 'Se han copiado los mandamientos y las peticiones correctamente.';
				var windInfo = createWindowInfo(title, msgInfo , idMainPanel, front.globalVariables.INFO);
				windInfo.show();
				
			}, function(error){
				
				var title = 'ERROR';
				var errorMsg = 'Error al copiar los mandamientos y peticiones.';
				var windError = createWindowInfo(title, errorMsg, idMainPanel, front.globalVariables.ERROR);
				windError.show();
			}
	)
}




/**************** Funciones para la generacion/confirmacion desde modulo de mandamiento **************************/
/**Funciones para ejecutar desde el modulo de mandamientos*/

/**API**/
/**
 * Funcion para generar las peticiones confirmadas desde la ventana de informacion de peticion del modulo de mandamientos
 * @param hi1ReqPkId
 * @param topPanel -> panel sobre el que se renderizará la ventana de informacion
 * @param hi1GridId -> grid en caso de que haya que recargarlo
 * @returns
 */
function confirmHi1RequestAPIFromWarrantModule(hi1ReqPkId, topPanel, hi1GridId){
	
	//Comprobaremos si tiene casos especiales y de tenerlos generaremos nuevo mandamiento+peticion por cada CSP del caso especial
	//1. getSpecialCases
	//2. getRequestData
	//3. getwarrantData
	//4. iterateCspList

	var reqWindow = Ext.MessageBox.wait('Generando el XML de la peticion...');
	getSpecialCases(hi1ReqPkId).then(
			function (cspList){
				//Lista de peticiones vacia para a�adir las peticiones a generar
				var resultIdList = [];
				resultIdList.push(hi1ReqPkId);
				/**
				 * Si la peticion tiene casos especiales, generaremos sus hijas y luego confirmaremos todas
				 * */
				if(cspList.length>0){
					//Recuperamos los datos necesarios de la peticion padre
					loadILCReqDataFromPkId(hi1ReqPkId).then(
							function(reqRecord){
								//Recuperamos los datos necesarios del mandamiento de la peticion padre
								loadWarrantDataProm(reqRecord.WARRANT_ID).then(
										function(warrantRecord){
											//Es necesario parsear la fecha del mandamiento antes de crear las peticiones.
											warrantRecord.WARRANT_DOCUMENT_DATE = Ext.Date.parse(warrantRecord.WARRANT_DOCUMENT_DATE, "YmdHis*");									
											//resultIdList.push(hi1ReqPkId);
											//Preparamos la lista para hacer rollback en caso de fallar al generar las hijas											
											var rollbackIdList = [];
											rollbackIdList.push(hi1ReqPkId);
											
											//Iteramos por la lista de csps de la peticion	
											var auxChildIdList = [];											
											//iterateCspList(cspList, warrantRecord, topPanel.id, reqRecord.WARRANT_ID, reqRecord.COD_GRUPO, hi1ReqPkId, reqRecord, auxChildIdList).then(
											iterateCspList(cspList, warrantRecord, reqRecord.WARRANT_ID, reqRecord.COD_GRUPO, hi1ReqPkId, reqRecord, auxChildIdList).then(
													function(childPkIdList){
														//concatenamos las peticiones
														resultIdList = resultIdList.concat(childPkIdList);
														//Generamos el XML de la peticion y sus hijas (contenido de resultIdList)
														callGenerateReqXml(resultIdList, topPanel, hi1GridId, reqWindow);

													}, function (error){
														reqWindow.close();														
														var title = 'ERROR';
														var msgError = 'Error al confirmar la peticion, intentelo de nuevo';
														var windError = createWindowInfoOnWindow(title, msgError , topPanel.id, front.globalVariables.ERROR, hi1GridId);
														windError.show();
														
														callWritelogError(front.modules.front_dapi, 'Error al procesar los csps para casos especiales de hi1 - func -> iterateCspList()', false);
														//BORRAMOS LAS PETICIONES HIJAS Y LOS MANDAMIENTOS HIJOS DE AQUELLAS PETICIONES QUE NO HAYAN SIDO ENVIADAS 
														rollbackGenerationXmlAPI(rollbackIdList);
													}
											);

										},
										//Reject de la promesa
										function(error){
											reqWindow.close();
											var title = 'ERROR';
											var msgError = 'Error al confirmar la peticion, intentelo de nuevo';
											var windError = createWindowInfoOnWindow(title, msgError , topPanel.id, front.globalVariables.ERROR, hi1GridId);
											windError.show();
											callWritelogError(front.modules.front_dapi, 'Error al recuperar los datos del mandamiento para confirmar una petici�n con casos especiales - func -> loadWarrantDataProm()', false);
										}
								);
							},
							//Reject de la promesa
							function(error){
								reqWindow.close();
								var title = 'ERROR';
								var msgError = 'Error al confirmar la peticion, intentelo de nuevo';
								var windError = createWindowInfoOnWindow(title, msgError , topPanel.id, front.globalVariables.ERROR, hi1GridId);
								windError.show();
								callWritelogError(front.modules.front_dapi, 'Error al recuperar los datos de la peticion al confirmarla con casos especiales - func -> loadILCReqDataFromPkId()', false);
							}
					)

				}else{
					//Generamos el XML de la peticion ya que no tiene casos especiales (resultIdList solo tiene un valor)
					callGenerateReqXml(resultIdList, topPanel, hi1GridId, reqWindow);
				}	

			}, function(error){
				reqWindow.close();
				var title = 'ERROR';
				var msgError = 'Error al confirmar la peticion, intentelo de nuevo';
				var windError = createWindowInfoOnWindow(title, msgError , topPanel.id, front.globalVariables.ERROR, hi1GridId);
				windError.show();
				callWritelogError(front.modules.front_dapi, 'Error al recuperar los CSPS de casos especiales de la API Hi1 - func -> getSpecialCases()', false);				
			});
}

/**
 * Funcion que encapsula la generacion de XML
 * @param hi1IdList
 * @param topPanel
 * @param hi1GridId
 * @param tempWindow
 * @returns
 */
function callGenerateReqXml(hi1IdList, topPanel, hi1GridId, progressWindow){
	
	var rollbackIdList = [];
	//Hacemos una copia de la lista de peticiones a hacer rollback
	rollbackIdList = hi1IdList.slice();
	//Procesamos las peticiones de la lista para generar su XML
	iterateGenerationHi1XmlAPI(hi1IdList).then(
			function(fileName){
				//cerramos la ventana de progreso
				progressWindow.close();
				//Recargamos el grid
				Ext.getCmp(hi1GridId).store.load();
				var title = 'INFO';
				var msgInfo = 'Se ha generado correctamente la peticion.';
				var windInfo = createWindowInfoOnWindow(title, msgInfo , topPanel.id, front.globalVariables.INFO, hi1GridId)
				windInfo.show();
			},
			function(error) {
				//cerramos la ventana de progreso
				progressWindow.close();		
				var title = 'ERROR';
				var msgError = 'Error al confirmar la peticion, intentelo de nuevo, si el problema persiste contacte al equipo de soporte.';
				var windError = createWindowInfoOnWindow(title, msgError , topPanel.id, front.globalVariables.ERROR, hi1GridId);
				windError.show();
				
				//BORRAMOS LAS PETICIONES HIJAS Y LOS MANDAMIENTOS HIJOS DE AQUELLAS PETICIONES QUE NO HAYAN SIDO ENVIADAS 
				rollbackGenerationXmlAPI(rollbackIdList);
			});
}


/**
 * Funcion para generar las peticiones de una lista desde el modulo de mandamientos.
 * @param selections
 * @param topPanel
 * @param hi1GridId
 * @returns
 */
function confirmSelectedHi1ReqListAPIFromWarrantModule(selections, topPanel, hi1GridId){

	var reqWindow = Ext.MessageBox.wait('Generando la peticion...');
	//Iteramos por cada una de las peticiones seleccionadas
	var initialIndex = 0;

	generateHi1ReqListAPI(selections ,initialIndex).then(
			function(fileName){
				reqWindow.close();
				var title = 'INFO';
				var msgInfo = 'Se han generado correctamente las peticiones seleccionadas.';
				var windInfo = createWindowInfo(title, msgInfo , topPanel.id, front.globalVariables.INFO)
				windInfo.show();
				reloadGridByComponentId(hi1GridId);

			}, function (Error){
				reqWindow.close();
				var title = 'ERROR';
				var msgError = 'Error al confirmar la peticion, intentelo de nuevo';
				var windError = createWindowInfo(title, msgError , topPanel.id, front.globalVariables.ERROR);
				windError.show();
				reloadGridByComponentId(hi1GridId);
			});
}


/***GENERICAS****/
/**
 * Funcion para generar una peticion confirmada, en esta comprobacion se realizara la comprobacion necesaria para 
 * ejecutar la generacion del XML del modo API o UNIDIRECIONAL (GAITA)
 * @param isAPI
 * @param selectedGridItem
 * @param topPanel
 * @param hi1GridId
 * @returns
 */
function confirmHi1RequestFromWarrant(isAPI, hi1RequestPkId, topPanel, hi1GridId){

	if(isAPI === 'true'){												
		//Confirmamos una unica peticion MODO API
		confirmHi1RequestAPIFromWarrantModule(hi1RequestPkId, topPanel, hi1GridId);
	}else if(isAPI === 'false'){
		//Generaremos los XML para modo GAITA sin insertar los casos especiales en la BBDD
		confirmRequestHI1(hi1RequestPkId, topPanel.id, hi1GridId);
	}
}


/**
 * Funcion para confirmar y generar una peticion desde el grid de peticiones de HI1 de la vista de mandamiento judicial.
 * @param isAPI
 * @param warrantPkId
 * @param selections
 * @param topPanel
 * @param hi1GridId
 * @returns
 */
function confirmHi1RequestListFromWarrant(isAPI, warrantPkId, selections, topPanel, hi1GridId /*....params....*/){

	if(isAPI === 'true'){												
		//Confirmamos una unica peticion MODO API
		//confirmSelectedHi1ReqListAPIFromWarrantModule(selections, topPanel, hi1GridId);
		confirmSelectedHi1ReqListAPIFromWarrantModule(selections, topPanel, hi1GridId, warrantPkId);
	}else if(isAPI === 'false'){
		//Generaremos los XML para modo GAITA sin insertar los casos especiales en la BBDD
		confirmListRequestsHI1(warrantPkId, selections, topPanel.id, hi1GridId);
	}

}



/*******************Funciones para tareas periodicas**************************/

/**
 * funcion para inicializar el envio de los ficheros xml generados
 * @returns
 */
function resetPeriodicalHI1Api() {
	// LLAMADA AL RESET de la tarea periodica encargada de enviar los archivos
	Ext.Ajax.request({
		url: '/PeriodicalFileRelocator/ResetPeriodicalSendFileApi',
		method: 'POST',
		timeout: 90000,
		success: function (result, request) {
			var json = doJSON(result.responseText);
			if (json.success) {
				callWritelogInfo(front.modules.front_dapi, 'Se ha reiniciado la tarea de envio de ficheros de API', false);
			} else {
				error = true;
				callWritelogError(front.modules.front_dapi, 'Ha habido un error al reiniciar el envio de ficheros', false);
			}
		},
		failure: function (result, request) {
			error = true;
			callWritelogError(front.modules.front_dapi, 'Ha habido un error al llamar a ResetPeriodicalSendFileApi', false);
		}
	});
}



/*******************/

/**
 * Funcion que itera entre las peticiones de HI1 de los Mandamientos y realiza su confirmacion
 * 
 * @param index
 * @param warrantPkIdArray
 * @returns
 */
function iterateConfirmHi1RequestsFromWarrantPkIdArray(index, warrantPkIdArray){
	
	return new Promise(function(resolve, reject){
		getHi1RequestsFromWarrantPkIdArray(index, warrantPkIdArray).then(
				//RESOLVE
				function(hi1RequestPkIdList){				
					if(hi1RequestPkIdList.length == 0){						
						if(index < warrantPkIdArray.length-1){
							var newIndex = index + 1;
							resolve(iterateConfirmHi1RequestsFromWarrantPkIdArray(newIndex, warrantPkIdArray));
						}else{
							resolve();
						}
					}else{		
						var hi1RequestPkIdArray = hi1RequestPkIdList.split(",");
						
						iterateConfirmHi1Request(0, hi1RequestPkIdArray).then(
								//RESOLVE
								function(){
									if(index < warrantPkIdArray.length-1){
										var newIndex = index + 1;
										resolve(iterateConfirmHi1RequestsFromWarrantPkIdArray(newIndex, warrantPkIdArray));
									}else{					 					
										resolve();
									}
								},
								//REJECT
								function(error){								
									rollbackHi1Requests(hi1RequestPkIdList);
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
 * Funcion que devuelve una lista con las peticiones de HI1 del Mandamiento en el que se encuentre el indice
 * 
 * @param index
 * @param warrantPkIdArray
 * @returns
 */
function getHi1RequestsFromWarrantPkIdArray(index, warrantPkIdArray){
	
	return new Promise(function(resolve, reject){
		getHi1RequestsFromWarrant(warrantPkIdArray[index]).then(
				//RESOLVE
				function(hi1RequestPkIdList){
					resolve(hi1RequestPkIdList);
				},
				//REJECT
				function(error){
					reject(error);
				}
		);
	});
}



/**
 * Funcion que devolvera al estado inicial a cada peticion de HI1 de la lista
 * 
 * @param hi1RequestPkIdList
 * @returns
 */
function rollbackHi1Requests(hi1RequestPkIdList){
	
		Ext.Ajax.request({
			url : '/Hi1ControlModule/RollbackHi1Requests',
			method: 'POST',
			params:{
				hi1_request_pk_id_list: hi1RequestPkIdList
			},
			success: function (result,request) {
			  var json = doJSON(result.responseText);
			  if(json.success) {
				  var correctMsg = "Se ha realizado con exito el rollback de las peticiones de HI1";
				  callWritelogInfo(front.modules.warrant_module, correctMsg, false);
			  }else{
				  var errorMsg = "Se ha producido un error al realizar el rollback de las peticiones de HI1";
				  callWritelogError(front.modules.warrant_module, errorMsg, false);
			  } 
	    	},
		 	failure: function (result,request) {	
				 var errorMsg = "Se ha producido un error en la llamada al servlet RollbackHi1Requests";
				 callWritelogError(front.modules.warrant_module, errorMsg, false);
			}
		});
}
