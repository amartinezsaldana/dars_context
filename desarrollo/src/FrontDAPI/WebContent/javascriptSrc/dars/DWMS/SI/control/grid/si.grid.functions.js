
sgi.getGridId = function getId(gridType){
	return 'sgi.grid'+'_'+gridType;
};

/**
 * Funcion para inciializar el grid de incidencias.
 */
sgi.getGrid = function getGridSgi(gridColumns, preFilter, menuDisable, incType){
	

	var store = Ext.create('sgi.gridDataStore',{
		//Definicion del filtro a aplicar al store de forma generica
		filters: preFilter,
		proxy: {extraParams:{incTypeId: incType, userName: front.globalVariables.userName}
		}
	});
	
	var paginToolbar = Ext.create('Ext.PagingToolbar', {
		itemId: 'sgi.grid.paginToolbar',
		store: store,
		displayInfo: true
	});
	
	var incGrid = Ext.create('sgi.panel.incGrid', {
		//id: sgi.getGridId(),
		id: Ext.id()+'_'+ sgi.getGridId(),
		itemId: 'sgi.grid.inc',
		store: store,
		columns: gridColumns,
		bbar: paginToolbar
	});

	incGrid.down('gridcolumn[dataIndex="STATE_ID"]').menuDisabled = menuDisable;
	incGrid.down('gridcolumn[dataIndex="STATE_ID"]').sortable= !menuDisable;
	
	//Reconfiguracion del grid para a�adir el store y el columnModel
	//incGridAll.reconfigure(store, gridColumns);
	
	return incGrid;
};

