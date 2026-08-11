<%@ page import="utilities.Utiles,java.lang.reflect.Field,managers.UserSessionMgr, utilities.constants.ADConstants, managers.UsersControlMgr"%>
<%@ page import="managers.UsersHiMgr"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
/*Iniciamos los datos del usuario conectado*/
UserSessionMgr.initUserSession(request);
%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>  <!-- así indicamos el doctype = html5 -->
<html>
<head>
<!-- <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1"> -->
<title>HI</title>
<meta http-equiv='cache-control' content='no-cache'>
<meta http-equiv='expires' content='0'>
<meta http-equiv='pragma' content='no-cache'>
<meta http-equiv="X-UA-Compatible" content="IE=8" />
<!-- <meta http-equiv="X-UA-Compatible" content="IE=edge"> -->
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">

<c:set var="frontDAPIUrl">
	<%=Utiles.readConfig("FrontDAPIUrl", "DwmsConfig")%>
</c:set>
<c:import var="data" url="${frontDAPIUrl}"  charEncoding="UTF-8"/>
<c:out value="${data}" escapeXml="false"/>

<script type="text/javascript">
//Se indica que el proyecto es Conservacion de Datos. 
front.globalVariables.ModuleId = front.auditVariables.SGI_MODULE;
front.globalVariables.codGrupo = '<%=UserSessionMgr.getCodGrupo(request)%>';
front.globalVariables.connectedUserName = '<%=UserSessionMgr.getUserName(request)%>';
front.globalVariables.userRoleName = '<%=UserSessionMgr.getUserRoleName(request)%>';
front.globalVariables.userName = '<%=UserSessionMgr.getUserName(request)%>';

front.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
front.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';

//console.log("codigo de nodo en SGI: "+front.globalVariables.adHierarchyNodeCode);
//console.log("id nodo del AD en SGI: "+front.globalVariables.adHierarchyNodeId);
</script>
<%-- <link rel="stylesheet" type="text/css" href="/SGIControlModule/css/sgi.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />

<script type="text/javascript" src="javascriptSrc/constants/sgi.constants.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/functions/sgi.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/model/sgi.models.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/stores/sgi.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/window/sgi.window.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/grid/sgi.grid.filters.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/grid/sgi.grid.columns.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/grid/sgi.grid.inc.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/functions/sgi.grid.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
 --%>
 
<!-- Codigo a ejecutar cuando toda la carga de recursos ha sido satisfactoria -->
<script type="text/javascript">

Ext.onReady(function(){
	
	// Init the singleton.  Any tag-based quick tips will start working.
	Ext.tip.QuickTipManager.init();
	
	//Ext.Ajax.timeout = 90000;
	Ext.Ajax.setTimeout('<%=Utiles.readConfig("AjaxTimeout", "DwmsConfig")%>');
	Ext.override(Ext.data.proxy.Ajax, { timeout: '<%=Utiles.readConfig("AjaxTimeout", "DwmsConfig")%>' });
	
	/* CONSTANTES */
	/* Así conseguimos Anchura y Altura, independientemente del explorador que utilicemos */
	WINDOW_HEIGHT = window.innerHeight || document.documentElement.clientHeight || document.body.clientHeight;
	WINDOW_WIDTH = window.innerWidth || document.documentElement.clientWidth || document.body.clientWidth;
	
	TABPANEL_TITLE_BAR_HEIGHT = 23; //altura de la barra de titulo de una pestaña
	
	//Definimos el espacio de trabajo sgi
	Ext.ns('sgi');
	Ext.ns('sgi.incStatus');
	Ext.ns('sgi.variables.audit');
	Ext.ns('sgi.variables.formMode');
	
	//Para poder usar las variables globales definidas en sgi.globalVariables
	Ext.ns('sgi.globalVariables');
	
	//Se añade la varaible global para el id de usuario
	sgi.globalVariables.sgiUserTypeName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	front.globalVariables.userRoleName = sgi.globalVariables.sgiUserTypeName;
	//Organizacion donde ha sido desplegada la aplicacion.
	sgi.globalVariables.organization = '<%=Utiles.readConfig("organization", "DwmsConfig")%>';
	 
	//Variables globales para las acciones de auditoria del sgi
	sgi.variables.audit.Create = 49;
	sgi.variables.audit.Edit = 50;
	sgi.variables.audit.Confirm = 51;
	sgi.variables.audit.Reject = 52;
	sgi.variables.audit.Close = 53;
	
	//Variables de altura y anchura
	sgi.globalVariables.windowsWidth = WINDOW_WIDTH;
	sgi.globalVariables.windowsHeight = WINDOW_HEIGHT;
	
	//Estados de las incidencias (sgi_STATES).
	/*sgi.incStatus.Editing=1;
	sgi.incStatus.Open=2;
	sgi.incStatus.Checked=3;
	sgi.incStatus.Progress=4;
	sgi.incStatus.Rejected=5;
	sgi.incStatus.Closed=6;*/
	
	/*Estados del formulario de peticiones*/
	//Prueba ventana incidencia
	//sgi.variables.formMode.Creation='create';
	//sgi.variables.formMode.Edit='edit';
	//sgi.variables.formMode.View='view'; 
	
	/*Variables con el valor del tipo de ventana de informacion disponible*/
	sgi.globalVariables.INFO='info';
	sgi.globalVariables.WARNING='warning';
	sgi.globalVariables.ERROR='error';
	sgi.globalVariables.QUESTION='question';
	
	/*************************************/
	sgi.globalVariables.formOrGrid = '_';
	
	/*Cargamos las acciones del directorio activo.*/
	ad.actionVariables.ADActionVerMenuCrearIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR, request)%>;
	ad.actionVariables.ADActionCrearIncidenciaCDSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR_CD, request)%>;
	ad.actionVariables.ADActionCrearIncidenciaILCSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR_ILC, request)%>;
	ad.actionVariables.ADActionEditIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_EDITAR, request)%>;
	ad.actionVariables.ADActionRechazarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_RECHAZAR, request)%>;
	ad.actionVariables.ADActionTramitarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_TRAMITAR, request)%>;
	ad.actionVariables.ADActionCerrarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CERRAR, request)%>;
	ad.actionVariables.ADActionVerTodasIncSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_TODAS, request)%>;
	ad.actionVariables.ADActionVerIncAbiertasSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_ABIERTAS, request)%>;
	ad.actionVariables.ADActionVerIncTramiteSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_TRAMITADAS, request)%>;
	ad.actionVariables.ADActionVerIncRechazadasSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_RECHAZADAS, request)%>;
	ad.actionVariables.ADActionVerIncCerradasSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_CERRADAS, request)%>;
	
	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	sgi.globalVariables.SgiCreateForm='sgiCreateForm';
	sgi.globalVariables.SgiGridAll='sgiGridAll';
	sgi.globalVariables.SgiGridOpen='sgiGridOpen';
	sgi.globalVariables.SgiGridConfirm='sgiGridConfirm';
	sgi.globalVariables.SgiGridReject='sgiGridReject';
	sgi.globalVariables.SgiGridClose='sgiGridClose';
	
	/******************************************************************************************/
		
	sgiViewport = Ext.create('Ext.container.Viewport', {
		id:'sgiViewport',
        layout:'card',
        autoScroll: false,
		items: []
    });
	
	//Creamos un listener para que escuche eventos
	// Create IE + others compatible event handler
    eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
    eventer = window[eventMethod];
    messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
    
    listenerSGI = function(ev) {
    	var res= JSON.parse(ev.data);
    	//Variable par almacenar la funciona a ejecutar para la creacion del componente.
		var component = "";
    	if(res.action){
    		sgi.globalVariables.formOrGrid ='_'+res.msg;
    		//front.globalVariables.formOrGrid = '_'+res.msg;
				switch (res.msg) {
					case sgi.globalVariables.SgiCreateForm:
						component = sgi.getForm();
						currentId = getFormId();
						break;
					case sgi.globalVariables.SgiGridAll:
						component = sgi.getGrid(sgi.getGridColumns(), "" , false, sgi.incTypes.inc_default);
						currentId = sgi.getGridId(sgi.globalVariables.SgiGridAll);
						break;
					case sgi.globalVariables.SgiGridOpen:
						component = sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterOpen , true, sgi.incTypes.inc_default);
						currentId = sgi.getGridId(sgi.globalVariables.SgiGridOpen);
						break;
					case sgi.globalVariables.SgiGridConfirm:
						component = sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterConfirm , true, sgi.incTypes.inc_default);
						currentId = sgi.getGridId(sgi.globalVariables.SgiGridConfirm);
						break;
					case sgi.globalVariables.SgiGridReject:
						component = sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterReject , true, sgi.incTypes.inc_default);
						currentId = sgi.getGridId(sgi.globalVariables.SgiGridReject);
						break;
					case sgi.globalVariables.SgiGridClose:
						component = sgi.getGrid(sgi.getGridColumns(), sgi.gridConfig_FilterClose , true, sgi.incTypes.inc_default);
						currentId = sgi.getGridId(sgi.globalVariables.SgiGridClose);
						break;
					default:
						//component = sgiMainForm;
						//currentId = getMainFormId();
						break;
					}
				
				currentId = 'panel_'+currentId;
				
				if(res.action == front.globalVariables.iDpCardActionOpen){
					if (!sgiViewport.getComponent(currentId)) {
						var componentToAdd = component;
						sgiViewport.add({
							id: currentId,
							layout:'fit',
							attributes:{
								originalMsg: sgi.globalVariables.formOrGrid
							},
							items:[
								componentToAdd
							]});
						
					}
					if(sgiViewport.getLayout().getActiveItem().id != currentId){
						sgiViewport.getLayout().setActiveItem(currentId);
					}
	
				}else if(res.action == front.globalVariables.iDpCardActionClose){
					sgiViewport.items.each(function(vpItem, index, totalCount){
						if(vpItem.id != currentId){
							sgiViewport.getLayout().setActiveItem(vpItem.id);
							sgi.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
							front.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
						}
					});
					sgiViewport.remove(currentId,true);
					
				}else if(res.action == front.globalVariables.iDpCardActionRefresh){
					sgi.checkSession();
   				}
    		}

		};

		
	eventer(messageEvent, listenerSGI, false);

	var url = (window.location != window.parent.location) ? document.referrer
			: document.location;

	var myJSONMsg = {};

	myJSONMsg.status = "ready";
	myJSONMsg.origin = window.location.href;

	parent.postMessage(JSON.stringify(myJSONMsg), url);

});
</script>


</head>
<body>

</body>
</html>