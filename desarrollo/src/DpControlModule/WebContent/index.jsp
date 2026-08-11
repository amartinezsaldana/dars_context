<%@ page import="utilities.Utiles,servlets.ADActionCheckOwnPwdServlet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<link rel="icon" href="./images/branding/favicon.ico" />
	<title><%=Utiles.readConfig("NombreApp")%></title>
	
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
	<!-- ---------------------------------------------------------------------------------------------------------------------->
	<!-- Definitions for extJS 5.0.0 ------------------------------------------------------------------------------------------>
	<!-- ---------------------------------------------------------------------------------------------------------------------->
	
	<!-- framework -->
	<script type="text/javascript" src="Ext/ext-all.js"></script>
	
	<!-- The default theme -->
	<!-- Descomentar para poner el estilo clasico -->
	<!-- <script type="text/javascript" src="Ext/ext-theme-classic/ext-theme-classic.js?ver=1.0"></script> -->
	<!-- <link rel="stylesheet" type="text/css" href="Ext/ext-theme-classic/resources/ext-theme-classic-all.css?ver=1.0"> -->
	<script type="text/javascript" src="Ext/ext-theme-neptune/ext-theme-neptune.js?ver=1.0"></script>
	<!-- <link rel="stylesheet" type="text/css" href="Ext/ext-theme-neptune/resources/ext-theme-neptune-all.css?ver=1.0"> -->
	<link rel="stylesheet" type="text/css" href="<%=Utiles.getCssColor(Utiles.readConfig("Color", "DwmsConfig"),"Ext/ext-theme-neptune/resources/")%>"> 
	
	<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
	<!-- <script type="text/javascript" src="extjs-5.0.0/ext-all-debug.js"></script> -->
	
	<!-- language -->
	<script type="text/javascript" src="Ext/ext-locale/ext-locale-es.js?ver=1.0"></script>
	
	<!-- ---------------------------------------------------------------------------------------------------------------------->
	<!-- Definicion de variables globales de I+D -->
	<script type="text/javascript">	var NombreApp ='<%=Utiles.readConfig("NombreApp")%>'</script>
	<script type="text/javascript">	var VersionApp ='<%=Utiles.readConfig("VersionApp")%>'</script>
	<script type="text/javascript">	var BuildVersionApp ='<%=Utiles.readConfig("BuildVersionApp")%>'</script>
	
	
	<!-- ---------------------------------------------------------------------------------------------------------------------->
	
	<!-- Clases CSS -->
	<link rel="stylesheet" type="text/css" href="css/style.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
	
	<!-- Definicion de clases de I+D -->
	<script type="text/javascript" src="javascriptSrc/dp.utils.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	<script type="text/javascript" src="javascriptSrc/dp.messages.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	<script type="text/javascript" src="javascriptSrc/dp.audit.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	<script type="text/javascript" src="javascriptSrc/dp.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	<script type="text/javascript" src="javascriptSrc/dp.roleselection.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	<script type="text/javascript" src="javascriptSrc/dp.login.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	<script type="text/javascript" src="javascriptSrc/dp.navigation.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	<script type="text/javascript" src="javascriptSrc/dp.tabpanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
	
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
		Ext.ns('dp');
		
		//Para poder usar las variables globales definidas en rdhi.globalVariables
		Ext.ns('dp.globalVariables');

		/*Constante numerica del valor 1 para comparar el numero de roles de usuario */
		dp.globalVariables.uno = 1;
		
		dp.globalVariables.loginUrl = '<%=Utiles.readConfig("LoginUrl")%>';
		
		dpViewport = Ext.create('Ext.container.Viewport', {
			id:'dpViewport',
	        layout:'border',
	        autoScroll: false,
			items: [dp.navigation,dp.mainpanel]
	    });
		/*Constantes de las acciones de login y logout para auditoria*/
		Ext.ns('dp.audit.actions');
		dp.audit.actions.authentication = 1;
		dp.audit.actions.disconnect = 2;
		
		/*Variable para almacenar el codigo de grupo del usuario conectado y usarlo para la auditoria*/
		dp.globalVariables.codGrupo= '';
		/*Variables para almacenar los datos del AD del usuario de la BBDD*/
		dp.globalVariables.adHierarchyNodeId = null; 
		dp.globalVariables.adHierarchyNodeCode= null;

		/*Variable que usaremos para controlar cuando se debe refrescar la sesion */
		dp.globalVariables.sessionTimer = 0;
		/*Delay del delayed task en milisegundos*/
		dp.globalVariables.delay = 60000;
		dp.globalVariables.maxTime = <%=Utiles.readConfig("maxSessionTimer", "DwmsConfig")%>;

		/*Variable para controlar los dias a partir de los que se avisa al usuario de cambiar la pass*/
		dp.globalVariables.passwordDays = <%=Utiles.readConfig("passwordDays")%>;
		
		//Definicion NS de acciones de usuario
		Ext.ns('ad');
		Ext.ns('ad.actionVariables');
		
		ad.actionVariables.AdminUserCambiarPropioPwd = false;
		//ad.actionVariables.AdminUserCambiarPwd
		
		/*Tarea de Ext.js que se ejecutara cada cierto tiempo*/
		dp.task = new Ext.util.DelayedTask(function() {
			dp.globalVariables.sessionTimer++;
			dp.task.delay(dp.globalVariables.delay);
		});
		//Ejecutamos e iniciamos el task
		dp.initialiceSessionTimer();
		
		/* Realizamos las acciones relacionadas con el login*/
		dpInitialLoginLoad();
		
		/* Es necesaria una comunicacion mediante mensaje para los casos en los que los iframes contendran varios cards, 
		 * estos mensajes funcionaran a modo de ACK y nos indicaran que la pestaNa ya esta lista para enviarle la primera pestaNa a abrir*/
		/* Creamos un listener para que escuche eventos
		 * Create IE + others compatible event handler*/
	    eventMethod = window.addEventListener ? "addEventListener" : "attachEvent";
	    eventer = window[eventMethod];
	    messageEvent = eventMethod == "attachEvent" ? "onmessage" : "message";
	    
	    listenerReady = function(ev) {
	    	var res = JSON.parse(ev.data);
	    	if(res.status == "ready"){
	    		var activeFrame = dp.framedpanel.getLayout().getActiveItem();
	    		var activeTab = dp.tabpanel.getActiveTab();
	    		if((activeFrame.attributes.URL_Iframe == res.origin) && (activeTab.attributes.URL_Iframe == res.origin)){
	    			dp.fnSendMsgToIframe(dp.fnGetIframePanelId(activeFrame),activeFrame.attributes.URL_Iframe,'open',activeTab.attributes.MSG_Iframe);
	    		}
	    	}
	    	/*Si recibimos el mensaje de refreshSession, consultaremos si tenemos sesion y en caso
	    	de no haberla se procedera a hacer logOut y mostrar la ventana de sesion expirada*/
	    	else if(res.status == "refreshSession"){
    			if(dp.globalVariables.sessionTimer >=(dp.globalVariables.maxTime)){
	   				//Inicializamos el contador
	   				dp.initialiceSessionTimer();
	    			Ext.Ajax.request({
	    				url: 'CheckLiveSession',
	    				success: function(sessionResponse) {
	    					try{
	    						var jsoSession = JSON.parse(sessionResponse.responseText);
		    					if(jsoSession.success){
									var frames = dp.framedpanel.query('[attributes]');
									
		    						//Actualizamos la sesion de cada IFrame.
									Ext.each(frames, function (item, index, allItems) {
										dp.fnSendMsgToIframe(dp.fnGetIframePanelId(item),item.attributes.URL_Iframe,"refreshSession",item.attributes.MSG_Iframe);
									});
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

		eventer(messageEvent, listenerReady, false);
			   
	});
	
	</script>

</head>
<body>

</body>
</html>