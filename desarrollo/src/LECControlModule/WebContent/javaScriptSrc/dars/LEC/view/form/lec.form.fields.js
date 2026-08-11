/**
 * Tipos de inputField ->
 * 	1
	2
	3
	4
	5
	6
	8
	9
	19
	20  
 */
/**
 * Campos del formulario para el tipo de input field 1
 */
Ext.define( 'lec.container.inputField_1',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_1'],
	itemId: 'lec.container.inputField_1',
	layout:{
		type: 'table',
		columns: 2,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},items:[
		{	
			xtype: 'fc.combo.country',
			labelAlign: 'top',
			itemId: 'lec.container.combo.countryPhone',
			//Columna de la tabla de BBDD lc012_in_field_phone
			name: 'LC012_COUNTRY_ID',
			//name: 'LC012_COUNTRY_CODE',
			colspan: 1,
			labelSeparator: "",
			disabled: false,
			emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
			fieldLabel: 'C&oacute;digo de pa&iacute;s',
			/*Validadores*/
			forceSelection: true,
			allowBlank: false,
			listeners: {
				change: function(combo){
					const phoneField = combo.up('form').down('component[itemId="lec.container.field.phone"]')
					Ext.apply(phoneField,{ vtype :'numTelValidator'});
					//TODO mejorar implementacion de validadores
					/*Si el valor */
					if(combo.getValue() == 1){
						Ext.apply(
								combo.up('form').down('component[itemId="lec.container.field.phone"]'),
								{ vtype :'phoneCodeSpainValidator'}
						);
					}
				},
			select: function(combo){
				const phoneField = combo.up('form').down('component[itemId="lec.container.field.phone"]')
				Ext.apply(phoneField,{ vtype :'numTelValidator'});
				//TODO mejorar implementacion de validadores
				/*Si el valor */
				if(combo.getValue() == 1){
					Ext.apply(
							combo.up('form').down('component[itemId="lec.container.field.phone"]'),
							{ vtype :'phoneCodeSpainValidator'}
					);
				}
			}
			}	
		}

		,{
			colspan: 1,
			labelAlign: 'top',
			itemId: 'lec.container.field.phone',
			width: '100%',
			xtype: 'numberfield',
			hideTrigger: true,
			keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
			fieldLabel: '<b>N&ordm; de Tel&eacute;fono</b>',
			name: 'LC012_PHONE_NUMBER',
			vtype: 'numTelValidator',
			maxLength: 250,
			allowBlank: false
		}

		]
});

/**
 * Campos del formulario para el tipo de input field 2
 */
Ext.define( 'lec.container.inputField_2',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_2'],
	itemId: 'lec.container.inputField_2',
	layout:{
		type: 'table',
		columns: 2,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},items:[
		{	
			xtype: 'fc.combo.country',
			labelAlign: 'top',
			itemId: 'lec.container.combo.countryPhone',
			//Columna de la tabla de BBDD lc012_in_field_phone
			//name: 'LC012_COUNTRY_CODE',
			name: 'LC012_COUNTRY_ID',
			colspan: 1,
			labelSeparator: "",
			disabled: false,
			emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
			fieldLabel: 'C&oacute;digo de pa&iacute;s',
			/*Validadores*/
			forceSelection: true,
			allowBlank: false,
			listeners: {
				change: function(combo){
					const phoneField = combo.up('form').down('component[itemId="lec.container.field.phone"]')
					Ext.apply(phoneField,{ vtype :'numTelValidator'});
					//TODO mejorar implementacion de validadores
					/*Si el valor del combo es España*/
					if(combo.getValue() == 1){
						Ext.apply(
								combo.up('form').down('component[itemId="lec.container.field.phone"]'),
								{ vtype :'phoneCodeSpainValidator'}
						);
					}
				},
				select: function(combo){
					const phoneField = combo.up('form').down('component[itemId="lec.container.field.phone"]')
					Ext.apply(phoneField,{ vtype :'numTelValidator'});
					//TODO mejorar implementacion de validadores
					/*Si el valor del combo es España*/
					if(combo.getValue() == 1){
						Ext.apply(
								combo.up('form').down('component[itemId="lec.container.field.phone"]'),
								{ vtype :'phoneCodeSpainValidator'}
						);
					}
				}
			}	
		}

		,{
			colspan: 1,
			labelAlign: 'top',
			itemId: 'lec.container.field.phone',
			width: '100%',
			xtype: 'numberfield',
			hideTrigger: true,
			keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
			fieldLabel: '<b>N&ordm; de Tel&eacute;fono</b>',
			name: 'LC012_PHONE_NUMBER',
			vtype: 'numTelValidator',
			maxLength: 250,
			allowBlank: false
		}

		]
});

/**
 * Campos del formulario para el tipo de input field 3
 */
Ext.define( 'lec.container.inputField_3',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_3'],
	itemId: 'lec.container.inputField_3',
	layout:{
		type: 'table',
		columns: 1,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items:[
		{
			 xtype: 'textfield',
			 itemId: 'lec.container.field.imsi',
			 colspan: 1,
			 labelAlign: 'top',
			 hideTrigger: true,
			 keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
	         mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
			 fieldLabel: '<b>IMSI</b>',
			 name: 'IMSI',
			 labelSeparator : "",
			 //vtype: 'imsiValidator',
			 maxLength: 20,
			 enforceMaxLength: true,
			 allowBlank: false,
			 vtype: 'imsiValidator'
		}
		]
});

/**
 * Campos del formulario para el tipo de input field 4
 */
Ext.define( 'lec.container.inputField_4',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_4'],
	itemId: 'lec.container.inputField_4',
	layout:{
		type: 'table',
		columns: 1,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items:[
		{
			 xtype: 'textfield',
			 itemId: 'lec.container.field.imei',
			 colspan: 1,
			 labelAlign: 'top',
			 fieldLabel: '<b>IMEI</b>',
			 name: 'IMEI',
			 labelSeparator : "",
			 maxLength: 15,
			 enforceMaxLength: true,
			 allowBlank: false,
			 emptyText: 'Numero IMEI',
			 vtype: 'imeiValidator',
		}
		]
});


/**
 * Campos del formulario para el tipo de input field 5
 */
Ext.define( 'lec.container.inputField_5',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_5'],
	itemId: 'lec.container.inputField_5',
	layout:{
		type: 'table',
		columns: 1,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items:[
		{
			xtype: 'textfield',
			itemId: 'lec.container.field.icc',
			colspan: 1,
			labelAlign: 'top',
			anchor: '100%',
			fieldLabel: '<b>ICC</b>',
			name: 'ICC',
			labelSeparator : "",
			//id: me.attributes.fpId+'_inputFieldType_5_'+front.globalVariables.rdhiRequestId,
			minLength: 15,
			minLengthText: 'El tama&ntilde;o m&iacute;nimo del ICCID es de 15 caracteres.', 
			maxLength: 19,
			maxLengthText: 'El tama&ntilde;o m&aacute;ximo del ICCID es de 19 caracteres.', 
			//vtype: 'iccidValidator',
			allowBlank: false,
			vtype: 'iccidValidator'
		}
	]
});


/**
 * Campos del formulario para el tipo de input field 16
 */
Ext.define( 'lec.container.inputField_6',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_6'],
	itemId: 'lec.container.inputField_6',
	layout:{
		type: 'table',
		columns: 2,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items:[
		{	
			xtype: 'fc.combo.country',
			labelAlign: 'top',
			itemId: 'lec.container.combo.country',
			colspan: 1,
			labelSeparator: "",
			disabled: false,
			name: 'DNI_COUNTRY',
			emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
			fieldLabel: 'C&oacute;digo de pa&iacute;s',
			/*Validadores*/
			forceSelection: true,
			allowBlank: false,
			listeners:{
				select: function (combo, record){
					var relatedField = combo.up('form').down('component[itemId="lec.container.field.dni"]');
					var inputType = 6;
					relatedCountryFieldVtype(combo, relatedField, inputType);
				}
			}
		},
		{
			xtype: 'textfield',
			itemId: 'lec.container.field.dni',
			colpsan: 1,
			labelAlign: 'top',
			fieldLabel: '<b>DNI</b>',
			name: 'DNI',
			labelSeparator : "",
			maxLength: 9,
			enforceMaxLength: true,
			allowBlank: false
		}	
		
	]
});


/**
 * Campos del formulario para el tipo de input field 8
 */
Ext.define( 'lec.container.inputField_8',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_8'],
	itemId: 'lec.container.inputField_8',
	layout:{
		type: 'table',
		columns: 2,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items:[
		{	
			xtype: 'fc.combo.country',
			labelAlign: 'top',
			itemId: 'lec.container.combo.country',
			name: 'PASSPORT_COUNTRY',
			colspan: 1,
			labelSeparator: "",
			disabled: false,
			emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
			fieldLabel: 'C&oacute;digo de pa&iacute;s',
			/*Validadores*/
			forceSelection: true,
			allowBlank: false,
			listeners:{
				select: function (combo, record){
					var relatedField = combo.up('form').down('component[itemId="lec.container.field.passport"]');
					var inputType = 8;
					relatedCountryFieldVtype(combo, relatedField, inputType);
				}
			}
		},
		{
			xtype: 'textfield',
			itemId: 'lec.container.field.passport',
			colspan: 1,
			labelAlign: 'top',
			fieldLabel: '<b>N&ordm; de Pasaporte</b>',
			name: 'PASSPORT',
			labelSeparator : "",				
			allowBlank: false,
			maxLength: 12,
			enforceMaxLength: true
		}
		
	]
	
});


/**
 * Campos del formulario para el tipo de input field 9
 */
Ext.define( 'lec.container.inputField_9',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_9'],
	itemId: 'lec.container.inputField_9',
	layout:{
		type: 'table',
		columns: 2,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items:[
		{	
			xtype: 'fc.combo.country',
			labelAlign: 'top',
			itemId: 'lec.container.combo.country',
			//Columna de la tabla de BBDD lc012_in_field_phone
			name: 'NIE_COUNTRY',
			colspan: 1,
			labelSeparator: "",
			disabled: false,
			emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
			fieldLabel: 'C&oacute;digo de pa&iacute;s',
			/*Validadores*/
			forceSelection: true,
			allowBlank: false,
			listeners:{
				select: function (combo, record){
					var relatedField = combo.up('form').down('component[itemId="lec.container.field.nie"]');
					var inputType = 9;
					relatedCountryFieldVtype(combo, relatedField, inputType);
				}
			}
		},
		{
			xtype: 'textfield',
			colspan: 1,
			itemId: 'lec.container.field.nie',
			labelAlign: 'top',
			fieldLabel: '<b>NIE</b>',
			name: 'NIE',
			labelSeparator : "",
			allowBlank: false,
			maxLength: 9,
			enforceMaxLength: true,
			//vtype: 'nieValidator'
		}	
		
	]
});


/**
 * Campos del formulario para el tipo de input field 19
 */
Ext.define( 'lec.container.inputField_19',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_19'],
	itemId: 'lec.container.inputField_19',
	layout:{
		type: 'table',
		columns: 1,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items:[
		{
			colspan: 1,
			labelAlign: 'top',
			xtype: 'textfield',
			anchor: '100%',
			fieldLabel: '<b>MAC</b>',
			name: 'MAC',
			labelSeparator : "",
			//vtype: 'macValidator',
			maxLength: 250,
			allowBlank: false,
			vtype: 'macValidator'
		}
	]
});


/**
 * Campos del formulario para el tipo de input field 20
 */
Ext.define( 'lec.container.inputField_20',{
	extend: 'Ext.form.FieldContainer',
	alias: ['widget.lec.container.inputField_20'],
	itemId: 'lec.container.inputField_20',
	layout:{
		type: 'table',
		columns: 1,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},	
	defaults: {
		width: '100%'
	},
	items: [
		{
			colspan: 1,
			labelAlign: 'top',
			xtype: 'textfield',
			anchor: '100%',
			fieldLabel: '<b>EMAIL</b>',
			name: 'EMAIL',
			labelSeparator : "",
			vtype: 'email',
			maxLength: 250,
			allowBlank: false
		}
	]
});

