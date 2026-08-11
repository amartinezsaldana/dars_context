//En este fichero tendremos que incluir aquellas funciones que usaremos en las ventanas del grid de generacion de peticiones multiples.

/************************************************************************/
function onGridCatalogReqSelect(combo, windowId) {

	//Llamamos a al funcion que obtiene el parametro de entrada requerido y modifica el fieldlabel del formulario
	obtainInputFieldForm(combo, windowId);
}

//Funcion que obtiene el parametro de entrada requerido y modifica el fieldlabel del formulario
function obtainInputFieldForm(combo, windowId) {

	var comboValue = combo.getValue();

	//eliminar el formulario que hubiese
	removeInputFormFromPanel(windowId);

	//aNadimos el formulario correspondiente al inputFieldType obtenido
	formType = 'front.inputForm_'+comboValue;
	formToAdd = Ext.create(formType, {
		id: windowId+'_inputForm_'+comboValue+'_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId+'_datoAportado',
		attributes:{
			fpId: windowId
		}
	});

	Ext.getCmp(windowId+'_requestFieldsetGrid').add(formToAdd);
	Ext.getCmp(windowId+'_requestFieldsetGrid').updateLayout();	

}

//Funcion que elimina el formulario que habia, si estaba definido.
function removeInputFormFromPanel(windowId){
	if (typeof formToAdd != 'undefined')
	{
		Ext.getCmp(windowId+'_requestFieldsetGrid').remove(formToAdd);
		Ext.getCmp(windowId+'_requestFieldsetGrid').updateLayout();
	} 
}

/*Creacion del datamodel dinamico.*/
function setModelData(requestNumber, recDataType, reqRspDataId, windowId){

	var row = Ext.create('rdhi.multiRequestDatoAportadoModel', {      	                      	       	  
		requestNumber: requestNumber, // Obtenemos este dato pasandolo desde la fila del grid principal
		inFieldData: Ext.getCmp(windowId+'_idInputFieldComboWAD').getRawValue(),
		inFieldDataId: Ext.getCmp(windowId+'_idInputFieldComboWAD').getValue(),
		rData: recDataType,
		rDataId: reqRspDataId,
		catalogRequest: Ext.getCmp(windowId+'_idCatalogRequestComboWAD').getRawValue(),
		catalogRequestId: Ext.getCmp(windowId+'_idCatalogRequestComboWAD').getValue(),
		status: rdhi.globalVariables.multiRequestStatusPending,
		//warrantAttachmentId: Ext.getCmp(windowId+'_warrantAttachmentId').getValue()
	});

	/** En función del valor del combo, setearemos unos valores y otros en el datamodel y crearemos un campo diferente según corresponda, 
	 * consiguiendo asi un datamodel dinamico más ligero.*/	
	switch(Ext.getCmp(windowId+'_idInputFieldComboWAD').getValue()){
	case 1:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_1_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'phoneNumber', type: 'string'});
		row.set('phoneNumber', fieldValue);
		//Montamos el qtip y el inputData, que serán los datos que mostraremos en la columna "Dato aportado" del Grid.
		row.set('inputData',  fieldValue);
		row.set('qTip',  'telefono: ' +fieldValue);
		break;
	case 2:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_2_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'MSISDN', type: 'string'});
		row.set('MSISDN', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'MSISDN: ' +fieldValue);

		break;
	case 3:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_3_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IMSI', type: 'string'});
		row.set('IMSI', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'IMSI: ' +fieldValue);

		break;
	case 4:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_4_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IMEI', type: 'string'});
		row.set('IMEI', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'IMEI: ' +fieldValue);

		break;
	case 5:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_5_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'ICC', type: 'string'});
		row.set('ICC', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'ICC: ' +fieldValue);

		break;
	case 6:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_6_CountryCode_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'CountryCodeDNI', type: 'int'});
		row.set('CountryCodeDNI', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_6_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'DNI', type: 'string'});
		row.set('DNI', fieldValue2);

		row.set('inputData',  fieldValue2);
		row.set('qTip',  'numero autenticacion: '+ fieldValue+ '-DNI ' +fieldValue2);

		break;
	case 7:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_7_CountryCode_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'CountryCodeCIF', type: 'int'});
		row.set('CountryCodeCIF', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_7_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'CIF', type: 'string'});
		row.set('CIF', fieldValue2);

		row.set('inputData',  fieldValue2);
		row.set('qTip',  'numero autenticacion: '+ fieldValue+ '-CIF ' +fieldValue2);

		break;
	case 8:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_8_CountryCode_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'CountryCodePassport', type: 'int'});
		row.set('CountryCodePassport', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_8_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'Passport', type: 'string'});
		row.set('Passport', fieldValue2);

		row.set('inputData',  fieldValue2);
		row.set('qTip',  'numero autenticacion: '+ fieldValue+ '-Passport ' +fieldValue2);

		break;
	case 9:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_9_CountryCode_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'CountryCodeNIE', type: 'int'});
		row.set('CountryCodeNIE', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_9_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'NIE', type: 'string'});
		row.set('NIE', fieldValue2);

		row.set('inputData',  fieldValue2);
		row.set('qTip',  'numero autenticacion: '+ fieldValue+ '-NIE ' +fieldValue2);

		break;
	case 10:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_10_ComboSalutation_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'salutationCode', type: 'int'});
		row.set('salutationCode', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_10_Name_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'personName', type: 'string'});
		row.set('personName', fieldValue2);

		var fieldValue3 = Ext.getCmp(windowId+'_inputFieldType_10_MiddleNames_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'midName', type: 'string'});
		row.set('midName', fieldValue3);

		var fieldValue4 = Ext.getCmp(windowId+'_inputFieldType_10_Surname_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname1', type: 'string'});
		row.set('surname1', fieldValue4);

		var fieldValue5 = Ext.getCmp(windowId+'_inputFieldType_10_SurnamePrefix_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname1Prefix', type: 'string'});
		row.set('surname1Prefix', fieldValue5);

		var fieldValue6 = Ext.getCmp(windowId+'_inputFieldType_10_SurnameSuffix_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname1Suffix', type: 'string'});
		row.set('surname1Suffix', fieldValue6);

		var fieldValue7 = Ext.getCmp(windowId+'_inputFieldType_10_2ndSurname_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname2', type: 'string'});
		row.set('surname2', fieldValue7);

		var fieldValue8 = Ext.getCmp(windowId+'_inputFieldType_10_2ndSurnamePrefix_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname2Prefix', type: 'string'});
		row.set('surname2Prefix', fieldValue8);

		var fieldValue9 = Ext.getCmp(windowId+'_inputFieldType_10_2ndSurnameSuffix_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'surname2Suffix', type: 'string'});
		row.set('surname2Suffix', fieldValue9);

		row.set('inputData',  fieldValue2+', '+fieldValue3);
		row.set('qTip',  'Nombre: ' +fieldValue2 + ' Apellido: '+ fieldValue4);

		break;

	case 11:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_11_StreetName_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'streetName_11', type: 'string'});
		row.set('streetName_11', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_11_BuldingNumber_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'buildingNumber_11', type: 'string'});
		row.set('buildingNumber_11', fieldValue2);

		var fieldValue3 = Ext.getCmp(windowId+'_inputFieldType_11_FlatNumber_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'floorNumber_11', type: 'string'});
		row.set('floorNumber_11', fieldValue3);

		var fieldValue4 = Ext.getCmp(windowId+'_inputFieldType_11_BuldingName_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'buildingName_11', type: 'string'});
		row.set('buildingName_11', fieldValue4);

		var fieldValue5 = Ext.getCmp(windowId+'_inputFieldType_11_PoBox_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'poBox_11', type: 'string'});
		row.set('poBox_11', fieldValue5);

		var fieldValue6 = Ext.getCmp(windowId+'_inputFieldType_11_PostalCode_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'postalCode_11', type: 'string'});
		row.set('postalCode_11', fieldValue6);

		var fieldValue7 = Ext.getCmp(windowId+'_inputFieldType_11_Province_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'provinceId_11', type: 'int'});
		row.set('provinceId_11', fieldValue7);

		var fieldValue8 = Ext.getCmp(windowId+'_inputFieldType_11_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'townId_11', type: 'int'});
		row.set('townId_11', fieldValue8);
		var field8RawValue = Ext.getCmp(windowId+'_inputFieldType_11_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getRawValue();

		var fieldValue9 = Ext.getCmp(windowId+'_inputFieldType_11_Country_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'countryId_11', type: 'int'});
		row.set('countryId_11', fieldValue9);

		row.set('inputData',  fieldValue+', '+field8RawValue);
		row.set('qTip',  'Direccion: ' +fieldValue + ' , '+ field8RawValue);

		break;
	case 12:

		var fieldValue = Ext.getCmp( windowId+'_inputFieldType_12_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'cabinSup', type: 'string'});
		row.set('cabinSup', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'Soporte: ' +fieldValue);

		break;
	case 13:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_13_StreetName_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'streetName_13', type: 'string'});
		row.set('streetName_13', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_13_BuldingNumber_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'buildingNumber_13', type: 'string'});
		row.set('buildingNumber_13', fieldValue2);

		var fieldValue3 = Ext.getCmp(windowId+'_inputFieldType_13_FlatNumber_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'floorNumber_13', type: 'string'});
		row.set('floorNumber_13', fieldValue3);

		var fieldValue4 = Ext.getCmp(windowId+'_inputFieldType_13_BuldingName_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'buildingName_13', type: 'string'});
		row.set('buildingName_13', fieldValue4);

		var fieldValue5 = Ext.getCmp(windowId+'_inputFieldType_13_PoBox_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'poBox_13', type: 'string'});
		row.set('poBox_13', fieldValue5);

		var fieldValue6 = Ext.getCmp(windowId+'_inputFieldType_13_PostalCode_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'postalCode_13', type: 'string'});
		row.set('postalCode_13', fieldValue6);

		var fieldValue7 = Ext.getCmp(windowId+'_inputFieldType_13_Province_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();

		row.addField({ name: 'provinceId_13', type: 'int'});
		row.set('provinceId_13', fieldValue7);

		var fieldValue8 = Ext.getCmp(windowId+'_inputFieldType_13_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'townId_13', type: 'int'});
		row.set('townId_13', fieldValue8);
		var field8RawValue = Ext.getCmp(windowId+'_inputFieldType_13_Town_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getRawValue();

		var fieldValue9 = Ext.getCmp(windowId+'_inputFieldType_13_Country_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'countryId_13', type: 'int'});
		row.set('countryId_13', fieldValue9);

		row.set('inputData',  fieldValue+', '+field8RawValue);
		row.set('qTip',  'Direccion: ' +fieldValue + ' , '+ field8RawValue);

		break;
	case 14:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_14_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'cellId', type: 'string'});
		row.set('cellId', fieldValue);	

		row.set('inputData',  fieldValue);
		row.set('qTip',  'Identificador de celda: ' +fieldValue);

		break;
	case 15:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_15_Longitude_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'longitude', type: 'string'});
		row.set('longitude', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_15_Latitude_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'latitude', type: 'string'});
		row.set('latitude', fieldValue2);

		var fieldValue3 = Ext.getCmp(windowId+'_inputFieldType_15_Azimuth_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'azimuth', type: 'int'});
		row.set('azimuth', fieldValue3);

		var fieldValue4 = Ext.getCmp(windowId+'_inputFieldType_15_ComboMapDatum_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'mapDatumId', type: 'int'});
		row.set('mapDatumId', fieldValue4);

		row.set('inputData',  fieldValue+', '+fieldValue2 +', '+fieldValue3 +', '+fieldValue4);
		row.set('qTip',  '<b>Longitud</b>: '+fieldValue +'<br/><b>Latitud</b>: '+ fieldValue2 + '<br/><b>MapDatum</b>: '+fieldValue3 + '<br/><b>Azimuth</b>: '+fieldValue4);

		break;
	case 16:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_16_ComboType_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'serialTypeId', type: 'int'});
		row.set('serialTypeId', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_16_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'serialNumber', type: 'string'});
		row.set('serialNumber', fieldValue2);

		row.set('inputData', fieldValue2);
		row.set('qTip',  'Numero de serie: ' + fieldValue2);

		break;
	case 17:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_17_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IP', type: 'string'});
		row.set('IP', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'IP: ' +fieldValue);

		break;
	case 18:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_18_IP_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'IP_18', type: 'string'});
		row.set('IP_18', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_18_Port_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'portNumber', type: 'int'});
		row.set('portNumber', fieldValue2);

		row.set('inputData',  fieldValue+':'+fieldValue2);
		row.set('qTip',  'IP: ' +fieldValue+' puerto: '+ fieldValue2);

		break;
	case 19:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_19_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'MAC', type: 'string'});
		row.set('MAC', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'MAC: ' +fieldValue);

		break;
	case 20:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_20_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'email', type: 'string'});
		row.set('email', fieldValue);

		row.set('inputData',  fieldValue);
		row.set('qTip',  'email: ' +fieldValue);

		break;
	case 21:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_21_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'creditNumber', type: 'string'});
		row.set('creditNumber', fieldValue);

		var fieldValue2 = Ext.getCmp(windowId+'_inputFieldType_21_Importe_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'cardAmount', type: 'int'});
		row.set('cardAmount', fieldValue2);

		var fieldValue3 = Ext.getCmp(windowId+'_inputFieldType_21_Fecha_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'paymentDate', type: 'date', format: 'YmdHis*'});
		row.set('paymentDate', fieldValue3);

		var fieldValue4 = Ext.getCmp(windowId+'_inputFieldType_21_Hora_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();;/*.getForm().findField('inputFieldType_21_Hora').getValue();*/
		row.addField({ name: 'paymentHour', type: 'date', format: 'YmdHis*'});
		row.set('paymentHour', fieldValue4);

		row.set('inputData',  fieldValue);
		row.set('qTip',  '<b>Tarjeta credito</b> : '+fieldValue+'<br/><b>Importe</b> : '+fieldValue2);

		break;
	case 22:

		var fieldValue = Ext.getCmp(windowId+'_inputFieldType_22_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'accountNumber', type: 'string'});
		row.set('accountNumber', fieldValue);

		var fieldValue2 = Ext.getCmp( windowId+'_inputFieldType_22_Importe_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'accountAmount', type: 'int'});
		row.set('accountAmount', fieldValue2);

		var fieldValue3 = Ext.getCmp(windowId+'_inputFieldType_22_Fecha_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();
		row.addField({ name: 'accountPayDate', type: 'date', dateFormat: 'YmdHis*'});
		row.set('accountPayDate', fieldValue3);

		var fieldValue4 = Ext.getCmp(windowId+'_inputFieldType_22_Hora_'+rdhi.globalVariables.rdhiUserTypeName+'_'+front.globalVariables.rdhiRequestId).getValue();/*.getForm().findField('inputFieldType_22_Hora').getValue();*/
		row.addField({ name: 'accountPayHour', type: 'date', dateFormat: 'YmdHis*'});
		row.set('accountPayHour', fieldValue4);

		row.set('inputData',  fieldValue);
		row.set('qTip',  '<b>Cuenta bancaria</b> : '+fieldValue+'<br/><b>Importe</b> : '+fieldValue2);


		break;
		//TODO, No se implementa la creación de las peticiones no estructuradas ya que atcualmente no quedan contempladas
		//	case 99:
		//		break;
	}

	return row;
}


//Funcion que guarda la peticion en la base de datos y genera el xml
function sendMultiRequestNewDatoAportado(result, request, jsonRequestData, windowId)
{	
	ventanaGuardadoMasiva = Ext.MessageBox.wait('Generando las peticiones de la lista, por favor espere...');
	//Contador de la fila actual
	var contIndex = 0;
	//Cargamos los valores del grid para poder procesarlos.
	var gridRecords = Ext.getCmp(windowId+'_idGridWinDatoAportado').getStore();
	var numRecords = gridRecords.getCount();

	/*Variable que usaremos para identificar si se ha producido un error y en que registro del store*/
	var failIndex = null;

	iterateAjaxRequestDatoAportado(contIndex, numRecords,result, request, jsonRequestData, failIndex, windowId);
}

/*Funcion que realiza todo el procedimiento de guardar peticion en BBDD y generar el XML si el usuario es admin.*/
function iterateAjaxRequestDatoAportado(index, numRecords, result, request, jsonRequestData, failIndex, windowId){

	//Variable que usaremos para verificar si el insert de la petición en la BBDD ha sido correcto o no
	var failInsert = false;
	var gridId= windowId+'_idGridWinDatoAportado';
	var gridRecords =  Ext.getCmp(gridId).getStore();
	var newRequestToInsert = gridRecords.getAt(index);
	var rowData =  Ext.util.JSON.encode(newRequestToInsert.getData());
	var sentRequestPkId = 0;
	
	//Comprobamos el estado de las peticiones del grid generar las peticiones o saltar a la siguiente en el grid.
	if(newRequestToInsert.get('status')==rdhi.globalVariables.multiRequestStatusPending || newRequestToInsert.get('status')==rdhi.globalVariables.multiRequestStatusFail){

		var catalogRequestId = newRequestToInsert.get('catalogRequestId');

		Ext.Ajax.request({
			url : 'SaveMultiRequestNewInputData',
			method: 'POST',
			params: 
			{ 
				jsonRequestData: Ext.util.JSON.encode(jsonRequestData),
				newRequestCatalogId: catalogRequestId,
				rowData: rowData 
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
					failInsert= true;
					ventanaGuardadoMasiva.close();
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SaveMultiRequestNewInputData&audit=false',
						method: 'POST',
						async: false
					});

					gridRecords.getAt(index).set('status', rdhi.globalVariables.multiRequestStatusFail);
					failIndex = index;
				}
			},
			failure: function(form, action) {
				ventanaGuardadoMasiva.close();
				failInsert = true;
				
				var title = 'ERROR';
				var msgError = 'Se ha producido un error al generar la lista de peticiones';
				var windError = createWindowInfo(title, msgError , windowId, rdhi.globalVariables.ERROR);
				windError.show();

				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SaveMultiRequestNewInputData&audit=false',
					method: 'POST',
					async: false
				});

				gridRecords.getAt(index).set('status', rdhi.globalVariables.multiRequestStatusFail);
				failIndex = index;
				return;	                        
			},
			callback: function(result, request){				
				/* Si no se ha producido un error al insertar la petición en BBDD y el usuario es administrador, 
				generaremos los XML de las peticiones y en caso de que esten todas las del mandamiento las enviaremos.*/
				if(ad.actionVariables.MJConfirmarPetCd && !failInsert){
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
								iterateAjaxRequestDatoAportado(index, numRecords, result, request, jsonRequestData, failIndex, windowId);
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
				} else{
					index++;
					if(index<numRecords){
						iterateAjaxRequestDatoAportado(index, numRecords, result, request, jsonRequestData, failIndex, windowId);
					}else{
						ventanaGuardadoMasiva.close();
						if(failIndex!=null){
							if(gridRecords.getAt(failIndex).get('status')==rdhi.globalVariables.multiRequestStatusFail){

								var title = 'ERROR';
								var msgError= 'Se han producido un errores con las peticiones marcadas como fallidas.';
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
			iterateAjaxRequestDatoAportado(index, numRecords, result, request, jsonRequestData, failIndex, windowId);
		}else{
			ventanaGuardadoMasiva.close();
			if(failIndex!=null){
				if(gridRecords.getAt(failIndex).get('status')==rdhi.globalVariables.multiRequestStatusFail){
					//Ext.create('rdhi.errorMessage').show('Env&iacute;o fallido', 'Se ha producido un error con las peticiones marcadas como fallidas');
					var title = 'ERROR';
					var msgError = 'Se ha producido un error con las peticiones marcadas como fallidas.';
					var windError = createWindowInfo(title, msgError , gridId, rdhi.globalVariables.ERROR);
					windError.show();
				}
			}else{
				var title = 'INFO';
				var msgInfo = 'La lista de peticiones masivas se ha generado correctamente.';
				var windInfo = createWindowInfoOnWindow(title, msgInfo , me.attributes.gridId, rdhi.globalVariables.INFO, gridId);
				windInfo.show();
				//rdhiMultiRequestRDWindow.close();
			}
		}	

	}
}

//Funcion para filtrar el combo de peticiones.
function catalogReqFilterWindDatoAp(combo, windowId) {

	//Cargamos los valores de la fila del grid que hemos seleccionado
	var rspDataType = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0].get('REQ_RSP_DATA_TYPE_ID');
	var cspId = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0].get('CSP_ID');
	var comboValue = combo.getValue();

	/*Filtramos los valores del combo de peticiones en función del combo 
	 * Dato aportado, Respuesta solicitada y el CSP_ID*/
	var catalogueRequestWAD = Ext.getCmp(windowId+'_idCatalogRequestComboWAD');
	catalogueRequestWAD.getStore().load({
		params: {
			'input_field_type_id': comboValue,
			'request_rsp_data_type_id': rspDataType,
			'csp_id': cspId
		}
	});		    

	catalogueRequestWAD.enable();
	catalogueRequestWAD.clearValue();
	catalogueRequestWAD.clearInvalid();
	catalogueRequestWAD.store.clearFilter(true);

}

//Funcion que realizara una llamada ajax para recuperar los datos de la peticion padre
function generateRequestNewDatoAportado(result,request, requestNumber, windowId){	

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

				sendMultiRequestNewDatoAportado(result, request, jsonRequestData, windowId); 				

			}

		},
		failure: function(result,request) {				
			var title = 'ERROR';
			var msgError = 'Se ha producido un error al recuperar los datos de la petici&aocute;n original.';
			var windError = createWindowInfo(title, msgError , gridId, rdhi.globalVariables.ERROR);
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
function updateWarrantContainedRequestNumWAD(result, request, warranIdUpt, newNumContainedReq, requestNumber, windowId){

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
				generateRequestNewDatoAportado(result,request, requestNumber, windowId);

			}
		},
		failure: function(result,request) {	
		
			var title = 'ERROR';
			var msgError = 'No se ha podido actualizar el numero de peticiones del mandamiento.';
			var windError = createWindowInfo(title, msgError , gridId, rdhi.globalVariables.ERROR);
			windError.show();
			
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet updateContainedRequestNumber&audit=false',
				method: 'POST'
			});

			return;	                        
		}
	});	

}