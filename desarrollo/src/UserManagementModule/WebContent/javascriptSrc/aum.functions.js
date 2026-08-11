/* Clase para definicion de funciones "utiles",
 * utilizadas en todo el espacio de trabajo del
 * proyecto RDHI */
aum.Message = function(){
    var msgCt;

    function createBox(t, s){
        //return ['<div class="msg">',
        //        '<div class="x-box-tl"><div class="x-box-tr"><div class="x-box-tc"></div></div></div>',
        //        '<div class="x-box-ml"><div class="x-box-mr"><div class="x-box-mc"><h3>', t, '</h3>', s, '</div></div></div>',
        //        '<div class="x-box-bl"><div class="x-box-br"><div class="x-box-bc"></div></div></div>',
        //        '</div>'].join('');
       return '<div style="display: inline-block;" class="msg" style=><h3>' + t + '</h3><p>' + s + '</p></div>';
    }
    return {
        slideInfo : function(title, format){
            if(!msgCt){
                msgCt = Ext.DomHelper.insertFirst(document.body, {id:'msg-div'}, true);
            }
            var s = Ext.String.format.apply(String, Array.prototype.slice.call(arguments, 1));
            var m = Ext.DomHelper.append(msgCt, createBox(title, s), true);
            m.hide();
            m.slideIn('t').ghost("t", { delay: 1000, remove: true});
        },
	    slideInfoLong : function(title, format, time){
	            if(!msgCt){
	                msgCt = Ext.DomHelper.insertFirst(document.body, {id:'msg-div'}, true);
	            }
	            var s = Ext.String.format.apply(String, Array.prototype.slice.call(arguments, 1));
	            var m = Ext.DomHelper.append(msgCt, createBox(title, s), true);
	            m.hide();
	            m.slideIn('t').ghost("t", { delay: time, remove: true});
	        }
    };
}();


function doJSON(stringData) {
	try
	{
		var jsonData='';
		//si en la respuesta no va el contenido de index.jsp
		//NOTA: Cuando la sesion ha expirado, stringData lleva el codigo contenido en index.jsp
		if(stringData.match('<script type="text/javascript" src="js/ext-all.js"></script>') == null)
		{
			stringData = stringData.split('\r').join('\\r');
			stringData = stringData.split('\n').join('\\n');
			jsonData = Ext.JSON.decode(stringData);
		}
		return jsonData;
	}
	catch (err) {
		//Variables de la excepcion serian, err.message, err.description
		aum.Message.slideInfo('<font color="red">ERROR </font>','<font color="red">Se ha producido un error en el proceso. Por favor, p&oacute;ngase en contacto con el equipo de soporte.</font>');
	}
}

//Metodo para cargar el arbol de peticiones
function loadAvailablesRequestsTree(rootNode, selectedUserName, treeMainPanelId, filterValue, servletUrl){	
	Ext.getCmp(treeMainPanelId).up('panel').mask('Cargando datos...');
	
	Ext.Ajax.request({
		 url: servletUrl,
		 method: 'POST',
		 params:{
			level:0,
			nodeId:'0',
			selectedUserName: selectedUserName,
			filterParam: filterValue
		 },
		 success: function(response)
		 {
			//Eliminamos los nodos que ya estuvieran
			 rootNode.removeAll();
			 //anadimos los hijos al nodo root
			 var jsobj = JSON.parse(response.responseText);
			 rootNode.appendChild(jsobj);
		 },
		 failure: function(result,request)
		 {			
			 var title = 'ERROR';
			 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones';
			 var windError = createWinInfo(title, msgError , treeMainPanelId, aum.globalVariables.ERROR);
			 windError.show();
			 
			 Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadRequests',
			    method: 'POST'
			 });  
			 return;
		 },
		 callback: function(){
			 Ext.getCmp(treeMainPanelId).up('panel').unmask();
		 }
	 });
}

function loadAssignedRequestsTree(rootNode, selectedUserName, treeMainPanelId, filterValue, servletUrl){
	Ext.getCmp(treeMainPanelId).up('panel').mask('Cargando datos...');
	Ext.Ajax.request({
		 url: servletUrl,
		 method: 'POST',
		 params:{
			level:0,
			nodeId:'0',
			selectedUserName: selectedUserName,
			filterParam: filterValue
		 },
		 success: function(response)
		 {
			 //Eliminamos los nodos que ya estuvieran
			 rootNode.removeAll();
			 //anadimos los hijos al nodo root
			 var jsobj = JSON.parse(response.responseText);
			 rootNode.appendChild(jsobj);
		 },
		 failure: function(result,request)
		 {			 
			 var title = 'ERROR';
			 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones';
			 var windError = createWinInfo(title, msgError , treeMainPanelId, aum.globalVariables.ERROR);
			 windError.show();
			 	
			 Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadRequests',
			    method: 'POST'
			 });
			 return;
		 },
		 callback: function(){
			 Ext.getCmp(treeMainPanelId).up('panel').unmask();
		 }
	 });
}

function loadAssignedRequestsWithPermissionsTree(rootNode, selectedUserName, treeMainPanelId, filterValue){
	Ext.getCmp(treeMainPanelId).up('panel').mask('Cargando datos...');
	Ext.Ajax.request({
		 url: 'LoadAssignedRequestsWithPermissions',
		 method: 'POST',
		 params:{
			level:0,
			nodeId:'0',
			selectedUserName: selectedUserName,
			filterParam: filterValue
		 },
		 success: function(response)
		 {
			 //Eliminamos los nodos que ya estuvieran
			 rootNode.removeAll();
			 //anadimos los hijos al nodo root
			 var jsobj = JSON.parse(response.responseText);
			 rootNode.appendChild(jsobj);
		 },
		 failure: function(result,request)
		 {			 
			 var title = 'ERROR';
			 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones';
			 var windError = createWinInfo(title, msgError , treeMainPanelId, aum.globalVariables.ERROR);
			 windError.show();
			 	
			 Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet LoadRequests',
			    method: 'POST'
			 });
			 return;
		 },
		 callback: function(){
			 Ext.getCmp(treeMainPanelId).up('panel').unmask();
		 }
	 });
}

function deleteRequestsPermissions(elementList, elementListWithPerm, selUserName, treeMainPanelId){
	ventanaAsignacionPermisos = Ext.MessageBox.wait('Asignando permisos, por favor espere...');
	//Contador de la fila actual
	var contIndex = 0;
	var numRecords = elementList.length;
	
	/*Variable que usaremos para identificar si se ha producido un error y en que registro del store*/
	var failIndex = null;
	
	if (numRecords > 0){
		iterateRequests(contIndex, numRecords, elementList, selUserName, failIndex, 'DeleteRequestsPermissions', treeMainPanelId, 0);
	}
	
	numRecords = elementListWithPerm.length;
	if (numRecords > 0){
		/*Variable que usaremos para identificar si se ha producido un error y en que registro del store*/
		failIndex = null;
		iterateRequests(contIndex, numRecords, elementListWithPerm, selUserName, failIndex, 'DeleteRequestsPermissions', treeMainPanelId, 1);
	}
}

function addRequestsPermissions(elementList, elementListWithPerm, selUserName, treeMainPanelId){
	ventanaAsignacionPermisos = Ext.MessageBox.wait('Asignando permisos, por favor espere...');
	//Contador de la fila actual
	var contIndex = 0;
	var numRecords = elementList.length;
	
	/*Variable que usaremos para identificar si se ha producido un error y en que registro del store*/
	var failIndex = null;
	
	if (numRecords > 0){
		iterateRequests(contIndex, numRecords, elementList, selUserName, failIndex, 'AddRequestsPermissions', treeMainPanelId, 0);
	}
	
	numRecords = elementListWithPerm.length;
	if (numRecords > 0){
		/*Variable que usaremos para identificar si se ha producido un error y en que registro del store*/
		failIndex = null;
		iterateRequests(contIndex, numRecords, elementListWithPerm, selUserName, failIndex, 'AddRequestsPermissions', treeMainPanelId, 1);
	}
}

function iterateRequests(contIndex, numRecords, requestList, selUserName, failIndex, urlServlet, treeMainPanelId, isExtraPerm){
	
	Ext.getCmp(treeMainPanelId).up('panel').mask('Cargando datos...');
	var elementName = requestList[contIndex].data.text;
	Ext.Ajax.request({
		url : urlServlet,
		method: 'POST',
		params: 
		{ 
			elementId: requestList[contIndex].data.nodeId,
			selectedUserName: selUserName,
			nodeLevel: requestList[contIndex].data.Level,
			extraPerm: isExtraPerm
		},
		success: function (result,request){     			
			var json = doJSON(result.responseText);
			if(json.success)
			{
				/*Auditamos las acciones de los permisos*/
//				Ext.Ajax.request({
//					 url : '/DpControlModule/GetServerTime',
//					 method: 'POST',
//					 success: function (result,request){
//						 var json = doJSON(result.responseText);
//						 if (json.success){
							/*Como los permisos se dan de forma transparente al usuario, solo tendremos en primer momento las acciones dar permisos 
							 * para peticion CD y eliminar permisos de peticion CD*/
							if(urlServlet === 'AddRequestsPermissions'){
								AuditUserMgr(38, aum.globalVariables.codUser, selUserName, elementName, aum.globalVariables.codGrupo);
							}else if (urlServlet === 'DeleteRequestsPermissions'){
								AuditUserMgr(42, aum.globalVariables.codUser, selUserName, elementName, aum.globalVariables.codGrupo);
							}
//						 }
//					 }
//				});
				
				
				Ext.Ajax.request({
					url : 'WriteLog?error_info=info&mensaje=Los permisos se han modificado correctamente',
					method: 'POST',
				});	
			}
			else{
				ventanaAsignacionPermisos.close();
				Ext.Ajax.request({
					url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet '+urlServlet+'&audit=false',
					method: 'POST',
					async: false
				});

				failIndex = contIndex;
			}
		},
		failure: function(form, action) {
			ventanaAsignacionPermisos.close();			
			var title = 'ERROR';
	 		var msgError = 'Se ha producido un error al modificar permisos';
			var windError = createWinInfo(title, msgError , treeMainPanelId, aum.globalVariables.ERROR);
		 	windError.show();

			Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al Servlet '+urlServlet+'&audit=false',
				method: 'POST',
				async: false
			});

			failIndex = contIndex;
			return;	  
		},
		callback: function (result,request){
			contIndex++;
			if(contIndex<numRecords){
				iterateRequests(contIndex, numRecords, requestList, selUserName, failIndex, urlServlet, treeMainPanelId, isExtraPerm);
			}else{
				ventanaAsignacionPermisos.close();
				if(failIndex!=null){
					Ext.create('aum.errorMessage').show('Asignaci&oacute;n fallida', 'Se ha producido un error al modificar los permisos');
					var title = 'ERROR';
			 		var msgError = 'Se ha producido un error al modificar permisos';
					var windError = createWinInfo(title, msgError , treeMainPanelId, aum.globalVariables.ERROR);
				 	windError.show();
				}else{
				    Ext.getCmp(treeMainPanelId).up('panel').unmask();
					var title = 'INFO';
			 		var msgInfo = 'Se han modificado los permisos correctamente.';
					var windInfo = createWindowInfoAUM(title, msgInfo , treeMainPanelId, aum.globalVariables.INFO);
				 	windInfo.show();
				}
			}
		}
	});
}

function loadTreeRequest(operationTree, executeServlet, selectUserName, field, treeMainPanelId){
	Ext.getCmp(treeMainPanelId).up('panel').mask('Cargando datos...');
	Ext.Ajax.request({
		 //anadimos selecteduserId = 0 por defecto porque nunca seleccionaremos un usuario desde aqui
		 url: executeServlet,
		 method: 'POST',
		 params:{
			level:aum.globalVariables.levelRoot,
			nodeId:'0',
			selectedUserName: selectUserName,
			filterParam: field.getValue()
		 },
		 success: function(response)
		 {
			 operationTree.getRootNode().removeAll();
			 //anadimos los hijos al nodo root
			 var jsobj = JSON.parse(response.responseText);
			 operationTree.getRootNode().appendChild(jsobj);				
		 },
		 failure: function(result,request)
		 {		    				 
			 var title = 'ERROR';
			 var msgError = 'No se ha podido cargar la informaci&oacute;n de las peticiones disponibles';
			 var windError = createWinInfo(title, msgError ,  treeMainPanelId, aum.globalVariables.ERROR);
			 windError.show();
			 
			 Ext.Ajax.request({
				url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet '+executeServlet,
			    method: 'POST'
			 });  
			 return;
		 },
		 callback: function(){
			 Ext.getCmp(treeMainPanelId).up('panel').unmask();
		 }
	 });	
}
