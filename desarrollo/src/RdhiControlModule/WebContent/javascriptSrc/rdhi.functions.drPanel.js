function generateRequestXmlCD(view, cdReqData, numRecords, index, fpId, progWindow, doRollback, store, sentRequestId, isOmv, isFte, warrantPkId){
	var form = Ext.getCmp(fpId);
	var isSendingOk = true;
	/*Si el usuario que crea la peticion es un usuario administrador, ademas de crear la peticion generaremos el XML de la misma y en 
	 * caso de ser la ultima peticion confirmada/enviada del mandamiento, enviarlas todas.*/
	Ext.Ajax.request({
		url: 'SendRequestFile',
		method: 'POST',
		waitMsg : 'Generando Archivo...',
		timeout: 90000,
		params:{
			sent_request_id: sentRequestId,
			is_omv: isOmv,
			is_fte: isFte
		},
		success: function (result,request)
		{
			var json = doJSON(result.responseText);
			if(json.success)
			{
				var generatedFile = getParametro(json.parametros, "generatedFile").valor;
				/*Auditamos la accion de generar peticion (confirmar)*/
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
					if (reloadForm.valor == 'true' && form.down('form').attributes.formMode === 'create')
					{
						reloadRdhiMainFormCD(fpId);//Llamamos a una funcion que resetea el formulario y deshabilita todos los campos necesarios
					}
				}
								
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=Error al generar el fichero en la llamada SendRequestFile&audit=false',
					method: 'POST'
				}); 
			}
		},
		failure: function (result,request)
		{
			isSendingOk = false;

			//Se escribe en los logs 
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet SendRequestFile&audit=false',
				method: 'POST'
			});
		},
		callback: function(result){
			index++;
			if (index < numRecords && !doRollback) {
				sendRequestCD(view, cdReqData, numRecords, index, fpId, progWindow, doRollback, store, isOmv, isFte,isSendingOk);
			} else {
				if (doRollback) {
					rollbackCD(cdReqData, warrantPkId, numRecords);
					progWindow.close();
					var title = 'ERROR';
					var msgError = 'No se han podido generar las peticiones, pruebe de nuevo, si el problema persiste contacte con el equipo de soporte.';
					var windError = createWindowInfo(title, msgError , fpId, rdhi.globalVariables.ERROR);
					windError.show();
				}else if(!isSendingOk){
					progWindow.close();
					
					var title = 'ERROR';
					var msgError = 'No se han podido enviar las peticiones, deber&aacute;n ser confirmadas de nuevo, si el problema persiste contacte con el equipo de soporte.';
					var windError = createWindowInfo(title, msgError , fpId, rdhi.globalVariables.ERROR);
					windError.show();
					reloadRdhiMainFormCD(fpId);
				}else {
					//Reiniciamos la tarea de firma
					//Ext.Ajax.request({
    					//url : '/PeriodicalFileRelocator/ResetPeriodicalSignature',
    					//method: 'POST',
    					//waitMsg : 'Generando Archivo...',
    					//timeout: 90000,
    					//params:{
    						//FIXED
    						//sent_request_id: row.get('SENT_REQUEST_PK_ID'),
    						//sent_request_id: sentRequestId,
    						//is_omv: isOmv,
    						//is_fte: isFte
    					//},success: function(){
    						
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
					var windInfo = createWindowInfo(title, msgInfo , fpId, rdhi.globalVariables.INFO);
					windInfo.show();
					reloadRdhiMainFormCD(fpId);
				}
			}
		}
	});             		
}

//Funcion para guardar un Mandamiento.
function onButtonGuardarClicked(fpId, isOmv, isFte){
	
	var catalogueRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
	var store = catalogueRequest.getStore();
	
	//Flag que indica que la entrada es correcta.
	var inputCorrect = true;
	
	//Comprobacion de que las peticiones con dato estructurado dispongan de informacion adicional
		for(var i = 0 ; i < store.data.length && inputCorrect ; i++){ 
			if(store.getAt(i).data.INPUT_FIELD_TYPE_ID == 99){
				if (store.getAt(i).data.ADDITIONAL_ATTACHMENT_ID == 0 || store.getAt(i).data.ADDITIONAL_ATTACHMENT_ID == null){
					var title = 'ERROR';
					var msgError = 'No se ha introducido un Archivo Adjunto Adicional';
					var windError = createWindowInfo(title, msgError , fpId, rdhi.globalVariables.ERROR);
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
		var juzgado = Ext.getCmp(fpId + '_idComboCourts');
		var tipoDeProcedimiento = Ext.getCmp(fpId + '_idComboProcedureTypes');
		var numeroDeProcedimiento = Ext.getCmp(fpId + '_ProcedureNumber');
		var numContainedRequests = Ext.getCmp(fpId+'_peticionCdCatalogue_grid').store.data.length;
		var operadora = Ext.getCmp(fpId + '_idComboCSPWarrant');
		var sistema = Ext.getCmp(fpId + '_idComboLeasWarrant');
		var archivoDelMandamiento = Ext.getCmp(fpId + '_warrantAttachmentId');
		var fechaMandamiento = Ext.Date.format(Ext.getCmp(fpId + '_warrantDocumentDate').value,'d/m/Y');
		var numRefInterna = Ext.getCmp(fpId + '_numRefInternaId');
		var ventanaGuardado = Ext.MessageBox.wait('Guardando Mandamiento en Base de Datos');
		var userCodGrupo = Ext.getCmp(fpId + '_idComboUserGroupsWarrant');
		var formWithoutFile = Ext.getCmp(fpId+'_formWithoutFile');
	
		var form = formWithoutFile.getForm();
		/* Si el formulario es valido, el botón estará habilitado y se genera el mandamiento
		 * y las peticiones, sino, el botón no debería habilitarse */
		if(form.isValid() && inputCorrect){
			Ext.Ajax.request({
				url : '/FrontDAPI/SaveNewWarrant',
				method: 'POST',
				params: {
		    		'PROCEDURE_TYPE_ID' : tipoDeProcedimiento.value,
		    		'PROCEDURE_NUMBER' : numeroDeProcedimiento.value,
		    		'NUM_CONTAINED_REQUESTS' : numContainedRequests,
		    		'COURT_ID' : juzgado.value,
		    		'CSP_ID': operadora.value,
		    		'SYSTEM': sistema.value,
		    		'WARRANT_ATTACHMENT_ID' : archivoDelMandamiento.value,
		    		'WARRANT_DOCUMENT_DATE': fechaMandamiento,
		    		'NUM_REF_INTERNA': numRefInterna.value,
		    		'USER_COD_GRUPO': userCodGrupo.value,
		    		'MODULE_ID': front.auditVariables.CD_MODULE
				},
				waitMsg : 'Generando mandamiento...',
				timeout: 90000,
				success: function (result,request)
		    		{        	
		        	ventanaGuardado.close();
		        	var json = JSON.parse(result.responseText);
		        	
		        	if(json.success)
					{
		                var warrantIdInserted = getParametro(json.parametros, "warrantIdInserted").valor;
		                Ext.getCmp(fpId + '_warrantHiddenId').setValue(warrantIdInserted);
		                
		                /*Auditamos la accion de crear mandamiento*/
		                callAuditWarrant(warrantIdInserted, front.audit.actions.warrantModule.create);
		                
		                Ext.Ajax.request({
							url : 'WriteLog?error_info=info&mensaje=El mandamiento se ha guardado correctamente',
							method: 'POST'
						});
		                
		                var index = 0;
		            	var doRollback = false;
		            	var preAltaReqDoneIds = [];
		            	
		            	var progWindow = Ext.MessageBox.wait('Generando las peticiones de Conservacion de Datos de la lista, por favor espere...');
		            	
		            	var view = catalogueRequest.getView();
		            	var numRecords = store.data.length;
		            	//Variable que indicara que cuando las peticiones se envien , si falla el envio se informe al usuario.
		            	var isSendingOk = true;
		            	sendRequestCD(view, preAltaReqDoneIds,numRecords , index, fpId, progWindow, doRollback,store,  isOmv, isFte, isSendingOk);
		    		}               
		        },
		        failure: function(form, action) {	
		        	ventanaGuardado.close();
			       
			        var title = 'ERROR';
					var msgError = 'No se ha podido guardar la petici&oacute;n en Base de Datos';
					var windError = createWindowInfo(title, msgError , fpId, rdhi.globalVariables.ERROR);
				    windError.show();
			        
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=Error en la llamada al servlet SaveNewWarrant',
						method: 'POST'
					});  
					return;	                        
		        }		        
		    });		
		}
	}
}

