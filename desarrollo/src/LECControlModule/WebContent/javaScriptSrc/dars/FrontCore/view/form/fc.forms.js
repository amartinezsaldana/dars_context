/** alias : String / String[]

List of short aliases for class names. An alias consists of a namespace and a name concatenated by a period as <namespace>.<name>

    namespace - The namespace describes what kind of alias this is and must be all lowercase.
    name - The name of the alias which allows the lazy-instantiation via the alias. The name shouldn't contain any periods.

A list of namespaces and the usages are:

    feature - Grid features
    plugin - Plugins
    store - Ext.data.Store
    widget - Components
 **/

/**
 * Definicion de los fieldset comunes a los distintos formularios 
 */
Ext.define( 'fc.fieldset.userData',{
	extend: 'Ext.form.FieldSet',
	//Definimos un alias para poder invocar a la creacion del componente usando el xtype
	alias: ['widget.fc.fieldset.userData'],
	baseCls: 'x-fieldset, fieldset_bold_style, fcfieldset',
	title: 'Datos del solicitante',
	layout: {
		type: 'table',
		columns: 2,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},
	items: [
		{
			xtype: 'textfield',
			colspan: 1,
			width: '100%',
			fieldLabel: 'Teléfono de contacto',
			labelAlign: 'top',
			labelClsExtra: 'label_bold_style',
			name: 'LC032_CONTACT_PHONE',
			allowBlank: false,
			vtype: 'numTelValidator',
			maxLength: 15,
			enforceMaxLength: true,
		},
		{
			xtype: 'textfield',
			colspan: 1,
			width: '100%',
			fieldLabel: 'Email de contacto',
			labelAlign: 'top',
			labelClsExtra: 'label_bold_style',
			vtype: 'email',
			name: 'LC032_CONTACT_EMAIL',
			allowBlank: false,
			maxLength: 240,
			enforceMaxLength: true,
		}
		]
});