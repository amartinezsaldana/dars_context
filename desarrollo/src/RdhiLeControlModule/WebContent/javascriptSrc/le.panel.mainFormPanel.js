/**
 * Definicion del formulario de PreAlta
 */


Ext.define('leMainFormPanel', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			title: '<b>Generaci&oacute;n Evidencia Legal</b>',
			anchor:'100% 100%',
			fieldDefaults: {
				labelAlign: 'top'
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: 10,
			items: [
			        // Datos de la Busqueda
			        {
			        	xtype: 'customFieldset',
			        	id: me.id+'_datosBusqueda_le',
			        	title: 'Busqueda de peticiones',
			        	items: [ 
			        	        {
			        	        	xtype: 'form',
			        	        	layout: {
			        	        		type: 'table',
			        	        		// The total column count must be specified here
			        	        		columns: 2,
			        	        		tdAttrs: { style: 'padding: 0 10px;' }
			        	        	},
			        	        	defaults: {
			        	        		// applied to each contained panel
			        	        		labelAlign: 'top',
			        	        		width: '100%'
			        	        	},
			        	        	items: [	
			        	        	        {
			        	        	        	xtype: 'textfield',
			        	        	        	fieldLabel: '<b>C&oacute;digo de mandamiento</b>',
			        	        	        	name: 'filter_warrant_cod',	
			        	        	        	labelSeparator : "",
			        	        	        	id: me.id+'_filter_warrant_cod',
			        	        	        	allowBlank: true,
			        	        	        	//width: '50%',
			        	        	        	maxLength: 255
			        	        	        },
			        	        	        {
			        	        	        	xtype: 'textfield',
			        	        	        	fieldLabel: '<b>N&uacute;mero de procedimiento</b>',
			        	        	        	name: 'filter_procedure_number',	
			        	        	        	labelSeparator : "",
			        	        	        	id: me.id+'_filter_procedure_number',
			        	        	        	allowBlank: true,
			        	        	        	//width: '50%',
			        	        	        	maxLength: 255
			        	        	        },
			        	        	        {
			        	        	        	xtype: 'textfield',
			        	        	        	fieldLabel: '<b>Diligencia previa</b>',
			        	        	        	name: 'filter_dil_prev',	
			        	        	        	labelSeparator : "",
			        	        	        	id: me.id+'_filter_dil_prev',
			        	        	        	allowBlank: true,
			        	        	        	//width: '50%',
			        	        	        	maxLength: 255
			        	        	        },
			        	        	        {
			        	        	        	xtype: 'textfield',
			        	        	        	fieldLabel: '<b>DR_ID</b>',
			        	        	        	name: 'filter_req_num',	
			        	        	        	labelSeparator : "",
			        	        	        	id: me.id+'_filter_req_num',
			        	        	        	allowBlank: true,
			        	        	        	//width: '50%',
			        	        	        	maxLength: 255
			        	        	        },
			        	        	        // Tenemos 4 items,
			        	        	        // 1. FechaInicial	2.HoraInicial	3.FechaFinal	4.HoraFinal
			        	        	        {
			        	        	        	xtype: 'datefield',	//1.FechaInicial
			        	        	        	id: me.id+'_fromDate',
			        	        	        	name: 'START_DATE',
			        	        	        	labelSeparator : "",
			        	        	        	fieldLabel: '<b>Fecha Inicial Creaci&oacute;n petici&oacute;n</b>',
			        	        	        	vtype: 'daterange',
			        	        	        	submitformat: 'U000',
			        	        	        	endDateField: me.id+'_toDate',
			        	        	        	startDay: 1,
			        	        	        	emptyText:'Seleccione Fecha Inicial...',
			        	        	        	dateRangeMin: '', //necesario para el validador de fechas
//			        	        	        	width: '50%',
			        	        	        	allowBlank: false

			        	        	        },
			        	        	        {
			        	        	        	xtype: 'datefield',		//3. FechaFinal
			        	        	        	id: me.id+'_toDate',
			        	        	        	name: 'END_DATE',
			        	        	        	labelSeparator : "",
			        	        	        	fieldLabel: '<b>Fecha Final Creaci&oacute;n petici&oacute;n</b>',
			        	        	        	vtype: 'daterange',
			        	        	        	submitformat: 'U000',
			        	        	        	startDateField: me.id+'_fromDate',
			        	        	        	emptyText:'Seleccione Fecha Final...',
			        	        	        	startDay: 1,
			        	        	        	dateRangeMax: '', //necesario para el validador de fechas
//			        	        	        	width: '50%',
			        	        	        	allowBlank: false
			        	        	        }]
			        	        	,bbar:{
			        	        		
			        	        		items:[
			        	        		       {xtype: 'tbfill'},
			        	        		       {
			        	        		    	   id: me.id+'filterButtonId',
			        	        		    	   xtype:'button',
			        	        		    	   text: 'Buscar peticiones',
			        	        		    	   handler: function() 
			        	        		    	   {	
			        	        		    		   if (this.up('form').isValid() == true) {
			        	        		    			   onButtonFiltrarClicked(this, me.id);	 
			        	        		    		   }

			        	        		    	   }
			        	        		       }
			        	        		       ]
			        	        	}
			        	        }     	     
			        	        ]
			        },

			        // Catalogo de Peticiones HIA buscadas
			        {
			        	xtype: 'customFieldset',
			        	id: me.id+'_HIAfieldset',
			        	disabled: true,
			        	title: 'Solicitudes de Conservaci&oacute;n de Datos',
			        	items: [ 
			        	        {
			        	        	xtype: 'form',
			        	        	defaults: {
			        	        		// applied to each contained panel
			        	        		labelAlign: 'top',
			        	        		width: '100%'
			        	        	},
			        	        	items: [
			        	        	        Ext.create('Ext.grid.Panel', {
			        	        	        	id: me.id+'_HIAgrid',
			        	        	        	store: le.StoreMultiRequestGrid,
			        	        	        	selModel: Ext.create('Ext.selection.CheckboxModel', {
			        	        	        		singleSelect: false,
			        	        	        		sortable: false,
			        	        	        		checkOnly: true,
			        	        	        		listeners: {
			        	        	        			selectionchange: function(sm, selections) {
			        	        	        				var thisGrid = sm.view.ownerGrid;
			        	        	        				//Habilitamos los botones solo si hay seleccionada una peticion
			        	        	        				var buttonsToolbar = thisGrid.getComponent(me.id+'_addButtonToolbar'); 
			        	        	        				if (selections.length != 0 && buttonsToolbar != null){   										   
			        	        	        					buttonsToolbar.getComponent(me.id+'addButtonId').setDisabled(false);		   								          
			        	        	        				} else {
			        	        	        					buttonsToolbar.getComponent(me.id+'addButtonId').setDisabled(true);
			        	        	        				}
			        	        	        			}
			        	        	        		}

			        	        	        	}),
			        	        	        	columns: [
			        	        	        	          { 
			        	        	        	        	  text: 'Fecha de creaci&oacute;n', 
			        	        	        	        	  dataIndex: 'CREATION_DATE',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 2,
			        	        	        	        	  xtype: 'datecolumn',
			        	        	        	        	  format: 'd/m/Y H:i:s'

			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'DR_ID', 
			        	        	        	        	  dataIndex: 'REQUEST_NUMBER',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 4
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'Diligencia previa', 
			        	        	        	        	  dataIndex: 'DILIG_PREV_NAME',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 4
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'C&oacute;digo de mandamiento', 
			        	        	        	        	  dataIndex: 'WARRANT_ID_XML',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 3
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: '&#8470; de procedimiento', 
			        	        	        	        	  dataIndex: 'PROCEDURE_NUMBER',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 2
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'Operadora', 
			        	        	        	        	  dataIndex: 'CSP_SHOW',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  hidden:true,
			        	        	        	        	  flex: 2
			        	        	        	          }
			        	        	        	          ],
			        	        	        	          height: 270,
			        	        	        	          buttons: {
			        	        	        	        	  xtype: 'toolbar',
			        	        	        	        	  id: me.id+'_addButtonToolbar',
			        	        	        	        	  weight: -1,
			        	        	        	        	  items: [ 
			        	        	        	        	          Ext.create('front.button', {
			        	        	        	        	        	  id: me.id+'addButtonId',
			        	        	        	        	        	  text: 'A&ntilde;adir a Evidencia Legal',
			        	        	        	        	        	  disabled: true,
			        	        	        	        	        	  handler: function() {	
			        	        	        	        	        		  onButtonAnadirClicked(this, me.id);	 
			        	        	        	        	        	  }
			        	        	        	        	          })
			        	        	        	        	          ]
			        	        	        	          }
			        	        	        })
			        	        	        ]
			        	        }
			        	        ]
			        }
			        ,

			        // Catalogo de peticiones aNadidas a la LE
			        {
			        	xtype: 'customFieldset',
			        	id: me.id+'_peticionLE_fielset',
			        	title: 'Solicitudes de Evidencia Legal',
			        	items: [ 
			        	        {
			        	        	xtype: 'form',
			        	        	defaults: {
			        	        		// applied to each contained panel
			        	        		labelAlign: 'top',
			        	        		width: '99%'
			        	        	},
			        	        	items: [
			        	        	        Ext.create('Ext.grid.Panel', {
			        	        	        	id : me.id+'_peticionLE_grid',
			        	        	        	store: le.StorePreAltaRequestGrid,
			        	        	        	columns: [
			        	        	        	          {
			        	        	        	        	  xtype:'actioncolumn',
			        	        	        	        	  flex: 0.5,
			        	        	        	        	  items: [{
			        	        	        	        		  icon: 'images/drop-no.png',  // Use a URL in the icon config
			        	        	        	        		  tooltip: 'Eliminar',
			        	        	        	        		  handler: function(grid, rowIndex, colIndex) {
			        	        	        	        			  grid.getStore().removeAt(rowIndex);
			        	        	        	        			  //Si eliminamos la ultima Solicitud de LE desactivamos el boton de Generar Evidencia Legal.
			        	        	        	        			  if(grid.getStore().getCount() == 0){
			        	        	        	        					Ext.getCmp(me.id + 'saveLEButtonId').setDisabled(true);
			        	        	        	        			  }
			        	        	        	        		  }
			        	        	        	        	  }]
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'Id solicitud', 
			        	        	        	        	  dataIndex: 'SENT_REQUEST_PK_ID',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  hidden:true,
			        	        	        	        	  flex: 1
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'Fecha de creaci&oacute;n', 
			        	        	        	        	  dataIndex: 'CREATION_DATE',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 2,
			        	        	        	        	  xtype: 'datecolumn',
			        	        	        	        	  format: 'd/m/Y H:i:s'

			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'DR_ID', 
			        	        	        	        	  dataIndex: 'REQUEST_NUMBER',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 4
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'Diligencia previa', 
			        	        	        	        	  dataIndex: 'DILIG_PREV_NAME',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 4
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'C&oacute;digo de mandamiento', 
			        	        	        	        	  dataIndex: 'WARRANT_ID_XML',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 3
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: '&#8470; de procedimiento', 
			        	        	        	        	  dataIndex: 'PROCEDURE_NUMBER',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  flex: 2
			        	        	        	          },
			        	        	        	          { 
			        	        	        	        	  text: 'Operadora', 
			        	        	        	        	  dataIndex: 'CSP_SHOW',
			        	        	        	        	  sortable: true,
			        	        	        	        	  align: 'center',
			        	        	        	        	  hidden:true,
			        	        	        	        	  flex: 2
			        	        	        	          }

			        	        	        	          ],
			        	        	        	          height: 200
			        	        	        })
			        	        	        ]
			        	        }
			        	        ]
			        }
			        ],  	      
			        buttons: {
			        	xtype: 'toolbar',
			        	id: me.id+'_buttonToolbar',
			        	weight: -1,
			        	items: [ 
			        	        sendButton = Ext.create('front.button', {
			        	        	id: me.id+'saveLEButtonId',
			        	        	text: 'Generar Evidencia Legal',
			        	        	disabled: true,
			        	        	handler: function() 
			        	        	{	

			        	        		onButtonGuardarClicked(this, me.id);	 


			        	        	}
			        	        })
			        	        ]
			        },
			        listeners: {
			        	afterRender: function (){

			        	}
			        }

		});
		me.callParent(arguments);
	}
});


