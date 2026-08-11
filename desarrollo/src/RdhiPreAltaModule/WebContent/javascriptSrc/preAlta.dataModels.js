/**
 Clase que contiene todos los dataModels (records),
 definidos para la aplicacion

 */

Ext.define('rdhi.preAltaRequestRecord', {
	extend: 'Ext.data.Model',
	config:{
		fields: [
		         {name: 'PREALTA_REQUEST_ID', type: 'int'},
		         {name: 'INPUT_FIELD_ID', type: 'int'},
		         {name: 'NIV', type: 'string'},
		         {name: 'CSP_ID', type: 'string'},
		         {name: 'PREALTA_ID', type: 'int'}, 	
		         {name: 'CR_ID', type: 'string'},
		         {name: 'IS_HIA', type: 'int'},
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

Ext.define('rdhi.preAltaRequestRecordForGrid', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PREALTA_REQUEST_ID', type: 'int'},
		{name: 'INPUT_FIELD_ID', type: 'int'},
		{name: 'NIV', type: 'string'},
		{name: 'CSP_ID', type: 'string'},
		{name: 'PREALTA_ID', type: 'int'}, 	
		{name: 'CR_ID', type: 'string'},
		{name: 'IS_HIA', type: 'int'},
		{name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'END_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'INPUT_FIELD_VALUE', type: 'string'},
		{name: 'INPUT_FIELD_TYPE_ID', type: 'int'},
		{name: 'IN_FIELD_TYPE_SHOW', type: 'string'},
		{name: 'ADDITIONAL_ATTACHMENT_ID', type:'int'},
		{name: 'COMMENTS_TO_ADMIN', type:'string'},
		{name: 'COMMENTS_TO_CSP', type:'string'}
	]
});

/* dataModel para la solicitud Pre-Alta */
Ext.define('rdhi.preAltaRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PREALTA_PK_ID', type: 'int'},
		{name: 'PREALTA_ID', type: 'string'},
		{name: 'PREALTA_STATE_NAME', type:'string'},
		{name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'COD_GRUPO', type: 'string'},
		{name: 'ESPECIALIDAD', type:'string'},
		{name: 'UNIDAD', type:'string'},
		{name: 'ORGANIZACION', type:'string'}
	]
});

///* dataModel para la solicitud Pre-Alta */
//Ext.define('rdhi.preAltaVisualizacionRecord', {
//	extend: 'Ext.data.Model',
//	fields: [
//		{name: 'PREALTA_PK_ID', type: 'int'},
//		{name: 'PREALTA_ID', type: 'string'},
//		{name: 'CREATION_DATE', type: 'string'},
//	]
//});

/* dataModel para los tipos de servicios MITO */
Ext.define('rdhi.servicesRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'SERVICE_ID', type: 'int'},
		{name: 'SERVICE_VALUE', type: 'string'},
		{name: 'SERVICE_SHOW', type: 'string'},
		{name: 'SERVICE_DESC', type: 'string'}
	]
});

Ext.define('rdhi.serviceBlocksRecord', {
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

Ext.define('rdhi.provincesRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PROVINCE_ID', type: 'int'},
		{name: 'PROVINCE_NAME', type: 'string'},
		{name: 'COUNTRY_ID', type: 'int'},
		{name: 'PROVINCE_CODE', type: 'string'}
	]
});

Ext.define('rdhi.townsRecord', {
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

Ext.define('rdhi.provincesAddressRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PROVINCE_ID', type: 'int'},
		{name: 'PROVINCE_NAME', type: 'string'},
		{name: 'COUNTRY_ID', type: 'int'},
		{name: 'PROVINCE_CODE', type: 'string'}
	]
});

Ext.define('rdhi.townsAddressRecord', {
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

Ext.define('rdhi.courtsRecord', {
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

Ext.define('rdhi.cspsRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'CSP_ID', type: 'int'},
		{name: 'CSP_DESC', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'CSP_ALIAS', type: 'string'},
		{name: 'CSP_HIDDEN', type: 'int'}
	]
});

Ext.define('rdhi.procedureTypes', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PROCEDURE_TYPE_ID', type: 'int'},
		{name: 'PROCEDURE_TYPE_DESC', type: 'string'},
		{name: 'PROCEDURE_TYPE_SHOW', type: 'string'}
	]
});

Ext.define('rdhi.priorities', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'PRIORITY_ID', type: 'int'},
		{name: 'PRIORITY_DESC', type: 'string'},
		{name: 'PRIORITY_CODE_XML', type: 'string'}
	]
});

Ext.define('rdhi.beforeRequestId', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'REQUEST_NUMBER', type: 'string'}
	]
});

Ext.define('rdhi.gridSentRequests', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'REQUEST_NUMBER', type: 'string'},
		{name: 'FLOW_STATE_SHOW', type: 'string'},
		{name: 'FLOW_STATE_ID', type: 'int'},
		{name: 'CSP_ALIAS', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'CSP_ID', type: 'int'},
		{name: 'INPUT_FIELD_VALUE', type: 'string'},
		{name: 'IN_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'}, //'YmdHis*' => formato en EXTJS para almacenar una fecha con formato "yyyyMMddHHmmssZZZZ" (formato recuperado desde la base de datos)
		{name: 'END_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_ID_XML', type: 'string'},
		{name: 'WARRANT_DOCUMENT_DATE', type:'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_CREATION_DATE', type:'date', dateFormat: 'YmdHis*'},
		{name: 'PROCEDURE_NUMBER', type: 'string'},
		{name: 'NUM_REF_INTERNA', type: 'string'},
		{name: 'REQUEST_STATUS_ID', type: 'int'},
		{name: 'REQUEST_STATUS_NAME', type: 'string'},
		{name: 'REQUEST_STATUS_SHOW', type: 'string'},
		{name: 'QTIP', type: 'string'}, 
		{name: 'IN_FIELD_TYPE_ID', type: 'int'} ,
		{name: 'REQ_RSP_DATA_TYPE_ID', type: 'int'},
		{name: 'RDHI_STATE', type: 'int'},
		{name: 'HI_STATE_SHOW', type: 'string'},
		{name: 'PRIORITY_ID', type: 'int'},
		{name: 'PRIORITY_DESC', type: 'string'},
		//Campos adicionales para formatear la fecha de los combos de hora a partir del mismo valor de la fecha Inicio y Fin
		{name: 'START_HOUR', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'END_HOUR', type: 'date', dateFormat: 'YmdHis*'}	
		]
});

Ext.define('rdhi.warrants', {
	extend: 'Ext.data.Model',
	fields: [
        {name: 'WARRANT_PK_ID', type: 'int'},
		{name: 'WARRANT_ID', type: 'int'},
		{name: 'WARRANT_ID_XML', type: 'string'},
		{name: 'WARRANT_DOCUMENT_DATE', type:'string'},
		{name: 'WARRANT_CREATION_DATE', type:'string'},
		{name: 'PROCEDURE_TYPE_ID', type: 'int'},
		{name: 'PROCEDURE_NUMBER', type: 'string'},
		{name: 'NUM_CONTAINED_REQUESTS', type: 'int'},
		{name: 'NUM_REF_INTERNA', type: 'string'},
		{name: 'NUM_REQUESTS_DONE', type: 'int'},
		{name: 'COURT_ID', type: 'int' }
	]
});
Ext.define('rdhi.nationality', {
	extend: 'Ext.data.Model',
	fields: [
	    {name: 'COUNTRY_ID', type: 'int'},
		{name: 'COUNTRY_CODE', type: 'string'},
		{name: 'COUNTRY_NAME', type: 'string'}
		
	]
});

Ext.define('rdhi.inFieldTypesRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'IN_FIELD_TYPE_ID', type: 'int'},
		{name: 'IN_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'IN_FIELD_TYPE_SHOW', type: 'string'},
		{name: 'IN_FIELD_TYPE_DESC', type: 'string'}
	]
});

Ext.define('rdhi.reqRspDataTypeRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'REQ_RSP_DATA_TYPE_ID', type: 'int'},
		{name: 'REQ_RSP_DATA_TYPE_VALUE', type: 'string'},
		{name: 'REQ_RSP_DATA_TYPE_SHOW', type: 'string'},
		{name: 'REQ_RSP_DATA_TYPE_DESC', type: 'string'}
	]
});

//Definimos un modelo para el grid de generaci�n de peticiones masivas cambiando la respuesta solicitada.
Ext.define('rdhi.newRequestRD', {
    extend: 'Ext.data.Model',
    fields: [
        { name: 'requestNumber', type: 'string'},
        { name: 'gData', type: 'string'},
        { name: 'gDataId', type: 'string'},
        { name: 'rData', type: 'string'},
        { name: 'catalogRequest', type: 'string'},
        { name: 'status', type: 'string'}
    ]
});

//Datamodel opcional que usarmos para mostrar correctamente los valores descriptivos de los combos.
Ext.define('rdhi.catalogueRequestsMultiRequestGrid', {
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

//Modelo de datos para el grid de generacion de peticiones masivas cambiando el dato aportado.
Ext.define('rdhi.multiRequestAD', {
    extend: 'Ext.data.Model',
    config:{
	    fields: [
	        { name: 'requestNumber', type: 'string'},
	        { name: 'inFieldData', type: 'string'},
	        { name: 'inFieldDataId', type: 'int'},
	        { name: 'rData', type: 'string'},
	        { name: 'rDataId', type: 'int'},
	        { name: 'catalogRequest', type: 'string'},
	        { name: 'catalogRequestId', type: 'int'},
	        { name: 'status', type: 'string'},
	        { name: 'inputData', type: 'string'},
	        { name: 'qTip', type: 'string'}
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


Ext.define('rdhi.LeasRecord', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'LEA_ID', type: 'int'},
		{name: 'LEA_DESC', type: 'string'},
		{name: 'LEA_SHOW', type: 'string'},
		{name: 'LEA_ALIAS', type: 'string'},
		{name: 'LEA_PATH_DEFAULT', type: 'string'},
		{name: 'LEA_PATH_INTEGRATION', type: 'string'}
	]
});
	

/*************** DATA MODEL PARA MOSTRAR DATOS DE LAS PETICIONES *****************/

Ext.define ('rdhi.requestDataShow',{
	extend: 'Ext.data.Model',
	fields: [  
	    {name:'WARRANT_ID', type:'int'},
	    {name:'WARRANT_FILENAME', type:'string'},
	    {name:'SERVICE_ID', type:'int'},
	    {name:'SERVICE_BLOCK_ID', type:'string'},   
	    {name:'ADDITIONAL_ATTACHMENT_FILENAME', type:'string'}
	         
	    ]

});