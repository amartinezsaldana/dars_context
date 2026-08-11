<%@ page import="utilities.Utiles,java.lang.reflect.Field, managers.UserSessionMgr, managers.UsersHiMgr, utilities.constants.ADConstants"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
/*Iniciamos los datos del usuario conectado*/
UserSessionMgr.initUserSession(request);
%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>  <!-- así indicamos el doctype = html5 -->
<html>
<!-- <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1"> -->
<title>Evidencia Legal</title>

<c:set var="frontDAPIUrl">
	<%=Utiles.readConfig("FrontDAPIUrl", "DwmsConfig")%>
</c:set>
<c:import var="data" url="${frontDAPIUrl}"  charEncoding="UTF-8"/>
<c:out value="${data}" escapeXml="false"/>

<link rel="stylesheet" type="text/css" href="css/le.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />

<script type="text/javascript" src="javascriptSrc/le.dataModels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/le.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/le.functions.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/le.panel.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/le.customForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/le.panel.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/le.customGrids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/le.functions.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript">
ad.actionVariables.ADActionDescargarEL = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_EL_DESCARGAR, request)%>;
</script>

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
	
	//Definimos el espacio de trabajo rdhi
	Ext.ns('le');
	
	//Para poder usar las variables globales definidas en le.globalVariables
	Ext.ns('le.globalVariables');
	//Se añade la varaible global para el nombre del rol de usuario
	le.globalVariables.rdhiUserTypeName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	le.globalVariables.userCod = '<%=UserSessionMgr.getUserName(request)%>';
	le.globalVariables.codGrupo = '<%=UserSessionMgr.getCodGrupo(request)%>';
	//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
	le.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
	le.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';
	
	//console.log("codigo de nodo en LE: "+le.globalVariables.adHierarchyNodeCode);
	//console.log("id nodo del AD en LE: "+le.globalVariables.adHierarchyNodeId);
	
	//Se añaden variables globales para los flow_states
	le.globalVariables.pendiente = 1;
	le.globalVariables.enCurso = 2;
	le.globalVariables.finalizado = 3;
	le.globalVariables.error = 4;
	 
	//Variables globales para las acciones de auditoria
	le.globalVariables.auditGenerateLE = 15;
	le.globalVariables.auditDownloadLe = 16;
	
	//Variables de altura y anchura
	le.globalVariables.windowsWidth = WINDOW_WIDTH;
	le.globalVariables.windowsHeight = WINDOW_HEIGHT;
	
	/*Variables con el valor del tipo de ventana de informacion disponible*/
	le.globalVariables.INFO='info';
	le.globalVariables.WARNING='warning';
	le.globalVariables.ERROR='error';
	le.globalVariables.QUESTION='question';

	
	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	
	le.globalVariables.formOrGrid ='_';
	
	/*************************************/
	
	le.globalVariables.iDpCardFormLE='lef1';
	le.globalVariables.iDpCardGridLE1='leg1';
	le.globalVariables.iDpCardGridLE2='leg2';
	le.globalVariables.iDpCardGridLE3='leg3';
	le.globalVariables.iDpCardGridLE4='leg4';
	le.globalVariables.iDpCardGridLE5='leg5';
	
	/******************************************************************************************/
		
	rdhiViewport = Ext.create('Ext.container.Viewport', {
		id:'rdhiViewport',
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
    		le.globalVariables.formOrGrid ='_'+res.msg;
    		   	
    		   	
    		   	
				switch (res.msg) {
					case le.globalVariables.iDpCardFormLE:
						component = getMainForm;
						currentId = getMainFormId();
						break;
					case le.globalVariables.iDpCardGridLE1:
						component = getGridOperator;
						currentId = getGridId();
						break;
					case le.globalVariables.iDpCardGridLE3:
						component = getGridPendientes;
						currentId = getGridId();
						break;
					case le.globalVariables.iDpCardGridLE2:
						component = getGridEnCurso;
						currentId = getGridId();
						break;					
					case le.globalVariables.iDpCardGridLE4:
						component = getGridFinalizadas;
						currentId = getGridId();
						break;
					case le.globalVariables.iDpCardGridLE5:
						component = getGridFallidas;
						currentId = getGridId();
						break;
					default:
						component = rdhiMainForm;
						currentId = getMainFormId();
						break;
					}
				
				currentId = 'panel_'+currentId;
				
				if(res.action == front.globalVariables.iDpCardActionOpen){
					
					if (!rdhiViewport.getComponent(currentId)) {
						var componentToAdd = component();
						rdhiViewport.add({
							id: currentId,
							layout:'fit',
							attributes:{
								originalMsg: le.globalVariables.formOrGrid
							},
							items:[
								componentToAdd
							]});
						
					}
					if(rdhiViewport.getLayout().getActiveItem().id != currentId){
						rdhiViewport.getLayout().setActiveItem(currentId);
					}
	
				}else if(res.action == front.globalVariables.iDpCardActionClose){
					rdhiViewport.items.each(function(vpItem, index, totalCount){
						if(vpItem.id != currentId){
							rdhiViewport.getLayout().setActiveItem(vpItem.id);
							le.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
						}
					});
					rdhiViewport.remove(currentId,true);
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