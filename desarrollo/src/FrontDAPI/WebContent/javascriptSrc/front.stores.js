/**
 * Definicion de los stores para el proyecto de FRONTDAPI
 **/

/**************** STORE PARA PROVINCIAS **************************/
Ext.define('front.StoreProvinces', {
	extend: 'Ext.data.Store',
	model: 'front.provincesRecord',
    proxy: {
        type: 'ajax',
        url : '/FrontDAPI/LoadProvinces',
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
Ext.define('front.StoreTowns', {
	extend: 'Ext.data.Store',
	model: 'front.townsRecord',
    proxy: {
        type: 'ajax',
        url : '/FrontDAPI/LoadTowns',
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
Ext.define('front.StoreCourts', {
	extend: 'Ext.data.Store',
	model: 'front.courtsRecord',
    proxy: {
        type: 'ajax',
        url : '/FrontDAPI/LoadCourts',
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

/**************** STORE PARA PROCEDURE TYPES **************************/
Ext.define('front.StoreProcedureTypes', {
	extend: 'Ext.data.Store',
	model: 'front.procedureTypes',
    proxy: {
        type: 'ajax',
        url : '/FrontDAPI/LoadProcedureTypes',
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

/**************** STORE PARA CSPS **************************/
Ext.define('front.StoreCsps', {
	extend: 'Ext.data.Store',
		model: 'front.cspsRecord',
		proxy: {
			type: 'ajax',
			url : '/FrontDAPI/LoadCsps',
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

/**************** STORE PARA CSPS CON PAGINACION ***********/
Ext.define('front.StoreCsps.Pagin', {
	extend: 'Ext.data.Store',
	model: 'front.cspsRecord',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 15,
	proxy: {
		type: 'ajax',
		url : '/FrontDAPI/LoadCsps',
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

/**************** STORE PARA LEAS **************************/
Ext.define('front.StoreLeas', {
	extend: 'Ext.data.Store',
	model: 'front.LeasRecord',
	/*Es necesario definir el pagesize como 0 en caso de que no usemos la paginaci�n para evitar
	 el limite del numero de registros a 25*/
	pageSize: 0,
    proxy: {
        type: 'ajax',
        /*FIXME cuando se implemente el codigo de asignacion grupos leas esto se corregira*/
        url : '/FrontDAPI/LoadLeas',
        extraParams:{start:0, limit:-1, sort:'LEA_ID', dir:'asc',campo_query:'LEA_SHOW', tabla: "LEAS", module: front.globalVariables.LEAcomboModuleId //},
        	/*Necesitamos pasar como parametro el nombre del usuario y el rol para cargar los leas filtrados correctamente*/
        	/*Ver info en ticket 2963*/
        	, userName: front.globalVariables.connectedUserName 
        	},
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

/**************** STORE PARA El GRID DEL CATALOGO DE PETICIONES HIA **************************/
Ext.define('front.StoreCatalogueRequestsMultiRequestGrid', {
	extend: 'Ext.data.Store',
	model: 'front.catalogueRequestsRecord',
	proxy: {
	    type: 'ajax',
	    url : '/FrontDAPI/LoadHIARequest',
	    extraParams:{start:0, limit:-1, sort:'CATALOGUE_REQUEST_SHOW', dir:'asc', campo_query:'CATALOGUE_REQUEST_SHOW'},
	    reader: {
	        type: 'json',
	        root: 'registros',
	        totalProperty: 'totalCount'
	    }
	},
	sorters:[
	     {
	    	 property : 'CATALOGUE_REQUEST_SHOW',
	         direction: 'ASC' 
	     }
	],
	autoLoad: false
});

/**************** STORE PARA PRIORITIES **************************/
Ext.define('front.StorePrioritiesCD', {
	extend: 'Ext.data.Store',
	model: 'front.prioritiesCD',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadPriorities',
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

/**************** STORE PARA SERVICIOS **************************/
Ext.define('front.StoreServices', {
	extend: 'Ext.data.Store',
	model: 'front.servicesRecord',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadServices',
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

/**************** STORE PARA DATO APORTADO **************************/
Ext.define('front.hiA.StoreInputFieldTypes', {
	extend: 'Ext.data.Store',
	model: 'front.inFieldTypesRecord',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadInputFieldTypes',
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

/**************** STORE PARA GRID COUNTRIES **************************/
Ext.define('front.StoreNationality', {
	extend: 'Ext.data.Store',
	model: 'front.nationality',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadNationalities',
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

/**************** STORE PARA PROVINCIAS ADDRESS **************************/
Ext.define('front.StoreAddressProvinces', {
	extend: 'Ext.data.Store',
	model: 'front.provincesAddressRecord',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadProvinces',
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
Ext.define('front.StoreAddressTowns', {
	extend: 'Ext.data.Store',
	model: 'front.townsAddressRecord',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadTowns',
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

/**************** STORE PARA RESPUESTA SOLICITADA **************************/
Ext.define('front.StoreRequestRspDataTypes', {
	extend: 'Ext.data.Store',
	model: 'front.reqRspDataTypeRecord',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadRequestRspDataTypes',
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

/**************** STORE PARA SERVICE BLOCKS **************************/
Ext.define('front.StoreServiceBlocks', {
	extend: 'Ext.data.Store',
	model: 'front.serviceBlocksRecord',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadServiceBlocks',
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

/**************** STORE PARA TIPOS DE INTERCEPTION_MODE **************************/
Ext.define('front.StoreInterceptionMode', {
	extend:	'Ext.data.Store',
	model: 'front.interceptionModeRecord',
    proxy: {
        type: 'ajax',
        url : '/Hi1ControlModule/LoadInterceptionMode',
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
             direction: 'DESC' 
         }
    ],
    autoLoad: true
});

/**************** STORE PARA PRIORITIES **************************/
Ext.define('front.StorePrioritiesILC', {
	extend:	'Ext.data.Store',
	model: 'front.prioritiesILC',
    proxy: {
        type: 'ajax',
        url : '/Hi1ControlModule/LoadPriorities',
        extraParams:{start:0, limit:-1, sort:'HI1_PRIORITY_ID', dir:'asc',campo_query:'HI1_PRIORITY_DESC', tabla: "HI1_PRIORITIES"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'HI1_PRIORITY_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

/**************** STORE PARA TIPO DE PETICION para HI1**************************/
Ext.define('front.StoreHi1RequestType', {
	extend:	'Ext.data.Store',
	model: 'front.hi1RequestTypesRecord',
    proxy: {
        type: 'ajax',
        url : '/Hi1ControlModule/LoadHi1RequestTypes',
        extraParams:{start:0, limit:-1, sort:'HI1_REQUEST_TYPE_ID', dir:'asc',campo_query:'HI1_REQUEST_TYPE_NAME', tabla: "HI1_REQUEST_TYPE"},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'HI1_REQUEST_TYPE_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});

/**************** STORE PARA TIPO DE INTERCEPTACION TELEFONICA **************************/
Ext.define('front.StoreInterceptionCriteriaId', {
	extend: 'Ext.data.Store',
	model: 'front.hi1InterceptionCriteriaRecord',
    proxy: {
        type: 'ajax',
        url : '/Hi1ControlModule/LoadInterceptionCriteria',
        extraParams:{start:0, limit:-1, sort:'INTERCEPTION_CRITERIA_ID', dir:'asc',campo_query:'INPUT_FIELD_TYPE_VALUE'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'INTERCEPTION_CRITERIA_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA CATALOGUE REQUESTS **************************/
Ext.define('front.StoreCatalogueRequests', {
	extend: 'Ext.data.Store',
	model: 'front.catalogueRequestsRecord',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadCatalogueRequests',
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

/**************** STORE PARA COMBO PHONE CODE **************************/
Ext.define('front.StorePhoneCode', {
	extend: 'Ext.data.Store',
	model: 'front.nationality',
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadPhoneCodes',
        extraParams:{start:0, limit:-1, sort:'COUNTRY_ID', dir:'asc',campo_query:'PHONE_CODE', tabla: "Countries"},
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

/**************** STORE PARA COMBO GRUPO **************************/
Ext.define('front.StoreCodGrupo', {
	extend: 'Ext.data.Store',
	model: 'front.UserGroupRecord',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 10,
	proxy: {
		type: 'ajax',
		url : '/FrontDAPI/LoadUserGroups',
		extraParams:{ sort:'AD_H_NODE_STR',dir:'asc',campo_query:'COD_H_NODE_STR' },
		enablePaging: true,
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'AD_H_NODE_STR',
	        	 direction: 'asc'
	         }
	         ],
	         autoLoad: true
});
/**************** STORE PARA TIPO DE RED. NETWORK_ID **************************/
Ext.define('front.hi1StoreNetworkId', {
	extend: 'Ext.data.Store',
	model: 'front.hi1NetworkIdModel',
    proxy: {
        type: 'ajax',
        url : '/Hi1ControlModule/LoadNetworks',
        extraParams:{start:0, limit:-1, sort:'NETWORK_ID', dir:'asc',campo_query:'NETWORK_SHOW'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'NETWORK_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: false
});

/**************** STORE PARA DELIVERY_AUDIO_TYPE. IS_STEREO **************************/
Ext.define('front.StoreIsStereo', {
	extend: 'Ext.data.Store',
	model: 'front.hi1StoreIsStereoRecord',
    proxy: {
        type: 'ajax',
        url : '/Hi1ControlModule/LoadDeliveryAudioType',
        extraParams:{start:0, limit:-1, sort:'HI1_DELIVERY_AUDIO_TYPE_ID', dir:'asc',campo_query:'HI1_DELIVERY_AUDIO_TYPE_SHOW'},
        reader: {
            type: 'json',
            root: 'registros',
            totalProperty: 'totalCount'
        }
    },
    sorters:[
         {
        	 property : 'HI1_DELIVERY_AUDIO_TYPE_ID',
             direction: 'ASC' 
         }
    ],
    autoLoad: true
});


/**
 * Store estatica cn los tipos de formato de LIID
 */
Ext.define('front.store.liidFormat', {
    extend: 'Ext.data.Store',
    model: 'front.hi1LiidFormatModel',
    data: [
    	{LIID_FORMAT_ID: 0, LIID_FORMAT_DESC: 'Alfanumérico'},
    	{LIID_FORMAT_ID: 1, LIID_FORMAT_DESC: 'Numérico'},
    	{LIID_FORMAT_ID: 2, LIID_FORMAT_DESC: 'Manual'},
    ]
});
