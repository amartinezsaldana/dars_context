/**
 * Js que contiene constantes usadas para auditar las acciones de la aplicacion.
 */
Ext.define('front.audit.actions', {
	statics:{
		system: {
			authentication: 1,
			disconnect: 2
		},
		preAlta:{
			create: 3,
			generateDoc: 4,
			addInfo: 5,
			reject: 6,
			generateReq: 7
		},
		CDmodule:{
			generateReq: 8,
			edit: 9,
			deleteReq: 10,
			confirm: 11,
			reject: 12,
			cancel: 13,
			getStatus: 14,			
			downloadExcel: 15,
			downloadAtt: 16
		},
		ILCmodule:{
			generateReq: 17,
			editReq: 18,
			deleteReq: 19,
			generatePro: 20,
			generateCes: 21,
			generateProRej: 62,
			generateCesRej: 63,
			editPro: 22,
			editCes: 23,
			deletePro: 24,
			deleteCes: 25,
			confirmReq: 26,
			confirmPro: 27,
			confirmCes: 28,
			rejectReq: 29,
			rejectPro: 30,
			rejectCes: 31,
			modifyRefusedReq: 58,
			confirmRefusedReq: 59,
			rejectRefusedReq: 60
		},
		warrantModule:{
			create: 32,
			edit: 33,
			markOriginal: 34,
			copyWarrant: 57,
			copyRequestILC: 56,
			copyRequestCD: 55
		},	
		LEModule:{
			create: 35,
			download: 61
		},		
		userMgrModule:{
			addWarrantPerm: 36,
			addDiligenciaPerm: 37,
			addCDReqPerm: 38,
			addILCReqPerm: 39,
			deleteWarrantPerm: 40,
			deleteDiligenciaPerm: 41,
			deleteCDReqPerm: 42,
			deleteILCReqPerm: 43,
		},
		sgiModule:{
			createTicket: 49,
			updateTicket: 50,
			confirmTicket: 51,
			rejectTicket: 52,
			closeTicket: 53,
			addAttach: 54
		},
		userManagement:{
			createUser: 44,
			deleteUser: 45,
			edituser: 46,
			resetOwnPass: 47,
			resetUserPass: 48
		}
	}
});


/**
 * Constantes con el nombre de los diferentes modulos de la aplicacion que usaremos a la hora de escribir logs en la parte de front-end
 */
Ext.define('front.modules', {
	statics:{
		cd_module: 'RdhiControlModule',
		hi1_module: 'Hi1ControlModule',
		pre_alta_module: 'RdhiPreAltaModule',
		warrant_module: 'WarrantManagementModule',
		audit_module: 'AuditModule',
		user_module: 'UserManagementModule',
		sgi_module: 'SGIControlModule',
		front_dapi: 'FrontDAPI'
	}
});

/**
 * Constantes que definen los tipos de ventana que se le pueden mostrar al usuario en la aplicaci�n.
 */
Ext.define('front.windowsType',{
	statics:{
		info: 'info',
		error: 'error',
		warning: 'warning',
		question: 'question'
	}
});


/**
 * Constantes que definen los tipos de prioridad existentes en BBDD.
 */
Ext.define('front.priorityType',{
	statics:{
		normal: 0,
		urgent: 1
	}
});



/**
 * Constantes que definen las expresiones regulares que se van a utilizar
 */
Ext.define('front.regExp',{
	statics:{
		alphanumeric_proc_number: /^[0-9a-zA-Z.,-;]{1,11}\/[0-9]{4}$/,
		numeric_proc_number: /^[0-9]{1,11}\/[0-9]{4}$/,
		contains_letters: /[a-zA-Z]/
	}
});


/**
 * Constantes para definir los modos del formulario
 */
Ext.define('front.globalVariables.formMode',{
	formModeCreation: 'create',
	formModeEdit: 'edit',
	formModeView:'view'
});


/**
 * Constantes para identificar los estados de las peticiones.
 */
Ext.define('front.globalVariables.hiState',{
	borrador: 1,
	editando:2,
	pteValidar:3,
	admin:4,
	confirmado:5,
	rechazado:6,
	enviado:7,
	cerrado:8	
});
	
//Se añaden variables globales para los flow_states
Ext.define('front.globalVariables.flowState',{
	borrador: 0,
	enviado: 1,
	activo: 2,
	incompletaRecibida: 3,
	completaRecibida: 4,
	cerrado: 5,
	cancelEnviado: 6,
	cerradoCancelado: 7,
	cerradoError: 8
});
