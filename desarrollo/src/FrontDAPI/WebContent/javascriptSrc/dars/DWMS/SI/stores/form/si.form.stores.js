/****************** STORE PARA LA CARGA DEL GRID DE ADJUNTOS DE LA INCIDENCIA ********************/
Ext.define('front.sgi.attachGridStore', {
	extend: 'Ext.data.Store',
	model: 'front.sgi.attachGrid.records',
	/*Es necesario definir el pagesize como 0 en caso de que no usemos la paginación para evitar
	 el limite del numero de registros a 25*/
	pageSize: 0,
	proxy: {
		type: 'ajax',
		url: '/SGIControlModule/LoadIncGridAttachments',
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	autoLoad: false
});

/************************** STORE PARA EL COMBO DE JUZGADOS *******************************/
//Definimos el store para el combo de juzgados de SGI
Ext.define('front.sgi.storeCourts',{
	extend: 'front.super.StoreCourts',
	alias: 'store.sgiStoreCourts',
	//autoLoad: false,
	autoLoad: true,
	proxy:{
		url : '/SGIControlModule/LoadSgiCourts'
	}
});

/**************** STORE PARA EL COMBO DE PROCEDURE TYPES **************************/
Ext.define('front.sgi.StoreProcedureTypes', {
	extend: 'front.super.StoreProcedureTypes',
	alias: 'store.sgiStoreProcTypes',
	//autoLoad: false,
	autoLoad: true,
	proxy: {
		url : '/SGIControlModule/LoadSgiProcedureTypes'
	}
});

/**************** STORE PARA EL COMBO DE CSPS **************************/
Ext.define('front.sgi.StoreCsps.Pagin', {
	extend: 'front.super.StoreCsps.Pagin',
	alias: 'store.sgiStoreCsps',
	//autoLoad: false,
	autoLoad: true,
	proxy: {
		url : '/SGIControlModule/LoadSgiCsps'
	}
});

/**************** STORE PARA EL COMBO LEAS **************************/
Ext.define('front.sgi.StoreLeas', {
	extend: 'front.super.StoreLeas',
	alias: 'store.sgiStoreLeas',
	//autoLoad: false,
	autoLoad: true,
	proxy: {
		url : '/SGIControlModule/LoadSgiLeas'
	}
});


/**************** STORE PARA EL COMBO DE TIPOS DE INCIDENCIA **************************/
Ext.define('front.sgi.store.IncTypes', {
	extend: 'Ext.data.Store',
	alias: 'store.sgiStoreIncTypes',
	model: 'front.sgi.model.incidenceTypes',
	pageSize: 0,
	remoteSort: true,
	remoteFilter: false,
	autoLoad: true,
	proxy: {
		type: 'ajax',
		url : '/SGIControlModule/LoadIncTypes',
		/*Todos los combos deberán ir configurados con los extra params para su correcto funcionamiento
		 * (filtrado, ordenación, etc)*/
		extraParams:{campo_query:'INC_TYPE_SHOW', dbTable: 'INC_TYPES'},
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}

	},
	sorters:[
	         {
	        	 property : 'INC_TYPE_PK_ID',
	        	 direction: 'ASC' 
	         }
	         ]
});

/***************** STORE PARA EL COMBO DE ESTADOS DE LA INCIDENCIA **************************/
Ext.define('front.sgi.store.IncStatus', {
	extend: 'Ext.data.Store',
	alias: 'store.sgiStoreIncStatus',
	model: 'front.sgi.model.incStatus',
	pageSize: 0,
	remoteSort: true,
	remoteFilter: false,
	autoLoad: true,
	proxy: {
		type: 'ajax',
		url : '/SGIControlModule/LoadIncStates',
		/*Todos los combos deberán ir configurados con los extra params para su correcto funcionamiento
		 * (filtrado, ordenación, etc)*/
		extraParams:{campo_query:'STATE_SHOW', dbTable: 'INC_STATES'},
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'STATE_PK_ID',
	        	 direction: 'ASC' 
	         }
	         ]
});