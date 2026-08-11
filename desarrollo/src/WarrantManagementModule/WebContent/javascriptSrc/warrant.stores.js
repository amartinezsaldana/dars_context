/**************** STORE PARA GRID DEL MÓDULO MANDAMIENTOS JUDICIALES **************************/
Ext.define('warrant.store', {
	extend: 'Ext.data.Store',
	model: 'warrant.gridWarrants',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadGridWarrants',
        extraParams:{campo_query:'WARRANT_PK_ID', tabla: 'WARRANTS'},        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'WARRANT_PK_ID',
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


/**************** STORE PARA GRID DEL MÓDULO MANDAMIENTOS JUDICIALES PARA PETICIONES HIA **************************/
Ext.define('warrant.storeRequestHIA', {
	extend: 'Ext.data.Store',
	model: 'warrant.gridWarrantsRequestHIA',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadGridRequestsHIA',
        extraParams:{campo_query:'SENT_REQUEST_PK_ID', tabla: "SENT_REQUESTS" },        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'SENT_REQUEST_PK_ID',
             direction: 'DESC',
         }
    ],
    listeners:{
    	beforeload: function(store, options)
    	{
    		var ordenacion = options.getSorters();
    		if (ordenacion !== null){
    			/*Este STORE se utiliza en la ventana de visualización de datos del módulo de Mandamientos Judiciales. 
    			 *Por lo que tenemos que coger el id del grid de la ventana de dentro para poder ordenar correctamente*/
    			var windowId = 'requestGridHIA'+warrant.globalVariables.formOrGrid;
    			//Comprobamos que el grid tiene ventana
    			if (Ext.getCmp(windowId)!=null){
    				var gridColumn = Ext.getCmp(windowId).down('gridcolumn[dataIndex='+ordenacion[0].config.property+']');
        			if ( null!=gridColumn && typeof (gridColumn) != 'undefined'){
        				//Pasamos como parametro extra la tabla en la que esta la columna por la que se va a ordenar
        				store.proxy.extraParams = {tabla: gridColumn.dbTable};
        			}
    			}
    		}
    	}
    },
    autoLoad: false
});

/**************** STORE PARA GRID DEL MÓDULO MANDAMIENTOS JUDICIALES PARA PETICIONES HI1 **************************/
Ext.define('warrant.storeRequestsHi1', {
	extend: 'Ext.data.Store',
	model: 'warrant.gridWarrantsRequestHi1',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadGridRequestsHi1',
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
             direction: 'DESC',
         }
    ],
    listeners:{
    	beforeload: function(store, options)
    	{
    		var ordenacion = options.getSorters();
    		if (ordenacion !== null)
    		{
    			/*Este STORE se utiliza en la ventana de visualización de datos del módulo de Mandamientos Judiciales. 
    			 *Por lo que tenemos que coger el id del grid de la ventana de dentro para poder ordenar correctamente*/
    			var windowId = 'requestGridHI1'+warrant.globalVariables.formOrGrid;
    			//Comprobamos que el grid tiene ventana
    			if (Ext.getCmp(windowId)!=null){
    				var gridColumn = Ext.getCmp(windowId).down('gridcolumn[dataIndex='+ordenacion[0].config.property+']');
        			if ( null!=gridColumn && typeof (gridColumn) != 'undefined'){
        				//Pasamos como parametro extra la tabla en la que esta la columna por la que se va a ordenar
        				store.proxy.extraParams = {tabla: gridColumn.dbTable};
        			}
    			}
    		}
    	}
    },
    autoLoad: false
});
