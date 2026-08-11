/**
 * Definici�n de los DataModels para el proyecto de FRONTDAPI
 */

/******************* DATA MODEL PARA COMBO de PROVINCIAS*********************/
Ext.define('front.provincesRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PROVINCE_ID', type: 'int'},
		{name: 'PROVINCE_NAME', type: 'string'},
		{name: 'COUNTRY_ID', type: 'int'},
		{name: 'PROVINCE_CODE', type: 'string'}
	]
});

/******************* DATA MODEL PARA COMBO de LOCALIDADES ********************/
Ext.define('front.townsRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'TOWN_ID', type: 'int'},
		{name: 'TOWN_NAME', type: 'string'},
		{name: 'TOWN_SHOW', type: 'string'},
		{name: 'PROVINCE_CODE', type: 'string'},
		{name: 'TOWN_CODE', type: 'string'},
		{name: 'TOWN_CODE_XML', type: 'string'},	
		{name: 'HAS_COURT', type: 'int'}
	]
});

/******************* DATA MODEL PARA COMBO JUZGADOS ***************************/
Ext.define('front.courtsRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'COURT_ID', type: 'int'},
		{name: 'COURT_CODE', type: 'string'},
		{name: 'COURT_DESC', type: 'string'},
		{name: 'COURT_SHOW', type: 'string'},
		{name: 'COURT_NUMBER', type: 'int'},
		{name: 'COURT_TYPE_ID', type: 'int'},
		{name: 'TOWN_ID', type: 'int'},
		{name: 'PROVINCE_ID', type: 'int'},
		{name: 'FUNCTIONAL_UNIT_CODE', type: 'string'}
	]
});

/********* DATA MODEL PARA PROCEDURE TYPES del MANDAMIENTO *******************/
Ext.define('front.procedureTypes', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PROCEDURE_TYPE_ID', type: 'int'},
		{name: 'PROCEDURE_TYPE_DESC', type: 'string'},
		{name: 'PROCEDURE_TYPE_SHOW', type: 'string'}
	]
});

/******************* DATA MODEL PARA COMBO CSPS *******************************/
Ext.define('front.cspsRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'CSP_ID', type: 'int'},
		{name: 'CSP_DESC', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'CSP_ALIAS', type: 'string'},
		{name: 'CSP_ALIAS', type: 'string'},
		{name: 'CSP_HIDDEN', type: 'int'},
		{name: 'CSP_HIDDEN_HI1', type: 'int'},
		{name: 'CSP_STANDARD', type: 'int'},
		{name: 'CSP_ADDRESS', type: 'string'}
	]
});

/******************* DATA MODEL PARA COMBO DE LEAS *****************************/
Ext.define('front.LeasRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'LEA_ID', type: 'int'},
		{name: 'LEA_DESC', type: 'string'},
		{name: 'LEA_SHOW', type: 'string'},
		{name: 'LEA_ALIAS', type: 'string'},
		{name: 'LEA_HI1_ID_PATH_DEFAULT', type: 'int'},
		{name: 'LEA_HI1_ID_PATH_INTEGRATION', type: 'int'},
		{name: 'LEA_HIA_ID_PATH_DEFAULT', type: 'int'},
		{name: 'LEA_HIA_ID_PATH_INTEGRATION', type: 'int'},
		{name: 'MODULE_ID', type: 'int'},
		{name: 'ROOT_ID', type: 'int'}
	]
});

/******************* DATA MODEL PARA COMBO DE GRUPOS *****************************/
Ext.define('front.UserGroupRecord', {
	extend: 'Ext.data.Model',
	fields: [
	 	{name: 'AD_H_NODE_PK_ID', type: 'int'},
	 	//Cadena abreviada incluyendo solo el nodo
		{name: 'COD_H_NODE_STR', type: 'string', mapping: 'COD_H_NODE_STR'},
		//Cadena de la OU del AD
		{name: 'AD_H_NODE_STR', type: 'string', mapping: 'AD_H_NODE_STR'}
	]
});
/*************/
Ext.define('front.catalogueRequestsRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'CR_ID', type: 'int'},
		{name: 'CATALOGUE_REQUEST_ID', type: 'int'},
		{name: 'CATALOGUE_REQUEST_VALUE', type: 'string'},
		{name: 'CATALOGUE_REQUEST_SHOW', type: 'string'},
		{name: 'INPUT_FIELD_ID', type: 'int'},
		{name: 'CATALOGUE_REQUEST_DESC', type: 'string'},
		{name: 'SERVICE_ID', type: 'int'},
		{name: 'SERVICE_BLOCK_ID', type: 'int'},
		{name: 'DATA_CATEGORY_ID', type: 'int'},
		{name: 'QUERY_TYPE_ID', type: 'int'},
		{name: 'REQUEST_FIELD_ID', type: 'int'}
	]
});

Ext.define('front.prioritiesCD', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PRIORITY_ID', type: 'int'},
		{name: 'PRIORITY_DESC', type: 'string'},
		{name: 'PRIORITY_CODE_XML', type: 'string'}
	]
});

Ext.define('front.servicesRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'SERVICE_ID', type: 'int'},
		{name: 'SERVICE_VALUE', type: 'string'},
		{name: 'SERVICE_SHOW', type: 'string'},
		{name: 'SERVICE_DESC', type: 'string'}
	]
});


Ext.define('front.serviceBlocksRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'SB_ID', type: 'int'},
		{name: 'SERVICE_BLOCK_ID', type: 'string'},
		{name: 'SERVICE_BLOCK_VALUE', type: 'string'},
		{name: 'SERVICE_BLOCK_SHOW', type: 'string'},
		{name: 'SERVICE_BLOCK_DESC', type: 'string'},
		{name: 'SERVICE_ID', type: 'int'}
	]
});

Ext.define('front.inFieldTypesRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'IN_FIELD_TYPE_ID', type: 'int'},
		{name: 'IN_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'IN_FIELD_TYPE_SHOW', type: 'string'},
		{name: 'IN_FIELD_TYPE_DESC', type: 'string'}
	]
});

Ext.define('front.provincesAddressRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PROVINCE_ID', type: 'int'},
		{name: 'PROVINCE_NAME', type: 'string'},
		{name: 'COUNTRY_ID', type: 'int'},
		{name: 'PROVINCE_CODE', type: 'string'}
	]
});

Ext.define('front.townsAddressRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'TOWN_ID', type: 'int'},
		{name: 'TOWN_NAME', type: 'string'},
		{name: 'TOWN_SHOW', type: 'string'},
		{name: 'PROVINCE_CODE', type: 'string'},
		{name: 'TOWN_CODE', type: 'string'},
		{name: 'TOWN_CODE_XML', type: 'string'},	
		{name: 'HAS_COURT', type: 'int'}
	]
});

Ext.define('front.nationality', {
	extend: 'Ext.data.Model',
	fields: [
	    {name: 'COUNTRY_ID', type: 'int'},
		{name: 'COUNTRY_CODE', type: 'string'},
		{name: 'COUNTRY_NAME', type: 'string'}
		
	]
});

Ext.define('front.reqRspDataTypeRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'REQ_RSP_DATA_TYPE_ID', type: 'int'},
		{name: 'REQ_RSP_DATA_TYPE_VALUE', type: 'string'},
		{name: 'REQ_RSP_DATA_TYPE_SHOW', type: 'string'},
		{name: 'REQ_RSP_DATA_TYPE_DESC', type: 'string'}
	]
});

Ext.define('front.cdRequestRecord', {
	extend: 'Ext.data.Model',
	config:{
		fields: [
		         {name: 'INPUT_FIELD_ID', type: 'int'},
		         {name: 'CSP_ID', type: 'string'},
		         {name: 'CR_ID', type: 'string'},
		         {name: 'CSP_ALIAS', type: 'string'},
		         {name: 'CSP_SHOW', type: 'string'},
		         {name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'},
		         {name: 'END_DATE', type: 'date', dateFormat: 'YmdHis*'},
		         {name: 'DATO_APORTADO', type: 'string'},
		         {name: 'INPUT_FIELD_TYPE_ID', type: 'int'},
		         {name: 'IN_FIELD_TYPE_SHOW', type: 'string'},
		         {name: 'FECHA_INICIO', type: 'date', dateFormat: 'dmY'},
		         {name: 'FECHA_FIN', type: 'date', dateFormat: 'dmY'},
		         {name: 'HORA_INICIO', type: 'date', dateFormat: 'His'},
		         {name: 'HORA_FIN', type: 'date', dateFormat: 'His'},
		         {name: 'PAY_DATE', type: 'date', dateFormat: 'YmdHis*'}
		         ]
	},
	/*Funcion que nos permite anadir campos al datamodel de forma dinamica, lo que permite una codificacion mas limpia y 
el uso de una menor cantidad de recursos.*/
	addField:function(field){
		var fields = this.getFields().items || [];
		fields.push(field);
		this.setFields( fields );
	}
});

/***********DATA MODEL PARA EL MODULO DE AUDITORIA************/
Ext.define('front.audit.auditRecord', {
    extend: 'Ext.data.Model',
    config:{
	    fields: [
	        { name: 'module_id', type: 'int'},
	        { name: 'audit_action', type: 'int'},
	        { name: 'audit_date', type: 'date', dateFormat: 'YmdHis*' },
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

/********************* DATA MODEL PARA TIPOS DE PETICION EN HI1 ***********************/
Ext.define('front.hi1RequestTypesRecord', {
	extend: 'Ext.data.Model',
	fields: [
				{name: 'HI1_REQUEST_TYPE_ID', type: 'int'},
				{name: 'HI1_REQUEST_TYPE_NAME', type: 'string'}
	         ]
});

/********************* DATA MODEL PARA TIPOS DE INTERCEPTION MODE de HI1 ***************/
Ext.define('front.interceptionModeRecord', {
	extend: 'Ext.data.Model',
	fields: [
				{name: 'INTERCEPTION_MODE_ID', type: 'int'},
				{name: 'INTERCEPTION_MODE_DESC', type: 'string'}
	         ]
});

/********************* DATA MODEL PARA PRIORIDADES ***********************/
Ext.define('front.prioritiesILC', {
	extend: 'Ext.data.Model',
	fields: [
				{name: 'HI1_PRIORITY_ID', type: 'int'},
				{name: 'HI1_PRIORITY_DESC', type: 'string'}
	         ]
});

/********************* DATA MODEL PARA EL GRID DEL PANEL PRINCIPAL DE HI1 ***********************/
Ext.define('front.hi1RequestsPanelRecord', {
	extend: 'Ext.data.Model',
	fields: [
				{name: 'COMMENTS_TO_ADMIN', type: 'string'},
				{name: 'COMMENTS_TO_CSP', type: 'string'},		// Esto sera la columna CONTACT_INFO en la tabla de HI1_REQUESTS
				{name: 'HI1_PRIORITY_ID', type: 'int'},
				{name: 'INPUT_FIELD_VALUE', type: 'string'},
				{name: 'HI1_REQUEST_TYPE_ID', type: 'int'},
				{name: 'INTERCEPTION_CRITERIA_ID', type: 'int'},
				{name: 'INTERCEPTION_MODE_ID', type: 'int'},
				{name: 'NETWORK_ID', type: 'int'}
	        ]
});

/************** DATA MODEL PARA LOS INPUT FIELDS DE INTERCEPTACION TELEFONICA **********/
Ext.define('front.hi1InterceptionCriteriaRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'INTERCEPTION_CRITERIA_ID', type: 'int'},
		{name: 'INTERCEPTION_CRITERIA_DESC', type: 'string'},
		{name: 'INPUT_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'INPUT_FIELD_TYPE_DESC', type: 'string'},
		{name: 'HI1_REQUEST_TYPE_ID', type: 'int'}
	]
});

/************************** DATA MODEL PARA NETWORK_IDs de HI1**************************/
Ext.define('front.hi1NetworkIdModel', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'NETWORK_ID', type: 'int'},
		{name: 'NETWORK_DESC', type: 'string'},
		{name: 'NETWORK_SHOW', type: 'string'}
	]
});

/*************** DATA MODEL PARA HI1_DELIVERY_AUDIO_TYPE/IS_STEREO de HI1****************/
Ext.define('front.hi1StoreIsStereoRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'HI1_DELIVERY_AUDIO_TYPE_ID', type: 'int'},
		{name: 'HI1_DELIVERY_AUDIO_TYPE_DESC', type: 'string'},
		{name: 'HI1_DELIVERY_AUDIO_TYPE_SHOW', type: 'string'}
	]
});


/**
 * Modelo del formato de Liid
 */
Ext.define('front.hi1LiidFormatModel', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'LIID_FORMAT_ID', type: 'int'},
		{name: 'LIID_FORMAT_DESC', type: 'string'}
	]
});