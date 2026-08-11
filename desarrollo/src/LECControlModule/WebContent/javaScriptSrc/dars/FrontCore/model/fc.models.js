/**
 * Clase para la definición de los modelos comunes a los proyectos de frontEnd
 */
/**
 * Abstract model con configuracion inicial
 */
Ext.define('fc.model.abstract', {
	extend: 'Ext.data.Model',
	constructor: function(config){	
		this.callParent(arguments);
	},
	addField:function(field){
		var fields = this.getFields().items || [];
		fields.push(field);
		this.setFields( fields );
	},
	//TODO, revisar funcionamiento de esta funcion
	mapRecord: function(paramRecord){
		var record = this;
		Ext.each(record.fields, function (field) {
			if(paramRecord.data[field.name]){
				//Comprobamos si en el record existe el campo			
				record.set(field.name, paramRecord.data[field.name]);
			}
		});
		//console.log(record);
	},
});

/**
 * Modelo auxiliar para mapear datos de un array y trabajar con el modelo de ExtJs
 */
Ext.define('fc.model.mapping', {
	extend: 'Ext.data.Model',
	constructor: function(config){
		this.callParent(arguments);
	},
	//TODO, revisar funcionamiento de esta funcion
	mapRecord: function(paramRecord){
		var record = this;
		Ext.each(record.fields, function (field) {
			if(paramRecord.data[field.name]){
				//Comprobamos si en el record existe el campo			
				record.set(field.name, paramRecord.data[field.name]);
			}
		});
		//console.log(record);
	},
});


/**
 * COURT COMBO DATA MODEL
 */
Ext.define('fc.model.court', {
	extend: 'fc.model.abstract',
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

/**
 * CSP COMBO DATA MODEL
 */
Ext.define('fc.model.csp', {
	extend: 'fc.model.abstract',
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

/**
 * HIERARCHY NODE COMBO DATA MODEL
 */
Ext.define('fc.model.adGroup', {
	extend: 'fc.model.abstract',
	fields: [
	 	{name: 'AD_H_NODE_PK_ID', type: 'int'},
	 	//Cadena abreviada incluyendo solo el nodo
		{name: 'COD_H_NODE_STR', type: 'string', mapping: 'COD_H_NODE_STR'},
		//Cadena de la OU del AD
		{name: 'AD_H_NODE_STR', type: 'string', mapping: 'AD_H_NODE_STR'}
	]
});

/**
 * 
 */
Ext.define('fc.model.priorities', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'PRIORITY_ID', type: 'int'},
		{name: 'PRIORITY_DESC', type: 'string'},
		{name: 'PRIORITY_CODE_XML', type: 'string'}
	]
});


/**
 * PROCEDURE TYPES COMBO DATA MODEL
 */
Ext.define('fc.model.procTypes', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'PROCEDURE_TYPE_ID', type: 'int'},
		{name: 'PROCEDURE_TYPE_DESC', type: 'string'},
		{name: 'PROCEDURE_TYPE_SHOW', type: 'string'}
	]
});


Ext.define('fc.model.country', {
	extend: 'fc.model.abstract',
	fields: [
	    {name: 'COUNTRY_ID', type: 'int'},
		{name: 'COUNTRY_CODE', type: 'string'},
		{name: 'COUNTRY_NAME', type: 'string'}
		
	]
});

/**
 * PROVINCES COMBO DATA MODEL
 */
Ext.define('fc.model.provinces', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'PROVINCE_ID', type: 'int'},
		{name: 'PROVINCE_NAME', type: 'string'},
		{name: 'COUNTRY_ID', type: 'int'},
		{name: 'PROVINCE_CODE', type: 'string'}
	]
});



/**
 * 
 */
Ext.define('fc.model.leas', {
	extend: 'fc.model.abstract',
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


/**
 * TOWNS COMBO DATA MODEL
 */
Ext.define('fc.model.towns', {
	extend: 'fc.model.abstract',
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



/*****SERVICES COMBO DATA MODEL******/
Ext.define('fc.model.services', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'SERVICE_ID', type: 'int'},
		{name: 'SERVICE_VALUE', type: 'string'},
		{name: 'SERVICE_SHOW', type: 'string'},
		{name: 'SERVICE_DESC', type: 'string'}
	]
});


/*****  SERVICES BLOCK COMBO DATA MODEL **************/
Ext.define('fc.model.serviceBlock', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'SB_ID', type: 'int'},
		{name: 'SERVICE_BLOCK_ID', type: 'string'},
		{name: 'SERVICE_BLOCK_VALUE', type: 'string'},
		{name: 'SERVICE_BLOCK_SHOW', type: 'string'},
		{name: 'SERVICE_BLOCK_DESC', type: 'string'},
		{name: 'SERVICE_ID', type: 'int'}
	]
});




/***/
Ext.define('fc.model.inputTypes', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'IN_FIELD_TYPE_ID', type: 'int'},
		{name: 'IN_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'IN_FIELD_TYPE_SHOW', type: 'string'},
		{name: 'IN_FIELD_TYPE_DESC', type: 'string'}
	]
});



Ext.define('fc.model.diligTypes', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'LC024_ID', type: 'int'},
		{name: 'LC024_TYPE_DESC', type: 'string'},
	]
});



/**
 * Modelo para el combo estatico de tipo de operadora
 * */
Ext.define('fc.model.cspType', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'CSP_TYPE_ID', type: 'int'},
		{name: 'CSP_TYPE_DESC', type: 'string'},
	]
});