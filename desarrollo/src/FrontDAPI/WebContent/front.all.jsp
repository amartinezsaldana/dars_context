<%@ page import="utilities.Utiles,java.lang.reflect.Field,managers.UserSessionMgr"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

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
<script type="text/javascript" src="/FrontDAPI/Ext/ext-all.js"></script>

<!-- The default theme -->
<!-- Descomentar para poner el estilo clasico -->
<!-- <script type="text/javascript" src="/FrontDAPI/Ext/ext-theme-classic/ext-theme-classic.js?ver=1.0"></script> -->
<!-- <link rel="stylesheet" type="text/css" href="/FrontDAPI/Ext/ext-theme-classic/resources/ext-theme-classic-all.css?ver=1.0"> -->
<script type="text/javascript" src="/FrontDAPI/Ext/ext-theme-neptune/ext-theme-neptune.js?ver=1.0"></script>
<!-- <link rel="stylesheet" type="text/css" href="/FrontDAPI/Ext/ext-theme-neptune/resources/ext-theme-neptune-all.css?ver=1.0"> -->
<link rel="stylesheet" type="text/css" href="<%=Utiles.getCssColor(Utiles.readConfig("Color", "DwmsConfig"),"/FrontDAPI/Ext/ext-theme-neptune/resources/")%>">

<!-- ext-all-debug.js => Descomentar por si se quiere revisar codigo ExtJS -->
<!-- <script type="text/javascript" src="/FrontDAPI/Ext/ext-all-debug.js"></script> -->

<!-- language -->
<script type="text/javascript" src="/FrontDAPI/Ext/ext-locale/ext-locale-es.js?ver=1.0"></script>

<!-- polyfills -->
<!-- promesas -->
<script src="/FrontDAPI/polyfill/es6-promise.js"></script>
<script src="/FrontDAPI/polyfill/es6-promise.auto.js"></script>

<!--  Clase auxiliar -->
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/GlobalAux.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>


<!-- ---------------------------------------------------------------------------------------------------------------------->
<!-- Definicion de clases de I+D -->
<link rel="stylesheet" type="text/css" href="/FrontDAPI/css/front.buttons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="/FrontDAPI/css/front.util.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="/FrontDAPI/css/front.fieldsets<%=Utiles.getFieldSetColor()%>.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="/FrontDAPI/css/front.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="/FrontDAPI/css/dars/DWMS/SI/si.icons.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />
<link rel="stylesheet" type="text/css" href="/FrontDAPI/css/front.text.css?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>" />

<script type="text/javascript">
	Ext.ns('front');
	Ext.ns('sgi');
	Ext.ns('front.globalVariables');
	Ext.ns('front.auditVariables');
	Ext.ns('front.multilanguage.frontDAPI');
	Ext.ns('front.multilanguage.warrantModule');
	Ext.ns('front.multilanguage.hi1ControlModule');

	/* CONFIGURAMOS EL 'timeout' EN LOS REQUEST DE AJAX */
	//Ext.Ajax.timeout = 90000;
	Ext.Ajax.setTimeout('<%=Utiles.readConfig("AjaxTimeout", "DwmsConfig")%>');
	Ext.override(Ext.data.proxy.Ajax, { timeout: '<%=Utiles.readConfig("AjaxTimeout", "DwmsConfig")%>' });
	
	front.language = 'es';
	//Variables de los tipos de proyectos.
	front.auditVariables.SYSTEM_ACCESS = 1;
	front.auditVariables.PREALTA_MODULE = 2;
	front.auditVariables.CD_MODULE = 3;
	front.auditVariables.ILC_MODULE = 4;
	front.auditVariables.WARRANT_MODULE = 5;
	front.auditVariables.LE_MODULE = 6;
	front.auditVariables.USERS_MANAG_MODULE = 7;
	front.auditVariables.SGI_MODULE = 8;
	front.auditVariables.LECRIM_MODULE = 9;
    front.auditVariables.RECEPTION_MODULE = 99;
    
	front.globalVariables.ModuleId;
	front.globalVariables.codGrupo;
	front.globalVariables.connectedUserName;
	front.globalVariables.userRoleName;
	front.globalVariables.rdhiRequestId;
	front.globalVariables.userName;
	
	/*VARIABLES PARA ALMACENAR EL VALOR DE LOS GRUPOS*/
	front.globalVariables.adHierarchyNodeId; /*Id del grupo del usuario de la tabla AD_HIERARCHY_NODE, estos grupos son todos los grupos y nodos del directorio activo.*/ 
	front.globalVariables.adHierarchyNodeCode; /*Cadena del grupo del usuario. OU=....*/
	
	/*Variables con el valor del tipo de ventana de informacion disponible*/
	front.globalVariables.INFO='info';
	front.globalVariables.WARNING='warning';
	front.globalVariables.ERROR='error';
	front.globalVariables.QUESTION='question';
	
	front.globalVariables.formModeCreation='create';
	front.globalVariables.formModeEdit='edit';
	front.globalVariables.formModeView='view'; 
	
	front.globalVariables.formOrGrid;
	front.globalVariables.windowsHeight;
	
	front.globalVariables.organization = '<%=Utiles.readConfig("organization", "DwmsConfig")%>';
	front.globalVariables.ShowCodGrupoCombo  = '<%=Utiles.readConfig("ShowCodGrupoCombo", "DwmsConfig")%>';
	//Tamaño maximo de los adjuntos
	front.globalVariables.maxFileSize = parseInt('<%=Utiles.readConfig("SGI_MAX_FILE_SIZE", "DwmsConfig")%>');
	//variable para saber si el número del mandamiento será númerico o alfanumérico para HI1
	front.globalVariables.numericProcedureNumber = '<%=Utiles.readConfig("numeric_procedure_number", "DwmsConfig")%>';
	front.globalVariables.restrictedCsp = '<%=Utiles.readConfig("restricted_csp", "DwmsConfig")%>';
	front.globalVariables.validatorModifier;

	
	//variable para saber si es gaita(false) o api(true)
	front.globalVariables.isAPI='<%=Utiles.readConfig("API_CONFIGURATION_HI1", "DwmsConfig")%>';
	
	/*Constantes para los Mandamientos*/
	front.globalVariables.warrantStatePendiente = 1;
	front.globalVariables.warrantStatePtePorRechazo = 2;
	front.globalVariables.warrantStateTramitado = 3;
	
	//Estados de las peticiones (RDHI_STATES).
	front.globalVariables.hiStateBorrador=1;
	front.globalVariables.hiStateEditando=2;
	front.globalVariables.hiStatePteValidar=3;
	front.globalVariables.hiStateVistoAdmin=4;
	front.globalVariables.hiStateConfirmado=5;
	front.globalVariables.hiStateRechazado=6;
	front.globalVariables.hiStateEnviado=7;
	front.globalVariables.hiStateCerrado=8;
	front.globalVariables.hiStateCerradoTemporal=9;
	front.globalVariables.hiStateModificacionPtevalidar=10;
	front.globalVariables.hiStateModificacionConfirmada=11;
	front.globalVariables.hiStateModificacionRechazada=12;
	front.globalVariables.hiStateCerradoRechazo=13;
	
	/*Variables globales de INTERCEPTION_CRITERIA para HI1*/
	front.globalVariables.intCriteriaEmail = 524288;
	front.globalVariables.intCriteriaInternet= 1048576;
	front.globalVariables.intCriteriaFijo = 1;
	front.globalVariables.intCriteriaImsi = 2;
	front.globalVariables.intCriteriaImei = 4;
	front.globalVariables.intCriteriaMovil = 8;
	
	/*Variable global para el NETWORK_ID de Email e Internet*/
	front.globalVariables.networkIdEmailAndInternet = 8;
	
	/*Constantes para tipo de documento de HI1*/
	front.globalVariables.hi1FileTypeAlta = 1;
	front.globalVariables.hi1FileTypeProrroga = 2;
	front.globalVariables.hi1FileTypeCese = 3;
	
	//Para definir las acciones del directorio activo
	Ext.ns('ad');
	Ext.ns('ad.actionVariables');
	
	ad.actionVariables.MJConfirmarPetCd = false;
	ad.actionVariables.MJConfirmarPetIlc = false;
	
	ad.actionVariables.MJVerComboSistema = false;
	ad.actionVariables.MJVerNumRefInt = false;
	
	ad.actionVariables.canSeeAdminContent = false;
	
	ad.actionVariables.ILCEnviarComentarioAdmin = false;
	ad.actionVariables.ILCEnviarComentarioCsp = false;
	ad.actionVariables.ILCVerComentarioAdmin = false;
	ad.actionVariables.ILCModificarPrioridadPet = false;
	ad.actionVariables.ILCVerPrioridadPet = false;
	
	ad.actionVariables.CDEnviarComentarioAdmin = false;
	ad.actionVariables.CDEnviarComentarioCsp = false;
	ad.actionVariables.CDVerComentarioAdmin = false;
	ad.actionVariables.CDModificarPrioridadPet = false;
	ad.actionVariables.CDVerPrioridadPet = false;
	ad.actionVariables.CDEditarPet = false;

	ad.actionVariables.GrupoUtilizaJerarquia = false;

	//Variables del directorio activo para el sistema de incidencias.
	ad.actionVariables.ADActionVerMenuCrearIncidenciaSGI = false;
	ad.actionVariables.ADActionCrearIncidenciaCDSGI = false;
	ad.actionVariables.ADActionCrearIncidenciaILCSGI = false;
	ad.actionVariables.ADActionEditIncidenciaSGI = false;
	ad.actionVariables.ADActionRechazarIncidenciaSGI = false;
	ad.actionVariables.ADActionTramitarIncidenciaSGI = false;
	ad.actionVariables.ADActionCerrarIncidenciaSGI = false;
	ad.actionVariables.ADActionVerTodasIncSGI = false;
	ad.actionVariables.ADActionVerIncAbiertasSGI = false;
	ad.actionVariables.ADActionVerIncTramiteSGI = false;
	ad.actionVariables.ADActionVerIncRechazadasSGI = false;
	ad.actionVariables.ADActionVerIncCerradasSGI = false;
	
	//Variables para comprobar si es necesario hacer uso de la funcionalidad de duplicidad de peticiones.
	ad.actionVariables.ADActionCheckReqExists = false;
	ad.actionVariables.ADActionCheckReqExistsHi1 = false;
	//Variables para la funcionalidad de copia de peticiones de un mandamiento
	ad.actionVariables.ADActionCopyWarrantRequests = false;
	//Variables para la funcionalidad de modificacion por rechazo
	ad.actionVariables.ADActionCambioPorRechazoILC = false;
	ad.actionVariables.ADActionRechazarCambioPorRechazoILC = false;
	ad.actionVariables.ADActionConfirmarCambioPorRechazoILC = false;

	//Accion de prealta para generacion a partir del excel.
	ad.actionVariables.ADActionCrearPreAltasExcel = false;
	
	//Variables para funcionalidad de evidencia legal
	ad.actionVariables.ADActionDescargarEL = false;
	
	//Variables para la apertura y cierre de pestanas
	front.globalVariables.iDpCardActionOpen='open';
	front.globalVariables.iDpCardActionClose='close';
	front.globalVariables.iDpCardActionRefresh='refreshSession';
	
	//Inicializacion de la clase auziliar
	GlobalAux();

	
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

</script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.userActionsFunctions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.override.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.constants.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.multilanguage.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.superCombos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.superTimefield.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.static.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.static.combo.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.tabpanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.util.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.functions.utilities.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.dataModels.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/stores/front.stores.parent.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- FrontEnd Core -->
<!-- <script type="text/javascript" -->
<%-- 	src="/FrontDAPI/javascriptSrc/dars/FrontCore/utils/fc.utils.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script> --%>
<script type="text/javascript"
	src="/FrontDAPI/javascriptSrc/dars/FrontCore/model/fc.models.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript"
	src="/FrontDAPI/javascriptSrc/dars/FrontCore/control/form/fc.vtypes.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript"
	src="/FrontDAPI/javascriptSrc/dars/FrontCore/store/fc.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript"
	src="/FrontDAPI/javascriptSrc/dars/FrontCore/view/component/fc.combos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>


<script type="text/javascript" src="/FrontDAPI/javascriptSrc/models/dataRetention/front.dr.models.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/stores/dataRetention/front.dr.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/models/legalIntervention/front.hi1.models.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/stores/legalIntervention/front.ilc.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.combos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.buttons.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.fieldsets.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.inputFieldTypes.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.inputFieldTypes.forms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.messages.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.validators.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.validators.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.panelError.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.rejectPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.panelPDF.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.fileField.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.hi1Functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/front.function.duplicates.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/grid/hia/front.hia.grids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/grid/hi1/front.hi1.grids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/panels/hia/front.dr.custom.tabpanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/panels/hi1/front.hi1.custom.tabpanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.hi1RequestsPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/hi1/front.hi1customForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.hi1TipoPeticionForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.panelPDF.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.hi1PanelForm.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.additionalInfo.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.additionalInfo.form.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.warrant.form.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.warrant.form.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<!-- warrant -->
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/window/warrant/front.warrant.windows.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<!-- warrant -->
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.panel.gridPetitionsPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.drPetitionsGrid.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.drPetitionsGrid.panel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.petition.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.petition.form.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.functions.drPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.functions.ilcPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.customForms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.panel.drPanel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.gridPanelHIA.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.gridPanelHi1.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.audit.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/front.data.audit.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Copia de peticiones -->
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/warrant/front.functions.windows.manager.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/front.functions.common.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/fields/warrant/front.warrant.fields.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/models/hi1/modelHi1Copiar.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/models/warrant/warrantFormDataModel.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/stores/hi1/front.hi1.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/stores/warrant/front.warrant.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/grid/warrant/front.warrant.grids.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/front.functions.copyWarrant.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/grid/front.grid.custom.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/front.functions.DBMgrUtiles.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>


<!--  SGI -->
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/config/si.constants.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/control/window/si.window.fromModule.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/config/si.multilanguage.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/control/si.functions.utils.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/control/form/si.form.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/model/form/si.form.models.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/stores/form/si.form.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/form/si.form.combos.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/form/si.form.formFields.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/form/si.form.fieldsByIncType.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/grid/si.grid.attachGrid.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/form/si.form.forms.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<!-- Movido desde SGIControlModule -->

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/control/si.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/model/grid/si.grid.models.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/stores/grid/si.grid.stores.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/window/si.window.windows.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/grid/si.grid.filters.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/grid/si.grid.columns.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/view/grid/si.grid.incGrid.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/dars/DWMS/SI/control/grid/si.grid.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<!--  SGI -->


<!-- PROMISES Y CORE FUNCTIONS -->
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/hia/front.hia.promises.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/hi1/front.hi1.promises.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/warrant/front.warrant.promises.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>

<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/hia/front.hia.core.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/hi1/front.hi1.core.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<script type="text/javascript" src="/FrontDAPI/javascriptSrc/functions/warrant/front.warrant.core.functions.js?ver=<%=Utiles.readConfig("BuildVersionApp", "DwmsConfig")%>"></script>
<!-- PROMISES Y CORE FUNCTIONS -->