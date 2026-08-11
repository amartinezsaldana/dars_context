
/***Grid de peticiones pendientes a crear en el formulario.**/
Ext.define('lec.grid.requestForm',{
	extend: 'fc.grid.abstract',
	alias: ['widget.lec.grid.requestForm'],
	title: 'Peticiones a crear',
	autoload: false,
	reserveScrollbar: true,
	//Configuraciones de la vista
	 height: 250,
     minHeigth: 200,
     width: '100%',
     viewConfig: {
    	 reserveScrollbar: true,
         enableTextSelection: true,
         markDirty: false,
         minHeight: 180,
         scrollable: 'y',
         height: 200,
     },
	//configuraciones del tipo de modelo de seleccion del grid
	selModel: {
		selType: 'checkboxmodel'
	},
	//columnas del grid
	columns: [
		{
			xtype: 'gridcolumn',
			flex: 1,
			minWidth: 100,
			dataIndex: 'LC009_CATALOG_SHOW',
			text: 'Peticion del catalogo'
		},
//		{
//			xtype: 'gridcolumn',
//			flex: 1,
//			minWidth: 100,
//			dataIndex: 'DATO_APORTADO',
//			text: 'Dato aportado'
//		},
		{
			xtype: 'datecolumn',
			flex: 1,
			minWidth: 100,
			//dataIndex: 'START_DATE',
			dataIndex: 'LC003_START_DATE',
			text: 'Fecha de inicio',
			format: 'd/m/Y H:i:s',
				// format: 'd/m/Y H:i:s',
            renderer: Ext.util.Format.dateRenderer('d/m/Y H:i:s'),
		},
		{
			xtype: 'datecolumn',
			flex: 1,
			minWidth: 100,
			//dataIndex: 'END_DATE',
			dataIndex: 'LC003_END_DATE',
			text: 'Fecha de fin',
			format: 'd/m/Y H:i:s',
			//format: 'd/m/Y  H:i:s',
            renderer: Ext.util.Format.dateRenderer('d/m/Y H:i:s'),
		},
		],
		//Botonera del grid
		dockedItems: [
			{
				xtype: 'toolbar',
				dock: 'left',
				width: 50,
				items: [
					{
						xtype: 'button',
						iconCls: 'x-fa fa-plus',
						text: '',
							hidden: true,
							tooltip : 'Añadir adjunto a la peticion seleccionada'
					},
					{
						xtype: 'button',
						iconCls: 'x-fa fa-trash',
						text: '',
							tooltip: 'Eliminar peticion',
								handler: function(button){
									//Recuperamos los registros seleccionados
									 var selectedRec = button.up('grid').getSelectionModel().getSelection();
									 //Eliminamos todos los records seleccionados del store del grid
									 Ext.each(selectedRec, function (deleteRecord) {
										 button.up('grid').getStore().remove(deleteRecord);
									 });
								}
					}
					]
			}
			],
			listeners:{
				select: function(selectionModel, selectedRecord) {
					var selectedRec = selectionModel.getSelection();
					if(selectedRec.length > 0){
						const grid = selectionModel.view.ownerGrid;
						const form = grid.up('form');
						form.enableCreationButton(form);
					}
				},
				selectionchange: function(selectionModel) {
					var selectedRec = selectionModel.getSelection();
					if(selectedRec.length > 0){
						const grid = selectionModel.view.ownerGrid;
						const form = grid.up('form');
						form.enableCreationButton(form);
					}
				}
			}
});


/**
 * 
 */
Ext.define('lec.grid.catalog',{
	extend: 'fc.grid.abstract',
	alias: ['widget.lec.grid.catalog'],
	requires:[
		'lec.grid.requestsColumnConfig'
	],
	autoLoad: false,
	border: false,
	minHeight: 100,
	height: 250, 
	anchor: '100%',
	scrollable : 'y',
	reserveScrollbar: true,                            
	store: Ext.create('lec.store.catalog',{}),
	selModel: {
		selType: 'checkboxmodel'
	},
	  height: 250,
      minHeigth: 200,
      width: '100%',
      //title: 'prueba de grid de ejemplo',
      viewConfig: {
    	  reserveScrollbar: true,
          enableTextSelection: true,
          markDirty: false,
          minHeight: 180,
          scrollable: 'y',
          height: 200,
      },
	columns: [
		{
			xtype: 'gridcolumn',
			draggable: false,
			sortable: false,
			menuDisabled: true,
			width: '100%',
			dataIndex: 'LC009_CATALOG_VALUE',
			text: 'Peticiones del catalogo'
		}
		],
		dockedItems: [
			{
				xtype: 'toolbar',
				dock: 'bottom',
				weight: -1,
				layout: {
					type: 'hbox',
					align: 'stretch',
					pack: 'end'
				},
				items: [
					{
						xtype: 'button',											
						text: 'Añadir',
						itemId: 'lec.grid.button.add',
						disabled: true,
						handler: function(button){
							var parentForm = button.up('form');
							const createReqGrid = parentForm.down('component[itemId="lec.form.grid.request.list"]');
							const cspSelector = parentForm.down('component[itemId="ofi.itemSelector.csp"]');
							//Esta funcion devuelve el valor "submitValue" de cada campo del formulario, que es distinto en el caso de las fechas al getvalue del campo
							const formRecord = parentForm.getValues();
							
							/**********************************************************************/
							var catalogSelections = button.up('grid').getSelectionModel().getSelection();
							
							//Por cada peticion del catalogo seleccionada iteramos para insertar un registro en el grid
							Ext.each(catalogSelections, function (selectedRecord) {
								//Mapeamos los valores del formulario en un objeto datamodel
								var record = Ext.create('lec.model.requestList');
								let auxRecord = Ext.create('fc.model.mapping', parentForm.getValues());								
								record.mapRecord(auxRecord);
								
								//Ext date parse  - formatea una cadena en fecha
								var parsedStartDate = Ext.Date.parse(formRecord.START_DATE+" "+formRecord.START_HOUR, 'd/m/Y H:i:s');
								var parsedEndDate = Ext.Date.parse(formRecord.END_DATE+" "+formRecord.END_HOUR, 'd/m/Y H:i:s');
								record.set('LC003_START_DATE',parsedStartDate);
								record.set('LC003_END_DATE', parsedEndDate);
								record.set('LC009_ID', selectedRecord.data.LC009_ID);
								record.set('LC009_CATALOG_SHOW', selectedRecord.data.LC009_CATALOG_SHOW);
								
								record.set('LC003_CREATE_USER_CODE', fc.globalVariables.connectedUser);
								record.set('LC003_AD_H_NODE_ID', lec.globalVariables.adHierarchyNodeId);
								record.set('AD_H_NODE_CODE', lec.globalVariables.adHierarchyNodeCode);
								//Si el registro con los valores no existe, lo añadimos al grid
								var ArrayExcluded = ['id','SELECTOR_CSP_LIST','SEARCH_CSP_DESC', 'SEARCH_CSP_TYPE'];
								if(!createReqGrid.getStore().hasDuplicateRecord(createReqGrid.getStore() ,record, ArrayExcluded)){
									//Añadimos el registro al store
									createReqGrid.getStore().add(record);
								}
							});
							/*************************************************************************/
						}
					}
					]
			}
			]
			,
			listeners:{
				select: function(selectionModel, selectedRecord) {
					const grid = selectionModel.view.ownerGrid;
					const form = grid.up('form');
					var formIsInvalid =  form.hasInvalidField();
					const addButton = form.down('component[itemId="lec.grid.button.add"]');
					addButton.setDisabled(formIsInvalid);
				},
				selectionchange: function(selectionModel) {
					const grid = selectionModel.view.ownerGrid;
					const form = grid.up('form');
					var formIsInvalid =  form.hasInvalidField();
					const addButton = form.down('component[itemId="lec.grid.button.add"]');
					addButton.setDisabled(formIsInvalid);
				}
			}			
});


/**
 * Grid principal de peticiones
 */
Ext.define('lec.grid.requests', {
	extend: 'fc.grid.abstract',
	alias: ['widget.lec.grid.requests'],
	initComponent: function() {
		var grid = this;
		Ext.apply(grid, {	
			requires: ['lec.grid.requestsColumnConfig'],
			columns: Ext.create('lec.grid.requestsColumnConfig').getColumns(),
			bbar: Ext.create('Ext.PagingToolbar', {
				itemId: this.itemId+'.paginToolbar',
				store: this.store,
				displayInfo: true
			}),
			viewConfig: {
				markDirty: false,
				minHeight: 200,
				height: 200,
				scrollable: true,
				reserveScrollbar: true,
		        enableTextSelection: true,
			},
			plugins: Ext.create('Ext.grid.filters.Filters',{
				menuFilterText : 'Filtros',
			}),
			selModel: {
				selType: 'checkboxmodel',
				allowDeselect: true,
				mode: 'SINGLE',
				showHeaderCheckbox: true,
			},
			tools: [
		        {
		        	type:'refresh',
		        	tooltip: 'Actualizar',
		        	handler: function () {
		        		grid.store.load();
		        	}
		        },
		        {
		        	type: 'clearFilter',
		        	tooltip: 'Limpiar filtros',
		        	iconCls: 'fa fa-filter',
		        	handler: function() {
		        		grid.filters.clearFilters();
		        	}
		        }
		        ],
		});
		
		grid.callParent(arguments);
	},
});


