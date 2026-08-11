/**
 * Configuracion de los grids de incidencias. El grid esta configurado como un grid generico al que se le a�ade la configuracion  
 */
Ext.define('sgi.panel.incGrid', {
	extend: 'Ext.grid.Panel',
	initComponent: function() {
		var incGrid = this;
		Ext.apply(incGrid, {
			tittle: 'Grid de incidencias',
			anchor: '100% 100%',
			collapsible: false,
			loadMask: true,
			autoScroll: true,
			autoLoad: true,
			layout: 'fit',
			reserveScrollbar: true,
			emptyText: 'No hay datos para mostrar',
			//Definimos el plugin de filtrado
			plugins: Ext.create('Ext.grid.filters.Filters',{
				pluginId: 'sgi.grid.pluginId',
				menuFilterText : 'Filtros',
				emptyText: ''
			}),            
			attributes:{
				renderParent: null
			},
			/*Utilizamos la propiedad enableTextSelection, para permitir a los
            usuarios seleccionar texto de las filas del grid*/
			viewConfig: {
				enableTextSelection: true,
				markDirty:false,
				hideMode : 'display'
			},
			/*selModel: Ext.create('Ext.selection.CheckboxModel', {
				allowDeselect: true,
				mode: 'SINGLE',
				showHeaderCheckbox: false,
				listeners: {
					selectionchange: function(sm, selections) {
					}
				}
			}),*/ 
			tools: [
			        {
			        	type:'refresh',
			        	tooltip: 'Actualizar',
			        	handler: function () {
			        		front.reloadGrid(incGrid);
			        	}
			        },
			        {
			        	type: 'clearFilter',
			        	//tooltip: front.multilanguage.frontDAPI.drPetitionsGrid.filters[front.language],
			        	tooltip: 'Limpiar filtros',
			        	handler: function() {
			        		incGrid.filters.clearFilters();
			        	}
			        }
			        ],
			listeners:{
				//Evento del doble click en el grid
		    	rowdblclick: function(grid, record, trElement, rowIndex, evt){
		    		if(this.getRenderParent()!= null){
		    			openIncDataWindow(grid, this.getRenderParent() ,record.data,'view');
		    		}
		    		else{
		    			openIncDataWindow(grid, grid.up('panel') ,record.data,'view');
		    		}
		    		//openIncDataWindow(grid, grid.up('panel') ,record.data,'view');
		    	}
			},
			setRenderParent: function(value){
				this.attributes.renderParent = value;
			},
			getRenderParent: function(){
				return this.attributes.renderParent;
			}
		});
		incGrid.callParent(arguments);
	}
});