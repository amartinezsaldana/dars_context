/****************** COMBO SALUTATION ********************************************************/
Ext.define('rdhi.ComboSalutation', {
	extend: 'rdhi.superComboLocal',
    store: rdhi.StoreSalutation,
    displayField: 'salutation'
});

/****************** COMBO TIPO DE NUMERO DE SERIE *******************************************/
Ext.define('rdhi.ComboSerialType', {
	extend: 'rdhi.superComboLocal',
    store: rdhi.StoreSerialType,
    displayField: 'type'
});

/****************** COMBO MAPDATUM *******************************************/
Ext.define('rdhi.ComboMapDatum', {
	extend: 'rdhi.superComboLocal',
    store: rdhi.StoreMapDatum,
    displayField: 'mapDatum'
});