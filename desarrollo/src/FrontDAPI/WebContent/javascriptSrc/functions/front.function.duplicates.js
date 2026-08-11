
/**
* Funcion asignada a la ventana a mostrar en caso de que existan peticiones duplicadas de intervención en el sistema.  
**/
function getWindowButtonFnc(window, auxfunc){
	var func =  function(button) {
		if (button === 'yes') {
			window.unmask();
			auxfunc();
		}else{
			window.unmask();
			this.close();
		}
	};
	return func;
}


/**** DUPLICADOS HIA****/
/**
 * Funcion utilizada para comprobar que no haya peticiones duplicadas en el sistema de una peticion.
 */
function checkIfRequestExist(window ,reqNumber, auxfunc, tabPanel, gridDuplicates, form){

	window.mask('Comprobando duplicidad de la petici&oacute;n');

	Ext.Ajax.request({
		url : "/FrontDAPI/CheckRequestDuplicate",
		method: 'POST',
		params: {
			req_number: reqNumber
		},success: function(result,request){
			var json = doJSON(result.responseText);

			if(json.success)
			{
				var isDuplicated = getParametro(json.parametros, "isDuplicated").valor;
				if(isDuplicated === 'true'){
					Ext.Msg.show({
						title:'Atenci&oacute;n',
						message: 'Se han encontrado peticiones ya existentes en el sistema con estos datos. &iquest;Desea confirmarla de todos modos? </br>'+
						' Pulse SI, para confirmar la peticion. </br>' +
						' Pulse NO, si quiere revisar las duplicadas. ',
						buttons: Ext.Msg.YESNO,
						icon: Ext.Msg.WARNING,
						closable: false,
						closeAction: 'destroy',
						draggable: false,
						constrain: true,
						renderTo: window.id,
						floatable: true,
						fn: function(button) {
							if (button === 'yes') {
								//
								window.unmask();
								auxfunc();
							}else{
								//Si el grid ya existe, lo eliminamos y lo sustituimos por el nuevo.
								if(gridDuplicates != undefined && gridDuplicates!= null){
									tabPanel.remove(gridDuplicates);
								}
								var grid = getGridDuplicates(reqNumber);
								tabPanel.add(grid);
								tabPanel.updateLayout();
								tabPanel.setActiveTab(1);
								//Cargamos el grid de las peticiones duplicadas.
								grid.store.load({ params : {req_number: reqNumber }});
								
								//Ocultamos el botton confirmar y mostramos el de continuar con la confirmacion.
								form.down('component[itemId="confirmRequest_beforeDuplicate"]').setHidden(false);
								form.down('component[itemId="confirmRequestHIA_Front"]').setHidden(true);

								window.unmask();
								this.close();
							}
						}
					});
				}else{
					window.unmask();
					auxfunc();
				}
			}else{
				window.unmask();
				
				var title = 'ERROR';
    			var msgError = 'Se ha producido un error al comprobar la duplicidad de las peticiones. </br>';
    			var windError = createWindowInfo(title, msgError , window.id, 'error');
    			windError.show();
    			callWritelogError("RdhiControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema. ", false);
			}
		}
		,failure: function(result,request){
			window.unmask();
			
			var title = 'ERROR';
			var msgError = 'Se ha producido un error al comprobar la duplicidad de las peticiones. </br>';
			var windError = createWindowInfo(title, msgError , window.id, 'error');
			windError.show();
			
			callWritelogError("RdhiControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema. ", false);
		}, 
	});
}

/**
 * Funcion para comprobar si alguna de las peticiones de la lista de peticiones a confirmar tiene duplicados.
 * @param windowId
 * @param reqNumber
 * @param auxfunc
 * @param tabPanel
 * @param gridDuplicates
 * @param form
 */
function checkRequestListDuplicated(window, auxfunc, selections, index, numRecords, found){
	
	var row = selections[index];
	var reqNumber = row.data.REQUEST_NUMBER;
	var duplicatedFound = found;
	var error = false;
	//Enmascaramos la ventana mientras procesamos
	window.mask('Comprobando duplicidad de las peticiones');
	
	Ext.Ajax.request({
		url : "/FrontDAPI/CheckRequestDuplicate",
		method: 'POST',
		params: {
			req_number: reqNumber
		},success: function(result,request){
			
			var json = doJSON(result.responseText);
			if(json.success)
			{
				var isDuplicated = getParametro(json.parametros, "isDuplicated").valor;
				if(isDuplicated === 'true'){
					duplicatedFound = true;
				}
			}
			else{
				error = true;
				callWritelogError("RdhiControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema. ", false);
			}
		}, failure: function(result,request){
			error = true;
			callWritelogError("RdhiControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema. ", false);
		}, 
		callback: function(){
			if (error == false){
				if(duplicatedFound){
					/*Mostramos una ventana informando al usuario*/
					Ext.Msg.show({
						title:'Atenci&oacute;n',
						message: 'Se han encontrado peticiones de intervenci&oacute;n ya existentes en el sistema con estos datos. &iquest;Desea confirmarlas de todos modos? </br>'+
								' Pulse SI, para confirmar las peticiones. </br>' +
								' Pulse NO, si quiere revisarlas una a una. ',
						buttons: Ext.Msg.YESNO,
						icon: Ext.Msg.WARNING,
						closable: false,
						closeAction: 'destroy',
						draggable: false,
						constrain: true,
						renderTo: window.id,
						floatable: true,
						fn: function(button) {
							if (button === 'yes') {
								window.unmask();
								auxfunc();
							}else{
								window.unmask();
								this.close();
							}
						}
					});
				}
				else{
					index++;
					if (index<numRecords){
						checkRequestListDuplicated(window, auxfunc, selections, index, numRecords, duplicatedFound);
					}else{
						window.unmask();
						auxfunc();
					}
				}
			//Si ha habido algun error en la generacion del archivo, eso significa que ha fallado
			} else if (error == true){
				window.unmask();
				
				var title = 'ERROR';
    			var msgError = 'Se ha producido un error al comprobar la duplicidad de las peticiones. </br>';
    			var windError = createWindowInfo(title, msgError , window.id, 'error');
    			windError.show();
    			callWritelogError("RdhiControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema. ", false);
			}
		}
	});	
}


/**** DUPLICADOS HI1****/
/**
 * Funcion utilizada para comprobar que no haya peticiones duplicadas en el sistema de una peticion.
 */
function checkHi1RequestListDuplicated(window, auxfunc, selections, index, numRecords, found){
	
	var row = selections[index];
	var hi1PkId = row.data.HI1_REQUEST_PK_ID;
	var duplicatedFound = found;
	var error = false;
	//Enmascaramos la ventana mientras procesamos
	window.mask('Comprobando duplicidad de las peticiones de Hi1');
	
	Ext.Ajax.request({
		url : "/FrontDAPI/CheckHi1RequestDuplicate",
		method: 'POST',
		params: {
			hi1_pk_id: hi1PkId
		},success: function(result,request){
			
			var json = doJSON(result.responseText);
			if(json.success)
			{
				var isDuplicated = getParametro(json.parametros, "isDuplicated").valor;
				if(isDuplicated === 'true'){
					duplicatedFound = true;
				}
			}
			else{
				error = true;
				callWritelogError("Hi1ControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema para HI1. ", false);
			}
		}, failure: function(result,request){
			error = true;
			callWritelogError("Hi1ControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema para HI1. ", false);
		}, 
		callback: function(){
			if (error == false){
				if(duplicatedFound){
					/*Mostramos una ventana informando al usuario*/
					createDuplicateInfWindow(getWindowButtonFnc(window, auxfunc));
			
				}
				else{
					index++;
					if (index<numRecords){
						checkRequestListDuplicated(window, auxfunc, selections, index, numRecords, duplicatedFound);
					}else{
						window.unmask();
						auxfunc();
					}
				}
			//Si ha habido algun error en la generacion del archivo, eso significa que ha fallado
			} else if (error == true){
				window.unmask();
				
				var title = 'ERROR';
    			var msgError = 'Se ha producido un error al comprobar la duplicidad de las peticiones HI1. </br>';
    			var windError = createWindowInfo(title, msgError , window.id, 'error');
    			windError.show();
    			callWritelogError("Hi1ControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones en el sistema para HI1. ", false);
			}
		}
	});	
}


////////////////////
/**
 * Funcion utilizada para comprobar que no haya peticiones duplicadas en el sistema de una peticion.
 */
function checkIfHi1RequestExist(window ,Hi1PkId, auxfunc, tabPanel, gridDuplicates, form){

	window.mask('Comprobando duplicidad de la petici&oacute;n');

	Ext.Ajax.request({
		url : "/FrontDAPI/CheckHi1RequestDuplicate",
		method: 'POST',
		params: {
			hi1_pk_id : Hi1PkId
		},success: function(result,request){
			var json = doJSON(result.responseText);

			if(json.success)
			{
				var isDuplicated = getParametro(json.parametros, "isDuplicated").valor;
				if(isDuplicated === 'true'){
					Ext.Msg.show({
						title:'Atenci&oacute;n',
						message: 'Se han encontrado peticiones ya existentes en el sistema con estos datos. &iquest;Desea confirmarla de todos modos? </br>'+
						' Pulse SI, para confirmar la peticion. </br>' +
						' Pulse NO, si quiere revisar las duplicadas. ',
						buttons: Ext.Msg.YESNO,
						icon: Ext.Msg.WARNING,
						closable: false,
						closeAction: 'destroy',
						draggable: false,
						constrain: true,
						renderTo: window.id,
						floatable: true,
						fn: function(button) {
							if (button === 'yes') {
								//
								window.unmask();
								auxfunc();
							}else{
								//Si el grid ya existe, lo eliminamos y lo sustituimos por el nuevo.
								if(gridDuplicates != undefined && gridDuplicates!= null){
									tabPanel.remove(gridDuplicates);
								}
								var grid = getHi1GridDuplicates(Hi1PkId);
								tabPanel.add(grid);
								tabPanel.updateLayout();
								tabPanel.setActiveTab(1);
								//Cargamos el grid de las peticiones duplicadas.
								grid.store.load({ params : {hi1_pk_id: Hi1PkId }});
								
								//Ocultamos el botton confirmar y mostramos el de continuar con la confirmacion.
								form.down('component[itemId="confirmHi1Request_beforeDuplicate"]').setHidden(false);
								form.down('component[itemId="confirmRequestIlc"]').setHidden(true);

								window.unmask();
								this.close();
							}
						}
					});
				}else{
					window.unmask();
					auxfunc();
				}
			}else{
				window.unmask();
				
				var title = 'ERROR';
    			var msgError = 'Se ha producido un error al comprobar la duplicidad de las peticiones. </br>';
    			var windError = createWindowInfo(title, msgError , window.id, 'error');
    			windError.show();
    			callWritelogError("Hi1ControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones hi1 en el sistema. ", false);
			}
		}
		,failure: function(result,request){
			window.unmask();
			
			var title = 'ERROR';
			var msgError = 'Se ha producido un error al comprobar la duplicidad de las peticiones. </br>';
			var windError = createWindowInfo(title, msgError , window.id, 'error');
			windError.show();
			
			callWritelogError("Hi1ControlModule", "-- Se ha producido un error al comprobar duplicidades de peticiones hi1 en el sistema. ", false);
		}, 
	});
}

/*******UTILES************/

function createDuplicateInfWindow(fncParam){
	/*Mostramos una ventana informando al usuario*/
	Ext.Msg.show({
		title:'Atenci&oacute;n',
		message: 'Se han encontrado peticiones de intervenci&oacute;n ya existentes en el sistema con estos datos. &iquest;Desea confirmarlas de todos modos? </br>'+
				' Pulse SI, para confirmar las peticiones. </br>' +
				' Pulse NO, si quiere revisarlas una a una. ',
		buttons: Ext.Msg.YESNO,
		icon: Ext.Msg.WARNING,
		closable: false,
		closeAction: 'destroy',
		draggable: false,
		constrain: true,
		renderTo: window.id,
		floatable: true,
		fn: fncParam
	});
}