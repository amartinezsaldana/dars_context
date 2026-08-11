Ext.define('front.drDuplicatesModel', {
	extend: 'Ext.data.Model',
	fields: [	
		/*El nombre de los atributos del datamodel se correspondera con el nombre de los atributos del bean, que a su vez
		 ,se corresponde con el nombre dado a cada una de los columnas en el select de la vista 'DUPLICATED_REQ_DATA_VIEW' en BBDD.*/
		{name: 'REQUEST_NUMBER', type: 'string'},
		{name: 'PROCEDURE_NUMBER', type: 'string'},
		{name: 'CSP_ID', type: 'int'},
		{name: 'PROCEDURE_TYPE_ID', type: 'int'},
		{name: 'CREATION_DATE',  type: 'date', dateFormat: 'YmdHis*'},
		{name: 'INPUT_FIELD_TYPE', type: 'int'},
		{name: 'DATO_APORTADO', type: 'string'},
		{name: 'STATUS', type: 'int'},
		{name: 'WARRANT_NUMBER', type: 'string'},
		{name: 'WARRANT_DOCUMENT_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'REQ_START_DATE',  type: 'date', dateFormat: 'YmdHis*'},
		{name: 'REQ_END_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'CR_DESCRIPTION', type: 'string'},
		{name: 'INPUT_FIELD_SHOW', type: 'string'},
		{name: 'CSP_DESC', type: 'string'},
		{name: 'FLOW_STATE', type: 'int'},
		{name: 'FLOW_STATE_SHOW', type: 'string'},
		{name: 'PROVINCE', type: 'string'},
		{name: 'COURT', type: 'string'},
		{name: 'TOWN', type: 'string'},
		{name: 'USER_NAME', type: 'string'}
		]
});