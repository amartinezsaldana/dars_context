/**
 * Funcion en el que obtenemos el panel y el formulario de Informacion Adicional
 */
function getAdditionalInfoForm(id, selections, windowId, panelPrincipalId){
	
	additionalInfo = Ext.create('front.hi1AdditionalInfoForm',{
		id: id +'_additionalForm',
		buttons: [
			     saveButton = Ext.create('front.button', {
					id: id +'_saveButtonId',
					formBind: true,
					text: 'Guardar',
					handler : function(){ 	
						var additionalFormId = id + '_additionalForm';
						var commentsToCsp = Ext.getCmp(additionalFormId+'_commentstextarea').getValue();
						var commentsToAdmin = Ext.getCmp(additionalFormId+'_commentstextareaToAdmin').getValue();
						
						/* Se hace un trim del valor del textArea de datos adicionales para posteriormente verificar si
						 * la cadena del textarea es vacia o no, impidiendo que el usuario introduzca espacios en 
						 * blanco en el campo*/						
						commentsToCsp = commentsToCsp.trim();
						commentsToAdmin = commentsToAdmin.trim();
						
						if (ad.actionVariables.ILCEnviarComentarioCsp){	
							if ( commentsToCsp == ""){
								front.Message.slideInfo('ERROR', 'No ha introducido Informacion Adicional.');
							} else {
								for (var i=0;i<selections.length;i++){
									selections[i].set('COMMENTS_TO_CSP', commentsToCsp);
								}
								Ext.getCmp(windowId).close();
								//Mensaje de informaci�n
								var title = 'INFO';
								var msgInfo = 'Se ha guardado el comentario correctamente ';
								var windInfo = hi1CreateWindowInfo(title, msgInfo , panelPrincipalId, front.globalVariables.INFO);
								windInfo.show();
							}							 
						} else {
							if (commentsToAdmin == "" ){
								front.Message.slideInfo('ERROR', 'No ha introducido Informacion Adicional.');
							} else {
								Ext.getCmp(windowId).close();
								for (var i=0;i<selections.length;i++){
									selections[i].set('COMMENTS_TO_ADMIN', commentsToAdmin);
								}									
								//Mensaje de informaci�n
								var title = 'INFO';
								var msgInfo = 'Se ha guardado el comentario correctamente ';
								var windInfo = hi1CreateWindowInfo(title, msgInfo , panelPrincipalId, front.globalVariables.INFO);
								windInfo.show();								
							}
						}		
					}
			     })
			     //Se elimina el boton y en su lugar se habilita el tooltip close de la ventana.
//			     ,
//			     cancelButton = Ext.create('front.button', {
//						id: id +'_cancelButtonId',
//						text: 'Cancelar',
//						handler : function(){ 	
//							Ext.getCmp(windowId).close();
//							Ext.getCmp(panelPrincipalId).unmask();
//						}
//			     })
			 ]
	});
	
	return additionalInfo;
}

/**
 * Funcion que elimina una peticion del grid de Hi1 del panel principal
 */
function onButtonDelete(id, selections, panelPrincipalId){
	
	var hi1RequestsGrid = Ext.getCmp(id + '_gridHi1Requests');	//Grid con las peticiones a enviar
	hi1RequestsGrid.getStore().remove(selections);
	
	var buttonFunction =  function(button, event)
	{ 
		Ext.getCmp(id+'_deleteHi1Requests'+'_msgWindow').close();
	};
	var title = "INFO";
	var msg = "Se han borrado las peticiones.";
	var messageWindow = Ext.create('front.customMessageWindow',{
		id: id+'_deleteHi1Requests'+'_msgWindow',
		attributes:{
			title: title,
			value: msg,
			compId: panelPrincipalId,
			windType: 'info',
			buttFunc: buttonFunction,
			msgWindowId: id+'_deleteHi1Requests'+'_msgWindow'
		}
	});
	messageWindow.show();

}

/**
 * Funcion que guarda primero el Mandamiento Hi1
 */
function onSendHi1Requests(id, warrantFormId){
	
	var warrantFormPanel = Ext.getCmp(warrantFormId);
	var hi1RequestsGrid = Ext.getCmp(id + '_gridHi1Requests');
	var store = hi1RequestsGrid.getStore();
	var processingHasFailed = false;	
	
	if (warrantFormPanel.isValid()){
	
		var juzgado = Ext.getCmp(id + '_idComboCourts');
		var tipoDeProcedimiento = Ext.getCmp(id + '_idComboProcedureTypes');
		var numeroDeProcedimiento = Ext.getCmp(id + '_ProcedureNumber');
		var numContainedRequests = 0;
		var operadora = Ext.getCmp(id + '_idComboCSPWarrant');
		var sistema = Ext.getCmp(id + '_idComboLeasWarrant');
		var archivoDelMandamiento = Ext.getCmp(id + '_warrantAttachmentId');
		var fechaMandamiento = Ext.Date.format(Ext.getCmp(id + '_warrantDocumentDate').value,'d/m/Y');
		var numRefInterna = Ext.getCmp(id + '_numRefInternaId');
		var ventanaGuardado = Ext.MessageBox.wait('Guardando peticiones...');
		var codGrupo = Ext.getCmp(id + '_idComboUserGroupsWarrant').getValue();

		var warrantId = '';
		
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
	    		'USER_COD_GRUPO': codGrupo,
	    		'MODULE_ID': front.auditVariables.ILC_MODULE
			},
			success: function (result,request){
				var json = JSON.parse(result.responseText);
	        	
	        	if(json.success) {
	        		//Recogemos el parametro idNewWarrant para determinar el WARRANT_PK_ID del WARRANT que se ha modificado.
		           	warrantId = getParametro(json.parametros, 'warrantIdInserted').valor;
		        	/*Insertamos la accion de auditoria de creacion de mandamiento*/
					callAuditWarrant(warrantId, front.audit.actions.warrantModule.create);
					
	        		Ext.Ajax.request({
						url : 'WriteLog?error_info=info&mensaje=El mandamiento se ha guardado correctamente con ID: '+warrantId,
						method: 'POST'
					});
				} else {
					processingHasFailed = true;
					Ext.Ajax.request({
						url : 'WriteLog?error_info=error&mensaje=El mandamiento no se ha guardado correctamente',
						method: 'POST'
					});
				}
	    	},
	    	failure: function (result, request){
	    		processingHasFailed = true;
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=El mandamiento no se ha guardado correctamente',
					method: 'POST'
				});
	    	},
	    	callback: function (result, request){
	    		var idMainPanel = id;
	    		if (processingHasFailed == true){
	    			//Si se ha producido un error cerramos la ventana de progreso.
	    			ventanaGuardado.close();
	    			var title = 'ERROR';
	    			var msgError = 'No se ha podido guardar el mandamiento en Base de Datos';
					var windError = createWindowInfo(title, msgError , idMainPanel, front.globalVariables.ERROR);
				    windError.show();
	    		} else {
	    			//Todo ha salido bien, procedemos a guardar las peticiones que hemos a�adido
	    			var index = 0;
	    			var hi1RequestsData = [];
	    			saveHi1Requests(warrantId, store.getCount(), store, index, id, ventanaGuardado, hi1RequestsData);
	    		}
	    	}
		});
		
	}
	else{
		var title = 'INFO';
		var msgInfo=  'El formulario no es v&aacute;lido. Revise los datos introducidos';
		var windInfo = createWindowInfo(title, msgInfo , id, front.globalVariables.INFO);
		windInfo.show();
	}
}

/**
 * Funcion que guarda las peticiones que cuelgan del Mandamiento Judicial
 */
function saveHi1Requests(warrantId, num, store, index, id, ventanaGuardado, hi1RequestsData){
	
	var record = store.getAt(index);
	var processingHasFailed = false;
	var hi1RequestId = '';
	
	var comboCsp = Ext.getCmp(id + '_idComboCSPWarrant');
	var cspId = comboCsp.getValue();
	var isOmv = checkCspsIsOMV(comboCsp.getSelectedRecord().data.CSP_STANDARD);
	var userCodGrupo = Ext.getCmp(id + '_idComboUserGroupsWarrant');
	
	var liidFormat = record.get('LIID_FORMAT');
	var manualLiid = null;
	
	if(liidFormat == 2){
		manualLiid = record.get('MANUAL_LIID');
	}

	Ext.Ajax.request({
		url: '/FrontDAPI/SaveHi1Request',
		submitEmptyText: false,
		method: 'POST',
		params: {
			'START_DATE': record.get('START_DATE'),
			'END_DATE': record.get('END_DATE'),
			'START_HOUR': record.get('START_HOUR'),
			'END_HOUR': record.get('END_HOUR'),
			'CSP_ID': cspId, 
			'CODIGO_GRUPO': userCodGrupo.value,
			'CONNECTED_USER_NAME': front.globalVariables.connectedUserName,
			'USER_ROLE_NAME': front.globalVariables.userRoleName,
			'WARRANT_ID_HIDDEN': warrantId,
			'COMMENTS_TO_CSP': record.get('COMMENTS_TO_CSP'),
			'COMMENTS_TO_ADMIN': record.get('COMMENTS_TO_ADMIN'),
			'HI1_REQUEST_TYPE_ID': record.get('HI1_REQUEST_TYPE_ID'),
			'INTERCEPTION_MODE_ID': record.get('INTERCEPTION_MODE_ID'),
			'INTERCEPTION_CRITERIA_ID': record.get('INTERCEPTION_CRITERIA_ID'),
			'HI1_PRIORITY_ID': record.get('HI1_PRIORITY_ID'),
			'HI1_DELIVERY_AUDIO_TYPE_ID': record.get('HI1_DELIVERY_AUDIO_TYPE_ID'),
			'INPUT_FIELD_VALUE': record.get('INPUT_FIELD_VALUE'),
			'NETWORK_ID': record.get('NETWORK_ID'),
			'COUNTRY_ID': record.get('COUNTRY_ID'),
			'LIID_FORMAT': liidFormat,
			'MANUAL_LIID': manualLiid,
			'NIV': record.get('NIV')
			//FIXME Este c�digo quedar� pendiente de la confirmaci�n de funcionalidad de la visualizaci�n en la aplicaci�n
			,user_HNode_PkId: front.globalVariables.adHierarchyNodeId
		},
		success: function (result, request){
			var json = doJSON(result.responseText);
			if (json.success){
				hi1RequestId = getParametro(json.parametros, 'hi1RequestId').valor;
				hi1RequestsData.push(getParametro(json.parametros, 'hi1RequestId').valor);
				//Auditamos la accion de CREAR una petici�n	de HI1
				callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.generateReq);
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=La peticion con id: '+hi1RequestId+' se ha guardado correctamente',
					method: 'POST'
				});
			} else {
				processingHasFailed = true;
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=La peticion no se ha guardado correctamente',
					method: 'POST'
				});
			}
		}, 
		failure: function (result, request){
			processingHasFailed = true;
			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=La peticion no se ha guardado correctamente',
				method: 'POST'
			});
		}, 
		callback: function(result, request){
			var idMainPanel = id;
			if (processingHasFailed == false){
				//Todo ha salido bien tenemos que generar el archivo XML
				if (ad.actionVariables.MJConfirmarPetIlc){
					//Si el usuario es Administrador generamos el archivo
					Ext.Ajax.request({
						url : 'SendHi1FileRequest',
						method: 'POST',
						waitMsg : 'Generando Archivo...',
						timeout: 90000,
						params:{
							hi1_request_id: hi1RequestId,
							is_omv: isOmv						
						},
						success: function (result,request) {					
						  var json = doJSON(result.responseText);
			    		  if(json.success){
			    			  var generatedFile = getParametro(json.parametros, "generatedFile").valor;
			    			  var fileName = generatedFile.substring(generatedFile.lastIndexOf("\\")+1); //Nos quedamos con el nombre del fichero solamente
			    			  //Auditamos la peticion
			   			  	  callAuditILCModule(hi1RequestId, front.audit.actions.ILCmodule.confirmReq);
			    			  Ext.Ajax.request({
								url : 'WriteLog?error_info=info&mensaje=Se ha guardado el archivo. Nombre del archivo: '+fileName,
								method: 'POST'
			    			  });				    			  
			    		  } else {
			    			  processingHasFailed = true;
			    			  Ext.Ajax.request({
								url : 'WriteLog?error_info=error&mensaje=Se ha generado un error al generar el archivo.',
								method: 'POST'
			    			  });
			    		  }
						},
						failure: function (result,request) {	    	
							processingHasFailed = true;
							Ext.Ajax.request({
								url : 'WriteLog?error_info=error&mensaje=Se ha generado un error al generar el archivo.',
								method: 'POST'
							});						    	 		
						},
						callback: function (result, request){
							if (processingHasFailed == false) {
								index++;
								if (index<num){//TODO FIXME PONER QUE DEPENDA SI TIENE CASOS ESPECIALES PARA NO LLAMARSE A SI MISMA SI NO A CREAR LAS HIJAS
									
									saveHi1Requests(warrantId, num, store, index, id, ventanaGuardado, hi1RequestsData);
								} else {
									ventanaGuardado.close();
									//Se han enviado todas las peticiones					
									var title = 'INFO';
									var msgInfo = 'Se han enviado todas las peticiones.';
									var windInfo = createWindowInfo(title, msgInfo , idMainPanel, 'info');
									windInfo.show();
									//Limpiar Formulario
									reloadHi1MainFormPanel(id);
								}
							} else {
								ventanaGuardado.close();
								//Si no se han podido enviar las peticiones revertimos el estado del mandamiento
								updateWarrantStateId(warrantId, front.globalVariables.warrantStatePendiente);
								var title = 'ERROR';
								var msgError = 'No se han podido enviar las peticiones. </br>'+ 
									'Intente confirmarlas desde el modulo de mandamientos. </br>'+ 
									'Si el problema persiste contacte con el equipo de soporte.';
								var windError = createWindowInfo(title, msgError , idMainPanel, 'error');
								windError.show();								
								reloadHi1MainFormPanel(id);
							}
						}	
					});
				} else {
					//Si el usuario no es Administrador
					index++;
					if (index<num){
						saveHi1Requests(warrantId, num, store, index, id, ventanaGuardado, hi1RequestsData);
					} else {
						ventanaGuardado.close();
						//Se han enviado todas las peticiones					
						var title = 'INFO';
						var msgInfo = 'Se han guardado todas las peticiones correctamente.';
						var windInfo = createWindowInfo(title, msgInfo , idMainPanel, 'info');
						windInfo.show();
						//Limpiar Formulario
						reloadHi1MainFormPanel(id);
					}
				}
			} else {
				// Hacemos rollback de peticiones Hi1
				doRollbackHi1Requests(hi1RequestsData, warrantId);
				// Ha habido algun error en el guardado de las peticiones
				ventanaGuardado.close();
				var title = 'ERROR';
				var msgError = 'No se han podido guardar las peticiones.';
				var windError = createWindowInfo(title, msgError , idMainPanel, front.globalVariables.ERROR);
			    windError.show();
			}
		}
	});	
	
}