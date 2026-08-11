
/**
 * Insertar mandamiento
 * @param warrantFormPanel
 * @param idMainPanel
 * @returns
 */
function createNewHi1Warrant(warrantFormPanel, rootWarrantPkId, childCspId){

	return new Promise(function (resolve, reject) {
		//Validamos que el formulario del mandamiento sea correcto.
		getWarrantFormData(warrantFormPanel, childCspId).then(
			function (warrantItems) {
				//warrantData[0];
				resolve (frontSaveWarrant(warrantItems[0].data, rootWarrantPkId));
			}).catch(
				function (error) {
					reject("Error al obtener los datos del mandamiento del formulario");
				}
			);
	})
}



/**
 * Obtenemos los datos del mandamiento del formulario.
 * @param warrantFormPanel
 * @returns
 */
function getWarrantFormData(warrantFormPanel, childCspId) {

	//Inicio de la promesa
	return new Promise(function (resolve, reject) {
		var itemsWarrant = [];
		var item = {};
		var data = {};
		//guardamos los datos de esta forma para que la funcion de save warrant sea homogenea
		data.PROCEDURE_NUMBER = warrantFormPanel.down('*[id$=_ProcedureNumber]').value;
		data.COURT_ID = warrantFormPanel.down('*[id$=_idComboCourts]').value;
		//FIXME TODO en caso de recibir un cspId como parametro, lo usaremos en lugar del valor del combo.
		if(childCspId === 0){
			data.CSP_ID = warrantFormPanel.down('*[id$=_idComboCSPWarrant]').value;
		}else if(childCspId > 0){
			data.CSP_ID = childCspId;
		}
		//
		data.LEA_ALIAS = warrantFormPanel.down('*[id$=_idComboLeasWarrant]').value;
		data.WARRANT_ATTACHMENT_ID = warrantFormPanel.down('*[id$=_warrantAttachmentId]').value;
		data.WARRANT_DOCUMENT_DATE = warrantFormPanel.down('*[id$=_warrantDocumentDate]').value;
		data.NUM_REF_INTERNA = warrantFormPanel.down('*[id$=_numRefInternaId]').value;
		data.COD_GRUPO = warrantFormPanel.down('*[id$=_idComboUserGroupsWarrant]').getValue();
		data.PROCEDURE_TYPE_ID = warrantFormPanel.down('*[id$=_idComboProcedureTypes]').value;

		item.data = data;
		itemsWarrant.push(item);

		resolve(itemsWarrant);
	}
	)
}


//Funcion para crear el mandamiento
/**
 * funcion para guardar el mandamiento en BBDD
 * @param warrantItems
 * @param rootWarrantPkId
 * @returns
 */
function frontSaveWarrant(warrantData, rootWarrantPkId) {//sustituir por grid de peticiones y warrantForm

	var returnObj = {};
	return new Promise(function (resolve, reject) {

		var processingHasFailed = false;
		//Recuperamos los datos a partir de los items del formulario recibidos como parametros.
		//data = warrantItems[0].data;
		//Es necesario formatear la fecha
		//warrantDate = Ext.Date.format(warrantData.WarrantDate, 'd/m/Y');
		warrantDate = Ext.Date.format(warrantData.WARRANT_DOCUMENT_DATE, 'd/m/Y');
		//variable donde se guarda el pkId del mandamiento creado
		var warranPkId = '';

		Ext.Ajax.request({
			url: '/FrontDAPI/SaveNewWarrant',
			method: 'POST',
			params: {
				'PROCEDURE_TYPE_ID': warrantData.PROCEDURE_TYPE_ID,
				'PROCEDURE_NUMBER': warrantData.PROCEDURE_NUMBER,
				'NUM_CONTAINED_REQUESTS': 0,
				'COURT_ID': warrantData.COURT_ID,
				'CSP_ID': warrantData.CSP_ID,
				'SYSTEM': warrantData.LEA_ALIAS,
				'WARRANT_ATTACHMENT_ID': warrantData.WARRANT_ATTACHMENT_ID,
				'WARRANT_DOCUMENT_DATE': warrantDate,
				'NUM_REF_INTERNA': warrantData.NUM_REF_INTERNA,
				'USER_COD_GRUPO': warrantData.COD_GRUPO,
				'MODULE_ID': front.auditVariables.ILC_MODULE,
				'WARRANT_ROOT_ID' : rootWarrantPkId
			},
			success: function (result, request) {
				var json = JSON.parse(result.responseText);

				if (json.success) {
					//Recogemos el parametro idNewWarrant para determinar el WARRANT_PK_ID del WARRANT que se ha insertado.
					warranPkId = getParametro(json.parametros, 'warrantIdInserted').valor;
					/*Insertamos la accion de auditoria de creacion de mandamiento*/
					callAuditWarrant(warranPkId, front.audit.actions.warrantModule.create);

					callWritelogInfo(front.modules.front_dapi, 'INFO El mandamiento se ha guardado correctamente con ID: ' + warranPkId, false);

					resolve(warranPkId);
				} else {
					processingHasFailed = true;
					callWritelogError(front.modules.front_dapi, 'ERROR El mandamiento no se ha guardado correctamente', false);

//					returnObj = {
//						errMsg: 'No se ha podido guardar el mandamiento en Base de Datos'
//					};
					errMsg = 'No se ha podido guardar el mandamiento';
					reject(errMsg);
				}
			},
			failure: function (result, request) {
				//processingHasFailed = true;
				callWritelogError(front.modules.front_dapi, 'ERROR El mandamiento no se ha guardado correctamente', false);
//				returnObj = {
//					errMsg: 'No se ha podido guardar el mandamiento en Base de Datos'
//				};
				errMsg = 'No se ha podido guardar el mandamiento';
				reject(errMsg);
			}
		});
	});
}



/**
 * Funcion para cargar los datos del mandamiento
 * @param warrantPkId
 * @returns
 */
function loadWarrantDataProm(warrantPkId){

	return new Promise(function (resolve, reject) {

		Ext.Ajax.request({
			url : "LoadWarrantData" ,
			method: 'POST',
			params: {
				warrantPkId: warrantPkId			
			},
			success: function (result, request) {

				var json = doJSON(result.responseText);

				//Devolvemos el json que contiene los datos del mandamiento     	
				resolve(json);

			}, failure: function(result, request){
				reject("Error al cargar los datos del mandamiento en la promesa. - Servlet LoadWarrantData");
			}
		});
	}
	)
}


/****************/

/**
 * Funcion que realiza la confirmacion de las peticiones de HIA de los Mandamientos
 * 
 * @param warrantPkIdArray
 * @returns
 */
function warrantHiaConfirmation(warrantPkIdArray){
	var index = 0;
	var warrantPkIdList = warrantPkIdArray.toString();
	
	return new Promise(function(resolve, reject){
		if(ad.actionVariables.MJConfirmarPetCd){
			var waitFileWindow = Ext.MessageBox.wait('Confirmando las peticiones de Conservaci&oacute;n de Datos');
			
			iterateConfirmHiaRequestsFromWarrantPkIdArray(index, warrantPkIdArray).then(
					//RESOLVE
					function(){
						waitFileWindow.close();
						
	 					var correctMsg = "Se han confirmado correctamente todas las peticiones de HIA";
	 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
	 					
	 					resolve("Se han confirmado con &eacute;xito las peticiones de Conservaci&oacute;n de Datos.</br>");
					},
					//REJECT
					function(error){
						waitFileWindow.close();
						reject(error);
					}
			);
		}else{
			resolve("");
		}
	});
}



/**
 * Funcion que realiza la confirmacion de las peticiones de HI1 de los Mandamientos
 * 
 * @param warrantPkIdArray
 * @returns
 */
function warrantHi1Confirmation(warrantPkIdArray){
	var index = 0;
	var warrantPkIdList = warrantPkIdArray.toString();
	
	return new Promise(function(resolve, reject){
		if(ad.actionVariables.MJConfirmarPetIlc){
			var waitFileWindow = Ext.MessageBox.wait('Confirmando las peticiones de Intervenci&oacute;n');
			
			iterateConfirmHi1RequestsFromWarrantPkIdArray(index, warrantPkIdArray).then(
					//RESOLVE
					function(){
						waitFileWindow.close();
						
	 					var correctMsg = "Se han confirmado correctamente todas las peticiones de HI1";
	 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
	 					
	 					resolve("Se han confirmado con &eacute;xito las peticiones de Intervenci&oacute;n.</br>");
					},
					//REJECT
					function(error){
						waitFileWindow.close();
						reject(error);
					}
			);
		}else{
			resolve("");
		}
	});
}



/**
 * Funcion que recupera una lista con aquellos Mandamientos seleccionados 
 * para confirmar que esten siendo editados por otros usuarios
 * 
 * @param warrantPkIdList
 * @param userName
 * @returns
 */
function getMultipleWarrantsEditingUser(warrantPkIdList, userName){
	
	return new Promise(function(resolve, reject){
 		Ext.Ajax.request({
 			url : "/WarrantManagementModule/GetMultipleWarrantsEditingUser" ,
 			method: 'POST',
 			params: {
 				warrant_pk_id_list: warrantPkIdList,
 				user_name: userName
 			},
 			success: function(response){
 				var json = doJSON(response.responseText);
 				
 				if(json.success){
 					var correctMsg = "Se ha recuperado con exito la lista de Mandamientos bloqueados";
 					callWritelogInfo(front.modules.warrant_module, correctMsg, false);
 		
 					var lockedWarrants = getParametro(json.parametros, "locked_warrants_list").valor;
 					resolve(lockedWarrants);
 				}else{
 					var errorMsg = "Se ha producido un error al recuperar la lista de Mandamientos bloqueados";
 					reject(errorMsg);
 				}
 			},
 			failure: function (response){
 				reject("Se ha producido un error en la llamada al servlet GetMultipleWarrantsEditingUser");
 			}
 		});	
	});
}