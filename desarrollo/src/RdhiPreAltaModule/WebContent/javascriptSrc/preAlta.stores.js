/**************** STORE PARA CSPS **************************/
rdhi.StoreCsps = Ext.create('Ext.data.Store', {
	model: 'rdhi.cspsRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadCsps',
        extraParams:{start:0, limit:-1, sort:'CSP_SHOW', dir:'asc',campo_query:'CSP_SHOW', tabla: "Csps"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'CSP_SHOW',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});


/**************** STORE PARA DATO APORTADO **************************/
rdhi.StoreInputFieldTypes = Ext.create('Ext.data.Store', {
	model: 'rdhi.inFieldTypesRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadPreAltaInputFieldTypes',
        extraParams:{start:0, limit:-1, sort:'IN_FIELD_TYPE_ID', dir:'asc',campo_query:'IN_FIELD_TYPE_SHOW', tabla: "INPUT_FIELD_TYPES"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'IN_FIELD_TYPE_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA SERVICIOS **************************/
rdhi.StoreServices = Ext.create('Ext.data.Store', {
	model: 'rdhi.servicesRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadPreAltaServices',
        extraParams:{start:0, limit:-1, sort:'SERVICE_ID', dir:'asc',campo_query:'SERVICE_SHOW', tabla: "Services"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'SERVICE_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/******************STORE PARA grid 3 de PRE-ALTA (parte de datos)***********************/
Ext.define('rdhi.StorePreAltaRequestGrid', {
	extend: 'Ext.data.Store',
	model: 'rdhi.preAltaRequestRecord',
	proxy: {
	    type: 'ajax',
	    url : 'LoadPreAltaRequest',
	    extraParams:{sort:'PREALTA_SHOW', dir:'asc'},
	    reader: {
	        type: 'json',
	        root: 'registros',
	        totalProperty: 'totalCount'
	    }
	},
	sorters:[
	     {
	    	 property : 'CSP_SHOW',
	         direction: 'ASC' 
	     }
	],
	autoLoad: false
});

/******************STORE PARA PRE-ALTA (para insertar)***********************/
rdhi.StorePreAlta = Ext.create('Ext.data.Store', {
	model: 'rdhi.preAltaRecord',
	proxy: {
	    type: 'ajax',
	    url : 'InsertPreAlta',
	    extraParams:{start:0, limit:-1, start:0, limit:-1, sort:'PREALTA_PK_ID', dir:'asc', campo_query: 'PREALTA_PK_ID'},
	    reader: {
	        type: 'json',
	        root: 'registros',
	        totalProperty: 'totalCount'
	    }
	},
	sorters:[
	     {
	    	 property : 'PREALTA_PK_ID',
	         direction: 'ASC' 
	     }
	],
	autoLoad: false
});


/**************** STORE PARA GRID PREALTAS **************************/
Ext.define('rdhi.storePreAltas', {
	extend: 'Ext.data.Store',
	model: 'rdhi.preAltaRecord',
	storeId: 'storePreAltas',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 15,
    proxy: {
        type: 'ajax',
        url : 'LoadPreAlta',
        extraParams:{campo_query:'PREALTA_PK_ID', tabla: "PREALTAS"},        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'PREALTA_PK_ID',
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
    			var gridColumn = Ext.getCmp(getGridPreAltaId()).down('gridcolumn[dataIndex='+ordenacion[0].config.property+']');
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


/******************STORE PARA SOLICTUDES PRE-ALTA (para cargar desde el segundo formulario el segundo grid) ***********************/
Ext.define('rdhi.StoreVisualizacionPreAltaRequest', {
  extend: 'Ext.data.Store',
  model: 'rdhi.preAltaRequestRecordForGrid',
  remoteFilter: true,
  remoteSort: true,
  proxy: {
      type: 'ajax',
      url : 'LoadPreAltaRequest',
      extraParams:{campo_query:'PREALTA_REQUEST_ID', tabla: "PREALTA_REQUESTS"},
      reader: {
          type: 'json',
          root: 'registros',
          totalProperty: 'totalCount'
      }
  },
  sorters:[
       {
         property : 'PREALTA_REQUEST_ID',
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
  			var gridColumn = Ext.getCmp(getGridPreAltaReqId()).down('gridcolumn[dataIndex='+ordenacion[0].config.property+']');
  			var gridPreAlta = Ext.getCmp(getGridPreAltaId());
  			if ( null!=gridColumn && typeof (gridColumn) != 'undefined' )
  			{
  				if (null != gridPreAlta.getSelection()[0] && typeof(gridPreAlta.getSelection()[0]) != 'undefined'){
  					//Pasamos como parametro extra la tabla en la que esta la columna por la que se va a ordenar
  					store.proxy.extraParams = {tabla: gridColumn.dbTable, prealta_pk_id: gridPreAlta.getSelection()[0].getData().PREALTA_PK_ID};
  				}else{
  	  	  			return false;
  	  	  		}
  			
  			}
  			else if (null != gridPreAlta.getSelection()[0] && typeof(gridPreAlta.getSelection()[0]) != 'undefined'){
  	  			store.proxy.extraParams = {tabla: "PREALTA_REQUESTS", prealta_pk_id: gridPreAlta.getSelection()[0].getData().PREALTA_PK_ID};
  	  		}else{
  	  			return false;
  	  		}
  		}
  	}
  },
  autoLoad: false
});

/**************** STORE PARA SALUTATION **************************/
rdhi.StoreSalutation = Ext.create('Ext.data.Store', {
    fields: ['id','salutation'],
    data : [
        {"id":"Sr.", "salutation":"Sr."},
        {"id":"Sra.", "salutation":"Sra."}
    ]
});

/************ STORE PARA TIPO DE NUMERO DE SERIE *****************/
rdhi.StoreSerialType = Ext.create('Ext.data.Store', {
    fields: ['id','type'],
    data : [
        {"id":"IMEI", "type":"IMEI"},
        {"id":"MAC", "type":"MAC"},
        {"id":"Desconocido", "type":"Desconocido"}
    ]
});

/************ STORE PARA MAPDATUM *****************/
rdhi.StoreMapDatum = Ext.create('Ext.data.Store', {
    fields: ['id','mapDatum'],
    data : [
        {"id":"WGS84", "mapDatum":"WGS84"},
        {"id":"eTRS89", "mapDatum":"eTRS89"},
        {"id":"REGCAN95", "mapDatum":"REGCAN95 (no soportado por XSD)"}
    ]
});

/**************** STORE PARA PROVINCIAS **************************/
rdhi.StoreProvinces = Ext.create('Ext.data.Store', {
	model: 'rdhi.provincesRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadPreAltaProvinces',
        extraParams:{start:0, limit:-1, sort:'PROVINCE_NAME', dir:'asc',campo_query:'PROVINCE_NAME', tabla: "Provinces", loadNoIdentificado: 0},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'PROVINCE_NAME',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

/**************** STORE PARA LOCALIDADES **************************/
rdhi.StoreTowns = Ext.create('Ext.data.Store', {
	model: 'rdhi.townsRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadPreAltaTowns',
        extraParams:{start:0, limit:-1, sort:'TOWN_SHOW', dir:'asc',campo_query:'TOWN_SHOW'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'TOWN_SHOW',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA PROVINCIAS ADDRESS **************************/
rdhi.StoreAddressProvinces = Ext.create('Ext.data.Store', {
	model: 'rdhi.provincesAddressRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadPreAltaProvinces',
        extraParams:{start:0, limit:-1, sort:'PROVINCE_NAME', dir:'asc',campo_query:'PROVINCE_NAME', tabla: "Provinces", loadNoIdentificado: 1},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'PROVINCE_NAME',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

/**************** STORE PARA LOCALIDADES ADDRESS **************************/
rdhi.StoreAddressTowns = Ext.create('Ext.data.Store', {
	model: 'rdhi.townsAddressRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadPreAltaTowns',
        extraParams:{start:0, limit:-1, sort:'TOWN_SHOW', dir:'asc',campo_query:'TOWN_SHOW'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'TOWN_SHOW',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA JUZGADOS **************************/
rdhi.StoreCourts = Ext.create('Ext.data.Store', {
	model: 'rdhi.courtsRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadCourts',
        extraParams:{start:0, limit:-1, sort:'COURT_SHOW', dir:'asc',campo_query:'COURT_SHOW'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'COURT_SHOW',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});




/**************** STORE PARA GRID COUNTRIES **************************/
rdhi.StoreNationality = Ext.create('Ext.data.Store', {
	model: 'rdhi.nationality',
    proxy: {
        type: 'ajax',
        url : 'LoadPreAltaNationalities',
        extraParams:{start:0, limit:-1, sort:'COUNTRY_ID', dir:'asc',campo_query:'COUNTRY_NAME', tabla: "Countries"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'COUNTRY_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

