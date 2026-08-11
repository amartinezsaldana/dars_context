/*
 * Funciones en común, que pueden ser llamadas desde varios sitios...
 *
 */

//Ext.ns('rdhi');
	
	

// Funcion para renderizar combos
Ext.util.Format.comboRenderer = function(combo){
	return function(value){
    	var record = combo.findRecord(combo.valueField, value);
   		return record ? record.get(combo.displayField) : combo.valueNotFoundText;
	}
}

//Función utilizada para comprobar si hay usuario conectado a la sesión
rdhi.addTab = function (id,title,url,type,closable,icon,uniqueTargetId){
	Ext.Ajax.request({
			url : "RecordarUsuario" ,
			method: 'POST',
			success: function(result, request){
				var json = doJSON(result.responseText);
				if(typeof json != 'undefined' && json != null && json != '' && json.success)
				{
					rdhi.addTabPostComprobacion(id,title,url,type,closable,icon,uniqueTargetId);
				}
				else
				{
					showSessionExpiredWindow();
				}
			},
			failure: function (result,request){
				procesarRespuestaAjax(result);
				showSessionExpiredWindow();
			}
	});
}

//Crea un nuevo tab en el tabpanel central

//TODO rehacer esta función para proyecto RDHI y adecuarla a extJS 4

rdhi.addTabPostComprobacion = function (id,title,url,type,closable,icon,uniqueTargetId)
{
	if (closable == null)
		closable = true;

	var open = !rdhi.tabpanel.getItem(id);

	if ( open == false && id.substring(0,4) == "Item"){
		rdhi.tabpanel.remove(id);
		open = true;
	}
	if (open)
	{
		switch (type)
		{
			case 'iframe':
				//Creamos un nuevo iframe y cargamos dentro la url
				//url=obtenerUrl(url,title);
				var newPanel = new Ext.Panel({
			        id : id,
			        title: title,
			        loadScripts: true,
			        autoScroll: true,
			        closable: closable,
			        iconCls:icon,
			        layout:'fit',
			        items: [ new Ext.ux.IFrameComponent({ id: id, url: url, name: id}) ]
		      	});
		     	rdhi.tabpanel.add(newPanel);
		      	rdhi.tabpanel.setActiveTab(newPanel);
			break;
			case 'load':
				//Cargamos la pestaña por ajax
				url=obtenerUrl(url,title);
            	var newPanel = new Ext.Panel({
			        id : id,
					layout: 'fit',
			        title: title,
			        loadScripts: true,
			        closable: closable,
			        border:false,
			        iconCls:icon,
			        uniqueTargetId:uniqueTargetId,
			        autoLoad: {
						url: url,
						border:false,
						scripts: true,
						scope: this
					},
					listeners:{
						beforeclose : function (p){
							
							var re = /^sesiones*/; /*Inicio comun de los ids de los tabs de sesion de IVS*/
							var patron = /^intercepJournal*/; /*Inicio comun de los ids de los tabs de sesion de MITO*/
							var hi1IdPattern = /^hi1data_*/; /* Inicio común de los ids de los tabs de HI1 */
							var hi1ExtensionIdPattern = /^hi1ExtensionTab_*/ /* Inicio común de los ids de los tabs de prórrogas HI1 */
							var hi1CessationIdPattern = /^hi1CessationTab_*/ /* Inicio común de los ids de los tabs de ceses HI1 */

							if(re.test(p.id) || patron.test(p.id)){ //Si se quiere cerrar un tab de objetivo (el que muestra sesiones e items) o calls

								var utid = p.uniqueTargetId;

								for (var i=0; i<rdhi.tabpanel.items.length; i++){

									var tab = rdhi.tabpanel.items.items[i];

									if (tab.id == 'Item'){

										var utid2 = tab.uniqueTargetId;

										if(utid == utid2){
											rdhi.Message.slideInfo('<font color=red>Atenci&oacute;n</font>', '<font color=red>No se puede cerrar la pesta&ntilde;a de objetivo mientras est&eacute; visualizando un item del mismo.</font>');
											return false;
										}
									}
								}
								
								/* Destruimos la ventana de Info de Contacto */
								if(Ext.getCmp('ventanaAddressBookContacts_journal'))
								{
									Ext.getCmp('ventanaAddressBookContacts_journal').close();
								}
								
								/* Destruimos la ventana de Info de Contacto */
								if(Ext.getCmp('ventanaAddressBookContacts_sessions'))
								{
									Ext.getCmp('ventanaAddressBookContacts_sessions').close();
								}
								
								
							}
							else if(p.id == 'Item'){ //Si se quiere cerrar el tab de un item(Se deselecciona el grid de items).

								var utid = p.uniqueTargetId;

								for (var i=0; i<rdhi.tabpanel.items.length; i++){

									var tab = rdhi.tabpanel.items.items[i];

									if(tab.uniqueTargetId == utid)
									{ //Se ha encontrado el tab de las sesiones del item que se cierra

										itemTransc = null;
										var gridItemsIvs = Ext.getCmp('gridItemsIvs'+utid);
										var gridCallsMito = Ext.getCmp('gridIntercepJournal'+utid);

										if (typeof gridItemsIvs !== 'undefined')
											gridItemsIvs.getSelectionModel().clearSelections();

										if (typeof gridCallsMito !== 'undefined')
											gridCallsMito.getSelectionModel().clearSelections();
									}
								}
							}
							else if(hi1IdPattern.test(p.id)){
								/* Destruimos la ventana de liids sin contenido, porque nos da problemas => #Ticket 0001158 */
								
								//Recuperamos el id del hi1, que es del tipo "hi1data_false_hi1Id"
								var idHi1 = id.split('_')[2];
								if(Ext.getCmp('windowTargetHiInfo_3_false_'+idHi1))
								{
									Ext.getCmp('windowTargetHiInfo_3_false_'+idHi1).close();
								}
								
								/* Destruimos también la ventana de asignación a nuevos liids */
								if(Ext.getCmp('windowAsignar_3_false_'+idHi1))
								{
									Ext.getCmp('windowAsignar_3_false_'+idHi1).close();
								}
								
								/* Destruimos también la ventana de rechazos de solicitudes de altas de Hi1 */
								if(Ext.getCmp('windowRejectedHi1Reason_3_false_'+idHi1))
								{
									Ext.getCmp('windowRejectedHi1Reason_3_false_'+idHi1).close();
								}
							}
							else if(hi1ExtensionIdPattern.test(p.id)){
								/* Destruimos la ventana de rechazos de solicitudes de prórrogas */
								
								//Recuperamos el id del hi1, que es del tipo "hi1Extension_false_hi1Id"
								var idHi1 = id.split('_')[2];
								if(Ext.getCmp('windowRejectedHi1Reason_PR_3_false_'+idHi1))
								{
									Ext.getCmp('windowRejectedHi1Reason_PR_3_false_'+idHi1).close();
								}
							}
							else if(hi1CessationIdPattern.test(p.id)){
								/* Destruimos la ventana de rechazos de solicitudes de ceses */
								
								//Recuperamos el id del hi1, que es del tipo "hi1Cessation_false_hi1Id"
								var idHi1 = id.split('_')[2];
								if(Ext.getCmp('windowRejectedHi1Reason_CS_3_false_'+idHi1))
								{
									Ext.getCmp('windowRejectedHi1Reason_CS_3_false_'+idHi1).close();
								}
							}
							else if(p.id == 'addressBookEntries'){
								/* Destruimos la ventana de Nuevo Contacto */
								if(Ext.getCmp('ventanaAddressBookContacts'))
								{
									Ext.getCmp('ventanaAddressBookContacts').close();
								}
							}
							else{
								return;
							}
						}
					}

		      	});
		     	rdhi.tabpanel.add(newPanel);
		     	rdhi.tabpanel.setActiveTab(newPanel);
			break;
			default:
				alert("Tipo de tab no definido");
			break;
		}
	}
	else {
		//Si ya tenemos la pestaÃ±a creada la seleccionaremos
		rdhi.tabpanel.setActiveTab(id);
	}
}


//Función utilizada para procesar los mensajes de retorno a llamadas AJAX.
function procesarRespuestaAjax(result) {
	try
	{
		var json = doJSON(result.responseText);
		
		//si en la respuesta no va el contenido de index.jsp
		//NOTA: Cuando la sesión ha expirado, 'result.responseText' lleva el código contenido en index.jsp
		if(json.success && result.responseText.match('<script type="text/javascript" src="js/ext-all.js"></script>') == null)
		{
			var param = getParametro(json.parametros, "msg");
			if(json.success)
				rdhi.Message.slideInfo('Mensaje ',Text2Html(param.valor));

			var validar = getParametro(json.parametros, "validar");
			if(validar!=null){
				rdhi.Message.slideInfo('Mensaje ',Text2Html(param.valor));
				showSessionExpiredWindow();
			}
		}
		else if(result.responseText.match('<script type="text/javascript" src="js/ext-all.js"></script>') == null)
		{
			var param = getParametro(json.parametros, "msg");
			rdhi.Message.slideInfo('Mensaje ',Text2Html(param.valor));
		}
		else
		{
			// La sesión ha expirado
			showSessionExpiredWindow();
		}

		return json;
	}
	catch(Exception)
	{
		rdhi.Message.slideInfo("<font color=red>Error</font>", "<font color=red>Problemas al procesar la respuesta AJAX. Perdone las molestias</font>");
	}
}
	
//Función utilizada para procesar los mensajes de retorno a llamadas a Formularios..
function procesarRespuestaLiidForm(result) {
	try
	{
		var json = doJSON(result.responseText);
		
		if(typeof json != 'undefined' && json != '' && json.success)
		{
			var param = getParametro(json.parametros, "msg");

			if(param != null){
				if(json.success)
					rdhi.Message.slideInfo('Mensaje ',Text2Html(param.valor));
				else
					rdhi.Message.slideInfo('<font color=red>ERROR</font> ','<font color=red>'+Text2Html(param.valor)+'</font>');
			}

			var validar = getParametro(json.parametros, "validar");
			if(validar!=null){
				rdhi.Message.slideInfo('Mensaje ',Text2Html(param.valor));
				showSessionExpiredWindow();
			}
		}
		else
		{
			if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
			{
				// La sesión ha expirado
				showSessionExpiredWindow();
			}
		}

		return json;
	}
	catch(Exception)
	{
		Ext.MessageBox.alert('Error', 'Problemas durante el proceso. Perdone las molestias');
	}
}

//Función utilizada para procesar los mensajes de retorno a llamadas a Formularios..
function procesarRespuestaForm(action) {
	try
	{
		var json = action.result;
		
		if(json.success)
		{
			var param = getParametro(json.parametros, "msg");

			if(param != null){
				if(json.success)
					rdhi.Message.slideInfo('Mensaje ',Text2Html(param.valor));
				else
					rdhi.Message.slideInfo('<font color=red>ERROR</font> ','<font color=red>'+Text2Html(param.valor)+'</font>');
			}

			var validar = getParametro(json.parametros, "validar");
			if(validar!=null){
				rdhi.Message.slideInfo('Mensaje ',Text2Html(param.valor));
				showSessionExpiredWindow();
			}
		}

		return json;
	}
	catch(Exception)
	{
		Ext.MessageBox.alert('Error', 'Problemas durante el proceso. Perdone las molestias');
	}
}

function comprobarSeleccionado(grid){
	if(!grid.getSelectionModel().hasSelection()){
		rdhi.Message.slideInfo('Aviso', 'No hay registro seleccionado.');
    	return false;
    }
    return true;
}

//Método utilizado para obtener el registro seleccionado de un grid
function getRegSelected(grid){
	var selected = grid.getSelectionModel().getSelected();
    //if(selected.length==0)
    	//return null;
    //return selected[0];
    return selected;
}

function getRegSelectedEditGrid(grid){
	var selected = grid.getSelectionModel().getSelectedCell();
	var reg = null;
	if(selected!=null)
		reg = grid.getStore().getAt(selected[0]);
	return reg;
}

//Función utilizada para formar una url con parámetros
function obtenerUrl(url,title)
{
	if(url.indexOf('?')!=-1)
	{
		url = url+'&title='+title;
	}
	else
	{
		url = url+'?title='+title;
	}
	return url;
}

//Función que muestra un mensaje al usuario
function mostrarMensajeAlUsuario(title, msg, icon)
{
	Ext.Msg.show({
	   title:title,
	   buttons: Ext.Msg.OK,
	   msg: msg,
	   icon: icon
	});
}

/* Encode an object into a queryString */  
function serialize (obj) {
	  var str = [];
	  for(var p in obj)
	     str.push(encodeURIComponent(p) + "=" + encodeURIComponent(obj[p]));
	  return str.join("&");
}
	
//Permite establecer un breakpoint para depurar el codigo de los jsp al salir de aqui
function debugBreakpoint(){
	var debug = true;
}
	
//Funcion para traducir los estados de las peticiones masivas.
function statusToQtip(value){
	var statusQtip = 'Estado';
	
	switch(value){
	case rdhi.globalVariables.multiRequestStatusPending:
		statusQtip = 'Petici&oacute;n pendiente de generar';
		break;
	case rdhi.globalVariables.multiRequestStatusFail:
		statusQtip = 'Petici&oacute;n fallida';
		break;
	case rdhi.globalVariables.multiRequestStatusEditable:
		statusQtip = 'Petici&oacute;n editable';
		break;
	case rdhi.globalVariables.multiRequestStatusSent:
		statusQtip = 'Petici&oacute;n generada correctamente';
		break;
	}
			
	return statusQtip;
}

//Funciones para convertir los valores de los combos en la generacion masiva.
var comboBoxRenderer = function(combo) {
	  return function(value) {
	    var index = combo.store.find(combo.valueField, value);
	    var record = combo.store.getAt(index);
	    return (record === null ? '' : record.get(combo.displayField) );
	  };
	};
	
/*Funcion utilizada para recargar el grid cuya id pasamos como parametro*/
function reloadGridByCompId(gridId){

	Ext.getCmp(gridId).store.load();
}	
	
/*funcion con la que controlaremos que columnas y acciones son visibles/ejecutables para el usuario logeado en la aplicación*/	
//function checkActionPermission(userRole, actionCode, button){
//	Ext.Ajax.request({
//		url : "CheckUserRolePermission" ,
//		method: 'POST',
//		params: {
//	        USER_ROLE: userRole,
//	        ACTION_CODE: actionCode,
//	        /*Es necesario pasar como parametro ajax el boton para poder usarlo dentro del mismo*/
//	        button: button
//	    },
//		success: function(response){
//			var json = doJSON(response.responseText);
//			
//			if(!json.success)
//			{
//				/**Si el usuario no tiene permisos ocultaremos el boton*/
//				button.setHidden(true);
//			}
//		},
//		failure: function (response){
//			Ext.Ajax.request({
//				url : 'WriteLog?error_info=error&mensaje=ERROR en la gestion de botones por permisos de usuario&audit=false',
//				method: 'POST'
//			});  
//		}
//
//	});
//}

/*funcion para actualizar el estado de las peticiones del grid cuando son vistas por un administrador*/
function actualizarRdhiStatus(requestNumber, rdhiState){
	
		Ext.Ajax.request({
			url : "UpdateRequestRdhiState" ,
			method: 'POST',
			params: {
				request_number: requestNumber,
				rdhi_state: rdhiState
		    },
			success: function(response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=INFO estado actualizado',
					method: 'POST'
				}); 
			},
			failure: function (response){
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la petici&oacute;n&audit=false',
					method: 'POST'
				});  
			}

		});	
}