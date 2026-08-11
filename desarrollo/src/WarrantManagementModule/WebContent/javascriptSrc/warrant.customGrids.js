/**
 * Funcion para obtener el id del grid
 * @returns {String}
 */

function getGridId(){
	return 'warrantGridId'+warrant.globalVariables.formOrGrid;
}

function getGridTodos(){
	/*Grid por defecto sin filtro, cargara todos las peticiones*/
	storeGridAdmin = Ext.create('warrant.store',{
		filters: [{
			property: 'WARRANT_STATE_ID',
	    	operator: 'IN',
	    	value: '1,2',
	    	anyMatch: true,
	    	dbTable: 'WARRANTS_GRID_VIEW',
	    	type: 'list'
	    }
	] });
			
	warrantGridAdmin = Ext.create('warrant.Grid', {
		store: storeGridAdmin,
		itemId: 'warrantGrid_pending',
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'warrantGridPaginationId'+warrant.globalVariables.formOrGrid,
		    store: storeGridAdmin,
		    displayInfo: true
		   })
	});
	
	return warrantGridAdmin;
}

function getGridTramitados(){
	/*Grid por defecto sin filtro, cargara todos las peticiones*/
	storeGridAdmin = Ext.create('warrant.store',{
		filters: [{
			property: 'WARRANT_STATE_ID',
	    	operator: 'IN',
	    	value: '3',
	    	anyMatch: true,
	    	dbTable: 'WARRANTS_GRID_VIEW',
	    	type: 'list'
		}
	] });
			
	warrantGridAdmin = Ext.create('warrant.Grid', {
		store: storeGridAdmin,
		itemId: 'warrantGrid_sent',
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'warrantGridPaginationId'+warrant.globalVariables.formOrGrid,
		    store: storeGridAdmin,
		    displayInfo: true
		   })
	});
	
	return warrantGridAdmin;
}

/*Funcion utilizada para recargar el grid cuya id pasamos como parametro*/
function reloadGridByCompId(gridId){

	Ext.getCmp(gridId).store.load();
}