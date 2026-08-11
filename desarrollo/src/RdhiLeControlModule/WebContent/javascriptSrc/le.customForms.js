function getMainFormId(){
	return 'leMainFormId';
}
function getMainForm(){
	rdhiMainForm = Ext.create('leMainFormPanel', {
		/* Se aNade Ext.id() para que el main form panel siempre tenga un id dinamico.
		 * Esta funcion nos devolvera una secuencia de numeros que siempre será distinta en cada ejecucion.
		 * Esto nos resolvera el ticket 0002194*/
		id: Ext.id()+'_'+getMainFormId(),
		attributes:{
			formMode: 'create'
		}
	});
	return rdhiMainForm;
}
