
/**
 * Store para la visualizacion de datos en los grids de incidencias
 */
Ext.define('sgi.gridDataStore', {
	extend: 'Ext.data.Store',
	model: 'sgi.gridDataModel',
	remoteFilter: true,
	remoteSort: true,
	pageSize: 30,
	proxy: {
		type: 'ajax',
		url : '/SGIControlModule/LoadSgiGrid',
		extraParams:{campo_query: 'INC_PK_ID', dbTable: 'INCIDENCES'},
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
});