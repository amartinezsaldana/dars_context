/**
 * Funcion que filtra las peticiones en funcion del formulario
 * @param obj
 * @param fpId
 */
function onButtonFiltrarClicked(obj, fpId) {

	var lef_warrant_code = Ext.getCmp(fpId + '_filter_warrant_cod').getValue();
	var lef_procedure_number = Ext.getCmp(fpId + '_filter_procedure_number').getValue();
	var lef_dil_prev = Ext.getCmp(fpId + '_filter_dil_prev').getValue();
	var lef_req_num = Ext.getCmp(fpId + '_filter_req_num').getValue();
	var lef_from_date = Ext.getCmp(fpId + '_fromDate').getSubmitValue() + " 00:00:00";
	var lef_to_date = Ext.getCmp(fpId + '_toDate').getSubmitValue()+ " 23:59:59";
	
	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
	catalogueRequest.getStore().load({
		params : {
			'warrant_code' : lef_warrant_code,
			'procedure_number' : lef_procedure_number,
			'dil_prev': lef_dil_prev,
			'req_num': lef_req_num,
			'from_date': lef_from_date,
			'to_date': lef_to_date
		}
	});

}

/*Funcion para borrar los valores de las preAltas insertados en BBDD en caso de que se produzca un error*/
function rollback(LEReqData, dict_LE){


	Ext.Ajax.request({
		url : 'DeleteLERequests',
		method : 'POST',
		params : {
			jsonArray: LEReqData,	
			LEPkId : dict_LE.dlePkId
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Se han eliminado correctamente la Evidencia Legal&audit=false',
					method: 'POST'
				});  
			}
		},
		failure: function(result){
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR al eliminar la Evidencia Legal de BBDD',
				method: 'POST'
			});  		
		},
		callback: function(result){
			rollbackPreAltas(dict_prealtas);
		}

	});

}

/**
 * Funcion que aNade las peticiones
 * @param obj
 * @param fpId
 */
function onButtonAnadirClicked(obj, fpId) {

	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
	var LERequest = Ext.getCmp(fpId + '_peticionLE_grid');

	var arrayOld = LERequest.getStore().data.items; // Array con los datos que habia en el grid de LE anteriormente

	//Array en el que almacenaremos los registros nuevos para comprobar si existen y si no anadirlos al grid.
	var newLERecords = catalogueRequest.getSelectionModel().getSelection();

	//Comprobamos si los registros que intentamos anadir ya se encuentran en la lista
	for (oldRecord in arrayOld) {
		for (newRecord in newLERecords) {

			if (arrayOld[oldRecord].data.SENT_REQUEST_PK_ID == newLERecords[newRecord].data.SENT_REQUEST_PK_ID) {
				newLERecords.splice(newRecord, 1);
				break;
			}
			
		}
	}
	
	var arrayFinal = newLERecords.concat(arrayOld);
	
	//Si tenemos solicitudes de LE activamos el boton de Generar Evidencia Legal.
	if(arrayFinal.length > 0 ) {
		Ext.getCmp(fpId + 'saveLEButtonId').setDisabled(false);
	}
	/* No usamos la configuracion de loadData(datos, parametro), debido a que hay un bug en EXT.js 5.0, en su lugar hacemos un concat de js,
	   sustituyendo la funcionalidad que cumpliria el a�adir dicho parametro a loadData*/
	LERequest.getStore().loadData(arrayFinal);
	LERequest.doLayout();

}

/**
 * Funcion que limpia el formulario una vez guardada la LE en la BBDD.
 * @param fpId
 */
function limpiarFormulario(fpId){

	if(!Ext.getCmp(fpId)){
		return;
	}
	// Vamos a limpiar la pantalla por partes, Primero limpiamos el formulario

	//Hacemos load de los stores de todos los combos para que se limpien los filtros que pudieran tener
	Ext.getCmp(fpId+'_filter_warrant_cod').setValue("");
	Ext.getCmp(fpId+'_filter_procedure_number').setValue("");
	Ext.getCmp(fpId+'_filter_dil_prev').setValue("");
	Ext.getCmp(fpId+'_filter_req_num').setValue("");
	Ext.getCmp(fpId+'_fromDate').setValue("");
	Ext.getCmp(fpId+'_toDate').setValue("");

	// Ahora, vamos a limpiar el primer grid "Peticiones de HIA"

	Ext.getCmp(fpId+'_HIAgrid').getSelectionModel().deselectAll();
	Ext.getCmp(fpId+'_HIAgrid').getStore().removeAll();

	// Ahora, vamos a limpiar el grid "Peticiones de LE"	

	Ext.getCmp(fpId+'_peticionLE_grid').getSelectionModel().deselectAll();
	Ext.getCmp(fpId+'_peticionLE_grid').getStore().removeAll();
	Ext.getCmp(fpId + 'saveLEButtonId').setDisabled(true);


	Ext.getCmp(fpId).reset();	

}

/*Funcion para generar las peticiones de pre-Alta del grid de solicitudes.*/
function generarLERequest(vistaGrid, LEReqData, dict_LE, numRecords , index, fpId, progWindow, doRollback){

	var record = vistaGrid.getStore().getAt(index);
	var SentRequestPKId_id = record.data.SENT_REQUEST_PK_ID;

	Ext.Ajax.request({
		url : 'InsertLERequest',
		method : 'POST',
		params : {
			SentRequestPKId: SentRequestPKId_id,
			LEPkId : dict_LE.dlePkId
		},
		success : function(result) {
			var json = doJSON(result.responseText);

			if(json.success){
				/*Anadimos al array de peticiones los datos de la peticion insertada. Este array se usara en caso de que se produzca 
				 un error durante la generacion de peticiones para realizar un borrado de los registros insertados.*/
				LEReqData.push(getParametro(json.parametros, 'jsonLEpetitionData').valor);
			}else{
				doRollback = true;
			}
		},
		failure : function(result) {		
			doRollback = true;
		}
		,
		callback: function(result){
			index++;
			if(index < numRecords && !doRollback){
				generarLERequest(vistaGrid,LEReqData, dict_LE, numRecords , index, fpId, progWindow, doRollback);

			}else{
				if(doRollback){
					rollback(LEReqData, dict_LE);
					progWindow.close();
					Ext.create('front.errorMessage').show('ERROR', "Se ha producido un error en el proceso de Evidencia Legal");
				}else{
					
					Ext.Ajax.request({
						url : 'UpdateLE',
						params:{
							LEPkId : dict_LE.dlePkId
						},
						method : 'POST',
						success : function(result) {
							progWindow.close();
							Ext.create('front.infoMessage').show('INFO', "Se ha comenzado a procesar la Evidencia Legal "+ dict_LE.dleRef);
							/*Auditamos la accion de solicitud de evidencia legal*/
//							Ext.Ajax.request({
//								 url : '/DpControlModule/GetServerTime',
//								 method: 'POST',
//								 success: function (result,request){
//									 var json = doJSON(result.responseText);
//									 if (json.success){
										front.AuditLegalEvidence(front.audit.actions.LEModule.create, le.globalVariables.userCod, dict_LE.dleRef, le.globalVariables.codGrupo);
//									 }
//								 }
//							});
							
							limpiarFormulario(fpId);
						}, 
						failure : function(result) {	
							
							Ext.create('front.errorMessage').show('ERROR','Se ha producido un error al generar la LE');			
						}
					});
					
					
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

	var LERequest = Ext.getCmp(fpId + '_peticionLE_grid');

	var view = LERequest.getView();
	var store = view.getStore();
	var numRecords = store.data.length;


	Ext.Ajax.request({			// Obtiene el LE_pk_id para todos los csp
		url : 'InsertLE',
		params:{				
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			user_HNode_PkId: le.globalVariables.adHierarchyNodeId
		},
		method : 'POST',
		success : function(result) {

			var dict_LE = doJSON(result.responseText);
			var index = 0;
			var doRollback = false;
			var LEReqDoneIds = [];
			var progWindow = Ext.MessageBox.wait('Generando la evidencia legal, por favor espere...');

			/*Funcion para generar las peticiones de la LE*/
			generarLERequest(view, LEReqDoneIds , dict_LE ,numRecords , index, fpId, progWindow, doRollback);

			
		}, 
		failure : function(result) {	

			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet InsertLE, al insertar la LE',
				method: 'POST'
			});  
			Ext.create('rdhi.errorMessage').show('ERROR','Se ha producido un error al generar la LE');			
		}
	});
}

function validarFormularioFiltros(fpId){
	var lef_warrant_code = Ext.getCmp(fpId + '_filter_warrant_cod').getValue();
	var lef_procedure_number = Ext.getCmp(fpId + '_filter_procedure_number').getValue();
	var lef_dil_prev = Ext.getCmp(fpId + '_filter_dil_prev').getValue();
	var lef_req_num = Ext.getCmp(fpId + '_filter_req_num').getValue();
	var lef_from_date = Ext.getCmp(fpId + '_fromDate').getSubmitValue();
	var lef_to_date = Ext.getCmp(fpId + '_toDate').getSubmitValue();
	
	//o fechas
	
	//o diligencia previa
	
	//

}
