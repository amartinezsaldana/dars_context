lec.getForm = function getForm(){
//	function getForm(){
	var lecForm = Ext.create('lec.form.peticiones',{
		itemId: 'lec.form.peticiones'
	});
	return lecForm;
};

/***************************** FIELDSETS **************************************/

Ext.define( 'lec.fieldset.reqData',{
	extend: 'Ext.form.FieldSet',
	alias: ['widget.lec.fieldset.reqData'],
	baseCls: 'x-fieldset, fieldset_bold_style, fcfieldset',
	title: 'Datos de la petición',
	layout: 'vbox',
	itemId: 'lec.fieldset.data',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	removeInputContainer: function(){
		var container = this.down('component[itemId/="container.inputField_"]');
		this.remove(container, true);
		this.updateLayout();
	},	
	items: [
		{
			xtype: 'fieldcontainer',
			itemId: 'lec.container.reqField',
			layout: {
				type: 'table',
				columns: 2,
				tdAttrs: {
					style: 'padding: 0 10px; margin: 5 0 5 0'
				}
			},items:[
				{
					xtype: 'fc.combo.priority',
					width: '100%',
					colspan: 1,
					allowBlank: false,
					name: 'LC003_PRIORITY_ID',
				},
				{
					xtype: 'textfield',
					colspan: 1,
					width: '100%',
					fieldLabel: 'Petición anterior relacionada:',
					labelAlign: 'top',
					labelClsExtra: 'label_bold_style',
					emptyText: 'Id de la petición relacionada',
					name: 'LC003_RELATED_LEC_ID'
				},
				{
					xtype: 'fc.combo.services',
					itemId: 'lec.form.combo.services',
					colspan: 1,
					width: '100%',
					store: Ext.create('fc.store.services',{}),
					allowBlank: false,
					name: 'SERVICE_ID',
					listeners: {
						select: function(combo, record){
							var thisForm = combo.up('form');
							thisForm.down('component[itemId="lec.form.grid.catalog"]').getStore().removeAll();
							var fieldTypeCombo = thisForm.down('combo[itemId="lec.form.combo.inputTypes"]');

							fieldTypeCombo.cleanReset();
							fieldTypeCombo.setDisableConfig(true);
							//Eliminamos el contenedor de inputFieldData
							this.up('fieldset').removeInputContainer();

							fieldTypeCombo.store.getProxy().extraParams.service_id = combo.getValue();
							fieldTypeCombo.store.getProxy().extraParams.module_id = 9;
							fieldTypeCombo.store.load({
								callback: function(){
									fieldTypeCombo.setDisableConfig(false);
								}
							})
						}
					}
				},
				{
					xtype: 'fc.combo.inputTypes',
					itemId: 'lec.form.combo.inputTypes',
					colspan: 1,
					width: '100%',
					store: Ext.create('fc.store.inputTypes', {}),
					disabled: true,
					allowBlank: false,
					name: 'LC019_IF_TYPE_PK_ID',
					listeners: {
						select: function(combo, record){
							//Reemplazamos el panel
							lec.form.configureFormFieldByInputType(combo.up('form'), combo.getValue());
							let catalogGrid = combo.up('form').down('component[itemId ="lec.form.grid.catalog"]');
							const serviceCombo = combo.up('form').down('component[itemId ="lec.form.combo.services"]');

							catalogGrid.store.load({
								params:{
									input_field_type: combo.getValue(),
									service_id: serviceCombo.getValue()
								}
							});
						}
					}
				},
				]
		},
		/////////////////////////
		//Componente dummy usado como referencia para sustituir el contenedor de campos del tipo de dato aportado
		{
			xtype: 'splitter',
			disabled: true,
			hidden: true,
			itemId: 'lec.request.field.dummy'
		},	
		/////////////////////////
		{
			xtype: 'fieldcontainer',
			itemId: 'lec.container.dateField',
			layout: {
				type: 'table',
				columns: 4,
				tdAttrs: {
					style: 'padding: 0 10px; margin: 5 0 5 0'
				}
			},
			items:[
				{
					xtype: 'datefield',
					itemId: 'lec.form.field.startDate',
					colspan: 1,
					width: '100%',
					emptyText: 'Seleccione la fecha de inicio',
					fieldLabel: 'Fecha de inicio',
					labelAlign: 'top',
					labelClsExtra: 'label_bold_style',
					format: 'd/m/Y',
					allowBlank: false,
					vfield: 'end_date',
					//vfield: 'start_date',
					vtype: 'daterange',
					formatText: '',
					name: 'START_DATE',
					listeners:{
						change: function(field){
							const parentForm = field.up('form');
							const endDateField = parentForm.down('component[itemId/="lec.form.field.endDate"]');
							const startHourField = parentForm.down('component[itemId/="lec.form.field.startHour"]');
							const endHourField= parentForm.down('component[itemId/="lec.form.field.endHour"]');

							//if(field.isValid()){
							endDateField.setDisabled(true);
							endDateField.reset();
							endHourField.setDisabled(true);
							endHourField.reset();
							endDateField.setMinValue(field.getValue());
							startHourField.setDisabled(!field.isValid());
							//}
						}
					}
				},
				{
					xtype: 'timefield',
					itemId: 'lec.form.field.startHour',
					colspan: 1,
					width: '100%',
					emptyText: 'Seleccione la hora de inicio',
					fieldLabel: 'Hora de inicio',
					labelAlign: 'top',
					labelClsExtra: 'label_bold_style',
					format: 'H:i:s',
					minValue: '00:00:00',
					maxValue: '23:59:59',
					allowBlank: false,
					vfield: 'end_hour',
					//vfield: 'start_hour',
					vtype: 'daterangeHour',
					//vtype: 'timeHour',
					formatText: '',
					name: 'START_HOUR',
					disabled: true,
					listeners:{
						change: function(field){
							const parentForm = field.up('form');
							const endDateField = parentForm.down('component[itemId/="lec.form.field.endDate"]');
							const endHourField= parentForm.down('component[itemId/="lec.form.field.endHour"]');
							//if(field.isValid()){
							endDateField.setDisabled(!field.isValid());
							endHourField.setDisabled(true);
							endHourField.reset();
							//}
						}
					}
				},
				{
					xtype: 'datefield',
					itemId: 'lec.form.field.endDate',
					colspan: 1,
					width: '100%',
					emptyText: 'Seleccione la fecha de fin',
					fieldLabel: 'Fecha de fin',
					labelAlign: 'top',
					labelClsExtra: 'label_bold_style',
					format: 'd/m/Y',
					allowBlank: false,
					vfield: 'start_date',
					//vfield: 'end_date',
					vtype: 'daterange',
					formatText: '',
					name: 'END_DATE',
					disabled: true,
					listeners:{
						change: function(field){
							const parentForm = field.up('form');
							const startHourField= parentForm.down('component[itemId/="lec.form.field.startHour"]');
							const endHourField= parentForm.down('component[itemId/="lec.form.field.endHour"]');
							const startDateField = parentForm.down('component[itemId/="lec.form.field.startDate"]');

							endHourField.setDisabled(!field.isValid());
							endHourField.setMinValue('00:00:00');
							var parsedStartDate = Ext.Date.format(startDateField.getValue(), 'd/m/Y');
							var parsedEndDate = Ext.Date.format(field.getValue(), 'd/m/Y');
							//var parsedStartDate = Ext.Date.parse(startDateField.getValue(), 'd/m/Y');
							//var parsedEndDate = Ext.Date.parse(field.getValue(), 'd/m/Y');
							if(parsedStartDate === parsedEndDate){
								endHourField.setMinValue(startHourField.getValue());
							}
						}
					}
				},
				{
					xtype: 'timefield',
					itemId: 'lec.form.field.endHour',
					colspan: 1,
					width: '100%',
					emptyText: 'Seleccione la hora de fin',
					fieldLabel: 'Hora de fin',
					labelAlign: 'top',
					labelClsExtra: 'label_bold_style',
					format: 'H:i:s',
					minValue: '00:00:00',
					maxValue: '23:59:59',
					allowBlank: false,
					vfield: 'start_hour',
					//vfield: 'end_hour',
					vtype: 'daterangeHour',
					//vtype: 'timeHour',
					formatText: '',
					name: 'END_HOUR',
					disabled: true
				}
				] 
		}

		]
});



/***************************** FORMULARIO ************************************/

Ext.define('lec.form.peticiones', {
	extend: 'Ext.form.Panel',
	itemId: 'lec.form.request',
	requires: [
		'fc.store.csp',
		'lec.grid.catalog'
		],
		height: '100%',
		width: '100%',
		title: 'Creación de peticiones de Lecrim',
		/**Atributos adicionales a definir para usar segun corresponda. Estos atributos no estan en la documentacion de EXTJs
		 * ya que seran definidos por el programador*/
		customConfig:{
			formMode: ''
		},
		defaults: {
			// applied to each contained panel
			labelAlign: 'top',
			width: '100%',
			margin: '5 5 5 5'
		},
		autoScroll: true,
		bodyPadding: '5%',
		collapsible: false,
		scrollable: true,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'fc.fieldset.userData'
					,itemId: 'lec.fieldset.userData'
			},
			{
				xtype: 'ofi.fieldset.data'
					,itemId: 'lec.fieldset.ofiData'
			},
			{
				xtype: 'ofi.fieldset.cspSelector'
					,itemId: 'lec.fieldset.cspSelector'
			},
			{
				xtype: 'lec.fieldset.reqData'
					,itemId: 'lec.fieldset.data'
			},		
			{
				xtype: 'fieldset',
				baseCls: 'x-fieldset, fieldset_bold_style, fcfieldset',
				title: 'Peticiones del catalogo',
				itemId: 'lec.fieldset.catalogue',
				//collapsible: true,
				items: [
					{
						xtype: 'lec.grid.catalog',
						itemId: 'lec.form.grid.catalog'	
					}
					]
			},
			{
				xtype: 'lec.grid.requestForm',
				itemId: 'lec.form.grid.request.list',
				store: Ext.create('lec.store.request'),
			}
			],
			dockedItems: [
				{
					xtype: 'toolbar',
					dock: 'bottom',
					minheight: 60,
					layout: {
						type: 'hbox',
						pack: 'end'
					},
					items: [
						{
							xtype: 'button',
							itemId: 'lec.form.button.validate',
							text: 'Validar',							
							handler: function(button){
								var validtyText = "El formulario no es válido, compruebe los campos marcados.";
								if(button.up('form').isValid()){
									var validtyText = "El formulario es válido.";
								}
								//Ext.Msg.alert('Información', validtyText);
								Ext.Msg.show({
								    title:'INFO',
								    message: validtyText,
								    closeAction: 'destroy',
								    closable: false,
								    draggable: false,
								    buttons: Ext.Msg.OK,
								});
							}
						},
						{
							xtype: 'button',
							itemId: 'lec.form.button.create.request',
							text: 'Crear Peticiones',
							disabled: true,
							handler: function(button){
								//Si el formulario es valido llamamos a la funcion encargada de crear las peticiones y oficios en BBDD
								if(!button.up('form').hasInvalidField() ){
									const hNodeCombo = button.up('form').down('component[itemId="ofi.field.adGroup"]');
									//Mapeamos los datos del formulario en un record
									let auxRecord = Ext.create('fc.model.mapping', button.up('form').getValues());
									auxRecord.set('LC003_CREATE_USER_CODE', fc.globalVariables.connectedUser);
									auxRecord.set('LC003_AD_H_NODE_ID', hNodeCombo.getSelection().data.AD_H_NODE_PK_ID);

									const gridList = button.up('form').down('component[itemId="lec.form.grid.request.list"]');
									const cspSelector = button.up('form').down('component[itemId="ofi.itemSelector.csp"]');
									
									//Recuperamos la lista de csps seleccionados del store del cspSelector correspondiente.
									const cspList = cspSelector.toField.store.getRange();
									
									//const waitWindow = Ext.MessageBox.wait('Creando las peticiones de lecrim, por favor espere.');
									button.up('form').mask('Creando las peticiones de lecrim en el sistema, por favor espere...');
									submitFormCreation(cspList, auxRecord, gridList.store.getRange()).then(
											function(){
												button.up('form').unmask();
												Ext.Msg.show({
												    title:'INFO',
												    message: 'Se han generado correctamente las solicitudes de lecrim',
												    closeAction: 'destroy',
												    closable: false,
												    draggable: false,
												    buttons: Ext.Msg.OK,
												});
												button.up('form').reset();												
												cspSelector.store.load();
												gridList.store.removeAll();
												button.up('form').down('component[itemId="ofi.combo.diligencia.type"]').setValue(2);
												button.up('form').down('component[itemId="lec.form.grid.catalog"]').getStore().removeAll();
											},
											function(error){
												//waitWindow.close();
												button.up('form').unmask();
												Ext.Msg.show({
												    title:'INFO',
												    message: 'Error al generar las peticiones de lecrim',
												    closeAction: 'destroy',
												    closable: false,
												    draggable: false,
												    buttons: Ext.Msg.OK,
												});												
												console.log('Error al generar las peticiones de lecrim');
											}
									);
								}
							}
						}
						]
				}
				],
				listeners:{
					//Evento de para validar el formulario y habilitar el boton unicamente al cumplirse las validaciones de los campos.
					fieldvaliditychange: function(form, field, isValid){
						this.enableCreationButton(form);
					},
					dirtychange: function (obj, isDirty){
						this.enableCreationButton(this);
					},
				},
				enableCreationButton: function(form){
					const button = form.down('component[itemId="lec.form.button.create.request"]');
					const gridList = form.down('component[itemId="lec.form.grid.request.list"]');

					/**El metodo is invalid comprueba si el formulario no es valido, pero no marca los campos invalidos.
					Es una solucion para la validacion inicial mas elegante ya que resulta transparente para el usuario.*/
					var formIsInvalid =  form.hasInvalidField();
					button.setDisabled(true);
					if(!formIsInvalid && gridList.getStore().data.length > 0){
						button.setDisabled(false);
					}
				},
				/**Funciones custom para administrar el modo del formulario.*/
				setFormMode: function(formMode){
					this.customConfig.formMode = formMode;
					//TODO pendiente de implementar la funcionalidad
					/*Procesamos el formMode para precargar la configuracion del formulario.*/
				},
				getFormMode: function(){
					return this.customConfig.formMode; 
				}
});
