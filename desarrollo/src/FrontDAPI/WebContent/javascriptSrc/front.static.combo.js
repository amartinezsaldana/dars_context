/****************** COMBO SALUTATION ********************************************************/
Ext.define('front.ComboSalutation', {
	extend: 'front.superComboLocal',
    store: front.StoreSalutation,
    displayField: 'salutation'
});

/****************** COMBO TIPO DE NUMERO DE SERIE *******************************************/
Ext.define('front.ComboSerialType', {
	extend: 'front.superComboLocal',
    store: front.StoreSerialType,
    displayField: 'type'
});

/****************** COMBO MAPDATUM *******************************************/
Ext.define('front.ComboMapDatum', {
	extend: 'front.superComboLocal',
    store: front.StoreMapDatum,
    displayField: 'mapDatum'
});