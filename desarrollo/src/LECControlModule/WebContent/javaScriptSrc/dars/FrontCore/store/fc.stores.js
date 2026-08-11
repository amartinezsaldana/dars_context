/**
 * Clase para la definicion de los objetos ExtJs.store comunes a los proyectos de frontEnd
 */


/***********ABSTRACT STORE*************/
Ext.define('fc.store.abstract', {
	extend: 'Ext.data.Store',
	alias: 'store.abstract',
	pageSize: 0,
	remoteSort: true,
	remoteFilter: true,
	autoLoad: false,
	//Recomendable definir la funcion constructor para sobreescribir la configuracion del componente padre
	constructor: function(config) {
		Ext.apply(this, config);
		this.initConfig(config);
		this.callParent(arguments);
	},
	/**
	 * Método para comprobar si existe el registro duplicado en un store
	 * params: 
	 * @store: El estore para el que comprobar los duplicados
	 * @record: record que validar en el store
	 * @ArrExcluded: Array de campos del record que hay que excluir en la comprobacion de duplicados 
	 */
	//hasDuplicateRecord: function (store, record, ArrIncluded){
	hasDuplicateRecord: function (store, record, ArrExcluded){
		var existDuplicated = false;
		//Iteramos por cada uno de los registros del store
		Ext.each(store.data.items, function (storeRecord) {
			//Contador utilizado apra llevar la cuenta de los campos comparados
			var fieldCounter = 0;
			//Contador utilizado para llevar la cuenta de las coincidencias encontradas
			var coincidencesCounter = 0;
			//ArrDEBUG = [];
			Ext.each(record.fields, function (field) {
				//Excluimos las propiedades de la lista a la hora de comparar duplicados
				if(!Ext.Array.contains(ArrExcluded, field.name)){
				//if(Ext.Array.contains(ArrIncluded, field.name)){
					fieldCounter++;
					/* Debido a que las fechas no se pueden comparar del mismo modo que el resto de valores, tenemos que distinguir 
					 * esta compracion de los campos y hacerla a traves del date.getTime()*/
					if(field.type == 'date'){
						if(store.compareDuplicatedDateField(storeRecord.data[field.name], record.data[field.name])){
							coincidencesCounter++;
						}
					}else{
						//Si es igual incrementamos el contador de coincidencias
						if(storeRecord.data[field.name] == record.data[field.name]){
							coincidencesCounter++;
						}
					}
					//ArrDEBUG.push(field.name);
				}
			});
			//Si el numero de coincidencias encontradas y el
			if(fieldCounter == coincidencesCounter){
				existDuplicated = true;
				return existDuplicated;
			}
		});
		return existDuplicated;
	},
	/**
	 * Método para comparar si 2 valores tipo fecha de 2 campos son iguales se usa en la funcion hasDuplicateRecord() 
	 * */
	compareDuplicatedDateField: function(fieldStore, fieldRecord){
		//Comprobamos si los campos tienen un valor válido no nullo
		if(fieldStore || fieldRecord){
			if(fieldStore.getTime() == fieldRecord.getTime()){
				return true
			}
		}else{
			if(fieldStore == fieldRecord){
				return true;
			}
		}
		return false;
	},
	autoload: false
});

/**
 * Definicion de store abstracto para stores locales
 */
Ext.define('fc.store.abstractLocal', {
	extend: 'fc.store.abstract',
	//alias: 'store.abstract',
	pageSize: 0,
	remoteSort: false,
	remoteFilter: false,
	autoLoad: false,
	//Recomendable definir la funcion constructor para sobreescribir la configuracion del componente padre
	constructor: function(config) {
		Ext.apply(this, config);
		this.initConfig(config);
		this.callParent(arguments);
	},
});

/**
 * Store para la carga de datos del combo de operadoras
 */
Ext.define('fc.store.csp', {
	extend: 'fc.store.abstract',
	model: 'fc.model.csp',
	alias: ['store.fc.store.csp'],
	proxy: {
		type: 'ajax',
		//url : '/FrontDAPI/LoadCsps',
		url: 'LoadStoreCsp',
		extraParams:{campo_query:'CSP_SHOW', tabla: "Csps"},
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


/**
 * Store para la carga del combo de prioridades
 */
Ext.define('fc.store.priorities', {
	extend: 'fc.store.abstract',
	//alias:['store.priorities'],
	model: 'fc.model.priorities',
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
		autoLoad: false
});


/**
 * Store para la carga del combo de sistemas de monitorizacion
 */
Ext.define('fc.store.leas', {
	extend: 'fc.store.abstract',
	//alias:['store.leas'],
	model: 'fc.model.leas',
	pageSize: 0,
	proxy: {
		type: 'ajax',
		url : '/FrontDAPI/LoadLeas',
		extraParams:{
			start:0, limit:-1, sort:'LEA_ID', dir:'asc',campo_query:'LEA_SHOW', tabla: "LEAS",
			//TODO usar parametros en lugar de codigo hardcodeado
			userName: fc.globalVariables.connectedUser,
			module: 3	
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
		autoLoad: false
});

/**
 * Store para la carga de datos del como de tipos de procedimientos
 */
Ext.define('fc.store.procTypes', {
	extend: 'fc.store.abstract',
	//alias:['store.procTypes'],
	model: 'fc.model.procTypes',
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



/***************************/
/**
 * Store para la carga de datos del combo de provincias
 */
Ext.define('fc.store.provinces', {
	extend: 'fc.store.abstract',
	//alias:['store.provinces'],
	model: 'fc.model.provinces',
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


/**
 * Store para la carga de datos del combo de ciudades
 */
Ext.define('fc.store.towns', {
	extend: 'fc.store.abstract',
	//alias:['store.towns'],
	model: 'fc.model.towns',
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


/**
 * Store para la carga de datos del combo de paises
 */
Ext.define('fc.store.country', {
	extend: 'fc.store.abstract',
	//alias:['store.country'],
	model: 'fc.model.country',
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
    autoLoad: false
});



/**
 * Store para la carga del combo de juzgados
 */
Ext.define('fc.store.court', {
	extend: 'fc.store.abstract',
	//alias:['store.court'],
	model: 'fc.model.court',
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


/**************** STORE PARA DATO APORTADO **************************/
Ext.define('fc.store.inputTypes', {
	extend: 'fc.store.abstract',
	//alias:['store.inputTypes'],
	model: 'fc.model.inputTypes',
    proxy: {
        type: 'ajax',
        //url : '/RdhiControlModule/LoadInputFieldTypes',
        url : '/FrontDAPI/LoadComboInputTypes',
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
Ext.define('fc.store.services', {
	extend: 'fc.store.abstract',
	//alias:['store.services'],
	model: 'fc.model.services',
    proxy: {
        type: 'ajax',
        url : 'LoadComboServices',
        extraParams:{campo_query:'SERVICE_SHOW', tabla: "SERVICES"},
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



/**************** STORE PARA COMBO GRUPO **************************/
Ext.define('fc.store.adGroups', {
	extend: 'fc.store.abstract',
	//alias:['store.adGroups'],
	model: 'fc.model.adGroup',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 10,
	proxy: {
		type: 'ajax',
		url : '/FrontDAPI/LoadUserGroups',
		extraParams:{ 
			campo_query:'COD_H_NODE_STR',
			userName: fc.globalVariables.connectedUser
		},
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
	         autoLoad: false
});


/**************** STORE PARA COMBO DE DILIGENCIAS **************************/
Ext.define('fc.store.diligTypes', {
	extend: 'fc.store.abstract',
	model: 'fc.model.diligTypes',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 10,
	proxy: {
		type: 'ajax',
		url : 'LoadDiligenciaType',
		extraParams:{campo_query:'LC024_TYPE_DESC' },
		enablePaging: true,
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'LC024_ID',
	        	 direction: 'asc'
	         }
	         ],
	         autoLoad: false
});



/**
 * Store estatico para el filtrado por tipo de operadora.
 */
Ext.define('fc.store.cspType', {
    extend: 'Ext.data.Store',
    model: 'fc.model.cspType',
    data: [
    	{CSP_TYPE_ID: 0, CSP_TYPE_DESC: 'Operadora Virtual'},
    	{CSP_TYPE_ID: 1, CSP_TYPE_DESC: 'Operadora Estandar'},
    	{CSP_TYPE_ID: 2, CSP_TYPE_DESC: 'Todas las operadoras'},
    ]
});


