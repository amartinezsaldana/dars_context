/*************** DATA MODEL PARA MOSTRAR DATOS DE LAS PETICIONES *****************/

Ext.define ('le.modelGridSentRequests',{
	extend: 'Ext.data.Model',
	fields: [  
	    {name:'SENT_REQUEST_PK_ID', type:'int'},
	    {name:'CREATION_DATE', type: 'date', dateFormat: 'YmdHis*'},
	    {name:'DILIG_PREV_ID', type:'int'},
	    {name:'DILIG_PREV_NAME', type:'string'},   
	    {name:'WARRANT_ID_XML', type:'string'},   
	    {name:'PROCEDURE_NUMBER', type:'string'},   
	    {name:'NUM_REF_INTERNA', type:'string'},   
	    {name:'REQUEST_NUMBER', type:'string'},   
	    {name:'CSP_ALIAS', type:'string'},   
	    {name:'CSP_SHOW', type:'string'},   
	    {name:'CSP_ID', type:'int'},   
	    {name:'USER_NAME', type:'string'}
	         
	    ]

});

/*************** DATA MODEL PARA MOSTRAR DATOS DE LAS PETICIONES DE LE *****************/

Ext.define ('le.modelGridDEL',{
	extend: 'Ext.data.Model',
	fields: [  
	    {name:'LE_PK_ID', type:'int'},
	    {name:'LE_REFERENCE_NUMBER', type:'string'},  
	    {name:'LE_DATE', type: 'date', dateFormat: 'YmdHis*'},
	    {name:'LE_STATE_ID', type:'int'},
	    {name:'LE_USER_NAME', type:'string'},   
	    {name:'LE_FILE_PATH', type:'string'},   
	    {name:'LE_FILE_NAME', type:'string'}
	         
	    ]

});