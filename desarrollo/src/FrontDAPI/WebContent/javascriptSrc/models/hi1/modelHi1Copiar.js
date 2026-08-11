/**
*definicion del modelo para el grid de hi1 de copia de peticiones
*/
Ext.define('front.grid.hi1.copyReqModel', {
	extend: 'Ext.data.Model',
	fields: [
	    
	        
		{name: 'HI1_REQUEST_PK_ID', type: 'int'},
		{name: 'FINAL_LIID', type: 'string'},
		{name: 'LI_LIID_FORMAT_ID', type: 'int'},
		{name: 'READABLE_COD_GRUPO', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'HI1_FILE_TYPE_ID', type: 'int'},
		{name: 'HI1_FILE_TYPE_DESC', type: 'string'},
		{name: 'INPUT_FIELD_TYPE_ID', type: 'int'},
		{name: 'INPUT_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'HI1_REQUEST_TYPE_ID', type: 'int'},
		{name: 'HI1_REQUEST_TYPE_NAME', type: 'string'},
		{name: 'INPUT_FIELD_VALUE', type: 'string'},
		{name: 'INTERCEPTION_CRITERIA_ID', type: 'int'},
		{name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'ESPECIALIDAD', type:'string'},
		{name: 'UNIDAD', type:'string'},
		{name: 'ORGANIZACION', type:'string'},
		{name: 'NIV', type:'string'}
		

	]
});



/*Modelo auxiliar para la copia de peticiones de un mandamiento*/
Ext.define('front.hi1AuxModel', {
	extend: 'Ext.data.Model',
	fields: [		
		{name: 'COUNTRY_ID', type: 'int'},
		{name: 'DELIVERY_AUDIO_TYPE_ID', type: 'int'},
		{name: 'HI1_PRIORITY_ID', type: 'int'},
		{name: 'HI1_REQUEST_PK_ID', type: 'int'},
		{name: 'HI1_REQUEST_TYPE_ID', type: 'int'},
		{name: 'INTERCEPTION_CRITERIA_ID', type: 'int'},
		{name: 'INTERCEPTION_MODE_ID', type: 'int'},
		{name: 'NETWORK_ID', type: 'int'},

//		{name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'},
//		{name: 'END_DATE',type: 'date', dateFormat: 'YmdHis*'},
//		{name: 'START_HOUR', type: 'date', dateFormat: 'YmdHis*'},
//		{name: 'END_HOUR',type: 'date', dateFormat: 'YmdHis*'},

		{name: 'START_DATE', type: 'string'},
		{name: 'END_DATE', type: 'string'},
		{name: 'START_HOUR', type: 'string'},
		{name: 'END_HOUR', type: 'string'},
		
		{name: 'COMMENTS_TO_ADMIN', type: 'string'},
		{name: 'CSP_MESSAGE', type: 'string'},
		{name: 'INPUT_FIELD_VALUE', type: 'string'},
		{name: 'LIID', type: 'string'}
		]
});


