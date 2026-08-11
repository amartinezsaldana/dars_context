/************************** STORE PADRE PARA EL COMBO DE JUZGADOS *******************************/
Ext.define('front.super.StoreCourts', {
	extend: 'Ext.data.Store',
	model: 'front.courtsRecord',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 15,
    proxy: {
        type: 'ajax',
        //La url se definira en los stores que hereden de este.
        //url : DEFINIR EN EL COMBO HIJO,
        /*Todos los combos deberán ir configurados con los estos extra params para su correcto funcionamiento
         * (filtrado, ordenación, etc)*/
        extraParams:{campo_query:'COURT_SHOW', dbTable: 'COURTS'},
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


/**************** STORE PADRE PARA PROCEDURE TYPES **************************/
Ext.define('front.super.StoreProcedureTypes', {
	extend: 'Ext.data.Store',
	model: 'front.procedureTypes',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 0,
    proxy: {
        type: 'ajax',
        //La url se definira en los stores que hereden de este.
        extraParams:{campo_query:'PROCEDURE_TYPE_SHOW', dbTable: "PROCEDURE_TYPES"},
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


/**************** STORE PADRE PARA LOS CSP **************************/
Ext.define('front.super.StoreCsps.Pagin', {
	extend: 'Ext.data.Store',
	model: 'front.cspsRecord',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 15,
	proxy: {
		type: 'ajax',
		//La url se definira en los stores que hereden de este.
		extraParams:{campo_query:'CSP_SHOW', dbTable: "CSPS"},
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
Ext.define('front.super.StoreLeas', {
	extend: 'Ext.data.Store',
	model: 'front.LeasRecord',
	remoteFilter: true,
	remoteSort: true,
	/*Es necesario definir el pagesize como 0 en caso de que no usemos la paginación para evitar
	 el limite del numero de registros a 25*/
	pageSize: 0,
    proxy: {
        type: 'ajax',
        //La url se definira en los stores que hereden de este.
        extraParams:{campo_query:'LEA_SHOW', dbTable: "LEAS", module: front.globalVariables.LEAcomboModuleId},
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