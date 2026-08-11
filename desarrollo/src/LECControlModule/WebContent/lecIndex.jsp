<%@ page import="utilities.Utiles,java.lang.reflect.Field,managers.UserSessionMgr, utilities.constants.ADConstants, managers.UsersControlMgr"%>
<%@ page import="managers.UsersHiMgr"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
	/*Iniciamos los datos del usuario conectado*/
	UserSessionMgr.initUserSession(request);
%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<!-- así indicamos el doctype = html5 -->
<html>
<head>
<!-- <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1"> -->
<title>Lecrim</title>
<meta http-equiv='cache-control' content='no-cache'>
<meta http-equiv='expires' content='0'>
<meta http-equiv='pragma' content='no-cache'>
<meta http-equiv="X-UA-Compatible" content="IE=8" />
<!-- <meta http-equiv="X-UA-Compatible" content="IE=edge"> -->
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">

<!-- Framework -->
<script type="text/javascript" src="ExtJs/build/ext-all.js?ver=1.0"></script>
<script type="text/javascript"
	src="ExtJs/build/packages/ux/classic/ux.js?ver=1.0"></script>

<!-- Default Theme (Neptune) -->
<link rel="stylesheet" type="text/css"
	href="ExtJs/build/classic/theme-neptune/resources/theme-neptune-all.css?ver=1.0">
 -->
<link rel="stylesheet" type="text/css"
	href="ExtJs/build/classic/theme-neptune/resources/theme-neptune-all_VARIABLE.css?ver=1.0">
<script type="text/javascript"
	src="ExtJs/build/classic/theme-neptune/theme-neptune.js?ver=1.0"></script>

<!-- Language -->
<script type="text/javascript"
	src="ExtJs/build/classic/locale/locale-es.js?ver=1.0"></script>

<!-- Font Awesome -->
<script type="text/javascript"
	src="ExtJs/build/packages/font-awesome/font-awesome.js?ver=1.0"></script>
<link rel="stylesheet" type="text/css"
	href="ExtJs/build/packages/font-awesome/resources/font-awesome-all.css?ver=1.0">

<!-- Font Pictos -->
<script type="text/javascript"
	src="ExtJs/build/packages/font-pictos/font-pictos.js?ver=1.0"></script>
<link rel="stylesheet" type="text/css"
	href="ExtJs/build/packages/font-pictos/resources/font-pictos-all.css?ver=1.0">

<!-- css -->
<!-- 
<link rel="stylesheet" type="text/css"
	href="css/dars/FrontCore/fc.neptune.custom.css?ver=1.0">
-->
<link rel="stylesheet" type="text/css"
	href="css/dars/FrontCore/fc.neptune.custom_VARIABLE.css?ver=1.0">
<link rel="stylesheet" type="text/css"
	href="css/dars/FrontCore/fc.icons.css?ver=1.0">
	
<!-- Configuracion FrontCore -->
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/config/fc.namespaces.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/config/fc.constants.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/config/fc.multilanguage.js?ver=1.0"></script>
	
<!-- LEC -->
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/config/lec.namespaces.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/config/lec.constants.js?ver=1.0"></script>	

<script type="text/javascript">
	/* Sera necesario mover estas variables al FrontCore */
	fc.language = 'es';
	fc.globalVariables.LECRIM_MODULE = 9;
	fc.globalVariables.OFICIOS_MODULE = 10;
	
	fc.globalVariables.connectedUser = '<%=UserSessionMgr.getUserName(request)%>';	
</script>

<!-- FrontEnd Core -->
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/utils/fc.utils.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/model/fc.models.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/view/component/fc.filters.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/control/form/fc.vtypes.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/store/fc.stores.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/view/component/fc.combos.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/view/form/fc.forms.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/view/grid/fc.grids.js?ver=1.0"></script>
	

<script type="text/javascript">
	lec.globalVariables.color = '<%=Utiles.readConfig("Color", "DwmsConfig")%>';
</script>

<!-- oficios -->
<script type="text/javascript"
	src="javaScriptSrc/dars/Oficios/view/form/ofi.forms.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/Oficios/control/form/ofi.form.functions.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/Oficios/config/ofi.constants.js?ver=1.0"></script>

<!-- DATOS -->
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/model/lec.models.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/store/lec.stores.js?ver=1.0"></script>

<!-- FUNCIONES GENERICAS -->	
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/control/lec.functions.js?ver=1.0"></script>	
	
<!-- GRID -->
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/view/grid/lec.grid.columns.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/view/grid/lec.grids.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/control/grid/lec.grid.functions.js?ver=1.0"></script>

<!-- FORM -->
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/view/form/lec.form.fields.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/control/form/lec.form.functions.js?ver=1.0"></script>
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/view/form/lec.forms.js?ver=1.0"></script>
	
<!-- COLOR -->
<script type="text/javascript"
	src="javaScriptSrc/dars/LEC/config/lec.colors.js?ver=1.0"></script>
	
<!-- SESSION -->
<script type="text/javascript"
	src="javaScriptSrc/dars/FrontCore/utils/fc.session.js?ver=1.0"></script>

<!-- Codigo a ejecutar cuando toda la carga de recursos ha sido satisfactoria -->
<script type="text/javascript">
//App.load();
Ext.onReady(function(){
	fc.language = 'es';
	
	/*Variables con el valor del tipo de ventana de informacion disponible*/
	fc.globalVariables.INFO='info';
	fc.globalVariables.WARNING='warning';
	fc.globalVariables.ERROR='error';
	fc.globalVariables.QUESTION='question';
	
	
	//TODO a futuro buscar la manera de reemplazar la necesidad de esta configuracion
	lec.globalVariables.organizacion = '<%=Utiles.readConfig("organization", "DwmsConfig")%>';
	lec.globalVariables.adHierarchyNodeId = '<%=UserSessionMgr.getUserHNodeId(request)%>'; 
	lec.globalVariables.adHierarchyNodeCode = '<%=UserSessionMgr.getUserHNodeCode(request)%>';
	
	// Init the singleton.  Any tag-based quick tips will start working.
	Ext.tip.QuickTipManager.init();
	
	/* CONFIGURAMOS EL 'timeout' EN LOS REQUEST DE AJAX */
	//Ext.Ajax.timeout = 90000;
	Ext.Ajax.setTimeout(60000);
	
	/* CONSTANTES */
	/* Así conseguimos Anchura y Altura, independientemente del explorador que utilicemos */
	WINDOW_HEIGHT = window.innerHeight || document.documentElement.clientHeight || document.body.clientHeight;
	WINDOW_WIDTH = window.innerWidth || document.documentElement.clientWidth || document.body.clientWidth;
	
	TABPANEL_TITLE_BAR_HEIGHT = 23; //altura de la barra de titulo de una pestaña
	
	//Se añade la varaible global para el id de usuario
	lec.globalVariables.UserTypeName = '<%=UserSessionMgr.getUserRoleName(request)%>';
	//front.globalVariables.userRoleName =  lec.globalVariables.UserTypeName;
	//Organizacion donde ha sido desplegada la aplicacion.
<%-- 	lec.globalVariables.organization = '<%=Utiles.readConfig("organization", "DwmsConfig")%>'; --%>
	
	//Variables de altura y anchura
	lec.globalVariables.windowsWidth = WINDOW_WIDTH;
	lec.globalVariables.windowsHeight = WINDOW_HEIGHT;
	//front.globalVariables.windowsHeight = lec.globalVariables.windowsHeight;
	
	
	/*************************************/
	lec.globalVariables.formOrGrid ='_';
	//front.globalVariables.formOrGrid = lec.globalVariables.formOrGrid;	
	
<%-- 	ad.actionVariables.MJVerComboSistema = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_COMBO_SISTEMA, request)%>; --%>
<%-- 	ad.actionVariables.MJVerNumRefInt = <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_MJ_VISUALIZAR_NUM_REF_INTERNA, request)%>; --%>
<%-- 	ad.actionVariables.GrupoUtilizaJerarquia =  <%=UsersHiMgr.canUserRoleDoAction(ADConstants.ADActionUtilizarJerarquia, request)%>; --%>
	
	lec.globalVariables.iDpCardActionOpen='open';
	lec.globalVariables.iDpCardActionClose='close';
	lec.globalVariables.iDpCardActionRefresh='refreshSession';

	/******************************************************************************************/
	/**************************Variables para la integracion con DP****************************/
	/******************************************************************************************/
	lec.globalVariables.CreateForm='lecCreateForm';
	lec.globalVariables.GridAll='lecGridAll';
	lec.globalVariables.GridOpen='lecGridOpen';
	lec.globalVariables.GridConfirm='lecGridConfirm';
	lec.globalVariables.GridReject='lecGridReject';
	lec.globalVariables.GridClose='lecGridClose';
	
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
	
	lecViewport = Ext.create('Ext.container.Viewport', {
		id:'lecViewport',
        layout:'card',
        autoScroll: false,
		items: []
    });
	
	//Creamos un listener para que escuche eventos
	// Create IE + others compatible event handler
    eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
    eventer = window[eventMethod];
    messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
    
    listenerLEC = function(ev) {
    	var res= JSON.parse(ev.data);
    	//Variable par almacenar la funciona a ejecutar para la creacion del componente.
		var component = "";
    	if(res.action){
    		lec.globalVariables.formOrGrid ='_'+res.msg;
    		//front.globalVariables.formOrGrid = '_'+res.msg;
				switch (res.msg) {
					case lec.globalVariables.CreateForm:
						component = lec.getForm();
						break;
					case lec.globalVariables.GridAll:
						component = initLecRequestsGrid(false);
						break;
					case lec.globalVariables.GridOpen:
						component = initLecRequestsGrid(Ext.create('fc.listFilter', {
							property: 'LC003_HI_STATE_ID',
							operator: 'IN',
							value: lec.hiStates.sentToAdmin+","+lec.hiStates.seenByAdmin
						}));
						break;
					case lec.globalVariables.GridConfirm:
						component = initLecRequestsGrid(Ext.create('fc.numFilter', {
							property: 'LC003_HI_STATE_ID',
							operator: '=',
							value: lec.hiStates.confirmed
						}));
						break;
					case lec.globalVariables.GridReject:
						component = initLecRequestsGrid(Ext.create('fc.numFilter', {
							property: 'LC003_HI_STATE_ID',
							operator: '=',
							value: lec.hiStates.rejected
						}));
						break;
					case lec.globalVariables.GridClose:
						component = initLecRequestsGrid(Ext.create('fc.numFilter', {
							property: 'LC003_HI_STATE_ID',
							operator: '=',
							value: lec.hiStates.closed
						}));
						break;
					default:
						//Ext.create(,{});						
						break;
					}
				
				//currentId = 'viewport_'+component.id;
				currentId = 'viewport_'+component.itemId;
				
				if(res.action == lec.globalVariables.iDpCardActionOpen){
					if (!lecViewport.getComponent(currentId)) {
						lecViewport.add({
							id: currentId,
							layout:'fit',
							attributes:{
								originalMsg: lec.globalVariables.formOrGrid
							},
							items:[
								component
							]});
						
					}
					if(lecViewport.getLayout().getActiveItem().id != currentId){
						lecViewport.getLayout().setActiveItem(currentId);
					}
	
				}else if(res.action == lec.globalVariables.iDpCardActionClose){
					lecViewport.items.each(function(vpItem, index, totalCount){
						if(vpItem.id != currentId){
							lecViewport.getLayout().setActiveItem(vpItem.id);
							lec.globalVariables.formOrGrid = vpItem.attributes.originalMsg;							
						}
					});
					lecViewport.remove(currentId,true);
					
				}else if(res.action == lec.globalVariables.iDpCardActionRefresh){
					//TODO
					//lec.checkSession();
   				}
    		}

		};

		
	eventer(messageEvent, listenerLEC, false);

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
