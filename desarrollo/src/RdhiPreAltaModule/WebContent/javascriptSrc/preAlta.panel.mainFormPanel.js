/**
 * Definicion del formulario de PreAlta
 */


Ext.define('preAltaMainFormPanel', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var me = this;
		var moduleId = front.globalVariables.ModuleId;;
		Ext.apply(me, {
			title: 'Generaci&oacute;n Pre-Alta',
			anchor:'100% 100%',
			fieldDefaults: {
				labelAlign: 'top'
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: 10,
			attributes:{
				formToAddId:'',
				formDateId:'',
				gridId:''
			},
			//atributos utilizados para almacenar los ids de los formularios de input field que agregamos.
			items: [
			        // Datos de la Peticion
					{
						xtype: 'customFieldset',
						id: me.id+'_datosPeticion',
						title: 'Datos de la Petici&oacute;n',
						items: [ 
								{
									xtype: 'form',
									layout: {
										type: 'table',
										// The total column count must be specified here
										columns: 3
									},
									defaults: {
										// applied to each contained panel
										labelAlign: 'top',
										width: '95%'
									},
									items: [		
										{
	       			        	        	 xtype: 'textfield',
	    			        	        	 itemId: 'front.field.NIV',
	    			        	        	 fieldLabel: 'N.I.V.',
	    			        	        	 labelAlign: 'top',
	    			        	        	 labelClsExtra: 'label_bold_style',
	    			        	        	 colspan: 6,
	    			        	        	 name: 'NIV',
	    			        	        	 hidden: !ad.actionVariables.CDActivarNIV,
	    			        	        	 disabled: !ad.actionVariables.CDActivarNIV,
	    			        	        	 labelSeparator : "",
	    			        	        	 allowBlank: false,
	    			        	        	 maxLength: 10,
	    			  			    	   	 enforceMaxLength: true,
	    			        	        	 vtype: 'fieldNivValidator'
										},
										    Ext.create('rdhi.ComboCsps', {
										    	store: Ext.create('front.StoreCsps.Pagin', {
        			        	        		 	id: me.id+'_StoreCsps_prealta',
        			        	        		 	// Se añade este extraParam para el ticket 4844
		        	        	        			proxy: {			        	        	        				
		        	        	        				extraParams:{module_id: moduleId}	
		        	        	        			}
        			        	        		 }),
										    	 id: me.id+'_idComboCsps_prealta',
								   	        	 name: 'CSP_ID_Prealta',
								   	        	 labelSeparator : "",
								   	        	 emptyText:'Seleccione Operadora...',
								   	        	 fieldLabel: '<b>Operadora</b>',
								   	        	 anchor: '97.5%',
								   	        	 pageSize: 15,
								   	        	 allowBlank: false,
								   	        	 listeners: {
								   	        		 select: function(){
								   	        			 onCspSelect(this, me.id);
								   	        		 }
								   	        	 }
								   	         }),
								   	         
								   	         Ext.create('rdhi.ComboServices', {
									        	 id: me.id+'_idComboServices_prealta',
									        	 name: 'SERVICE_ID_PREALTA',
									        	 disabled: true,
									        	 labelSeparator : "",
									        	 emptyText:'Seleccione Servicio..',
									        	 fieldLabel: '<b>Servicio</b>',
									        	 allowBlank: false,
									        	 listConfig:{
									        		 emptyText: 'No existe ning&uacute;n servicio para los datos seleccionados'
									        	 },
									        	 listeners:{
									        		 select : function(){
									        			 onServiceSelect(this,me.id);
									        		}		
									        	 }
									         }),
									         
									         Ext.create('rdhi.ComboInputFieldTypes', {
									        	 id: me.id+'_idComboInputField_prealta',
									        	 name: 'INPUT_FIELD_ID_PREALTA',
									        	 labelSeparator : "",
									        	 disabled: true,
									        	 emptyText:'Seleccione dato..',
									        	 fieldLabel: '<b>Dato aportado</b>',
									        	 allowBlank: false,
									        	 listConfig:{
									        		 emptyText: 'No existe ning&uacute;n servicio para los datos seleccionados',
									        		 loadingText: "Cargando...",
	                                                 loadMask: false,
	                                                 autoScroll: true,
	                                                 autoHeight: true,
	                                                 maxHeight:750     
									        	 },
									        	 listeners:{
									        		 select : function(){
									        			 onInputFieldSelect(this, me.id);
								        		 	}
									        	 }
									         }),									         
									  ]}     	     
						]},
					
					// Catalogo de Peticiones HIA
					{
        	    	   	xtype: 'customFieldset',
   						id: me.id+'_HIAfieldset',
   						disabled: true,
   						title: 'Cat&aacute;logo de peticiones HIA',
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
	   					        	        	store: Ext.create('front.StoreCatalogueRequestsMultiRequestGrid',{}),
	   					        	        	enableColumnHide: false,
	   					        	        	deferRowRender: true,
	   					        	        	selModel: Ext.create('Ext.selection.CheckboxModel', {
	   					        	        		mode:'SIMPLE',
	   					        	        		ignoreRightMouseSelection: true,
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
	   					        	        	        	  text: 'Seleccione una petici&oacute;n del cat&aacute;logo', 
	   					        	        	        	  dataIndex: 'CATALOGUE_REQUEST_SHOW', 
	   					        	        	        	  width: '98%',
	   					        	        	        	  sortable: true,
	   					        	        	        	  align: 'left'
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
	   					        	        	        	        	  text: 'A&ntilde;adir a Pre-Alta',
	   					        	        	        	        	  width: 160,
	   					        	        	        	        	  disabled: true,
	   					        	        	        	        	  handler: function() {	
	   					        	        	        	        		  if (validarFormulario(me.id) == true) {
	   					        	        	        	        			  onButtonAnadirClicked(this, me.id);	 
	   					        	        	        	        		  } else {
	   					        	        	        	        			  Ext.Msg.show({
	   					        	        	        	        				  title:'Pre-Alta INFO',
	   					        	        	        	        				  message: 'No se han introducido todos los datos o hay alg&uacute;n dato inv&aacute;lido',
	   					        	        	        	        				  closable: true,
	   					        	        	        	        				  buttons: Ext.Msg.YES,
	   					        	        	        	        				  buttonText: {yes: 'Aceptar'},
	   					        	        	        	        				  icon: Ext.Msg.INFO,
	   					        	        	        	        			  });
	   					        	        	        	        		  }
	   					        	        	        	        	  }
	   					        	        	        	          })
	   					        	        	        	          ]
	   					        	        	          }
	   					        	        })
	   					        	        ]
	   					        	}
	   					     ]
	        	       },
	        	     
	        	      // Catalogo de peticiones de Prealta
	        	    {
        	    	   	xtype: 'customFieldset',
   						id: me.id+'_peticionPreAlta_fielset',
   						title: 'Solicitudes de Pre-Alta',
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
	   											id : me.id+'_peticionCdCatalogue_grid',
	   											viewConfig:{
	   												markDirty:false
	   											},
	   											//Plugin de filtrado
	   											//plugins: Ext.create('Ext.grid.filters.Filters',{
	   											//	pluginId: 'preAltaReq_Plugin_GridId',
	   											//	menuFilterText : 'Filtros'}),
	   											selModel: Ext.create('Ext.selection.CheckboxModel', {		
	   					        	        		mode:'SIMPLE',
	   					        	        		ignoreRightMouseSelection: true,
	   										        sortable: false,
	   										        checkOnly: true,
	   										        listeners: {
	   										        	selectionchange: function(sm, selections) {
	   										        		//var thisGrid = sm.view.ownerGrid;
	   										            	var buttonsToolbar = Ext.getCmp(me.id+'_buttonToolbar');
	   										            	
	   										            	//Habilitamos los botones solo si hay seleccionada una peticion
	   										            	if (selections.length != 0 && buttonsToolbar != null) {
	   										            		buttonsToolbar.getComponent(me.id+'sendButtonId').setDisabled(true);
	   										            		buttonsToolbar.getComponent(me.id+'deleteButtonId').setDisabled(false);	   										            	
	   										            	} else {
	   										            		buttonsToolbar.getComponent(me.id+'sendButtonId').setDisabled(false);
	   										            		buttonsToolbar.getComponent(me.id+'deleteButtonId').setDisabled(true);
	   										            	}
	   										        	}
	   										        }
	   											}),
	   											store: Ext.create('rdhi.StorePreAltaRequestGrid', {}),
//		   										plugins: {
//		   											ptype: 'cellediting',
//		   									        pluginId: 'celledit',
//		   									    },
	   										    columns: [
	  	   										    { 
	  	   										    	text: 'Operadora', 
	  	   										    	dataIndex: 'CSP_SHOW', 
	  	   										    	//width: '11%',
	  	   										    	flex: 1,
	  	   										    	align: 'center',
	  	   										    	sortable: true
	  	   										    	//,filter:  {
	  	   										    	//	type: 'string',
	  	   										    	//	fieldType: 'string',
	  	   										    	//	itemDefaults: {
	  	   										    	//		emptyText: ''
	  	   										    	//	}
	  	   										    	//}
	  	   										    	//dbTable
	  	   										    },
	   										        { 
	  	   										    	text: 'Consulta', 
	  	   										    	dataIndex: 'PREALTA_SHOW', 
	  	   										    	//width: '23%',
	  	   										    	flex: 1,
	  	   										    	align: 'center',
	  	   										    	sortable: true
	  	   										    	//,filter:  {
	  	   										    	//	type: 'string',
	  	   										    	//	fieldType: 'string',
	  	   										    	//	itemDefaults: {
	  	   										    	//		emptyText: ''
	  	   										    	//	}
	  	   										    	//}
	  	   										    	//dbTable
	  	   										    },
	   										        { 
	  	   										    	text: 'Dato Aportado', 
	  	   										    	dataIndex: 'DATO_APORTADO', 
	  	   										    	//width: '20%',
	  	   										    	flex: 1,
	  	   										    	align: 'center',
	  	   										    	sortable: true
	  	   										    	//dbTable
	  	   										    },
	   										        { 
	  	   										    	text: 'Fecha de inicio', 
	  	   										    	dataIndex: 'FECHA_INICIO',
	  	   										    	id: me.id+'_fromDate_column',
	  	   										    	//width: '11%',
	  	   										    	flex: 1,
	  	   										    	align: 'center',
	  	   										    	sortable: true
	   										        },
	   										        { 
	   										        	text: 'Hora de inicio', 
	   										        	dataIndex: 'HORA_INICIO', 
	   										        	id: me.id+'_fromHour_column',
	   										        	//width: '11%',
	   										        	flex: 1,
	   										        	align: 'center',
	  	   										    	sortable: true
	   										        },
	   										        { 
	   										        	text: 'Fecha final', 
	   										        	dataIndex: 'FECHA_FIN',
	   										        	id: me.id+'_toDate_column',
	   										        	//width: '11%',
	   										        	flex: 1,
	   										        	align: 'center',
	  	   										    	sortable: true
	   										        },
	   										        { 
	   										        	text: 'Hora final', 
	   										        	dataIndex: 'HORA_FIN', 
	   										        	id: me.id+'_toHour_column',
	   										        	//width: '11%',
	   										        	flex: 1,
	   										        	align: 'center',
	  	   										    	sortable: true
	   										        }
	   										    ],
//		   									    plugins: {
//		   									        ptype: 'cellediting',
//		   									        clicksToEdit: 1
//		   									    },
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
								 id: me.id+'sendButtonId',
								 text: 'Guardar Pre-Alta',
								 handler: function() 
								 {	
									 if (comprobarDatos(this, me.id) == true) {
										 onButtonGuardarClicked(this, me.id);	 
									 }
							    	
								 }
							}),
											
							deleteButton = Ext.create('front.button', {
								 id: me.id+'deleteButtonId',
								 text: 'Eliminar Solicitud',
								 disabled: true,
								 handler: function() 
								 {			
									 onButtonEliminarClicked(this, me.id);	 
								 }
							})
						]
	       }	        	         	 		
		});
		me.callParent(arguments);
	}
});
																															

