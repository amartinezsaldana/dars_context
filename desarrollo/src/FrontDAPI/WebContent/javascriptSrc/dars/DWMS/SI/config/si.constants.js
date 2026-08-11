/**
 * Constantes que definen los tipos de incidencias del sistema
 */
Ext.define('sgi.incTypes', {
	statics:{
		inc_ilc: 1,
		inc_cd: 2,
		inc_hw: 3,
		inc_sw: 4,
		inc_dars: 5,
		inc_ret_ilc: 6,
		inc_ret_cd: 7,
		inc_bbr: 8,
		inc_other: 9,
		inc_default: 0
	}
});

/** Constantes que definen el estado de las incidencias*/
Ext.define('sgi.states',{
	statics:{
		editing: 1,
		open: 2,
		checked: 3,
		confirmed: 4,
		rejected: 5,
		closed: 6 
	}
});