function onFechaInicioInputFieldTypes(obj,fpId) {
	var horaInicio = Ext.getCmp(fpId+'_fromHour');
	
	horaInicio.enable();

	horaInicio.setValue('00:00:00');
	if (Ext.getCmp(fpId+'_fromHour').getValue()<=Ext.getCmp(fpId+'_toHour').getValue()){
		Ext.getCmp(fpId+'_toHour').clearInvalid();
	}
	horaInicio.clearInvalid();
	horaInicio.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
	
}

function onFechaFinalInputFieldTypes(obj,fpId) {
	var horaFinal = Ext.getCmp(fpId+'_toHour');
	
	horaFinal.enable();

	horaFinal.setValue('23:59:59');
	if (Ext.getCmp(fpId+'_fromHour').getValue()<=Ext.getCmp(fpId+'_toHour').getValue()){
		Ext.getCmp(fpId+'_fromHour').clearInvalid();
	}
	horaFinal.clearInvalid();
	horaFinal.store.clearFilter(false); //limpiamos el filtro de busqueda del combo
	
}

//Funcion que filtra el combo de Localidades al seleccionar una Provincia en la Info de las direcciones
function onProvinceAddressSelectInputFieldTypes(obj,fpId) {
	var id = obj.getId().substring(fpId.length+1);
	id = id.substring(0,18); //Nos quedamos con la primera parte del id para identificar si es un domicilio de instalacion o de facturacion
    var townAddress = Ext.getCmp(fpId+'_'+id+'Town_'+front.globalVariables.rdhiRequestId);
    
    townAddress.getStore().load({
        params: {'province_code': obj.getValue()}
    });
    
    townAddress.enable();
    townAddress.clearValue();
    townAddress.clearInvalid();
    townAddress.store.clearFilter(false); //limpiamos el filtro de busqueda del combo  
}

/*Funcion que cambia los validadores para el documento que se vaya a utilizar con el objetivo de validarlo
 tanto si es EspaNa como otro pais.*/
function onCountrySelectInputFieldTypes(obj,fpId){
	var value = obj.getValue();
	//Recogemos el tipo de dato de entrada. 6 DNI , 7 CIF ...
	var id = obj.getId().substring(fpId.length+1);
	var number = id.split("_")[1];
	var field = Ext.getCmp(fpId+'_inputFieldType_'+number+'_'+front.globalVariables.rdhiRequestId);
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

/*Funcion que cambia los validadores para el documento que se vaya a utilizar con el objetivo de validarlo
tanto si es Espana como otro pais.*/
function onPhoneCodeSelectInputFieldTypes(obj,requestId,fpId){
	var value = obj.getValue();
	var field = Ext.getCmp(fpId+'_inputFieldType_'+requestId+'_'+front.globalVariables.rdhiRequestId);
	var phoneCode = '';
	Ext.Ajax.request({
		url: "/FrontDAPI/LoadPhoneCode",
		//Pasamos como parametro el PkId del mandamiento seleccionado
		method: 'POST',
		params: {
				COUNTRY_ID: value
			},
			success: function (result,request)
			{
				phoneCode = result.responseText;		
			},
			callback: function(result,request){
				switch(value){
				//Espana
				case 1:
					Ext.getCmp(fpId + '_inputFieldType_' + requestId + '_PhoneCode_label').setText(phoneCode);
					Ext.apply(field,{ vtype :'phoneCodeSpainValidator'});
					break;
				default:
					Ext.getCmp(fpId + '_inputFieldType_' + requestId + '_PhoneCode_label').setText('+');
					Ext.apply(field,{ vtype :'numTelValidator'});
			}
			field.validate();
			}
		});
}

function onAddressCountrySelect(obj, fpId){
	var id = obj.getId().substring(fpId.length+1);
	id = id.substring(0,18); //Nos quedamos con la primera parte del id para identificar si es un domicilio de instalacion o de facturacion
	var townAddress = Ext.getCmp(fpId+'_'+id+'Town_'+front.globalVariables.rdhiRequestId);
	var provinceAddr = Ext.getCmp(fpId+'_'+id+'Province_'+front.globalVariables.rdhiRequestId);

	var filterParam;
	var value = obj.getValue();
	if(value === "ES"){
		filterParam = 0;
	}
	else{
		filterParam = 1;
	}
	provinceAddr.getStore().load({
    	params: {
    			'country_code': obj.getSelectedRecord().data.COUNTRY_ID,
    			'load_Others': filterParam
    	}
	});
	
	provinceAddr.enable();
	provinceAddr.clearValue();
	provinceAddr.clearInvalid();
	provinceAddr.store.clearFilter(false); //limpiamos el filtro de busqueda del combo  
	
	townAddress.disable();
	townAddress.clearValue();
	townAddress.clearInvalid();
	townAddress.store.clearFilter(true); //limpiamos el filtro de busqueda del combo  
}