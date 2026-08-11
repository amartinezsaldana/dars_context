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

/*Definimos un dataModel auxiliar para la carga de datos de auditoria*/
Ext.define('dp.audit.auditRecord', {
    extend: 'Ext.data.Model',
    config:{
	    fields: [
	        { name: 'module_id', type: 'int'},
	        { name: 'group_code', type: 'string'}
	        ]
    },
	addField:function(field){
	var fields = this.getFields().items || [];
	fields.push(field);
	this.setFields( fields );
	}
});

/**
 * Metodo para insertar una accion en la tabla de auditoria del sistema
 * @param auditDate (fecha en formato: dd/mm/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param codGrupo (codigo de grupo del usuario que realiza la accion)
 */
function AuditSystem(auditAction, userCode, codGrupo){
	
	var auditModel = Ext.create('dp.audit.auditRecord', {});

	auditModel.addField({ name: 'audit_action', type: 'int'});
	//auditModel.addField({ name: 'audit_date', type: 'date', dateFormat: 'YmdHis*' });
	auditModel.addField({ name: 'user_code', type: 'string'});
	
	auditModel.set('module_id', 1);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('group_code', codGrupo);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);
}

function dpAuditAction(auditActionId, userCode, codGrupo){
	//Ext.Ajax.request({
	//	 url : 'GetServerTime',
	//	 method: 'POST',
	//	 success: function (result,request){
	//		 var json = doJSON(result.responseText);
	//		 if (json.success){
				 AuditSystem(auditActionId, userCode, codGrupo);
	//		 }
	//	 }
	//});
}

/**
 * Metodo para insertar una accion en la tabla de 
 * @param auditDate (fecha en formato: dd/MM/yyyy HH:mm:ss)
 * @param auditAction (id de la accion a auditar)
 * @param userCode (codigo/nombre del usuario que realiza la accion a auditar)
 * @param relatedUserCode (codigo/nombre del usuario sobre el que se modifican permisos)
 * @param description ()
 * @param codGrupo (codigo de grupo del usuario que realiza la acci�n)
 */
function auditUserManagement(auditAction, userCode, relatedUserCode, description, codGrupo){
	
	var auditModel = Ext.create('dp.audit.auditRecord', {});
	
	//auditModel.addField({ name: 'audit_date', type: 'date', dateFormat: 'YmdHis*' });
	auditModel.addField({ name: 'audit_action', type: 'int'});
	auditModel.addField({ name: 'user_code', type: 'string'});
	auditModel.addField({ name: 'user_related_code', type: 'string'});
	auditModel.addField({ name: 'description', type: 'string'});
	
	auditModel.set('module_id', 9);
	auditModel.set('group_code', codGrupo);
	
	//auditModel.set('audit_date', auditDate);
	auditModel.set('audit_action', auditAction);
	auditModel.set('user_code', userCode);
	auditModel.set('user_related_code', relatedUserCode);
	auditModel.set('description', description);
	
	/*Codificamos el datamodel como un array json*/
	var auditDataJson = Ext.util.JSON.encode(auditModel.data);
	
	InsertAuditData(auditDataJson);	
};