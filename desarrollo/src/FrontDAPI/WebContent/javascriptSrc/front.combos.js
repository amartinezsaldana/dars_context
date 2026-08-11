/**
 * Definici�n de los combos genericos
 */

/****************** COMBO PROVINCES ****************************************************/
Ext.define('front.ComboProvinces',{
	extend: 'front.superComboRemote',
	hiddenName:'PROVINCE_NAME',
	valueField:'PROVINCE_CODE',
    displayField:'PROVINCE_NAME'
});

/****************** COMBO TOWNS *******************************************************/
Ext.define('front.ComboTowns',{
	extend: 'front.superComboLocal',
	hiddenName:'TOWN_SHOW',
	valueField:'TOWN_ID',
    displayField:'TOWN_SHOW'
});

/****************** COMBO COURTS ******************************************************/
Ext.define('front.ComboCourts',{
	extend: 'front.superComboLocal',
	hiddenName:'COURT_DESC',
	valueField:'COURT_ID',
    displayField:'COURT_SHOW'
});

/****************** COMBO PROCEDURE TYPES **********************************************/
Ext.define('front.ComboProcedureTypes',{
	extend: 'front.superComboRemote',
	hiddenName:'PROCEDURE_TYPE_DESC',
	valueField:'PROCEDURE_TYPE_ID',
    displayField: 'PROCEDURE_TYPE_SHOW'
});

/****************** COMBO CSPS ********************************************************/
Ext.define('front.ComboCsps',{
	extend: 'front.superComboRemote',
	hiddenName:'CSP_DESC',
	valueField:'CSP_ID',
    displayField: 'CSP_SHOW'
});

/****************** COMBO LEAS ********************************************************/
Ext.define('front.ComboLeas',{
	extend: 'front.superComboRemote',
	hiddenName:'LEA_ALIAS',
	valueField:'LEA_ALIAS',
    displayField: 'LEA_DESC'
});

/****************** COMBO CATALOGUE REQUESTS RDHI ********************************************************/
Ext.define('front.ComboCatalogueRequests',{
	extend: 'front.superComboLocal',
	hiddenName:'CATALOGUE_REQUEST_VALUE',
	valueField:'CR_ID',
    displayField:'CATALOGUE_REQUEST_SHOW'
});

/****************** COMBO TIPO DE PETICION de HI1 *************************************/
Ext.define('front.hi1ComboTipoPeticion',{		// Este sirve solo para las Interceptaciones Telefonicas
	extend: 'front.superComboRemote',
	hiddenName:'HI1_REQUEST_TYPE_NAME',
	valueField:'HI1_REQUEST_TYPE_ID',
    displayField: 'HI1_REQUEST_TYPE_NAME'
});

/****************** COMBO INTERCEPTION MODE de HI1 ***********************************************/
Ext.define('front.hi1ComboInterceptionMode',{
	extend: 'front.superComboRemote',
	hiddenName:'INTERCEPTION_MODE_DESC',
	valueField:'INTERCEPTION_MODE_ID',
    displayField: 'INTERCEPTION_MODE_DESC'
});

/****************** COMBO DE PRIORIDAD HI1 **********************************************************/
Ext.define('front.ComboPriorities',{
	extend: 'front.superComboRemote',
	hiddenName:'HI1_PRIORITY_DESC',
	valueField:'HI1_PRIORITY_ID',
    displayField: 'HI1_PRIORITY_DESC'
});

/****************** COMBO PROCEDURE TYPES CD********************************************************/
Ext.define('front.ComboPrioritiesCD',{
	extend: 'front.superComboRemote',
	hiddenName:'PRIORITY_CODE_XML',
	valueField:'PRIORITY_ID',
    displayField: 'PRIORITY_DESC'
});

/****************** COMBO CSPS ********************************************************/
Ext.define('front.ComboCsps',{
	extend: 'front.superComboRemote',
	hiddenName:'CSP_DESC',
	valueField:'CSP_ID',
    displayField: 'CSP_SHOW'
});

/****************** COMBO SERVICES RDHI ********************************************************/
Ext.define('front.ComboServices',{
	extend: 'front.superComboLocal',
	hiddenName:'SERVICE_VALUE',
	valueField:'SERVICE_ID',
    displayField: 'SERVICE_SHOW'
});

/****************** COMBO INPUT_FIELD_TYPES_LOCAL ********************************************************/
Ext.define('front.ComboInputFieldTypesLocal',{
	extend: 'front.superComboLocal',
	hiddenName:'IN_FIELD_TYPE_DESC',
	valueField:'IN_FIELD_TYPE_ID',
    displayField: 'IN_FIELD_TYPE_SHOW'
});

/****************** COMBO INPUT_FIELD_TYPES ********************************************************/
Ext.define('front.ComboInputFieldTypes',{
	extend: 'front.superComboRemote',
	hiddenName:'IN_FIELD_TYPE_DESC',
	valueField:'IN_FIELD_TYPE_ID',
    displayField: 'IN_FIELD_TYPE_SHOW'
});

/****************** COMBO ADDRESS PROVINCES ********************************************************/
Ext.define('front.ComboAddressProvinces',{
	extend: 'front.superComboRemote',
	hiddenName:'PROVINCE_NAME',
	valueField:'PROVINCE_CODE',
    displayField:'PROVINCE_NAME'
});

/****************** COMBO ADDRESS TOWNS ********************************************************/
Ext.define('front.ComboAddressTowns',{
	extend: 'front.superComboLocal',
	hiddenName:'TOWN_SHOW',
	valueField:'TOWN_ID',
    displayField:'TOWN_SHOW'
});

/****************** COMBO NATIONALITY ********************************************************/
Ext.define('front.nationality',{
	extend: 'front.superComboRemote',
    hiddenName:'COUNTRY_NAME',
	valueField:'COUNTRY_CODE',
    displayField: 'COUNTRY_NAME'
});

/****************** COMBO INPUT_FIELD_TYPES ********************************************************/
Ext.define('front.ComboRequestRspDataTypes',{
	extend: 'front.superComboRemote',
	hiddenName:'REQ_RSP_DATA_TYPE_DESC',
	valueField:'REQ_RSP_DATA_TYPE_ID',
    displayField: 'REQ_RSP_DATA_TYPE_SHOW'
});

/****************** COMBO SERVICE BLOCKS RDHI ********************************************************/
Ext.define('front.ComboServiceBlocks',{
	extend: 'front.superComboLocal',
	hiddenName:'SERVICE_BLOCK_VALUE',
	valueField:'SERVICE_BLOCK_ID',
    displayField:'SERVICE_BLOCK_SHOW'
});

/****************** COMBO INPUT_FIELD_TYPES_HI1 ********************************************************/
Ext.define('front.hi1.ComboInputFieldTypes',{
	extend: 'front.superComboRemote',
	hiddenName:'INPUT_FIELD_TYPE_DESC',
	valueField:'INPUT_FIELD_TYPE_ID',
    displayField: 'INPUT_FIELD_TYPE_SHOW'
});

/****************** COMBO PHONE CODE ********************************************************/
Ext.define('front.ComboPhoneCode',{
	extend: 'front.superComboRemote',
    hiddenName:'COUNTRY_NAME',
	valueField:'COUNTRY_ID',
    displayField: 'COUNTRY_NAME'
});

/****************** COMBO USER GROUP ********************************************************/
/*Se sustituye el combo de codigos de grupo*/
//Ext.define('front.ComboUserGroups',{
//	extend: 'front.superComboRemote',
//    hiddenName:'userGroupShort',
//	valueField:'userGroupLong',
//    displayField: 'userGroupShort'
//});

Ext.define('front.ComboUserGroups',{
	extend: 'front.superComboRemote',
    hiddenName:'COD_H_NODE_STR',
	valueField:'AD_H_NODE_STR',
    displayField: 'COD_H_NODE_STR'
});


/****************** COMBO HI1_INTERCEPTION_CRITERIA ********************************************************/
Ext.define('front.hi1ComboInterceptionCriteriaId',{
	extend: 'front.superComboLocal',
	hiddenName:'INTERCEPTION_CRITERIA_DESC',
	valueField:'INTERCEPTION_CRITERIA_ID',
    displayField: 'INPUT_FIELD_TYPE_VALUE'
});

/****************** COMBO NETWORK_ID PARA HI1 ********************************************************/
Ext.define('front.hi1ComboNetworkId',{
	extend: 'front.superComboLocal',
	hiddenName:'NETWORK_DESC',
	valueField:'NETWORK_ID',
    displayField: 'NETWORK_SHOW'
});

/****************** COMBO IS_STEREO o DELIVERY_AUDIO_TYPE ********************************************/
Ext.define('front.hi1ComboIsStereo',{
	extend: 'front.superComboLocal',
	hiddenName:'HI1_DELIVERY_AUDIO_TYPE_DESC',
	valueField:'HI1_DELIVERY_AUDIO_TYPE_ID',
    displayField: 'HI1_DELIVERY_AUDIO_TYPE_SHOW'
});


Ext.define('front.hi1ComboLiidFormat', {
	extend: 'front.superComboLocal',
	alias: ['widget.front.hi1ComboLiidFormat'],
	fieldLabel: 'Formato de Liid',
	labelAlign: 'top',
	labelClsExtra: 'label_bold_style',
	emptyText: 'Seleccione el formato de LIID',
	displayField: 'LIID_FORMAT_DESC',
	hiddenName:'LIID_FORMAT_DESC',
	valueField:'LIID_FORMAT_ID',	
	value: 0,
	store: Ext.create('front.store.liidFormat',{})
});
