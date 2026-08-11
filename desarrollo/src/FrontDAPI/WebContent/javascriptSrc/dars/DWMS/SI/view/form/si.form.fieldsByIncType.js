/********************* DEFINICION DE LOS DISTINTOS PANELES DEL FORMULARIO DE INCIDENCIAS *****************************/
/*Panel con los campos de las incidencias de tipo intervencion*/
Ext.define('sgi.panel.incType_1',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_1 = this;

		Ext.apply(panel_1, {
			itemId: 'sgi.panel.inc_type_1',
			layout:{
				type: 'table',
				columns: 2
			},
			defaults: {
				labelAlign: 'top',
				width: '100%',
				tdAttrs: { style: 'padding: 0 10px;' }
			},
			items:[
			       //Items
			       Ext.create('front.sgi.ComboCourts', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.storeCourts',{}),
			    	   pageSize: 15,
			    	   itemId: 'sgi.form.inc.field.court',
			    	   name: 'INC_COURT_ID',
			    	   colspan: 2,
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.courtCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.courtCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false
			       }),
			       {
			    	   xtype: 'textfield',
			    	   labelCls: 'label_bold_style',
			    	   itemId: 'sgi.form.inc.field.IlcId',
			    	   name: 'INC_ILC_NUMBER',
			    	   labelSeparator: "",
			    	   colspan: 1,
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.ilcId_label[front.language],
			    	   /*Validadores*/
			    	   allowBlank: false
			       },
			       {
			    	   xtype: 'textfield',
			    	   labelCls: 'label_bold_style',
			    	   itemId: 'sgi.form.inc.field.procNumber',
			    	   name: 'INC_PROCEDURE_NUMBER',
			    	   labelSeparator: "",
			    	   colspan: 1,
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.procNumber_label[front.language],
			    	   /*Validadores*/
			    	   allowBlank: false,
			    	   //vtype: 'warrantNumberValidator',
			    	   vtype: 'warrantAlphaNumericValidator',
			    	   maxLength: 16,
			    	   enforceMaxLength: true
			       },
			       Ext.create('front.ComboProcedureTypes',{
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.StoreProcedureTypes',{}),
			    	   itemId: 'sgi.form.inc.field.procTypes',
			    	   name: 'INC_PROCEDURE_TYPE',
			    	   colspan: 1,
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.procTypeCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.procTypeCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false
			       }),
			       Ext.create('front.ComboCsps',{
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.StoreCsps.Pagin',{}),
			    	   pageSize: 15,
			    	   itemId: panel_1.itemId+'.field.csp',
			    	   name: 'INC_CSP_ID',
			    	   colspan: 1,
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.cspsCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.cspsCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false
			       }),
			       Ext.create('front.sgi.ComboLeas', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.StoreLeas',{}),
			    	   name: 'INC_LEA_ID',
			    	   itemId: 'sgi.form.inc.field.system',
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   colspan: 1,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.leaCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.leaCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false,			    	   
			    	   listeners:{
			    		   afterrender: function(combo, opts){
			    		   }
			    	   }
			       }),
			       {
			    	   xtype: 'numberfield',
			    	   itemId: 'sgi.form.inc.field.IlcReqId',
			    	   name: 'INC_ILC_ID',
			    	   hidden: true,
			    	   allowBlank: true
			       }
			       ]
		});
		panel_1.callParent([arguments]);
	}


});
/*Panel con los campos de las incidencias de tipo conservación de datos*/
Ext.define('sgi.panel.incType_2',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_2 = this;

		Ext.apply(panel_2, {
			itemId: 'sgi.panel.inc_type_2',
			layout:{
				type: 'table',
				columns: 2
			},
			defaults: {
				labelAlign: 'top',
				width: '100%',
				tdAttrs: { style: 'padding: 0 10px;' }
			},
			items:[
			       //Items
			       Ext.create('front.sgi.ComboCourts', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.storeCourts',{}),
			    	   pageSize: 15,
			    	   itemId: 'sgi.form.inc.field.court',
			    	   name: 'INC_COURT_ID',
			    	   colspan: 2,
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.courtCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.courtCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false
			       }),
			       {
			    	   xtype: 'textfield',
			    	   labelCls: 'label_bold_style',
			    	   itemId: 'sgi.form.inc.field.cdId',
			    	   name: 'INC_REQ_NUMBER',
			    	   labelSeparator: "",
			    	   colspan: 1,
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.drId_label[front.language],
			    	   /*Validadores*/			    	   
			    	   allowBlank: false
			       },
			       {
			    	   xtype: 'textfield',
			    	   labelCls: 'label_bold_style',
			    	   itemId: 'sgi.form.inc.field.procNumber',
			    	   name: 'INC_PROCEDURE_NUMBER',
			    	   labelSeparator: "",
			    	   colspan: 1,
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.procNumber_label[front.language],
			    	   /*Validadores*/			    	   
			    	   allowBlank: false,
			    	   //vtype: 'warrantNumberValidator',
			    	   vtype: 'warrantAlphaNumericValidator',
			    	   maxLength: 16,
			    	   enforceMaxLength: true
			       },
			       Ext.create('front.ComboProcedureTypes',{
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.StoreProcedureTypes',{}),
			    	   itemId: 'sgi.form.inc.field.procTypes',
			    	   name: 'INC_PROCEDURE_TYPE',
			    	   colspan: 1,
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.procTypeCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.procTypeCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false
			       }),
			       Ext.create('front.ComboCsps',{
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.StoreCsps.Pagin',{}),
			    	   pageSize: 15,
			    	   itemId: 'sgi.form.inc.field.csp',
			    	   name: 'INC_CSP_ID',
			    	   colspan: 1,
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.cspsCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.cspsCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false
			       }),
			       Ext.create('front.sgi.ComboLeas', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.sgi.StoreLeas',{}),
			    	   name: 'INC_LEA_ID',
			    	   itemId: 'sgi.form.inc.field.system',
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   colspan: 1,
			    	   emptyText: front.multilanguage.sgi.incTypePanel.fields.leaCombo_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.sgi.incTypePanel.fields.leaCombo_label[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false,			    	   
			    	   listeners:{
			    		   afterrender: function(combo, opts){
			    		   }
			    	   }
			       }),
			       {
			    	   xtype: 'numberfield',
			    	   itemId: 'sgi.form.inc.field.cdReqId',
			    	   name: 'INC_REQ_ID',
			    	   hidden: true,
			    	   allowBlank: true 
			       }
			       ]
		});
		panel_2.callParent([arguments]);
	}

});

/*Panel con los campos de las incidencias de hardware*/
Ext.define('sgi.panel.incType_3',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_3 = this;

		Ext.apply(panel_3, {
			itemId: 'sgi.panel.inc_type_3'
		});
		panel_3.callParent([arguments]);
	}
});

/*Panel con los campos de las incidencias de software*/
Ext.define('sgi.panel.incType_4',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_4 = this;

		Ext.apply(panel_4, {

			itemId: 'sgi.panel.inc_type_4'
		});
		panel_4.callParent([arguments]);
	}
});

/*Panel con los campos de las incidencias de la plataforma de Dars*/
Ext.define('sgi.panel.incType_5',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_5 = this;

		Ext.apply(panel_5, {

			itemId: 'sgi.panel.inc_type_5'
		});
		panel_5.callParent([arguments]);
	}
});

/*Panel con los campos de las incidencias de reiteraciones ILC*/
Ext.define('sgi.panel.incType_6',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_6 = this;

		Ext.apply(panel_6, {

			itemId: 'sgi.panel.inc_type_6'
		});
		panel_6.callParent([arguments]);
	}
});

/*Panel con los campos de las incidencias de reiteraciones CD*/
Ext.define('sgi.panel.incType_7',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_7 = this;

		Ext.apply(panel_7, {

			itemId: 'sgi.panel.inc_type_7'
		});
		panel_7.callParent([arguments]);
	}
});

/*Panel con los campos de las incidencias de BlackBerry*/
Ext.define('sgi.panel.incType_8',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_8 = this;

		Ext.apply(panel_8, {

			itemId: 'sgi.panel.inc_type_5'
		});
		panel_8.callParent([arguments]);
	}
});

/*Panel con los campos de las incidencias genericas*/
Ext.define('sgi.panel.incType_9',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var panel_9 = this;

		Ext.apply(panel_9, {

			itemId: 'sgi.panel.inc_type_9'
		});
		panel_9.callParent([arguments]);
	}
});


/**
 * Funcion para mostrar el formulario correspondiente segun el tipo de incidencia
 * @param incTypeId
 */
function loadFieldsByIncType(incForm, incTypeId){
	//Recuperamos el fieldSet que tenemos que modificar.
	var fieldSet = incForm.down('component[itemId/="fieldset.incData"]');
	var comp = incForm.down('component[itemId/="field.dummy"]');
	//recuperamos el index del componente dummy para insertar el panel en el index correspondiente
	var index = fieldSet.items.indexOf(comp);

	//Comprobamos si existe un panel previo
	var oldForm = incForm.down('component[itemId/="panel.inc_type"]');
	if(oldForm != null && typeof oldForm != 'undefined'){
		fieldSet.remove(oldForm, true);
		fieldSet.updateLayout();
	}
	//Creamos el panel en unfcion del tipo de incidencia
	var itemPanel = Ext.create('sgi.panel.incType_'+incTypeId,{});

	fieldSet.insert(index+1, itemPanel);
	fieldSet.updateLayout();
};






