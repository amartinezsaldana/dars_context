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
<title>Mandamientos Judiciales</title>

<c:set var="frontDAPIUrl">
	<%=Utiles.readConfig("FrontDAPIUrl", "DwmsConfig")%>
</c:set>
<c:import var="data" url="${frontDAPIUrl}"  charEncoding="UTF-8"/>
<c:out value="${data}" escapeXml="false"/>

<script type="text/javascript">
//Se indica que el proyecto es el Modulo de Mandamientos Judiciales. 
front.globalVariables.ModuleId = front.auditVariables.WARRANT_MODULE;
front.globalVariables.codGrupo = '<%=UserSessionMgr.getCodGrupo(request)%>';
front.globalVariables.connectedUserName = '<%=UserSessionMgr.getUserName(request)%>';
front.globalVariables.userRoleName = '<%=UserSessionMgr.getUserRoleName(request)%>';
front.globalVariables.LEAcomboModuleId = front.auditVariables.WARRANT_MODULE;
front.globalVariables.userName = '<%=UserSessionMgr.getUserName(request)%>';

front.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
front.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';

//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//console.log("codigo de nodo en WARRANTS: "+front.globalVariables.adHierarchyNodeCode);
//console.log("id nodo del AD en WARRANTS: "+front.globalVariables.adHierarchyNodeId);
</script>

<script type="text/javascript" src="javascriptSrc/warrant.dataModels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.util.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.hi1.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.functions.drPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>


<script type="text/javascript" src="javascriptSrc/warrant.customGrids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.panelGrid.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.requestsPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/warrant.dataForm.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/warrant.gridCustom.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Variables del fichero Configuration.properties -->

<!-- js que contiene las definiciones de los distintos grids -->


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
	Ext.ns('warrant');
	
	//Para poder usar las variables globales definidas en warrant.globalVariables
	Ext.ns('warrant.globalVariables');

	//Variables de altura y anchura
	warrant.globalVariables.windowsWidth = WINDOW_WIDTH;
	warrant.globalVariables.windowsHeight = WINDOW_HEIGHT;
	warrant.globalVariables.color = COLOR;
	
	//Variable de usuario
	warrant.globalVariables.userTypeName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	
	//Variables globales para desbloquear el formulario y el grid despues de la carga
	warrant.globalVariables.rdhiFormUnmaskValidator = "rdhiFormUnmask";
	warrant.globalVariables.rdhiGridUnmaskValidator = "rdhiGridUnmask";
	
	//Variable global para recargar el grid
	warrant.globalVariables.rdhiGridReloadValidator = "rdhiGridReload";
	
	/*Variables utilizadas para definir la ventana de informacion a utilizar*/
	warrant.globalVariables.INFO='info';
	warrant.globalVariables.WARNING='warning';
	warrant.globalVariables.ERROR='error';
	warrant.globalVariables.QUESTION='question'; 
	
	/*Constantes de modos de formulario*/
	warrant.globalVariables.formModeCreation='create';
	warrant.globalVariables.formModeEdit='edit';
	warrant.globalVariables.formModeView='view'; 
	
	ad.actionVariables.MJAnadirPetCd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_ANADIR_PET_CD, request)%>;//g
	ad.actionVariables.MJAnadirPetIlc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_ANADIR_PET_ILC, request)%>;//g
	ad.actionVariables.MJConfirmarPetCd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, request)%>;//r
	ad.actionVariables.MJConfirmarPetIlc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_ILC, request)%>;//r
	ad.actionVariables.MJRechazarPetCd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_RECHAZAR_PET_CD, request)%>;//r
	ad.actionVariables.MJRechazarPetIlc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_RECHAZAR_PET_ILC, request)%>;//r
	ad.actionVariables.MJEditar = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_EDITAR, request)%>;//g
	ad.actionVariables.MJMarcarOriginal = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_MARCAR_MJ_ORIGINAL, request)%>;//g
	ad.actionVariables.MJVisualizarPeticiones = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_PET, request)%>;//g
	
	ad.actionVariables.MJCopiarPeticionesILC = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_COPY_WARRANT_ILC, request)%>;//g
	ad.actionVariables.MJCopiarPeticionesCD = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_COPY_WARRANT_CD, request)%>;//g
	
	ad.actionVariables.MJVerComboSistema = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_COMBO_SISTEMA, request)%>;
	ad.actionVariables.MJVerNumRefInt = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_NUM_REF_INTERNA, request)%>;
	
	ad.actionVariables.ILCModificarPrioridadPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_MODIFICAR_PRIORIDAD_PET, request)%>;
	ad.actionVariables.ILCEnviarComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_ENVIAR_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.ILCEnviarComentarioCsp = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_ENVIAR_COMENTARIO_CSP, request)%>;
	ad.actionVariables.ILCVerComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.ILCFormatoLiid = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_VER_FORMATO_LIID, request)%>;
	ad.actionVariables.ILCActivarNIV = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_ACTIVAR_NIV, request)%>;
	
	ad.actionVariables.CDModificarPrioridadPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_MODIFICAR_PRIORIDAD_PET, request)%>;
	ad.actionVariables.CDEnviarComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ENVIAR_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.CDEnviarComentarioCsp = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ENVIAR_COMENTARIO_CSP, request)%>;
	ad.actionVariables.CDVerComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.CDEditarPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_EDITAR_PET, request)%>;
	ad.actionVariables.CDActivarNIV = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ACTIVAR_NIV, request)%>;
	
	ad.actionVariables.GrupoUtilizaJerarquia =  <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ADActionUtilizarJerarquia, request)%>;
	
	ad.actionVariables.CDCreateInc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR_CD, request)%>;
	ad.actionVariables.ILCCreateInc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR_ILC, request)%>;
	ad.actionVariables.ADActionVerTodasIncSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_TODAS, request)%>;
	ad.actionVariables.ADActionEditIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_EDITAR, request)%>;
	ad.actionVariables.ADActionRechazarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_RECHAZAR, request)%>;
	ad.actionVariables.ADActionTramitarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_TRAMITAR, request)%>;
	ad.actionVariables.ADActionCerrarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CERRAR, request)%>;

	ad.actionVariables.DescargarAdjAdicional = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_DESCARGAR_ADJUNTOS_ADICIONALES, request)%>;
	
	ad.actionVariables.ADActionCheckReqExists = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CHECK_DUPLICADOS_HIA, request)%>;
	ad.actionVariables.ADActionCheckReqExistsHi1 = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CHECK_DUPLICADOS_HI1, request)%>;
	
	ad.actionVariables.ADActionCambioPorRechazoILC = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_MODIFICACION_RECHAZO, request)%>;
	ad.actionVariables.ADActionRechazarCambioPorRechazoILC = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_RECHAZAR_MOD_RECHAZO, request)%>;
	ad.actionVariables.ADActionConfirmarCambioPorRechazoILC = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_ILC_CONFIRMAR_MOD_RECHAZO, request)%>;
	/* 0002901: REQ-0009 (C.D.): Copiar Peticiones a partir de una dada Se deja en espera este ticket que será necesario continuar más adelante */
	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	warrant.globalVariables.iDpCardFormPetition='warrantf1';
	warrant.globalVariables.iDpCardGrid1='warrantg1';
	warrant.globalVariables.iDpCardGrid2='warrantg2';
	
	warrant.globalVariables.formOrGrid ='_';
	
	warrantViewport = Ext.create('Ext.container.Viewport', {
		id:'warrantViewport',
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
    		warrant.globalVariables.formOrGrid ='_'+res.msg;
    	
				switch (res.msg) {
					case warrant.globalVariables.iDpCardFormPetition:
						component = getMainForm;
						currentId = getMainFormId();
						break;
					case warrant.globalVariables.iDpCardGrid1:
						component = getGridTodos;
						currentId = getGridId();
						break;
					case warrant.globalVariables.iDpCardGrid2:
						component = getGridTramitados;
						currentId = getGridId();
						break;
					default:
						component = getMainForm;
						currentId = getMainFormId();
						break;
					}
				
				currentId = 'panel_'+currentId;
				
				if(res.action == front.globalVariables.iDpCardActionOpen){
					
					if (!warrantViewport.getComponent(currentId)) {
						var componentToAdd = component();
						warrantViewport.add({
							id: currentId,
							layout:'fit',
							attributes:{
								originalMsg: warrant.globalVariables.formOrGrid
							},
							items:[
								componentToAdd
							]});
						
					}
					if(warrantViewport.getLayout().getActiveItem().id != currentId){
						warrantViewport.getLayout().setActiveItem(currentId);
					}
	
				}else if(res.action == front.globalVariables.iDpCardActionClose){
					warrantViewport.items.each(function(vpItem, index, totalCount){
						if(vpItem.id != currentId){
							warrantViewport.getLayout().setActiveItem(vpItem.id);
							warrant.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
						}
					});
					warrantViewport.remove(currentId,true);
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