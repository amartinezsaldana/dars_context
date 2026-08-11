/**
 * Clases de funcionalidades para Pre-Alta
 */

/**
 * Funcion que carga el combo de servicio del formulario simple
 **/
function onCspSelect(obj, fpId) {

	var service = Ext.getCmp(fpId + '_idComboServices_prealta');
	var service_id = service.getValue();
	var csp_id = Ext.getCmp(fpId + '_idComboCsps_prealta').getValue();
	var comboInputField = Ext.getCmp(fpId + '_idComboInputField_prealta');
	var inputFldId = comboInputField.getValue();
	var catalogueRequestGrid = Ext.getCmp(fpId + '_HIAgrid');

	/********A�adimos una comprobaci�n para en el caso de que el CSP seleccionado tenga las mismas peticiones del catalogo
	 * que el CSP anterior, mantengamos las peticiones selccionadas en el grid ***********/
	var cspImpCatalog = false;
	Ext.Ajax.request({
		url : '/FrontDAPI/CheckIfCspImplementsCr',
		method : 'POST',
		params : {
			selected_csp: csp_id,
			service_id: service_id,
			input_field_type_id: inputFldId
		},
		success : function(result) {
			var json = doJSON(result.responseText);
			if(json.success){				

				cspImpCatalog = getParametro(json.parametros, "csp_imp_catalog").valor;
			}
		},
		failure : function(result) {
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet CompareCspsImplements, pasando por el failure',
				method: 'POST'
			});
		},
		callback: function(result){
			if(cspImpCatalog === 'false'){
				//Si no existen peticiones del catalogo coincidentes entre los csps para los datos actuales.
				cleanPreAltaFormAfterCspsReload(service, csp_id, comboInputField, catalogueRequestGrid, fpId);
			}else if (cspImpCatalog === 'true'){
				/*recargamos el combo de catalogo y volvemos a seleccionar 
				los registros del grid de peticiones del catalogo que estaban seleccionados.*/
				reloadCatalogGrid(fpId, catalogueRequestGrid, service_id , inputFldId, csp_id);
			}
		}
	});
}

/**
 * Funcion para recargar el grid del catalogo de peticiones y seleccionar aquellas peticiones que estaban seleccionadas
 * como en el csp anterior al seleccionado actualmente.
 * @param catalogueRequestGrid
 */
function reloadCatalogGrid(fpId, catalogueRequestGrid, serv_id, input_id, csp_id){
	var gridSelectionModel = catalogueRequestGrid.getSelectionModel();
	var selectedCatalog = gridSelectionModel.getSelection();

	catalogueRequestGrid.getStore().load({
		params : {
			'service_id' : serv_id,
			'input_field_id' : input_id,
			'csp_id': csp_id
		},
		callback : function(records, options, success) {
			for (var index=0; index < selectedCatalog.length; index++) {
				/*Buscamos si en el store existe un registro con el CR_ID de la lista de registros seleccionados previamente
				 * y de encontratlo, lo marcaremos como seleccionado en el grid.*/
				var rowIndex = catalogueRequestGrid.getStore().find('CR_ID', selectedCatalog[index].data.CR_ID);
				catalogueRequestGrid.getSelectionModel().select(rowIndex, true, false);
			}
		}
	});

	//Recargamos los combos de servicio y dato aportado.
	var comboService = Ext.getCmp(fpId + '_idComboServices_prealta');
	comboService.clearInvalid();
	comboService.store.clearFilter(false);
	comboService.getStore().load({
		params : {
			'csp_id' : csp_id
		}
	});
	comboService.setValue(serv_id);

	var comboInputField = Ext.getCmp(fpId + '_idComboInputField_prealta');
	comboInputField.clearInvalid();
	comboInputField.store.clearFilter(false);
	comboInputField.getStore().load({
		params : {
			'csp_id' : csp_id,
			'service_id' : serv_id
		}
	});
	comboInputField.setValue(input_id);

}

/**
 * M�todo para limpiar el formulario de preAltas al cambiar de csp
 * @param service
 * @param csp_id
 * @param comboInputField
 * @param preAltaHiAGrid
 * @param fpId
 */
function cleanPreAltaFormAfterCspsReload(service, csp_id, comboInputField, preAltaHiAGrid, fpId){

	service.getStore().load({
		params : {
			'csp_id' : csp_id
		}
	});

	//Limpiamos el combo de servicio
	service.enable();
	service.clearValue();
	service.clearInvalid();
	service.store.clearFilter(false);

	//Limpiamos el combo de Dato Aportado
	//comboInputField.enable();
	comboInputField.disable();
	comboInputField.clearValue();
	comboInputField.clearInvalid();
	comboInputField.store.clearFilter(false);

	//Al cambiar el valor del combo de servicio eliminamos los registros del grid del catalogo.
	preAltaHiAGrid.store.removeAll();
	// eliminar el formulario que hubiese
	removeInputForm(fpId);
}

/**
 * Funcion que carga el combo de input field del formulario simple 
 **/
function onServiceSelect(obj, fpId) {
	var comboInputField = Ext.getCmp(fpId + '_idComboInputField_prealta');
	var preAltaHiAGrid = Ext.getCmp(fpId+'_HIAgrid');

	comboInputField.getStore().load({
		params : {
			'csp_id' : Ext.getCmp(fpId + '_idComboCsps_prealta').getValue(),
			'service_id' : Ext.getCmp(fpId+ '_idComboServices_prealta').getValue()
		}
	});

	comboInputField.enable();
	comboInputField.clearValue();
	comboInputField.clearInvalid();
	comboInputField.store.clearFilter(false); // limpiamos el filtro de busqueda del combo

	//Al cambiar el valor del combo de servicio eliminamos los registros del grid del catalogo.
	preAltaHiAGrid.store.removeAll();
	// eliminar el formulario que hubiese
	removeInputForm(fpId);
}

/**
 * Funcion que carga las peticiones disponibles segun el dato Aportado
 * @param obj
 * @param fpId
 */
function onInputFieldSelect(obj, fpId) {

	// eliminar el formulario que hubiese
	removeInputForm(fpId);

	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
	var serv_id = Ext.getCmp(fpId + '_idComboServices_prealta').getValue();
	var input_id = Ext.getCmp(fpId + '_idComboInputField_prealta').getValue();
	//recuperamos el csp
	var csp_id = Ext.getCmp(fpId + '_idComboCsps_prealta').getValue();

	catalogueRequest.getStore().load({
		params : {
			'service_id' : serv_id,
			'input_field_id' : input_id,
			'csp_id': csp_id
		}
	});

	catalogueRequest.enable();
	getInputField(obj, fpId + '_datosPeticion', input_id);

}

/**
 * Funcion de fecha inicial
 * @param obj
 * @param fpId
 */
function onFechaInicio(obj, fpId) {
	var horaInicio = Ext.getCmp(fpId + '_fromHour');

	horaInicio.enable();

	horaInicio.setValue('00:00:00');
	if (Ext.getCmp(fpId + '_fromHour').getValue() <= Ext.getCmp(fpId+'_toHour').getValue()) {
		Ext.getCmp(fpId + '_toHour').clearInvalid();
	}
	horaInicio.clearInvalid();
	horaInicio.store.clearFilter(false); // limpiamos el filtro de busqueda
	// del combo

}

/**
 * Funcion de fecha final
 * @param obj
 * @param fpId
 */
function onFechaFinal(obj, fpId) {
	var horaFinal = Ext.getCmp(fpId + '_toHour');

	horaFinal.enable();

	horaFinal.setValue('23:59:59');
	if (Ext.getCmp(fpId + '_fromHour').getValue() <= Ext.getCmp(
			fpId + '_toHour').getValue()) {
		Ext.getCmp(fpId + '_fromHour').clearInvalid();
	}
	horaFinal.clearInvalid();
	horaFinal.store.clearFilter(false); // limpiamos el filtro de busqueda del
	// combo

}

/**
 * Funcion que filtra el combo de Localidades al seleccionar una Provincia en la Info de las direcciones
 */ 
function onProvinceAddressSelect(obj, fpId) {
	var id = obj.getId().substring(fpId.length + 1);
	id = id.substring(0, 18); // Nos quedamos con la primera parte del id para
	// identificar si es un domicilio de instalacion
	// o de facturacion
	var townAddress = Ext.getCmp(fpId+'_'+id+'Town_'+preAltas.globalVariables.rdhiUserTypeId);

	townAddress.getStore().load({
		params : {
			'province_code' : obj.getValue()
		}
	});

	townAddress.enable();
	townAddress.clearValue();
	townAddress.clearInvalid();
	townAddress.store.clearFilter(false); // limpiamos el filtro de busqueda
	// del combo
}

/**
 * Funcion que cambia los validadores para el documento que se vaya a utilizar con el objetivo de validarlo tanto si es EspaNa como otro pais.
 **/
function onCountrySelect(obj,fpId){
	var value = obj.getValue();
	//Recogemos el tipo de dato de entrada. 6 DNI , 7 CIF ...
	var id = obj.getId().substring(fpId.length+1);
	var number = id.split("_")[1];
	var field = Ext.getCmp(fpId+'_inputFieldType_'+number+'_'+preAltas.globalVariables.rdhiUserTypeId);
	field.clearInvalid();
	if(value == "ES"){
		switch(number){
		case "6":
			Ext.apply(field,{ vtype :'dniValidator'});
			break;
		case "7":
			Ext.apply(field,{ vtype :'cifValidator'});
			break;
		case "8":
			Ext.apply(field,{ vtype :'passportValidator'});
			break;
		case "9":
			Ext.apply(field,{ vtype :'nieValidator'});
			break;
		}
	}else{
		switch(number){
		case "6":
			Ext.apply(field,{ vtype :'dniNonValidator'});
			break;
		case "7":
			Ext.apply(field,{ vtype :'cifNonValidator'});
			break;
		case "8":
			Ext.apply(field,{ vtype :'passportNonValidator'});
			break;
		case "9":
			Ext.apply(field,{ vtype :'nieNonValidator'});
			break;
		}
	}
	field.validate();
}

/**
 * Funcion que obtiene el input field necesario para la peticion
 */ 
function getInputField(obj, fpId, input_id) {

	// Limpiamos el campo extra si ya habia uno
	removeInputForm(fpId);

	// Se anade el campo extra
	formType = 'front.inputForm_' + input_id;

	if(input_id == 99){
		formToAdd = Ext.create('front.inputForm_noStruct_99', {
			id : fpId + '_inputForm_noStruct_' + input_id,
			attributes : {
				fpId : fpId
			}
		});
	}else{
		formToAdd = Ext.create(formType, {
			id : fpId + '_inputForm_' + input_id,
			attributes : {
				fpId : fpId
			}
		});
	}

	Ext.getCmp(fpId).add(formToAdd);

	/*
	 * Anadimos el formulario que contiene los combos de fechas y horas salvo
	 * para los tipos 21 y 22
	 */
	if (input_id != 21 && input_id != 22) {
		formDate = Ext.create('front.dateForm', {
			id : fpId + '_dateForm' + '_inputForm_' + input_id,
			attributes : {
				fpId : fpId
			}
		});
		Ext.getCmp(fpId).add(formDate);
		Ext.getCmp(fpId).up('panel').attributes.formDateId = formDate.id;
	}

	// Almacenamos el id de los formularios anadidos para luego poder
	// eliminarlos en el modo edicion del formulario
	Ext.getCmp(fpId).up('panel').attributes.formToAddId = formToAdd.id;

}

/**
 * Funcion que va a comprobar las fechas y las horas de los arrays de la funcion de Anadir 
 */
function comprobarFechas(arrayOld, arraySelected){

	var fechaRegistroExiste = false;
	if((arraySelected.INPUT_FIELD_TYPE_ID != 21 && arraySelected.INPUT_FIELD_TYPE_ID != 22) &&
			(arrayOld.data.INPUT_FIELD_TYPE_ID != 21 && arrayOld.data.INPUT_FIELD_TYPE_ID != 22) ){

		var fechaInicioOld =  arrayOld.data.START_DATE;
		var fechaInicioNew =   arraySelected.START_DATE;	
		//Comprobamos si las fechas de los registros son iguales para en caso de que lo sean no anadir un registro duplicado.
		if (fechaInicioOld.getDate() === fechaInicioNew.getDate() && fechaInicioOld.getMonth() === fechaInicioNew.getMonth() && fechaInicioOld.getYear() === fechaInicioNew.getYear()){
			var fechaFinOld = arrayOld.data.END_DATE;
			var fechaFinNew =   arraySelected.END_DATE;
			if (fechaFinOld.getDate() === fechaFinNew.getDate() && fechaFinOld.getMonth() === fechaFinNew.getMonth() && fechaFinOld.getYear() === fechaFinNew.getYear()){
				// Comprobar HORAS INICIO		
				if (fechaInicioOld.getHours() === fechaInicioNew.getHours() && fechaInicioOld.getMinutes() === fechaInicioNew.getMinutes() && fechaInicioOld.getSeconds() === fechaInicioNew.getSeconds()){
					//Comprobamos HORAS FIN
					if (fechaFinOld.getHours() === fechaFinNew.getHours() && fechaFinOld.getMinutes() === fechaFinNew.getMinutes() && fechaFinOld.getSeconds() === fechaFinNew.getSeconds()){
						fechaRegistroExiste = true;
					}
				} 
			}
		} 
	}
	else if ((arraySelected.INPUT_FIELD_TYPE_ID == 21 || arraySelected.INPUT_FIELD_TYPE_ID == 22) &&
			(arrayOld.data.INPUT_FIELD_TYPE_ID == 21 || arrayOld.data.INPUT_FIELD_TYPE_ID == 22) ){
		var fechaOld = arrayOld.data.PAY_DATE;
		var fechaNew = arraySelected.PAY_DATE;
		//Comprobamos la fecha de la transaccion.
		if(fechaOld.getDate() === fechaNew.getDate() && fechaOld.getMonth() === fechaNew.getMonth() && fechaOld.getYear() === fechaNew.getYear()){
			//Comprobamos la hora de la transaccion.
			if (fechaOld.getHours() === fechaNew.getHours() && fechaOld.getMinutes() === fechaNew.getMinutes()){
				fechaRegistroExiste = true;
			}
		}
	}

	return fechaRegistroExiste;
}

/**
 *  Funcion que elimina el formulario que habia, si estaba definido.
 *  formToAdd contendra el formulario que se esta mostrando
 */ 
function removeInputForm(fpId) {

	try {
		var inputFormToAddId = Ext.getCmp(fpId).attributes.formToAddId;

		if (inputFormToAddId != '') {
			var formDateId = Ext.getCmp(fpId).attributes.formDateId;
			if (formDateId != '') {

				Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(formDateId), true);
				Ext.getCmp(fpId).attributes.formDateId = '';

			}
			Ext.getCmp(fpId+'_datosPeticion').remove(Ext.getCmp(inputFormToAddId));
			Ext.getCmp(fpId).attributes.formToAddId = '';
			Ext.getCmp(fpId+'_datosPeticion').updateLayout();
		} else {
			return;
		}
	} catch (error) {

	}
}

/**
 * Funcion que se habilita cuando se hace click en el bot�n Anadir
 * @param obj
 * @param fpId
 */
function onButtonAnadirClicked(obj, fpId) {

	var formularioFecha = Ext.getCmp(fpId).attributes.formDateId;	//Id del formulario de fechas y horas

	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');

	var inputTypeId = Ext.getCmp(fpId + '_idComboInputField_prealta').getValue();
	var arrayOld = preAltaRequest.getStore().data.items; // Array con los datos que habia en el grid de prealta anteriormente

	var formDatosPrealtaId = fpId + '_datosPeticion';

	//Array en el que almacenaremos los registros nuevos para comprobar si existen y si no anadirlos al grid.
	var newPreAltaRecords = [];
	var selected = catalogueRequest.getSelectionModel().getSelection();
	for (i in selected) {
		var recordData = createCustomDataModel(inputTypeId, formDatosPrealtaId, formularioFecha, fpId);
		recordData.data.CR_ID = selected[i].data.CR_ID;

		recordData.data.PREALTA_SHOW = selected[i].data.CATALOGUE_REQUEST_SHOW;
		//Anadimos el registro al array.
		newPreAltaRecords.push(recordData);
	}

	//Comprobamos si los registros que intentamos anadir ya se encuentran en la lista
	for (oldRecord in arrayOld) {
		for (newRecord in newPreAltaRecords) {
			// Misma consulta, mismo dato aportado y mismo csp
			if (comprobarFechas(arrayOld[oldRecord],newPreAltaRecords[newRecord].data)){

				if (arrayOld[oldRecord].data.PREALTA_SHOW == newPreAltaRecords[newRecord].data.PREALTA_SHOW &&
						arrayOld[oldRecord].data.DATO_APORTADO == newPreAltaRecords[newRecord].data.DATO_APORTADO &&
						arrayOld[oldRecord].data.CSP_ALIAS == newPreAltaRecords[newRecord].data.CSP_ALIAS) {
					newPreAltaRecords.splice(newRecord, 1);
					break;
				}
			}
		}
	}

	var arrayFinal = newPreAltaRecords.concat(arrayOld);
	/* No usamos la configuracion de loadData(datos, parametro), debido a que hay un bug en EXT.js 5.0, en su lugar hacemos un concat de js,
	   sustituyendo la funcionalidad que cumpliria el a�adir dicho parametro a loadData*/
	preAltaRequest.getStore().loadData(arrayFinal);
	preAltaRequest.doLayout();

}

/*Funcion para generar las peticiones de Pre-Alta del grid de solicitudes.*/
function generarPreAltaRequest(vistaGrid, preAltaReqData, dict_prealtas, numRecords , index, fpId, progWindow, doRollback){

	var store = vistaGrid.getStore();
	var record = store.getAt(index);
	var csp_id = record.data.CSP_ID;
	var dataJson = Ext.util.JSON.encode(record.data);

	Ext.Ajax.request({
		url : 'InsertPreAltaRequest',
		method : 'POST',
		params : {
			preAltaData: dataJson,
			prealtaPkId : dict_prealtas[csp_id]
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				/*Anadimos al array de peticiones los datos de la peticion insertada. Este array se usara en caso de que se produzca 
				 un error durante la generacion de peticiones para realizar un borrado de los registros insertados.*/
				preAltaReqData.push(getParametro(json.parametros, 'jsonPreAltaReqData').valor);

				var preAltaDataJson = Ext.util.JSON.decode( getParametro(json.parametros, 'jsonPreAltaReqData').valor);
				/*Auditoria de la informacion adicional de preAlta*/
//				Ext.Ajax.request({
//				url : '/DpControlModule/GetServerTime',
//				method: 'POST',
//				success: function (result,request){
//				var json = doJSON(result.responseText);
//				if (json.success){
				front.AuditPreAlta(front.audit.actions.preAlta.create , front.globalVariables.connectedUserName, preAltaDataJson.preAltaRequestId, front.globalVariables.codGrupo);
//				}
//				}
//				});


			}else{
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet InsertPreAltaRequest',
					method: 'POST'
				});
				doRollback = true;
			}
		},
		failure : function(result) {
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet InsertPreAltaRequest',
				method: 'POST'
			});			
			doRollback = true;
		}
		,
		callback: function(result){
			index++;
			if(index < numRecords && !doRollback){
				generarPreAltaRequest(vistaGrid,preAltaReqData, dict_prealtas, numRecords , index, fpId, progWindow, doRollback);

			}else{
				if(doRollback){
					rollback(preAltaReqData, record.data.INPUT_FIELD_TYPE_ID, dict_prealtas);
					progWindow.close();
					Ext.create('front.errorMessage').show('ERROR', "Se ha producido un error al insertar las peticiones de Pre-Alta");
				}else{
					progWindow.close();
					Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Peticiones de Pre-Alta guardadas en BBDD correctamente.&audit=false',
						method: 'POST'
					});  
					Ext.create('front.infoMessage').show('INFO', "Se han guardado las peticiones de Pre-Altas correctamente");
					limpiarFormulario(fpId);
				}
			}
		}
	});



}

/**
 * Funcion que se aplica cuando se le da al boton de Guardar
 * @param obj
 * @param fpId
 */
function onButtonGuardarClicked(obj, fpId) {

	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');

	var view = preAltaRequest.getView();
	var store = preAltaRequest.store;
	var numRecords = store.data.length;

    var nivField = Ext.getCmp(fpId).down('component[itemId="front.field.NIV"]');
	
	var cspsIdsArray = [];
	//Recuperamos todos los csps de los registros del grid y los pasamos como parametro para generar las prealtas.
	for (var i=0; i<numRecords; i++) {
		var record = store.getAt(i);
		var csp = record.data.CSP_ID;

		if(!valueInArrayCompatible(csp, cspsIdsArray)){
			cspsIdsArray.push(csp);
		}
	}

	var progWindow = Ext.MessageBox.wait('Generando las peticiones de Pre-Alta de la lista, por favor espere...');
	Ext.Ajax.request({			// Obtiene el prealta_pk_id para todos los csp
		url : 'InsertPreAlta',
		method : 'POST',
		params : {
			cspsIds: cspsIdsArray,
			niv: nivField.getValue(),
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			user_HNode_PkId: front.globalVariables.adHierarchyNodeId
		},
		success : function(result) {

			var dict_prealtas = doJSON(result.responseText);
			var index = 0;
			var doRollback = false;
			var preAltaReqDoneIds = [];
			//var progWindow = Ext.MessageBox.wait('Generando las peticiones de Pre-Alta de la lista, por favor espere...');

			Ext.Ajax.request({
				url : 'WriteLog?error_info=info&mensaje=Se han generado correctamente las Pre-Altas&audit=false',
				method: 'POST'
			}); 
			/*Funcion para generar las peticiones de la preAlta*/
			generarPreAltaRequest(view, preAltaReqDoneIds , dict_prealtas ,numRecords , index, fpId, progWindow, doRollback);

		}, 
		failure : function(result) {	

			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet InsertPreAlta, al insertar las Pre-Altas',
				method: 'POST'
			});  
			Ext.create('front.errorMessage').show('ERROR','Se ha producido un error al generar las Pre-Altas');			
		}
	});
}

/**
 * Funcion que se habilita al clickar en el boton de Eliminar
 * @param obj
 * @param fpId
 */
function onButtonEliminarClicked(obj, fpId) {

	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
	var selected = preAltaRequest.getSelectionModel().getSelection();
	for (i in selected) {
		preAltaRequest.getStore().remove(selected[i]);
	}

}

/**
 * 
 * @param selectionModel
 */
function generateDocButtonHandler(selectionModel) {
	if (selectionModel.hasSelection()) {
		var row = selectionModel.getSelection()[0];
		Ext.DomHelper.append(document.body, {
			tag: 'iframe',
			id:'generateDocIframe',
			frameBorder: 0,
			width: 0,
			height: 0,
			css: 'display:none;visibility:hidden;height:0px;',
			src: 'LoadDataForWordDoc?prealta_id=' + row.get('PREALTA_PK_ID')+ '&prealta_name=' + row.get('PREALTA_ID')
		});

		/*auditamos la accion de generar documento word*/
		front.AuditPreAlta(front.audit.actions.preAlta.generateReq , front.globalVariables.connectedUserName,  row.get('PREALTA_ID'), front.globalVariables.codGrupo);
	}

}



/**
 * Funcion que limpia el formulario una vez guardada la PREALTA en la BBDD.
 * @param fpId
 */
function limpiarFormulario(fpId){

	if(!Ext.getCmp(fpId)){
		return;
	}
	// Vamos a limpiar la pantalla por partes, Primero limpiamos el formulario

	//Hacemos load de los stores de todos los combos para que se limpien los filtros que pudieran tener
	Ext.getCmp(fpId+'_idComboCsps_prealta').setValue("");
	Ext.getCmp(fpId+'_idComboCsps_prealta').getStore().load();

	Ext.getCmp(fpId+'_idComboServices_prealta').setDisabled(true);
	Ext.getCmp(fpId+'_idComboServices_prealta').setValue("");
	Ext.getCmp(fpId+'_idComboServices_prealta').getStore().load();
	Ext.getCmp(fpId+'_idComboInputField_prealta').setDisabled(true);
	Ext.getCmp(fpId+'_idComboInputField_prealta').setValue("");
	Ext.getCmp(fpId+'_idComboInputField_prealta').getStore().load();

	removeInputForm(fpId);

	// Ahora, vamos a limpiar el primer grid "Peticiones del catalogo HIA"

	Ext.getCmp(fpId+'_HIAgrid').getSelectionModel().deselectAll();
	Ext.getCmp(fpId+'_HIAgrid').getStore().removeAll();

	// Ahora, vamos a limpiar el grid "Peticiones de Pre-Alta"	

	Ext.getCmp(fpId+'_peticionCdCatalogue_grid').getSelectionModel().deselectAll();
	Ext.getCmp(fpId+'_peticionCdCatalogue_grid').getStore().removeAll();


	Ext.getCmp(fpId).reset();	

}

/**
 * Funcion para comprobar si estan todos los campos del formulario rellenos
 * @param fpId
 */
function validarFormulario(fpId){

	var formularioId = Ext.getCmp(fpId).attributes.formToAddId;		//Id del formulario segun el catalogueRequest
	var formInputField = Ext.getCmp(formularioId);	

	//Obtener el inputFieldId
	var id = formularioId.split("_");
	var inputFieldId = id[id.length-1];

	// Validar cada tipo de formulario

	// Grupo A --> el campo necesario es el 0
	if (inputFieldId == 3 || inputFieldId == 4 || inputFieldId == 5 
			|| inputFieldId == 12 || inputFieldId == 14 || inputFieldId == 17 || inputFieldId == 19 || inputFieldId == 20) {
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (formInputField.getForm().getFields().get(0).validate() == true ){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		} else {
			return false;
		}
		// Grupo B --> El campo necesario es el 0 y 1		
	} else if (inputFieldId == 1 || inputFieldId == 2 ||inputFieldId == 6 || inputFieldId == 7 || inputFieldId == 8 || inputFieldId == 9 || inputFieldId == 16 || inputFieldId == 18 ){
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (formInputField.getForm().getFields().get(0).validate() == true && formInputField.getForm().getFields().get(1).validate() == true){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		}
		// Grupo C --> El campo necesario es el 1 y 3
	} else if (inputFieldId == 10){
		if (formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""
			|| formInputField.getForm().getFields().get(3).getValue() != null || formInputField.getForm().getFields().get(3).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		} else {
			return false;
		}
		// Grupo D --> Los campos necesarios en el formulario son 0, 6, 7 y 8
	} else if (inputFieldId == 11 || inputFieldId == 13){
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(6).getValue() != null || formInputField.getForm().getFields().get(6).getValue() != ""
				|| formInputField.getForm().getFields().get(7).getValue() != null || formInputField.getForm().getFields().get(7).getValue() != ""
					|| formInputField.getForm().getFields().get(8).getValue() != null || formInputField.getForm().getFields().get(8).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				}
			} else {
				return false;
			}
		} else {
			return false;
		}
		// Grupo F --> Los campos necesarios son el 0, 1, 2 y 3
	} else if (inputFieldId == 21 || inputFieldId == 22) {
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""
				|| formInputField.getForm().getFields().get(2).getValue() != null || formInputField.getForm().getFields().get(2).getValue() != ""
					|| formInputField.getForm().getFields().get(3).getValue() != null || formInputField.getForm().getFields().get(3).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				// PAra este tipo de peticion no se tiene formulario de fecha y hora
				return true;
			} else {
				return false;
			}
		}
		// Grupo E --> Los campos necesario son el 0, 1 y 3
	} else if (inputFieldId == 15) {
		if (formInputField.getForm().getFields().get(0).getValue() != null || formInputField.getForm().getFields().get(0).getValue() != ""
			|| formInputField.getForm().getFields().get(1).getValue() != null || formInputField.getForm().getFields().get(1).getValue() != ""
				|| formInputField.getForm().getFields().get(3).getValue() != null || formInputField.getForm().getFields().get(3).getValue() != ""){
			//Una vez sabemos que el campo no esta vacio, Comprobamos si el campo es valido
			if (validarInputFormFields(fpId) != false){
				if (comprobarFechasYFormulario(fpId) == true){
					return true;
				} else {
					return false;
				}
			} else {
				return false;
			}
		}
	} else if (inputFieldId == 99){

		var boolean = false;
		if(formInputField.getForm().isValid()){
			if (comprobarFechasYFormulario(fpId)){
				boolean = true;
			}	
		}
		return boolean;
	} else {
		return false;
	}

}

function comprobarFechasYFormulario(fpId){		// Si devuelve TRUE, todo esta correcto

	var formularioFecha = Ext.getCmp(fpId).attributes.formDateId;	//Id del formulario de fechas y horas
	var dateForm = Ext.getCmp(formularioFecha);

	var cspCombo = Ext.getCmp(fpId+'_idComboCsps_prealta');
	var serviceCombo = Ext.getCmp(fpId+'_idComboServices_prealta');
	var inputFieldCombo = Ext.getCmp(fpId+'_idComboInputField_prealta');
	
	var nivField = Ext.getCmp(fpId).down('component[itemId="front.field.NIV"]');

	var formularioValid = false;
	//Validamos el formulario de las fechas
	if (dateForm.getForm().getFields().get(0).getRawValue() == "" || dateForm.getForm().getFields().get(0).getRawValue() == null 
			|| dateForm.getForm().getFields().get(1).getValue() == "" || dateForm.getForm().getFields().get(1).getValue() == null 
			|| dateForm.getForm().getFields().get(2).getRawValue() == "" || dateForm.getForm().getFields().get(2).getRawValue() == null
			|| dateForm.getForm().getFields().get(3).getValue() == "" || dateForm.getForm().getFields().get(3).getValue() == null){
		return formularioValid;
	} else if (cspCombo.getValue() == null || cspCombo.getValue() == ""){
		if (cspCombo.validate() != true){
			return formularioValid;
		}
	} else if (serviceCombo.getValue() == null || serviceCombo.getValue() == ""){
		if (serviceCombo.validate() != true){
			return formularioValid;
		}
	} else if (inputFieldCombo.getValue() == null || inputFieldCombo.getValue() == ""){
		if (inputFieldCombo.validate() != true){
			return formularioValid;
		}
	} else if(nivField.getValue() == null || nivField.getValue() == ""){ 
		if(ad.actionVariables.CDActivarNIV){
			if(nivField.validate() != true){
				return formularioValid;
			}
		}else{
			formularioValid = true;
		}
	} else {
		if (dateForm.getForm().getFields().get(0).validate() == true && dateForm.getForm().getFields().get(1).validate() == true 
				&& dateForm.getForm().getFields().get(2).validate() == true && dateForm.getForm().getFields().get(3).validate() == true){
			if(ad.actionVariables.CDActivarNIV && nivField.validate() == true){
				formularioValid = true;
			}else if(!ad.actionVariables.CDActivarNIV){			
				formularioValid = true;
			}
		} 
	}
	return formularioValid;
}

function comprobarDatos(obj, fpId){

	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
	var view = preAltaRequest.getView();
	var store = view.getStore();
	var length = store.data.length;

	if (length == 0){
		Ext.create('front.infoMessage').show("INFO","No hay Pre-Altas para guardar");
		return false;
	} else {
		return true;
	}
}


function validarInputFormFields(fpId){

	var formularioId = Ext.getCmp(fpId).attributes.formToAddId;		//Id del formulario segun el catalogueRequest
	var formInputField = Ext.getCmp(formularioId);	

	var length = formInputField.getForm().getFields().length;

	for (var i=0; i<length; i++){
		var field = formInputField.getForm().getFields().get(i);
		if (field.validate() == false){
			return false;
		}
	}

}

/*Creacion del datamodel dinamico.*/
function createCustomDataModel(inputTypeId, preAltaInputFormId, formularioFecha, fpId){

	var inputComboSelData = Ext.getCmp(fpId+'_idComboInputField_prealta').getSelectedRecord().data;
	var cspComboSelData = Ext.getCmp(fpId+'_idComboCsps_prealta').getSelectedRecord().data;
	var nivField = Ext.getCmp(fpId).down('component[itemId="front.field.NIV"]');

	var row = Ext.create('rdhi.preAltaRequestRecord', {
		CSP_ALIAS: cspComboSelData.CSP_ALIAS,
		CSP_SHOW: cspComboSelData.CSP_SHOW

	});
	
	row.set('NIV', nivField.getValue());
	row.set('CSP_ID', cspComboSelData.CSP_ID);
	row.set('INPUT_FIELD_TYPE_ID', inputComboSelData.IN_FIELD_TYPE_ID);
	row.set('IN_FIELD_TYPE_SHOW', inputComboSelData.IN_FIELD_TYPE_SHOW);

	//Comprobamos si existe formulario de fecha.
	if(Ext.getCmp(formularioFecha) != undefined){

		/*Ticket 2994, en lugar de usar el rawvalue de los campos de fechas y horas, usaremos el valor del campo y lo formatearemos.*/
		var fechaIniComboSelData = Ext.getCmp(preAltaInputFormId+'_fromDate').getValue();
		var fechaFinComboSelData = Ext.getCmp(preAltaInputFormId+'_toDate').getValue();
		var horaIniComboSelData = Ext.getCmp(preAltaInputFormId+'_fromHour').getValue();
		var horaFinComboSelData = Ext.getCmp(preAltaInputFormId+'_toHour').getValue();	

		//Formateamos las fechas
		fechaIniComboSelData = formatExtJsDateStr(fechaIniComboSelData);
		fechaFinComboSelData = formatExtJsDateStr(fechaFinComboSelData);

		//Formateamos las horas
		horaIniComboSelData = formatExtJsHourStr(horaIniComboSelData);
		horaFinComboSelData = formatExtJsHourStr(horaFinComboSelData);

		var stringFechaInicio = fechaIniComboSelData + ' '+ horaIniComboSelData;
		var fechaInicio = Ext.Date.parse(stringFechaInicio, 'd/m/Y H:i:s');

		var stringFechaFin = fechaFinComboSelData + ' '+ horaFinComboSelData;
		var fechaFin = Ext.Date.parse(stringFechaFin, 'd/m/Y H:i:s');


		row.set('START_DATE', fechaInicio);
		row.set('END_DATE', fechaFin);
		row.set('FECHA_INICIO', fechaIniComboSelData);
		row.set('FECHA_FIN', fechaFinComboSelData);
		row.set('HORA_INICIO', horaIniComboSelData);
		row.set('HORA_FIN', horaFinComboSelData);
	}



	/** En funci�n del valor del combo, setearemos unos valores y otros en el datamodel y crearemos un campo diferente seg�n corresponda, 
	 * consiguiendo asi un datamodel dinamico m�s ligero.*/	
	switch(inputTypeId){
	case 1:
		//ID en BBDD del pais. Se almacenara en bbdd
		var phoneCodeId = Ext.getCmp(preAltaInputFormId+'_inputFieldType_1_PhoneCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		var fieldValue = Ext.getCmp(preAltaInputFormId +'_inputFieldType_1_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		//Valor en crudo del prefijo del pais.
		var phoneCode = Ext.getCmp(preAltaInputFormId+'_inputFieldType_1_PhoneCode_label').text.replace('+','');
		//Anadimos el prefijo del codigo de pais seleccionado.
		if(phoneCode != null && phoneCode != " "){
			fieldValue = phoneCode + fieldValue;
		}
		row.addField({ name: 'phoneNumber', type: 'string'});
		row.set('phoneNumber', fieldValue);

		row.addField({ name: 'phoneCode', type: 'string'});
		row.set('phoneCode', phoneCodeId);

		//Montamos el qtip y el inputData, que ser�n los datos que mostraremos en la columna "Dato aportado" del Grid.
		row.set('DATO_APORTADO',  fieldValue);
		break;

	case 2:

		//ID en BBDD del pais. Se almacenara en bbdd
		var phoneCodeId = Ext.getCmp(preAltaInputFormId+'_inputFieldType_2_PhoneCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		//Valor en crudo del prefijo del pais.
		var phoneCode = Ext.getCmp(preAltaInputFormId+'_inputFieldType_2_PhoneCode_label').text.replace('+','');
		var fieldValue = Ext.getCmp(preAltaInputFormId +'_inputFieldType_2_'+preAltas.globalVariables.rdhiUserTypeId).getValue();

		//Anadimos el prefijo del codigo de pais seleccionado.
		if(phoneCode != null && phoneCode != " "){
			fieldValue = phoneCode + fieldValue;
		}
		row.addField({ name: 'MSISDN', type: 'string'});
		row.set('MSISDN', fieldValue);

		row.addField({ name: 'phoneCode', type: 'string'});
		row.set('phoneCode', phoneCodeId);

		row.set('DATO_APORTADO',  fieldValue);

		break;

	case 3:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_3_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'IMSI', type: 'string'});
		row.set('IMSI', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 4:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_4_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'IMEI', type: 'string'});
		row.set('IMEI', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 5:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_5_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'ICC', type: 'string'});
		row.set('ICC', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 6:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_6_CountryCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'CountryCodeDNI', type: 'int'});
		row.set('CountryCodeDNI', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_6_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'DNI', type: 'string'});
		row.set('DNI', fieldValue2);

		row.set('DATO_APORTADO',  fieldValue2);

		break;
	case 7:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_7_CountryCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'CountryCodeCIF', type: 'int'});
		row.set('CountryCodeCIF', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_7_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'CIF', type: 'string'});
		row.set('CIF', fieldValue2);

		row.set('DATO_APORTADO',  fieldValue2);

		break;
	case 8:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_8_CountryCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'CountryCodePassport', type: 'int'});
		row.set('CountryCodePassport', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_8_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'Passport', type: 'string'});
		row.set('Passport', fieldValue2);

		row.set('DATO_APORTADO',  fieldValue2);

		break;
	case 9:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_9_CountryCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'CountryCodeNIE', type: 'int'});
		row.set('CountryCodeNIE', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_9_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'NIE', type: 'string'});
		row.set('NIE', fieldValue2);

		row.set('DATO_APORTADO',  fieldValue2);

		break;
	case 10:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_ComboSalutation_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'salutationCode', type: 'int'});
		row.set('salutationCode', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_Name_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'personName', type: 'string'});
		row.set('personName', fieldValue2);

		var fieldValue3 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_MiddleNames_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'midName', type: 'string'});
		row.set('midName', fieldValue3);

		var fieldValue4 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_Surname_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'surname1', type: 'string'});
		row.set('surname1', fieldValue4);

		var fieldValue5 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_SurnamePrefix_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'surname1Prefix', type: 'string'});
		row.set('surname1Prefix', fieldValue5);

		var fieldValue6 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_SurnameSuffix_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'surname1Suffix', type: 'string'});
		row.set('surname1Suffix', fieldValue6);

		var fieldValue7 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_2ndSurname_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'surname2', type: 'string'});
		row.set('surname2', fieldValue7);

		var fieldValue8 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_2ndSurnamePrefix_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'surname2Prefix', type: 'string'});
		row.set('surname2Prefix', fieldValue8);

		var fieldValue9 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_10_2ndSurnameSuffix_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'surname2Suffix', type: 'string'});
		row.set('surname2Suffix', fieldValue9);

		row.set('DATO_APORTADO',  fieldValue2+', '+fieldValue4);

		break;

	case 11:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_StreetName_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'streetName_11', type: 'string'});
		row.set('streetName_11', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_BuldingNumber_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'buildingNumber_11', type: 'string'});
		row.set('buildingNumber_11', fieldValue2);

		var fieldValue3 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_FlatNumber_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'floorNumber_11', type: 'string'});
		row.set('floorNumber_11', fieldValue3);

		var fieldValue4 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_BuldingName_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'buildingName_11', type: 'string'});
		row.set('buildingName_11', fieldValue4);

		var fieldValue5 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_PoBox_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'poBox_11', type: 'string'});
		row.set('poBox_11', fieldValue5);

		var fieldValue6 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_PostalCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'postalCode_11', type: 'string'});
		row.set('postalCode_11', fieldValue6);

		var fieldValue7 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_Province_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'provinceId_11', type: 'int'});
		row.set('provinceId_11', fieldValue7);

		var fieldValue8 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_Town_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'townId_11', type: 'int'});
		row.set('townId_11', fieldValue8);
		var field8RawValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_Town_'+preAltas.globalVariables.rdhiUserTypeId).getRawValue();

		var fieldValue9 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_11_Country_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'countryId_11', type: 'int'});
		row.set('countryId_11', fieldValue9);

		row.set('DATO_APORTADO',  fieldValue+', '+field8RawValue);

		break;
	case 12:

		var fieldValue = Ext.getCmp( preAltaInputFormId+'_inputFieldType_12_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'cabinSup', type: 'string'});
		row.set('cabinSup', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 13:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_StreetName_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'streetName_13', type: 'string'});
		row.set('streetName_13', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_BuldingNumber_'+preAltas.globalVariables.rdhiUserTypeId).getValue();

		row.addField({ name: 'buildingNumber_13', type: 'string'});
		row.set('buildingNumber_13', fieldValue2);

		var fieldValue3 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_FlatNumber_'+preAltas.globalVariables.rdhiUserTypeId).getValue();

		row.addField({ name: 'floorNumber_13', type: 'string'});
		row.set('floorNumber_13', fieldValue3);

		var fieldValue4 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_BuldingName_'+preAltas.globalVariables.rdhiUserTypeId).getValue();

		row.addField({ name: 'buildingName_13', type: 'string'});
		row.set('buildingName_13', fieldValue4);

		var fieldValue5 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_PoBox_'+preAltas.globalVariables.rdhiUserTypeId).getValue();

		row.addField({ name: 'poBox_13', type: 'string'});
		row.set('poBox_13', fieldValue5);

		var fieldValue6 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_PostalCode_'+preAltas.globalVariables.rdhiUserTypeId).getValue();

		row.addField({ name: 'postalCode_13', type: 'string'});
		row.set('postalCode_13', fieldValue6);

		var fieldValue7 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_Province_'+preAltas.globalVariables.rdhiUserTypeId).getValue();

		row.addField({ name: 'provinceId_13', type: 'int'});
		row.set('provinceId_13', fieldValue7);

		var fieldValue8 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_Town_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'townId_13', type: 'int'});
		row.set('townId_13', fieldValue8);
		var field8RawValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_Town_'+preAltas.globalVariables.rdhiUserTypeId).getRawValue();

		var fieldValue9 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_13_Country_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'countryId_13', type: 'int'});
		row.set('countryId_13', fieldValue9);

		row.set('DATO_APORTADO',  fieldValue+', '+field8RawValue);

		break;
	case 14:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_14_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'cellId', type: 'string'});
		row.set('cellId', fieldValue);	

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 15:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_15_Longitude_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'longitude', type: 'string'});
		row.set('longitude', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_15_Latitude_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'latitude', type: 'string'});
		row.set('latitude', fieldValue2);

		var fieldValue3 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_15_Azimuth_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'azimuth', type: 'int'});
		row.set('azimuth', fieldValue3);

		var fieldValue4 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_15_ComboMapDatum_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'mapDatumId', type: 'int'});
		row.set('mapDatumId', fieldValue4);

		row.set('DATO_APORTADO',  fieldValue+', '+fieldValue2 +', '+fieldValue3 +', '+fieldValue4);


		break;
	case 16:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_16_ComboType_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'serialTypeId', type: 'int'});
		row.set('serialTypeId', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_16_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'serialNumber', type: 'string'});
		row.set('serialNumber', fieldValue2);

		row.set('DATO_APORTADO', fieldValue2);

		break;
	case 17:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_17_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'IP', type: 'string'});
		row.set('IP', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 18:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_18_IP_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'IP_18', type: 'string'});
		row.set('IP_18', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_18_Port_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'portNumber', type: 'int'});
		row.set('portNumber', fieldValue2);

		row.set('DATO_APORTADO',  fieldValue+':'+fieldValue2);

		break;
	case 19:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_19_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'MAC', type: 'string'});
		row.set('MAC', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 20:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_20_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'email', type: 'string'});
		row.set('email', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 21:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_21_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'creditNumber', type: 'string'});
		row.set('creditNumber', fieldValue);

		var fieldValue2 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_21_Importe_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'cardAmount', type: 'int'});
		row.set('cardAmount', fieldValue2);

		var fieldValue3 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_21_Fecha_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'paymentDate', type: 'date', format: 'YmdHis*'});
		row.set('paymentDate', fieldValue3);

		var fieldValue4 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_21_Hora_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'paymentHour', type: 'date', format: 'YmdHis*'});
		row.set('paymentHour', fieldValue4);

		row.set('DATO_APORTADO',  fieldValue);

		var stringFechaPago = formatExtJsDateStr(Ext.getCmp(preAltaInputFormId+'_inputFieldType_21_Fecha_'+preAltas.globalVariables.rdhiUserTypeId).getValue() )+ ' ' + Ext.getCmp(preAltaInputFormId+'_inputFieldType_21_Hora_'+preAltas.globalVariables.rdhiUserTypeId).getRawValue();
		var fechaPago = Ext.Date.parse(stringFechaPago, 'd/m/Y H:i');
		row.set('PAY_DATE', fechaPago);


		break;
	case 22:

		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_22_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'accountNumber', type: 'string'});
		row.set('accountNumber', fieldValue);

		var fieldValue2 = Ext.getCmp( preAltaInputFormId+'_inputFieldType_22_Importe_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'accountAmount', type: 'int'});
		row.set('accountAmount', fieldValue2);

		var fieldValue3 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_22_Fecha_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'accountPayDate', type: 'date', dateFormat: 'YmdHis*'});
		row.set('accountPayDate', fieldValue3);

		var fieldValue4 = Ext.getCmp(preAltaInputFormId+'_inputFieldType_22_Hora_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.addField({ name: 'accountPayHour', type: 'date', dateFormat: 'YmdHis*'});
		row.set('accountPayHour', fieldValue4);

		row.set('DATO_APORTADO',  fieldValue);

		var stringFechaPago = formatExtJsDateStr(Ext.getCmp(preAltaInputFormId+'_inputFieldType_22_Fecha_'+preAltas.globalVariables.rdhiUserTypeId).getValue() )+ ' ' + Ext.getCmp(preAltaInputFormId+'_inputFieldType_22_Hora_'+preAltas.globalVariables.rdhiUserTypeId).getRawValue();
		var fechaPago = Ext.Date.parse(stringFechaPago, 'd/m/Y H:i');
		row.set('PAY_DATE', fechaPago);

		break;
	case 99:
		var fieldValue = Ext.getCmp(preAltaInputFormId+'_inputFieldType_99_'+preAltas.globalVariables.rdhiUserTypeId).getValue();
		row.set('DATO_APORTADO', fieldValue.trim());
		row.addField({ name: 'noStructText', type: 'string'});
		row.set('noStructText', fieldValue.trim());
		break;
	}

	return row;
}

/*Funcion para comprobar si un valor se encuentra dentro de un array*/
function valueInArray (value, array){
	var check = array.indexOf(value) > -1;
	return check;
}

/*funcion para comprobar si un valor se encuentra dentro de un array para navegadores no compatibles.*/
function valueInArrayCompatible(value, array){

	var exist = false;
	/*En navegadores antiguos como IE8 no se soporta el indexOf, por lo que en caso de que no este definido haremos 
	 * la comprobacion del contenido del array de forma manual.*/
	if (!array.indexOf) {
		for (var index = 0; index < array.length; index++) {
			if (array[index] == value) {
				exist = true;
			}
		}
	}else{
		exist = valueInArray(value, array);
	}
	return exist;
}

/*Funcion para borrar los valores de las preAltas insertados en BBDD en caso de que se produzca un error*/
function rollback(preAltaReqData, inputFieldType, dict_prealtas){

	Ext.Ajax.request({
		url : 'DeleteInputFields',
		method : 'POST',
		params : {
			jsonArray: preAltaReqData,	
			inFieldType: inputFieldType
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se han eliminado correctamente los inputFields de las peticiones de Pre-Altas.&audit=false',
					method: 'POST'
				});  
			}
		},
		failure: function(result){
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al eliminar los inputFields de las peticiones de Pre-Alta de la BBDD',
				method: 'POST'
			});  			
		},
		callback: function(result){
			Ext.Ajax.request({
				url : 'DeletePreAltasRequests',
				method : 'POST',
				params : {
					jsonArray: preAltaReqData,	
					inFieldType: inputFieldType
				},
				success : function(result) {
					var json = doJSON(result.responseText);

					if(json.success){
						Ext.Ajax.request({
							url : 'WriteLog?error_info=info&mensaje=Se han eliminado correctamente las peticiones de Pre-Altas&audit=false',
							method: 'POST'
						});  
					}
				},
				failure: function(result){
					Ext.Ajax.request({
						url : 'WriteLog?error_c=error&mensaje=ERROR al eliminar las peticiones de Pre-Alta de BBDD',
						method: 'POST'
					});  		
				},
				callback: function(result){
					rollbackPreAltas(dict_prealtas);
				}

			});
		}
	});
}

function rollbackPreAltas(preAltasIds){

	Ext.Ajax.request({
		url : 'DeletePreAltas',
		method : 'POST',
		params : {	
			jsonArray: preAltasIds
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se han eliminado correctamente de BBDD las peticiones de Pre-Altas&audit=false',
					method: 'POST'
				});  
			}
		},
		failure: function(result){
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al eliminar las Pre-Altas de BBDD',
				method: 'POST'
			});  			
		}
	});

}