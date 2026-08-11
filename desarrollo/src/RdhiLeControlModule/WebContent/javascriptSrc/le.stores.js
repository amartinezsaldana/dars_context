/**************** STORE PARA El GRID DEL CATALOGO DE PETICIONES HIA **************************/
le.StoreMultiRequestGrid = Ext.create('Ext.data.Store', {
	model: 'le.modelGridSentRequests',
	proxy: {
	    type: 'ajax',
	    url : 'LoadHIAFilteredRequest',
	    extraParams:{start:0, limit:-1, sort:'CREATION_DATE', dir:'asc', campo_query:'CREATION_DATE'},
	    reader: {
	        type: 'json',
	        root: 'registros',
	        totalProperty: 'totalCount'
	    }
	},
	sorters:[
	     {
	    	 property : 'CREATION_DATE',
	         direction: 'ASC' 
	     }
	],
	autoLoad: false
});


/************************* STORE PARA El GRID DEL PETICIONES LE ******************************/
//le.StoreDLERequestGrid = Ext.create('Ext.data.Store', {
//	model: 'le.modelGridDEL',
//	proxy: {
//	    type: 'ajax',
//	    url : 'LoadDLEGrid',
//	    extraParams:{start:0, limit:-1, sort:'LE_DATE', dir:'asc', campo_query:'LE_DATE'},
//	    reader: {
//	        type: 'json',
//	        root: 'registros',
//	        totalProperty: 'totalCount'
//	    }
//	},
//	sorters:[
//	     {
//	    	 property : 'LE_DATE',
//	         direction: 'ASC' 
//	     }
//	],
//	autoLoad: false
//});
//
///**************** STORE PARA GRID SENT_REQUESTS_ID **************************/
Ext.define('le.modelGridDEL', {
	extend: 'Ext.data.Store',
	model: 'le.modelGridDEL',
	storeId: 'storeGridDLE',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadDLEGrid',
        extraParams:{campo_query:'LE_DATE', tabla: "DWMS_LEGAL_EVIDENCES"},        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'LE_DATE',
             direction: 'ASC' 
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