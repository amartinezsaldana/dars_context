/**
 * Clase para la configuracion de los stores del modulo de lec
 */
/**
 * Store local para la generacion de peticiones de lecrim
 */
Ext.define('lec.store.request', {
	//extend: 'Ext.data.Store',
	extend: 'fc.store.abstractLocal',
	requires:[
		'lec.model.requestList'
	],
	model: 'lec.model.requestList',
	proxy: {
		  type: 'memory',
	        reader: {
	            type: 'json',
	            rootProperty: 'registros'
	        }
	},
	autoload: false
});



/**
 * Store para la carga
 */
Ext.define('lec.store.catalog', {
	extend: 'fc.store.abstract',
	model: 'lec.model.catalog',
	proxy: {
		type: 'ajax',
		url : '/LECControlModule/LoadLecCatalog',
		extraParams:{dbTable: "LC009_CATALOGUE"},
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
		{
			property : 'LC009_ID',
			direction: 'ASC' 
		}
		],
		autoLoad: false
});



/**
 * Store para la carga del grid de peticiones
 */
Ext.define('lec.store.requests', {
	extend: 'fc.store.abstract',
	model: 'lec.model.requests',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
	proxy: {
		type: 'ajax',
		url : '/LECControlModule/LoadLecGrid',
		reader: {
			type: 'json',
			rootProperty: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'LC003_ID',
	        	 direction: 'DESC' 
	         }
	         ],
	autoLoad: true
});