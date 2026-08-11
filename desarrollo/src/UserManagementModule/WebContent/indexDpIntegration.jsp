<%@ page import="utilities.Utiles"%>
<%@ page import="managers.UserSessionMgr"%>
<%@ page import="managers.UsersHiMgr"%>
<%@ page import="utilities.constants.ADConstants"%>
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
<title>Admin. de Usuarios</title>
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

<!-- ---------------------------------------------------------------------------------------------------------------------->
<!-- Definitions for extJS 5.0.0 ------------------------------------------------------------------------------------------>
<!-- ---------------------------------------------------------------------------------------------------------------------->

<!-- framework -->
<script type="text/javascript" src="Ext/ext-all.js"></script>

<!-- The default theme -->
<!-- Descomentar para poner el estilo clasico -->
<!-- <script type="text/javascript" src="extjs-5.0.0/ext-theme-classic/ext-theme-classic.js?ver=1.0"></script> -->
<!-- <link rel="stylesheet" type="text/css" href="extjs-5.0.0/ext-theme-classic/resources/ext-theme-classic-all.css?ver=1.0"> -->
<script type="text/javascript" src="Ext/ext-theme-neptune/ext-theme-neptune.js?ver=1.0"></script>
<!-- <link rel="stylesheet" type="text/css" href="Ext/ext-theme-neptune/resources/ext-theme-neptune-all.css?ver=1.0"> -->
<link rel="stylesheet" type="text/css" href="<%=Utiles.getCssColor(Utiles.readConfig("Color", "DwmsConfig"),"Ext/ext-theme-neptune/resources/")%>">

<!-- css necesario para el ItemSelector de ux -->
<link rel="stylesheet" type="text/css" href="Ext/ux/css/ItemSelector.css?ver=1.0">

<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
<!-- <script type="text/javascript" src="extjs-5.0.0/ext-all-debug.js"></script> -->

<!-- language -->
<script type="text/javascript" src="Ext/ext-locale/ext-locale-es.js?ver=1.0"></script>

<!-- Definicion de clases de I+D -->
<link rel="stylesheet" type="text/css" href="css/aum.buttons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/aum.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/aum.util.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />

<script type="text/javascript" src="javascriptSrc/aum.audit.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/aum.buttons.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/aum.messages.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/aum.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/aum.tree.panels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/aum.panels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Codigo a ejecutar cuando toda la carga de recursos ha sido satisfactoria -->
<script type="text/javascript">

Ext.onReady(function(){
	
	// Init the singleton.  Any tag-based quick tips will start working.
	Ext.tip.QuickTipManager.init();
	
	/* CONFIGURAMOS EL 'timeout' EN LOS REQUEST DE AJAX */
	//Ext.Ajax.timeout = 90000;
	Ext.Ajax.setTimeout('<%=Utiles.readConfig("AjaxTimeout", "DwmsConfig")%>');
	Ext.override(Ext.data.proxy.Ajax, { timeout: '<%=Utiles.readConfig("AjaxTimeout", "DwmsConfig")%>' });
	
	/* CONSTANTES */
	/* Así conseguimos Anchura y Altura, independientemente del explorador que utilicemos */
	WINDOW_HEIGHT = window.innerHeight || document.documentElement.clientHeight || document.body.clientHeight;
	WINDOW_WIDTH = window.innerWidth || document.documentElement.clientWidth || document.body.clientWidth;
	
	TABPANEL_TITLE_BAR_HEIGHT = 23; //altura de la barra de titulo de una pestaña
	
	//Definimos el espacio de trabajo rdhi
	Ext.ns('aum');
	
	//Para poder usar las variables globales definidas en aum.globalVariables
	Ext.ns('aum.globalVariables');
	//Se añade la varaible global para el id de usuario
	/* aum.globalVariables.userRoleSuperAdmin = 1;
	aum.globalVariables.userRoleAdmin = 2;
	aum.globalVariables.userRoleSupervisor = 3;
	aum.globalVariables.userRoleOperador = 4; */
	
	aum.globalVariables.levelRoot = 0;
	/*TODO Revisar que no se usen*/
	/* aum.globalVariables.levelOrganizacion = 1;
	aum.globalVariables.levelUnidad = 2;
	aum.globalVariables.levelEspecialidad = 3;
	aum.globalVariables.levelSupergrupo = 4;
	aum.globalVariables.levelGrupo = 5; */
	/**/
	aum.globalVariables.levelUser = <%=Integer.parseInt(Utiles.readConfig("LevelUser", "DwmsConfig"))%>;
	aum.globalVariables.codUser = '<%= UserSessionMgr.getUserName(request) %>';
	aum.globalVariables.codGrupo = '<%= UserSessionMgr.getCodGrupo(request) %>';
	
	aum.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
	aum.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';
	
	//console.log("codigo de nodo en USERMGR: "+aum.globalVariables.adHierarchyNodeCode);
	//console.log("id nodo del AD en USERMGR: "+aum.globalVariables.adHierarchyNodeId);
	
	/* aum.globalVariables.levelDiligPrevia = 7;
	aum.globalVariables.levelHiaRequest = 8;
	aum.globalVariables.levelHi1Request = 9; */
	
	/*Variables con el valor del tipo de ventana de informacion disponible*/
	aum.globalVariables.INFO='info';
	aum.globalVariables.WARNING='warning';
	aum.globalVariables.ERROR='error';
	aum.globalVariables.QUESTION='question';

	Ext.ns('ad');
	Ext.ns('ad.actionVariables');
	
	ad.actionVariables.AdminUserAnadirPermisos = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ADMIN_USER_ANADIR_PERMISOS, request)%>;
	ad.actionVariables.AdminUserEliminarPermisos = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ADMIN_USER_ELIMINAR_PERMISOS, request)%>;

	ad.actionVariables.AdminUserCambiarPropioPwd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ADMIN_USER_CAMBIAR_PROPIA_CONTRASENA, request)%>;
	ad.actionVariables.AdminUserCambiarPwd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ADMIN_USER_CAMBIAR_CONTRASENA, request)%>;
	
	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	//Variables para la apertura y cierre de pestanas
	aum.globalVariables.iDpCardPanelPetition='aump1';
	
	/******************************************************************************************/
	/*Añadimos un beforeRequest listener a las llamadas ajax de la aplicacion */
	/*Antes de realizar cualquier llamada ajax, se verificara que la sesion de la regleta
	no ha expirado */
	Ext.Ajax.on("beforerequest", function(){
		
			var url = (window.location != window.parent.location) ? document.referrer : document.location;
			var myJSONMsg = {};		
			myJSONMsg.status = "refreshSession";
			myJSONMsg.origin = window.location.href;

			parent.postMessage(JSON.stringify(myJSONMsg), url);      
		
    });
	
	
	adminUsersViewport = Ext.create('Ext.container.Viewport', {
		id:'UsersViewport',
        layout:'card',
        autoScroll: false,
		items: []
    });
	
	//Creamos un listener para que escuche eventos
	// Create IE + others compatible event handler
    eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
    eventer = window[eventMethod];
    messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
    
    listenerHI = function(ev) {
    	var res= JSON.parse(ev.data);
    	var component;
    	if(res.action){
				switch (res.msg) {
					case aum.globalVariables.iDpCardPanelPetition:
						component = getMainPanel;
						currentId = getMainPanelId();
						break;
					default:
						component = getMainPanel;
						currentId = getMainPanelId();
						break;
					}
				
				currentId = 'panel_'+currentId;
				
				if(res.action == front.globalVariables.iDpCardActionOpen){
					
					if (!adminUsersViewport.getComponent(currentId)) {
						var componentToAdd = component();
						adminUsersViewport.add({
							id: currentId,
							layout:'fit',
							//Anadir si se anaden mas pestañas al modulo
// 							attributes:{
// 								originalMsg: aum.globalVariables.formOrGrid
// 							},
							items:[
								componentToAdd
							]});
						
					}
					if(adminUsersViewport.getLayout().getActiveItem().id != currentId){
						adminUsersViewport.getLayout().setActiveItem(currentId);
					}
	
				}else if(res.action == front.globalVariables.iDpCardActionClose){
					adminUsersViewport.items.each(function(vpItem, index, totalCount){
						if(vpItem.id != currentId){
							adminUsersViewport.getLayout().setActiveItem(vpItem.id);
							//Anadir si se anaden mas pestañas al modulo
							//aum.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
						}
					});
					adminUsersViewport.remove(currentId,true);
				}else if(res.action == front.globalVariables.iDpCardActionRefresh){
					Ext.Ajax.request({
	    				url: 'CheckLiveSession',
	    				success: function(sessionResponse) {
	    					try{
		    					var jsoSession = JSON.parse(sessionResponse.responseText);
		    					if(jsoSession.success){
		    						//console.info("prueba de sesiones - success - O.K");
		    					}
	    					}catch(e){
	    						//console.info("prueba de sesiones - catch - K.O");
	    						sessionExpWindow();
	    					}
	    					
    					}
    				});
   				}
    		}

		};

		
	eventer(messageEvent, listenerHI, false);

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