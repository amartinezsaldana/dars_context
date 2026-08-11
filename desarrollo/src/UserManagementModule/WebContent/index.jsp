<%@ page import="utilities.Utiles"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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

<script type="text/javascript" src="javascriptSrc/aum.buttons.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="javascriptSrc/aum.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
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
	
	//formPanelContainer = userReqPanel;
	
	usersViewport = Ext.create('Ext.container.Viewport', {
		id:'UsersViewport',
        layout:'border',
        autoScroll: false,
		items: [userHierarchyPanel,userReqPanel]
    });
});

</script>


</head>
<body>

</body>
</html>