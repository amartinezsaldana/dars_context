/*******DATAMODEL PARA EL GRID DE MÓDULO MANDAMIENTOS JUDICIALES*******/

Ext.define('warrant.gridWarrants', {
	extend: 'Ext.data.Model',
	fields: [
	         
		{name: 'WARRANT_PK_ID', type: 'int'},
		{name: 'CSP_ID', type: 'int'},
		{name: 'NUM_REF_INTERNA', type:'string'},
		{name: 'WARRANT_ID_XML', type:'string'},
		{name: 'WARRANT_DOCUMENT_DATE', type:'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_CREATION_DATE', type:'date', dateFormat: 'YmdHis*'},
		{name: 'ORIGINAL_WARRANT_DATE', type:'date', dateFormat: 'YmdHis*'},
		{name: 'PROCEDURE_NUMBER', type:'string'},
		{name: 'PROCEDURE_TYPE_ID', type:'int'},
		{name: 'PROVINCE_ID', type:'int'},
		{name: 'TOWN_ID', type:'int'},
		{name: 'COURT_ID', type:'int'},
		{name: 'WARRANT_ATTACHMENT_ID', type:'int'},
		{name: 'DILIG_PREV_ID', type: 'int'},
		{name: 'WARRANT_STATE_ID', type: 'int'},
		{name: 'WARRANT_STATE_NAME', type: 'string'},
		{name: 'WARRANT_REQUEST_TYPE_ID', type: 'int'},
		{name: 'WARRANT_REQUEST_TYPE_NAME', type: 'string'},
		{name: 'ESPECIALIDAD', type:'string'},
		{name: 'UNIDAD', type:'string'},
		{name: 'ORGANIZACION', type:'string'}
	]
});

Ext.define('warrant.gridWarrantsRequestHIA', {
	extend: 'Ext.data.Model',
	fields: [
	         
		{name: 'REQUEST_NUMBER', type: 'string'},
		{name: 'FLOW_STATE_SHOW', type: 'string'},
		{name: 'FLOW_STATE_ID', type: 'int'},
		{name: 'CSP_ALIAS', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'CSP_ID', type: 'int'},
		{name: 'CSP_HOST_ALIAS', type: 'string'},
		{name: 'CSP_STANDARD', type:'int'},
		{name: 'INPUT_FIELD_VALUE', type: 'string'},
		{name: 'IN_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'IN_FIELD_TYPE_SHOW', type: 'string'},
		{name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'}, //'YmdHis*' => formato en EXTJS para almacenar una fecha con formato "yyyyMMddHHmmssZZZZ" (formato recuperado desde la base de datos)
		{name: 'END_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_ID_XML', type: 'string'},
		{name: 'WARRANT_DOCUMENT_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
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
		{name: 'END_HOUR', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'ORIGINAL_WARRANT_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'USER_NAME', type: 'string'},
		{name: 'ESPECIALIDAD', type:'string'},
		{name: 'UNIDAD', type:'string'},
		{name: 'ORGANIZACION', type:'string'}

	]
});

Ext.define('warrant.gridWarrantsRequestHi1', {
	extend: 'Ext.data.Model',
	fields: [
	         
		{name: 'LIID', type: 'string'},
		{name: 'NUM_REF_INTERNA', type: 'string'},
		{name: 'PROCEDURE_NUMBER', type: 'string'},
		{name: 'WARRANT_ID_XML', type: 'string'},
		{name: 'HI_STATE_ID', type:'int'},
		{name: 'HI_STATE_SHOW', type: 'string'},
		{name: 'CSP_ID', type:'int'},
		{name: 'CSP_ALIAS', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'CSP_HOST_ALIAS', type: 'string'},
		{name: 'CSP_STANDARD', type:'int'},
		{name: 'HI1_PRIORITY_ID', type: 'int'},
		{name: 'HI1_PRIORITY_DESC', type: 'string'},
		{name: 'INPUT_FIELD_TYPE_ID', type: 'int'},
		{name: 'INPUT_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'FIELD_VALUE', type: 'string'},
		{name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'}, //'YmdHis*' => formato en EXTJS para almacenar una fecha con formato "yyyyMMddHHmmssZZZZ" (formato recuperado desde la base de datos)
		{name: 'END_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'HI1_FILE_TYPE_DESC', type: 'string'},
		{name: 'NETWORK_ID', type:'int'},
		{name: 'USER_NAME', type:'string'},
	    {name: 'REJECTION_CAUSE', type: 'string'},
	    {name: 'INTERCEPTION_MODE_ID', type:'int'},
		{name: 'COMMENTS_TO_ADMIN', type: 'string'},
	    {name: 'WARRANT_EDITING_ID_TO_FILTER', type:'int'},
	    {name: 'ORIGINAL_WARRANT_DATE', type: 'date', dateFormat: 'YmdHis*'},
	    {name: 'HI1_REQUEST_PK_ID', type: 'int'},
		{name: 'START_HOUR', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'END_HOUR', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_ATTACHMENT_ID', type: 'int'},
		{name: 'WARRANT_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_DOCUMENT_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'API_STATUS_ID', type: 'int'},
		{name: 'CSP_STATUS_ID', type: 'int'},
		{name: 'CSP_STATUS_SHOW', type: 'string'},
		{name: 'WMS_STATUS_ID', type: 'int'},
		{name: 'WMS_STATUS_SHOW', type: 'string'},
		{name: 'MC_STATUS_ID', type: 'int'},
		{name: 'MC_STATUS_SHOW', type: 'string'},
		{name: 'INT_CSP_MESSAGE', type: 'string'},
		{name: 'INT_WMS_MESSAGE', type: 'string'},
		{name: 'INT_MC_MESSAGE', type: 'string'},
		{name: 'ESPECIALIDAD', type:'string'},
		{name: 'UNIDAD', type:'string'},
		{name: 'ORGANIZACION', type:'string'}

	]
});