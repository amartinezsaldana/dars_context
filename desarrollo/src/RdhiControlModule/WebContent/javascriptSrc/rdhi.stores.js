
/**************** STORE PARA TIPO DE OBJETIVOS **************************/
Ext.define('rdhi.StoreTipoObjMito', {
	extend: 'Ext.data.Store',
	model: 'rdhi.tipoObjMitoRecord',
    proxy: {
        type: 'ajax',
        url : 'PruebaMito',
        extraParams:{start:0, limit:-1, sort:'ID', dir:'asc',campo_query:'TARGET_DESC'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA SERVICIOS **************************/
Ext.define('rdhi.StoreServices', {
	extend: 'Ext.data.Store',
	model: 'rdhi.servicesRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadServices',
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

/**************** STORE PARA SERVICE BLOCKS **************************/
Ext.define('rdhi.StoreServiceBlocks', {
	extend: 'Ext.data.Store',
	model: 'rdhi.serviceBlocksRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadServiceBlocks',
        extraParams:{start:0, limit:-1, sort:'SB_ID', dir:'asc',campo_query:'SERVICE_BLOCK_SHOW'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'SB_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA CATALOGUE REQUESTS **************************/
Ext.define('rdhi.StoreCatalogueRequests', {
	extend: 'Ext.data.Store',
	model: 'front.catalogueRequestsRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadCatalogueRequests',
        extraParams:{start:0, limit:-1, sort:'CR_ID', dir:'asc',campo_query:'CATALOGUE_REQUEST_SHOW'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'CR_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA PROVINCIAS **************************/
Ext.define('rdhi.StoreProvinces', {
	extend: 'Ext.data.Store',
	model: 'rdhi.provincesRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadProvinces',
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
Ext.define('rdhi.StoreTowns', {
	extend: 'Ext.data.Store',
	model: 'rdhi.townsRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadTowns',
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
Ext.define('rdhi.StoreAddressProvinces', {
	extend: 'Ext.data.Store',
	model: 'rdhi.provincesAddressRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadProvinces',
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
Ext.define('rdhi.StoreAddressTowns', {
	extend: 'Ext.data.Store',
	model: 'rdhi.townsAddressRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadTowns',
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
Ext.define('rdhi.StoreCourts', {
	extend: 'Ext.data.Store',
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


/**************** STORE PARA CSPS **************************/
Ext.define('rdhi.StoreCsps', {
	extend: 'Ext.data.Store',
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


/**************** STORE PARA CSPS CON PAGINACION **************************/
Ext.define('rdhi.StoreCsps.Pagin', {
	extend: 'Ext.data.Store',
	model: 'rdhi.cspsRecord',
	//
	remoteFilter: true,
	remoteSort: true,
	pageSize: 15,
	//
	proxy: {
		type: 'ajax',
		url : 'LoadCsps',
		extraParams:{sort:'CSP_SHOW', dir:'asc',campo_query:'CSP_SHOW', tabla: "Csps"},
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

/**************** STORE PARA PROCEDURE TYPES **************************/
Ext.define('rdhi.StoreProcedureTypes', {
	extend: 'Ext.data.Store',
	model: 'rdhi.procedureTypes',
    proxy: {
        type: 'ajax',
        url : 'LoadProcedureTypes',
        extraParams:{start:0, limit:-1, sort:'PROCEDURE_TYPE_SHOW', dir:'asc',campo_query:'PROCEDURE_TYPE_SHOW', tabla: "Procedure_Types"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'PROCEDURE_TYPE_SHOW',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

/**************** STORE PARA PRIORITIES **************************/
Ext.define('rdhi.StorePriorities', {
	extend: 'Ext.data.Store',
	model: 'rdhi.priorities',
    proxy: {
        type: 'ajax',
        url : 'LoadPriorities',
        extraParams:{start:0, limit:-1, sort:'PRIORITY_ID', dir:'asc',campo_query:'PRIORITY_DESC', tabla: "Priorities"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'PRIORITY_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

/**************** STORE PARA GRID SENT_REQUESTS_ID **************************/
//Ext.define('rdhi.store', {
//	extend: 'Ext.data.Store',
//	model: 'rdhi.gridSentRequests',
//	storeId: 'storeGridSentRequests',
//	remoteFilter: true,
//	remoteSort: true,
//	pageSize: 30,
//    proxy: {
//        type: 'ajax',
//        url : 'LoadGridSentRequests',
//        extraParams:{campo_query:'SENT_REQUEST_PK_ID', tabla: "SENT_REQUESTS"},        
//        reader: {
//            type: 'json',
//            root: 'registros',
//            totalProperty: 'totalCount'
//        }
//    },
//    sorters:[
//         {
//        	 property : 'SENT_REQUEST_PK_ID',
//             direction: 'DESC' 
//         }
//    ],
//    listeners:{
//    	beforeload: function(store, options)
//    	{
//    		var ordenacion = options.getSorters();
//    		if (ordenacion !== null)
//    		{
//    			//Obtenemos la columna por id
//    			//var gridColumn = Ext.getCmp('grid_'+ordenacion[0].config.property+rdhi.globalVariables.formOrGrid);
//    			/*Utilizamos el metodo down del grid para recuperar el valor de la propiedad dataIndex, del componente,
//				en el que hemos hecho clic y cuyo xtype es 'gridcolumn'.*/
//    			var gridColumn = Ext.getCmp(getGridId()).down('gridcolumn[dataIndex='+ordenacion[0].config.property+']');
//    			if ( null!=gridColumn && typeof (gridColumn) != 'undefined' )
//    			{
//    				//Pasamos como parametro extra la tabla en la que esta la columna por la que se va a ordenar
//    				store.proxy.extraParams = {tabla: gridColumn.dbTable};
//    			}
//    		}
//    	}
//    },
//    autoLoad: false
//});

Ext.define('rdhi.store', {
	extend: 'Ext.data.Store',
	model: 'rdhi.gridSentRequests',
	storeId: 'storeGridSentRequests',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
    proxy: {
        type: 'ajax',
        url : 'LoadGridSentRequests',
        extraParams:{campo_query:'SENT_REQUEST_PK_ID', tabla: "SENT_REQUEST_GRID_VIEW"},        
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'SENT_REQUEST_PK_ID',
             direction: 'DESC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA GRID COUNTRIES **************************/
Ext.define('rdhi.StoreNationality', {
	extend: 'Ext.data.Store',
	model: 'rdhi.nationality',
    proxy: {
        type: 'ajax',
        url : 'LoadNationalities',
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

/**************** STORE PARA DATO APORTADO **************************/
Ext.define('rdhi.StoreInputFieldTypes', {
	extend: 'Ext.data.Store',
	model: 'rdhi.inFieldTypesRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadInputFieldTypes',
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
    autoLoad: true
});

/**************** STORE PARA RESPUESTA SOLICITADA **************************/
Ext.define('rdhi.StoreRequestRspDataTypes', {
	extend: 'Ext.data.Store',
	model: 'rdhi.reqRspDataTypeRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadRequestRspDataTypes',
        extraParams:{start:0, limit:-1, sort:'REQ_RSP_DATA_TYPE_ID', dir:'asc',campo_query:'REQ_RSP_DATA_TYPE_SHOW', tabla: "REQUEST_RESPONSE_DATA_TYPES"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'REQ_RSP_DATA_TYPE_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

/**************** STORE LOCAL PARA GENERACIÓN DE PETICIONES CON DIFERENTE DATO SOLICITADO DESDE EL GRID **************************/
Ext.define('rdhi.StoreNewRequestRespuestaSol', {
	extend: 'Ext.data.Store',
    autoDestroy: true,
    model: 'rdhi.multiRequestRespSolDatamodel',
    proxy: {
        type: 'memory',
    },
});

/**************** STORE LOCAL PARA GENERACION DE PETICIONES CON DIFERENTE DATO APORTADO DESDE EL GRID **************************/
Ext.define('rdhi.StoreMultiRequestDatoAportado', {
	extend: 'Ext.data.Store',
    autoDestroy: true,
    model: 'rdhi.multiRequestDatoAportadoModel',
    proxy: {
        type: 'memory'
    },
});


/**************** STORE PARA LEAS **************************/
Ext.define('rdhi.StoreLeas', {
	extend: 'Ext.data.Store',
	model: 'rdhi.LeasRecord',
    proxy: {
        type: 'ajax',
        url : 'LoadLeas',
        extraParams:{start:0, limit:-1, sort:'LEA_ID', dir:'asc',campo_query:'LEA_SHOW', tabla: "LEAS", module: 3},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'LEA_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});


/********************** STORE PARA VISUALIZAR DATOS DE LAS PETICIONES ****************/

// Este store se utilizara para cargar los datos recogidos de la BBDD
Ext.define('rdhi.StoreDataShow', {
	extend: 'Ext.data.Store',
	model: 'rdhi.requestDataShow',
	proxy: {
        type: 'ajax',
        url : 'LoadRequestData',
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    autoLoad: false
});