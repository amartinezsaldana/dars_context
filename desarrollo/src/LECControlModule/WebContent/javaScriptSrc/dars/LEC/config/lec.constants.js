/** Constantes que definen el HI_STATE de las peticiones de LECRIM*/
Ext.define('lec.hiStates',{
	statics:{
		draft: 1,
		editing: 2,
		sentToAdmin: 3,
		seenByAdmin: 4,
		confirmed: 5,
		rejected: 6,
		sentToCsp: 7,
		closed: 8,
		tempClosed: 9,
		modSent: 10,
		modConfirmed: 11,
		modRejected: 12
	}
});