/*********************DATA MODEL PARA EL GRID PRINCIPAL ***********************/
Ext.define('hi1.gridSentRequests', {
	extend: 'Ext.data.Model',
	fields: [
	         
	 	{name: 'HI1_REQUEST_PK_ID', type: 'int'},
		{name: 'LIID', type: 'string'},
		{name: 'NUM_REF_INTERNA', type: 'string'},
		{name: 'WARRANT_CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_DOCUMENT_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'PROCEDURE_NUMBER', type: 'string'},
		{name: 'WARRANT_ID_XML', type: 'string'},
		{name: 'HI_STATE_ID', type:'int'},
		{name: 'HI_STATE_SHOW', type: 'string'},
		{name: 'CSP_ID', type:'int'},
		{name: 'CSP_ALIAS', type: 'string'},
		{name: 'CSP_SHOW', type: 'string'},
		{name: 'CSP_STANDARD', type: 'int'},
		{name: 'COD_GRUPO', type: 'string'},
		{name: 'READABLE_COD_GRUPO', type: 'string'},
		{name: 'HI1_PRIORITY_ID', type: 'int'},
		{name: 'HI1_PRIORITY_DESC', type: 'string'},
		{name: 'INPUT_FIELD_VALUE', type: 'string'},
		{name: 'INTERCEPTION_CRITERIA_ID', type: 'int'},
		{name: 'INPUT_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'START_DATE', type: 'date', dateFormat: 'YmdHis*'}, //'YmdHis*' => formato en EXTJS para almacenar una fecha con formato "yyyyMMddHHmmssZZZZ" (formato recuperado desde la base de datos)
		{name: 'END_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'HI1_FILE_TYPE_DESC', type: 'string'},
		{name: 'NETWORK_ID', type:'int'},
		{name: 'USER_NAME', type:'string'},
	    {name: 'REJECTION_CAUSE', type: 'string'},
	    {name: 'INTERCEPTION_MODE_ID', type:'int'},
		{name: 'COMMENTS_TO_ADMIN', type: 'string'},
		{name: 'CSP_MESSAGE', type:'string'},
	    {name: 'WARRANT_EDITING_ID_TO_FILTER', type:'int'},
	    {name: 'ORIGINAL_WARRANT_DATE', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'START_HOUR', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'END_HOUR', type: 'date', dateFormat: 'YmdHis*'},
		{name: 'WARRANT_ATTACHMENT_ID', type: 'int'},
		{name: 'HI1_REQUEST_TYPE_ID', type: 'int'},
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
		{name: 'ORGANIZACION', type:'string'},
		{name: 'HI1_ROOT_ID', type: 'int'},
		{name: 'ROOT_RECEPTION_STATE', type: 'int'},
		{name: 'INCIDENCE_COUNT', type: 'int'},
		{name: 'WARRANT_ROOT_ID', type: 'int'},
		{name: 'FINAL_LIID', type: 'string'},
		{name: 'LI_LIID_FORMAT_ID', type: 'int'},
		{name: 'NIV', type: 'string'}
		]
});

/********************* DATA MODEL PARA TIPOS DE INTERCEPTION MODE ***********************/
Ext.define('hi1.interceptionMode', {
	extend: 'Ext.data.Model',
	fields: [
				{name: 'INTERCEPTION_MODE_ID', type: 'int'},
				{name: 'INTERCEPTION_MODE_DESC', type: 'string'}
	         ]
});

/*************** DATA MODEL PARA MOSTRAR EL HISTORICO DE UNA PETICION *****************/

Ext.define('hi1.historicalFlowState', {
    extend: 'Ext.data.Model',
    fields: [ 
				{name: 'estado', type: 'string'},
				{name: 'usuario', type: 'string'},
				{name: 'nombreFichero', type: 'string'},
				{name: 'fechaModEstado' , type: 'date', dateFormat: 'YmdHis*'}, 	
				{name: 'requestNumber', type: 'string'}
            ]
});
