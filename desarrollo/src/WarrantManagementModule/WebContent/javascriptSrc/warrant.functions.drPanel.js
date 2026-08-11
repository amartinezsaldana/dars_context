//Funcion para guardar un Mandamiento.
function onButtonGuardarClicked(fpId, isOmv, isFte){

	var catalogueRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
	var store = catalogueRequest.getStore();
	var warrantPkId = Ext.getCmp(fpId + '_warrantHiddenId').getValue();
	
	//Flag que indica que la entrada es correcta.
	var inputCorrect = true;

	//Comprobacion de que las peticiones con dato estructurado dispongan de informacion adicional
		for(var i = 0 ; i < store.data.length && inputCorrect ; i++){ 
			if(store.getAt(i).data.INPUT_FIELD_TYPE_ID == 99){
				if (store.getAt(i).data.ADDITIONAL_ATTACHMENT_ID == 0 || store.getAt(i).data.ADDITIONAL_ATTACHMENT_ID == null){
					
					var title = 'ERROR';
					var msgError = 'No se ha introducido un Archivo Adjunto Adicional';
					var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
					windError.show();

					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=No se ha introducido un Archivo Adjunto Adicional',
						method: 'POST'
					});

					inputCorrect = false;
					
				}				
			}
		}

	if(inputCorrect){
		
		

		var index = 0;
		var doRollback = false;
		var preAltaReqDoneIds = [];

		var view = catalogueRequest.getView();
		var numRecords = store.data.length;

		var error = false;
		
		// Incrementar el numero de peticiones en la tabla de WARRANTS
		Ext.Ajax.request({
			 url : 'IncreaseNumContainedRequests',
			 params: {
				 numRecords: numRecords,
				 warrantId: warrantPkId
			 },
			 method: 'POST',
			 success: function (result,request){
				 Ext.Ajax.request({
						url : 'WriteLog?info=info&mensaje=Se ha incrementado el numero correctamente&audit=false',
						method: 'POST'
					});  
			 },
			 failure: function (result,request) {
				 error = true;
				 Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error al incrementar el numero de peticiones',
					method: 'POST'
				}); 
			 },
			 callback: function(result,request) {
				 if (error == false){
					 var progWindow = Ext.MessageBox.wait('Generando las peticiones de Conservaci&oacute;n de Datos de la lista, por favor espere...');
					 /* Actualizamos la columna WARRANT_REQUEST_TYPE_ID del Mandamiento Judicial,
					  * Hay que hacerlo antes de a�adir las peticiones */
					 updateWarrantRequestTypeId(warrantPkId, front.auditVariables.CD_MODULE);
					 /*Variable que indica que las peticiones se guardan de forma satisfactoria*/
					 var isSendingOk = true;

					 /*Guardamos las peticiones CD*/
					 sendRequestCD(view, preAltaReqDoneIds,numRecords , index, fpId, progWindow, doRollback,store, isOmv, isFte,isSendingOk);
				 } else if (error == true){
					var title = 'ERROR';
					var msgInfo = 'Ha habido un error al incrementar las peticiones del Mandamiento.';
					var windInfo = createWindowInfo(title, msgInfo , fpId, warrant.globalVariables.ERROR);
					windInfo.show();
				 }
			 }
		});
		
		
	}
}

/**
 * Funcion que se invoca desde front.functions.drPanel.js en la funcion sendRequestCD, de forma que aunque la llamada este 
 * en el front se usa la definici�n del proyecto padre en este caso WarrantModule. 
 *  
 * @param view
 * @param cdReqData
 * @param numRecords
 * @param index
 * @param fpId
 * @param progWindow
 * @param doRollback
 * @param store
 * @param sentRequestId
 */
function generateRequestXmlCD(view, cdReqData, numRecords, index, fpId, progWindow, doRollback, store,sentRequestId, isOmv, isFte){

	var isSendingOk = true;

	/*Si el usuario que crea la peticion es un usuario administrador, adem�s de crear la petici�n generaremos el XML de la misma y en 
	 * caso de ser la ultima peticion confirmada/enviada del mandamiento, enviarlas todas.*/
	Ext.Ajax.request({
		url : 'SendRequestFileFromWarrantModule',
		method: 'POST',
		waitMsg : 'Generando Archivo de la peticion...',
		timeout: 90000,
		params:{
			sent_request_id: sentRequestId
		},
		success: function (result,request)
		{
			var json = doJSON(result.responseText);
			if(json.success)
			{
				var generatedFile = getParametro(json.parametros, "generatedFile").valor;
				/*Auditamos la accion de crear peticion*/
				callAuditCDModule(sentRequestId, front.audit.actions.CDmodule.confirm);
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Archivo '+generatedFile+' generado correctamente&audit=false',
					method: 'POST'
				});  
			}
			else
			{
				isSendingOk = false;

				//Limpiamos el formulario si se ha producido el error en la copia de xmls
				var reloadForm = getParametro(json.parametros, 'reloadForm');
				if(reloadForm !== null)
				{
					if (reloadForm.valor == 'true' )
					{
						reloadRdhiMainFormCD(fpId);//Llamamos a una funcion que resetea el formulario y deshabilita todos los campos necesarios
					}
				}

				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error al generar el fichero en la llamada SendRequestFileFromWarrantModule&audit=false',
					method: 'POST'
				}); 
			}
		},
		failure: function (result,request)
		{	    
			doRollback = true;
			//Se escribe en los logs 
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendRequestFileFromWarrantModule&audit=false',
				method: 'POST'
			});
		},
		callback: function(result){
			index++;
			if (index < numRecords && !doRollback) {
				sendRequestCD(view, cdReqData, numRecords, index, fpId, progWindow, doRollback, store, isOmv, isFte, isSendingOk);
			} else {
				if (doRollback) {
					//TODO FIXME sustituir el rollback CD por una funcion de rollbackWM
					//Actualment se produce un error Js ya que warrantPkId no tiene valor
					rollbackCD(cdReqData, Ext.getCmp(fpId + '_warrantHiddenId').getValue(), numRecords);
					progWindow.close();
					
					var title = 'ERROR';
					var msgError = 'No se han podido generar las peticiones, pruebe de nuevo, si el problema persiste contacte con el equipo de soporte.';
					var windError = createWindowInfo(title, msgError , fpId, warrant.globalVariables.ERROR);
					windError.show();
				}else if(!isSendingOk){
					progWindow.close();
					
					var title = 'ERROR';
					var msgError = 'No se han podido enviar las peticiones, deber&aacute;n ser confirmadas de nuevo, si el problema persiste contacte con el equipo de soporte.';
					var windError = createWindowInfo(title, msgError , fpId, warrant.globalVariables.ERROR);
					windError.show();
				}else {
				//TODO FCG REVISAR PARA DESARROLLO FUTURO
					//Reiniciamos la tarea de firma
					//Ext.Ajax.request({
    					//url : '/PeriodicalFileRelocator/ResetPeriodicalSignature',
    					//method: 'POST',
    					//waitMsg : 'Generando Archivo...',
    					//timeout: 90000,
    					//params:{
    					//	sent_request_id: row.get('SENT_REQUEST_PK_ID'),
    					//	is_omv: isOmv,
    					//	is_fte: isFte
    					//},success: function(){
    					//	
    					//},failure: function(result,request) {	    	 		
    		    	 		//error = true;	    	 		 
    		    	 		//Ext.Ajax.request({
    					//		url : 'WriteLog?error_info=error&mensaje=Ha habido un error al reiniciar la tarea de firma',
    					//		method: 'POST'
    					//	});	
    		    		//}
    				//});
					
					Ext.Ajax.request({
						url: 'WriteLog?error_info=info&mensaje=Peticiones de Conservacion de Datos generadas correctamente.&audit=false',
						method: 'POST'
					});
					progWindow.close();
					var title = 'INFO';
					var msgInfo = 'Se han generado las peticiones de Conservacion de Datos correctamente';
					var windInfo = createWindowInfo(title, msgInfo , fpId, warrant.globalVariables.INFO);
					windInfo.show();
					reloadRdhiMainFormCD(fpId);
				}
			}
		}
	});             		
}

//Funcion que resetea el formulario y lo devuelve a su configuracion inicial
function reloadRdhiMainFormCD(fpId) {
	if(!Ext.getCmp(fpId)){
		return;
	}
	Ext.getCmp(fpId+'_idComboServices_simpleForm').clearValue();

	/*Front Warrant*/
	Ext.getCmp(fpId + '_idComboCSPWarrant').setDisabled(false);

	/*Front petition */
	Ext.getCmp(fpId + '_idComboPriorities').setValue(1);
	Ext.getCmp(fpId + '_idBeforeRequestIdText').setValue("");
	Ext.getCmp(fpId + '_DeliveryPointHIA').setValue("");
	Ext.getCmp(fpId + '_DeliveryPointHIB').setValue("");
	Ext.getCmp(fpId + '_idComboCSP_simpleForm').clearValue();
	Ext.getCmp(fpId + '_idComboServices_simpleForm').clearValue();
	Ext.getCmp(fpId + '_idComboInputFieldTypes_simpleForm').clearValue();
	
	/*Deshabilitamos los campos correspondientes para el formulario simple*/
	Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').disable();
	
	Ext.getCmp(fpId+'_idComboServices_simpleForm').getStore().load({
		params: {
			'csp_id': Ext.getCmp(fpId + '_idComboCSPWarrant').getValue()
		}
	});
	Ext.getCmp(fpId+'_idComboInputFieldTypes_simpleForm').getStore().load();

	//Hacemos load de los stores de los combos existentes en los inputForms
	if(Ext.getCmp(fpId+'_inputFieldType_10_ComboSalutation_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_10_ComboSalutation_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_11_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_11_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_11_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_11_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_13_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_13_Province_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_13_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_13_Town_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_15_ComboMapDatum_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_15_ComboMapDatum_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_16_ComboType_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_16_ComboType_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).getStore().load();

	if(Ext.getCmp(fpId+'_inputFieldType_4_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId) != undefined)
		Ext.getCmp(fpId+'_inputFieldType_4_'+front.globalVariables.userRoleName+'_'+front.globalVariables.rdhiRequestId).setFieldLabel('<b>IMEI</b>');

	Ext.getCmp(fpId + '_sendButtonCd').setDisabled(true);
	
	//Grid de Peticiones de Convervacion de Datos a Enviar
	Ext.getCmp(fpId + '_peticionCdCatalogue_grid').store.removeAll();
	
	//Catalogo de peticiones
	Ext.getCmp(fpId + '_HIAgrid').store.removeAll();
	
	//Mover el formulario con el comentario al fieldset attachmentsFieldset
	var formComments = Ext.getCmp(fpId+'_formCommentsId');	
	var fieldSet = Ext.getCmp(fpId+'_attachmentsFieldset');

	if (typeof fieldSet != 'undefined' && typeof formComments != 'undefined')
	{
		fieldSet.add(formComments);
	}	

	removeInputFormPetitionsForm(fpId);
}