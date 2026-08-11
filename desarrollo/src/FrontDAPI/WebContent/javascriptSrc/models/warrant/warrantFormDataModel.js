/**
*definicion del modelo para el panel de warrants
*/
Ext.define('TextWarrantsFields', {
    extend: 'Ext.data.Model',
    fields: [
             {name: 'PROVINCE_ID', type: 'int'},
	         {name: 'TOWN_ID', type: 'int'},
	         {name: 'COURT_ID', type: 'int'},
	         {name: 'PROCEDURE_TYPE_ID', type: 'int'},
	         {name: 'PROCEDURE_NUMBER', type: 'string'},
	         {name: 'NUM_REF_INTERNA', type: 'string'},
	         {name: 'CSP_ID', type: 'int'},
	         {name: 'LEA_ID', type: 'int'},
	         {name: 'COD_GRUPO', type: 'string'},
	         {name: 'WARRANT_DOCUMENT_DATE', type: 'date', dateFormat: 'YmdHis*'},
	         {name: 'WARRANT_ATTACHMENT_ID', type: 'int'},
	         {name: 'WARRANT_FILE', type: 'string'},
	         {name: 'WARRANT_ID_XML', type: 'string'}
]});
/**
*definicion del modelo para el grid de mandamientos de copia de peticiones
*/
Ext.define('front.grid.gridCopyWarrantReq.model', {
    extend: 'Ext.data.Model',
    fields: [
    	{ 
    	name: 'hi1_pk_ids',
    	type: 'auto' },
    	{
        name: "Juzge",
        type: 'string'
    }, {
        name: "Group",
        type: 'string'
    }, {
        name: "CSP",
        type: 'string'
    }, {
        name: "WarrantDate",
        type: 'date', 
        dateFormat: 'd/m/Y'
    }, {
        name: "ProcedureNumber",
        type: 'string'
    }, {
        name: "ProcedureType",
        type: 'string'
    }, {
        name: "PetitionType",
        type: 'string'
    }
    , {
        name: "CSP_ID",
        type: 'int'
    }, {
        name: "PROCEDURE_TYPE_ID",
        type: 'int',
    },
    {
        name: "COURT_ID",
        type: 'int'
    }, {
        name: "LEA_ALIAS",
        type: 'string'
    },
    {
        name: "NUM_REF_INTERNA",
        type: 'int'
    }, {
        name: "USER_COD_GRUPO",
        type: 'string'
    }, {
        name: "WARRANT_ATTACHMENT_ID",
        type: 'int'
    }, {
        name: "NUM_CONTAINED_REQUESTS",
        type: 'int'
    }, {
    	name: "PETITION_TYPE",
    	type: 'string'
    }, {
    	name: "WARRANT_ID_XML",
    	type: 'string'
    },
	{
    	name: 'ESPECIALIDAD', 
    	type:'string'
    },
	{
    	name: 'UNIDAD', 
    	type:'string'
    }
    ]
});