/**
 * Funcion que se habilita cuando se hace click en el bot�n Anadir
 * @param obj
 * @param fpId
 */
function onButtonAnadirClicked(obj, fpId) {
	//Id del formulario de fechas y horas
	var formularioFecha;

	if(Ext.getCmp(fpId).attributes != undefined && Ext.getCmp(fpId).attributes.formDateId!='' && Ext.getCmp(fpId).attributes.formDateId!=undefined){
		formularioFecha = Ext.getCmp(fpId).attributes.formDateId;
	}
	else if(Ext.getCmp(fpId + '_warrantPetitionsForm').attributes != undefined && Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId!='' && Ext.getCmp(fpId+ '_warrantPetitionsForm').attributes.formToAddId!=undefined){
		formularioFecha = Ext.getCmp(fpId + '_warrantPetitionsForm').attributes.formDateId;
	}

	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
	/*Cada vez que a�adamos peticiones al grid, deseleccionamos las seleccionadas si es que las hay*/
	if (preAltaRequest.getSelectionModel().getSelection().length != 0){
		preAltaRequest.getSelectionModel().deselectAll();
	}

	var inputTypeId = Ext.getCmp(fpId + '_idComboInputFieldTypes_simpleForm').getValue();
	var arrayOld = preAltaRequest.getStore().data.items; // Array con los datos que habia en el grid de prealta anteriormente

	var formDatosPrealtaId = fpId + '_datosPeticion';

	//Deshabilitamos el combo de Operadoras ya que no podremos modificarle una vez tengamos Peticiones de CD a Enviar.
	Ext.getCmp(fpId + '_idComboCSPWarrant').setDisabled(true);
	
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

/*Creacion del datamodel dinamico.*/
function createCustomDataModel(inputTypeId, peticionFrontId, formularioFecha, fpId){

	var mainPanel = Ext.getCmp(fpId);
	
	var inputComboSelData = Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').getSelectedRecord().data;
	var cspComboSelData = Ext.getCmp(fpId+'_idComboCSPWarrant').getSelectedRecord().data;

	var niv = mainPanel.down('component[itemId="front.field.NIV"]').getValue();
	
	var row = Ext.create('front.cdRequestRecord', {
		CSP_ALIAS: cspComboSelData.CSP_ALIAS
	});
	row.set('CSP_SHOW',cspComboSelData.CSP_SHOW);
	row.set('CSP_ID', cspComboSelData.CSP_ID);
	row.set('INPUT_FIELD_TYPE_ID', inputComboSelData.IN_FIELD_TYPE_ID);
	row.set('IN_FIELD_TYPE_SHOW', inputComboSelData.IN_FIELD_TYPE_SHOW);
	row.set('PRIORITY_ID',Ext.getCmp(fpId + '_idComboPriorities').value);
	row.set('BEFORE_REQUEST_ID', Ext.getCmp(fpId + '_idBeforeRequestIdText').getRawValue());
	row.set('ADDITIONAL_ATTACHMENT_ID' , 0);
	row.set('COMMENTS',"");
	row.set('COMMENTS_TO_ADMIN',"");
	row.set('NIV', niv);
	
	//Comprobamos si existe formulario de fecha.
	if(Ext.getCmp(formularioFecha) != undefined){
		
		/*Ticket 2994, en lugar de usar el rawvalue de los campos de fechas y horas, usaremos el valor del campo y lo formatearemos.*/
		var fechaIniComboSelData = Ext.getCmp(fpId+'_fromDate').getValue();
		var fechaFinComboSelData = Ext.getCmp(fpId+'_toDate').getValue();
		var horaIniComboSelData = Ext.getCmp(fpId+'_fromHour').getValue();
		var horaFinComboSelData = Ext.getCmp(fpId+'_toHour').getValue();
		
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
		var phoneCodeId = Ext.getCmp(fpId+'_inputFieldType_1_PhoneCode_'+front.globalVariables.rdhiRequestId).getValue();
		var fieldValue = Ext.getCmp(fpId +'_inputFieldType_1_'+front.globalVariables.rdhiRequestId).getValue();
		//Valor en crudo del prefijo del pais.
		var phoneCode = Ext.getCmp(fpId+'_inputFieldType_1_PhoneCode_label').text.replace('+','');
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
		var phoneCodeId = Ext.getCmp(fpId+'_inputFieldType_2_PhoneCode_'+front.globalVariables.rdhiRequestId).getValue();
		//Valor en crudo del prefijo del pais.
		var phoneCode = Ext.getCmp(fpId+'_inputFieldType_2_PhoneCode_label').text.replace('+','');
		var fieldValue = Ext.getCmp(fpId +'_inputFieldType_2_'+front.globalVariables.rdhiRequestId).getValue();
		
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

		var fieldValue = Ext.getCmp(fpId +'_inputFieldType_3_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IMSI', type: 'string'});
		row.set('IMSI', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 4:

		var fieldValue = Ext.getCmp(fpId +'_inputFieldType_4_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IMEI', type: 'string'});
		row.set('IMEI', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 5:

		var fieldValue = Ext.getCmp(fpId +'_inputFieldType_5_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'ICC', type: 'string'});
		row.set('ICC', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 6:
		var combo = Ext.getCmp(fpId +'_inputFieldType_6_CountryCode_'+front.globalVariables.rdhiRequestId);
		var record = combo.getSelectedRecord();
		
		var fieldValue = combo.getValue();
		row.addField({ name: 'CountryCodeDNI', type: 'int'});
		row.set('CountryCodeDNI', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_6_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'DNI', type: 'string'});
		row.set('DNI', fieldValue2);

		//Solo para visualizacion del dato
		fieldValue2 =record.data.COUNTRY_CODE+'-'+ 'DNI'+'-'+fieldValue2;
		row.set('DATO_APORTADO',  fieldValue2);

		break;
	case 7:
		var combo = Ext.getCmp(fpId +'_inputFieldType_7_CountryCode_'+front.globalVariables.rdhiRequestId);
		var record = combo.getSelectedRecord();
		
		var fieldValue = combo.getValue();
		row.addField({ name: 'CountryCodeCIF', type: 'int'});
		row.set('CountryCodeCIF', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_7_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'CIF', type: 'string'});
		row.set('CIF', fieldValue2);

		//Solo para visualizacion del dato
		fieldValue2 =record.data.COUNTRY_CODE+'-'+ 'CIF'+'-'+fieldValue2;
		row.set('DATO_APORTADO',  fieldValue2);
		break;
		
	case 8:
		var combo = Ext.getCmp(fpId +'_inputFieldType_8_CountryCode_'+front.globalVariables.rdhiRequestId);
		var record = combo.getSelectedRecord();
		
		var fieldValue = combo.getValue();
		row.addField({ name: 'CountryCodePassport', type: 'int'});
		row.set('CountryCodePassport', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_8_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'Passport', type: 'string'});
		row.set('Passport', fieldValue2);

		
		//Solo para visualizacion del dato
		fieldValue2 =record.data.COUNTRY_CODE+'-'+ 'PASAPORTE'+'-'+fieldValue2;
		row.set('DATO_APORTADO',  fieldValue2);
		break;
		
	case 9:
		var combo = Ext.getCmp(fpId +'_inputFieldType_9_CountryCode_'+front.globalVariables.rdhiRequestId);
		var record = combo.getSelectedRecord();
		
		var fieldValue = combo.getValue();
		row.addField({ name: 'CountryCodeNIE', type: 'int'});
		row.set('CountryCodeNIE', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_9_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'NIE', type: 'string'});
		row.set('NIE', fieldValue2);

		
		//Solo para visualizacion del dato
		fieldValue2 =record.data.COUNTRY_CODE+'-'+ 'NIE'+'-'+fieldValue2;
		row.set('DATO_APORTADO',  fieldValue2);		
		break;
		
	case 10:

		var fieldValue = Ext.getCmp(fpId +'_inputFieldType_10_ComboSalutation_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'salutationCode', type: 'int'});
		row.set('salutationCode', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_10_Name_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'personName', type: 'string'});
		row.set('personName', fieldValue2);

		var fieldValue3 = Ext.getCmp(fpId+'_inputFieldType_10_MiddleNames_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'midName', type: 'string'});
		row.set('midName', fieldValue3);

		var fieldValue4 = Ext.getCmp(fpId+'_inputFieldType_10_Surname_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname1', type: 'string'});
		row.set('surname1', fieldValue4);

		var fieldValue5 = Ext.getCmp(fpId+'_inputFieldType_10_SurnamePrefix_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname1Prefix', type: 'string'});
		row.set('surname1Prefix', fieldValue5);

		var fieldValue6 = Ext.getCmp(fpId+'_inputFieldType_10_SurnameSuffix_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname1Suffix', type: 'string'});
		row.set('surname1Suffix', fieldValue6);

		var fieldValue7 = Ext.getCmp(fpId+'_inputFieldType_10_2ndSurname_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname2', type: 'string'});
		row.set('surname2', fieldValue7);

		var fieldValue8 = Ext.getCmp(fpId+'_inputFieldType_10_2ndSurnamePrefix_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname2Prefix', type: 'string'});
		row.set('surname2Prefix', fieldValue8);

		var fieldValue9 = Ext.getCmp(fpId+'_inputFieldType_10_2ndSurnameSuffix_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname2Suffix', type: 'string'});
		row.set('surname2Suffix', fieldValue9);

		row.set('DATO_APORTADO',  fieldValue2+', '+fieldValue4);

		break;

	case 11:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_11_StreetName_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'streetName_11', type: 'string'});
		row.set('streetName_11', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_11_BuldingNumber_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'buildingNumber_11', type: 'string'});
		row.set('buildingNumber_11', fieldValue2);

		var fieldValue3 = Ext.getCmp(fpId+'_inputFieldType_11_FlatNumber_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'floorNumber_11', type: 'string'});
		row.set('floorNumber_11', fieldValue3);

		var fieldValue4 = Ext.getCmp(fpId+'_inputFieldType_11_BuldingName_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'buildingName_11', type: 'string'});
		row.set('buildingName_11', fieldValue4);

		var fieldValue5 = Ext.getCmp(fpId+'_inputFieldType_11_PoBox_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'poBox_11', type: 'string'});
		row.set('poBox_11', fieldValue5);

		var fieldValue6 = Ext.getCmp(fpId+'_inputFieldType_11_PostalCode_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'postalCode_11', type: 'string'});
		row.set('postalCode_11', fieldValue6);

		var fieldValue7 = Ext.getCmp(fpId+'_inputFieldType_11_Province_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'provinceId_11', type: 'int'});
		row.set('provinceId_11', fieldValue7);

		var fieldValue8 = Ext.getCmp(fpId+'_inputFieldType_11_Town_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'townId_11', type: 'int'});
		row.set('townId_11', fieldValue8);
		var field8RawValue = Ext.getCmp(fpId+'_inputFieldType_11_Town_'+front.globalVariables.rdhiRequestId).getRawValue();

		var fieldValue9 = Ext.getCmp(fpId+'_inputFieldType_11_Country_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'countryId_11', type: 'int'});
		row.set('countryId_11', fieldValue9);

		row.set('DATO_APORTADO',  fieldValue+', '+field8RawValue);

		break;
	case 12:

		var fieldValue = Ext.getCmp( fpId+'_inputFieldType_12_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'cabinSup', type: 'string'});
		row.set('cabinSup', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 13:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_13_StreetName_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'streetName_13', type: 'string'});
		row.set('streetName_13', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_13_BuldingNumber_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'buildingNumber_13', type: 'string'});
		row.set('buildingNumber_13', fieldValue2);

		var fieldValue3 = Ext.getCmp(fpId+'_inputFieldType_13_FlatNumber_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'floorNumber_13', type: 'string'});
		row.set('floorNumber_13', fieldValue3);

		var fieldValue4 = Ext.getCmp(fpId+'_inputFieldType_13_BuldingName_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'buildingName_13', type: 'string'});
		row.set('buildingName_13', fieldValue4);

		var fieldValue5 = Ext.getCmp(fpId+'_inputFieldType_13_PoBox_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'poBox_13', type: 'string'});
		row.set('poBox_13', fieldValue5);

		var fieldValue6 = Ext.getCmp(fpId+'_inputFieldType_13_PostalCode_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'postalCode_13', type: 'string'});
		row.set('postalCode_13', fieldValue6);

		var fieldValue7 = Ext.getCmp(fpId+'_inputFieldType_13_Province_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'provinceId_13', type: 'int'});
		row.set('provinceId_13', fieldValue7);

		var fieldValue8 = Ext.getCmp(fpId+'_inputFieldType_13_Town_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'townId_13', type: 'int'});
		row.set('townId_13', fieldValue8);
		var field8RawValue = Ext.getCmp(fpId+'_inputFieldType_13_Town_'+front.globalVariables.rdhiRequestId).getRawValue();

		var fieldValue9 = Ext.getCmp(fpId+'_inputFieldType_13_Country_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'countryId_13', type: 'int'});
		row.set('countryId_13', fieldValue9);

		row.set('DATO_APORTADO',  fieldValue+', '+field8RawValue);

		break;
	case 14:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_14_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'cellId', type: 'string'});
		row.set('cellId', fieldValue);	

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 15:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_15_Longitude_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'longitude', type: 'string'});
		row.set('longitude', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_15_Latitude_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'latitude', type: 'string'});
		row.set('latitude', fieldValue2);

		var fieldValue3 = Ext.getCmp(fpId+'_inputFieldType_15_Azimuth_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'azimuth', type: 'int'});
		row.set('azimuth', fieldValue3);

		var fieldValue4 = Ext.getCmp(fpId+'_inputFieldType_15_ComboMapDatum_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'mapDatumId', type: 'int'});
		row.set('mapDatumId', fieldValue4);

		row.set('DATO_APORTADO',  fieldValue+', '+fieldValue2 +', '+fieldValue3 +', '+fieldValue4);


		break;
	case 16:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_16_ComboType_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'serialTypeId', type: 'int'});
		row.set('serialTypeId', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_16_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'serialNumber', type: 'string'});
		row.set('serialNumber', fieldValue2);

		row.set('DATO_APORTADO', fieldValue2);

		break;
	case 17:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_17_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IP', type: 'string'});
		row.set('IP', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 18:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_18_IP_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IP_18', type: 'string'});
		row.set('IP_18', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_18_Port_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'portNumber', type: 'int'});
		row.set('portNumber', fieldValue2);

		row.set('DATO_APORTADO',  fieldValue+':'+fieldValue2);

		break;
	case 19:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_19_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'MAC', type: 'string'});
		row.set('MAC', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 20:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_20_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'email', type: 'string'});
		row.set('email', fieldValue);

		row.set('DATO_APORTADO',  fieldValue);

		break;
	case 21:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_21_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'creditNumber', type: 'string'});
		row.set('creditNumber', fieldValue);

		var fieldValue2 = Ext.getCmp(fpId+'_inputFieldType_21_Importe_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'cardAmount', type: 'int'});
		row.set('cardAmount', fieldValue2);

		var fieldValue3 = Ext.getCmp(fpId+'_inputFieldType_21_Fecha_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'paymentDate', type: 'date', format: 'YmdHis*'});
		row.set('paymentDate', fieldValue3);

		var fieldValue4 = Ext.getCmp(fpId+'_inputFieldType_21_Hora_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'paymentHour', type: 'date', format: 'YmdHis*'});
		row.set('paymentHour', fieldValue4);

		row.set('DATO_APORTADO',  fieldValue);

		var stringFechaPago = formatExtJsDateStr(Ext.getCmp(fpId+'_inputFieldType_21_Fecha_'+front.globalVariables.rdhiRequestId).getValue()) + ' ' + Ext.getCmp(fpId+'_inputFieldType_21_Hora_'+front.globalVariables.rdhiRequestId).getRawValue() ;
		
		var fechaPago = Ext.Date.parse(stringFechaPago, 'd/m/Y H:i');
		row.set('PAY_DATE', fechaPago);


		break;
	case 22:

		var fieldValue = Ext.getCmp(fpId+'_inputFieldType_22_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'accountNumber', type: 'string'});
		row.set('accountNumber', fieldValue);

		var fieldValue2 = Ext.getCmp( fpId+'_inputFieldType_22_Importe_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'accountAmount', type: 'int'});
		row.set('accountAmount', fieldValue2);

		var fieldValue3 = Ext.getCmp(fpId+'_inputFieldType_22_Fecha_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'accountPayDate', type: 'date', dateFormat: 'YmdHis*'});
		row.set('accountPayDate', fieldValue3);

		var fieldValue4 = Ext.getCmp(fpId+'_inputFieldType_22_Hora_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'accountPayHour', type: 'date', dateFormat: 'YmdHis*'});
		row.set('accountPayHour', fieldValue4);

		row.set('DATO_APORTADO',  fieldValue);

		var stringFechaPago = formatExtJsDateStr(Ext.getCmp(fpId+'_inputFieldType_22_Fecha_'+front.globalVariables.rdhiRequestId).getValue()) + ' ' + Ext.getCmp(fpId+'_inputFieldType_22_Hora_'+front.globalVariables.rdhiRequestId).getRawValue() ;
		var fechaPago = Ext.Date.parse(stringFechaPago, 'd/m/Y H:i');
		row.set('PAY_DATE', fechaPago);

		break;
	case 99:
		//Inicializamos este campo para que no se produzca un error en la comprobacion de las peticiones tipo 99 de backend
		var fieldEmpty = '';
		row.addField({ name: 'noStructText', type: 'string'});
		row.set('noStructText', fieldEmpty);
		row.set('DATO_APORTADO',  fieldEmpty);
		break;
	}

	return row;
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
		if (fechaOld.getHours() === fechaNew.getHours() && fechaOld.getMinutes() === fechaNew.getMinutes()){
			fechaRegistroExiste = true;
		}
	}

	return fechaRegistroExiste;
}

function getGridPeticionesHIA(fpId,formOrGrid){

	getGridPeticionesHIA = 
		Ext.create('front.panel.gridPetitionPanel.GridDrReqs', {
			store: Ext.create('front.StoreCatalogueRequestsMultiRequestGrid', {}),
			id : fpId + '_peticionCdCatalogue_grid',
			attributes:{
				fpId: fpId
			},
			dockedItems: [{
				itemId: 'front.drPetitionsGrid.gridPeticionesCdEnviar' + front.globalVariables.formOrGrid,
				xtype: 'toolbar',
				dock: 'left',
				padding: '10 0 0 0',
				items: [

				        //Bot�n de RECHAZO de peticiones
				        Ext.create('front.button', {
				        	itemId: 'rdhiGridRejectedButton' + front.globalVariables.formOrGrid,
				        	tooltip: front.multilanguage.frontDAPI.drPetitionsGrid.eliminarPeticionesTooltip[front.language],
				        	iconCls: 'deleteHiaPetition',
				        	iconAlign: 'left',
				        	scale: 'large',
				        	disabled: true,
				        	listeners: {
				        		click: function() {
				        			if(front.globalVariables.ModuleId == front.auditVariables.CD_MODULE || front.globalVariables.ModuleId == front.auditVariables.WARRANT_MODULE){
				        				borradoPeticionesConservacionDatos(me.attributes.fpId);
				        			}
				        			else if(front.globalVariables.ModuleId == front.auditVariables.PREALTA_MODULE){
				        				borradoPeticionesPreAlta(me.attributes.fpId);
				        			}
				        		}
				        	}
				        }),
				        // Bot�n que genera DATOS ADICIONALES  
				        Ext.create('front.button', {
				        	itemId: 'rdhiGridAdditionalInfo' + front.globalVariables.formOrGrid,
				        	tooltip: front.multilanguage.frontDAPI.drPetitionsGrid.addInfoButton[front.language],
				        	iconCls: 'additionalInfo',
				        	iconAlign: 'left',
				        	scale: 'large',
				        	disabled: true,
				        	listeners: {
				        		click: function() {
				        			if(front.globalVariables.ModuleId == front.auditVariables.CD_MODULE){
				        				ventanaInformacionAdicionalConservacionDatos(me.attributes.fpId,this);
				        			}
				        			else if(front.globalVariables.ModuleId == front.auditVariables.PREALTA_MODULE){
				        				ventanaInformacionAdicionalPrealta(me.attributes.fpId,this);
				        			}

				        		}
				        	}
				        })
				        ]
			}]
		});
	return getGridPeticionesHIA;
}