/**
 * 
 */
/**************** datamodels *******************/
Ext.define('lec.model.requestList', {
	//extend: 'Ext.data.Model',
	extend: 'fc.model.abstract',
	fields:[
		//TODO completar con todos los campos que se pasaran a backend.
		{name: 'LC009_ID', type: 'int'},
		{name: 'LC003_PRIORITY_ID', type: ''},
		{name: 'LC003_AD_H_NODE_ID', type: 'int'},
		{name: 'LC003_RELATED_LEC_ID', type: 'string'},
		{name: 'LC003_START_DATE', type: 'date', dateFormat: 'd/m/Y H:i:s'},
		{name: 'LC003_END_DATE', type: 'date', dateFormat: 'd/m/Y H:i:s'},
		{name: 'LC003_CREATE_USER_CODE', type: 'string'},
		{name: 'LC003_CREATE_USER', type: 'int'},
		//{name: 'SERVICE_ID', type: 'int'},		
		{name: 'LC019_IF_TYPE_PK_ID', type: 'int'},
		{name: 'LC012_COUNTRY_ID', type: 'int'},
		{name: 'LC012_COUNTRY_CODE', type: 'string'},
		{name: 'LC012_PHONE_NUMBER', type: 'string'},
		{name: 'IMSI', type: 'string'},
		{name: 'IMEI', type: 'string'},
		{name: 'ICC', type: 'string'},
		{name: 'DNI_COUNTRY', type: 'string'},
		{name: 'DNI', type: 'string'},
		{name: 'PASSPORT_COUNTRY', type: 'string'},
		{name: 'PASSPORT', type: 'string'},
		{name: 'NIE_COUNTRY', type: 'string'},
		{name: 'NIE', type: 'string'},
		{name: 'MAC', type: 'string'},
		{name: 'EMAIL', type: 'string'},
		
		{name: 'LC032_CONTACT_PHONE', type: 'string'},
		{name: 'LC032_CONTACT_EMAIL', type: 'string'},
		//{name: 'LC009_CATALOG_SHOW', type: 'string'},
		//{name: 'LC003_AD_H_NODE_ID', type: 'int'},
		//{name: 'AD_H_NODE_CODE', type: 'string'},
		//{name: 'ESPECIALIDAD', type: 'string'},
		//{name: 'UNIDAD', type: 'string'},
		//{name: 'START_DATE', type: 'date', dateFormat: 'd/m/Y'},
		//{name: 'START_HOUR', type: 'date', dateFormat: 'H:i:s'},
		//{name: 'END_DATE', type: 'date', dateFormat: 'd/m/Y'},
		//{name: 'END_HOUR', type: 'date', dateFormat: 'H:i:s'},
		//{name: 'LC001_LC024_ID', type: 'int'},
		//{name: 'LC002_COURT_ID', type: 'int'},
		//{name: 'LC002_DOCUMENT_DATE', type: 'date', dateFormat: 'd/m/Y'},
		//{name: 'LC002_LEA_ID', type: 'int'},
		//{name: 'LC002_PROC_NUMBER', type: 'string'},
		//{name: 'LC002_PROC_TYPE_PK_ID', type: 'int'},
		//{name: 'LC003_RELATED_LEC_ID', type: 'int'},
		//{name: 'LC012_COUNTRY_ID', type: ''},		
		//{name: 'LC032_CONTACT_EMAIL', type: 'string'},
		//{name: 'LC032_CONTACT_PHONE', type: 'string'},
		//{name: 'PROVINCE_CODE', type: 'string'},
		//{name: 'SEARCH_CSP_TYPE', type: 'string'},
		//{name: 'SELECTOR_CSP_LIST', type: 'string'},
		//{name: 'TOWN_ID', type: 'int'},
		//{name: 'SEARCH_CSP_DESC', type: 'string'},
	],
});

/**
 * Modelo de datos para el grid de seleccion de peticiones del catalogo.
 */
Ext.define('lec.model.catalog', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'LC009_ID', type: 'int'},
		{name: 'LC009_CATALOG_TYPE_ID', type: 'int'},
		{name: 'LC009_CATALOG_VALUE', type: 'string'},
		{name: 'LC009_CATALOG_SHOW', type: 'string'},
		{name: 'LC009_CATALOG_DESC', type: 'string'},
		{name: 'LC009_IN_FIELD_TYP_ID', type: 'int'},
		{name: 'LC009_SERVICE_ID', type: 'int'},
		{name: 'LC009_SERVICE_BLOCK_ID', type: 'int'},
		{name: 'LC009_DATA_CATEGORY_ID', type: 'int'},
		{name: 'LC009_QUERY_TYPE_ID', type: 'int'},
		{name: 'LC009_REQ_FIELD_TYPE_ID', type: 'int'},
		{name: 'LC009_REQ_RSP_DATA_TYPE_ID', type: 'int'},
		{name: 'LC009_CATALOGUE_CODE', type: 'string'}		
		]
});



/**
 * Modelo de datos para el grid principal de peticiones
 */
Ext.define('lec.model.requests', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'LC003_ID', type: 'int'},
		{name: 'LC002_ID', type: 'int'},
		{name: 'LC003_LEC_NUMBER', type: 'string'},
		{name: 'LC003_HI_STATE_ID', type: 'int'},
		{name: 'LC003_CREATION_DATE', type: 'date'},
		{name: 'LC003_FLOW_STATE_ID', type: 'int'},
		{name: 'LC003_START_DATE', type: 'date'},
		{name: 'LC003_END_DATE', type: 'date'},
		{name: 'LC002_OFICIO_XML_ID', type: 'string'},
		{name: 'LC019_IN_FIELD_VALUE', type: 'string'},
		{name: 'LC019_IN_FIELD_SHOW', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'COD_H_NODE_STR', type: 'string'},
		{name: 'IN_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'PRIORITY_ID', type: 'int'},
		{name: 'PRIORITY_DESC', type: 'string'},
		{name: 'USER_CODE', type: 'string'}
	]
});