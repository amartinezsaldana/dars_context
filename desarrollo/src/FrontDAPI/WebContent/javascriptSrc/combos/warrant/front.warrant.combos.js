/**Combo de los PROVINCIAS de WARRANT*/
Ext.define('front.hi1.ComboProvincies',{
	extend: 'front.superComboRemote',
	valueField:'PROVINCE_ID',
    displayField:'PROVINCE_NAME'
});

/**Combo de LOCALIDAD de WARRANT*/
Ext.define('front.hi1.ComboTown',{
	extend: 'front.superComboRemote',
	valueField:'TOWN_ID',
    displayField:'TOWN_SHOW'
});


//Se ha unificado todo el formulario del mandamiento para HIA y HI1
/**Combo de JUZGADOS de WARRANT*/
//Ext.define('front.hi1.ComboCsp',{
//	extend: 'front.superComboRemote',
//	valueField:'COURT_ID',
//    displayField:'COURT_SHOW'
//});
//
///**Combo de TIPO DE PROCEDIMIENTO de WARRANT*/
//Ext.define('front.hi1.ComboCsp',{
//	extend: 'front.superComboRemote',
//	valueField:'PROCEDURE_TYPE_ID',
//    displayField:'PROCEDURE_TYPE_SHOW'
//});
//
///**Combo de los CSPS de WARRANT*/
//Ext.define('front.hi1.ComboCsp',{
//	extend: 'front.superComboRemote',
//	hiddenName:'CSP_HIDDEN_HI1',
//	valueField:'CSP_ID',
//    displayField:'CSP_SHOW'
//});
//
///**Combo de los CSPS de WARRANT*/
//Ext.define('front.hi1.ComboCsp',{
//	extend: 'front.superComboRemote',
//	valueField:'LEA_ID',
//    displayField:'LEA_SHOW'
//});
//
///**Combo de los CSPS de WARRANT*/
//Ext.define('front.hi1.ComboCsp',{
//	extend: 'front.superComboRemote',
//	valueField:'userGroupLong',
//    displayField:'userGroupShort'
//});