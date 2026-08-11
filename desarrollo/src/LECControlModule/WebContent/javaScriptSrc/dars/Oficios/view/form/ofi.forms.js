/****************************FORMS DEFINITION********************************/

Ext.define('ofi.form.oficioInfo', {
	  extend: 'Ext.form.Panel',
	  alias: ['widget.ofi.form.oficioInfo'],
	  region: 'north',
	  height: '33%',
	  overflowY: 'auto',
	  resizable: true,
	  resizeHandles:'s',
	  defaults: {
		  labelAlign: 'top',
		  width: '100%',
		  margin: '5 5 5 5'
	  },
	  layout: {
		  type: 'vbox',
		  align: 'stretch'
	  },
	  items: [
		  {
			xtype: 'ofi.fieldset.data',
			itemId: 'ofi.fieldset.ofiData',
			listeners: {
  	        beforerender: function(fieldset, eOpts){
  	        	fieldset.items.each(function(f){
  	        	    f.setReadOnly(true);
  	        	    f.setDisabled(false);
  	        	});
  	          }
			}
		  },
		  {
			xtype: 'ofi.fieldset.simpleCspFs',
			itemId: 'ofi.fieldset.simpleCspFs', 
		  }
	  ]
});

/****************************FORMS END********************************/

/****************************FIELDSETS DEFINITION********************************/
Ext.define( 'ofi.fieldset.data',{
	extend: 'Ext.form.FieldSet',
	alias: ['widget.ofi.fieldset.data'],
	baseCls: 'x-fieldset, fieldset_bold_style, fcfieldset',
	title: 'Datos del oficio',
	layout: {
		type: 'table',
		columns: 2,
		tdAttrs: {
			style: 'padding: 0 10px; margin: 5 0 5 0'
		}
	},
	items: [
		{
			xtype: 'fc.combo.diligTypes',
			itemId: 'ofi.combo.diligencia.type',
			colspan: 2,
			width: '100%',
			allowBlank: false,
			name: 'LC001_LC024_ID',
			readOnly: true,
			editable: false,
			value: 2,
			listeners:{
				afterrender: function(combo){
					//TODO revidar implementacion de la carga del combo con valores por defecto.
					//El combo de diligencia siempre tendra el valor por defecto 2 en lecrim al menos en oficios
					combo.setValue(2);
					if(!combo.store.isLoaded()){
						combo.store.load({
							callback: function(){
								combo.setValue(2);
							}
						});
					}
				}
			}
		},
		{
			xtype: 'fc.combo.provinces',
			itemId: 'ofi.combo.provinces',
			store: Ext.create('fc.store.provinces',{}),			
			colspan: 1,
			width: '100%',
			allowBlank: false,
			name: 'PROVINCE_CODE',
			//Añadimos listeners
			listeners:{
				select: function ( combo, record ){
					let townCombo = combo.up('fieldset').down('component[itemId="ofi.combo.towns"]');
					let courtCombo = combo.up('fieldset').down('component[itemId="ofi.combo.courts"]');
					
					//Inicializamos los combos dependientes
					townCombo.cleanReset();
					courtCombo.cleanReset();
					courtCombo.setDisableConfig(true);
					
					townCombo.store.getProxy().extraParams.province_code = combo.getValue();
					townCombo.store.getProxy().extraParams.has_court = true;
					//Cargamos el combo dependiente
					townCombo.store.load({
				        	callback: function(){
				        		//Habilitaremos el combo cuando esten los datos cargados
				        		townCombo.setDisableConfig(false);
				        	}
				    });
					
				}
			}
		},
		{
			xtype: 'fc.combo.town',
			itemId: 'ofi.combo.towns',	
			store: Ext.create('fc.store.towns'),
			colspan: 1,
			width: '100%',
			disabled: true,
			allowBlank: false,
			name: 'TOWN_ID',
			//Añadimos listeners
			listeners:{
				select: function ( combo, record ){
					let courtCombo = combo.up('fieldset').down('component[itemId="ofi.combo.courts"]');
					//Inicializamos el combo dependiente
					courtCombo.cleanReset();
					courtCombo.store.getProxy().extraParams.town_id = combo.getValue();
					courtCombo.store.load({
				        	callback: function(){
				        		courtCombo.setDisableConfig(false);
				        	}
				    });
					
				}
			}
			
		},
		{
			xtype: 'fc.combo.court',
			itemId: 'ofi.combo.courts',
			store: Ext.create('fc.store.court'),
			colspan: 2,
			width: '100%',
			disabled: true,
			allowBlank: false,
			name: 'LC002_COURT_ID'
		},
		{
			xtype: 'fc.combo.procTypes',
			itemId: 'ofi.combo.procTypes',
			colspan: 1,
			width: '100%',
			allowBlank: false,
			name: 'LC002_PROC_TYPE_PK_ID'
		},
		{
			xtype: 'textfield',
			itemId: 'ofi.field.procedure.number',	
			colspan: 1,
			width: '100%',
			fieldLabel: 'Número de procedimiento:',
			labelAlign: 'top',
			labelClsExtra: 'label_bold_style',
			//blankText: 'Escriba el numero de procedimiento',
			emptyText: 'Escriba el numero de procedimiento',
			enforceMaxLength: true,
        	allowOnlyWhitespace: false,
        	allowBlank: false,
        	name: 'LC002_PROC_NUMBER',
        	vtype: 'procedureNumberValidator'
		},
		{
			xtype: 'textfield',
			itemId: 'ofi.field.unidad',
			//colspan: config ? 1 : 2,
			colspan: 1,
			width: '100%',
			fieldLabel: 'Unidad:',
			labelAlign: 'top',
			labelClsExtra: 'label_bold_style',
        	allowBlank: true,
        	hidden: true,
        	readOnly: true,
        	editable: false,
        	disabled: true,
        	name: 'UNIDAD'
		},
		{
			xtype: 'textfield',
			itemId: 'ofi.field.especialidad',
			//colspan: config ? 1 : 2,
			colspan: 1,
			width: '100%',
			fieldLabel: 'Especialidad:',
			labelAlign: 'top',
			labelClsExtra: 'label_bold_style',
        	allowBlank: true,
        	hidden: true,
        	readOnly: true,
        	editable: false,
        	disabled: true,
        	name: 'ESPECIALIDAD'
		},
		{
			xtype: 'fc.combo.adGroups',
			itemId: 'ofi.field.adGroup',
			colspan: 1,
			width: '100%',
			pageSize: 10,
			//store: Ext.create('fc.store.adGroups',{}),
			allowBlank: false,
			name: 'AD_H_NODE',
			/*Funcion para gestionar los campos de unidad especialidad en funcion de la configuracion y el valor del combo de grupos*/
			configureRelatedFields: function(combo){
				if(lec.globalVariables.organizacion === 'GC'){
					var fieldUnidad = combo.up('fieldset').down('component[itemId="ofi.field.unidad"]');
					var fieldEsp = combo.up('fieldset').down('component[itemId="ofi.field.especialidad"]');
		
					//Procesamos la cadena del codigo de grupo para rellenar los campos relacionados.
					if(combo.getValue()){
						var aux = combo.getValue().split(",");
						var unidad = aux[1].split("=")[1];
						var especialidad = aux[2].split("=")[1];
						fieldUnidad.setValue(unidad);
						fieldEsp.setValue(especialidad);
						fieldUnidad.setHidden(false);
						fieldEsp.setHidden(false);
						fieldUnidad.setDisabled(false);
						fieldEsp.setDisabled(false);
						combo.up('form').updateLayout();
					}
				}
			},
			listeners:{
				afterrender: function(combo){
					//combo.store.getProxy().extraParams.codGrupo = '';
					combo.getStore().load({
						codGrupo: lec.globalVariables.adHierarchyNodeCode,
        				callback : function(records, options, success) {
        					combo.setValue(lec.globalVariables.adHierarchyNodeCode);
        					//combo.setSelection(lec.globalVariables.adHierarchyNodeCode);
        					combo.configureRelatedFields(combo);
        				}
        			});
				},
				select: function(combo, record){
					//Configuramos los campos de unidad especiales
					combo.configureRelatedFields(combo);
				},
//				change: function(combo){
//					//Configuramos los campos de unidad especiales
//					combo.configureRelatedFields(combo);
//				}
			}
		},
		{
			xtype: 'fc.combo.leas',
			itemId: 'ofi.combo.leas',
			colspan: 1,
			width: '100%',
			store: Ext.create('fc.store.leas',{}),
			allowBlank: false,
			name: 'LC002_LEA_ID'
		},
		{
			xtype: 'datefield',
			colspan: 2,
			width: '100%',
			fieldLabel: 'Fecha del oficio',
			labelAlign: 'top',
			labelClsExtra: 'label_bold_style',
			emptyText: 'Seleccione la fecha del oficio',
			format: 'd/m/Y',
			renderer: Ext.util.Format.dateRenderer('d/m/Y'),
			allowBlank: false,
			name: 'LC002_DOCUMENT_DATE_STR'	
		}
		]
});



/**
 * Fieldset para la multiseleccion del csp
 * */
Ext.define( 'fc.fieldset.cspSelector',{
	extend: 'Ext.form.FieldSet',
	alias: ['widget.ofi.fieldset.cspSelector'],
	baseCls: 'x-fieldset, fieldset_bold_style, fcfieldset',
	title: 'Selección de CSP',
	layout: 'vbox',
	items :[
		{
			xtype: 'fieldcontainer',
			width:'100%',					
			flex: 1,
			layout: {
				type: 'table',
				columns: 2,
				tdAttrs: {
					style: 'padding: 0 10px; margin: 5 0 5 0'
				}
			},
			items:[
				{
					xtype: 'textfield',
					itemId: 'ofi.selector.field.filter',
					colspan:1,
					width: '100%',
					fieldLabel: 'Filtrado Nombre Operadora',
					labelAlign: 'top',
					labelClsExtra: 'label_bold_style',
		        	name: 'SEARCH_CSP_DESC',
		        	listeners: {
		        		change: function(field){
		        			this.loadCspSelector(field, field.getValue());
		        		}
		        	},
		        	//Funcion para cargar el listado de CSP aplicando el filtro correspondiente al valor seleccionado en el combo.
					loadCspSelector(field, value){
						const cspSelector = field.up('form').down('component[itemId="ofi.itemSelector.csp"]');
						//Cargamos el itemSelector aplicando el filtro por defecto
						cspSelector.refreshFromStore();
						//cspSelector.refreshSelectStore();
						cspSelector.updateLayout();
					}	
				},
				{
					xtype: 'fc.combo.cspType',
					itemId: 'ofi.selector.combo.cspType',
					colspan:1,
					width: '100%',
					fieldLabel: 'Tipo de operadora',
					labelAlign: 'top',
					labelClsExtra: 'label_bold_style',
					name: 'SEARCH_CSP_TYPE',
					value: 2,
					listeners:{
						afterrender: function(combo){
							this.loadCspSelector(combo, combo.getValue());
						},
						select: function(combo){
							this.loadCspSelector(combo, combo.getValue());
						}
					},
					//Funcion para cargar el listado de CSP aplicando el filtro correspondiente al valor seleccionado en el combo.
					loadCspSelector(combo, value){
						const cspSelector = combo.up('form').down('component[itemId="ofi.itemSelector.csp"]');
						//Cargamos el itemSelector aplicando los filtros de los campos asociados
						cspSelector.refreshFromStore();
						//No refrescaremos el selector de csps ya seleccionados.
						//cspSelector.refreshSelectStore();
						cspSelector.updateLayout();
					}					
				},
				]
		},
		{
			xtype: 'fieldcontainer',
			width:'100%',					
			flex: 1,
			padding: '0 10 0 10',
			layout: {
				type: 'fit'
			},
			items:[
				{
					xtype:'itemselectorfield',
					itemId: 'ofi.itemSelector.csp',
					height: 250,
					width:'100%',
					flex:1,
					fieldLabel: 'Selección de Operadora',
					labelAlign: 'top',
					scrollable : true,
					labelClsExtra: 'label_bold_style',
					emptyText: 'Seleccione operadoras',
					store: Ext.create('fc.store.csp',{}),
					fromTitle: 'Disponibles',
					toTitle: 'Seleccionadas',
					valueField: 'CSP_ID',
					displayField: 'CSP_DESC',
					reserveScrollbar : true,
					allowBlank: false,
					name: 'SELECTOR_CSP_LIST',
					buttons: [
						'add',
						'remove'
						],
						buttonsText: {
							add: "Añadir seleccionados",
							remove: "Eliminar seleccionados",
						},
						listeners:{
							afterrender: function(){
								this.reset();
							}
						},
						getFilterConfig: function(){
							/** TODO CREAR UNA TABLA DE TIPOS DE CSPS PARA QUITAR EL IF **/
							const combo = this.up('form').down('component[itemId="ofi.selector.combo.cspType"]');
							var comboFilterConf ={};
							if(combo.getValue() < 2){
								comboFilterConf = {
										property: 'CO004_STANDARD',
										operator: '=',
										value: combo.getValue(),
										type: 'NUMERIC'
								};
							}
							const filterField = this.up('form').down('component[itemId="ofi.selector.field.filter"]');
							const textFilterConfig = {
									property: 'CSP_DESC',
									operator: 'LIKE',
									value: filterField.getValue(),
									type: 'STRING'
							};
							let filters = [comboFilterConf, textFilterConfig];
							return filters;
						},
				 		//Metodo apra recargar el store del campo de valores disponibles
						refreshFromStore: function() {
							//TODO buscar la forma de mantaner los registros seleccionados en lugar de resetear todos los valores
							var auxStore = this.getStore();
							auxStore.removeAll();
							auxStore.clearFilter();
							auxStore.getProxy().extraParams.module_id = 9;
							//auxStore.filter(filters);
							auxStore.filter(this.getFilterConfig());
							auxStore.load();
							
				 			var fromStore = this.fromField.store;
				 			fromStore.removeAll();
				 			fromStore.add(auxStore.getRange());
				 			// setValue waits for the from Store to be loaded
				 			fromStore.fireEvent('load', fromStore);
				 		},
				 		//Metodo para recargar el store del campo de valores seleccionados
//				 		refreshSelectStore: function(){
//				 			//TODO buscar la forma de mantaner los registros seleccionados en lugar de resetear todos los valores
//				 			var selectStore = this.toField.store;
//				 			selectStore.removeAll();
//				 		}
//				buttons: [
//				'top',
//				'up',
//				'add',
//				'remove',
//				'down',
//				'bottom'
//				],
//				buttonsText:
//				{
//				top: "Ir arriba",
//				up: "Mover Arriba",
//				add: "Añadir seleccionados",
//				remove: "Eliminar seleccionados",
//				down: "Mover Abajo",
//				bottom: "Ir abajo"
//				}
				}
				]
		}
		]
});



Ext.define('ofi.fieldset.simpleCspFs', {
	 extend: 'Ext.form.FieldSet',
	 alias: ['widget.ofi.fieldset.simpleCspFs'],
	 baseCls: 'x-fieldset, fieldset_bold_style, fcfieldset',
	 title: 'Operadora del Oficio',
	 layout: {
		 type: 'table',
		 columns: 1
	 },
	 items : [
  		 {
			xtype: 'fc.combo.simpleCsp',
  	        itemId: 'ofi.combo.csp',
  	        name: 'CSP_ID',
  	        width: '100%',
  	        colspan: 1,
  	        readOnly: true,														        	        	        
  		 }
	 ]
});

/****************************FIELDSETS END********************************/

