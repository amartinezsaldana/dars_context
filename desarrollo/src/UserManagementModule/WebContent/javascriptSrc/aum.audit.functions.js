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

Ext.define('aum.audit.auditRecord', {
    extend: 'Ext.data.Model',
    config:{
	    fields: [
	        { name: 'module_id', type: 'int'},
	        { name: 'audit_action', type: 'int'},
	        //  { name: 'audit_date', type: 'date', dateFormat: 'YmdHis*' },
	        { name: 'user_code', type: 'string'},
	        { name: 'group_code', type: 'string'}
	        ]
    },
	addField:function(field){
	var fields = this.getFields().items || [];
	fields.push(field);
	this.setFields( fields );
	}
});


function AuditUserMgr(auditAction, userCode, relatedUserCode, entityCode, codGrupo){ //Eliminado auditDate,
	
	var auditModel = Ext.create('aum.audit.auditRecord', {});
	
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
}