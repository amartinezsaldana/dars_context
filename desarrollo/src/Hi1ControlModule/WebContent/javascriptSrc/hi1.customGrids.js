/**
 * Funcion para obtener el id del grid
 * @returns {String}
 */

function getGridId(){
	return 'hi1GridId'+hi1.globalVariables.formOrGrid;
}

/**
 * Definicion de los grids que mostraremos para cada tipo de usuario (operador y admin) y segun si tienen algun
 * filtrado por defecto de la columna HI_STATE_ID
 */
/** 
 * Grid (Todas las Solicitudes) 
 */
function getGridTodas(){
	/*Grid por defecto sin filtro, cargara todos las peticiones*/
	storeGridOperator = Ext.create('hi1.store',{});
			
	hi1GridOperator = Ext.create('hi1.Grid', {
		store: storeGridOperator,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'hi1GridPaginationId'+hi1.globalVariables.formOrGrid,
		       store: storeGridOperator,
		       displayInfo: true
		   })
	});
	
	return hi1GridOperator;
}

/**
 * Grid Pendientes(Enviadas al Admin y sin confirmar) 
 * @returns
 */

function getGridPendientes(){
	/*Grid filtrado por defecto con estado (3 , 4) visto por administrador*/
	storeGridPending = Ext.create('hi1.store',{
			    filters: [{
			    	property: 'HI_STATE_ID',
			    	operator: 'IN',
			    	value: '3,4',
			    	anyMatch: true,
			    	dbTable: 'HI1_REQUEST_GRID_VIEW',
			    	type: 'list'
			     }]
			});
			
	hi1GridStateSentAdmin = Ext.create('hi1.Grid', {
		store: storeGridPending,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'hi1GridPaginationId'+hi1.globalVariables.formOrGrid,
		       store: storeGridPending,
		       displayInfo: true
		   })
	});
	
	overrideRDHIStateFilter(hi1GridStateSentAdmin);
	
	return hi1GridStateSentAdmin;
}

/**
 * Grid Activas (Enviadas al CSP)
 * @returns
 */
function getGridActivas(){
	/*Grid filtrado por defecto por el estado (7) enviado CSP */
	storeGridSentCSP = Ext.create('hi1.store',{
				filters: [{
					 property: 'HI_STATE_ID',
			         operator: '=',
			         value: 7,
			         dbTable: 'HI1_REQUEST_GRID_VIEW',
			         type: 'NUMERIC'
			     }] 
			});
	hi1GridStateSentCSP = Ext.create('hi1.Grid', {
		store: storeGridSentCSP,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'hi1GridPaginationId'+hi1.globalVariables.formOrGrid,
		       store: storeGridSentCSP,
		       displayInfo: true
		   })
	});
	
	hi1GridStateSentCSP.columns[0].menuDisabled = true;
	hi1GridStateSentCSP.columns[0].sortable= false;
	
	return hi1GridStateSentCSP;
	
}

/**
 * Grid RECHAZADAS 
 */
function getGridRechazadas(){
	/*Grid filtrado por defecto por el estado (6) Rechazado */
	storeGridRejected = Ext.create('hi1.store',{
				filters: [{
					 property: 'HI_STATE_ID',
					 operator: '=',
					 value: 6,
					 dbTable: 'HI1_REQUEST_GRID_VIEW',
					 type: 'NUMERIC'
			     }] 
			});
	rdhiGridStateRejected = Ext.create('hi1.Grid', {
		store: storeGridRejected,
		bbar: Ext.create('Ext.PagingToolbar', {
			id:'hi1GridPaginationId'+hi1.globalVariables.formOrGrid,
		       store: storeGridRejected,
		       displayInfo: true
		   })
	});
	
	rdhiGridStateRejected.columns[0].menuDisabled = true;
	rdhiGridStateRejected.columns[0].sortable= false;
	
	return rdhiGridStateRejected;
	
}

/**
 * Función que usaremos para modificar las opciones del filtro de la columna HI_STATE_ID
 **/
function overrideRDHIStateFilter(gridToChange){
	
	/*Accedemos a la columna que queremos modificar*/
	var column = gridToChange.down('gridcolumn[dataIndex="HI_STATE_ID"]');
	/*Pasamos los valores correspondientes a las opciones.*/
	//column.filter.options =[['3','Enviado al Administrador'], ['4','Visto por Administrador']];
	column.filter.options =[[3,'Enviado al Administrador'], [4,'Visto por Administrador']];
	/*Recargamos el menu para mostrar las opciones nuevas del menu.*/
	column.filter.menu=column.filter.createMenu();
	
}