<%@ page import="utilities.Utiles"%>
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

<script type="text/javascript" src="javascriptSrc/rdhi.dataModels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.superCombos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.combos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.buttons.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.fieldsets.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.messages.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.functions.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="javascriptSrc/rdhi.forms.inputFieldTypes.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/rdhi.functions.mainFormPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<!-- <script type="text/javascript" src="javascriptSrc/rdhi.panel.visualizacionPreAlta.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script> -->
<!-- <script type="text/javascript" src="javascriptSrc/rdhi.panel.preAltaGrid.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script> -->
<script type="text/javascript" src="javascriptSrc/preAltas.grids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAltas.panels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/preAltas.windows.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Variables del fichero Configuration.properties -->
<!-- Variable de configuracion del formulario principal para mostrar más o menos campos del filtrado de peticiones del catalogo -->


<!-- Codigo a ejecutar cuando toda la carga de recursos ha sido satisfactoria -->
<script type="text/javascript">

//Definimos el espacio de trabajo rdhi
Ext.ns('rdhi');
	 
//Para poder usar las variables globales definidas en rdhi.globalVariables
Ext.ns('rdhi.globalVariables');
rdhi.globalVariables.rdhiRequestId = 0;
rdhi.globalVariables.rdhiUserTypeName = "";

Ext.onReady(function(){
	
	// Init the singleton.  Any tag-based quick tips will start working.
	Ext.tip.QuickTipManager.init();
	
	/* CONFIGURAMOS EL 'timeout' EN LOS REQUEST DE AJAX */
	Ext.Ajax.timeout = 90000;
	
	/* CONSTANTES */
	/* Así conseguimos Anchura y Altura, independientemente del explorador que utilicemos */
	WINDOW_HEIGHT = window.innerHeight || document.documentElement.clientHeight || document.body.clientHeight;
	WINDOW_WIDTH = window.innerWidth || document.documentElement.clientWidth || document.body.clientWidth;
	
	TABPANEL_TITLE_BAR_HEIGHT = 23; //altura de la barra de titulo de una pestaña
	
	//formPanelContainer = preAltaWin;		
	preAltaWin.show();
	
// 	rdhiViewport = Ext.create('Ext.container.Viewport', {
// 		id:'rdhiViewport',
//         layout:'border',
//         autoScroll: false,
// 		items: [formPanelContainer]
//     });

    eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
    eventer = window[eventMethod];
    messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
	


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