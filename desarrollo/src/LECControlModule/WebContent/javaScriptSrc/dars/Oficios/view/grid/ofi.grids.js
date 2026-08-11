/**
 * Grid principal de oficios
 */
Ext.define('ofi.grid.oficios', {
	extend: 'fc.grid.abstract',
	alias: ['widget.ofi.grid.oficios'],
	initComponent: function() {
		var grid = this;
		Ext.apply(grid, {	
			requires: ['ofi.grid.oficiosColumnConfig'],
			columns: Ext.create('ofi.grid.oficiosColumnConfig').getColumns(),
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
	 		    listeners : {
		 		      refresh : function (dataview) {
			 		      Ext.each(dataview.panel.columns, function (column) {
			 		       if (column.autoSizeColumn === true)
			 		        column.autoSize();
			 		      })
		 		      }
		 		}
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
		     listeners: {
		    	 rowdblclick: function(grid, record, trElement, rowIndex, evt){
		    		 var oficioId = record.get('LC002_ID');
		    		 
		    		 if(true/*Propiedad del AD para ver Oficios*/){
		    			 getOficioEditingUserName(oficioId).then(
		    					 //RESOLVE
		    					 function(editingUserName){
		    						 if(editingUserName != null){
                						 var title = 'ALERTA';
                						 var msgInfo=  'No se puede realizar esta acci&oacute;n. El Oicio est&aacute; siendo modificada por el usuario: ' + editingUserName.valor;
                						 var windInfo = createWindowInfo(title, msgInfo,  warrantWindowId, fc.globalVariables.WARNING);
                						 windInfo.show();
		    						 }else{
			    						 updateOficioEditingUserName(oficioId).then(
			    								 //RESOLVE
			    								 function(correctMsg){
			    									 callWritelogInfo(fc.modules.lecrim, correctMsg, false);
			    									 
			   									  Ext.create('Ext.window.Window',{
													  title: fc.multilanguage.oficios.confirmForm.titleWindow[fc.language]+": "+record.get('LC002_OFICIO_XML_ID'),
													  itemId: 'ofi.showOficioWindow',
													  closeAction:'destroy',
													  width: '98%',
													  height: '98%',
													  renderTo: grid.up('panel').id,
													  resizable: false,
													  maximizable: false,
													  draggable:false,
													  monitorResize:true,
													  layout: 'border',
//													  initcomponent: function(){
//														  var window = this;  
//														  this.callParent(arguments);
//													  },
													  items: [
														  	  /* Panel que va a contener el formulario del Oficio y el grid de peticiones */
													          {
													        	  xtype: 'panel',
													        	  region: 'center',
													        	  height: '100%',
													        	  overflowY: 'auto',
													        	  layout: 'border',
													        	  items: [
													        		  /* Formulario con la informacion del Oficio */
													        			{
												        				  xtype: 'ofi.form.oficioInfo',
												        				  itemId: 'ofi.form.oficioInfo',
												        				  constraintTo: window.id,
												        				    listeners: {
												        				    	  afterrender: function(form, eOpts){
												        				    		  form.getForm().load({
												        				  					url: 'LoadOficioInfo',
												        				  					method: 'POST',
												        				  					params: {
												        				  						oficio_id: oficioId
												        				  					},
												        				  					success: function(form, action){
												        				  						callWritelogInfo(fc.modules.lecrim, "Datos cargados con éxito para el Oficio " + oficioId, false);
												        				  					},
												        				  					failure: function(form, action){
												        				  						callWritelogError(fc.modules.lecrim, "Error en la llamada al servlet LoadOficioInfo", false);
												        				  					}
												        				  				});
												        				    	  }
												        				      }
													        			  },
													        		  /* Grid de peticiones del Oficio */
													        		  getRequestsPanel(oficioId)
													        	  ]
													          }, 						   
													          /* Visualizacion del PDF del Oficio */													          
													          Ext.create( 'ofi.panel.PDF',{
													        	  itemId: 'ofi.panel.PDF',										        	  
													        	  region: 'south',
													        	  constraintTo: id,
													        	  resizable: true,
													        	  resizeHandles:'n',
													        	  height: '33%',
													        	  attributes:{
													        		  oficio_id: oficioId
													        	  } 
													          })                               		                		            
													          ],       
													          listeners:{
													        	  beforeclose: function(window,eOpts){  		                        	         			    	
													        		  updateOficioEditingUserName(oficioId).then(
													        				  //RESOLVE
													        				  function(correctMsg){
													        					  callWritelogInfo(fc.modules.lecrim, correctMsg, false);
													        					  grid.unmask();
													        					  grid.getStore().load();
													        				  },
													        				  //REJECT
													        				  function(errorMsg){
													        					  callWritelogError(fc.modules.lecrim, errorMsg, false);
													        					  grid.unmask();
													        					  grid.getStore().load();
													        				  }
													        		  ); 
													        	  },
													        	  beforerender:function(window,eOpts){
													        		  grid.mask();
													        	  }
													          }
												  }).show();
			    								 },
			    								 //REJECT
			    								 function(errorMsg){
			    									 callWritelogError(fc.modules.lecrim, errorMsg, false);
			    								 }
			    						 ); 
		    						 }
		    					 },
		    					 //REJECT
		    					 function(errorMsg){
		    						 callWritelogError(fc.modules.lecrim, errorMsg, false);
		    					 }
		    			 );
		    		 }
		    	 }
		     }
		});
		
		grid.callParent(arguments);
	},
});
