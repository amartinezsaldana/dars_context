<%@ page import="utilities.Utiles"%>
<%@ page import="java.lang.reflect.Field"%>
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
<title>PreAlta</title>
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
	front.globalVariables.ModuleId = front.auditVariables.PREALTA_MODULE;
	front.globalVariables.codGrupo = '<%=UserSessionMgr.getCodGrupo(request)%>';
	front.globalVariables.connectedUserName = '<%=UserSessionMgr.getUserName(request)%>';
	front.globalVariables.userRoleName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	front.globalVariables.LEAcomboModuleId = front.auditVariables.CD_MODULE;
	front.globalVariables.userName = '<%=UserSessionMgr.getUserName(request)%>';
//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
	front.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
	front.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';
	
	//console.log("codigo de nodo en PREALTA: "+front.globalVariables.adHierarchyNodeCode);
	//console.log("id nodo del AD en PREALTA: "+front.globalVariables.adHierarchyNodeId);
</script>

<!-- Definicion de clases de I+D -->
<link rel="stylesheet" type="text/css" href="css/rdhi.buttons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/rdhi.util.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/rdhi.fieldsets<%=Utiles.getFieldSetColor()%>.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/rdhi.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />

<script type="text/javascript" src="javascriptSrc/preAlta.dataModels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/preAlta.superCombos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.combos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/preAlta.messages.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/preAlta.functions.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.util.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Pruebas ExcelLoader -->
<script type="text/javascript" src="javascriptSrc/multiRequest/excelLoaderDataMgr.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/multiRequest/excelLoader.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/multiRequest/excelLoader.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/preAlta.functions.additionalInfo.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.functions.warrant.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.functions.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.panel.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<!-- <script type="text/javascript" src="javascriptSrc/rdhi.panel.visualizacionPreAlta.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script> -->
<!-- <script type="text/javascript" src="javascriptSrc/rdhi.panel.preAltaGrid.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script> -->
<script type="text/javascript" src="javascriptSrc/preAlta.panel.gridCustom.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.grids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAlta.panels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/preAlta.customForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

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
	Ext.ns('preAltas');
	Ext.ns('preAltas.excel');
	Ext.ns('preAltas.excel.stores');
	Ext.ns('preAltas.excel.model');
	
// 	//Para poder usar las variables globales definidas en preAltas.globalVariables
	Ext.ns('preAltas.globalVariables');
// 	//Se añade la varaible global para el rol del usuario
	preAltas.globalVariables.preAltaUserTypeName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	/*************************************/
	preAltas.globalVariables.formOrGrid ='_';
	
	ad.actionVariables.PreAltaCrearPetCd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_PRE_ALTA_CREAR_PET_CD, request)%>;
	ad.actionVariables.PreAltaGenerarDocumento = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_PRE_ALTA_GENERAR_DOCUMENTO, request)%>;
	ad.actionVariables.PreAltaRechazarPrealta = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_PRE_ALTA_RECHAZAR, request)%>;
	
	ad.actionVariables.CDEnviarComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ENVIAR_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.CDEnviarComentarioCsp = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ENVIAR_COMENTARIO_CSP, request)%>;
	ad.actionVariables.CDVerComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.CDActivarNIV = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ACTIVAR_NIV, request)%>;
	
	ad.actionVariables.MJConfirmarPetCd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, request)%>;
	
	ad.actionVariables.MJVerComboSistema = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_COMBO_SISTEMA, request)%>;
	
	ad.actionVariables.GrupoUtilizaJerarquia =  <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ADActionUtilizarJerarquia, request)%>;
	
	ad.actionVariables.MJVerNumRefInt = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_NUM_REF_INTERNA, request)%>;
	
	ad.actionVariables.ADActionCheckReqExists = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CHECK_DUPLICADOS_HIA, request)%>;
	ad.actionVariables.ADActionCheckReqExistsHi1 = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CHECK_DUPLICADOS_HI1, request)%>;


	//Accion de prealta para generacion a partir del excel.
	ad.actionVariables.ADActionCrearPreAltasExcel = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_PRE_ALTA_EXCEL_LOADER, request)%>;
	
	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	//Variables para la apertura y cierre de pestanas
	preAltas.globalVariables.iDpCardActionCloseWindow='closeWindow';
	
	preAltas.globalVariables.iDpCardPanelPetition='prealtap1';
	
	preAltas.globalVariables.iDpCardGridPetition='prealtag1';
	
	preAltas.globalVariables.prealtaRequestPendiente = 1;
	preAltas.globalVariables.prealtaRequestGenerada = 2;
	preAltas.globalVariables.prealtaRequestRechazada = 3;
	
	preAltas.globalVariables.prealtaPendiente = "Pendiente";
	preAltas.globalVariables.prealtaCompleta = "Completa";
	preAltas.globalVariables.prealtaRechazada = "Rechazada";
	
	/*Variables con el valor del tipo de ventana de informacion disponible*/
	preAltas.globalVariables.INFO='info';
	preAltas.globalVariables.WARNING='warning';
	preAltas.globalVariables.ERROR='error';
	preAltas.globalVariables.QUESTION='question';
	
	/******************************************************************************************/
	
	preAltasViewport = Ext.create('Ext.container.Viewport', {
		id:'preAltasViewportId',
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
    		preAltas.globalVariables.formOrGrid ='_';//+res.msg;
				switch (res.msg) {
					case preAltas.globalVariables.iDpCardPanelPetition:
						component = getMainPanel;
						currentId = getMainPanelId();
						break;
					case preAltas.globalVariables.iDpCardGridPetition:
						component = getMainGridPanel;
						currentId = getMainGridPanelId();
						break;
					case preAltas.globalVariables.iDpCardActionCloseWindow:
						Ext.getCmp(res.winId).close();
						Ext.getCmp(res.gridId).store.load();
						break;
					default:
						component = getMainGridPanel;
						currentId = getMainGridPanelId();
						break;
					}
				
				currentId = 'panel_'+currentId;
				
				if(res.action == front.globalVariables.iDpCardActionOpen){
					
					if (!preAltasViewport.getComponent(currentId)) {
						var componentToAdd = component();
						preAltasViewport.add({
							id: currentId,
							layout:'fit',
							//Anadir si se anaden mas pestañas al modulo
							attributes:{
								originalMsg: preAltas.globalVariables.formOrGrid
							},
							items:[
								componentToAdd
							]});
						
					}
					if(preAltasViewport.getLayout().getActiveItem().id != currentId){
						preAltasViewport.getLayout().setActiveItem(currentId);
					}
	
				}else if(res.action == front.globalVariables.iDpCardActionClose){
					preAltasViewport.items.each(function(vpItem, index, totalCount){
						if(vpItem.id != currentId){
							preAltasViewport.getLayout().setActiveItem(vpItem.id);
							//Anadir si se anaden mas pestañas al modulo
							preAltas.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
						}
					});
					preAltasViewport.remove(currentId,true);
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
   		}


		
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