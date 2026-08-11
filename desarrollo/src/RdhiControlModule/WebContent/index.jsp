<%@ page import="utilities.Utiles,java.lang.reflect.Field"%>
<%
String idStr = request.getParameter("id");
int id;

if((idStr == null) || (idStr.equals("")))
	id = 0;
else
    id = Integer.parseInt(idStr);

//Comprobamos si tenemos que cargar el formulario o el grid. 0 para cargar el formulario
String formOrGridStr = request.getParameter("formOrGrid");
int formOrGrid;
if((formOrGridStr == null) || (formOrGridStr.equals("")))
	formOrGrid = 0;
else
	formOrGrid = Integer.parseInt(formOrGridStr);

//Recuperamos del contexto de SILC el atributo SILCUSER, que contiene el bean del usuario validado para obtener el id de tipo de usuario
ServletContext callingContext = getServletContext().getContext("/SILC");  
Object usuarioSilc = callingContext.getAttribute("SILCUSER");
int silcUserTypeId = 0;

if(usuarioSilc!=null) //Esto implica que ha habido conexion desde SILC
{
	//Obtenemos el campo ID_TIPO_USUARIO
	Field silcUserTypeIdField = usuarioSilc.getClass().getDeclaredField("ID_TIPO_USUARIO");
	
	//Es necesario ya que los atributos de la clase Usuario.java de SILC son privados
	silcUserTypeIdField.setAccessible(true);
	
	//Convertimos a int el atributo
	silcUserTypeId = (Integer) silcUserTypeIdField.get(usuarioSilc);  
}
%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>  <!-- así indicamos el doctype = html5 -->
<html>
<head>
<!-- <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1"> -->
<title>RDHI</title>
<meta http-equiv='cache-control' content='no-cache'>
<meta http-equiv='expires' content='0'>
<meta http-equiv='pragma' content='no-cache'>
<meta http-equiv="X-UA-Compatible" content="IE=8" />
<!-- <meta http-equiv="X-UA-Compatible" content="IE=edge"> -->
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">

<!-- ---------------------------------------------------------------------------------------------------------------------->
<!-- Definitions for extJS 4.0.7 ------------------------------------------------------------------------------------------>
<!-- ---------------------------------------------------------------------------------------------------------------------->

<!-- The default theme -->
<!-- <link rel="stylesheet" type="text/css" href="extjs-4.0.7/resources/css/ext-all.css?ver=1.0"> -->

<!-- framework -->
<!-- <script type="text/javascript" src="extjs-4.0.7/ext-all.js"></script> -->

<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
<!-- <script type="text/javascript" src="extjs-4.0.7/ext-all-debug.js"></script> -->

<!-- language -->
<!-- <script type="text/javascript" src="extjs-4.0.7/locale/ext-lang-es.js?ver=1.0"></script> -->

<!-- ---------------------------------------------------------------------------------------------------------------------->
<!-- Definitions for extJS 4.2.2 ------------------------------------------------------------------------------------------>
<!-- ---------------------------------------------------------------------------------------------------------------------->

<!-- The default theme -->
<!-- Descomentar para poner el estilo clasico -->
<!-- <link rel="stylesheet" type="text/css" href="extjs-4.2.2/resources/css/ext-all.css?ver=1.0"> -->
<!-- <link rel="stylesheet" type="text/css" href="extjs-4.2.2/resources/css/ext-all-neptune.css?ver=1.0"> -->

<!-- framework -->
<!-- <script type="text/javascript" src="extjs-4.2.2/ext-all.js"></script> -->

<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
<!-- <script type="text/javascript" src="extjs-4.2.2/ext-all-debug.js"></script> -->

<!-- language -->
<!-- <script type="text/javascript" src="extjs-4.2.2/locale/ext-lang-es.js?ver=1.0"></script> -->

<!-- ---------------------------------------------------------------------------------------------------------------------->
<!-- Definitions for extJS 5.0.0 ------------------------------------------------------------------------------------------>
<!-- ---------------------------------------------------------------------------------------------------------------------->

<!-- framework -->
<script type="text/javascript" src="extjs-5.0.0/ext-all.js"></script>

<!-- The default theme -->
<!-- Descomentar para poner el estilo clasico -->
<!-- <script type="text/javascript" src="extjs-5.0.0/ext-theme-classic/ext-theme-classic.js?ver=1.0"></script> -->
<!-- <link rel="stylesheet" type="text/css" href="extjs-5.0.0/ext-theme-classic/resources/ext-theme-classic-all.css?ver=1.0"> -->
<script type="text/javascript" src="extjs-5.0.0/ext-theme-neptune/ext-theme-neptune.js?ver=1.0"></script>
<link rel="stylesheet" type="text/css" href="<%=Utiles.getCssColor(Utiles.readConfig("Color", "DwmsConfig"),"extjs-5.0.0/ext-theme-neptune/resources/")%>">

<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
<!-- <script type="text/javascript" src="extjs-5.0.0/ext-all-debug.js"></script> -->

<!-- language -->
<script type="text/javascript" src="extjs-5.0.0/ext-locale/ext-locale-es.js?ver=1.0"></script>

<!-- ---------------------------------------------------------------------------------------------------------------------->

<!-- ---------------------------------------------------------------------------------------------------------------------->
<!-- Definitions for extJS 5.0.1 ------------------------------------------------------------------------------------------>
<!-- ---------------------------------------------------------------------------------------------------------------------->

<!-- framework -->
<!-- <script type="text/javascript" src="extjs-5.0.1/ext-all.js"></script> -->

<!-- The default theme -->
<!-- Descomentar para poner el estilo clasico -->
<!-- <script type="text/javascript" src="extjs-5.0.1/ext-theme-classic/ext-theme-classic.js?ver=1.0"></script> -->
<!-- <link rel="stylesheet" type="text/css" href="extjs-5.0.1/ext-theme-classic/resources/ext-theme-classic-all.css?ver=1.0"> -->
<!-- <script type="text/javascript" src="extjs-5.0.1/ext-theme-neptune/ext-theme-neptune.js?ver=1.0"></script> -->
<!-- <link rel="stylesheet" type="text/css" href="extjs-5.0.1/ext-theme-neptune/resources/ext-theme-neptune-all.css?ver=1.0"> -->

<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
<!-- <script type="text/javascript" src="extjs-5.0.1/ext-all-debug.js"></script> -->

<!-- language -->
<!-- <script type="text/javascript" src="extjs-5.0.1/ext-locale/ext-locale-es.js?ver=1.0"></script> -->

<!-- ---------------------------------------------------------------------------------------------------------------------->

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
<script type="text/javascript" src="javascriptSrc/rdhi.fieldsets.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.messages.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.util.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.audit.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.multiRequestRDWindows.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.multiNewRequests.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.multiRequestADWindows.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.multiRequestsWAD.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.windows.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.forms.inputFieldTypes.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.panel.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.panel.gridPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.panel.gridCustom.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>


<!-- js que contiene las definiciones de los distintos grids -->
<script type="text/javascript" src="javascriptSrc/rdhi.customGrids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- js que contiene las definiciones de los distintos formularios -->
<script type="text/javascript" src="javascriptSrc/rdhi.customForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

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
	//Se añade la variable global para el id de usuario
	rdhi.globalVariables.rdhiUserTypeName = <%=silcUserTypeId%>;
	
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
	
	/**Rol de Usuario hardcodeado para pruebas*/
	rdhi.globalVariables.userRoleId = 4; /*1 = admin, 4 = operador*/
	
	/**Variable utilizada para formar el Id de los grid y cada uno de sus 
	 componentes de forma dinamica*/ 
	rdhi.globalVariables.formOrGrid ='_'+<%=formOrGrid%>;
	front.globalVariables.formOrGrid = rdhi.globalVariables.formOrGrid;
	
	//Necesario para que los combos en cascada funcionen bien y no se queden con el valor filtrado anteriormente
// 	Ext.override(Ext.LoadMask, {
// 	    onHide: function() {
// 	         this.callParent();
// 	    }
// 	});
		
	if (<%=formOrGrid%> == 0)
	{
		//Añadir la variable global a rdhi.globalVariables para el id de la peticion
		front.globalVariables.rdhiRequestId = <%=id%>;
		formPanelContainer = getMainForm();		
	}
	else if (<%=formOrGrid%> == 1)
	{

		formPanelContainer = getGridOperator();
		//Creamos un listener para que escuche eventos
		// Create IE + others compatible event handler
        eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
        eventer = window[eventMethod];
        messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
        
        listenerReload = function(ev) {
        	if (ev.data == rdhi.globalVariables.rdhiGridReloadValidator)
    		{
        		//Solo se recarga el grid si el contenido del mensaje coincide con los definidos en las variables
        		rdhiGrid.getStore().load();
     		}
        };
        
        eventer(messageEvent,listenerReload,false);	
	}
	else if (<%=formOrGrid%> == 2)
	{

		formPanelContainer = getGridStateSentAdmin();
		
		//Creamos un listener para que escuche eventos
		// Create IE + others compatible event handler
        eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
        eventer = window[eventMethod];
        messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
        
        listenerReload = function(ev) {
        	if (ev.data == rdhi.globalVariables.rdhiGridReloadValidator)
    		{
        		//Solo se recarga el grid si el contenido del mensaje coincide con los definidos en las variables
        		rdhiGridStateSentAdmin.getStore().load();
    		}
        };
        
        eventer(messageEvent,listenerReload,false);	
	}
	else if (<%=formOrGrid%> == 3)
	{
		
		formPanelContainer = getGridSentCSPOperator();
		
		//Creamos un listener para que escuche eventos
		// Create IE + others compatible event handler
        eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
        eventer = window[eventMethod];
        messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
        
        listenerReload = function(ev) {
        	if (ev.data == rdhi.globalVariables.rdhiGridReloadValidator)
    		{
        		//Solo se recarga el grid si el contenido del mensaje coincide con los definidos en las variables
        		rdhiGridStateSentCSP.getStore().load();
    		}
        };
        
        eventer(messageEvent,listenerReload,false);	
	}
	else if (<%=formOrGrid%> == 4)
	{
		
		formPanelContainer = getGridAdmin();
		
		//Creamos un listener para que escuche eventos
		// Create IE + others compatible event handler
        eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
        eventer = window[eventMethod];
        messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
        
        listenerReload = function(ev) {
        	if (ev.data == rdhi.globalVariables.rdhiGridReloadValidator)
    		{
        		//Solo se recarga el grid si el contenido del mensaje coincide con los definidos en las variables
        		console.log(4);
        		rdhiGridAdminDefault.getStore().load();
    		}
        };
        
        eventer(messageEvent,listenerReload,false);	
	}
	else if (<%=formOrGrid%> == 5)
	{	
		formPanelContainer = getGridStatePendingAdmin();
		
		//Creamos un listener para que escuche eventos
		// Create IE + others compatible event handler
        eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
        eventer = window[eventMethod];
        messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
        
        listenerReload = function(ev) {
        	if (ev.data == rdhi.globalVariables.rdhiGridReloadValidator)
    		{
        		//Solo se recarga el grid si el contenido del mensaje coincide con los definidos en las variables
        		rdhiGridStatPending.getStore().load();
    		}
        };
        
        eventer(messageEvent,listenerReload,false);	
	}
	else if (<%=formOrGrid%> == 6)
	{
		formPanelContainer = getGridStateConfirmed();
		
		//Creamos un listener para que escuche eventos
		// Create IE + others compatible event handler
        eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
        eventer = window[eventMethod];
        messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
        
        listenerReload = function(ev) {
        	if (ev.data == rdhi.globalVariables.rdhiGridReloadValidator)
    		{
        		//Solo se recarga el grid si el contenido del mensaje coincide con los definidos en las variables
        		rdhiGridStateConfirmed.getStore().load();
    		}
        };
        
        eventer(messageEvent,listenerReload,false);	
	}
	else if (<%=formOrGrid%> == 7)
	{
		formPanelContainer = getGridSentCSPAdmin();
		
		//Creamos un listener para que escuche eventos
		// Create IE + others compatible event handler
        eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
        eventer = window[eventMethod];
        messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
        
        listenerReload = function(ev) {
        	if (ev.data == rdhi.globalVariables.rdhiGridReloadValidator)
    		{
        		//Solo se recarga el grid si el contenido del mensaje coincide con los definidos en las variables
        		rdhiGridStateSentCSPAdmin.getStore().load();
    		}
        };
        
        eventer(messageEvent,listenerReload,false);	
	}

	
	rdhiViewport = Ext.create('Ext.container.Viewport', {
		id:'rdhiViewport',
        layout:'border',
        autoScroll: false,
		items: [formPanelContainer]
    });
		   
});

</script>


</head>
<body>

</body>
</html>