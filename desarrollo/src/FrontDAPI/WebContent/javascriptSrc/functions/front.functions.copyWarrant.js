/**
 * funcion para cargar el combo de provincias
 * @param combo
 * @param json
 */
function loadProvinceWCombo(combo, paramValue){
	
	WarrantWindow = combo.up('*[itemId=warrantWindow]');
	WarrantWindow.winMask();
	combo.store.load({
		params:{
			PROVINCE_CODE: paramValue
		},
		callback: function(){
			combo.setValue(paramValue);
			WarrantWindow.winUnMask();
		}
	});
	
}
/**
 * funcion para cargar el combo de Localidades
 * @param combo
 * @param json
 */
function loadTownWCombo(combo, json){
	
	WarrantWindow = combo.up('*[itemId=warrantWindow]');
	WarrantWindow.winMask();
	combo.store.load({
		params:{
			province_code: json['PROVINCE_CODE']			
		},
		callback: function(){
			combo.setValue(json['TOWN_ID']);
			WarrantWindow.winUnMask();
		}
	});
	
}
/**
 * funcion para cargar el combo de Juzgados
 * @param combo
 * @param json
 */
function loadCourtWCombo(combo, json){
	
	WarrantWindow = combo.up('*[itemId=warrantWindow]');
	WarrantWindow.winMask();
	combo.store.load({
		params:{
			town_id: json['TOWN_ID']
		},
		callback: function(){
			combo.setValue(json['COURT_ID']);
			WarrantWindow.winUnMask();
		}
	});
	
}
/**
 * funcion para cargar el combo de tipo de procedimiento
 * @param combo
 * @param json
 */
function loadProcedureTypeWCombo(combo, paramValue){
	
	WarrantWindow = combo.up('*[itemId=warrantWindow]');
	WarrantWindow.winMask();
	combo.store.load({
		params:{
			PROCEDURE_TYPE_ID: paramValue
		},
		callback: function(){
			combo.setValue(paramValue);
			WarrantWindow.winUnMask();
		}
	});
	
}
/**
 * funcion para cargar el combo de LEAS
 * @param combo
 * @param json
 */
function loadLeaWCombo(combo, paramValue){

	WarrantWindow = combo.up('*[itemId=warrantWindow]');
	WarrantWindow.winMask();
	
	combo.store.load({
		params:{
			LEA_ALIAS: paramValue
		},
		callback: function(){
			combo.setValue(paramValue);
			combo.setEditable(false);
			combo.setReadOnly(true);
			WarrantWindow.winUnMask();
		}
	});
	
}


/**
 * funcion para cargar el combo de grupos
 * @param combo
 * @param json
 */
function loadGruposWCombo(combo, paramValue){

	WarrantWindow = combo.up('*[itemId=warrantWindow]');
	WarrantWindow.winMask();
	
	combo.getStore().load({
		params:{
			'userName': front.globalVariables.userName,
			'codGrupo': paramValue
		},
		callback: function(){
			combo.setValue(paramValue);
			combo.setEditable(false);
			combo.setReadOnly(true);
			WarrantWindow.winUnMask();
		}
	});
	
}
/**
 * funcion para cargar el PDF en su panel
 * @param cPanelPDF
 * @param attId
 */
function loadPDFFile(cPanelPDF, attId ){
	Ext.Ajax.request({				// Llamar al servlet para que cargue los datos antes de mostrarlos.
			url : '/FrontDAPI/LoadWarrantAttachmentFileSystem',
			method: 'POST',
			params: {
				warrant_id: attId	
			},
			waitMsg: 'Cargando Fichero...',
			success: function (result, request) {
				
				var jsonPdf = doJSON(result.responseText);
				reloadPDFPanelItemDown(cPanelPDF , jsonPdf.parametros[0].valor);
				
			}
			
});
}

/**
 * funcion para generar los warrants de copia
 * @param ventana
 * @param moduleId
 * @param comprobante
 * 
 */
function copyWarrants(ventana, moduleId, comprobante, panelUp){
	 ventana.mask('Generando mandamiento...');
	 
	 var warrantStore = ventana.down('component[itemId/="gridCopyWarrant"]').getStore();
	 //console.log(ventana.down('component[itemId/="gridCopyWarrant"]').id);
	 //return true;
	if(comprobante && warrantStore.data.items.length>0){
		numeroDeProcedimiento = warrantStore.getAt(0).data.ProcedureNumber;
		juzgado = warrantStore.getAt(0).data.COURT_ID;
		operadora = warrantStore.getAt(0).data.CSP_ID;
		sistema = warrantStore.getAt(0).data.LEA_ALIAS;
		archivoDelMandamiento = warrantStore.getAt(0).data.WARRANT_ATTACHMENT_ID;
		fechaMandamiento = Ext.Date.format(warrantStore.getAt(0).data.WarrantDate,'d/m/Y');
		numRefInterna = warrantStore.getAt(0).data.NUM_REF_INTERNA;
		userCodGrupo = warrantStore.getAt(0).data.USER_COD_GRUPO;
		tipoDeProcedimiento = warrantStore.getAt(0).data.PROCEDURE_TYPE_ID;
		warrant_xml_id = warrantStore.getAt(0).data.WARRANT_ID_XML;
		var processingHasFailed = false;
		Ext.Ajax.request({
			url : '/FrontDAPI/SaveNewWarrant',
			method: 'POST',
			params: {
	    		'PROCEDURE_TYPE_ID' : tipoDeProcedimiento,
	    		'PROCEDURE_NUMBER' : numeroDeProcedimiento,
	    		'NUM_CONTAINED_REQUESTS' : 0,
	    		'COURT_ID' : juzgado,
	    		'CSP_ID': operadora,
	    		'SYSTEM': sistema,
	    		'WARRANT_ATTACHMENT_ID' : archivoDelMandamiento,
	    		'WARRANT_DOCUMENT_DATE': fechaMandamiento,
	    		'NUM_REF_INTERNA': numRefInterna,
	    		'USER_COD_GRUPO': userCodGrupo,
	    		'MODULE_ID': moduleId
			},
			waitMsg : 'Generando mandamiento...',
			timeout: 90000,
			success: function (result,request)
	    		{
	        	var json = JSON.parse(result.responseText);
	        	
	        	if(json.success)
				{
	        		callWritelogInfo(front.modules.warrant_module, '-- mandamiento generado correctamente', false);
	    		}else{
	    			callWritelogError(front.modules.warrant_module, '-- Error al generar el mandamiento', false);
	    			processingHasFailed = true;
	    		}
	        },
	        failure: function(form, action) {
	        	callWritelogError(front.modules.warrant_module, '-- Error en la llamada al servlet SaveNewWarrant', false);
	        	processingHasFailed = true;
	        },
	        callback: function(result,request,response){
	        	
	        	if(!processingHasFailed)
				{
	        		var json = JSON.parse(response.responseText);
	                var warrantIdInserted = getParametro(json.parametros, "warrantIdInserted").valor;
	                
	                callWritelogInfo(front.modules.warrant_module, '-- El mandamiento se ha guardado correctamente', false);
	                callAuditWarrantCopy(warrantIdInserted, front.audit.actions.warrantModule.copyWarrant, warrant_xml_id);
	                ventana.unmask();
	            	getDataILCCopyById(ventana, warrantStore, moduleId, warrantIdInserted, 0, panelUp);
				}else{
					ventana.unmask();
					var windInfo = createWindowInfo('Error', 'Error al copiar el Mandamiento' , ventana.id, front.globalVariables.ERROR);
					windInfo.show();
					return true;
				}	
	        }
	    });
	}else {
		ventana.unmask();
		upGridId = panelUp.items.keys[0];
		
		var title = 'INFO';
		var msgInfo = 'Peticiones copiadas correctamente.';
		var windInfo = createWindowInfoOnWindow(title, msgInfo, ventana.id, front.globalVariables.INFO, upGridId);
		windInfo.show();
		
		return true;
	}
}
/**
 * funcion para conseguir los datos de las peticiones de un warrant copiado
 * @param ventana
 * @param warrantStore
 * @param moduleId
 * @param comprobante
 * @param warrantPkId
 * @returns {Boolean}
 */
function getDataILCCopyById(ventana, warrantStore, moduleId, warrantPkId, index, panelUp){
	ventana.mask('Cargando Petici&oacute;n...');
	arrayPeticiones = warrantStore.getAt(0).data.hi1_pk_ids;
		if(arrayPeticiones.length>index){
			var processingHasFailed = false;
			Ext.Ajax.request({
				url : '/Hi1ControlModule/LoadHi1RequestCopyData',
				method: 'POST',
				params: {
		    		'hi1RequestPkId' : arrayPeticiones[index],
				},
				waitMsg: 'Cargando Fichero...',
				timeout: 90000,
				success: function (result,request)
		    		{
						var json = JSON.parse(result.responseText);
			        	
			        	if(json.success)
						{
			        		callWritelogInfo(front.modules.warrant_module, '-- Datos de la peticion recuperados correctamente', false);
			    		}else{
			    			callWritelogInfo(front.modules.warrant_module, '-- Error al recuperar los datos de la peticion', false);
			    			processingHasFailed = true;
			    		}
		    		},
		        failure: function(form, action) {	
		        	
		        	processingHasFailed = true;
		        	callWritelogError(front.modules.warrant_module, '-- Error en la llamada al servlet LoadHi1RequestCopyData', false);
					                          
		        },
		        callback: function(Opts,success, response){
		        	
		        	if(!processingHasFailed){
		        		var json = JSON.parse(response.responseText);
		        		data = JSON.parse(getParametro(json.parametros, "Hi1Request").valor);
		        		ventana.unmask();
			        	sendRequestILCCopy(ventana, warrantStore, moduleId, warrantPkId, data, index, panelUp);
		        	}else{
		        		doRollbackDeleteCopyRequest(warrantPkId);
		        		ventana.unmask();
		        		var windInfo = createWindowInfo('Error', 'Error al copiar la peticion  ' , ventana.id, front.globalVariables.ERROR);
						windInfo.show();
	        			return true;
		        	}
		        	
		        }
		    });

		}else{
			//borrar el ultimo warrant y llamar de nuevo 
			warrantStore.removeAt(0);
			ventana.unmask();
			copyWarrants(ventana, moduleId, true, panelUp);
			
		}
}
/**
 * funcion para generar peticiones HI1
 * @param ventana
 * @param warrantStore
 * @param moduleId
 * @param comprobanteHi1
 * @param warrantPkId
 * @param json
 */
function sendRequestILCCopy(ventana, warrantStore, moduleId, warrantPkId, data, index, panelUp){
	ventana.mask('Generando Petici&oacute;n...');
	var startDate = Ext.Date.format(Ext.Date.parse(data.START_DATE, "YmdHis*"), "d/m/Y");
	var endDate = Ext.Date.format(Ext.Date.parse(data.END_DATE, "YmdHis*"), "d/m/Y");
	var startHour = Ext.Date.format(Ext.Date.parse(data.START_HOUR, "YmdHis*"), "H:i:s");
	var endHour = Ext.Date.format(Ext.Date.parse(data.END_HOUR, "YmdHis*"), "H:i:s");
	var cspId = warrantStore.getAt(0).data.CSP_ID;
	var hi1RequestTypeId = data.HI1_REQUEST_TYPE_ID;
	var interceptionModeId = data.INTERCEPTION_MODE_ID;
	var interceptionCriteriaId = data.INTERCEPTION_CRITERIA_ID;
	var hi1PriorityId = data.HI1_PRIORITY_ID;
	var hi1DeliveryAudioTypeId = data.DELIVERY_AUDIO_TYPE_ID;
	var inputFieldValue = data.INPUT_FIELD_VALUE;
	var networkId = data.NETWORK_ID;
	var countryId = data.COUNTRY_ID;
	var commentsToAdmin = data.COMMENTS_TO_ADMIN;
	var commentsToCsp = data.CSP_MESSAGE;
	var LIID = data.LIID;
	var processingHasFailed = false;
	Ext.Ajax.request({
		url : '/FrontDAPI/SaveHi1Request',
		method: 'POST',
		params: {
			'START_DATE': startDate,
			'END_DATE': endDate,
			'START_HOUR': startHour,
			'END_HOUR': endHour,
			'CSP_ID': cspId, 
			'CODIGO_GRUPO': userCodGrupo.value,
			'CONNECTED_USER_NAME': front.globalVariables.connectedUserName,
			'USER_ROLE_NAME': front.globalVariables.userRoleName,
			'WARRANT_ID_HIDDEN': warrantPkId,
			'COMMENTS_TO_CSP': commentsToCsp,
			'COMMENTS_TO_ADMIN': commentsToAdmin,
			'HI1_REQUEST_TYPE_ID': hi1RequestTypeId,
			'INTERCEPTION_MODE_ID': interceptionModeId,
			'INTERCEPTION_CRITERIA_ID': interceptionCriteriaId,
			'HI1_PRIORITY_ID': hi1PriorityId,
			'HI1_DELIVERY_AUDIO_TYPE_ID': hi1DeliveryAudioTypeId,
			'INPUT_FIELD_VALUE': inputFieldValue,
			'NETWORK_ID': networkId,
			'COUNTRY_ID': countryId
		},
		waitMsg : 'Generando Petici&oacute;n...',
		timeout: 90000,
		success: function (result,request)
    		{
				var json = JSON.parse(result.responseText);
	        	
	        	if(json.success)
				{
	        		callWritelogInfo(front.modules.warrant_module, '-- La llamada al servlet SaveHi1Request se ha efectuado correctamente', false);
	        		ventana.unmask();
	    		}else{
	    			processingHasFailed = true;
	    			ventana.unmask();
	    		}
        },
        failure: function(form, action) {
        	processingHasFailed = true;
			callWritelogError(front.modules.warrant_module, '-- Error en la llamada al servlet SaveHi1Request', false);
			ventana.unmask();
        },
        callback: function(Opts,success, response){
        	

        	if(!processingHasFailed){
        		var json = JSON.parse(response.responseText);
        		
        		var hi1PkId = getParametro(json.parametros, "hi1RequestId").valor;
        		if (ad.actionVariables.MJConfirmarPetIlc){
        			ventana.mask('Generando Archivo...');
    	        	Ext.Ajax.request({
    					url : '/Hi1ControlModule/SendHi1FileRequest',
    					method: 'POST',
    					waitMsg : 'Generando Archivo...',
    					timeout: 90000,
    					params:{
    						hi1_request_id: hi1PkId,
    						is_omv: null						
    					},
    					success: function (result,request) {					
    					  var json = doJSON(result.responseText);
    		    		  if(json.success){
    		    			  var generatedFile = getParametro(json.parametros, "generatedFile").valor;
    		    			  var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1);
    		    			  
    		    			  callWritelogInfo(front.modules.warrant_module, '-- Se ha guardado el archivo. Nombre del archivo: '+fileName, false);    			  
    		    		  } else {
    		    			  processingHasFailed = true;
    		    			  callWritelogError(front.modules.warrant_module, '-- Se ha generado un error al generar el archivo.', false);
    		    		  }
    		    		  ventana.unmask();
    					},
    					failure: function (result,request) {
    						callWritelogError(front.modules.warrant_module, '-- Se ha generado un error al llamar al servlet SendHi1FileRequest.', false);
    						processingHasFailed = true;
    						ventana.unmask();
    					},
    					callback: function (result, request){
    						if(processingHasFailed){
    							
    							doRollbackDeleteCopyRequest(warrantPkId);
    			    			var windInfo = createWindowInfo('Error', 'Error al copiar la peticion ' , ventana.id, front.globalVariables.ERROR);
    							windInfo.show();
    							
    							return true;
    						}else{
    							index++;
    							callAuditILCModuleCopy(LIID, hi1PkId, front.audit.actions.warrantModule.copyRequestILC);
    							callAuditILCModule(hi1PkId, front.audit.actions.ILCmodule.confirmReq);
    							getDataILCCopyById(ventana, warrantStore, moduleId, warrantPkId, index, panelUp);
    						}
    					}	
    				});
        		}else{
        			index++;
        			callAuditILCModuleCopy(LIID, hi1PkId, front.audit.actions.warrantModule.copyRequestILC);
					getDataILCCopyById(ventana, warrantStore, moduleId, warrantPkId, index, panelUp);
        		}
        		
        		
        		}else{
        			doRollbackDeleteCopyRequest(warrantPkId);
	    			var windInfo = createWindowInfo('Error', 'Error al copiar la peticion ' , ventana.id, front.globalVariables.ERROR);
					windInfo.show();
					return true;
        		}
        }
    });
	
	
}
/**
 * funcion que borra mandamientos y peticiones incorrectas y sus auditorias
 * @param warrantPkId
 */
function doRollbackDeleteCopyRequest(warrantPkId){
	var successFlag = false;
	Ext.Ajax.request({
		url : '/WarrantManagementModule/DeleteCopyRequestFromRollback',
		method: 'POST',
		params: {
    		'warrantId' : warrantPkId
		},
		timeout: 90000,
		waitMsg: 'Cargando Fichero...',
		success: function (result,request)
    		{
				var json = JSON.parse(result.responseText);
	        	if(json.success){
	        		successFlag = true;
	            	callWritelogInfo(front.modules.warrant_module, '-- Rollback ejecutado correctamente.', false); 
	        	}
    		},
        failure: function(form, action) {
        	
        	callWritelogError(front.modules.warrant_module, '-- Error en la llamada al servlet DeleteCopyRequestFromRollback.', false);  
        },
        callback: function (result, request, response){
        	if(!successFlag){
            	callWritelogError(front.modules.warrant_module, '-- Error al hacer Rollback.', false); 
        	}else{
        		var json = JSON.parse(response.responseText);
        		liid_list = JSON.parse(getParametro(json.parametros, 'liid_list').valor);
				rollBackAuditData(liid_list.LIID_list, front.audit.actions.warrantModule.copyRequestILC, front.auditVariables.ILC_MODULE);
				rollBackAuditData(warrantPkId, front.audit.actions.warrantModule.copyWarrant, front.auditVariables.WARRANT_MODULE);
        	}
        }
    });
	
}