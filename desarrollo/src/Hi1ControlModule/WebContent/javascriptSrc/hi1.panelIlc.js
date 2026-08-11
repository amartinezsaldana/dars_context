//Panel con los 3 elementos
Ext.define('ilcPanel', {
	extend: 'Ext.form.Panel',
	initComponent: function() {
		var me = this;
		Ext.apply(me, {
			title: front.multilanguage.hi1ControlModule.form.title1[front.language],
            anchor: '100% 100%',
			fieldDefaults: {
                labelAlign: 'top'
            },
            autoScroll: true,
            region: 'center',
			items: [
        	        //Panel con los 2 primeros elementos. Formulario del Mandamiento y formulario de HI1
					{
	                    xtype: 'form',
	                    id: me.attributes.fpId + '_formWithoutFile',
	                    items: [
	                            {
									xtype: 'fieldcontainer',
									id: me.attributes.fpId + '_warrantPanelbox',
									layout: 'table',
									width: '100%',
									items: [
												Ext.create('front.warrantFormPanel',{
													id: me.attributes.fpId+'_warrantFormPanel', 
			                                		itemId: 'container_attr_panel',
			                                		attributes: {
			                                			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
														* se usara para comprobaciones en el combo de sistema de monitorizacion en DGP*/
			                                			formMode: front.globalVariables.formModeCreation,
			                                			fpId: me.attributes.fpId,
			                                			module: front.auditVariables.ILC_MODULE
			                                		}
												})								          			
											]
						          },
						          {
	                                xtype: 'fieldcontainer',
	                                id: me.attributes.fpId + '_hi1PetitionFormPanelbox',
	                                layout: 'table',
	                                width: '100%',
	                                items: [
						            	        //Formulario de HI1
						            	        Ext.create('front.hi1PanelForm',{
													id: me.attributes.fpId+'_hi1MainFormPanel',
													listeners: {
											     		beforerender: function(){
											     			//Inicializamos el formulario con modo creacion
											     			Ext.getCmp(me.attributes.fpId + '_hi1MainFormPanel').attributes.formMode = front.globalVariables.formModeCreation;
											     			Ext.getCmp(me.attributes.fpId + '_hi1MainFormPanel' + '_idComboCSP').setHidden(true);
											     			Ext.getCmp(me.attributes.fpId + '_hi1MainFormPanel' + '_hi1PanelFormCodGrupo').setValue(front.globalVariables.codGrupo);
											     		}
											     	}
						            	        })
						            	  ]
						          }
		            	  ],
		            	buttons: {
				    			 xtype: 'toolbar',
				    			 weight: -1,
				    			 items: [
										Ext.create('front.button', {
											id: me.attributes.fpId+'anadirButtonId',
											text:  front.multilanguage.hi1ControlModule.form.buttonAnadir[front.language],
											disabled: false,
											handler : function() {
												if(Ext.getCmp(me.attributes.fpId + '_hi1MainFormPanel').isValid() == true){
													onButtonAnadirClickedHi1Requests(this, me.attributes.fpId);
												} else {
													var title = 'INFO';
							    					var msgInfo=  'Hay algun campo vac&iacute;o o inv&aacute;lido.';
							    					var windInfo = createWindowInfo(title, msgInfo , me.attributes.fpId, 'info');
							    					windInfo.show();
												}
											}
										})
				    			 ]
							}
					},
        	        //Panel con el grid de peticiones a enviar
        	        Ext.create('Ext.panel.Panel',{	            	        	
    	            	items: [
	            	        Ext.create('front.hi1RequestsGrid',{
	            	        	id: me.attributes.fpId + '_gridHi1Requests',
	            	        	title: front.multilanguage.hi1ControlModule.hi1Requestsgrid.titleGrid[front.language],
	            	        	region: 'center',
	            	            height: hi1.globalVariables.windowsHeight/3,
	            	            selModel: Ext.create('Ext.selection.CheckboxModel', {		
	            		    		mode:'SIMPLE',
	            		    		ignoreRightMouseSelection: true,
	            			        sortable: false,
	            			        checkOnly: false,
	            			        listeners: {
	            			        	selectionchange: function(sm, selections) {
	            			        		var cantidad = this.getStore().getCount();
	            			            	var thisGrid = sm.view.ownerGrid;
	            			            	var buttonsToolbar = thisGrid.getComponent('hi1RequestsPanelToolbar');
	            			            	var sendButton = Ext.getCmp(me.attributes.fpId + 'sendButtonId');
	            			            	if (selections.length != 0){	
            			            			buttonsToolbar.getComponent('deleteHi1Requests').setDisabled(false);
            			            			buttonsToolbar.getComponent('addAdditionalInfo').setDisabled(false);
            			            			if (selections.length == cantidad){
            			            				sendButton.setDisabled(false);
            			            			} else {
            			            				sendButton.setDisabled(true);
            			            			}
            			            			
	            			            	} else {
            			            			buttonsToolbar.getComponent('deleteHi1Requests').setDisabled(true);
            			            			buttonsToolbar.getComponent('addAdditionalInfo').setDisabled(true);
            			            			sendButton.setDisabled(true);
	            			            	}			            			            
	            			        	}
	            			        }
	            				}),
//	            				tools:[
//            			            {
//            			                type:'clearFilter',
//            			                tooltip: front.multilanguage.hi1ControlModule.hi1Requestsgrid.filters[front.language],
//            			                handler: function () { 
//            			             	   Ext.getCmp(me.attributes.fpId + '_gridHi1Requests').filters.clearFilters();		            			             	   
//            			                }
//            			            }
//	            			    ],
	            	            dockedItems: [
	            	                          
	            			                  {
	            			                 	itemId : 'hi1RequestsPanelToolbar', 
	            			             	    xtype: 'toolbar',
	            			             	    dock: 'left',
	            			             	    padding: '10 0 0 0',
	            			             	    items: [ 
													//Boton de eliminar peticiones
													Ext.create('front.button',{
															itemId: 'deleteHi1Requests', 
															iconCls: 'deleteHiaPetition', 
															scale: 'large', 
															disabled: true, 
															tooltip: front.multilanguage.hi1ControlModule.hi1Requestsgrid.buttonDelete[front.language],
															handler : function(){
																var selections = Ext.getCmp(me.attributes.fpId + '_gridHi1Requests').getSelectionModel().getSelection();
																var panelPrincipalId = me.attributes.fpId;
																onButtonDelete(me.attributes.fpId, selections, panelPrincipalId);
														    }
													}),    
	            									//Botones de a�adir Informacion Adicional
	            									Ext.create('front.button',{
	            											itemId: 'addAdditionalInfo', 
	            											iconCls:'addAdditionalInfo', 
	            											scale: 'large', 
	            											disabled: true, 
	            											tooltip: front.multilanguage.hi1ControlModule.hi1Requestsgrid.addInfoButton[front.language],
	            											handler : function(){
	            												var panelPrincipal = Ext.getCmp(me.attributes.fpId);
	            												var panelPrincipalId = me.attributes.fpId;
	            												var selections = Ext.getCmp(me.attributes.fpId + '_gridHi1Requests').getSelectionModel().getSelection();
	            												//Formulario de Informacion Adicional
	            												var informacionAdicionalWindow = Ext.create('Ext.window.Window',{
            									         		    title: front.multilanguage.hi1ControlModule.hi1Requestsgrid.addInfoTitle[front.language],
            									         		    id: me.attributes.fpId + '_additionalInfoWindow',
            									         		    renderTo: panelPrincipalId,
            									         		    width: '70%',
            									         		    height: '30%',
            									         		    closeAction:'destroy',
            									         		    resizable: false,
            									         		    maximizable: false,
            									         		    draggable:false,
            									         		    monitorResize:true,
            									         		    closable: true,
            									         		    layout: 'border',
            									         		    items: [
            									         		         //Llamamos al formulario de informacion Adicional que tenemos en el FrontDAPI		            									         		        
            									         		         getAdditionalInfoForm(me.attributes.fpId, selections, me.attributes.fpId+'_additionalInfoWindow', panelPrincipalId),
            									         		     ],
            									         		    listeners: {
            									         		    	beforeclose: function(panel ,eOpts){
            									         		    		panelPrincipal.unmask();
            				      	        	        				},
            				      	        	        				beforerender:function(panel,eOpts){
            				      	        	        					panelPrincipal.mask();	      	        	        					
            				      	        	        				} 
            									         		    }
	            												});
	            												informacionAdicionalWindow.show();
	            												
	            										    }
	            									})
	            			                      ]
	            			                  }
	            			            ]
	            	        })
	            	   ]
        	        })
        	   ],
         	buttons: {
    			 xtype: 'toolbar',
    			 weight: -1,
    			 items: [
    			         
    					/* Boton del formulario */
    					validButton = Ext.create('front.button', {
    						 id: me.attributes.fpId + '_validateButon',
    						 text: 'Validar Datos',
    						 disabled: false,
    						 handler : function()
    						 {
    							 if(!Ext.getCmp(me.attributes.fpId + '_warrantFile').isValid()){
    								 Ext.getCmp(me.attributes.fpId + '_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento  </b><img src=images/error.png>');
    							 }
    							 if(Ext.getCmp(me.attributes.fpId + '_warrantFormPanel').isValid() && Ext.getCmp(me.attributes.fpId+'_hi1MainFormPanel').isValid()){			        			        			 
    								 var title = 'INFO';
    								 var msgInfo=  'El formulario es v&aacute;lido.';
    								 var windInfo = createWindowInfo(title, msgInfo , me.attributes.fpId, front.globalVariables.INFO);
    								 windInfo.show();
    							 }
    						 }
    					}), 
    					Ext.create('front.button', {
    						id: me.attributes.fpId + 'sendButtonId',
    						text: front.multilanguage.hi1ControlModule.hi1Requestsgrid.sendButton[front.language],
    						//formBind: true,
    						disabled: true,
    						handler : function(){
    							var warrantFormId = me.attributes.fpId + '_warrantFormPanel';
    							if(front.globalVariables.isAPI==='true'){
    								var warrantFormPanel = Ext.getCmp(warrantFormId);
    								var hi1RequestsGrid = Ext.getCmp(me.attributes.fpId + '_gridHi1Requests');
    								//console.log('llamamos a crear mandamiento');
    								processCreationForm(warrantFormPanel,  me.attributes.fpId, hi1RequestsGrid);
    							}else{
    								onSendHi1Requests(me.attributes.fpId, warrantFormId);
    							}
    																			
    						}
    					})
    					
    			 ]
         	}
			
		});
		me.callParent(arguments);
	}
});				