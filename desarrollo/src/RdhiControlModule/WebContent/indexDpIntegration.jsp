<%@ page import="utilities.Utiles,java.lang.reflect.Field, managers.UserSessionMgr,managers.UsersHiMgr, utilities.constants.ADConstants"%>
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
front.globalVariables.ModuleId = front.auditVariables.CD_MODULE;
front.globalVariables.codGrupo = '<%=UserSessionMgr.getCodGrupo(request)%>';
front.globalVariables.connectedUserName = '<%=UserSessionMgr.getUserName(request)%>';
front.globalVariables.userRoleName = '<%=UserSessionMgr.getUserRoleName(request)%>';
front.globalVariables.LEAcomboModuleId = front.auditVariables.CD_MODULE;
front.globalVariables.userName = '<%=UserSessionMgr.getUserName(request)%>';
//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
front.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
front.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';

//console.log("codigo de nodo en HIA: "+front.globalVariables.adHierarchyNodeCode);
//console.log("id nodo del AD en HIA: "+front.globalVariables.adHierarchyNodeId);

</script>

<!-- Definicion de clases de I+D -->
<link rel="stylesheet" type="text/css" href="css/rdhi.buttons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/rdhi.util.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/rdhi.fieldsets<%=Utiles.getFieldSetColor()%>.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="css/rdhi.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />

<script type="text/javascript" src="javascriptSrc/rdhi.tabpanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.dataModels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.static.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.superCombos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.combos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.static.combos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.buttons.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.fileField.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.util.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.audit.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.multiRequestRespSolicitada.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.multiRequestRespSolicitada.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.multiRequestDatoAportado.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.multiRequestDatoAportado.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Estan aqui definidas para tomar el valor de rdhi.globalVariables.formOrGrid  -->

<script type="text/javascript" src="javascriptSrc/rdhi.functions.drPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.panel.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.panel.drMainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.panel.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.panel.gridCustom.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<!-- Variables del fichero Configuration.properties -->

<!-- js que contiene las definiciones de los distintos grids -->
<script type="text/javascript" src="javascriptSrc/rdhi.customGrids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.customForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/functions/dr.promises.core.functions.js?ver=<%= Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/functions/dr.grid.functions.js?ver=<%= Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/functions/dr.core.functions.js?ver=<%= Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript">	hiddeComplexFiltering ='true'</script>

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
	Ext.ns('rdhi');
	
	//Para poder usar las variables globales definidas en rdhi.globalVariables
	Ext.ns('rdhi.globalVariables');
	//Se añade la varaible global para el id de usuario
	rdhi.globalVariables.rdhiUserTypeName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	front.globalVariables.userRoleName = rdhi.globalVariables.rdhiUserTypeName;
	//Organizacion donde ha sido desplegada la aplicacion.
	rdhi.globalVariables.organization = '<%=Utiles.readConfig("organization", "DwmsConfig")%>';

	//Se añaden variables globales para los flow_states
	rdhi.globalVariables.borrador = 0;
	rdhi.globalVariables.enviado = 1;
	rdhi.globalVariables.activo = 2;
	rdhi.globalVariables.respuestaIncompletaRecibida = 3;
	rdhi.globalVariables.respuestaCompletaRecibida = 4;
	rdhi.globalVariables.cerrado = 5;
	rdhi.globalVariables.cancelEnviado = 6;
	rdhi.globalVariables.cerradoCancelado = 7;
	rdhi.globalVariables.cerradoError = 8;
	 
	//Variables globales para las acciones de auditoria
	rdhi.globalVariables.auditSendNewRequest = 1;
	rdhi.globalVariables.auditValidateUser = 2;
	rdhi.globalVariables.auditSendCancelRequest = 3;
	rdhi.globalVariables.auditSendGetStatusRequest = 4;
	rdhi.globalVariables.auditDeleteDraft = 5;
	rdhi.globalVariables.auditCreateNewWarrant = 6;
	rdhi.globalVariables.auditModifyWarrant = 7;
	rdhi.globalVariables.auditExportAttachments = 8;
	rdhi.globalVariables.auditExportResponse = 9;
	
	//Variables globales para desbloquear el formulario y el grid despues de la carga
	rdhi.globalVariables.rdhiFormUnmaskValidator = "rdhiFormUnmask";
	rdhi.globalVariables.rdhiGridUnmaskValidator = "rdhiGridUnmask";
	
	//Variable global para recargar el grid
	rdhi.globalVariables.rdhiGridReloadValidator = "rdhiGridReload";
	
	//Variables de altura y anchura
	rdhi.globalVariables.windowsWidth = WINDOW_WIDTH;
	rdhi.globalVariables.windowsHeight = WINDOW_HEIGHT;
	front.globalVariables.windowsHeight = rdhi.globalVariables.windowsHeight;
	//Estados del GRID de generación de peticiones múltiples.
	rdhi.globalVariables.multiRequestStatusEditable='Editable';
	rdhi.globalVariables.multiRequestStatusPending='Pending';
	rdhi.globalVariables.multiRequestStatusFail='Fail';
	rdhi.globalVariables.multiRequestStatusSent='Sent';
	
	//Estados de las peticiones (RDHI_STATES).
	rdhi.globalVariables.hiStateBorrador=1;
	rdhi.globalVariables.hiStateEditando=2;
	rdhi.globalVariables.hiStatePteValidar=3;
	rdhi.globalVariables.hiStateVistoAdmin=4;
	rdhi.globalVariables.hiStateConfirmado=5;
	rdhi.globalVariables.hiStateRechazado=6;
	rdhi.globalVariables.hiStateEnviado=7;
	rdhi.globalVariables.hiStateCerrado=8;
	
	/*FIXME AS borrar al acabar el desarrollo de acciones*/
	/*Codigos de las acciones asociadas a botones que requieren de permisos de usuario*/
	rdhi.globalVariables.multiRequestAction = 1;
	rdhi.globalVariables.cancelReq = 6;
	rdhi.globalVariables.getStatus = 7;
	rdhi.globalVariables.deleteRequest = 18;
	rdhi.globalVariables.downloadExcel = 19;
	rdhi.globalVariables.downloadAttach= 20;
	rdhi.globalVariables.markOriginalWarrant= 21;
	rdhi.globalVariables.historicalFlow = 22;
	
	/*Estados del formulario de peticiones*/	
	rdhi.globalVariables.formModeCreation='create';
	rdhi.globalVariables.formModeEdit='edit';
	rdhi.globalVariables.formModeView='view'; 
	
	/*Variables con el valor del tipo de ventana de informacion disponible*/
	rdhi.globalVariables.INFO='info';
	rdhi.globalVariables.WARNING='warning';
	rdhi.globalVariables.ERROR='error';
	rdhi.globalVariables.QUESTION='question';
	
	/*************************************/
	rdhi.globalVariables.formOrGrid ='_';
	front.globalVariables.formOrGrid = rdhi.globalVariables.formOrGrid;
	

	ad.actionVariables.CDBorrarPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_BORRAR_PET, request)%>;
	ad.actionVariables.CDCrearCancel = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_CREAR_CANCEL, request)%>;
	ad.actionVariables.CDCrearSolEst = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_CREAR_SOL_ESTADO, request)%>;
	ad.actionVariables.CDDescargarAdj = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_DESCARGAR_ADJUNTOS, request)%>;
	ad.actionVariables.CDDescargarXls = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_DESCARGAR_EXCEL, request)%>;
	ad.actionVariables.CDEditarPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_EDITAR_PET, request)%>;
	ad.actionVariables.CDEnviarComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ENVIAR_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.CDEnviarComentarioCsp = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ENVIAR_COMENTARIO_CSP, request)%>;
	ad.actionVariables.CDModificarPrioridadPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_MODIFICAR_PRIORIDAD_PET, request)%>;
	ad.actionVariables.CDVerComentarioAdmin = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_COMENTARIO_ADMIN, request)%>;
	ad.actionVariables.CDVerHistorico = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_HISTORICO, request)%>;
	ad.actionVariables.CDVerPrioridadPet = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_VER_PRIORIDAD_PET, request)%>;
	ad.actionVariables.CDActivarNIV = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CD_ACTIVAR_NIV, request)%>;
	
	ad.actionVariables.MJConfirmarPetCd = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD, request)%>;
	
	ad.actionVariables.MJVerComboSistema = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_COMBO_SISTEMA, request)%>;
	ad.actionVariables.MJVerNumRefInt = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_NUM_REF_INTERNA, request)%>;
	
	ad.actionVariables.GrupoUtilizaJerarquia =  <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ADActionUtilizarJerarquia, request)%>;
	
	ad.actionVariables.DescargarAdjAdicional = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_DESCARGAR_ADJUNTOS_ADICIONALES, request)%>;
	
	ad.actionVariables.CDCreateInc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR_CD, request)%>;
	ad.actionVariables.ILCCreateInc = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CREAR_ILC, request)%>;
	ad.actionVariables.ADActionVerTodasIncSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_VER_TODAS, request)%>;
	ad.actionVariables.ADActionEditIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_EDITAR, request)%>;
	ad.actionVariables.ADActionRechazarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_RECHAZAR, request)%>;
	ad.actionVariables.ADActionTramitarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_TRAMITAR, request)%>;
	ad.actionVariables.ADActionCerrarIncidenciaSGI = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_CERRAR, request)%>;
	
	//Variables para comprobar si es necesario hacer uso de la funcionalidad de duplicidad de peticiones.
	ad.actionVariables.ADActionCheckReqExists = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CHECK_DUPLICADOS_HIA, request)%>;
	ad.actionVariables.ADActionCheckReqExistsHi1 = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_CHECK_DUPLICADOS_HI1, request)%>;
	
	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	rdhi.globalVariables.iDpCardFormPetition='hiaf1';
	rdhi.globalVariables.iDpCardFormWarrant='hiaf2';
	rdhi.globalVariables.iDpCardGrid1='hiag1';
	rdhi.globalVariables.iDpCardGrid2='hiag2';
	rdhi.globalVariables.iDpCardGrid3='hiag3';
	rdhi.globalVariables.iDpCardGrid4='hiag4';
	rdhi.globalVariables.iDpCardGrid5='hiag5';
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
    		rdhi.globalVariables.formOrGrid ='_'+res.msg;
    		front.globalVariables.formOrGrid = '_'+res.msg;
    		   	
    		   	
				switch (res.msg) {
					case rdhi.globalVariables.iDpCardFormPetition:
						component = getMainForm;
						currentId = getMainFormId();
						break;
					case rdhi.globalVariables.iDpCardGrid1:
						component = getGridTodas;
						currentId = getGridId();
						break;
					case rdhi.globalVariables.iDpCardGrid2:
						component = getGridPendientes;
						currentId = getGridId();
						break;
					case rdhi.globalVariables.iDpCardGrid3:
						component = getGridTramitadas;
						currentId = getGridId();
						break;
					case rdhi.globalVariables.iDpCardGrid4:
						component = getGridActivas;
						currentId = getGridId();
						break;
					case rdhi.globalVariables.iDpCardGrid5:
						component = getGridRechazadas;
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
								originalMsg: rdhi.globalVariables.formOrGrid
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
							rdhi.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
							front.globalVariables.formOrGrid = vpItem.attributes.originalMsg;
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