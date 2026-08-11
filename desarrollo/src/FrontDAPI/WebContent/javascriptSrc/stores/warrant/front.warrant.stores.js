/*Store para las peticiones HIA de la funcionalidad de copiar mandamiento*/

/*Store para las peticiones HI1 de la funcionalidad de copiar mandamiento*/
/*
Ext.define('hi1.warrantDataStore', {
	extend: 'Ext.data.Store',
	model: 'sgi.gridDataModel',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
	proxy: {
		type: 'ajax',
		url : '/SGIControlModule/LoadSgiGrid',
		extraParams:{campo_query: 'WARRANT_PK_ID'},
		reader: {
			type: 'json',
			root: 'registros',
			totalProperty: 'totalCount'
		}
	},
	sorters:[
	         {
	        	 property : 'INC_PK_ID',
	        	 direction: 'DESC' 
	         }
	         ],
	         autoLoad: true
});*/
/**
*definicion del store del grid de mandamientos para copia de peticiones
*/
Ext.define('warrant.copy.grid',{
	extend: 'Ext.data.Store',
	model: 'front.grid.gridCopyWarrantReq.model'
});
