/**
 * Clase para definicion de constantes
 */

/**
 * Constantes para definir los modos del formulario
 */
Ext.define('fc.globalVariables.formMode',{
	formModeCreation: 'create',
	formModeEdit: 'edit',
	formModeView:'view'
});

/**
 * Constantes para identificar los estados de las peticiones.
 */
Ext.define('fc.globalVariables.hiState',{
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
Ext.define('fc.globalVariables.flowState',{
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

/* Constantes de los modulos */
Ext.define('fc.modules', {
	statics:{
		cd_module: 'RdhiControlModule',
		hi1_module: 'Hi1ControlModule',
		pre_alta_module: 'RdhiPreAltaModule',
		warrant_module: 'WarrantManagementModule',
		audit_module: 'AuditModule',
		user_module: 'UserManagementModule',
		sgi_module: 'SGIControlModule',
		front_dapi: 'FrontDAPI',
		lecrim: 'LECControlModule',
	}
});