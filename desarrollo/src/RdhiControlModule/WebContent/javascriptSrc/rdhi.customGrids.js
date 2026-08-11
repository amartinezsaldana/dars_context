/**
 * Definicion de los grids que mostraremossegun si tienen algun
 * filtrado por defecto de la columna RDHI_STATE 
 */
function getGridTodas(){
	/*Grid por defecto sin filtro, cargara todos las peticiones*/
	defaultStore = Ext.create('rdhi.store',{});
			
	rdhiGrid = Ext.create('rdhi.Grid', {
		store: defaultStore,
		bbar: Ext.create('Ext.PagingToolbar', {
			   id:'rdhiGridPaginationId'+rdhi.globalVariables.formOrGrid,
		       store: defaultStore,
		       displayInfo: true
		   }),
	});

	if(!ad.actionVariables.CDVerPrioridadPet){
		rdhiGrid.down('gridcolumn[dataIndex="PRIORITY_ID"]').hidden = true;
	}
	
	
	return rdhiGrid;
}

function getGridPendientes(){
	/*Grid filtrado por defecto con estado (3 , 4) */
	storeStateSentAdmin = Ext.create('rdhi.store',{
			    filters: [{
			    	property: 'RDHI_STATE',
			    	operator: 'IN',
			    	value: '3,4',
			    	anyMatch: true,
			    	dbTable: 'SENT_REQUEST_GRID_VIEW',
			    	type: 'list'
			     }]
			});
			
	rdhiGridStateSentAdmin = Ext.create('rdhi.Grid', {
		store: storeStateSentAdmin,
		bbar: Ext.create('Ext.PagingToolbar', {
			   id:'rdhiGridPaginationId'+rdhi.globalVariables.formOrGrid,
		       store: storeStateSentAdmin,
		       displayInfo: true
		   })
	});
	
	if(!ad.actionVariables.CDVerPrioridadPet){
		rdhiGridStateSentAdmin.down('gridcolumn[dataIndex="PRIORITY_ID"]').hidden = true;
	}
	overrideRDHIStateFilter(rdhiGridStateSentAdmin);
	
	return rdhiGridStateSentAdmin;
}

function getGridTramitadas(){
	/*Grid filtrado por defecto por el estado (5) Confirmados */
	storeStateConfirmed = Ext.create('rdhi.store',{
				filters: [{		         
			         property: 'RDHI_STATE',
			         //operator: '=',
			         operator: 'IN',
			         anyMatch: true,
			         value: 5,
			         dbTable: 'SENT_REQUEST_GRID_VIEW',
			         //type: 'NUMERIC'
			         type: 'list'
			     }] 
			});
	rdhiGridStateConfirmed = Ext.create('rdhi.Grid', {
		store: storeStateConfirmed,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'rdhiGridPaginationId'+rdhi.globalVariables.formOrGrid,
		       store: storeStateConfirmed,
		       displayInfo: true
		   })
	});
	
	rdhiGridStateConfirmed.columns[0].menuDisabled = true;
	rdhiGridStateConfirmed.columns[0].sortable= false;
	
	if(!ad.actionVariables.CDVerPrioridadPet){
		rdhiGridStateConfirmed.down('gridcolumn[dataIndex="PRIORITY_ID"]').hidden = true;
	}
	
	return rdhiGridStateConfirmed;
	
}

function getGridActivas(){
	/*Grid filtrado por defecto por el estado (7) enviado CSP */
	storeStateSentCSP = Ext.create('rdhi.store',{
				filters: [{
					 property: 'RDHI_STATE',
			         //operator: '=',
					 operator: 'IN',
					 anyMatch: true,
			         value: 7,
			         dbTable: 'SENT_REQUEST_GRID_VIEW',
			         //type: 'NUMERIC'
			         type: 'list'
			     }] 
			});
	rdhiGridStateSentCSP = Ext.create('rdhi.Grid', {
		store: storeStateSentCSP,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'rdhiGridPaginationId'+rdhi.globalVariables.formOrGrid,
		       store: storeStateSentCSP,
		       displayInfo: true
		   })
	});
	
	rdhiGridStateSentCSP.columns[0].menuDisabled = true;
	rdhiGridStateSentCSP.columns[0].sortable= false;
	
	if(!ad.actionVariables.CDVerPrioridadPet){
		rdhiGridStateSentCSP.down('gridcolumn[dataIndex="PRIORITY_ID"]').hidden = true;
	}
	
	return rdhiGridStateSentCSP;
	
}

/*Grid de peticiones rechazadas*/
function getGridRechazadas(){
	/*Grid filtrado por defecto por el estado (6) Rechazado */
	storeStateRejected = Ext.create('rdhi.store',{
				filters: [{
					 property: 'RDHI_STATE',
			         //operator: '=',
					 operator: 'IN',
					 anyMatch: true,
			         value: 6,
			         dbTable: 'SENT_REQUEST_GRID_VIEW',
			         //type: 'NUMERIC'
			         type: 'list'
			     }] 
			});
	rdhiGridStateRejected = Ext.create('rdhi.Grid', {
		store: storeStateRejected,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'rdhiGridPaginationId'+rdhi.globalVariables.formOrGrid,
		       store: storeStateRejected,
		       displayInfo: true
		   })
	});
	
	rdhiGridStateRejected.columns[0].menuDisabled = true;
	rdhiGridStateRejected.columns[0].sortable= false;
	
	if(!ad.actionVariables.CDVerPrioridadPet){
		rdhiGridStateRejected.down('gridcolumn[dataIndex="PRIORITY_ID"]').hidden = true;
	}
	
	return rdhiGridStateRejected;
	
}

/*funcion que usaremos para modificar las opciones del filtro de la columna RDHI_STATE*/
function overrideRDHIStateFilter(gridToChange){
	
	/*Accedemos a la columna que queremos modificar*/	
	var column = gridToChange.down('gridcolumn[dataIndex="RDHI_STATE"]');
	/*Pasamos los valores correspondientes a las opciones.*/
	//column.filter.options =[['3','Enviado al Administrador'], ['4','Visto por Administrador']];
	column.filter.options =[[3,'Enviado al Administrador'], [4,'Visto por Administrador']];
	/*Recargamos el menu para mostrar las opciones nuevas del menu.*/
	column.filter.menu=column.filter.createMenu();

}

function filtrarColumnas(grid){
	var priorityColumn = gridToChange.columnManager.getColumns()[6];
	priorityColumn.setHidden(true);
}

function getGridId(){
	return 'rdhiGridId'+rdhi.globalVariables.formOrGrid;
}
