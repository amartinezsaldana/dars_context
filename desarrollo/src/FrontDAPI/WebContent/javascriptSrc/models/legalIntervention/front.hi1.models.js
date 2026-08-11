Ext.define('front.hi1DuplicatesModel', {
	extend: 'Ext.data.Model',
	fields: [
		{name: 'HI_STATE_ID', type: 'int'},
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
		{name: 'LIID', type: 'string'},
		{name: 'FINAL_LIID', type: 'string'},
		{name: 'USER_NAME', type: 'string'},
		{name: 'HI1_FILE_TYPE_ID', type: 'int'},
		{name: 'READABLE_COD_GRUPO', type: 'string'},
		{name: 'PRIORITY_ID', type: 'int'},
		{name: 'HI1_REQUEST_TYPE_ID', type: 'int'},
		{name: 'INTERCEPTION_CRITERIA_ID', type: 'int'},
		{name: 'INPUT_FIELD_VALUE', type: 'string'},
		{name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'END_DATE',type: 'date', dateFormat: 'YmdHis*'},
		{name: 'ESPECIALIDAD', type:'string'},
		{name: 'UNIDAD', type:'string'},
		{name: 'ORGANIZACION', type:'string'}
		]
});

