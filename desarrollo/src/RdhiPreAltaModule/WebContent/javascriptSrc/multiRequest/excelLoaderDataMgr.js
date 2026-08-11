

/* -------------------------------- MODELOS -------------------------------- */
/***** SERVICES COMBO DATA MODEL ******/
Ext.define('prealta.excel.model.services', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'SERVICE_ID', type: 'int'},
		{name: 'SERVICE_VALUE', type: 'string'},
		{name: 'SERVICE_SHOW', type: 'string'},
		{name: 'SERVICE_DESC', type: 'string'}
	]
});


/***** INPUT_TYPE COMBO DATA MODEL ******/
Ext.define('prealta.excel.model.inputTypes', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'IN_FIELD_TYPE_ID', type: 'int'},
		{name: 'IN_FIELD_TYPE_VALUE', type: 'string'},
		{name: 'IN_FIELD_TYPE_SHOW', type: 'string'},
		{name: 'IN_FIELD_TYPE_DESC', type: 'string'}
	]
});


/**
 * Modelo de datos para el grid de seleccion de peticiones del catalogo.
 */
Ext.define('prealta.excel.model.catalog', {
	extend: 'fc.model.abstract',
	fields: [
		{name: 'CR_ID', type: 'int'},
		{name: 'CATALOGUE_REQUEST_ID', type: 'int'},
		{name: 'CATALOGUE_REQUEST_VALUE', type: 'string'},
		{name: 'CATALOGUE_REQUEST_SHOW', type: 'string'},
		{name: 'INPUT_FIELD_ID', type: 'int'},
		{name: 'CATALOGUE_REQUEST_DESC', type: 'string'},
		{name: 'SERVICE_ID', type: 'int'},
		{name: 'SERVICE_BLOCK_ID', type: 'int'},
		{name: 'DATA_CATEGORY_ID', type: 'int'},
		{name: 'QUERY_TYPE_ID', type: 'int'},
		{name: 'REQUEST_FIELD_ID', type: 'int'}
		]
});


/* -------------------------------- STORES -------------------------------- */

/**************** STORE PARA SERVICIOS **************************/
Ext.define('prealta.excel.store.services', {
	extend: 'fc.store.abstract',
	model: 'prealta.excel.model.services',
	remoteFilter: true,
	remoteSort: true,
    proxy: {
        type: 'ajax',
        url: '/RdhiControlModule/LoadServices',
        extraParams:{start:0, limit:-1, sort:'SERVICE_ID', dir:'ASC', campo_query:'SERVICE_SHOW', tabla: "SERVICES"},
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
Ext.define('prealta.excel.store.inputTypes', {
	extend: 'fc.store.abstract',
	model: 'prealta.excel.model.inputTypes',
	remoteFilter: true,
	remoteSort: true,
    proxy: {
        type: 'ajax',
        url : '/RdhiControlModule/LoadInputFieldTypes',
        extraParams:{start:0, limit:-1, sort:'IN_FIELD_TYPE_ID', dir:'ASC',campo_query:'IN_FIELD_TYPE_SHOW', tabla: "INPUT_FIELD_TYPES"},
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

/**
 * Store para la carga de las peticiones del catalogo de conservacion de datos
 */
Ext.define('prealta.excel.store.catalog', {
	extend: 'fc.store.abstract',
	model: 'prealta.excel.model.catalog',
	remoteFilter: true,
	remoteSort: true,
	proxy: {
		type: 'ajax',
		url: '/FrontDAPI/LoadComboCatalogDr',
		extraParams:{dbTable: "CATALOGUE_REQUESTS"},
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

