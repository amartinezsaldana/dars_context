/*Model para los records del grid de adjuntos del formulario de incidencias.*/
Ext.define('sgi.gridDataModel', {
	extend: 'front.customModel',
	fields: [
	         {name: 'INC_PK_ID', type: 'int'},
	         {name: 'STATE_ID', type: 'int'},
	         {name: 'STATE_SHOW', type: 'string'},
	         {name: 'REFERENCE_NUMBER', type: 'string'},
	         {name: 'CREATION_DATE',  type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'INC_TYPE_ID', type: 'int'},
	         {name: 'INC_TYPE_SHOW', type: 'string'},
	         {name: 'CREATION_USER_CODE', type: 'string'},
	         {name: 'PHONE_NUMBER', type: 'string'},
	         {name: 'SHORT_DESC', type: 'string'}
	         ]
});

/*Model para cargar los datos de una incidencia.*/
Ext.define('sgi.incData',{
	extend: 'front.customModel',
	fields: [

	         {name: 'INC_PK_ID', type: 'int'},
	         {name: 'REFERENCE_NUMBER', type: 'string'},
	         {name: 'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'CREATION_HOUR', type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'LAST_UPDATED_DATE', type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'CLOSE_DATE',  type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'WORKING_DATE',  type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'INC_TYPE_ID', type: 'int'},
	         {name: 'INC_FIEL_DATA_ID', type: 'int'},
	         {name: 'CREATION_USER_CODE', type: 'string'},
	         {name: 'EDITING_USER_CODE', type: 'string'},
	         {name: 'CREATION_COD_GRUPO', type: 'string'},
	         {name: 'STATE_ID', type: 'int'},
	         {name: 'PHONE_NUMBER', type: 'string'},
	         {name: 'EMAIL', type: 'string'},
	         {name: 'WORKING_USER_CODE', type: 'string'},
	         {name: 'CLOSE_USER_CODE', type: 'string'},
	         {name: 'WORKING_COD_GRUPO', type: 'string'},
	         {name: 'CLOSE_COD_GRUPO', type: 'string'},
	         {name: 'SHORT_DESC', type: 'string'},
	         //Campos custom
	         {name: 'INC_COURT_ID', type: 'int'},
	         {name: 'INC_ILC_ID', type: 'int'},
	         {name: 'INC_REQ_ID', type: 'int'},
	         {name: 'INC_REQ_NUMBER', type: 'string'},
	         {name: 'INC_PROCEDURE_NUMBER', type: 'string'},
	         {name: 'INC_PROCEDURE_TYPE', type: 'int'},
	         {name: 'INC_CSP_ID', type: 'int'},
	         {name: 'INC_LEA_ID', type: 'int'},         
	         //Campos de comentarios	       
	         {name: 'INC_COMMENTS', type: 'string'},
	         {name: 'INC_REJECT_COMMENTS', type: 'string'},
	         {name: 'INC_CLOSE_COMMENTS', type: 'string'},
	         {name: 'INC_REJECT_DATE', type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'INC_REJECT_HOUR', type: 'date', 
	        	 calculate: function(data){
	        		 var formatHour = data.INC_REJECT_DATE;
	        		 return formatHour; },
	        		 dateFormat: 'YmdHis*'},
    		 {name: 'INC_CLOSE_DATE', type: 'date', dateFormat: 'YmdHis*'},
    		 {name: 'INC_CLOSE_HOUR', type: 'date', 
    			 calculate: function(data){
    				 var formatHour = data.INC_CLOSE_DATE;
    				 return formatHour; },
    				 dateFormat: 'YmdHis*'}
	        		 ]
});