/** 
 * Funcion que, al seleccionar un valor del Combo de Tipo de Peticion, 
 * filtra y habilita el campo de input field, y los combo/campos siguientes se deshabilitan
 */
function onTipoDePeticionSelect(obj,fpId) {

	var tipoDatoAportado = Ext.getCmp(fpId+'_interceptionCriteriaId');
	
	//Cargamos los tipos de datos Aportados segun el tipo de Peticion que hayamos seleccionado
	tipoDatoAportado.getStore().load({
		params: {
			'hi1_request_type_id': obj.getValue()
		}
	});
	tipoDatoAportado.enable();
	tipoDatoAportado.clearValue();
	tipoDatoAportado.clearInvalid();
	tipoDatoAportado.store.clearFilter(false);
	
	if (obj.getValue() == 1){		//EMAIL	
		
		//Cargamos el formulario que corresponde
		obtainInputField(obj, fpId);
		
		tipoDatoAportado.setValue(front.globalVariables.intCriteriaEmail);
		tipoDatoAportado.setReadOnly(true);
		tipoDatoAportado.setEditable(false);
	
		var networkId = Ext.getCmp(fpId+'_inputFieldType_networkId');
		networkId.getStore().load({
			params: {
				'interc_crit_id': tipoDatoAportado.getValue()
			}
		});

		networkId.clearValue();
		networkId.clearInvalid();
		networkId.store.clearFilter(false);
		
		networkId.setValue(front.globalVariables.networkIdEmailAndInternet);
		
		updateLayoutForm(fpId);
		
	} else if (obj.getValue() == 2){		//INTERNET	
		
		//Cargamos el formulario que corresponde
		obtainInputField(obj, fpId);
		
		//Combo de Tipo Dato Aportado
		tipoDatoAportado.setValue(front.globalVariables.intCriteriaInternet);
		tipoDatoAportado.setReadOnly(true);
		tipoDatoAportado.setEditable(false);
		
		var networkId = Ext.getCmp(fpId+'_inputFieldType_networkId');
		networkId.getStore().load({
			params: {
				'interc_crit_id': tipoDatoAportado.getValue()
			}
		});
		networkId.clearValue();
		networkId.clearInvalid();
		networkId.store.clearFilter(false);
		
		networkId.setValue(front.globalVariables.networkIdEmailAndInternet);
		
		updateLayoutForm(fpId);
				
	} else if (obj.getValue() == 3){
		
		tipoDatoAportado.setReadOnly(false);
		tipoDatoAportado.setEditable(true);
		tipoDatoAportado.clearInvalid();
		//eliminar el formulario que hubiese
		  removeInputFormHi1(fpId);
	}
}


/**
 * Funcion que customiza el formulario segun
 * el tipo de dato si se elige la Interceptacion Telef�nica
 * 
 * @param form
 * @param obj
 */
function onDatoSeleccionado(obj, fpId){
	
	//Esta funcion solo se llamara en caso de que seleccionemos INTERCEPTACION TELEFONICA
	var inputField = Ext.getCmp(fpId+'_idComboTipoPeticion');
	
	//Cargamos el formulario que corresponde
	obtainInputField(inputField, fpId);	
	
	var networkId = Ext.getCmp(fpId+'_inputFieldType_networkId');
	networkId.getStore().load({
		params: {
			'interc_crit_id': obj.getValue()
		}
	});
	networkId.clearValue();
	networkId.clearInvalid();
	networkId.store.clearFilter(false);
	
	/*Peticion [CR-0046]  si el tipo de dato aportado selecionado es M�vil, IMEI o IMSI, marcaremos por defecto en el combo
	 * el valor GSM/GPRS*/
	if(inputField.value==2 || inputField.value==3 || inputField.value==4){
		networkId.setValue(1);
	}
	
	if (inputField.getValue() == 3){

		var dato = Ext.getCmp(fpId+'_inputFieldType_3');
		var modoInterceptacion = Ext.getCmp(fpId+'_idComboInterceptionMode');	
		modoInterceptacion.setDisabled(false);

		
		if (obj.getValue() == 1){
			dato.setFieldLabel("<b>Tel&eacute;fono Fijo</b>");
		} else if(obj.getValue() == 2){
			dato.setFieldLabel("<b>IMSI</b>");
			dato.vtype = 'imsiValidator';
		} else if (obj.getValue() == 4){
			dato.setFieldLabel("<b>IMEI</b>");
			//dato.vtype = 'imeiValidator';
			dato.vtype = applyImeiValidatorByOrg();
		} else if (obj.getValue() == 8){
			dato.setFieldLabel("<b>Tel&eacute;fono M&oacute;vil</b>");
		}
		
	}
	
	updateLayoutForm(fpId);
	
}

/** Funcion que obtiene el parametro de entrada requerido 
 * y modifica el fieldlabel del formulario
 */
function obtainInputField(obj,fpId) {

	var inputField = obj.getValue();
	
	  //eliminar el formulario que hubiese
	  removeInputFormHi1(fpId);			  
	  
	  //aNadimos el formulario correspondiente al inputFieldType obtenido
	  formType = 'front.hi1InputForm_'+inputField;
	  formToAdd = Ext.create(formType, {
		  id: fpId+'_inputForm_'+inputField,
		  attributes:{
			  fpId: fpId
		  },
		  listeners:{
			  beforerender: function() {
					var countryCode = Ext.getCmp(fpId+'_countryCode');
					var phoneLabel = Ext.getCmp(fpId+'_PhoneCode_label');
					var intCriteria = Ext.getCmp(fpId+'_interceptionCriteriaId');
					
					if (intCriteria.getValue() == 1){
						countryCode.setHidden(false);
					} else if(intCriteria.getValue() == 2){
						countryCode.setHidden(true);
					} else if (intCriteria.getValue() == 4){
						countryCode.setHidden(true);
					} else if (intCriteria.getValue() == 8){
						countryCode.setHidden(false);
					}
			  }
		  }
	  });
	  
	  formDate = Ext.create('front.hi1DateForm',{
		  id: fpId+'_hi1DateForm',
		  attributes: {
			  fpId: fpId
		  }
	  });
	  
	//Almacenamos el id de los formularios a�adidos para luego poder eliminarlos en el modo edicion del formulario
	  Ext.getCmp(fpId).attributes.formToAddId = formToAdd.id;
	  Ext.getCmp(fpId).attributes.formDateId = formDate.id;
	  
	  Ext.getCmp(fpId+'_requestFieldset').add(formToAdd);
	  Ext.getCmp(fpId+'_requestFieldset').add(formDate);
	  //Ext.getCmp(fpId+'_requestFieldset').updateLayout();	

}

function updateLayoutForm(fpId){
	
	Ext.getCmp(fpId+'_requestFieldset').updateLayout();	
	
}

/**
 * Funcion que cambia los validadores para el documento que se vaya a utilizar 
 * con el objetivo de validarlo tanto si es Espana como otro pais.
 **/
function onPhoneCodeSelectForHi1(obj, fpId){
	var value = obj.getValue();
	var field = Ext.getCmp(fpId+'_inputFieldType_3');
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
					Ext.getCmp(fpId+'_PhoneCode_label').setText(phoneCode);
					Ext.apply(field,{ vtype :'phoneCodeSpainValidator'});
					break;
				default:
					Ext.getCmp(fpId + '_PhoneCode_label').setText('+');
					Ext.apply(field,{ vtype :'numTelValidator'});
			}
			field.validate();
			}
		});
}


/**
 * Funcion que se utiliza para limpiar el formulario de HI1
 */
function reloadHi1MainFormPanel(id){
	
	//Vamos a limpiar el formulario de Hi1
	//Primero, el formulario del Mandamiento
	//Segundo, el formulario de los datos de la peticion de Hi1
	//Por ultimo, vamos a limpiar el grid
	
	/*Front Warrant*/
	Ext.getCmp(id + '_idComboProvinces').clearValue();
	Ext.getCmp(id + '_idComboProvinces').getStore().clearFilter();
	Ext.getCmp(id + '_idComboProvinces').getStore().load();
	Ext.getCmp(id + '_idComboTowns').clearValue();
	Ext.getCmp(id + '_idComboTowns').getStore().clearFilter();
	Ext.getCmp(id + '_idComboTowns').setDisabled(true);
	Ext.getCmp(id + '_idComboCourts').clearValue();
	Ext.getCmp(id + '_idComboCourts').getStore().clearFilter();
	Ext.getCmp(id + '_idComboCourts').setDisabled(true);
	Ext.getCmp(id + '_idComboProcedureTypes').clearValue();
	Ext.getCmp(id + '_idComboProcedureTypes').getStore().clearFilter();
	Ext.getCmp(id + '_idComboProcedureTypes').getStore().load();
	Ext.getCmp(id + '_ProcedureNumber').setValue("");
	Ext.getCmp(id + '_idComboLeasWarrant').clearValue();
	Ext.getCmp(id + '_numRefInternaId').setValue("");
	Ext.getCmp(id + '_warrantDocumentDate').setValue("");
	Ext.getCmp(id + '_idDiligPrevHidden').setValue("");
	
	Ext.getCmp(id + '_warrantFile').setRawValue("");
	Ext.getCmp(id + '_warrantFile').setValue("");
	Ext.getCmp(id + '_formWarrantAttachment').getForm().reset();
	Ext.getCmp(id + '_warrantAttachmentId').setValue(null);
	
	/*Recargamos los stores de los campos del formulario simple*/
	Ext.getCmp(id+'_idComboCSPWarrant').getStore().load();
	
	Ext.getCmp(id + '_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
	
	/*Formulario Hi1*/
	if (ad.actionVariables.ILCModificarPrioridadPet){
		Ext.getCmp(id +'_hi1MainFormPanel' + '_idComboPriorities').clearValue();
		Ext.getCmp(id +'_hi1MainFormPanel' + '_idComboPriorities').setValue(0);
	}
	Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboTipoPeticion').clearValue();
	Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboTipoPeticion').getStore().load();
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').clearValue();
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').setEditable(true);
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').setReadOnly(false);
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').setDisabled(true);
	
	removeInputFormHi1(id + '_hi1MainFormPanel');
	
	//Visualizacion del PDF
	Ext.getCmp(id + '_PDF_panel').collapse();
	Ext.getCmp(id + '_PDF_panel').remove(Ext.getCmp(id + '_PDF_panel').items.get(0));
	
	/*Grid de peticiones Hi1*/
	Ext.getCmp(id + '_gridHi1Requests').getStore().removeAll();
	
	Ext.getCmp(id + '_hi1MainFormPanel').reset();
	Ext.getCmp(id + '_warrantFormPanel').reset();
	
	/*En entorno DGP recargaremos el valor del combo de sistema a partir del grupo del usuario conectado*/
	//Comprobacion para la recarga del combo de sistema de monitorizacion.
	loadLeaComboByUserGroup(Ext.getCmp(id + '_idComboLeasWarrant'));
	
	//Recarga del combo Grupo
	Ext.getCmp(id + '_idComboUserGroupsWarrant').getStore().load({
		params:{
			'userName': front.globalVariables.userName,
			'codGrupo': front.globalVariables.codGrupo
		},
		callback : function(records, options, success) {
			Ext.getCmp(id + '_idComboUserGroupsWarrant').setValue(front.globalVariables.codGrupo);
	    }
	});
	
	Ext.getCmp(id + '_hi1MainFormPanel' + '_hi1PanelFormCodGrupo').setValue(front.globalVariables.codGrupo);
	
	var mainPanel = Ext.getCmp(id);
	mainPanel.down('component[itemId="front.field.manualLiid"]').setValue("");
	mainPanel.down('component[itemId="front.field.manualLiid"]').setDisabled(true);
	
	mainPanel.down('component[itemId="front.field.NIV"]').setValue("");	
}

/**
 * Borrar formulario a�adido del formulario de Hi1.
 */
function removeInputFormHi1(id){
	
	var inputFormToAddId = Ext.getCmp(id).attributes.formToAddId;
	var inputFormDate = Ext.getCmp(id).attributes.formDateId;
	
	if (inputFormToAddId != '') {	
		Ext.getCmp(id + '_requestFieldset').remove(Ext.getCmp(inputFormToAddId));
		Ext.getCmp(id + '_requestFieldset').remove(Ext.getCmp(inputFormDate));
		Ext.getCmp(id).attributes.formToAddId = '';
		Ext.getCmp(id).attributes.formDateId = '';
		Ext.getCmp(id + '_requestFieldset').updateLayout();	
	} else {
		return;
	}
	
}

/**
 * Funcion que se utiliza para limpiar el formulario de HI1
 */
function reloadHi1MainFormPanelForWarrantModule(id){
	
	//Vamos a limpiar el formulario de Hi1 para la ventana de añadir peticiones ILC del modulo de Mandamientos Judiciales
	//Primero, el formulario de los datos de la peticion de Hi1
	//Y luego, vamos a limpiar el grid
	//No tenemos que borrar los datos del Mandamiento Judicial
	
	/*Formulario Hi1*/
	if (ad.actionVariables.ILCModificarPrioridadPet){
		Ext.getCmp(id +'_hi1MainFormPanel' + '_idComboPriorities').clearValue();
		Ext.getCmp(id +'_hi1MainFormPanel' + '_idComboPriorities').setValue(0);
	}
	Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboTipoPeticion').clearValue();
	Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboTipoPeticion').getStore().load();
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').clearValue();
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').setEditable(true);
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').setReadOnly(false);
	Ext.getCmp(id + '_hi1MainFormPanel' + '_interceptionCriteriaId').setDisabled(true);
	
	removeInputFormHi1(id + '_hi1MainFormPanel');
	
	/*Grid de peticiones Hi1*/
	Ext.getCmp(id + '_gridHi1Requests').getStore().removeAll();
	
	Ext.getCmp(id + '_hi1MainFormPanel').reset();
	
	Ext.getCmp(id + '_hi1MainFormPanel' + '_hi1PanelFormCodGrupo').setValue(front.globalVariables.codGrupo);
}

/**
 * Funcion que utilizamos para a�adir las peticiones que queremos, al grid de peticiones a Enviar
 */
function onButtonAnadirClickedHi1Requests(obj, id){


	var hi1RequestsGrid = Ext.getCmp(id + '_gridHi1Requests');	//Grid con las peticiones a enviar
	var arrayOld = hi1RequestsGrid.getStore().data.items; // Array con los datos que habia en el grid de Peticiones HI1 anteriormente
	
	/*Cada vez que anadamos peticiones al grid, deseleccionamos las seleccionadas si es que las hay*/
	if (hi1RequestsGrid.getSelectionModel().getSelection().length != 0){
		hi1RequestsGrid.getSelectionModel().deselectAll();
	}
	
	var recordData = createCustomDataModelForHi1(id);
	
	var newDataRecords = [];
	newDataRecords.push(recordData);

	//Comprobamos si los registros que intentamos anadir ya se encuentran en la lista
	for (oldRecord in arrayOld) {
		for (newRecord in newDataRecords) {

			if ((arrayOld[oldRecord].data.HI1_REQUEST_TYPE_ID == newDataRecords[newRecord].data.HI1_REQUEST_TYPE_ID &&
					arrayOld[oldRecord].data.INTERCEPTION_CRITERIA_ID == newDataRecords[newRecord].data.INTERCEPTION_CRITERIA_ID &&
					arrayOld[oldRecord].data.INPUT_FIELD_VALUE == newDataRecords[newRecord].data.INPUT_FIELD_VALUE && 
					arrayOld[oldRecord].data.NETWORK_ID == newDataRecords[newRecord].data.NETWORK_ID && 
					arrayOld[oldRecord].data.INTERCEPTION_MODE_ID == newDataRecords[newRecord].data.INTERCEPTION_MODE_ID && 
					arrayOld[oldRecord].data.HI1_DELIVERY_AUDIO_TYPE_ID == newDataRecords[newRecord].data.HI1_DELIVERY_AUDIO_TYPE_ID && 
					arrayOld[oldRecord].data.START_DATE == newDataRecords[newRecord].data.START_DATE && 
					arrayOld[oldRecord].data.START_HOUR == newDataRecords[newRecord].data.START_HOUR &&
					arrayOld[oldRecord].data.END_DATE == newDataRecords[newRecord].data.END_DATE &&
					arrayOld[oldRecord].data.END_HOUR == newDataRecords[newRecord].data.END_HOUR) || 
				    (arrayOld[oldRecord].data.MANUAL_LIID != "" && arrayOld[oldRecord].data.MANUAL_LIID == newDataRecords[newRecord].data.MANUAL_LIID)) {
				
				newDataRecords.splice(newRecord, 1);
				break;
			}
			
		}
	}
	
	var arrayFinal = newDataRecords.concat(arrayOld);

	/* No usamos la configuracion de loadData(datos, parametro), debido a que hay un bug en EXT.js 5.0, en su lugar hacemos un concat de js,
	   sustituyendo la funcionalidad que cumpliria el a�adir dicho parametro a loadData*/
	hi1RequestsGrid.getStore().loadData(arrayFinal);
	hi1RequestsGrid.doLayout();
	
}

/**
 * Function que crear un customDataModel para a�adir peticiones al grid de Hi1 del panel principal de Hi1 
 */
function createCustomDataModelForHi1(id){
	var hi1MainFormPanel = Ext.getCmp(id +'_hi1MainFormPanel');
	
	var liidFormat = hi1MainFormPanel.down('component[itemId="front.combos.hi1LiidFormat"]').getValue();
	var manualLiid = hi1MainFormPanel.down('component[itemId="front.field.manualLiid"]').getValue();
	var niv = hi1MainFormPanel.down('component[itemId="front.field.NIV"]').getValue();
	
	var hi1RequestType = Ext.getCmp(id +'_hi1MainFormPanel' + '_idComboTipoPeticion').getValue();
	
	var startDate = Ext.getCmp(id +'_hi1MainFormPanel' + '_fromDate').getValue();
	var startHour = Ext.getCmp(id +'_hi1MainFormPanel' + '_fromHour').getValue();
	var endDate = Ext.getCmp(id +'_hi1MainFormPanel' + '_toDate').getValue();
	var endHour = Ext.getCmp(id +'_hi1MainFormPanel' + '_toHour').getValue();
	
	//Formateamos las fechas	
	startDate = formatExtJsDateStr(startDate);
	endDate = formatExtJsDateStr(endDate);
	
	//Formateamos las horas
	startHour = formatExtJsHourStr(startHour);
	endHour = formatExtJsHourStr(endHour);
	
	var priority = Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboPriorities').getValue();
	var interceptionMode = Ext.getCmp(id + '_hi1MainFormPanel' + '_idComboInterceptionMode').getValue();
	var interceptionCriteriaId = Ext.getCmp(id +'_hi1MainFormPanel' + '_interceptionCriteriaId').getValue();
	var networkId = Ext.getCmp(id +'_hi1MainFormPanel' + '_inputFieldType_networkId').getValue();
	
	var hi1ReqTypeName = Ext.getCmp(id +'_hi1MainFormPanel' + '_idComboTipoPeticion').getRawValue();
	var intCriteriaDesc = Ext.getCmp(id +'_hi1MainFormPanel' + '_interceptionCriteriaId').getRawValue();
	
	var row = Ext.create('front.hi1RequestsPanelRecord',{});
	
	if (hi1RequestType == 1){
		inputFieldValue = Ext.getCmp(id + '_hi1MainFormPanel' + '_inputFieldType_1').getValue();
		row.set('INPUT_FIELD_VALUE', inputFieldValue);
	} else if (hi1RequestType == 2) {
		inputFieldValue = Ext.getCmp(id +'_hi1MainFormPanel' + '_inputFieldType_2').getValue();
		row.set('INPUT_FIELD_VALUE', inputFieldValue);
	} else if (hi1RequestType == 3) {
		inputFieldValue = Ext.getCmp(id +'_hi1MainFormPanel' + '_inputFieldType_3').getValue();
		var deliveryAudioTypeId = Ext.getCmp(id+'_hi1MainFormPanel'+'_idComboIsStereo').getValue();
		var countryCode = Ext.getCmp(id + '_hi1MainFormPanel' + '_countryCode').getValue();
		if (interceptionCriteriaId === front.globalVariables.intCriteriaFijo || interceptionCriteriaId === front.globalVariables.intCriteriaMovil){
			//Si seleccionamos tipo de fijo y Movil
			if(countryCode != null && countryCode != " "){
				inputFieldValue = inputFieldValue;
			}
		}
		row.set('INPUT_FIELD_VALUE', inputFieldValue);	
		row.set('COUNTRY_ID', countryCode);
		row.set('HI1_DELIVERY_AUDIO_TYPE_ID', deliveryAudioTypeId);
	}
	
	row.set('INTERCEPTION_CRITERIA_DESC', intCriteriaDesc);
	row.set('HI1_REQUEST_TYPE_NAME', hi1ReqTypeName);
	row.set('NETWORK_ID', networkId);
	row.set('HI1_REQUEST_TYPE_ID', hi1RequestType);
	row.set('START_DATE', startDate);
	row.set('START_HOUR', startHour);
	row.set('END_DATE', endDate);
	row.set('END_HOUR', endHour);
	row.set('HI1_PRIORITY_ID', priority);
	row.set('INTERCEPTION_CRITERIA_ID', interceptionCriteriaId);
	row.set('INTERCEPTION_MODE_ID', interceptionMode);
	row.set('LIID_FORMAT', liidFormat);
	row.set('MANUAL_LIID', manualLiid);
	row.set('NIV', niv);

	return row;
	
}

/**
 * Funcion que elimina las peticiones que se han creado en caso de que haya algun error.
 */
function doRollbackHi1Requests(hi1RequestsData, warrantId){
	
	Ext.Ajax.request({
		url : '/FrontDAPI/DeleteHi1RequestsFromRollback',
		method : 'POST',
		params : {
			jsonArray: hi1RequestsData
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se han eliminado correctamente las peticiones de Hi1 procedentes del ROLLBACK&audit=false',
					method: 'POST'
				});  
			}
		},
		failure: function(result){
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al eliminar las peticiones de HI1 de BBDD',
				method: 'POST'
			});  		
		}

	});
	
}

/**
 * Funcion que hace editable el formulario de HI1
 * @param myForm
 * @param hi1FileTypeId
 */
function makeEditableHi1(myForm, hi1FileTypeId){
	
	if (hi1FileTypeId == front.globalVariables.hi1FileTypeAlta){		
		for (var i=0; i<myForm.getForm().getFields().length; i++){
			var field = myForm.getForm().getFields().get(i);
			if (field.hidden == true){
				// Esta condicion se pone debido a que el field da problemas con los fields que estan ocultos
			} else {
				if (field.xtype == "checkboxfield"){
					field.setDisabled(false);
					field.resetOriginalValue();
				} else {				
					field.setEditable(true);	
					field.setReadOnly(false);
					/*reseteamos el valor inicial de los campo al valor que hemos cargado de BD 
					para poder comprobar si el formulario ha cambiado*/		
					field.resetOriginalValue();	
				}
			}
		}
		/*Si al visualizar la peticion es un CESE o una PRORROGA solo haremos editables algunos de los campos */
	} else if (hi1FileTypeId == front.globalVariables.hi1FileTypeProrroga || hi1FileTypeId == front.globalVariables.hi1FileTypeCese){	
		
//		var warrantDate = Ext.getCmp(myForm.id+'_warratDocumentDate');
//		var warrantFile = Ext.getCmp(myForm.id+'_warrantFile');
//		var fechaFin = Ext.getCmp(myForm.id+'_toDate');
//		var horaFin = Ext.getCmp(myForm.id+'_toHour');
		
		var comments = Ext.getCmp(myForm.id + '_additionalForm' + '_commentstextarea');
		var commentsToAdmin = Ext.getCmp(myForm.id + '_additionalForm' + '_commentstextareaToAdmin');
		comments.resetOriginalValue();
		commentsToAdmin.resetOriginalValue();
		
//		warrantDate.setEditable(true);
//		warrantDate.setReadOnly(false);
//		warrantDate.resetOriginalValue();
//		warrantFile.setEditable(true);
//		warrantFile.setReadOnly(false);
//		warrantFile.resetOriginalValue();
//		fechaFin.setEditable(true);
//		fechaFin.setReadOnly(false);
//		fechaFin.resetOriginalValue();
//		horaFin.setEditable(true);
//		horaFin.setReadOnly(false);
//		horaFin.resetOriginalValue();
		
		if (ad.actionVariables.ILCEnviarComentarioCsp){
			comments.setEditable(true);
			comments.setReadOnly(false);
			comments.resetOriginalValue();
		} else {
			commentsToAdmin.setEditable(true);
			commentsToAdmin.setReadOnly(false);
			commentsToAdmin.resetOriginalValue();
		}
		
	}
}

/**
 * Funcion para comprobar si la petici�n es el ultimo alta o prorroga para un LIID
 * @param hi1_liid
 */
function checkLastHi1ByLIID(hi1PkId, buttonsToolbar, selections, rejection){
	
	var isLast = false;
	
	Ext.Ajax.request({
		url : '/Hi1ControlModule/CheckLastHi1RequestByLIID',
		method : 'POST',
		params : {
			hi1_pk_id: hi1PkId
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				var param = getParametro(json.parametros, "isLastFlag").valor;
				if(param === 'true'){
					isLast = true;
				}				
				callWritelogInfo('Hi1ControlModule','Llamada al servlet CheckLastHi1RequestByLIID O.K.', false);
			}else{
				callWritelogError('Hi1ControlModule','Error al comprobar ultima petici�n Hi1',false);
			}
		},
		failure: function(result){
			callWritelogError('Hi1ControlModule','Error al comprobar ultima petici�n Hi1 en la llamada al servlet CheckLastHi1RequestByLIID',false);
		}, 
		callback: function (){
			
			if(selections[0].getData().HI1_FILE_TYPE_ID != hi1.globalVariables.fileTypeCese){
				/*Modificamos la configuracion de los botones de prorroga y cese*/
				buttonsToolbar.getComponent('hi1ExtensionRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(!isLast);
				buttonsToolbar.getComponent('hi1CessationRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(!isLast);
			}
			
			if(rejection){
				if(!ad.actionVariables.ILCCrearProrrogaRechazo){
					buttonsToolbar.getComponent('hi1ExtensionRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
				}
				if(!ad.actionVariables.ILCCrearCeseRechazo){
					buttonsToolbar.getComponent('hi1CessationRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
				}
			}
			
			/*Para CNP habilitaremos el boton de CESE salvo que se informe de lo contrario mas info en el ticket: 0003025*/
//			if(front.globalVariables.organization === 'DGP'){
//				buttonsToolbar.getComponent('hi1CessationRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(false);
//			}
			/* Si la peticion esta cerrada, deshabilitamos el boton de prorrogas */
			if (selections[0].getData().HI_STATE_ID === hi1.globalVariables.hiStateCerrado || selections[0].getData().HI_STATE_ID === hi1.globalVariables.hiStateCerradoRechazo){
				buttonsToolbar.getComponent('hi1ExtensionRequestButton'+hi1.globalVariables.formOrGrid).setDisabled(true);
			}
		}
	});
}