<%@ page import="utilities.Utiles,java.lang.reflect.Field,managers.UserSessionMgr,managers.UsersHiMgr, utilities.constants.ADConstants"%>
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
<title>HI1</title>

<c:set var="frontDAPIUrl">
	<%=Utiles.readConfig("FrontDAPIUrl", "DwmsConfig")%>
</c:set>
<c:import var="data" url="${frontDAPIUrl}"  charEncoding="UTF-8"/>
<c:out value="${data}" escapeXml="false"/>

<script type="text/javascript">
	//Se indica que el proyecto es Intervención de datos. 
	front.globalVariables.ModuleId = front.auditVariables.ILC_MODULE;
	front.globalVariables.codGrupo = '<%=UserSessionMgr.getCodGrupo(request)%>';
	front.globalVariables.connectedUserName = '<%=UserSessionMgr.getUserName(request)%>';
	front.globalVariables.userRoleName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	front.globalVariables.LEAcomboModuleId = front.auditVariables.ILC_MODULE;
	front.globalVariables.userName = '<%=UserSessionMgr.getUserName(request)%>';
	
	front.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
	front.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';
	
	front.globalVariables.validatorModifier = front.globalVariables.ModuleId;
	
</script>

<!-- Definicion de clases de I+D -->
<link rel="stylesheet" type="text/css" href="css/hi1.util.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/hi1.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/hi1.fieldsets<%=Utiles.getFieldSetColor()%>.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />

<script type="text/javascript" src="javascriptSrc/hi1.dataModels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.fieldsets.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.messages.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.fileField.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/hi1.panelIlc.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.frontMainPanel.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.functions.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.util.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.functions.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.audit.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/hi1.cese.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.prorroga.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.functions.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/hi1.customPanels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.panel.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.panel.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/hi1.panel.gridCustom.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Variables del fichero Configuration.properties -->
<!-- Variable de configuracion del formulario principal para mostrar más o menos campos del filtrado de peticiones del catalogo -->
<script type="text/javascript">	hiddeComplexFiltering ='true'</script>

<!-- js que contiene las definiciones de los distintos grids -->
<script type="text/javascript" src="javascriptSrc/hi1.customGrids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/hi1.customForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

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
	COLOR = '<%=Utiles.readConfig("Color", "DwmsConfig")%>';
	TABPANEL_TITLE_BAR_HEIGHT = 23; //altura de la barra de titulo de una pestaña   
	
	//Definimos el espacio de trabajo rdhi
	Ext.ns('hi1');
	
	//Para poder usar las variables globales definidas en rdhi.globalVariables
	Ext.ns('hi1.globalVariables');
	//Se añade la varaible global para el rol del usuario
	hi1.globalVariables.hi1UserTypeName = '<%=UserSessionMgr.getUserRoleName(request)%>';

	//Variables de altura y anchura
	hi1.globalVariables.windowsWidth = WINDOW_WIDTH;
	hi1.globalVariables.windowsHeight = WINDOW_HEIGHT;
	hi1.globalVariables.color = COLOR;
	
	hi1.globalVariables.cessationDateValidation = '<%=Utiles.readConfig("cessation_system_date_validation", "DwmsConfig")%>';
	
	//Estados de las peticiones (HI_STATES).
	hi1.globalVariables.hiStateBorrador=1;
	hi1.globalVariables.hiStateEditando=2;
	hi1.globalVariables.hiStatePteValidar=3;
	hi1.globalVariables.hiStateVistoAdmin=4;
	hi1.globalVariables.hiStateConfirmado=5;
	hi1.globalVariables.hiStateRechazado=6;
	hi1.globalVariables.hiStateEnviado=7;
	hi1.globalVariables.hiStateCerrado=8;
	hi1.globalVariables.hiStateCerradoTemporal=9;
	hi1.globalVariables.hiStateModificacionPtevalidar=10;
	hi1.globalVariables.hiStateModificacionConfirmada=11;
	hi1.globalVariables.hiStateModificacionRechazada=12;
	hi1.globalVariables.hiStateCerradoRechazo=13;
	
	
	//Estados de respuesta de la Operadora (CSP_STATUS).
	hi1.globalVariables.cspStatusSent=1;
	hi1.globalVariables.cspStatusOk=2;
	hi1.globalVariables.cspStatusRejected=3;
	hi1.globalVariables.cspStatusClosed=4;
	hi1.globalVariables.cspStatusFailed=5;
	hi1.globalVariables.cspStatusReceived=6;

	/*Tipos de archivo para HI1*/
	hi1.globalVariables.fileTypeAlta = 1;
	hi1.globalVariables.fileTypeProrroga = 2;
	hi1.globalVariables.fileTypeCese = 3;
	
	//Variables globales para desbloquear el formulario y el grid despues de la carga
	hi1.globalVariables.rdhiFormUnmaskValidator = "rdhiFormUnmask";
	hi1.globalVariables.rdhiGridUnmaskValidator = "rdhiGridUnmask";
	
	//Variable global para recargar el grid
	hi1.globalVariables.rdhiGridReloadValidator = "rdhiGridReload";
	
	/*Variables utilizadas para definir la ventana de informacion a utilizar*/
	hi1.globalVariables.INFO='info';
	hi1.globalVariables.WARNING='warning';
	hi1.globalVariables.ERROR='error';
	hi1.globalVariables.QUESTION='question';
	
	/*Codigos de las acciones asociadas a botones que requieren de permisos de usuario*/
	hi1.globalVariables.cancelReq = 6;
	hi1.globalVariables.deleteRequest = 18;
	hi1.globalVariables.downloadExcel = 19;
	hi1.globalVariables.downloadAttach= 20;
	hi1.globalVariables.markOriginalWarrant = 21;
	hi1.globalVariables.historicalFlow = 22;
	
	//Funcionalidad del número del mandamiento
	
	/*Estados del formulario de peticiones*/	
	hi1.globalVariables.formModeCreation='create';
	hi1.globalVariables.formModeEdit='edit';
	hi1.globalVariables.formModeView='view'; 
	
	ad.actionVariables.ILCBorrarPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_BORRAR_PET, request)%>;
	ad.actionVariables.ILCCrearCese = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_CREAR_CESE, request)%>;
	ad.actionVariables.ILCCrearCeseRechazo = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_CREAR_CESE_RECHAZO, request)%>;
	ad.actionVariables.ILCCrearProrroga = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_CREAR_PRORROGA, request)%>;
	ad.actionVariables.ILCCrearProrrogaRechazo = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_CREAR_PRORROGA_RECHAZO, request)%>;
	ad.actionVariables.ILCEditarPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_EDITAR_PET, request)%>;
	ad.actionVariables.ILCEnviarComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_ENVIAR_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.ILCEnviarComentarioCsp = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_ENVIAR_COMENTARIO_CSP, request)%>;
	ad.actionVariables.ILCModificarPrioridadPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_MODIFICAR_PRIORIDAD_PET, request)%>;
	ad.actionVariables.ILCVerComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.ILCVerHistorico = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_HISTORICO, request)%>;
	ad.actionVariables.ILCVerPrioridadPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_PRIORIDAD_PET, request)%>;
	ad.actionVariables.ILCFormatoLiid = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_FORMATO_LIID, request)%>;
	ad.actionVariables.ILCActivarNIV = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_ACTIVAR_NIV, request)%>;
	ad.actionVariables.ILCCreateInc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR_ILC, request)%>;
	ad.actionVariables.ADActionVerTodasIncSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_TODAS, request)%>;
	ad.actionVariables.ADActionEditIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_EDITAR, request)%>;
	ad.actionVariables.ADActionRechazarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_RECHAZAR, request)%>;
	ad.actionVariables.ADActionTramitarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_TRAMITAR, request)%>;
	ad.actionVariables.ADActionCerrarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CERRAR, request)%>;
	ad.actionVariables.MJConfirmarPetIlc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, request)%>;
	
	ad.actionVariables.MJVerComboSistema = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_COMBO_SISTEMA, request)%>;
	ad.actionVariables.MJVerNumRefInt = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_NUM_REF_INTERNA, request)%>;
	
	ad.actionVariables.GrupoUtilizaJerarquia =  <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ADActionUtilizarJerarquia, request)%>;
	
	ad.actionVariables.ADActionCambioPorRechazoILC = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_MODIFICACION_RECHAZO, request)%>;
	ad.actionVariables.ADActionRechazarCambioPorRechazoILC = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_RECHAZAR_MOD_RECHAZO, request)%>;
	ad.actionVariables.ADActionConfirmarCambioPorRechazoILC = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_CONFIRMAR_MOD_RECHAZO, request)%>;
	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	hi1.globalVariables.iDpCardFormPetition='hi1f1';
	hi1.globalVariables.iDpCardGrid1='hi1g1';
	hi1.globalVariables.iDpCardGrid2='hi1g2';
	hi1.globalVariables.iDpCardGrid3='hi1g3';
	hi1.globalVariables.iDpCardGrid4='hi1g4';
	
	hi1.globalVariables.formOrGrid ='_';
	
	hi1Viewport = Ext.create('Ext.container.Viewport', {
		id:'hi1Viewport',
        layout:'card',
        autoScroll: false,
		items: [
		        ]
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
    		hi1.globalVariables.formOrGrid ='_'+res.msg;
    	
				switch (res.msg) {
					case hi1.globalVariables.iDpCardFormPetition:
						component = getMainPanel;
						currentId = getMainPanelId();
						break;
					case hi1.globalVariables.iDpCardGrid1:
						component = getGridTodas;
						currentId = getGridId();
						break;
					case hi1.globalVariables.iDpCardGrid2:
						component = getGridPendientes;
						currentId = getGridId();
						break;
					case hi1.globalVariables.iDpCardGrid3:
						component = getGridActivas;
						currentId = getGridId();
						break;
					case hi1.globalVariables.iDpCardGrid4:
						component = getGridRechazadas;
						currentId = getGridId();
						break;
					default:
						component = getMainForm;
						currentId = getMainFormId();
						break;
					}
				
				currentId = 'panel_'+currentId;
				
				if(res.action == front.globalVariables.iDpCardActionOpen){
					
					if (!hi1Viewport.getComponent(currentId)) {
						var componentToAdd = component();
						hi1Viewport.add({
							id: currentId,
							layout:'fit',
							attributes:{
								originalMsg: hi1.globalVariables.formOrGrid
							},
							items:[
								componentToAdd
							]});
						
					}
					if(hi1Viewport.getLayout().getActiveItem().id != currentId){
						hi1Viewport.getLayout().setActiveItem(currentId);
					}
	
				}else if(res.action == front.globalVariables.iDpCardActionClose){
					hi1Viewport.items.each(function(vpItem, index, totalCount){
						if(vpItem.id != currentId){
							hi1Viewport.getLayout().setActiveItem(vpItem.id);
							hi1.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
						}
					});
					hi1Viewport.remove(currentId,true);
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