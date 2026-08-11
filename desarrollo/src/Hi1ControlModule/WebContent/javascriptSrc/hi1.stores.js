/**
 * Fichero donde se configuran los stores de HI1
 */

/**************** STORE PARA TIPOS DE INTERCEPTION_MODE **************************/

hi1.StoreInterceptionMode = Ext.create('Ext.data.Store', {
	model: 'hi1.interceptionMode',
    proxy: {
        type: 'ajax',
        url : 'LoadInterceptionMode',
        extraParams:{start:0, limit:-1, sort:'INTERCEPTION_MODE_ID', dir:'asc',campo_query:'INTERCEPTION_MODE_DESC', tabla: 'HI1_INTERCEPTION_MODE_TYPES'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'INTERCEPTION_MODE_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});


/**************** STORE PARA GRID HI1_REQUESTS_ID **************************/
Ext.define('hi1.store', {
	extend: 'Ext.data.Store',
	model: 'hi1.gridSentRequests',
	storeId: 'hi1StoreGridSentRequests',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadGridHi1Requests',
        extraParams:{campo_query:'HI1_REQUEST_PK_ID', tabla: "HI1_REQUESTS"},        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'HI1_REQUEST_PK_ID',
             direction: 'DESC' 
         }
    ],
    listeners:{
    	beforeload: function(store, options)
    	{
    		var ordenacion = options.getSorters();
    		if (ordenacion !== null)
    		{
    			//Obtenemos la columna por id
    			//var gridColumn = Ext.getCmp('grid_'+ordenacion[0].config.property+rdhi.globalVariables.formOrGrid);
    			/*Utilizamos el metodo down del grid para recuperar el valor de la propiedad dataIndex, del componente,
				en el que hemos hecho clic y cuyo xtype es 'gridcolumn'.*/
    			var gridColumn = Ext.getCmp(getGridId()).down('gridcolumn[dataIndex='+ordenacion[0].config.property+']');
    			if ( null!=gridColumn && typeof (gridColumn) != 'undefined' )
    			{
    				//Pasamos como parametro extra la tabla en la que esta la columna por la que se va a ordenar
    				store.proxy.extraParams = {tabla: gridColumn.dbTable};
    			}
    		}
    	}
    },
    autoLoad: false
});


/**************** STORE PARA GRID HI1_REQUESTS_ID **************************/
Ext.define('hi1Child.store', {
	extend: 'Ext.data.Store',
	model: 'hi1.gridSentRequests',
	storeId: 'hi1ChildStoreGridSentRequests',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadGridHi1ChildRequests',
        extraParams:{campo_query:'HI1_REQUEST_PK_ID', tabla: "HI1_REQUESTS"},        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'HI1_REQUEST_PK_ID',
             direction: 'DESC' 
         }
    ],
    autoLoad: false
});