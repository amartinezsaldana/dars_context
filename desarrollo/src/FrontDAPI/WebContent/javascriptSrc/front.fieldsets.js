/**
 * Definicion de la clase 'front.fieldsets.js', 
 * clase que contendra definicion de todos los fieldsets
 */
Ext.define('front.customFieldset', {
	extend: 'Ext.form.FieldSet',
	alias: 'widget.customFieldset',  //Alias a utilizar cuando instanciamos un xtype de este tipo --> Ej: xtype: "customFieldset"
	config: {
				defaultType: 'textfield',
				border: 2,			  
			    defaults: {
			   	 anchor: '100%'
		    	},
		    collapsible:true
			},
	cls: 'frontfieldset'
});