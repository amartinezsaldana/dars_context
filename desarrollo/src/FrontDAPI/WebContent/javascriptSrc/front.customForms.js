/************ FUNCIONES PARA VER FORMULARIOS ******************/
function getDataDrFormPanel(record, gridId, gridItemId){
	drDataForm = Ext.create('drMainFormPanel',{
		region: 'center',
		/* Pasamos el id del grid como atributo para poder manipular componentes con ids dinamicos.
		 * Propiedad del formulario utilizada para que al comprobar si han cambiado campos con 
		 * la funcion form.isDirty() o se haga un form.reset(), se usen los originalValues fijados
		 * de cada campo en lugar de los valores iniciales al crear el formulario por primera vez. */
		trackResetOnLoad : true,
	    listeners: {
	    	beforeRender: function(myForm, eOpts){

	    		//Pasamos el id del grid como atributo para poder manipular componentes con ids dinamicos.
	    		myForm.attributes.gridId = gridId;
	    		myForm.attributes.warrantIdXml = record.get("WARRANT_ID_XML");
	    		//ItemId del grid padre de la cadena de ventanas abiertas.
	    		myForm.attributes.originalGrid = gridItemId;
	    		var form = myForm.getForm();
	    		
	    		//Definimos el tipo de modo del formulario a 'vista'
	    		myForm.attributes.formMode = front.globalVariables.formModeView;
	    		
	    		//Id del formulario.
				var idForm = myForm.id;
				/*Creamos el inputForm correspondiente*/
				var gridFormType = 'front.inputForm_'+record.get('IN_FIELD_TYPE_ID');//Recuperamos el tipo de inputField de los datos de la fila seleccionada
				var gridInputFormAdd = Ext.create(gridFormType, {
					  id: idForm+'_inputForm_'+record.get('IN_FIELD_TYPE_ID')+'_'+front.globalVariables.rdhiRequestId,
					  attributes:{
						  fpId: idForm
					  }
				  });
				  
				/*Creamos el formulario de fechas que aNadiremos detras del inputForm*/
				var gridFormDate = Ext.create('front.dateForm', {
					  id: idForm+'_dateForm',
					  attributes:{
						  fpId: idForm
					  }
				  });
				
				//Almacenamos el id de los formularios a�adidos para luego poder eliminarlos en el modo edicion del formulario
				myForm.attributes.formToAddId = gridInputFormAdd.id;
				myForm.attributes.formDateId = gridFormDate.id;
				var beforeRequest = Ext.getCmp(myForm.id+'_idBeforeRequestIdText');
				var priority = Ext.getCmp(myForm.id+'_idComboPriorities');
				var cspcombo = Ext.getCmp(myForm.id+'_idComboCSP_simpleForm');
				var service = Ext.getCmp(myForm.id+'_idComboServices_simpleForm');
				var datoAportado = Ext.getCmp(myForm.id+'_idComboInputFieldTypes_simpleForm');
				/*Combo de Catalogue Requests*/
				var crId = Ext.getCmp(myForm.id + '_idComboCatalogueRequests');
				crId.setHidden(false);
				
				Ext.getCmp(myForm.id+'_datosPeticion').add(gridInputFormAdd);
				if(record.get('IN_FIELD_TYPE_ID')!=21 && record.get('IN_FIELD_TYPE_ID')!=22){
					Ext.getCmp(myForm.id+'_datosPeticion').add(gridFormDate);
				}
				/*Bot�n EDITAR del Mandamiento Judicial*/
				var editButtonWarrant = Ext.getCmp(myForm.id + '_editButtonId');
				editButtonWarrant.hide();
				/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
				 * correspondiente al boton de Editar*/
				var warrantForm = Ext.getCmp(myForm.id+'_warrantFormPanel');
				warrantForm.dockedItems.getAt(0).hide();
				
				var fromHour = Ext.getCmp(myForm.id+'_fromHour');
				var toHour = Ext.getCmp(myForm.id+'_toHour');
				//Campos ocultos del formulario que usamos para pasar los ids al hacer el submit.
				var warrantHiddenId=Ext.getCmp(myForm.id+'_warrantHiddenId');
				var warrantAtachmentIdHidden = Ext.getCmp(myForm.id+'_warrantAttachmentId');
				var warrantFile = Ext.getCmp(myForm.id+'_warrantFile');
				var additionalFile = Ext.getCmp(myForm.id+'_additionalForm'+'_additionalFile');
				var comments = Ext.getCmp(myForm.id+'_additionalForm'+'_commentstextarea');
				var commentsToAdmin = Ext.getCmp(myForm.id+'_additionalForm'+'_commentstextareaToAdmin');
				var resetAttachmentButton = Ext.getCmp(myForm.id+'_additionalForm'+'resetAttachmentId');
				var resetWarrantButton = Ext.getCmp(myForm.id + '_resetWarrantFileButtonId');
				var validateButton = Ext.getCmp(myForm.id+'_validateButon');
				var sentButton = Ext.getCmp(myForm.id+'sendButtonId');
				/*Boton EDITAR de los Datos de la Peticion*/
				var editButton = Ext.getCmp(myForm.id+'_editButton');
				var confirmButton = Ext.getCmp(myForm.id+'_confirmButton');
				var rejectButton = Ext.getCmp(myForm.id+'_rejectButton');
				/*Boton descarga de adjuntos*/
				var downloadAttachButton = myForm.down('component[id/="_downloadAdditionalFile"]');
				//Campos ocultos con los datos de la peticion.
				var hiddenPkIdField = myForm.down('component[itemId="field.sentReqPkid"]');
				var hiddenReqNumberField = myForm.down('component[itemId="field.reqNumber"]');
				
				sentButton.hide();
				sentButton.disable();
				validateButton.disable();
				validateButton.hide();
				fromHour.enable();
				toHour.enable();
				//marcamos los campos de fecha y hora como solo lectura y no editable para que no se desplieguen los datepickers.
				fromHour.setReadOnly(true);
				fromHour.setEditable(false);
				toHour.setReadOnly(true);
				toHour.setEditable(false);
				
				Ext.Ajax.request({
					url: "/FrontDAPI/LoadRdhiState",
					//Pasamos como parametro el PkId del mandamiento seleccionado
					method: 'POST',
					params: {
							sentRequestId: record.get('SENT_REQUEST_PK_ID')
						},
						success: function (result)
						{
							/*En funcion del estado de la peticion y comprobando si el user es admin o no, habilitamos el boton rechazar peticion*/
							if(result.responseText == front.globalVariables.hiStatePteValidar || result.responseText == front.globalVariables.hiStateVistoAdmin){
								if (ad.actionVariables.MJConfirmarPetCd){
									confirmButton.show();
								}
								if (ad.actionVariables.MJRechazarPetCd){
									rejectButton.show();
								}
							}
							if(result.responseText == front.globalVariables.hiStateRechazado || result.responseText == front.globalVariables.hiStatePteValidar || (result.responseText == front.globalVariables.hiStateVistoAdmin && ad.actionVariables.MJConfirmarPetCd)){
								if(ad.actionVariables.CDEditarPet) {
									editButton.show();
								}
							}						     
						},
						callback: function(result)
						{
							service.enable();
							datoAportado.enable();
				    		
							makeNoEditable(myForm);			//Hacemos el formulario no editable
				    		Ext.Ajax.request({				// Llamar al servlet para que cargue los datos antes de mostrarlos.
								url : '/RdhiControlModule/LoadRequestData',
								method: 'POST',
								params: {
									requestNumber: record.get('REQUEST_NUMBER')	// Pasamos el parametro REQ_NUMBER
								},
								success: function (result, request) {
									//Formamos el record entero de datos
									var json = doJSON(result.responseText);
									var keys = [];
									for(var key in json){
										keys.push(key);
									}
			
									for(keyPosition in keys){
										var value = json[keys[keyPosition]];
										if (record.data[keys[keyPosition]] == undefined){
											record.data[keys[keyPosition]]=value;
										}
									}
									
									/*Cargaremos los datos relativos al juzgado*/
									initCourtCombos(record.get('COURT_ID'), record.get('WARRANT_PK_ID'), myForm.id);
									
									//Cargamos los datos en los fields
									loadStores(cspcombo, service, datoAportado, record, crId, priority);
									/* Metodo de ExtJs que carga los datos del formulario a partir de un datamodel
									 * mapeando los campos del datamodel con aquellos campos del formulario cuyo nombre
									 * coincide con el atributo 'name' del componente o con su 'itemId' */
									form.loadRecord(record);
									
									//TODO, cargar tambien el ID del adjunto del mandamiento
									//console.log('valor del adjunto del mandamiento: front.customForm '+ record.get('WARRANT_ATTACHMENT_ID'));
									loadWarrant(myForm.id, record.get('WARRANT_PK_ID'), record.get('COURT_ID'), record.get('PROCEDURE_NUMBER'), record.get('PROCEDURE_TYPE_ID'),
											record.get('CSP_ID'), record.get('WARRANT_DOCUMENT_DATE'), record.get('WARRANT_FILENAME'), record.get('WARRANT_ID_XML'), record.get('COD_GRUPO')
											, record.get('NUM_REF_INTERNA'));
											//record.get('WARRANT_ATTACHMENT_ID'));
									
									//priority.setValue(record.get('PRIORITY_ID'));
									cspcombo.setValue(record.get('CSP_ID'));
									/*En caso de que haya Identificador de la Peticion Anterior Relacionada(Opcional)*/
									if (record.get('BEFORE_REQUEST_ID') == "" ){
										beforeRequest.setValue("");
									} else {
										beforeRequest.setValue(record.get('BEFORE_REQUEST_ID'));
									}
									/*Comentario a la Operadora*/
									if (record.get('COMMENTS') == ""){
										comments.setValue("");
									} else {
										comments.setValue(record.get('COMMENTS'));
									}
									/*Comentario para el Administrador*/
									if (record.get('COMMENTS_TO_ADMIN')!=""){
										commentsToAdmin.setValue(record.get('COMMENTS_TO_ADMIN'));
									}
									/*Comentario de rechazo en caso de que tenga*/
									if(record.get('REJECTION_CAUSE') && Ext.getCmp(gridId+'_rejectFormPanel'+'_rejectTextArea').readOnly== true){
										Ext.getCmp(gridId+'_rejectFormPanel'+'_rejectTextArea').setValue(record.get('REJECTION_CAUSE'));
									}
									
									crId.setValue(record.get('CR_ID'));
									service.setValue(record.get('SERVICE_ID'));
									datoAportado.setValue(record.get('IN_FIELD_TYPE_ID'));
									additionalFile.setRawValue(record.get('ADDITIONAL_ATTACHMENT_FILENAME'));
									//Si tenemos informacion del adjunto habilitamos el boton si el usuario es administrador.
									if(record.get('ADDITIONAL_ATTACHMENT_FILENAME')!= '' && record.get('ADDITIONAL_ATTACHMENT_FILENAME')!= null){
										downloadAttachButton.setDisabled(!ad.actionVariables.DescargarAdjAdicional);
									}
									
									warrantAtachmentIdHidden.setValue(record.get('WARRANT_ATTACHMENT_ID'));
									warrantHiddenId.setValue(record.get('WARRANT_ID'));					
									
									warrantFile.button.setDisabled(true);
									additionalFile.button.setDisabled(true);
									resetAttachmentButton.setDisabled(true);
									resetWarrantButton.setDisabled(true);
									cspcombo.setHidden(true);
									
									//Funcion para mostrar el label de mandamiento original recibido.
									showOriginalWarrantLabel(myForm.id, record.get('ORIGINAL_WARRANT_DATE'), myForm.id);
									
									/*En caso de que el estado de la incidencia lo permita y el usuario tenga permisos, mostramos el boton
									* que permite la creacion de incidencias desde el modulo de HIA*/
									if(record.get('RDHI_STATE')==front.globalVariables.hiStateConfirmado
											|| record.get('RDHI_STATE')==front.globalVariables.hiStateEnviado
											|| record.get('RDHI_STATE')==front.globalVariables.hiStateCerrado){
										if(ad.actionVariables.CDCreateInc) {
											var button = myForm.down('component[itemId="sgi.create.button"]');
											button.show();
										}
									}
									
									if(ad.actionVariables.ADActionVerTodasIncSGI && record.get('INCIDENCE_COUNT') > 0){
										var buttonShowInc = myForm.down('component[itemId="sgi.showIncidences"]');
										buttonShowInc.show();
										}
									
									hiddenPkIdField.setValue(record.get('SENT_REQUEST_PK_ID'));
									hiddenReqNumberField.setValue(record.get('REQUEST_NUMBER'));
									
								},
								callback: function(result, request){
									Ext.Ajax.request({				// Llamar al servlet para que cargue los datos antes de mostrarlos.
										url : '/RdhiControlModule/LoadInputFieldData',
										method: 'POST',
										params: {
											inputFieldId: record.get('INPUT_FIELD_ID'),
											inputFieldType: record.get('IN_FIELD_TYPE_ID')
										},
										success: function (result, request)
										{
											var json = doJSON(result.responseText);
											mapInputFields(record.get('IN_FIELD_TYPE_ID'), json, myForm);
										}
									});	
								}
							}); 
						}
						});
	    	}
	    }
	});
	drDataForm.setTitle('');
	return drDataForm;
}

function loadStores(cspCombo, service, datoAportado, record, crId, priority){
	
	cspCombo.store.load({
		params: {
			'csp_id': record.get('CSP_ID')
		}
	});
	
	service.store.load({
		params: {
			'csp_id': record.get('CSP_ID')
		}
	});	
	
	datoAportado.store.load({
        params: {
        	'service_id': record.get('SERVICE_ID'),
        	'csp_id': record.get('CSP_ID')
        },
		/*Info en ticket: 02565*/
		callback: function(){
			datoAportado.setValue(record.get('IN_FIELD_TYPE_ID'));
		}
	});
	
	crId.store.load({
		params: {
			'service_id' : record.get('SERVICE_ID'),
			'input_field_type_id' : record.get('IN_FIELD_TYPE_ID')
		}
	});
	
	priority.store.load({
        params: {
        	//'service_id': record.get('SERVICE_ID'),
        	//'csp_id': record.get('CSP_ID')
        },
		/*Info en ticket: 02565*/
		callback: function(){
			priority.setValue(record.get('PRIORITY_ID'));
		}
	});
}

function mapInputFields(inputFieldType, json, myForm){
	switch(inputFieldType){
	/*INPUT FIELD TELEFONO*/
	case 1:
	case 2:
		Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_PhoneCode_'+front.globalVariables.rdhiRequestId).setValue(json.COUNTRY_ID);
		Ext.Ajax.request({
			url: "/FrontDAPI/LoadPhoneCode",
			//Pasamos como parametro el PkId del mandamiento seleccionado
			method: 'POST',
			params: {
					COUNTRY_ID: json.COUNTRY_ID
				},
				success: function (result,request)
				{
					phoneCode = result.responseText;		
				},
				callback: function(result,request){
					switch(json.COUNTRY_ID){
					//Espana
					case 1:
						Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_PhoneCode_label').setText(phoneCode);
						Ext.apply(Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId),{ vtype :'phoneCodeSpainValidator'});
						Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId).setValue(json.INPUT_FIELD_NUMBER.slice(phoneCode.length));

						break;
					default:
						Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_PhoneCode_label').setText('+');
						Ext.apply(Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId),{ vtype :'numTelValidator'});
						Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId).setValue(json.INPUT_FIELD_NUMBER);
				}
				}
			});
			break;
			
		/*INPUT FIELD GENERICO*/
		case 3:
		case 4:
		case 5:	
		case 12:
		case 14:
		case 17:
		case 19:
		case 20:
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId).setValue(json.INPUT_FIELD_VALUE);
			break;
		case 21:
		case 22:
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId).setValue(json.INPUT_FIELD_PAYMENT_METHOD_NUM);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Importe_'+front.globalVariables.rdhiRequestId).setValue(json.INPUT_FIELD_PAYMENT_AMOUNT);
			//Convertimos la cadena recuperada de la base de datos con el formato de fecha correspondiente.
			var fecha = Ext.Date.parse(json.INPUT_FIELD_PAYMENT_DATE, 'YmdHis*');
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Fecha_'+front.globalVariables.rdhiRequestId).setValue(Ext.Date.format(fecha, 'd/m/Y'));
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Hora_'+front.globalVariables.rdhiRequestId).setValue(Ext.Date.format(fecha, 'H:i'));
			break;
			
		case 6:
		case 7:
		case 8:
		case 9:
			/*Recuperamos los 2 primeros caracteres de INPUT_FIELD_AUTH_INF_TYPE que se correspondera con el codigo del pais
			 * o el valor 99 si es no identificado.*/
			var countryCode = json.INPUT_FIELD_AUTH_INF_TYPE.substring(0,2);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_CountryCode_'+front.globalVariables.rdhiRequestId).setValue(countryCode);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId).setValue(json.INPUT_FIELD_AUTH_INF_DOCUMENT);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId).clearInvalid();
			break;
			
			/*INPUT FIELD ADDRESS INFO*/
		case 11:
		case 13:
			
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_StreetName_'+front.globalVariables.rdhiRequestId).setValue(json.STREET_NAME);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_BuldingNumber_'+front.globalVariables.rdhiRequestId).setValue(json.BUILDING_NUMBER);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_FlatNumber_'+front.globalVariables.rdhiRequestId).setValue(json.FLAT_NUMBER);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_BuldingName_'+front.globalVariables.rdhiRequestId).setValue(json.BUILDING_NAME);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_PoBox_'+front.globalVariables.rdhiRequestId).setValue(json.PO_BOX);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_PostalCode_'+front.globalVariables.rdhiRequestId).setValue(json.POSTAL_CODE);
			var provinceAddress = Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Province_'+front.globalVariables.rdhiRequestId);
			provinceAddress.getStore().load();
			provinceAddress.setValue(json.PROVINCE_CODE);
			provinceAddress.setDisabled(false);
			//Cargamos el combo de ciudad con el filtrado por provincia.
			var townAddress = Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Town_'+front.globalVariables.rdhiRequestId);
		    townAddress.getStore().load({
		        params: {'province_code': provinceAddress.getValue()}
		    });
		    townAddress.enable();
		    townAddress.setValue(parseInt(json.TOWN_CODE)); /*El townCode que usamos es el townId de la localidad, en el backend estamos sobreescribiendo dicho valor en lugar de usar un objecto custom nuevo, por lo que 
		     													es necesario hacer la conversion de tipo String a int para que el valor se setee contra el combo de forma correcta.*/
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Country_'+front.globalVariables.rdhiRequestId).setValue(json.COUNTRY_CODE);
			
			break;
		
		/*INPUT FIELD NAMES*/
		case 10:
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_ComboSalutation_'+front.globalVariables.rdhiRequestId).setValue(json.SALUTATION);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Name_'+front.globalVariables.rdhiRequestId).setValue(json.FIRSTNAME);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_MiddleNames_'+front.globalVariables.rdhiRequestId).setValue(json.MIDDLE_NAMES);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Surname_'+front.globalVariables.rdhiRequestId).setValue(json.SURNAME);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_SurnamePrefix_'+front.globalVariables.rdhiRequestId).setValue(json.SURNAME_PREFIX);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_SurnameSuffix_'+front.globalVariables.rdhiRequestId).setValue(json.SURNAME_SUFIX);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_2ndSurname_'+front.globalVariables.rdhiRequestId).setValue(json.SECOND_SURNAME);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_2ndSurnamePrefix_'+front.globalVariables.rdhiRequestId).setValue(json.SECOND_SURNAME_PREFIX);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_2ndSurnameSuffix_'+front.globalVariables.rdhiRequestId).setValue(json.SECOND_SURNAME_SUFFIX);
			
			break;
			
		/*INPUT FIELD COORDINATES*/
		case 15:
			
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Longitude_'+front.globalVariables.rdhiRequestId).setValue(json.LONGITUDE);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Latitude_'+front.globalVariables.rdhiRequestId).setValue(json.LATITUDE);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Azimuth_'+front.globalVariables.rdhiRequestId).setValue(json.AZIMUTH);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_ComboMapDatum_'+front.globalVariables.rdhiRequestId).setValue(json.MAP_DATUM);
			
			break;
		
		/*INPUT FIELD NUM_SERIE*/
		case 16:
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_ComboType_'+front.globalVariables.rdhiRequestId).setValue(json.DEVICE_ID_TYPE);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_'+front.globalVariables.rdhiRequestId).setValue(json.TELEPHONY_DEVICE_ID);
			break;
			
		/*INPUT FIELD IP_PORT*/
		case 18:
			var ipValue;
			//Sera necesario comprobar los posibles valores ip del campo para setear el que corresponda.
			if(null!=json.IP_V4_BINARY_ADD && json.IP_V4_BINARY_ADD!= ''){
				ipValue = json.IP_V4_BINARY_ADD;
			}else if (null!=json.IP_V6_BINARY_ADD && json.IP_V6_BINARY_ADD!= ''){
				ipValue = json.IP_V6_BINARY_ADD;
			}else {
				ipValue = json.IP_TEXT_ADD;
			}
			
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_IP_'+front.globalVariables.rdhiRequestId).setValue(ipValue);
			Ext.getCmp(myForm.id+'_inputFieldType_'+inputFieldType+'_Port_'+front.globalVariables.rdhiRequestId).setValue(json.PORT_NUMBER);
			break;	

	}
}

/*Panel para el motivo de rechazo de la peticion seleccionada del grid.*/
Ext.define('rejectFormPanel', {
	extend:'Ext.form.Panel', 
	
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			 width:'95%',
			 border: true,
			 anchor: '95%',
			 bodyPadding: '10,20,10,20',
			 collapseMode : 'mini',
			 collapsed: true,
			 buttonAlign: 'right',
			 defaults: {
				 // applied to each contained panel
				 labelAlign: 'top',
			 },
			 items: [
		         {
		   			width: '100%',
			    	height:'95%',
			    	id: me.id+'_rejectTextArea',
			        xtype: 'textareafield', 							        
			        fieldLabel: '<b>Motivo del rechazo</b>',
			        allowBlank: false,
			        maxLength: 500,
			        enforceMaxLength: true
			 	 }
			 ],
			 bbar:[
			       {xtype: 'tbfill'},
			  	 	{
			  		 xtype: 'button',
			     	  	 id:me.id+'_aceptarRechazo',
			           text: 'Aceptar',
			           formBind: true,
			           handler: function(){
			         	  var grid = Ext.getCmp(me.attributes.gridId);
			         	  var selectedRecord = grid.getSelectionModel().getSelection()[0];
			         	  var validState = false;
			         	  var progresoRechazo = Ext.MessageBox.wait('Rechazando la peticion');
			         	  
			         	  Ext.Ajax.request({
			 					url: "/FrontDAPI/LoadRdhiState",
			 					//Pasamos como parametro el PkId del mandamiento seleccionado
			 					method: 'POST',
			 					params: {
			 							sentRequestId: selectRecord.get('SENT_REQUEST_PK_ID')
			 						},
			 						success: function (result){
			 							
				 						/*En funcion del estado de la peticion y comprobando si el user es admin o no, permitimos la edici�n*/
										if(result.responseText == front.globalVariables.hiStatePteValidar || (result.responseText == front.globalVariables.hiStateVistoAdmin && ad.actionVariables.MJConfirmarPetCd)){
											validState = true;
										}				
			 						},
			 						callback: function(result){
			 							
				        		 	 if(validState){
							         	  Ext.Ajax.request({
							  					 url : 'RejectRequest',
							  					 method: 'POST',
							  					 params: {
							  							requestNumber: selectedRecord.data.REQUEST_NUMBER,	// Pasamos el parametro REQ_NUMBER
							  							rejectCause: Ext.getCmp(me.id+'_rejectTextArea').getValue()
							  					 },
							  					 success: function (result,request)
							  					 {
							  						 var json = doJSON(result.responseText);
							  						 if(json.success){
							  							
							  							 var title = 'INFO';
							  							 var msgInfo = 'La peticion seleccionada ha sido rechazada.';
							  							 var windInfo = createWindowInfoOnWindow(title, msgInfo , me.attributes.gridId+'_datosPeticion', front.globalVariables.INFO, me.attributes.gridId);
							  							 windInfo.show();
							  							 
							  							 /*Al rechazar la petici�n tendremos que cambiar el valor de la variable oculta 'prev_status'
							  							   ya que no nos interesa revertir a ese valor cuando cerremos la ventana.*/
							  							 Ext.getCmp(me.attributes.gridId+'_prevStatus').setValue(0);
							  							 
							  							 /*Auditamos la accion de rechazar peticion*/
//							  							Ext.Ajax.request({
//															 url : '/DpControlModule/GetServerTime',
//															 method: 'POST',
//															 success: function (result,request){
//																 var json = doJSON(result.responseText);
//																 if (json.success){
										  							front.AuditDataRetention(front.audit.actions.CDmodule.reject, front.globalVariables.connectedUserName, selectedRecord.data.REQUEST_NUMBER, front.globalVariables.codGrupo);
//																 }
//															 }
//														});

							  							 
							  						 }else{	  						 	
							  							var title = 'ERROR';
							 							var msgError = 'No se ha podido rechazar la peticion seleccionada';
							 							var windError = createWindowInfo(title, msgError , me.attributes.gridId, front.globalVariables.ERROR);
							 							windError.show();	
							  						 }
						
							  					 },
							  					 failure: function (result,request){
							  						 progresoRechazo.close();
							  						 
							  						 var title = 'ERROR';
						 							 var msgError = 'No se ha podido rechazar la peticion seleccionada';
						 							 var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
						 							 windError.show();	 
							  						 
							  						 
							  						 Ext.Ajax.request({
							  							 url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet rejectRequest',
							  							 method: 'POST'
							  						 });  
							  						 return;
							  					 },
							  					 callback: function(result, request){
							  						 progresoRechazo.close();	  						
							  						 
							  						 Ext.getCmp(me.attributes.gridId).refreshNode(selectedRecord);
							  					 }
							  				 });  
				        		 	 }else{
				        		 		 progresoRechazo.close();
				  						 
				  						 var title = 'ERROR';
			 							 var msgError = 'No se ha podido rechazar la peticion seleccionada';
			 							 var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
			 							 windError.show();	 
				  						 
				  						 
				  						 Ext.Ajax.request({
				  							 url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet rejectRequest',
				  							 method: 'POST'
				  						 });  
				  						 return;
				        		 	 }
			 				}
			 			});
		           }
	  	 	}
	       ]
		
		});
	me.callParent(arguments);
}
});	