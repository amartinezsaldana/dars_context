Ext.define('front.customModel',{
	extend: 'Ext.data.Model',
	//Funcion para anadir campos al datamodel de forma dinamica
	addField:function(field){
		var fields = this.getFields().items || [];
		fields.push(field);
		this.setFields( fields );
	}
});



/*Model para los records del grid de adjuntos del formulario de incidencias.*/
Ext.define('front.sgi.attachGrid.records', {
	extend: 'front.customModel',
	config:{
		fields: [
		         {name: 'ATTACH_PK_ID', type: 'int'},
		         {name: 'INC_ID', type: 'int'},
		         {name: 'ATTACH_FILE_NAME', type: 'string'},
		         {name: 'ATTACH_PATH', type: 'string'},
		         {name: 'ATTACH_TYPE_ID', type: 'int'}
		         //,
		         /*{name: 'ATTACH_EXTENSION', type: 'string'},
		         {name: 'ATTACH_ERROR', type: 'boolean', defaultValue: false}*/
		         ]
	}	
});

/*Model para cargar los datos del combo de tipos de incidencia. */
Ext.define('front.sgi.model.incidenceTypes',{
	extend: 'front.customModel',
	config:{
		fields: [
		         {name: 'INC_TYPE_PK_ID', type: 'int'},
		         {name: 'INC_TYPE_DESC', type: 'string'},
		         {name: 'INC_TYPE_SHOW', type: 'string'},
		         {name: 'INC_TYPE_ALIAS', type: 'string'}
		         ]
	}	
});

/*Model para cargar los datos del combo de tipos de incidencia. */
Ext.define('front.sgi.model.incStatus',{
	extend: 'front.customModel',
	config:{
		fields: [
		         {name: 'STATE_PK_ID', type: 'int'},
		         {name: 'STATE_DESC', type: 'string'},
		         {name: 'STATE_SHOW', type: 'string'}
		         ]
	}	
});

/*Datamodel para los leas de SGI*/
Ext.define('front.LeasRecord', {
	extend: 'Ext.data.Model',
	fields: [
	         {name: 'LEA_ID', type: 'int'},
	         {name: 'LEA_DESC', type: 'string'},
	         {name: 'LEA_SHOW', type: 'string'},
	         {name: 'LEA_ALIAS', type: 'string'},
	         {name: 'MODULE_ID', type: 'int'},
	         {name: 'ROOT_ID', type: 'int'}
	         ]
});

/*Modelo de datos para la carga de datos en el formulario*/
Ext.define('front.itemData',{
	extend: 'Ext.data.Model',
	fields: [
	         {name: 'INC_COURT_ID', type: 'int'},
	         {name: 'INC_ILC_ID', type: 'int'},
	         {name: 'INC_ILC_NUMBER', type: 'string'},
	         {name: 'INC_REQ_ID', type: 'int'},
	         {name: 'INC_REQ_NUMBER', type: 'string'},
	         {name: 'INC_PROCEDURE_NUMBER', type: 'string'},
	         {name: 'INC_PROCEDURE_TYPE', type: 'int'},
	         {name: 'INC_CSP_ID', type: 'int'},
	         {name: 'INC_LEA_ID', type: 'int'}
	         ]
});
