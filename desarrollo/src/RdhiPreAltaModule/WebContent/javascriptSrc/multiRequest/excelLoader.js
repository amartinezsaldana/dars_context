/*****
 ***** Fichero para la funcionalidad de la carga de preAltas a partir de un excel.
 *****/


/*
 * Formulario
 */
Ext.define('prealta.form.excelGeneration', {
	extend: 'Ext.form.Panel',
	alias: ['widget.prealta.form.excelGeneration'],
	initComponent: function() {
		var parentForm = this;
		Ext.apply(parentForm, {
			height: '100%',
			width: '100%',
			/**Atributos adicionales a definir para usar segun corresponda. Estos atributos no estan en la documentacion de EXTJs
			 * ya que seran definidos por el programador*/
			customConfig:{
				formMode: '',
				cspIdParam: null,
				prealtaId: null
			},
			defaults: {
				// applied to each contained panel
				labelAlign: 'top',
				labelClsExtra: 'label_bold_style',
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
			items:[
				{
					xtype: 'fieldcontainer',
					layout: {
						type: 'table',
						columns: 2,
						tdAttrs: {
							style: 'padding: 0 10px; margin: 5 0 5 0'
						}
					},
					items:[
						/******************************************************/
						{
							xtype: 'fc.combo.services',
							itemId: 'prealta.excel.combo.services',
							colspan: 1,
							width: '100%',
							name: 'SERVICE',
							store: Ext.create('prealta.excel.store.services'),
							allowBlank : false,
							listeners:{
								select: function(combo){
									//Formulario contenedor
									const form = combo.up('form');

									const comboInputTypes = combo.up('form').down('component[itemId="prealta.excel.combo.inputTypes"]');
									const comboCatalog = combo.up('form').down('component[itemId="prealta.excel.combo.catalog"]');
									const fileField = combo.up('form').down('component[itemId="prealta.excel.filefield"]');
									const downloadButton = form.down('component[itemId="prealta.excel.button.download"]');

									comboInputTypes.enable();
									comboInputTypes.reset();
									/*comboInputTypes.clearValue();
							comboInputTypes.clearInvalid();
							comboInputTypes.store.clearFilter(true);*/  

									comboCatalog.disable();
									comboCatalog.reset();
									/*comboCatalog.clearValue();
							comboCatalog.clearInvalid();
							comboCatalog.store.clearFilter(true);*/  

									fileField.disable();
									downloadButton.disable();

									//Añadimos el parametro de carga al como de datos aportados
									comboInputTypes.store.proxy.extraParams.service_id = combo.getValue();
									comboInputTypes.store.load();
								}
							}
						},
						{
							xtype: 'fc.combo.inputTypes',
							itemId: 'prealta.excel.combo.inputTypes',
							colspan: 1,
							width: '100%',
							name: 'INPUT_TYPE',
							store: Ext.create('prealta.excel.store.inputTypes'),
							disabled: true,					
							allowBlank : false,
							listeners:{
								select: function(combo){
									//Formulario contenedor
									const form = combo.up('form');

									const comboServices = form.down('component[itemId="prealta.excel.combo.services"]');
									const comboInputTypes = form.down('component[itemId="prealta.excel.combo.inputTypes"]');
									const comboCatalog = form.down('component[itemId="prealta.excel.combo.catalog"]');
									const fileField = form.down('component[itemId="prealta.excel.filefield"]');
									const downloadButton = form.down('component[itemId="prealta.excel.button.download"]');

									comboCatalog.enable();
									comboCatalog.reset();
									/*comboCatalog.clearValue();
									comboCatalog.clearInvalid();
									comboCatalog.store.clearFilter(true); */

									fileField.disable();
									downloadButton.disable();

									//Añadimos el parametro de carga al como de datos aportados
									comboCatalog.store.proxy.extraParams.service_id = comboServices.getValue();
									comboCatalog.store.proxy.extraParams.input_field_type_id = comboInputTypes.getValue();
									comboCatalog.store.proxy.extraParams.csp_id = form.up('window').customConfig.cspIdParam;
									comboCatalog.store.load();
								}
							}
						},
						{
							xtype: 'fc.combo.catalogue',
							itemId: 'prealta.excel.combo.catalog',
							colspan: 2,
							width: '100%',
							name: 'CATALOG_REQUEST',
							store: Ext.create('prealta.excel.store.catalog'),
							disabled: true,
							allowBlank : false,
							listeners:{
								select: function(combo){
									const fileField = combo.up('form').down('component[itemId="prealta.excel.filefield"]');
									const downloadButton = combo.up('form').down('component[itemId="prealta.excel.button.download"]');
									fileField.enable();
									downloadButton.enable();
								}
							}
						},


						/************CAMPOS OCULTOS PARA ALMACENAR INFORMACION ADICIONAL QUE VIAJARA EN EL FORMULARIO*****************/
						{
							xtype: 'textfield',
							itemId: 'prealta.excel.field.csp',
							colspan: 1,
							width: '100%',
							name: 'CSP_ID',
							hidden: true,
							allowBlank : false,
						},
						{
							xtype: 'textfield',
							itemId: 'prealta.excel.field.prealtaId',
							colspan: 1,
							width: '100%',
							name: 'PREALTA_PK_ID',
							hidden: true,
							allowBlank : false,
						},
						/******************************************************/
						]
				},
				{
					xtype: 'fieldcontainer',
					layout: {
						type: 'table',
						columns: 4,
						tdAttrs: {
							style: 'padding: 0 10px; margin: 5 0 5 0'
						}
					},
					items:[
						/******************************************************/				
						//Campo para subir el excel.
						{
							// Campo de tipo file para la imagen del contacto.
							xtype: 'filefield',
							itemId: 'prealta.excel.filefield',
							labelAlign: 'top',
							labelClsExtra: 'label_bold_style',					
							emptyText: 'Subida de archivo',
							fieldLabel: 'Fichero para generacion de las peticiones',
							name: 'excel_file',
							colspan: 3,
							width: '100%',
							buttonText: 'Subir Fichero',
							buttonMargin : 5,
							buttonConfig: {
								//disabled: true
							},
							disabled: true,
							allowBlank : false,
							listeners:{
								change: function(fileField, value){							
									fileField.setRawValue(value.replace(/C:\\fakepath\\/g, ''));
								}
							}

						},
						{
							xtype: 'button',
							itemId: 'prealta.excel.button.download',
							colspan: 1,
							scale: 'small',
							disabled: true,
							style: 'margin: 25px 0px 0px 0px',
							text: 'Descargar plantilla excel',
							//iconCls:'gridDownloadExcel', 
							handler : function(button){								
								var comboCatalog = button.up('form').down('component[itemId="prealta.excel.combo.catalog"]');
								
								Ext.DomHelper.append(document.body, {
									tag: 'iframe',
									id:'ExcelTempDownload',
									frameBorder: 0,
									width: 0,
									height: 0,
									css: 'display:none;visibility:hidden;height:0px;',
									src: 'ExcelTemplateDownload?catalog_id=' + comboCatalog.value
								});
								
							
							}
						},
						/******************************************************/
						]
				}
				],		
				listeners:{
					afterrender: function(form){
						//Precargamos el valor de la operadora en el combo de srvicios
						const comboServices = form.down('component[itemId="prealta.excel.combo.services"]');
						const cspField = form.down('component[itemId="prealta.excel.field.csp"]');
						const preAltaField = form.down('component[itemId="prealta.excel.field.prealtaId"]');
						
						cspField.setValue(form.up('window').customConfig.cspIdParam);
						preAltaField.setValue(form.up('window').customConfig.prealtaId);
						comboServices.store.proxy.extraParams.csp_id = form.up('window').customConfig.cspIdParam ;
					},
					validitychange: function(comp, valid){
						const downloadButton = parentForm.down('component[itemId="prealta.excel.button.download"]');
						downloadButton.setDisabled(!valid);
					},
				},

				//Botonera del formulario
				buttons: [
					{
						xtype: 'button',
						text: 'Crear peticiones',
						formBind: true,
						handler : function(button){
							var parentWindow = parentForm.up('window');
							var waitFileWindow = Ext.MessageBox.wait('Procesando fichero Excel');
							
							generateRequestFromExcel(parentForm).then(
									//RESOLVE
									function(correctMsg){
										waitFileWindow.close();
										
										var title = "INFO";
										var windInfo = createMsgWindowOnWindow(title, correctMsg,  parentForm.id, front.globalVariables.INFO, parentWindow.id);
										
									},
									//REJECT
									function(errorMsg){
										waitFileWindow.close();
										
										var title = "ERROR";
										var windInfo = createMsgWindowOnWindow(title, errorMsg,  parentForm.id, front.globalVariables.ERROR, parentWindow.id);
										
									}
							);
						}
					}
					],

		});
		parentForm.callParent(arguments);
	},
});

/**
 * ventana contenedor
 */
Ext.define('prealta.window.excelGeneration', {
	title: 'formulario de generacion de preAltas a partir de plantilla',
	extend: 'Ext.window.Window',
	resizable: false,
	draggable: false,
	monitorResize : true,
	closeAction: 'destroy',
	alwaysOnTop : true,
	layout: 'fit',
	items:[
		{
			xtype: 'prealta.form.excelGeneration'
		}
		]
});