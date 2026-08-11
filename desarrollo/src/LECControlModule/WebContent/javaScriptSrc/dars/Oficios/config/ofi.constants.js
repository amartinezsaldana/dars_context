/* Constantes que definen el tipo de peticion que tiene el Oficio */
Ext.define('ofi.requestTypes',{
	statics:{
		lecrim: 1
	}
});

/* Constantes que definen los tipos de estado de un Oficio */
Ext.define('ofi.oficioStates',{
	statics:{
		pending: 1,
		pendingReject: 2,
		processed: 3
	}
});