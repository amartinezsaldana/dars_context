function getDataRetentionColumnModel(){
	
}

function getDataInterventionColumnModel(){
	
}


function getRequestTabPanelContainer(){
	Ext.create('front.custom.tabPanel', {
		items:[
		       
		       ]
	});

}

function getGridCopyWarrant(warrantPkId, warrantPanel){
	var storeVar =  Ext.create('warrant.copy.grid', {});
    var grid = Ext.create('Ext.grid.Panel', {
    	autoScroll: true,
    	itemId: 'gridCopyWarrant',
    	padding: '0 10 0 10',
    	plugins: Ext.create('Ext.grid.filters.Filters',{
			itemId: 'gridHi1Filter',
			menuFilterText : 'Filtros'}),
	    title: 'Mandamientos',
	    cls: 'front.grid.gridCopyWarrant',
	    store: storeVar,
	    sm: {singleSelect:true},
	    selModel: { 
			allowDeselect: false,
			mode: 'SINGLE',
			showHeaderCheckbox: true,
	        listeners: {
	            selectionchange: function(sm, selections) {
	            	if(selections.length>0){
	            		attId = grid.getSelection()[0].data.WARRANT_ATTACHMENT_ID;
	            		loadPDFFile(grid.up().up().down('component[itemId/="PDF.panel"]'), attId);
	            	}else{
	            		//deshabilitamos el botón para copiar las peticiones si no hay ningun mandamiento y PDF
	            		resetPDFPanel(grid.up().up().down('component[itemId/="PDF.panel"]'));
						buttonOff = grid.up('component[itemId/="warrantWindow"]').down('component[itemId/="copy.warrant.buttonCopy"]');
		        		buttonOff.disable();
	            	}
	            }
	        }
	    },
	    columns: [
			{
				  	  xtype:'actioncolumn',
				  	  flex: 0.5,
				  	  itemId: 'buttonRemove',
				  	  align: 'center',
				  	  cls: 'front.grid.gridCopyWarrant.column.btn.eliminar',
				  	  menuDisabled: true,
				  	  items: [{
				  		  icon: 'images/delete-ico.png',
				  		  tooltip: 'Eliminar',
				  		  handler: function(grid, rowIndex, colIndex) {
				  			var record = grid.getStore().getAt(rowIndex);
							grid.getStore().remove(record);
							if(grid.getStore().data.length<=0){
								buttonOff = grid.up('component[itemId/="warrantWindow"]').down('component[itemId/="copy.warrant.buttonCopy"]');
				        		buttonOff.disable();
							}
				  		  }
				  	  }]
				    },
	              {
						text: "JUZGADO",
						dataIndex: 'Juzge',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '10%',
						cls: 'front.grid.gridCopyWarrant.column.juzgado',
						filter:  {
//							type: 'string',
							type: 'frontFilterString'
					    }
					},
					{
						text: "CODIGO DE GRUPO",
						dataIndex: 'Group',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '20%',
						cls: 'front.grid.gridCopyWarrant.column.grupo',
						filter:  {
//							type: 'string',
							type: 'frontFilterString'
					    }
					},
					{
						text: "OPERADORA",
						dataIndex: 'CSP',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '15%',
						cls: 'front.grid.gridCopyWarrant.column.operadora',
						filter:  {
//							type: 'string',
							type: 'frontFilterString'
					    }
					},
					{
						text: "FECHA",
						dataIndex: 'WarrantDate',
						xtype: 'datecolumn',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '10%',
						format: 'd/m/Y',
						cls: 'front.grid.gridCopyWarrant.column.fecha',
						filter: {
			 	        	type: 'date',
			 	        	fields: {lt: {text: 'Antes del'}, gt: {text: 'Despu\u00E9s del'}, eq: {text: 'D\u00eda'}}
			 	        }
					},
					{
						text: "NUMERO DE PROCEDIMIENTO",
						dataIndex: 'ProcedureNumber',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '24%',
						cls: 'front.grid.gridCopyWarrant.column.numero_de_procedimiento',
						filter:  {
//							type: 'string',
							type: 'frontFilterString'
					    }
					},
					{
						text: "TIPO",
						dataIndex: 'ProcedureType',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '10%',
						cls: 'front.grid.gridCopyWarrant.column.tipo',
						filter:  {
//							type: 'string',
							type: 'frontFilterString'
					    }
					},
					{
						text: "TIPO DE PETICI&OacuteN",
						dataIndex: 'PetitionType',
						sortable: true,
						align: 'center',
						hidden: false,
						width: '17%',
						cls: 'front.grid.gridCopyWarrant.column.tipo_de_peticion',
						filter: {
			 				dbTable: 'HI1_REQUEST_GRID_VIEW',
			 				type: 'list',
					     	options: [['ILC','ILC'], ['CD','CD']]
			 	        },
					}
	    ],
	    tools:[
	            {
	                type:'clearFilter',
	                tooltip: 'Limpiar filtros',
	                cls: 'front.grid.gridCopyWarrant.btn.clearFilter',
	                handler: function () { 
	             	   grid.filters.clearFilters();
	                }
	            }
	        ],
	        listeners:{
	        	beforeRender: function(){
					  agregarUnidadEspecialidad(grid,'Group');
				}
	        },  
	    height: 300,
    });
    return grid;
}
