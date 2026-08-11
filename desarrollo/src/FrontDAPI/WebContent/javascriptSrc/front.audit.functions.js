/**
 * Metodo que realiza la llamada al servlet InsertAuditServlet.
 * @param auditDataJson (cadena json con los datos que usaremos que usaremos para insertar en BBDD.)
 */
function InsertAuditData(auditDataJson){
	
	Ext.Ajax.request({
		url:  '/AuditModule/InsertAudit',
		method: 'POST',
		timeout: 90000,
		params: 
		{ 
			audit_data: auditDataJson
		}
//		,
//		success: function (result,request){
//		},
//		failure: function (result, request){
//		}
	});	
}

/**
 * Metodo que realiza la llamada al servlet RollBackAuditServlet.
 * @param data
 * @param actionId
 * @param moduleId
 */
function rollBackAuditData(data, actionId, moduleId){
	
	Ext.Ajax.request({
		url:  '/AuditModule/RollBackAudit',
		method: 'POST',
		timeout: 90000,
		params: 
		{ 
			/*Data sera un tipo de dato u otro en funcion del parametro a recoger en la clase auditManager -> deleteAuditData()*/
			data_audit: data,
			action_id: actionId,
			module_id: moduleId
		}
//		,
//		success: function (result,request){
//		},
//		failure: function (result, request){
//		}
	});	
}

/**
 * Metodo para insertar una accion en la tabla de auditoria del sistema
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion)
 */
front.AuditSystem = function AuditSystem(auditAction, userCode, codGrupo){
	
	var auditModel = Ext.create('front.audit.auditRecord', {});

	auditModel.addField({ name: 'audit_action', type: 'int'});
	//auditModel.addField({ name: 'audit_date', type: 'date', dateFormat: 'YmdHisO' });
	auditModel.addField({ name: 'user_code', type: 'string'});
	
	auditModel.set('module_id', 1);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de auditoria de preAltas
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param preAltaCode (codigo de la pre-Alta o peticion de pre-Alta sobre la que realizamos la accion auditada. 
 * - pre-alta formato: idNumerico_año_operadora / 000000_yyyy_CSP
 * - peticion pre-alta formato: id_Numerico / 0000000)
 * @param codGrupo (codigo de grupo del usuario que realiza la acci�n)
 */
front.AuditPreAlta = function AuditPreAlta(auditAction, userCode, preAltaCode, codGrupo){
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'pre_alta_code', type: 'string'});
	
	auditModel.set('module_id', 2);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('pre_alta_code', preAltaCode);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de auditoria de peticiones de conservacion de datos
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param HIAReqNumber (codigo de la peticion HIA sobre la que se realiza la accion auditada
 * - formato: LEA_operadora_peticionCatalogo_idNumerico_año / LEA_CSP_000000_yy)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion)
 */
front.AuditDataRetention = function AuditDataRetention(auditAction, userCode, HIAReqNumber, codGrupo){
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'HIA_request_number', type: 'string'});
	
	auditModel.set('module_id', 3);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('HIA_request_number', HIAReqNumber);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de auditoria de peticiones de intervencion de datos
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param HI1ReqNumber (codigo de la peticion HI1 sobre la que se realiza la accion auditada
 * - formato: LEA_operadora_idNumerico_año / LEA_CSP_000000_yyyy)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion) 
 */
front.AuditLIntervention = function AuditLIntervention(auditAction, userCode, HI1ReqNumber, codGrupo){  
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'HI1_request_number', type: 'string'});
	
	auditModel.set('module_id', 4);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('HI1_request_number', HI1ReqNumber);
	auditModel.set('group_code', codGrupo);
	
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de auditoria de peticiones de intervencion de datos
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param HI1ReqNumber (codigo de la peticion HI1 sobre la que se realiza la accion auditada
 * - formato: LEA_operadora_idNumerico_año / LEA_CSP_000000_yyyy)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion) 
 */
front.AuditLInterventionCopy = function AuditLInterventionCopy(auditAction, userCode, HI1ReqNumber, codGrupo, original_li_req_id){ 
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'HI1_request_number', type: 'string'});
	auditModel.addField({ name: 'original_li_request_id', type: 'string'});
	
	auditModel.set('module_id', 4);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('HI1_request_number', HI1ReqNumber);
	auditModel.set('group_code', codGrupo);
	auditModel.set('original_li_request_id', original_li_req_id);
	
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de auditoria de mandamientos.
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param warrantCode (codigo del mandamiento sobre el que realizamos la accion auditada
 * - formato: LEA_año_idNumerico / LEA_yy_0000000)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion) 
 */
front.AuditWarrant = function AuditWarrant(auditAction, userCode, warrantCode, codGrupo){
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'warrant_code', type: 'string'});
	
	auditModel.set('module_id', 5);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('warrant_code', warrantCode);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de auditoria de mandamientos.
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param warrantCode (codigo del mandamiento sobre el que realizamos la accion auditada
 * - formato: LEA_año_idNumerico / LEA_yy_0000000)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion) 
 */
front.AuditWarrantCopy = function AuditWarrantCopy(auditAction, userCode, warrantCode, codGrupo, original_warrant_id_xml){ //eliminado auditDate,
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'warrant_code', type: 'string'});
	auditModel.addField({ name: 'original_warrant_id_xml', type: 'string'});
	
	auditModel.set('module_id', 5);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('warrant_code', warrantCode);
	auditModel.set('group_code', codGrupo);
	auditModel.set('original_warrant_id_xml', original_warrant_id_xml);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de auditoria de evidencias legales.
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param LENumber (codigo de la evidencia legal sobra la que realizamos la acion auditada
 * - formato: LE_idNumerico_año / LE_000000_yyyy
 * @param codGrupo (codigo de grupo del usuario que realiza la accion)
 */
front.AuditLegalEvidence = function AuditLegalEvidence(auditAction, userCode, LENumber, codGrupo){ 
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'LE_ref_number', type: 'string'});
	
	auditModel.set('module_id', 6);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('LE_ref_number', LENumber);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);	
};

/**
 * Metodo para insertar una accion en la tabla de 
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param relatedUserCode (codigo/nombre del usuario sobre el que se modifican permisos)
 * @param entityCode (el entityCode podr� ser:
 * - warrantCode: LEA_yy_0000000,
 * - HIAReqNumber: LEA_CSP_000000_yy,
 * - HI1ReqNumber: LEA_CSP_000000_yyyy,
 * - DiligPrevCode: formato: codGrupo_año_juzgado_numJuzgado_codMunicipio_tipoProc_numeroProc 
 * / W0123456789_yyyy_AAA_00_12345_X_Proc/yyyy)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion)
 */
front.AuditUserMgr = function AuditUserMgr(auditAction, userCode, relatedUserCode, entityCode, codGrupo){ 
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'user_related_code', type: 'string'});
	auditModel.addField({ name: 'entity_code', type: 'string'});
	
	auditModel.set('module_id', 7);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('user_related_code', relatedUserCode);
	auditModel.set('entity_code', entityCode);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	InsertAuditData(auditDataJson);	
};

/**
 * 
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param SGIRefCode 
 * @param codGrupo (codigo de grupo del usuario que realiza la accion)
 */
front.AuditSgi = function AuditSgi(auditAction, userCode, SGIRefCode, codGrupo){
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'SGI_ref_code', type: 'string'});
	
	auditModel.set('module_id', 8);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('SGI_ref_code', SGIRefCode);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	InsertAuditData(auditDataJson);
};

/**
 * Metodo para insertar una accion en la tabla de 
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param relatedUserCode (codigo/nombre del usuario sobre el que se modifican permisos)
 * @param description ()
 * @param codGrupo (codigo de grupo del usuario que realiza la accion)
 */
front.AuditUserManagement = function AuditUserManagement(auditAction, userCode, relatedUserCode, description, codGrupo){
	
	var auditModel = Ext.create('front.audit.auditRecord', {});
	
	auditModel.addField({ name: 'user_related_code', type: 'string'});
	auditModel.addField({ name: 'description', type: 'string'});
	
	auditModel.set('module_id', 9);
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('user_related_code', relatedUserCode);
	auditModel.set('description', description);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	InsertAuditData(auditDataJson);	
};