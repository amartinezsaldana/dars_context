package utilities.constants;

public class ADConstants {
	/*******************************************************************************************/
	/***********Constante que nos permitira saber si un grupo del AD es un rol en DWMS**********/
	/*******************************************************************************************/
	public static final String ADIsRol = "ADIsRol";

	/*******************************************************************************************/
	/*************************Constante que nos indicara el nivel de la OU**********************/
	/*******************************************************************************************/
	public static final String ADNivelOU = "ADNivelOU";
	
	/*******************************************************************************************/
	/********************Constantes que nos indicaran el/los codigo de grupo********************/
	/*******************************************************************************************/
	public static final String ADCodGrupo = "ADCodGrupo";
	public static final String ADCodGrupoList = "aDCodGrupoList";

	/*******************************************************************************************/
	/**Constante que nos permitira saber si un grupo utiliza la Jerarqu�a o la lista de grupos**/
	/*******************************************************************************************/
	public static final String ADActionUtilizarJerarquia = "ADActionUtilizarJerarquia";

	/*******************************************************************************************/
	/*************************Constante que nos indicara el codigo de grupo*********************/
	/*******************************************************************************************/
	public static final String ADLeaIdOU = "ADLeaIdOU";
	
	/*******************************************************************************************/
	/********Constante de atributos pre-definidos del directorio activo********/
	/*******************************************************************************************/
	public static final String ADMemberOf = "memberOf";
	public static final String ADDn = "distinguishedName";
	public static final String ADSn = "sn";
	public static final String ADCn = "cn";
	public static final String ADName = "name";
	public static final String sAMAccountName = "sAMAccountName";
	public static final String ADPwdLastSet = "pwdLastSet";
	public static final String ADPwdMaxAge = "maxPwdAge";
	
	/*******************************************************************************************/
	/*** CONSTANTES PARA LOS ATRIBUTOS DEFINIDOS EN BBDD PARA LAS ACCIONES ****/
	/*******************************************************************************************/
	/**********************/
	/********* MJ *********/
	/**********************/
	public static final String ACC_ROL_MJ_ANADIR_PET_CD = "ADActionAnadirPetCdMJ";
	public static final String ACC_ROL_MJ_ANADIR_PET_ILC = "ADActionAnadirPetIlcMJ";
	public static final String ACC_ROL_MJ_CONFIRMAR_PET_CD = "ADActionConfirmarPetCD";
	public static final String ACC_ROL_MJ_CONFIRMAR_PET_ILC = "ADActionConfirmarPetILC";
	public static final String ACC_ROL_MJ_EDITAR = "ADActionEditarMJ";
	public static final String ACC_ROL_MJ_MARCAR_MJ_ORIGINAL = "ADActionMarcarMJOriginal";
	public static final String ACC_ROL_MJ_RECHAZAR_PET_CD = "ADActionRechazarPetCD";
	public static final String ACC_ROL_MJ_RECHAZAR_PET_ILC = "ADActionRechazarPetILC";
	public static final String ACC_ROL_MJ_VER_PENDIENTES = "ADActionVerPendientesMJ";
	public static final String ACC_ROL_MJ_VER_TRAMITADOS = "ADActionVerTramitadosMJ";
	public static final String ACC_ROL_MJ_VISUALIZAR_COMBO_SISTEMA = "ADActionVisualizarComboSistemaMJ";
	public static final String ACC_ROL_MJ_VISUALIZAR_NUM_REF_INTERNA = "ADActionVisualizarNumRefInternaMJ";
	public static final String ACC_ROL_MJ_VISUALIZAR_PET = "ADActionVisualizarPetMJ";

	public static final String ACC_ROL_MJ_COPY_WARRANT_ILC = "ADActionCopyWarrantRequestsILC";
	public static final String ACC_ROL_MJ_COPY_WARRANT_CD = "ADActionCopyWarrantRequestsCD";
	
	/**********************/
	/********* CD *********/
	/**********************/
	public static final String ACC_ROL_CD_BORRAR_PET = "ADActionBorrarPetCD";
	public static final String ACC_ROL_CD_CREAR_CANCEL = "ADActionCrearCancelCD";
	public static final String ACC_ROL_CD_CREAR_PET = "ADActionCrearPetCD";
	public static final String ACC_ROL_CD_CREAR_SOL_ESTADO = "ADActionCrearSolEstadoCD";
	public static final String ACC_ROL_CD_DESCARGAR_ADJUNTOS = "ADActionDescargarAdjuntosCD";
	public static final String ACC_ROL_CD_DESCARGAR_EXCEL = "ADActionDescargarExcelCD";
	public static final String ACC_ROL_CD_EDITAR_PET = "ADActionEditarPetCD";
	public static final String ACC_ROL_CD_ENVIAR_COMENTARIO_ADMIN = "ADActionEnviarComentarioAdminCD";
	public static final String ACC_ROL_CD_ENVIAR_COMENTARIO_CSP = "ADActionEnviarComentarioCspCD";
	public static final String ACC_ROL_CD_MODIFICAR_PRIORIDAD_PET = "ADActionModificarPrioridadPetCD";
	public static final String ACC_ROL_CD_VER_ACTIVAS = "ADActionVerActivasCD";
	public static final String ACC_ROL_CD_VER_COMENTARIO_ADMIN = "ADActionVerComentarioAdminCD";
	public static final String ACC_ROL_CD_VER_HISTORICO = "ADActionVerHistoricoCD";
	public static final String ACC_ROL_CD_VER_PENDIENTES = "ADActionVerPendientesCD";
	public static final String ACC_ROL_CD_VER_PRIORIDAD_PET = "ADActionVerPrioridadPetCD";
	public static final String ACC_ROL_CD_VER_RECHAZADAS = "ADActionVerRechazadasCD";
	public static final String ACC_ROL_CD_VER_TODAS = "ADActionVerTodasCD";
	public static final String ACC_ROL_CD_VER_TRAMITADAS = "ADActionVerTramitadasCD";
	public static final String ACC_ROL_CD_ACTIVAR_NIV = "ADActionActivarNIVCD";
	
	/**********************/
	/********* ILC ********/
	/**********************/
	public static final String ACC_ROL_ILC_BORRAR_PET = "ADActionBorrarPetILC";
	public static final String ACC_ROL_ILC_CREAR_CESE = "ADActionCrearCeseILC";
	public static final String ACC_ROL_ILC_CREAR_CESE_RECHAZO = "ADActionCrearCeseRechazoILC";
	public static final String ACC_ROL_ILC_CREAR = "ADActionCrearILC";
	public static final String ACC_ROL_ILC_CREAR_PRORROGA = "ADActionCrearProrrogaILC";
	public static final String ACC_ROL_ILC_CREAR_PRORROGA_RECHAZO = "ADActionCrearProrrogaRechazoILC";
	public static final String ACC_ROL_ILC_EDITAR_PET = "ADActionEditarPetILC";
	public static final String ACC_ROL_ILC_ENVIAR_COMENTARIO_ADMIN = "ADActionEnviarComentarioAdminILC";
	public static final String ACC_ROL_ILC_ENVIAR_COMENTARIO_CSP = "ADActionEnviarComentarioCspILC";
	public static final String ACC_ROL_ILC_MODIFICAR_PRIORIDAD_PET = "ADActionModificarPrioridadPetILC";
	public static final String ACC_ROL_ILC_VER_FORMATO_LIID = "ADActionVerFormatoLiidILC";
	public static final String ACC_ROL_ILC_ACTIVAR_NIV = "ADActionActivarNIV";
	public static final String ACC_ROL_ILC_VER_ACTIVAS = "ADActionVerActivasILC";
	public static final String ACC_ROL_ILC_VER_COMENTARIO_ADMIN = "ADActionVerComentarioAdminILC";
	public static final String ACC_ROL_ILC_VER_HISTORICO = "ADActionVerHistoricoILC";
	public static final String ACC_ROL_ILC_VER_PENDIENTES = "ADActionVerPendientesILC";
	public static final String ACC_ROL_ILC_VER_PRIORIDAD_PET = "ADActionVerprioridadPetILC";
	public static final String ACC_ROL_ILC_VER_RECHAZADAS = "ADActionVerRechazadasILC";
	public static final String ACC_ROL_ILC_VER_TODAS = "ADActionVerTodasILC";
	
	public static final String ACC_ROL_ILC_MODIFICACION_RECHAZO = "ADActionCambioPorRechazoILC";
	public static final String ACC_ROL_ILC_RECHAZAR_MOD_RECHAZO = "ADActionRechazarCambioPorRechazoILC";
	public static final String ACC_ROL_ILC_CONFIRMAR_MOD_RECHAZO = "ADActionConfirmarCambioPorRechazoILC";
	
	/**********************/
	/********* EL *********/
	/**********************/
	public static final String ACC_ROL_EL_CREAR = "ADActionCrearEL";
	public static final String ACC_ROL_EL_VER_TODAS = "ADActionVerTodasEL";
	public static final String ACC_ROL_EL_DESCARGAR = "ADActionDescargarEL";
	
	/**********************/
	/******* PreAlta ******/
	/**********************/
	public static final String ACC_ROL_PRE_ALTA_CREAR_PET_CD = "ADActionCrearPetCDPreAlta";
	public static final String ACC_ROL_PRE_ALTA_CREAR = "ADActionCrearPreAlta";
	public static final String ACC_ROL_PRE_ALTA_GENERAR_DOCUMENTO = "ADActionGenerarDocumentoPreAlta";
	public static final String ACC_ROL_PRE_ALTA_RECHAZAR = "ADActionRechazarPreAlta";
	public static final String ACC_ROL_PRE_ALTA_VER_TODAS = "ADActionVerTodasPreAlta";
	
	public static final String ACC_ROL_PRE_ALTA_EXCEL_LOADER = "ADActionCrearPreAltasExcel";
	
	/**********************/
	/****** AdminUser *****/
	/**********************/
	public static final String ACC_ROL_ADMIN_USER_ANADIR_PERMISOS = "ADActionAnadirPermisosAdminUser";
	public static final String ACC_ROL_ADMIN_USER_ELIMINAR_PERMISOS = "ADActionEliminarPermisosAdminUser";
	public static final String ACC_ROL_ADMIN_USER_VER_ADMIN_PERMISOS = "ADActionVerAdminPermisosAdminUser";
	public static final String ACC_ROL_ADMIN_USER_CAMBIAR_PROPIA_CONTRASENA = "ADActionCambiarPropioPwdAdminUser";
	public static final String ACC_ROL_ADMIN_USER_CAMBIAR_CONTRASENA = "ADActionCambiarPwdAdminUser";
	
	/**********************/
	/****** Adjuntos ******/
	/**********************/
	public static final String ACC_ROL_DESCARGAR_ADJUNTOS_ADICIONALES = "ADActionDescargarAdjuntosAdicionales";
	
	/**********************/
	/********* SGI ********/
	/**********************/
	public static final String ACC_ROL_SGI_CREAR = "ADActionVerMenuCrearIncidenciaSGI";
	public static final String ACC_ROL_SGI_CREAR_CD = "ADActionCrearIncidenciaCDSGI";
	public static final String ACC_ROL_SGI_CREAR_ILC = "ADActionCrearIncidenciaILCSGI";
	public static final String ACC_ROL_SGI_EDITAR = "ADActionEditIncidenciaSGI";
	public static final String ACC_ROL_SGI_RECHAZAR = "ADActionRechazarIncidenciaSGI";
	public static final String ACC_ROL_SGI_TRAMITAR = "ADActionTramitarIncidenciaSGI";
	public static final String ACC_ROL_SGI_CERRAR = "ADActionCerrarIncidenciaSGI";
	public static final String ACC_ROL_SGI_VER_TODAS = "ADActionVerTodasIncSGI";
	public static final String ACC_ROL_SGI_VER_ABIERTAS = "ADActionVerIncAbiertasSGI";
	public static final String ACC_ROL_SGI_VER_TRAMITADAS = "ADActionVerIncTramiteSGI";
	public static final String ACC_ROL_SGI_VER_RECHAZADAS = "ADActionVerIncRechazadasSGI";
	public static final String ACC_ROL_SGI_VER_CERRADAS = "ADActionVerIncCerradasSGI";
	
	/**********************/
	/***** DUPLICIDAD *****/
	/**********************/
	public static final String ACC_ROL_CHECK_DUPLICADOS_HIA = "ADActionCheckReqExists";
	public static final String ACC_ROL_CHECK_DUPLICADOS_HI1 = "ADActionCheckReqExistsHi1";
}
