/**Combo de los CSPS de HI1*/
Ext.define('front.hi1.ComboCsp',{
	extend: 'front.superComboRemote',
	hiddenName:'CSP_HIDDEN_HI1',
	valueField:'CSP_ID',
    displayField:'CSP_SHOW'
});

/**Combo de PRIORITIES de HI1*/
Ext.define('front.hi1.ComboPriority',{
	extend: 'front.superComboRemote',
	valueField:'HI1_PRIORITY_ID',
    displayField:'HI1_PRIORITY_DESC'
});

/**Combo de TIPO DE PETICION de HI1*/
Ext.define('front.hi1.ComboInterceptionMode',{
	extend: 'front.superComboRemote',
	valueField:'HI1_REQUEST_TYPE_ID',
    displayField:'HI1_REQUEST_TYPE_NAME'
});

/**Combo de PRIORITIES de HI1*/
Ext.define('front.hi1.ComboPriority',{
	extend: 'front.superComboRemote',
	valueField:'HI1_PRIORITY_ID',
    displayField:'HI1_PRIORITY_DESC'
});

/**Combo de TIPO DE DATO APORTADO para INTERCEPTACION TELEFONICA de HI1*/
Ext.define('front.hi1.ComboTipoDatoAportado',{
	extend: 'front.superComboRemote',
	valueField:'INTERCEPTION_CRITERIA_ID',
    displayField:'INPUT_FIELD_TYPE_VALUE'
});

/**Combo de CODIGO DE PAIS de HI1*/
Ext.define('front.hi1.ComboCountryCode',{
	extend: 'front.superComboRemote',
	hiddenName:'PHONE_CODE',
	valueField:'COUNTRY_ID',
    displayField:'COUNTRY_NAME'
});

/**Combo de RED de HI1*/
Ext.define('front.hi1.ComboRed',{
	extend: 'front.superComboRemote',
	hiddenName:'NETWORK_DESC',
	valueField:'NETWORK_ID',
    displayField:'NETWORK_SHOW'
});

/**Combo de MODO DE INTERCEPTACION de HI1*/
Ext.define('front.hi1.ComboInterceptionMode',{
	extend: 'front.superComboRemote',
	valueField:'INTERCEPTION_MODE_ID',
    displayField:'INTERCEPTION_MODE_DESC'
});

/**Combo de MODO DE AUDIO de HI1*/
Ext.define('front.hi1.ComboAudioType',{
	extend: 'front.superComboRemote',
	valueField:'HI1_DELIVERY_AUDIO_TYPE_ID',
    displayField:'HI1_DELIVERY_AUDIO_TYPE_SHOW'
});

