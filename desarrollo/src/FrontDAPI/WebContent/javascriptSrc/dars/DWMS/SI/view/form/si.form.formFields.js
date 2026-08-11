Ext.define('front.sgi.customTextArea',{
	extend: 'Ext.form.field.TextArea',
	alias: 'widget.customTextArea',
     	grow: true,
     	labelSeparator: "",
     	maxLength: 500,
     	enforceMaxLength: true,
     	allowBlank: true,
     	padding: 0,
     	maxHeight: 250
});