/*
 * Formas de hacer un catch para promesas:
 * 
 * promise.then(function(ok), function(error));
 * promise.then(function(ok)).catch(function(error));
 * promise.then(function(ok))['catch'](function(error));
 */

/**
 * funcion para guardar una lista de peticiones
 * @returns
 */
function iterateSaveHi1Request(store, warrantId, cspId, userCodGrupo, hi1RootId, index, /*necesario para la recursividad*/ resultIdList) {

	var record = store.getAt(index);
	//Iteramos de forma recursiva usando el index por cada record del store para insertar en la BBDD
	return new Promise(function (resolve, reject) {

		//SaveHi1RequestsAPI(record, warrantId, cspId, userCodGrupo, hi1RootId).then(
		SaveHi1RequestsAPI(record.data, warrantId, cspId, userCodGrupo, hi1RootId).then(
				function(hi1PkId) {
					length = store.data.length-1;
					//A�adimos la peticion insertada a la lista
					resultIdList.push(hi1PkId);
					if (index < length) {
						//incrementamos el indice
						newIndex = index+1;
						//Resolvemos esta promesa y lanzamos una nueva que sera ella misma (asi recurrentemente hasta procesar todos los registros del store)
						resolve( iterateSaveHi1Request(store, warrantId, cspId, userCodGrupo, hi1RootId, newIndex, resultIdList) );
					}else{
						resolve(resultIdList);
					}
				}
				//).catch(
						,function (result) {
							//Hacemos rollback de las peticiones insertadas, informaremos la usuario de que se ha producido un error para
							//que vuelva a intentar generarlas.
							reject('Error al crear las peticiones');
						});
	});
}
/******************/


//Modulo de paso 2
/**
 * funcion para guardar una peticion // RECORDATA debe ser un objeto json
 * @param record
 * @param warrantId
 * @param cspId
 * @param hi1RootId
 * @returns
 */
function SaveHi1RequestsAPI(recordData, warrantId, cspId, userCodGrupo, hi1RootId) {

	//--Usaremos el usuario conectado si es una peticion nueva o copia 
	//--o el usuario que venga como par�metro en caso de generacion de hijas	
	var userParam = front.globalVariables.connectedUserName;
	if(hi1RootId != null && hi1RootId != 0){
		if(recordData.USER_NAME != null && recordData.USER_NAME != '' && recordData.USER_NAME != undefined){
			userParam = recordData.USER_NAME
		}
	}	
	
	return new Promise(function (resolve, reject) {
		//llamada a SaveHi1Request, por defecto si no se le indica HI1_ROOT_ID
		Ext.Ajax.request({
			url: '/FrontDAPI/SaveHi1Request',
			submitEmptyText: false,
			method: 'POST',
			params: {
				'START_DATE': recordData.START_DATE,
				'END_DATE': recordData.END_DATE,
				'START_HOUR': recordData.START_HOUR,
				'END_HOUR': recordData.END_HOUR,
				'CSP_ID': cspId,
				'CODIGO_GRUPO': userCodGrupo,
				//'CONNECTED_USER_NAME': front.globalVariables.connectedUserName,
				//FIXME cambiar el nombre del par�metro
				//No es siempre el usuario conectado 
				'CONNECTED_USER_NAME': userParam,
				'USER_ROLE_NAME': front.globalVariables.userRoleName,
				'WARRANT_ID_HIDDEN': warrantId,
				'COMMENTS_TO_CSP': recordData.COMMENTS_TO_CSP,
				'COMMENTS_TO_ADMIN': recordData.COMMENTS_TO_ADMIN,
				'HI1_REQUEST_TYPE_ID': recordData.HI1_REQUEST_TYPE_ID,
				'INTERCEPTION_MODE_ID': recordData.INTERCEPTION_MODE_ID,
				'INTERCEPTION_CRITERIA_ID': recordData.INTERCEPTION_CRITERIA_ID,
				'HI1_PRIORITY_ID': recordData.HI1_PRIORITY_ID,
				'HI1_DELIVERY_AUDIO_TYPE_ID': recordData.HI1_DELIVERY_AUDIO_TYPE_ID,
				'INPUT_FIELD_VALUE': recordData.INPUT_FIELD_VALUE,
				'NETWORK_ID': recordData.NETWORK_ID,
				'COUNTRY_ID': recordData.COUNTRY_ID,
				'LIID_FORMAT': recordData.LIID_FORMAT,
				'MANUAL_LIID': recordData.MANUAL_LIID,
				'NIV': recordData.NIV,
				//TODO revisar la utilizaci�n del paso de parametros. deberia ser el grupo seleccionado y no el de la sesi�n del usuario
				//user_HNode_PkId: front.globalVariables.adHierarchyNodeId,
				//Por defecto deberia venir el valor 0
				'HI1_ROOT_ID': hi1RootId
			},
			success: function (result, request) {
				var json = doJSON(result.responseText);
				if (json.success) {

					hi1RequestId = getParametro(json.parametros, 'hi1RequestId').valor;
					//hi1RequestsData.push(getParametro(json.parametros, 'hi1RequestId').valor);
					//Auditamos la accion de CREAR una petici�n	de HI1
					callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.generateReq);
					callWritelogInfo(front.modules.front_dapi, 'INFO La peticion con id: ' + hi1RequestId + ' se ha guardado correctamente', false);

					//Finalizamos la ejecucion de la promesa					
					resolve(hi1RequestId);
				} else {

					callWritelogError(front.modules.front_dapi, 'INFO La peticion no se ha guardado correctamente', false);
					//Devolvemos el error de la promesa
					reject('error al guardar la peticion en BBDD');
				}
			},
			failure: function (result, request) {

				callWritelogError(front.modules.front_dapi, 'INFO La peticion no se ha guardado correctamente', false);
				//Devolvemos el error de la promesa
				reject('error al guardar la peticion en BBDD');
			}
		});
	});
}


/**
 * funcion para generar el XML de las peticiones de la lista
 * @param hi1ReqIdList
 * @returns
 */
function iterateGenerationHi1XmlAPI(hi1ReqIdList){

	return new Promise(function(resolve, reject){
		//Recuperamos el primer registro de la lista
		//Con el shift, recogemos y eliminamos un elemento de la lista
		hi1RequestPkId = hi1ReqIdList.shift();
		generateHi1XmlAPI(hi1RequestPkId).then(
				function(generatedFileName){
					//Si aun quedan elementos en la lista
					if(hi1ReqIdList.length>0){
						resolve( iterateGenerationHi1XmlAPI(hi1ReqIdList) );
					}else{
						resolve(generatedFileName);
					}
				}
				//).catch(function(hi1PkId){					
				,function(hi1PkId){
					reject('error al confirmar las peticiciones');
				});
	});
};


/**
 * Funcion para iterar sobre una lista de peticiones, para confirmarlas a ellas y a sus hijas
 * @param hi1ReqPkId
 * @param topPanel
 * @param hi1GridId
 * @returns
 */
function generateHi1ReqListAPI(selections, index){

	return new Promise(function(resolve, reject){

		var recordData = selections[index].data;
		var hi1ReqPkId = recordData.HI1_REQUEST_PK_ID;

		//1. getSpecialCases
		//2. getRequestData
		//3. getwarrantData
		//4. iterateCspList

		getSpecialCases(hi1ReqPkId).then(
				function (cspList){
					//Creamos la lista inicial con la peticion padre
					var resultIdList = [];
					//A�adimos la peticion padre a la lista de peticiones a procesar
					resultIdList.push(hi1ReqPkId);
					//Preparamos la lista para hacer rollback en caso de fallar al generar las hijas
					var rollbackIdList = [];
					rollbackIdList.push(hi1ReqPkId);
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
//												var resultIdList = [];
//												resultIdList.push(hi1ReqPkId);
												//Iteramos por la lista de csps de la peticion	
												var auxChildIdList = [];											
												//iterateCspList(cspList, warrantRecord, topPanel.id, reqRecord.WARRANT_ID, reqRecord.COD_GRUPO, hi1ReqPkId, reqRecord, auxChildIdList).then(
												iterateCspList(cspList, warrantRecord, reqRecord.WARRANT_ID, reqRecord.COD_GRUPO, hi1ReqPkId, reqRecord, auxChildIdList).then(
														function(childPkIdList){
															//concatenamos las peticiones
															resultIdList = resultIdList.concat(childPkIdList);
															//Generamos el XML de la peticion y sus hijas (contenido de resultIdList)
															//callGenerateReqXml(resultIdList, topPanel, hi1GridId, reqWindow);
															//Generamos todas las peticiones de la lista
															iterateGenerationHi1XmlAPI(resultIdList).then(
																	function(fileName){
																		length = selections.length-1;
																		//comprobamos si es necesario volver a iterar
																		if (index < length) {
																			incIndx = index+1;
																			resolve( generateHi1ReqListAPI(selections, incIndx) );
																		}else{
																			resolve('Iteracion completada correctamente');
																		}
																	},
																	function(error) {
																		callWritelogError(front.modules.front_dapi, 'Error al confirmar la peticion con id: '+ hi1ReqPkId, false);																		
																		//BORRAMOS LAS PETICIONES HIJAS Y LOS MANDAMIENTOS HIJOS DE AQUELLAS PETICIONES QUE NO HAYAN SIDO ENVIADAS 
																		rollbackGenerationXmlAPI(rollbackIdList);
																		reject('Error al confirmar la peticion con id: '+hi1ReqPkId);
																	});

															//Reject de la promesa
														}, function (error){	
															//BORRAMOS LAS PETICIONES HIJAS Y LOS MANDAMIENTOS HIJOS DE AQUELLAS PETICIONES QUE NO HAYAN SIDO ENVIADAS 
															rollbackGenerationXmlAPI(rollbackIdList);

															callWritelogError(front.modules.front_dapi, 'Error al procesar los csps para casos especiales de hi1 - func -> iterateCspList()', false);
															reject('Error al confirmar la peticion con id: '+hi1ReqPkId);
														}
												);

											},
											//Reject de la promesa
											function(error){
												callWritelogError(front.modules.front_dapi, 'Error al recuperar los datos del mandamiento para confirmar una petici�n con casos especiales - func -> loadWarrantDataProm()', false);
												reject('Error al confirmar la peticion con id: '+hi1ReqPkId);
											}
									);
								},
								//Reject de la promesa
								function(error){
									callWritelogError(front.modules.front_dapi, 'Error al recuperar los datos de la peticion al confirmarla con casos especiales - func -> loadILCReqDataFromPkId()', false);
									reject('Error al confirmar la peticion con id: '+hi1ReqPkId);
								}
						)

					}else{
						//Generamos el XML de la peticion ya que no tiene casos especiales (resultIdList solo tiene un valor)
						iterateGenerationHi1XmlAPI(resultIdList).then(
								function(fileName){
									length = selections.length-1;
									//comprobamos si es necesario volver a iterar
									if (index < length) {
										incIndx = index+1;
										resolve( generateHi1ReqListAPI(selections, incIndx) );
									}else{
										resolve('Iteracion completada correctamente');
									}
								},
								function(error) {
									callWritelogError(front.modules.front_dapi, 'Error al confirmar la peticion con id: '+ hi1ReqPkId, false);
									//BORRAMOS LAS PETICIONES HIJAS Y LOS MANDAMIENTOS HIJOS DE AQUELLAS PETICIONES QUE NO HAYAN SIDO ENVIADAS 
									rollbackGenerationXmlAPI(rollbackIdList);
									reject('Error al confirmar la peticion con id: '+hi1ReqPkId);
								});
						//callGenerateReqXml(resultIdList, topPanel, hi1GridId, reqWindow);
					}	

				}, function(error){
					callWritelogError(front.modules.front_dapi, 'Error al recuperar los CSPS de casos especiales de la API Hi1 - func -> getSpecialCases()', false);
					reject('Error al confirmar la peticion con id: '+hi1ReqPkId);
				});


	});
}



/**
 * Funcion para confirmar una unica peticion y generar el XML de la misma
 * @returns
 */
function generateHi1XmlAPI(hi1RequestPkId) {

	return new Promise(function (resolve, reject) {
		Ext.Ajax.request({
//			url: '/Hi1ControlModule/SendAPIHi1FileRequest',
			url: '/Hi1ControlModule/GenerateHi1File',
			method: 'POST',
			waitMsg: 'Generando Archivo...',
			timeout: 90000,
			params: {
				hi1_request_id: hi1RequestPkId
			},
			success: function (result, request) {
				var json = doJSON(result.responseText);
				if (json.success) {
//					var ficheroGenerado = getParametro(json.parametros, "generatedFile");
					
					//Auditamos la confirmacion
					callAuditConfirmHi1(hi1RequestPkId);
					
//					//Se escribe en los logs
//					callWritelogInfo(front.modules.front_dapi, 'Se ha generado el archivo ' + ficheroGenerado + 'correctamente', false);
					resetPeriodicalHI1Api();

					//Devolvemos el nombre del fichero generado, al ser un objecto json, tendremos que devolver el valor del objeto, que será el nombre
					resolve("");
				}
				else {
					callWritelogError(front.modules.front_dapi, 'Error al generar el archivo', false);
					reject("Error al confirmar las peticiones, intentelo de nuevo mas tarde o contacte con el equipo de soporte");
				}
			},
			failure: function (result, request) {
				callWritelogError(front.modules.front_dapi, 'Error al generar el archivo -- failure', false);
				reject("Error al confirmar las peticiones, intentelo de nuevo mas tarde o contacte con el equipo de soporte");
			}			
		})
	})
}


/**
 * Funcion que inserta la confirmacion de una peticion en la tabla de Auditoria dependiendo del tipo de peticion
 * 
 * @param hi1RequestPkId
 * @returns
 */
function callAuditConfirmHi1(hi1RequestPkId){
	
	Ext.Ajax.request({
		url: '/Hi1ControlModule/GetHi1FileType',
		method: 'POST',
		params: {
			hi1_request_pk_id: hi1RequestPkId
		},
		success: function (result, request) {
			var json = doJSON(result.responseText);
			if (json.success) {
				var hi1FileType = parseInt(getParametro(json.parametros, "hi1_file_type").valor);
				
				switch(hi1FileType){
					case 1:	callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmReq); break;
					case 2:	callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmPro); break;
					case 3:	callAuditILCModule(hi1RequestPkId, front.audit.actions.ILCmodule.confirmCes); break;
				}
			}
			else {
				callWritelogError(front.modules.front_dapi, 'Error al recuperar el tipo de peticion HI1', false);
			}
		},
		failure: function (result, request) {
			callWritelogError(front.modules.front_dapi, 'Error al conectar con el servlet GetHi1FileType', false);
		}			
	});
}


/****************** BLOQUE DE CASOS ESPECIALES *************************/
/**
 * Funcion para procesar los casos especiales y generar las peticiones de ellos.
 * @param hi1IdList
 * @returns
 */
function iterateSpecialCases(hi1IdList, rootWarrantPkId, warrantData, idMainPanel, userCodGrupo, gridHi1Store, storeIndex, resultList){

	//El record siempre estará en la posicion anterior a la longitud de la lista - lista longitud 1 - index 0
	var record = gridHi1Store.getAt(storeIndex);
	//Con el shift, recogemos y eliminamos un elemento de la lista
	rootPkId = hi1IdList.shift();
	//A�adimos la padre a la lista de procesadas
	resultList.push(rootPkId);
	return new Promise(function (resolve, reject) {
		//Comprobamos los casos especiales
		//Obtenemos la lista de csps para la peticion
		getSpecialCases(rootPkId).then(
				function (cspList){
					//Si hay casos especiales
					if(cspList.length>0){
						//Iteramos por la lista de csps de la peticion	
						var auxChildIdList = [];						

						//iterateCspList(cspList, warrantFormPanel, idMainPanel, rootWarrantPkId, userCodGrupo, rootPkId, record, auxChildIdList).then(
						//iterateCspList(cspList, warrantData, idMainPanel, rootWarrantPkId, userCodGrupo, rootPkId, record, auxChildIdList).then(
						iterateCspList(cspList, warrantData, rootWarrantPkId, userCodGrupo, rootPkId, record.data, auxChildIdList).then(
								function(childPkIdList){
									//concatenamos las peticiones
									resultList = resultList.concat(childPkIdList);
									//Si aun quedan peticiones por procesar.
									if(hi1IdList.length>0){
										storeIndex = storeIndex+1;
										//resolve(iterateSpecialCases(hi1IdList, rootWarrantPkId, warrantFormPanel, idMainPanel, userCodGrupo, gridHi1Store ,/*+1*/storeIndex, resultList));
										resolve(iterateSpecialCases(hi1IdList, rootWarrantPkId, warrantData, idMainPanel, userCodGrupo, gridHi1Store ,storeIndex, resultList));
									}else{
										//A�adimos a la lista final las hijas generadas para el padre
										resolve(resultList);
									}							
								}
						//)
						//.catch(
							,function(error){
							callWritelogError(front.modules.front_dapi, 'Error al procesar los csps para casos especiales de hi1 - func -> iterateCspList()', false);
							reject('error en el iterateCspList');
						});
					}else{
						if(hi1IdList.length>0){
							storeIndex = storeIndex+1;
							//resolve(iterateSpecialCases(hi1IdList, rootWarrantPkId, warrantFormPanel, idMainPanel, userCodGrupo, gridHi1Store ,/*+1*/storeIndex, resultList));
							resolve(iterateSpecialCases(hi1IdList, rootWarrantPkId, warrantData, idMainPanel, userCodGrupo, gridHi1Store ,storeIndex, resultList));
						}else{
							//A�adimos a la lista final las hijas generadas para el padre
							resolve(resultList);
						}	
					}					
				}
				//)
				//.catch(function(error){
				,function(error){
					callWritelogError(front.modules.front_dapi, 'Error al recuperar los CSPS de casos especiales de la API Hi1 - func -> getSpecialCases()', false);
					reject('error en el getSpecialCases - ');
				})
		//
	})
}


/**
 * Promesa para recuperar la lista de peticiones hija de una peticion de hi1
 * @param hi1PkId
 * @returns
 */
function getReqChilds(hi1PkIdParam){

	return new Promise(function (resolve, reject) {
		Ext.Ajax.request({
			url : "/FrontDAPI/CheckIfContainHi1Children" ,
			method: 'POST',
			params: {
				hi1PkId: hi1PkIdParam
			},
			success: function(response){
				var json = doJSON(response.responseText);
				if(json.success){														
					callWritelogInfo(front.modules.front_dapi, 'Se ha llamado al servlet CheckIfContainHi1Children correctamente' , false);

					if(getParametro(json.parametros, "jsonHi1Children") != null && getParametro(json.parametros, "jsonHi1Children") != 'undefined'){
						var jsonHi1Children = getParametro(json.parametros, "jsonHi1Children").valor;
						var parseJsonList = JSON.parse(jsonHi1Children);

						Hi1ChildrenList = parseJsonList.hi1PkIdChildrenList;
						resolve(Hi1ChildrenList);
					}else{
						//Nos aseguramos de devolver una lista vacia
						var Hi1ChildrenList = [];
						resolve(Hi1ChildrenList);
					}					

				}else{
					callWritelogError(front.modules.front_dapi, 'ERROR al llamar al servlet CheckIfContainHi1Children '+liid , false);
					reject('Error al comprobar las peticiones hijas de una peticion');
				}
			},
			failure: function (response){
				callWritelogError(front.modules.front_dapi, 'ERROR al comprobar si la peticion contiene hijas -- func getReqChilds() '+liid , false);
				reject('Error al comprobar las peticiones hijas de una peticion');
			}
		})	
	});
}


/**
 * 
 * @param cspList
 * @param warrantFormPanel
 * @param idMainPanel
 * @param rootWarrantPkId
 * @param userCodGrupo
 * @param hi1RootId
 * @returns
 */
function iterateCspList(cspList, warrantData, rootWarrantPkId, userCodGrupo, hi1RootId, recordData, auxChildIdList){

	//Elimina el primer elemento de la lista
	//Con el shift, recogemos y eliminamos un elemento de la lista
	childCspId = cspList.shift();
	return new Promise(function (resolve, reject) {
		//Sustituimos el CSP del mandamiento
		warrantData.CSP_ID = childCspId;
		frontSaveWarrant(warrantData, rootWarrantPkId).then(
				function (childWarrantPkId) {
					//Paso 2 creacion de la peticion (iteracion) A
					var index = 0;
					//Crearemos las peticiones de una en una e iteraremos sobre la funcion para ir generando todas
					SaveHi1RequestsAPI(recordData, childWarrantPkId, childCspId, userCodGrupo, hi1RootId).then(
							function (hi1PkId){
								//Anadimos la peticion hija
								auxChildIdList.push(hi1PkId);
								if(cspList.length>0){
									//Iteramos para crear un mandamieento y peticion nueva para otra operadora
									//resolve(iterateCspList(cspList, warrantFormPanel, idMainPanel, rootWarrantPkId, userCodGrupo, hi1RootId, recordData, auxChildIdList));
									resolve(iterateCspList(cspList, warrantData, rootWarrantPkId, userCodGrupo, hi1RootId, recordData, auxChildIdList));
								}else{
									resolve(auxChildIdList);
								}
							}
							//.catch(function (error){
							,function (error){
								//Hacemos rollback de todo lo que este relacionado con el mandamiento padre
								//rollbackCreation(rootWarrantPkId);
								callWritelogError(front.modules.front_dapi, 'Error al crear un nueva peticion hija en modo API', false);
								reject('Error al crear una nueva peticion');
							});
				}

				//
				//.catch(function (error){
				,function (error){
					callWritelogError(front.modules.front_dapi, 'Error al crear un nuevo mandamiento hijo en modo API', false);
					reject('Error al crear un nuevo mandamiento');
				})
				//
	});
}

/**
 * Funcion para recuperar los casos especiales de una peticion de la BBDD.
 * @param hi1RequestId
 * @returns
 */
function getSpecialCases(hi1RequestId) {
//	Iniciamos la promesa
	return new Promise(function (resolve, reject) {
//		devolvemos los csps que se deben de procesar
//		comprobamos si es un caso especial para llamar a generar hijas o no
		Ext.Ajax.request({
			url: '/FrontDAPI/CheckSpecialCaseApiHi1',
			method: 'POST',
			waitMsg: 'Comprobando casos especiales...',
			timeout: 90000,
			params: {
				hi1PkId: hi1RequestId
			},
			success: function (result, request) {
				var json = doJSON(result.responseText);
				if (json.success) {
					var jsonListaCsps = getParametro(json.parametros, "jsonCspsList").valor;
//					conseguimos la lista de csps para generar las hijas con esos csps
					listaCsps = JSON.parse(jsonListaCsps);
					listaCsps = listaCsps.cspIdList;
//					terminamos la promesa y devolvemos la lista de csps de los casos especiales.
					resolve(listaCsps);
				}else{
					reject('Error al comprobar los casos especiales 1');
					callWritelogError(front.modules.front_dapi, 'Error al recuperar los CSPS de casos especiales de la API Hi1', false);
				}
			},
			failure: function (result, request) {				
//				rechazamos la promesa / por lo que se procesaa con el reject
				callWritelogError(front.modules.front_dapi, 'Error al recuperar los CSPS de casos especiales de la API Hi1', false);
				reject('Error al comprobar los casos especiales 2');
			}
		});
//		Fin de la promesa	
	});
//	}
}	
/*******************FIN DE BLOQUE DE CASOS ESPECIALES************************/


/**********COPIA DE PETICIONES**************/
/**
 * Funcion para copiar un mandamiento y sus peticiones, pero con un nuevo adjunto y CSP
 * @param warrantStore
 * @param hi1RequestStore
 * @param warrantStoreIndex
 * @returns
 */
function copyHi1Warrants(warrantStore , idMainPanel){

	return new Promise(function (resolve, reject) {

		//Inicializamos los parametros necesarios para pasar a las funciones internas
		var warrantRootId = 0;
		var hi1RootId = 0;
		var index = 0;	
		var spCasesIndex = 0;
		
		var mainPanel = Ext.getCmp(idMainPanel);

		//Recuperamos los datos del mandamiento del registro del store.
		//Recuperaremos el primer registro siempre, ya que conforme iteremos y generemos un mandamiento y sus peticiones, lo borraremos de la lista
		var warrantData = warrantStore.getAt(0).data;
		//Lista de ids de las peticiones que tenemos que copiar
		//warrantStore[0].data.hi1_pk_ids
		//Recuperamos una copia de la lista para no modificar los registros del store
		var hi1IdList = warrantData.hi1_pk_ids.slice();
		var warrantWindow = Ext.MessageBox.wait('Guardando mandamiento...');
		frontSaveWarrant(warrantData, warrantRootId).then(
				//frontSaveWarrant(warrantRecord, warrantRootId).then(
				function (warrantPkId) {
					var auxStore = Ext.create('Ext.data.Store',{} );
					iterateGetRequestDataFromList(hi1IdList, auxStore).then(
							function(hi1RequestStore){
								//Paso 2 creacion de la peticion (iteracion) A				
								//Lista para almacenar las peticiones generadas
								var resultIdList = [];
								warrantWindow.close();
								var requestWindow = Ext.MessageBox.wait('Copiando peticiones...');
								//iterateSaveHi1Request(gridHi1Store, warrantPkId, cspId, userCodGrupo, hi1RootId, index, resultIdList).then(
								var userCodGrupo = warrantData.Group;
								//var userCodGrupo = warrantData.COD_GRUPO;
								var cspId = warrantData.CSP_ID;

								iterateSaveHi1Request(hi1RequestStore, warrantPkId, cspId, userCodGrupo, hi1RootId, index, resultIdList).then(
										function (hi1IdList) {

											//Hacemos una copia de las peticiones para un posible rollback
											var rollbackList = [];
											rollbackList = hi1IdList.slice();

											//Si el usuario tiene permiso para confirmar generaremos los casos especiales si corresponde y luego confirmaremos todas las peticiones.
											if (ad.actionVariables.MJConfirmarPetIlc){ 
												//Lista para almacenar las peticiones generadas
												var auxResultList = [];
												var spCasesIndex = 0;
												requestWindow.close();
												var reqCasesWindow = Ext.MessageBox.wait('Guardando casos especiales de peticiones...');
												//Por cada peticion creada, comprobaremos si tiene casos especiales y de tenerlos generaremos nuevo mandamiento+peticion por cada CSP del caso especial											
												iterateSpecialCases(hi1IdList, warrantPkId, warrantData, idMainPanel , userCodGrupo ,hi1RequestStore , spCasesIndex ,auxResultList).then(
														function(pendingRequestList){

															reqCasesWindow.close();
															var generationWindow = Ext.MessageBox.wait('Generando los ficheros de las peticiones...');
															iterateGenerationHi1XmlAPI(pendingRequestList).then(
																	function(/* Parametro a definir  */){															

																		/*****************************/
																		//eliminamos el registro procesado del store de mandamientos.
																		generationWindow.close();
																		warrantStore.removeAt(0);
																		//Si quedan mandamientos en el store del grid procesaremos de nuevo
																		if (warrantStore.data.length > 0) {															
																			//Resolvemos esta promesa y lanzamos una nueva que sera ella misma (asi recurrentemente hasta procesar todos los registros del store)
																			resolve( copyHi1Warrants(warrantStore, idMainPanel ) );

																		}else{
																			//Resolvemos la promesa
																			resolve('Se ha generado correctamente el mandamiento y las peticiones');
																		}
																		/*****************************/
																	}
																	//).catch(function(error){
																	//Alternativa al catch
																	,function(error) {
																		//BORRAMOS LAS PETICIONES HIJAS Y LOS MANDAMIENTOS HIJOS DE AQUELLAS PETICIONES QUE NO HAYAN SIDO ENVIADAS 
																		rollbackGenerationXmlAPI(rollbackList);
																		generationWindow.close();
																		reject('Error al generar los ficheros de las peticiones. Intente confirmarlas de nuevo');
																	});

														}	
														//).catch( function(error) {
														,function(error) {
															reqCasesWindow.close();
															
															rollbackGenerationXmlAPI(rollbackList);
															callWritelogError(front.modules.front_dapi, 'Error al comprobar los casos especiales de la peticion', false);									
															reject('Error al guardar la lista de peticiones');
														});
											}else{
												/*****************************/
												requestWindow.close();
												warrantStore.removeAt(0);
												if (warrantStore.data.length > 0) {
													//Resolvemos esta promesa y lanzamos una nueva que sera ella misma (asi recurrentemente hasta procesar todos los registros del store)
													resolve( copyHi1Warrants(warrantStore, idMainPanel ) );
												}else{
													resolve('Se ha copiado correctamente el mandamiento y las peticiones');
												}
												/*****************************/
											}
										}

								).catch(function (errorMsg){
									requestWindow.close();
									rollbackCreation(warrantPkId);
									reject('Error al guardar la lista de peticiones');
								});
							}
					).catch(function(error){
						warrantWindow.close();
						rollbackCreation(warrantPkId);
						reject('Error al copiar las peticiones');
					});
				}
		).catch(function(error){
			warrantWindow.close();
			reject('Error en la copia de mandamientos');
		})
	});

}

/**
 * Funcion para cargar los datos de una peticion de HI1
 * @param hi1ReqPkId
 * @returns
 */
function loadILCReqDataFromPkId(hi1ReqPkId){

	return new Promise(function (resolve, reject) {
		Ext.Ajax.request({
			url : '/Hi1ControlModule/LoadILCReqData',
			method: 'POST',
			params: {
				'hi1_Req_PkId' : hi1ReqPkId,
			},
			timeout: 90000,
			success: function (result,request)
			{
				var json = JSON.parse(result.responseText);

				if(json.success)
				{
					//Devolvemos un record con los datos de la peticion recuperados de la BBDD
					//var data = JSON.parse(getParametro(json.parametros, "Hi1Request").valor);
					//Convertimos el json recibido a un objeto dataModel
					var model = Ext.decode(getParametro(json.parametros, "Hi1Request").valor);
					model.START_DATE = Ext.Date.format(Ext.Date.parse(model.START_DATE, "YmdHis*"), "d/m/Y");
					model.START_HOUR = Ext.Date.format(Ext.Date.parse(model.START_HOUR, "YmdHis*"), "H:i:s");
					model.END_DATE = Ext.Date.format(Ext.Date.parse(model.END_DATE, "YmdHis*"), "d/m/Y");
					model.END_HOUR =  Ext.Date.format(Ext.Date.parse(model.END_HOUR, "YmdHis*"),  "H:i:s");
					
					callWritelogInfo(front.modules.front_dapi, '-- Datos de la peticion '+hi1ReqPkId+ ' recuperados correctamente', false);
					//resolve(data);
					//Devolvemos un modelo de datos de ExtJs
					resolve(model);
				}else{
					callWritelogInfo(front.modules.front_dapi, '-- Error al recuperar los datos de la peticion', false);
					reject('Error al recuperar los datos de la peticion de la BBDD con id: '+hi1ReqPkId);
				}
			},
			failure: function(form, action) {	
				callWritelogError(front.modules.front_dapi, '-- Error en la llamada al servlet LoadILCReqData', false);
				reject('Error al recuperar los datos de la peticion de la BBDD con id'+hi1ReqPkId);
			}
		});
	});
}


/**
 * funcion para recuperar en un objeto record, los datos de una peticion a partir de su PK_ID
 * para la copia de peticiones
 * @param hi1ReqPkId
 * @returns
 */
function getReqDataILCByIdPromise(hi1ReqPkId){

	return new Promise(function (resolve, reject) {
		Ext.Ajax.request({
			url : '/Hi1ControlModule/LoadHi1RequestCopyData',
			method: 'POST',
			params: {
				'hi1RequestPkId' : hi1ReqPkId,
			},
			timeout: 90000,
			success: function (result,request)
			{
				var json = JSON.parse(result.responseText);

				if(json.success)
				{
					//Devolvemos un record con los datos de la peticion recuperados de la BBDD
					var data = JSON.parse(getParametro(json.parametros, "Hi1Request").valor);
					
					//Mapeamos los datos en el modelo para a�adirlo al store
					var model = Ext.create('front.hi1AuxModel', {
						COMMENTS_TO_ADMIN: data.COMMENTS_TO_ADMIN,
						COUNTRY_ID: data.COUNTRY_ID,
						CSP_MESSAGE: data.CSP_MESSAGE,
						DELIVERY_AUDIO_TYPE_ID: data.DELIVERY_AUDIO_TYPE_ID,
						START_DATE: Ext.Date.format(Ext.Date.parse(data.START_DATE, "YmdHis*"), "d/m/Y") ,
						START_HOUR: Ext.Date.format(Ext.Date.parse(data.START_HOUR, "YmdHis*"), "H:i:s"),
						END_DATE: Ext.Date.format(Ext.Date.parse(data.END_DATE, "YmdHis*"), "d/m/Y"),
						END_HOUR:  Ext.Date.format(Ext.Date.parse(data.END_HOUR, "YmdHis*"),  "H:i:s"),
						HI1_PRIORITY_ID: data.HI1_PRIORITY_ID,
						HI1_REQUEST_PK_ID: data.HI1_REQUEST_PK_ID,
						HI1_REQUEST_TYPE_ID: data.HI1_REQUEST_TYPE_ID,
						INPUT_FIELD_VALUE: data.INPUT_FIELD_VALUE,
						INTERCEPTION_CRITERIA_ID: data.INTERCEPTION_CRITERIA_ID,
						INTERCEPTION_MODE_ID: data.INTERCEPTION_MODE_ID,
						LIID: data.LIID,
						NETWORK_ID: data.NETWORK_ID
					});
					
					callWritelogInfo(front.modules.front_dapi, '-- Datos de la peticion recuperados correctamente', false);
					//resolve(data);
					//Devolvemos un modelo de datos de ExtJs
					resolve(model);
				}else{
					callWritelogInfo(front.modules.front_dapi, '-- Error al recuperar los datos de la peticion', false);
					reject('Error al recuperar los datos de la peticion a copiar');
				}
			},
			failure: function(form, action) {	
				callWritelogError(front.modules.front_dapi, '-- Error en la llamada al servlet LoadHi1RequestCopyData', false);
				reject('Error al recuperar los datos de la peticion a copiar');
			}
		});
	});
}


/**
 * funcion para recuperar los datos de todas las peticiones de la lista a copiar y devolver los record precargados en un store de ExtJs
 * @param hi1PkIdList
 * @param hi1AuxStore
 * @returns
 */
function iterateGetRequestDataFromList(hi1PkIdList, hi1AuxStore){

	return new Promise(function (resolve, reject) {

		var hi1ReqPkId = hi1PkIdList.shift();
		//Recuperamos los datos de la peticion
		getReqDataILCByIdPromise(hi1ReqPkId).then(
				function(record){
					
					//A�adimos el record al store
					hi1AuxStore.insert(0, record);

					if(hi1PkIdList.length > 0){
						resolve( iterateGetRequestDataFromList(hi1PkIdList, hi1AuxStore) );
					}else{
						//Devolvemos el store con los datos de las peticiones recuperadas
						resolve(hi1AuxStore);
					}
				}
		).catch(
				function(error){
					callWritelogError(front.modules.front_dapi, '-- Error al recuperar los datos de la peticion a copiar', false);
					reject('Error al recuperar los datos de las peticiones');
				});
	});
}


/************************ FUNCIONES DE ROLLBACK ********************************************/
//Se hara rollback siempre que haya un error en el manejo de peticiones.
/**
 * funcion para hacer rollback de las peticiones a partir del pkId del mandamiento padre tenga o no hijas
 * 
 * @param warrantPkId
 */
function rollbackCreation(warrantPkId) {
	//Siempre tendremos que devolver una promesa
	Ext.Ajax.request({
		url: '/FrontDAPI/RollbackCreationHi1API',
		method: 'POST',
		params: {
			warrantId: warrantPkId
		},
		success: function (result) {
			var json = doJSON(result.responseText);
			if (json.success) {
				callWritelogError(front.modules.front_dapi, '-- Se han eliminado correctamente las peticiones de Hi1 procedentes del ROLLBACK', false);
			}
		},
		failure: function (result) {
			callWritelogError(front.modules.front_dapi, '-- ERROR en la llamada RollbackCreationHi1API', false);
		}
	});
}


/**
 * funcion para borrar las peticiones a�adidas a un mandamiento en caso de error.
 * @param hi1IdList
 * @returns
 */
function rollbackAddHi1APIReq(hi1IdList){

	Ext.Ajax.request({
		url: '/FrontDAPI/RollbackAddReqHi1API',
		method: 'POST',
		params: {
			hi1List: hi1IdList
		},
		success: function (result) {
			var json = doJSON(result.responseText);
			if (json.success) {
				callWritelogError(front.modules.front_dapi, '-- Se han eliminado correctamente las peticiones de Hi1 procedentes del ROLLBACK', false);
			}
		},
		failure: function (result) {
			callWritelogError(front.modules.front_dapi, '-- ERROR en la llamada RollbackCreationHi1API', false);
		}
	});
}


/**
 * funcion para realizar el rollback al producirse un error en la generacion de peticiones, incluyendo sus hijas.
 * Se devolver� la peticion y todas las que cuelguen del mismo root id al estado inicial.
 * @returns
 */
function rollbackGenerationXmlAPI(hi1IdList){

	Ext.Ajax.request({
		url: '/FrontDAPI/RollBackGenAPI',
		method: 'POST',
		params: {
			hi1List: hi1IdList
		},
		success: function (result) {
			var json = doJSON(result.responseText);
			if (json.success) {
				callWritelogError(front.modules.front_dapi, '-- Se actualizado correctamente las peticiones de Hi1 para hacer rollback de la generacion del XML de las hijas', false);
			}
		},
		failure: function (result) {
			callWritelogError(front.modules.front_dapi, '-- ERROR en la llamada RollBackGenAPI', false);
		}
	});
}



/*****************************/

/**
 * Funcion que confirma si existe un cese previamente confirmado para este LIID
 * 
 * @param hi1RequestLiid
 * @returns
 */
function checkHi1CessationConfirmed(hi1RequestLiid){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
			url : "/FrontDAPI/CheckIfCeseExist" ,
			method: 'POST',
			params: {
				liid: hi1RequestLiid,
				caso: 2 
		    },
			success: function(response){
				var json = doJSON(response.responseText);
				if(json.success){	
 					var correctMsg = "Se ha comprobado correctamente si existe un cese para el LIID: "+hi1RequestLiid;
 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
 					
					ceseExist = getParametro(json.parametros, "ceseExist").valor;	
					resolve(ceseExist);
				}else{
 					var errorMsg = "Se ha producido un error al comprobar si existe un cese confirmado para el LIID: "+hi1RequestLiid;
 					reject(errorMsg);
				}
			},
			failure: function (response){
				reject("Se ha producido un error en la llamada al servlet CheckIfCeseExist");
			}
		});
	});
}



/**
 * Funcion que devuelve el LIID de una peticion de HI1
 * 
 * @param hi1RequestPkId
 * @returns
 */
function getHi1Liid(hi1RequestPkId){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
 			url : "/Hi1ControlModule/GetHi1Liid" ,
 			method: 'POST',
 			params: {
 				hi1_request_pk_id: hi1RequestPkId
 			},
 			success: function(response){
 				var json = doJSON(response.responseText);
 				
 				if(json.success){
 					var correctMsg = "Se ha recuperado con exito el LIID de la peticion HI1 con id: "+hi1RequestPkId;
 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
 					
 					var hi1RequestLiid = getParametro(json.parametros, "hi1_request_liid").valor;
 					
 					if(hi1RequestLiid.length == 0){
 						reject("Se ha devuelto un LIID vacio paara la peticion con id: "+hi1RequestPkId);
 					}else{
 						resolve(hi1RequestLiid);
 					}
 				}else{
 					var errorMsg = "Se ha producido un error al recuperar el LIID de la peticion HI1 con id: "+hi1RequestPkId;
 					reject(errorMsg);
 				}
 			},
 			failure: function (response){
 				reject("Se ha producido un error en la llamada al servlet GetHi1Liid");
 			}
 		});	
	});
}



/**
 * Funcion que devuelve el HI1_FILE_TYPE_ID de una peticion de HI1
 * 
 * @param hi1RequestPkId
 * @returns
 */
function getHi1FileType(hi1RequestPkId){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
 			url : "/Hi1ControlModule/GetHi1FileType" ,
 			method: 'POST',
 			params: {
 				hi1_request_pk_id: hi1RequestPkId
 			},
 			success: function(response){
 				var json = doJSON(response.responseText);
 				
 				if(json.success){
 					var correctMsg = "Se ha recuperado con exito el tipo de peticion HI1 para la peticion con id: "+hi1RequestPkId;
 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
 					
 					var hi1FileType = getParametro(json.parametros, "hi1_file_type").valor;
 					resolve(hi1FileType);
 				}else{
 					var errorMsg = "Se ha producido un error al recuperar el tipo de peticion HI1 para la peticion con id: "+hi1RequestPkId;
 					reject(errorMsg);
 				}
 			},
 			failure: function (response){
 				reject("Se ha producido un error en la llamada al servlet GetHi1FileType");
 			}
 		});	
	});
}


/**
 * Funcion que obtiene las peticiones de HI1 de un Mandamiento que pueden ser confirmadas
 * 
 * @param warrantPkId
 * @returns
 */
function getHi1RequestsFromWarrant(warrantPkId){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
 			url : "/Hi1ControlModule/GetHi1RequestsFromWarrant" ,
 			method: 'POST',
 			params: {
 				warrant_pk_id: warrantPkId
 			},
 			success: function(response){
 				var json = doJSON(response.responseText);
 				
 				if(json.success){
 					var correctMsg = "Se han recuperado con exito las peticiones de HI1 para el Mandamiento con id: "+warrantPkId;
 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
 					
 					hi1RequestPkIdList = getParametro(json.parametros, "hi1_request_pk_id_list").valor;
 					resolve(hi1RequestPkIdList);
 				}else{
 					var errorMsg = "Se ha producido un error al recuperar las peticiones de HI1 para el Mandamiento con id: "+warrantPkId;
 					reject(errorMsg);
 				}
 			},
 			failure: function (response){
 				reject("Se ha producido un error en la llamada al servlet GetHi1RequestsFromWarrant");
 			}
 		});	
	});
}


/**
 * Funcion que confirma una peticion de HI1 en modo GAITA
 * 
 * @param hi1RequestPkId
 * @returns
 */
function confirmHi1RequestGAITA(hi1RequestPkId){
	
	return new Promise(function(resolve, reject){
		Ext.Ajax.request({
			url : '/WarrantManagementModule/SendHi1FileFromWarrantModule',
			method: 'POST',
			timeout: 90000,
			params:{
				hi1_request_id: hi1RequestPkId
			},
			success: function (result,request) {
			  var json = doJSON(result.responseText);
			  if(json.success) {
				  //Auditamos la peticion
				  callAuditConfirmHi1(hi1RequestPkId);			
				  
				  var correctMsg = "Se ha generado correctamente el fichero para la peticion de HI1 con id: "+hi1RequestPkId;
				  callWritelogInfo(front.modules.warrant_module, correctMsg, false);		
				  
				  resolve();
			  }else{ 
				  var errorMsg = "Se ha producido un error al generar el fichero para la peticion de HI1 con id: "+hi1RequestPkId;
				  reject(errorMsg);
			  } 
			},
			failure: function (result,request) {	    	 			 		 
				reject("Se ha produciod un error en la llamada al servlet SendHi1FileFromWarrantModule");
			}
		});
	});
}



/**
 * Funcion que confirma una peticion de HI1 en modo API
 * 
 * @param hi1ReqPkId
 * @returns
 */
function confirmHi1RequestAPI(hi1ReqPkId){
	
	//Comprobaremos si tiene casos especiales y de tenerlos generaremos nuevo mandamiento+peticion por cada CSP del caso especial
	//1. getSpecialCases
	//2. getRequestData
	//3. getwarrantData
	//4. iterateCspList
	
	return new Promise(function(resolve, reject){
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
												
												//Iteramos por la lista de csps de la peticion	
												var auxChildIdList = [];	
												
												iterateCspList(cspList, warrantRecord, reqRecord.WARRANT_ID, reqRecord.COD_GRUPO, hi1ReqPkId, reqRecord, auxChildIdList).then(
														function(childPkIdList){
															//concatenamos las peticiones
															resultIdList = resultIdList.concat(childPkIdList);
															
															//Generamos el XML de la peticion y sus hijas (contenido de resultIdList)
															iterateGenerationHi1XmlAPI(resultIdList).then(
																	function(fileName){
																		resolve();
																	},
																	function(error) {
																		reject(error);
																	});

														}, function (error){													
															  reject(error);
														}
												);

											},
											//Reject de la promesa
											function(error){
												reject(error);
											}
									);
								},
								//Reject de la promesa
								function(error){
									reject(error);	
								}
						)

					}else{
						//Generamos el XML de la peticion ya que no tiene casos especiales (resultIdList solo tiene un valor)
						iterateGenerationHi1XmlAPI(resultIdList).then(
								function(fileName){
									resolve();
								},
								function(error) {
									reject(error);
								});
					}	

				}, function(error){
					   reject(error);
				});
	});
}




/**
 * Funcion que confirma una peticion de HI1, comprobando si se esta en modo API o GAITA
 * 
 * @param isAPI
 * @param hi1RequestPkId
 * @returns
 */
function confirmHi1Request(isAPI, hi1RequestPkId){
	
	return new Promise(function(resolve, reject){
		if(isAPI === 'true'){												
			//Confirmamos una unica peticion MODO API
			confirmHi1RequestAPI(hi1RequestPkId).then(
					//RESOLVE
					function(){
						resolve();
					},
					//REJECT
					function(error){
						reject(error);
					}
			);
		}else if(isAPI === 'false'){
			getHi1FileType(hi1RequestPkId).then(
					//RESOLVE
					function(hi1FileType){
						if(hi1FileType == 2){
							getHi1Liid(hi1RequestPkId).then(
									//RESOLVE
									function(hi1RequestLiid){
										checkHi1CessationConfirmed(hi1RequestLiid).then(
												//RESOLVE
												function(){
													if(ceseExist == 1){
														GlobalAux.warrantConfProMsg = "<br>No se ha podido confirmar una pr&oacute;rroga debido a una validaci&oacute;n incorrecta.";
														resolve();
													}else{
														confirmHi1RequestGAITA(hi1RequestPkId).then(
																//RESOLVE
																function(){
																	var correctMsg = "Se ha confirmado con exito la peticion de HI1 con id: "+hi1RequestPkId;
																	callWritelogInfo(front.modules.warrant_module, correctMsg, false);
																	
																	resolve();
																},
																//REJECT
																function(error){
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
									},
									//REJECT
									function(error){
										reject(error);
									}
							);
						}else{
							confirmHi1RequestGAITA(hi1RequestPkId).then(
									//RESOLVE
									function(){
										var correctMsg = "Se ha confirmado con exito la peticion de HI1 con id: "+hi1RequestPkId;
										callWritelogInfo(front.modules.warrant_module, correctMsg, false);
										
										resolve();
									},
									//REJECT
									function(error){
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
		}
	});
}




/**
 * Funcion que recorre el array de peticiones de HI1 y las confirma
 * 
 * @param index
 * @param hi1RequestPkIdArray
 * @returns
 */
function iterateConfirmHi1Request(index, hi1RequestPkIdArray){
	
	return new Promise(function(resolve, reject){
		confirmHi1Request(front.globalVariables.isAPI, hi1RequestPkIdArray[index]).then(
				//RESOLVE
				function(){
					var correctMsg = "Se ha confirmado con exito la peticion de HI1 con id: "+hi1RequestPkIdArray[index];
					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
					
					if(index < hi1RequestPkIdArray.length-1){
						var newIndex = index + 1;
						resolve(iterateConfirmHi1Request(newIndex, hi1RequestPkIdArray));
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
