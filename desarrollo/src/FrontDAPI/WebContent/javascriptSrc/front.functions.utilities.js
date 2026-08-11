/**** LOGS ***/
/**
 * Metodo para insertar en el log un mensaje de info desde frontEnd.
 * @param moduleName
 * @param message
 * @param auditFlag
 */
function callWritelogInfo(moduleName, message, auditFlag){
	Ext.Ajax.request({
		url : '/'+moduleName+'/WriteLog',
		method: 'POST',
		params:{
			error_info: 'info',
			mensaje: message,
			audit: auditFlag
		}
	});
}

/**
 * Metodo para insertar en el log un mensaje de error desde frontEnd.
 * @param moduleName
 * @param message
 * @param auditFlag
 */
function callWritelogError(moduleName, message, auditFlag){
	Ext.Ajax.request({
		url : '/'+moduleName+'/WriteLog',
		method: 'POST',
		params:{
			error_info: 'error',
			mensaje: message,
			audit: auditFlag
		}
	});
}

/**** OTROS ****/

/**
 * M�todo para mover los ficheros de un mandamiento
 * @param warrantIdXml
 */
function sentWarrantReqFiles(warrantIdXml, warrantPkId){
	
	Ext.Ajax.request({
		url : '/FrontDAPI/MoveWarrantRequests',
		method: 'POST',
		timeout: 90000,
		params:{
			warrant_id_xml: warrantIdXml,
			warrant_pk_id: warrantPkId
		},
		success: function (result,request){
			 var json = doJSON(result.responseText);
			 if(json.success)
    		  {
				 Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=Comprobadas las peticiones del mandamiento: '+warrantIdXml,
						method: 'POST'
	    			  });
    		  }
		},failure: function(result,request){
			 Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet MoveWarrantRequests&audit=false',
					method: 'POST'
			 }); 
		}
		});	
}

/**
 * Funcion para obtener el valor a precargar en el combo de tipo de audio para peticiones de hi1
 * @returns {Number}
 */
function loadHi1SoundModeFromOrg(){
	//Valor por defecto ser� MONO = 0
	var hi1AudioType = 0;
	//Si la organizacion es tipo GC el valor por defecto ser� STEREO =1
	if(front.globalVariables.organization === 'GC'){
		hi1AudioType = 1;
	}
	return hi1AudioType;
}

/********************FORMATEADORES******************************/

/**
 * Funcion que recibe el valor de un campo tipo xtype: datefield de extJs y devuelve la cadena fecha formateada
 * @param dateFieldValue
 * @returns
 */
function formatExtJsDateStr(dateFieldValue){
	
	var strDate = Ext.Date.format(dateFieldValue, 'd/m/Y');
	return strDate;
}

/**
 * Funcion que recibe el valor de un campo tipo xtype: timefield de extJs y devuelve la cadena hora formateada
 * @param hourFieldValue
 * @returns
 */
function formatExtJsHourStr(hourFieldValue){
	
	var strHour = Ext.Date.format(hourFieldValue, 'H:i:s');
	return strHour;
}

/*****************VALIDACIONES****************************/
/**
 * Metodo para comprobar si en el grid de peticiones de HIA, las peticiones de tipo
 * no estructurado tienen los ficheros adjuntos obligatorios.
 * */
function checkAttachments(fpId){

	var catalogueRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
	var store = catalogueRequest.getStore();

	//Flag que indica que la entrada es correcta.
	var attIsOk = true;

	//Comprobacion de que las peticiones con dato estructurado dispongan de informacion adicional
	for(var i = 0 ; i < store.data.length && attIsOk ; i++){ 
		if(store.getAt(i).data.INPUT_FIELD_TYPE_ID == 99){
			if (store.getAt(i).data.ADDITIONAL_ATTACHMENT_ID == 0 || store.getAt(i).data.ADDITIONAL_ATTACHMENT_ID == null){

				attIsOk = false;
				
				var title = 'ERROR';
				var msgError = 'No se ha introducido un Archivo Adjunto Adicional';
				var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.ERROR);
				windError.show();				
			}		
		}
	}
	return attIsOk;
}


/***************************************************************/
/** Requisito del ticket 0003163:**/ 
function applyImeiValidatorByOrg(){
	// Se cambia el validador a hi1ImeiValidator para todas las organizaciones (Nuevo requisito del ticket 0003163)
	var validator = 'hi1ImeiValidator';
	
//	if(front.globalVariables.organization === 'GC'){
//		validator = 'hi1ImeiValidator';
//	}else if (front.globalVariables.organization === 'DGP'){
//		validator = 'imeiValidator';
//	}else{
//		validator = 'imeiValidator';
//	}
	return validator;
}
