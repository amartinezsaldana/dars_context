/**Combo de juzgados para el sistema de incidencias*/
Ext.define('front.sgi.ComboCourts',{
	extend: 'front.superComboRemote',
	hiddenName:'COURT_DESC',
	valueField:'COURT_ID',
    displayField:'COURT_SHOW'
});

/**Combo de tipos de incidencia*/
Ext.define('front.sgi.incTypeCombo', {
	extend: 'front.superComboRemote',
	hiddenName:'INC_TYPE_DESC',
	valueField:'INC_TYPE_PK_ID',
    displayField:'INC_TYPE_SHOW'
});

/**Combo de estados de la incidencia*/
Ext.define('front.sgi.incStatusCombo', {
	extend: 'front.superComboRemote',
	hiddenName:'STATE_DESC',
	valueField:'STATE_PK_ID',
    displayField:'STATE_SHOW'
});

/**Combo de leas para la incidencia, este combo pasara el valor del LEA_ID 
 * en lugar del valor del LEA_ALIAS
 */
Ext.define('front.sgi.ComboLeas',{
	extend: 'front.superComboRemote',
	hiddenName:'LEA_ALIAS',
	valueField:'LEA_ID',
    displayField: 'LEA_DESC'
});