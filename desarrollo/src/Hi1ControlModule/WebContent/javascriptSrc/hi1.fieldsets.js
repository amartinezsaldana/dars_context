/**
 * Definicion de la clase 'hi1.fieldsets.js', 
 * clase que contendra definicion de todos los fieldsets
 * en el proyecto HI1
 */
Ext.define('hi1.customFieldset', {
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
	cls: 'hi1fieldset'
});