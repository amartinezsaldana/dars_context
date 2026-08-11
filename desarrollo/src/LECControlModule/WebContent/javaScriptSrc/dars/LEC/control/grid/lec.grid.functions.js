/**
 * Clase que contiene funciones relacionadas con los grids de LECRIM
 */


/**
 * Inicializacion del grid principal de peticiones
 * @param filterConfig
 * @returns
 */
function initLecRequestsGrid(preFilter){
	
	return Ext.create('lec.grid.requests', {
		itemId: 'lec.grid.requests',
		store: Ext.create('lec.store.requests', {
			filters: preFilter
		})
	});
}