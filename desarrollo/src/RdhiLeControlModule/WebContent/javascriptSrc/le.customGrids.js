/**
 * Función que devuelve el ID de cualquiera de los grids
 * @returns {String}
 */
function getGridId(){
	return 'leGridId'+le.globalVariables.formOrGrid;
}

/**
 * Función que devuelve el grid que contiene las Evidencias Legales de todos los estados
 * @returns
 */
function getGridOperator(){
	defaultStore = Ext.create('le.modelGridDEL',{});
			
	leGrid = Ext.create('le.Grid', {
		store: defaultStore,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'leGridPaginationId'+le.globalVariables.formOrGrid,
		       store: defaultStore,
		       displayInfo: true
		   })
	});
	
	return leGrid;
}

/**
 * Función que devuelve el grid de Evidencias Legales PENDIENTES
 * @returns
 */
function getGridPendientes(){
	defaultStore = Ext.create('le.modelGridDEL',{
		filters: [{
	         property: 'LE_STATE_ID',
	         operator: '=',
	         value: 1
	     }] 
	});
			
	leGrid = Ext.create('le.Grid', {
		store: defaultStore,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'leGridPaginationId'+le.globalVariables.formOrGrid,
		       store: defaultStore,
		       displayInfo: true
		   })
	});
	
	return leGrid;
}

/**
 * Función que devuelve el grid de Evidencias Legales EN CURSO
 * @returns
 */
function getGridEnCurso(){
	defaultStore = Ext.create('le.modelGridDEL',{
		filters: [{
	         property: 'LE_STATE_ID',
	         operator: '=',
	         value: 2
	     }] 
	});
			
	leGrid = Ext.create('le.Grid', {
		store: defaultStore,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'leGridPaginationId'+le.globalVariables.formOrGrid,
		       store: defaultStore,
		       displayInfo: true
		   })
	});
	
	return leGrid;
}

/**
 * Función que devuelve el grid de Evidencias Legales FINALIZADAS
 * @returns
 */
function getGridFinalizadas(){
	defaultStore = Ext.create('le.modelGridDEL',{
		filters: [{
	         property: 'LE_STATE_ID',
	         operator: '=',
	         value: 3
	     }] 
	});
			
	leGrid = Ext.create('le.Grid', {
		store: defaultStore,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'leGridPaginationId'+le.globalVariables.formOrGrid,
		       store: defaultStore,
		       displayInfo: true
		   })
	});
	
	return leGrid;
}

/**
 * Función que devuelve el grid de Evidencias Legales FALLIDAS
 * @returns
 */
function getGridFallidas(){
	defaultStore = Ext.create('le.modelGridDEL',{
		filters: [{
	         property: 'LE_STATE_ID',
	         operator: '=',
	         value: 4
	     }] 
	});
			
	leGrid = Ext.create('le.Grid', {
		store: defaultStore,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'leGridPaginationId'+le.globalVariables.formOrGrid,
		       store: defaultStore,
		       displayInfo: true
		   })
	});
	
	return leGrid;
}