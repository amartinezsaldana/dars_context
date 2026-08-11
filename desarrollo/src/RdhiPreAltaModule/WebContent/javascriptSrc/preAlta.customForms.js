/**
 * Funciones para recuperar el MainFormPanel de la Pre-Alta
 * @returns {String}
 */

function getMainPanelId(){
	return 'preAltaMainFormId';
}
function getMainPanel(){
	preAltaMainForm = Ext.create('preAltaMainFormPanel', {
		/* Se aNade Ext.id() para que el main form panel siempre tenga un id dinamico.
		 * Esta funcion nos devolvera una secuencia de numeros que siempre será distinta en cada ejecucion.
		 * Esto nos resolvera el ticket 0002194*/
		id: Ext.id()+'_'+getMainPanelId()
	});
	return preAltaMainForm;
}