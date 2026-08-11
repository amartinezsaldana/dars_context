/**
 * Modelo de datos para el grid principal de oficios
 */
Ext.define('ofi.model.oficios', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'LC002_ID', type: 'int'},
		{name: 'LC002_AD_H_NODE_ID', type: 'int'},
		{name: 'COD_H_NODE_STR', type: 'string'},
		{name: 'LC034_ID', type: 'int'},
		{name: 'LC034_REQUEST_TYPE_NAME', type: 'string'},
		{name: 'LC033_ID', type: 'int'},
		{name: 'LC033_STATE_NAME', type: 'string'},
		{name: 'LC002_PROC_NUMBER', type: 'string'},
		{name: 'LC002_DOCUMENT_DATE', type: 'date'}, 
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'LC002_OFICIO_XML_ID', type: 'string'},
		{name: 'COURT_SHOW', type: 'string'},
		{name: 'LC002_CREATION_DATE', type: 'date'},
		{name: 'PROCEDURE_TYPE_SHOW', type: 'string'},
		{name: 'LC002_IS_DELETED', type: 'int'}
	]
});

