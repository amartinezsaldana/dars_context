/**
 * Store para la carga del grid de oficios
 */
Ext.define('ofi.store.oficios', {
	extend: 'fc.store.abstract',
	model: 'ofi.model.oficios',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
	proxy: {
		type: 'ajax',
		url : '/LECControlModule/LoadOfiGrid',
		reader: {
			type: 'json',
			rootProperty: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'LC002_ID',
	        	 direction: 'DESC' 
	         }
	         ],
	autoLoad: true
});



/**
 * Store para la carga del grid de peticiones de Lecrim de un Oficio
 */
Ext.define('ofi.store.lecRequests', {
	extend: 'Ext.data.Store',
	model: 'lec.model.requests',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadLecGrid',
        extraParams:{campo_query:'LC003_ID', tabla: "V001_LECRIM_REQUESTS" },        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'LC003_ID',
             direction: 'DESC',
         }
    ],
    autoLoad: true
});