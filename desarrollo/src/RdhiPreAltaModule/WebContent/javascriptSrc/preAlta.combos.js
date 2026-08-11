/****************** COMBO SERVICES RDHI ********************************************************/
Ext.define('rdhi.ComboServices',{
	extend: 'rdhi.superComboLocal',
    store : rdhi.StoreServices,
	hiddenName:'SERVICE_VALUE',
	valueField:'SERVICE_ID',
    displayField: 'SERVICE_SHOW'
});

/****************** COMBO SERVICE BLOCKS RDHI ********************************************************/
Ext.define('rdhi.ComboServiceBlocks',{
	extend: 'rdhi.superComboLocal',
    store : rdhi.StoreServiceBlocks,
	hiddenName:'SERVICE_BLOCK_VALUE',
	valueField:'SERVICE_BLOCK_ID',
    displayField:'SERVICE_BLOCK_SHOW'
});


/****************** COMBO CATALOGUE REQUESTS RDHI ********************************************************/
Ext.define('rdhi.ComboCatalogueRequests',{
	extend: 'rdhi.superComboLocal',
    store : rdhi.StoreCatalogueRequests,
	hiddenName:'CATALOGUE_REQUEST_VALUE',
	valueField:'CR_ID',
    displayField:'CATALOGUE_REQUEST_SHOW'
});

/****************** COMBO PROVINCES ********************************************************/
Ext.define('rdhi.ComboProvinces',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreProvinces,
	hiddenName:'PROVINCE_NAME',
	valueField:'PROVINCE_CODE',
    displayField:'PROVINCE_NAME'
});

/****************** COMBO TOWNS ********************************************************/
Ext.define('rdhi.ComboTowns',{
	extend: 'rdhi.superComboLocal',
    store : rdhi.StoreTowns,
	hiddenName:'TOWN_SHOW',
	valueField:'TOWN_ID',
    displayField:'TOWN_SHOW'
});

/****************** COMBO ADDRESS PROVINCES ********************************************************/
Ext.define('rdhi.ComboAddressProvinces',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreAddressProvinces,
	hiddenName:'PROVINCE_NAME',
	valueField:'PROVINCE_CODE',
    displayField:'PROVINCE_NAME'
});

/****************** COMBO ADDRESS TOWNS ********************************************************/
Ext.define('rdhi.ComboAddressTowns',{
	extend: 'rdhi.superComboLocal',
    store : rdhi.StoreAddressTowns,
	hiddenName:'TOWN_SHOW',
	valueField:'TOWN_ID',
    displayField:'TOWN_SHOW'
});

/****************** COMBO COURTS ********************************************************/
Ext.define('rdhi.ComboCourts',{
	extend: 'rdhi.superComboLocal',
    store : rdhi.StoreCourts,
	hiddenName:'COURT_DESC',
	valueField:'COURT_ID',
    displayField:'COURT_SHOW'
});

/****************** COMBO CSPS ********************************************************/
Ext.define('rdhi.ComboCsps',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreCsps,
	hiddenName:'CSP_DESC',
	valueField:'CSP_ID',
    displayField: 'CSP_SHOW'
});

/****************** COMBO PROCEDURE TYPES ********************************************************/
Ext.define('rdhi.ComboProcedureTypes',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreProcedureTypes,
	hiddenName:'PROCEDURE_TYPE_DESC',
	valueField:'PROCEDURE_TYPE_ID',
    displayField: 'PROCEDURE_TYPE_SHOW'
});

/****************** COMBO PROCEDURE TYPES ********************************************************/
Ext.define('rdhi.ComboPriorities',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StorePriorities,
	hiddenName:'PRIORITY_CODE_XML',
	valueField:'PRIORITY_ID',
    displayField: 'PRIORITY_DESC'
});

/****************** COMBO WARRANT_ID_XML********************************************************/
Ext.define('rdhi.ComboWarrants',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreWarrants,
	hiddenName:'NUM_REF_INTERNA',
	valueField:'WARRANT_PK_ID',
    displayField: 'NUM_REF_INTERNA'
}); 

/****************** COMBO NATIONALITY ********************************************************/
Ext.define('rdhi.nationality',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreNationality,
    hiddenName:'COUNTRY_NAME',
	valueField:'COUNTRY_CODE',
    displayField: 'COUNTRY_NAME'
});

/****************** COMBO INPUT_FIELD_TYPES ********************************************************/
Ext.define('rdhi.ComboInputFieldTypes',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreInputFieldTypes,
	hiddenName:'IN_FIELD_TYPE_DESC',
	valueField:'IN_FIELD_TYPE_ID',
    displayField: 'IN_FIELD_TYPE_SHOW'
});
/****************** COMBO INPUT_FIELD_TYPES_LOCAL ********************************************************/
Ext.define('rdhi.ComboInputFieldTypesLocal',{
	extend: 'rdhi.superComboLocal',
    store : rdhi.StoreInputFieldTypes,
	hiddenName:'IN_FIELD_TYPE_DESC',
	valueField:'IN_FIELD_TYPE_ID',
    displayField: 'IN_FIELD_TYPE_SHOW'
});
/****************** COMBO INPUT_FIELD_TYPES ********************************************************/
Ext.define('rdhi.ComboRequestRspDataTypes',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreRequestRspDataTypes,
	hiddenName:'REQ_RSP_DATA_TYPE_DESC',
	valueField:'REQ_RSP_DATA_TYPE_ID',
    displayField: 'REQ_RSP_DATA_TYPE_SHOW'
});

/****************** COMBO LEAS ********************************************************/
Ext.define('rdhi.ComboLeas',{
	extend: 'rdhi.superComboRemote',
    store : rdhi.StoreLeas,
	hiddenName:'LEA_ALIAS',
	valueField:'LEA_ALIAS',
    displayField: 'LEA_ALIAS'
});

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