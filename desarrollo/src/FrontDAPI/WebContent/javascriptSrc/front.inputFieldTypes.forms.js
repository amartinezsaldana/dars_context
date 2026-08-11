/**

CLASE donde definiremos todos los formularios,
en el proyecto RDHI

**/

/* Formulario que contiene el input field: Numero de telefono */
Ext.define('front.inputForm_1', {
	extend:'Ext.form.Panel',

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			layout: {
	        		 type: 'table',
	        		 // The total column count must be specified here
	        		 columns: 3
	        	 },
	        	 defaults: {
	        		 // applied to each contained panel
	        		 labelAlign: 'top',
	        		 width: '94.5%'
	       	},
			items: [
				Ext.create('front.ComboPhoneCode', {
					store: Ext.create('front.StorePhoneCode', {
						id:  me.attributes.fpId+'_StorePhoneCode_1'
					}),
					id: me.attributes.fpId+'_inputFieldType_1_PhoneCode_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_1_PhoneCode',
					labelSeparator : "",
					emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
					fieldLabel: '<b>C&oacute;digo de pa&iacute;s</b>',
					allowBlank: false,
					listeners:{
						select: function (){
							onPhoneCodeSelectInputFieldTypes(this,1,me.attributes.fpId);
						},
						afterrender: function(combo, opts){
							//Ponemos por defecto a Espana
	        				combo.setValue(1);
	        				Ext.apply(Ext.getCmp(me.attributes.fpId+'_inputFieldType_1_'+front.globalVariables.rdhiRequestId),{ vtype :'phoneCodeSpainValidator'});
	        			}
					}
				}),
				{
			        xtype: 'label',
			        id: me.attributes.fpId+'_inputFieldType_1_PhoneCode_label',
			        text: '34',
			        margin: '26 0 6 0',
			        padding: '3 2 2 0',
			        height: '24.2px',
			        border: 1,
			        componentCls: 'prefijoLabel'
			    },
				{
					 xtype: 'numberfield',
					 hideTrigger: true,
			         keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			         mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
					 fieldLabel: '<b>N&ordm; de Tel&eacute;fono</b>',
					 name: 'inputFieldType_1',
					 labelSeparator : "",
	        		 width: '100%',
					 id: me.attributes.fpId+'_inputFieldType_1_'+front.globalVariables.rdhiRequestId,
					 vtype: 'numTelValidator',
					 maxLength: 250,
					 allowBlank: false
				}
			 ]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: MSISDN */
Ext.define('front.inputForm_2', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
				layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 3
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '94.5%'
	      	},
			frame: false,
			items: [
				Ext.create('front.ComboPhoneCode', {
					store: Ext.create('front.StorePhoneCode', {
						id:  me.attributes.fpId+'_StorePhoneCode_2'
					}),
					id: me.attributes.fpId+'_inputFieldType_2_PhoneCode_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_2_PhoneCode',
					labelSeparator : "",
					emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
					fieldLabel: '<b>C&oacute;digo de pa&iacute;s</b>',
					allowBlank: false,
					listeners:{
						select: function (){
							onPhoneCodeSelectInputFieldTypes(this,2,me.attributes.fpId);
						},
						afterrender: function(combo, opts){
							//Ponemos por defecto a Espana
							combo.setValue(1);
							Ext.apply(Ext.getCmp(me.attributes.fpId+'_inputFieldType_2_'+front.globalVariables.rdhiRequestId),{ vtype :'phoneCodeSpainValidator'});
						}
					}
				}),
				{
			        xtype: 'label',
			        id: me.attributes.fpId+'_inputFieldType_2_PhoneCode_label',
			        text: '34',
			        margin: '26 0 6 0',
			        padding: '3 2 2 0',
			        height: '24.2px',
			        border: 1,
			        componentCls: 'prefijoLabel'
			    },
				{
					 xtype: 'numberfield',			
					 hideTrigger: true,
			         keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			         mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
					 fieldLabel: '<b>Tel&eacute;fono M&oacute;vil</b>',
					 name: 'inputFieldType_2',
					 width: '100%',					 
					 labelSeparator : "",
					 id: me.attributes.fpId+'_inputFieldType_2_' + front.globalVariables.rdhiRequestId,
					 vtype: 'numTelValidator',
					 maxLength: 250,
					 allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: IMSI */
Ext.define('front.inputForm_3', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	        		 type: 'table',
	        		 // The total column count must be specified here
	        		 columns: 1,
             	     align: 'middle'
	        	 },
	        	 defaults: {
	        		 // applied to each contained panel
	        		 labelAlign: 'top',
	        		 width: '98.2%'
	       	},
			frame: false,
			items: [
				{
					 xtype: 'textfield',	
					 hideTrigger: true,
					 keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			         mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
					 fieldLabel: '<b>IMSI</b>',
					 name: 'inputFieldType_3',
					 labelSeparator : "",
					 id: me.attributes.fpId+'_inputFieldType_3_'+front.globalVariables.rdhiRequestId,
					 vtype: 'imsiValidator',
					 maxLength: 250,
					 allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: IMEI */
Ext.define('front.inputForm_4', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	        		 type: 'table',
	        		 // The total column count must be specified here
	        		 columns: 1
	        	 },
	        	 defaults: {
	        		 // applied to each contained panel
	        		 labelAlign: 'top',
	        		 width: '98.2%'
	       	},
			frame: false,
			items: [
				{
					 xtype: 'textfield',			 
					 fieldLabel: '<b>IMEI</b>',
					 name: 'inputFieldType_4',
					 labelSeparator : "",
					 id: me.attributes.fpId+'_inputFieldType_4_'+front.globalVariables.rdhiRequestId,
					 vtype: 'imeiValidator',
					 maxLength: 250,
					 allowBlank: false
				}
			 ]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: ICC */
Ext.define('front.inputForm_5', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	        		 type: 'table',
	        		 // The total column count must be specified here
	        		 columns: 1
	        	 },
	        	 defaults: {
	        		 // applied to each contained panel
	        		 labelAlign: 'top',
	        		 width: '98.2%'
	       	},
			frame: false,
			items: [
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>ICC</b>',
					name: 'inputFieldType_5',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_5_'+front.globalVariables.rdhiRequestId,
					minLength: 15,
					minLengthText: 'El tama&ntilde;o m&iacute;nimo del ICCID es de 15 caracteres.', 
					maxLength: 19,
					maxLengthText: 'El tama&ntilde;o m&aacute;ximo del ICCID es de 19 caracteres.', 
					vtype: 'iccidValidator',
					allowBlank: false
				}
			 ]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: DNI */
Ext.define('front.inputForm_6', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	        		 type: 'table',
	        		 // The total column count must be specified here
	        		 columns: 2
	        	 },
	        	 defaults: {
	        		 // applied to each contained panel
	        		 labelAlign: 'top',
	        		 width: '96.5%'
	       	},
			frame: false,
			items: [
				Ext.create('front.nationality', {
					store: Ext.create('front.StoreNationality', {
						id:  me.attributes.fpId+'_StoreNationality_6'
					}),
					id: me.attributes.fpId+'_inputFieldType_6_CountryCode_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_6_CountryCode',
					labelSeparator : "",
					emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
					fieldLabel: '<b>C&oacute;digo de pa&iacute;s</b>',
					allowBlank: false,
					listeners:{
						select: function (){
							onCountrySelectInputFieldTypes(this,me.attributes.fpId);
						}
					}
				}),
				{
					xtype: 'textfield',
					fieldLabel: '<b>DNI</b>',
					name: 'inputFieldType_6',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_6_'+front.globalVariables.rdhiRequestId,
					maxLength: 200,
					allowBlank: false
				}				
			 ]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: CIF */
Ext.define('front.inputForm_7', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
			frame: false,
			items: [
			Ext.create('front.nationality', {
					store: Ext.create('front.StoreNationality', {
						id:  me.attributes.fpId+'_StoreNationality_7'
					}),
					id: me.attributes.fpId+'_inputFieldType_7_CountryCode_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_7_CountryCode',
					labelSeparator : "",
					emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
					fieldLabel: '<b>C&oacute;digo de pa&iacute;s</b>',
					allowBlank: false,
					listeners:{
						select: function (){
							onCountrySelectInputFieldTypes(this,me.attributes.fpId);
						}
					}
				}),
				{
					xtype: 'textfield',
					fieldLabel: '<b>CIF</b>',
					name: 'inputFieldType_7',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_7_'+front.globalVariables.rdhiRequestId,		
					maxLength: 200,
					allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Numero de pasaporte */
Ext.define('front.inputForm_8', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
			frame: false,
			items: [
					Ext.create('front.nationality', {
						store: Ext.create('front.StoreNationality', {
							id:  me.attributes.fpId+'_StoreNationality_8'
						}),
						id: me.attributes.fpId+'_inputFieldType_8_CountryCode_'+front.globalVariables.rdhiRequestId,
						name: 'inputFieldType_8_CountryCode',
						labelSeparator : "",
						emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
						fieldLabel: '<b>C&oacute;digo de pa&iacute;s</b>',
						allowBlank: false,
						listeners:{
							select: function (){
								onCountrySelectInputFieldTypes(this,me.attributes.fpId);
							}
						}
					}),
					{
					xtype: 'textfield',
					fieldLabel: '<b>N&ordm; de Pasaporte</b>',
					name: 'inputFieldType_8',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_8_'+front.globalVariables.rdhiRequestId,	
					maxLength: 200,
					allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});
/* Formulario que contiene el input field: NIE */
Ext.define('front.inputForm_9', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
			frame: false,
			items: [
					Ext.create('front.nationality', {
						store: Ext.create('front.StoreNationality', {
							id:  me.attributes.fpId+'_StoreNationality_9'
						}),
						id: me.attributes.fpId+'_inputFieldType_9_CountryCode_'+front.globalVariables.rdhiRequestId,
						name: 'inputFieldType_9_CountryCode',
						labelSeparator : "",
						emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
						fieldLabel: '<b>C&oacute;digo de pa&iacute;s</b>',
						allowBlank: false,
						listeners:{
							select: function (){
								onCountrySelectInputFieldTypes(this,me.attributes.fpId);
							}
						}
					}),
					{
					xtype: 'textfield',
					fieldLabel: '<b>NIE</b>',
					name: 'inputFieldType_9',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_9_'+front.globalVariables.rdhiRequestId,
					maxLength: 200,
					allowBlank: false
				}	
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Nombre 
 * Contiene todos los campos definidos en el BOE
 * */
Ext.define('front.inputForm_10', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 3
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '94.5%'
	      	},
			items: [
	 		Ext.create('front.ComboSalutation', {
				id: me.attributes.fpId+'_inputFieldType_10_ComboSalutation_'+front.globalVariables.rdhiRequestId,
				name: 'inputFieldType_10_Salutation',
				labelSeparator : "",
				emptyText:'Selecciona Tratamiento..',
				fieldLabel: '<b>Tratamiento (Opcional)</b>',
				labelAlign: 'top',
				maxLength: 100
			}),
			{
				xtype: 'textfield',
				fieldLabel: '<b>Nombre</b>',
				name: 'inputFieldType_10_Name',	
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_Name_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',
				allowBlank: false,
				labelAlign: 'top',
				maxLength: 255
			},
			{
				xtype: 'textfield',
				fieldLabel: '<b>Parte entre el nombre y el apellido (Opcional)</b>',
				name: 'inputFieldType_10_MiddleNames',
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_MiddleNames_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',
				labelAlign: 'top',
				maxLength: 100
			},
			{
				xtype: 'textfield',
				fieldLabel: '<b>Primer Apellido</b>',
				name: 'inputFieldType_10_Surname',
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_Surname_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',
				allowBlank: false,
				labelAlign: 'top',
				maxLength: 255
			},
			{
				xtype: 'textfield',
				fieldLabel: '<b>Prefijo al Apellido (Opcional)</b>',
				name: 'inputFieldType_10_SurnamePrefix',
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_SurnamePrefix_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',				
				labelAlign: 'top',
				maxLength: 100
			},
			{
				xtype: 'textfield',
				fieldLabel: '<b>Sufijo al Apellido (Opcional)</b>',
				name: 'inputFieldType_10_SurnameSuffix',
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_SurnameSuffix_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',
				labelAlign: 'top',
				maxLength: 100
			},		
			{
				xtype: 'textfield',
				fieldLabel: '<b>Segundo Apellido (Opcional)</b>',
				name: 'inputFieldType_10_2ndSurname',
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_2ndSurname_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',
				allowBlank: true,
				labelAlign: 'top',
				maxLength: 255
			},
			{
				xtype: 'textfield',
				fieldLabel: '<b>Prefijo al segundo apellido (Opcional)</b>',
				name: 'inputFieldType_10_2ndSurnamePrefix',
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_2ndSurnamePrefix_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',				
				labelAlign: 'top',
				maxLength: 100
			},
			{
				xtype: 'textfield',
				fieldLabel: '<b>Sufijo al segundo apellido (Opcional)</b>',
				name: 'inputFieldType_10_2ndSurnameSuffix',
				labelSeparator : "",
				id: me.attributes.fpId+'_inputFieldType_10_2ndSurnameSuffix_'+front.globalVariables.rdhiRequestId,
				vtype: 'cadenaValidator',
				labelAlign: 'top',
				maxLength: 100
			}
		]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Domicilio de instalacion
 * Contiene todos los campos definidos en el BOE
 *  */
Ext.define('front.inputForm_11', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 3
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '94.5%'
	      	},
			items: [
				{
					xtype: 'textfield',
					fieldLabel: '<b>Calle</b>',
					allowBlank: false,
					name: 'inputFieldType_11_StreetName',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_11_StreetName_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>N&ordm; del edificio (Opcional)</b>',
					allowBlank: true,	
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					name: 'inputFieldType_11_BuldingNumber',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_11_BuldingNumber_'+front.globalVariables.rdhiRequestId,
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>N&ordm; piso (Opcional)</b>',
					name: 'inputFieldType_11_FlatNumber',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_11_FlatNumber_'+front.globalVariables.rdhiRequestId,
					allowBlank: true,	
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>Nombre del edificio (Opcional)</b>',
					name: 'inputFieldType_11_BuldingName',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_11_BuldingName_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>N&ordm; apartado de correos (Opcional)</b>',
					name: 'inputFieldType_11_PoBox',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_11_PoBox_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>C&oacute;digo Postal (Opcional)</b>',
					name: 'inputFieldType_11_PostalCode',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_11_PostalCode_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',	
					vtype: 'postalCodeValidator',
					maxLength: 255
				},
				Ext.create('front.nationality', {
					store: Ext.create('front.StoreNationality', {
						id:  me.attributes.fpId+'_StoreNationality_11'
					}),
					id: me.attributes.fpId+'_inputFieldType_11_Country_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_11_Country',
					anchor: '100%',
					labelSeparator : "",
					emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
					fieldLabel: '<b>C&oacute;digo de Pa&iacute;s</b>',
					allowBlank: false,
					listeners:{
						select: function (){
							onAddressCountrySelect(this,me.attributes.fpId);
						}
					}
				}),
				Ext.create('front.ComboAddressProvinces', {
					store: Ext.create('front.StoreAddressProvinces', {
						id: me.attributes.fpId+'_StoreAddressProvinces_11'
					}),
					id: me.attributes.fpId+'_inputFieldType_11_Province_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_11_Province',
					labelSeparator : "",
					emptyText:'Selecciona Provincia..',
					fieldLabel: '<b>Provincia</b>',
					allowBlank: false,
					maxLength: 255,
					disabled: true,
					queryMode: 'local',
					listeners:{
						select : function(){
							onProvinceAddressSelectInputFieldTypes(this,me.attributes.fpId);
						}
					}
				}),
				Ext.create('front.ComboAddressTowns', {
					store: Ext.create('front.StoreAddressTowns', {
						id: me.attributes.fpId+'_StoreAddressTowns_11'
					}),
					id: me.attributes.fpId+'_inputFieldType_11_Town_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_11_Town',
					labelSeparator : "",
					disabled: true,
					emptyText:'Selecciona Localidad..',
					fieldLabel: '<b>Localidad</b>',
					allowBlank: false,
					maxLength: 255
				})
				]
		});
			
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Soporte de cabina */
Ext.define('front.inputForm_12', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
       		 type: 'table',
       		 // The total column count must be specified here
       		 columns: 1
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '98.2%'
	      	},
			frame: false,
			items: [
				{
					xtype: 'textfield',
					fieldLabel: '<b>Soporte cabina</b>',
					name: 'inputFieldType_12',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_12_'+front.globalVariables.rdhiRequestId,
					vtype: 'cabinSupportValidator',
					allowBlank: false,
					maxLength: 250
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Domicilio de facturacion */
Ext.define('front.inputForm_13', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 3
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '94.5%'
	      	},
			items: [
				{
					xtype: 'textfield',
					fieldLabel: '<b>Calle</b>',
					allowBlank: false,
					name: 'inputFieldType_13_StreetName',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_13_StreetName_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>N&ordm; del edificio (Opcional)</b>',
					allowBlank: true,	
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					name: 'inputFieldType_13_BuldingNumber',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_13_BuldingNumber_'+front.globalVariables.rdhiRequestId ,
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>N&ordm; piso (Opcional)</b>',
					name: 'inputFieldType_13_FlatNumber',
					labelSeparator : "",
					allowBlank: true,	
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					id: me.attributes.fpId+'_inputFieldType_13_FlatNumber_'+front.globalVariables.rdhiRequestId,
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>Nombre del edificio (Opcional)</b>',
					name: 'inputFieldType_13_BuldingName',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_13_BuldingName_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>N&ordm; apartado de correos (Opcional)</b>',
					name: 'inputFieldType_13_PoBox',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_13_PoBox_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 255
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>C&oacute;digo Postal (Opcional)</b>',
					name: 'inputFieldType_13_PostalCode',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_13_PostalCode_'+front.globalVariables.rdhiRequestId,	
					labelAlign: 'top',	
					vtype: 'postalCodeValidator',
					maxLength: 255
				},
				Ext.create('front.nationality', {
					store: Ext.create('front.StoreNationality', {
						id:  me.attributes.fpId+'_StoreNationality_13'
					}),
					id: me.attributes.fpId+'_inputFieldType_13_Country_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_13_Country',
					anchor: '100%',
					labelSeparator : "",
					emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
					fieldLabel: '<b>C&oacute;digo de Pa&iacute;s</b>',
					allowBlank: false,
					listeners:{
						select: function (){
							onAddressCountrySelect(this,me.attributes.fpId);
						}
					}
				}),
				Ext.create('front.ComboAddressProvinces', {
					store: Ext.create('front.StoreAddressProvinces', {
						id: me.attributes.fpId+'_StoreAddressProvinces_13'
					}),
					id: me.attributes.fpId+'_inputFieldType_13_Province_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_13_Province',
					labelSeparator : "",
					emptyText:'Selecciona Provincia..',
					fieldLabel: '<b>Provincia</b>',
					maxLength: 255,
					allowBlank: false,
					disabled: true,					
					queryMode: 'local',
					listeners:{
						select : function(){
							onProvinceAddressSelectInputFieldTypes(this,me.attributes.fpId);
						}
					}
				}),
				Ext.create('front.ComboAddressTowns', {
					store: Ext.create('front.StoreAddressTowns', {
						id: me.attributes.fpId+'_StoreAddressTowns_13'
					}),
					id: me.attributes.fpId+'_inputFieldType_13_Town_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_13_Town',
					labelSeparator : "",
					disabled: true,
					emptyText:'Selecciona Localidad..',
					fieldLabel: '<b>Localidad</b>',
					allowBlank: false,
					maxLength: 255
				})
				]
		});
			
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Id de celda */
Ext.define('front.inputForm_14', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 1
	       	},
	       	defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '98.2%'
	      	},
			frame: false,
			items: [
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>Identificador de celda</b>',
					name: 'inputFieldType_14',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_14_'+front.globalVariables.rdhiRequestId,
					vtype: 'cellIdValidator',
					allowBlank: false,
					maxLength: 250
				}				
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Coordenadas */
Ext.define('front.inputForm_15', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
			items: [
				{
					xtype: 'textfield',
					fieldLabel: '<b>Longitud</b>',
					name: 'inputFieldType_15_Longitude',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_15_Longitude_'+front.globalVariables.rdhiRequestId,
					vtype: 'longitudeValidator',
					labelAlign: 'top',
					allowBlank: false,
					maxLength: 11
				},
				{
					xtype: 'textfield',
					fieldLabel: '<b>Latitud</b>',
					name: 'inputFieldType_15_Latitude',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_15_Latitude_'+front.globalVariables.rdhiRequestId,
					vtype: 'latitudeValidator',
					labelAlign: 'top',
					allowBlank: false,
					maxLength: 10
				},
				{
					xtype: 'numberfield',
					keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			        mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
					hideTrigger: true,
					fieldLabel: '<b>Rumbo azimuth (opcional)</b>',
					name: 'inputFieldType_15_Azimuth',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_15_Azimuth_'+front.globalVariables.rdhiRequestId,
					vtype: 'azimuthValidator',
					labelAlign: 'top',
					allowBlank: true
				},
				Ext.create('front.ComboMapDatum', {
					id: me.attributes.fpId+'_inputFieldType_15_ComboMapDatum_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_15_MapDatum',
					labelSeparator : "",
					value: 'WGS84',
					valueField: 'id',
					editable: false,
					fieldLabel: '<b>MapDatum</b>',
					labelAlign: 'top',
					allowBlank: true
				})
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Numero de serie */
Ext.define('front.inputForm_16', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
			items: [
				Ext.create('front.ComboSerialType', {
					id: me.attributes.fpId+'_inputFieldType_16_ComboType_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_16_tipoNumSerie',
					labelSeparator : "",
					value: 'Desconocido',
					valueField: 'id',
					displayField: 'type',
					fieldLabel: '<b>Tipo N&ordm; de serie</b>',
					labelAlign: 'top',
					maxLength: 50,
					listeners: {
						change: function(element, newValue, oldValue){
							if (newValue != oldValue){ //solo si se cambia de tipo de numero de serie
								var field = Ext.getCmp(me.attributes.fpId+'_inputFieldType_16_'+front.globalVariables.rdhiRequestId);
								field.setFieldLabel('<b>'+newValue+'</b>');
								if (newValue == "IMEI"){
									field.reset();
									field.setValue('');
									field.clearInvalid();
									Ext.apply(field, {vtype: 'imeiValidator'}); //cambiamos el tipo de validador
								} else if (newValue == "MAC"){
									field.reset();
									field.setValue('');
									field.clearInvalid();
									Ext.apply(field, {vtype: 'macValidator'}); //cambiamos el tipo de validador
								} else {
									field.setFieldLabel('<b>N&ordm; de Serie</b>');
									field.reset();
									field.setValue('');
									field.clearInvalid();
									Ext.apply(field, {vtype: 'cadenaNumValidator'}); //cambiamos el tipo de validador
								}
							}
						}
					}
				}),
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>N&ordm; de serie</b>',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_16_'+front.globalVariables.rdhiRequestId,
					name: 'inputFieldType_16_NumSerie',
					labelAlign: 'top',
					vtype: 'cadenaNumValidator',
					maxLength: 50,
					allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Direccion IP */
Ext.define('front.inputForm_17', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 1
	       	},
	       	defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '98.2%'
	      	},
			frame: false,
			items: [
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>Direcci&oacute;n IP</b>',
					name: 'inputFieldType_17',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_17_'+front.globalVariables.rdhiRequestId,
					vtype: 'ipValidator',
					maxLength: 250,
					allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: Direccion IP y puerto */
Ext.define('front.inputForm_18', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	 },
	       	 defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
		    items: [
				{
					xtype: 'textfield',
					fieldLabel: '<b>IP</b>',
					name: 'inputFieldType_18_IP',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_18_IP_'+front.globalVariables.rdhiRequestId,
					vtype: 'ipValidator', 
					anchor:'95%',	
					labelAlign: 'top',
					maxLength: 45,
					allowBlank: false
				},
				{
					xtype: 'numberfield',
					hideTrigger: true,
			        keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			        mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
					fieldLabel: '<b>PUERTO</b>',
					name: 'inputFieldType_18_Port',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_18_Port_'+front.globalVariables.rdhiRequestId,
					vtype: 'portValidator',
					allowBlank: false,	
					labelAlign: 'top',
					maxLength: 5,
					anchor:'95%'
				}
	        ]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: MAC */
Ext.define('front.inputForm_19', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
		       	 columns: 1
	       	},
	       	defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '98.2%'
	      	},
			frame: false,
			items: [
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>MAC</b>',
					name: 'inputFieldType_19',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_19_'+front.globalVariables.rdhiRequestId,
					vtype: 'macValidator',
					maxLength: 250,
					allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: EMAIL */
Ext.define('front.inputForm_20', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
		       	 columns: 1
	       	},
	       	defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '98.2%'
	      	},
			frame: false,
			items: [
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>EMAIL</b>',
					name: 'inputFieldType_20',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_20_'+front.globalVariables.rdhiRequestId,
					vtype: 'email', //Definida en extjs 4
					maxLength: 250,
					allowBlank: false
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: TARJETA DE CREDITO */
Ext.define('front.inputForm_21', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			frame: false,
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	},
	       	defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
			items: [
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>N&ordm; de tarjeta de cr&eacute;dito</b>',
					name: 'inputFieldType_21',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_21_'+front.globalVariables.rdhiRequestId,
					vtype: 'creditCardValidator', 
					maxLength: 255,
					allowBlank: false
				},
				{
					xtype: 'numberfield',
					keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			        mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
					hideTrigger: true,
					anchor: '100%',
					fieldLabel: '<b>Importe</b>',
					name: 'inputFieldType_21_Importe',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_21_Importe_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					maxLength: 255,
					allowBlank: false
				},{
					 xtype: 'datefield',			 
					 anchor: '100%',
					 fieldLabel: '<b>Fecha de pago</b>',
					 name: 'inputFieldType_21_Fecha',
					 labelSeparator : "",
					 id: me.attributes.fpId+'_inputFieldType_21_Fecha_'+front.globalVariables.rdhiRequestId,
					 allowBlank: false,
					 listeners:
						{
							focus: function(datefield,event,eOpts)
							{
								if(!datefield.readOnly && datefield.editable){
									datefield.expand();
		       	   			 	}
							}
						}	
				},{
					xtype: 'timefield',
					anchor: '100%',
			        name: 'inputFieldType_21_Hora',
			        format: 'H:i',
			        fieldLabel: '<b>Hora de la fecha de pago</b>',     
			        increment: 30,
			        anchor: '100%',
			        id: me.attributes.fpId+'_inputFieldType_21_Hora_'+front.globalVariables.rdhiRequestId,
					allowBlank: false,
			        listeners:
					{
						focus: function(timefield,event,eOpts)
						{
							if(!timefield.readOnly && timefield.editable){
								timefield.expand();
	       	        	 	}
						}
					}	
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: CUENTA BANCARIA */
Ext.define('front.inputForm_22', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			layout: {
	       		 type: 'table',
	       		 // The total column count must be specified here
	       		 columns: 2
	       	},
	       	defaults: {
	       		 // applied to each contained panel
	       		 labelAlign: 'top',
	       		 width: '96.5%'
	      	},
			frame: false,
			items: [
				{
					xtype: 'textfield',
					anchor: '100%',
					fieldLabel: '<b>Cuenta bancaria</b>',
					name: 'inputFieldType_22',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_22_'+front.globalVariables.rdhiRequestId,
					vtype: 'accountNumberValidator',
					maxLength: 255,
					allowBlank: false
				},{
					xtype: 'numberfield',
					keyNavEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde teclado
			        mouseWheelEnabled: false, //Deshabilitar la posibilidad de aumentar o disminuir el valor del campo desde la rueda de raton
					hideTrigger: true,
					anchor: '100%',
					fieldLabel: '<b>Importe</b>',
					name: 'inputFieldType_22_Importe',
					labelSeparator : "",
					id: me.attributes.fpId+'_inputFieldType_22_Importe_'+front.globalVariables.rdhiRequestId,
					labelAlign: 'top',
					maxLength: 255,
					allowBlank: false
				},{
					 xtype: 'datefield',			 
					 anchor: '100%',
					 fieldLabel: '<b>Fecha de pago</b>',
					 name: 'inputFieldType_22_Fecha',
					 labelSeparator : "",
					 id: me.attributes.fpId+'_inputFieldType_22_Fecha_'+front.globalVariables.rdhiRequestId,
					 allowBlank: false,
					 listeners:
						{
							focus: function(datefield,event,eOpts)
							{
								if(!datefield.readOnly && datefield.editable){
									datefield.expand();
		       	        	 	}		       	        			 
							}
						}	
				},{
					xtype: 'timefield',
					anchor: '100%',
			        name: 'inputFieldType_22_Hora',
			        format: 'H:i',
			        fieldLabel: '<b>Hora de la fecha de pago</b>',     
			        increment: 30,
			        maxLength: 6,
			        anchor: '100%',
			        id: me.attributes.fpId+'_inputFieldType_22_Hora_'+front.globalVariables.rdhiRequestId,
					allowBlank: false,
			        listeners:
					{
						focus: function(timefield,event,eOpts)
						{
							if(!timefield.readOnly && timefield.editable){
								timefield.expand();
       	       			 	}
						}
					}	
				}
			]
		});
		me.callParent(arguments);
	}
});
/* Formulario que contiene el input field: NO ESTRUCTURADO */
Ext.define('front.inputForm_99', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			items: [
				{}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: NO ESTRUCTURADO para las peticiones del formulario de pre-alta */
Ext.define('front.inputForm_noStruct_99', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			items: [
				{
		        		 xtype: 'textareafield',
		        		 id: me.attributes.fpId+'_inputFieldType_99_'+front.globalVariables.rdhiRequestId,
		        		 grow: true,
		        		 labelSeparator: "",
		        		 fieldLabel: '<b>Informaci&oacute;n no estructurada</b>',
		        		 emptyText: "Introduzca datos adiciones para texto no estructurado...",
		        		 name: 'inputFieldType_99',
		        		 maxLength: 250,
		        		 enforceMaxLength: true,
		        		 anchor: '100%',
		        		 allowBlank: false,
		        		 allowOnlyWhitespace: false,
		        		 preventScrollbars: true
				}
			]
		});
		me.callParent(arguments);
	}
});

Ext.define('front.dateForm',{
	extend:'Ext.form.Panel',
	
	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
	        	 layout: {
	        		 type: 'table',
	        		 // The total column count must be specified here
	        		 columns: 4
	        	 },
	        	 defaults: {
	        		 // applied to each contained panel
	        		 labelAlign: 'top',
	        		 width: '93%'
	        	 },
	        	 items: [

	        	         // Tenemos 4 items,
	        	         // 1. FechaInicial	2.HoraInicial	3.FechaFinal	4.HoraFinal
	        	         {
	        	        	 xtype: 'datefield',	//1.FechaInicial
	        	        	 id: me.attributes.fpId+'_fromDate',
	        	        	 name: 'START_DATE',
	        	        	 labelSeparator : "",
	        	        	 fieldLabel: '<b>Fecha Inicial</b>',
	        	        	 vtype: 'daterange',
	        	        	 endDateField: me.attributes.fpId+'_toDate',
	        	        	 startDay: 1,
	        	        	 emptyText:'Seleccione Fecha Inicial...',
	        	        	 dateRangeMin: '', //necesario para el validador de fechas
	        	        	 maxValue: new Date(),
	        	        	 allowBlank: false,
	        	        	 listeners:
	        	        	 {

	        	        		 focus: function(datefield,event,eOpts)
	        	        		 {
	        	        			 if(!datefield.readOnly && datefield.editable){
	        	        				 datefield.expand();
	        	        				 onFechaInicioInputFieldTypes(this,me.attributes.fpId);
		        	        			 Ext.getCmp(me.attributes.fpId+'_fromHour').isValid();
		        	        			 Ext.getCmp(me.attributes.fpId+'_toHour').isValid();
	        	        			 }
	        	        		 },
	        	        		 select: function()
	        	        		 {
	        	        			 onFechaInicioInputFieldTypes(this,me.attributes.fpId);
	        	        			 Ext.getCmp(me.attributes.fpId+'_fromHour').isValid();
	        	        			 Ext.getCmp(me.attributes.fpId+'_toHour').isValid();
	        	        		 }

	        	        	 }
	        	         },

	        	         {
	        	        	 xtype: 'timefield',		//2.HoraInicial
	        	        	 id: me.attributes.fpId+'_fromHour',
	        	        	 name: 'START_HOUR',
	        	        	 labelSeparator : "",
	        	        	 fieldLabel: '<b>Hora Inicial</b>',
	        	        	 startDateField: me.attributes.fpId+'_fromDate',
	        	        	 endDateField: me.attributes.fpId+'_toDate',
	        	        	 endTimeField: me.attributes.fpId+'_toHour',
	        	        	 vtype: 'timerange_inicial',
	        	        	 vtypeText:'La hora es inv&aacute;lida',
	        	        	 format: 'H:i:s',
	        	        	 //submitFormat: 'H:i:s',
	        	        	 value: '00:00:00',
	        	        	 minValue: '00:00:00',
	        	        	 maxValue: '23:59:59',
	        	        	 disabled: true,
	        	        	 allowBlank: false,
	        	        	 listeners:
	        	        	 {
	        	        		 focus: function(timefield,event,eOpts)
	        	        		 {
	        	        			 if(!timefield.readOnly && timefield.editable){
	        	        				 timefield.expand();
	        	        			 }
	        	        		 },
	        	        		 select: function()
	        	        		 {
	        	        			 if (Ext.getCmp(me.attributes.fpId+'_fromHour')<=Ext.getCmp(me.attributes.fpId+'_toHour')){
	        	        				 Ext.getCmp(me.attributes.fpId+'_toHour').isValid();
	        	        				 this.validate();
	        	        			 }
	        	        		 }
	        	        	 }


	        	         },


	        	         {
	        	        	 xtype: 'datefield',		//3. FechaFinal
	        	        	 id: me.attributes.fpId+'_toDate',
	        	        	 name: 'END_DATE',
	        	        	 labelSeparator : "",
	        	        	 fieldLabel: '<b>Fecha Final</b>',
	        	        	 vtype: 'daterange',
	        	        	 startDateField: me.attributes.fpId+'_fromDate',
	        	        	 emptyText:'Seleccione Fecha Final...',
	        	        	 startDay: 1,
	        	        	 //dateRangeMax: '', //necesario para el validador de fechas
	        	        	 maxValue: new Date(),
	        	        	 allowBlank: false,
	        	        	 listeners:
	        	        	 {

	        	        		 focus: function(datefield,event,eOpts)
	        	        		 {
	        	        			 if(!datefield.readOnly && datefield.editable){
	        	        				 datefield.expand();
	        	        				 onFechaFinalInputFieldTypes(this,me.attributes.fpId);
	        	        				 Ext.getCmp(me.attributes.fpId+'_toHour').isValid();
		        	        			 Ext.getCmp(me.attributes.fpId+'_fromHour').isValid();
	        	        			 }
	        	        		 },
	        	        		 select: function()
	        	        		 {
	        	        			 onFechaFinalInputFieldTypes(this,me.attributes.fpId);
	        	        			 Ext.getCmp(me.attributes.fpId+'_toHour').isValid();
	        	        			 Ext.getCmp(me.attributes.fpId+'_fromHour').isValid();

	        	        		 },


	        	        	 }
	        	         }, 

	        	         {
	        	        	 xtype: 'timefield',		//4. HoraFinal
	        	        	 id: me.attributes.fpId+'_toHour',
	        	        	 name: 'END_HOUR',
	        	        	 labelSeparator : "",
	        	        	 fieldLabel: '<b>Hora Final</b>',
	        	        	 startDateField: me.attributes.fpId+'_fromDate',
	        	        	 endDateField: me.attributes.fpId+'_toDate',
	        	        	 startTimeField: me.attributes.fpId+'_fromHour',
	        	        	 vtype: 'timerange_final',
	        	        	 vtypeText:'La hora es inv&aacute;lida',
	        	        	 format: 'H:i:s',
	        	        	 //submitFormat: 'H:i:s',
	        	        	 minValue: '00:00:00',
	        	        	 maxValue: '23:59:59',
	        	        	 value: '23:59:59',
	        	        	 disabled: true,
	        	        	 allowBlank: false,
	        	        	 listeners: 
	        	        	 {   								    	
	        	        		 focus: function(timefield,event,eOpts)
	        	        		 {
	        	        			 if(!timefield.readOnly && timefield.editable){
	        	        				 timefield.expand();
	        	        			 }
	        	        		 },
	        	        		 select: function()
	        	        		 {
	        	        			 if (Ext.getCmp(me.attributes.fpId+'_fromHour')<=Ext.getCmp(me.attributes.fpId+'_toHour')){
	        	        				 Ext.getCmp(me.attributes.fpId+'_fromHour').isValid();
	        	        				 this.validate();
	        	        			 }
	        	        		 }
	        	        	 }


	        	         }
	         ]   
		});
		me.callParent(arguments);
	}
	
});