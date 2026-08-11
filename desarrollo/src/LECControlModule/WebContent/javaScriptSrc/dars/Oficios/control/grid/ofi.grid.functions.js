/**
 * Clase que contiene funciones relacionadas con los grids de Oficios
 */


/**
 * Inicializacion del grid principal de oficios
 * @param filterConfig
 * @returns
 */
function initOficiosGrid(preFilter){
	
	return Ext.create('ofi.grid.oficios', {
		itemId: 'ofi.grid.oficios',
		store: Ext.create('ofi.store.oficios', {
//			filters: [
//				{
//					
//				}
//			]
		})
	});
}