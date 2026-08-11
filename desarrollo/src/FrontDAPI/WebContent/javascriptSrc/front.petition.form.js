//Panel: DATOS DE LA PETICION.
Ext.define('front.peticionesForm', {
    extend: 'Ext.form.Panel',
    initComponent: function() {
        var form = this;
        var me = this.attributes.fpId;
        var formView = this.attributes.formMode;
        Ext.apply(form, {
            fieldDefaults: {
                labelAlign: 'top'
            },
            autoScroll: true,
            region: 'center',
            bodyPadding: '10%',
            items: [
                {
                            xtype: 'customFieldset',
                            id: me + '_datosPeticion',
                            anchor: '100%',
                            title: front.multilanguage.frontDAPI.petitionForm.titleForm[front.language],
                            bodyPadding: '10%',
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
					                    	
	        			        	         //Campo de texto NIV
	        			        	         {
	        			        	        	 xtype: 'textfield',
	        			        	        	 itemId: 'front.field.NIV',
	        			        	        	 fieldLabel: 'N.I.V.',
	        			        	        	 labelAlign: 'top',
	        			        	        	 labelClsExtra: 'label_bold_style',
	        			        	        	 colspan: 6,
	        			        	        	 name: 'NIV',
	        			        	        	 hidden: false,
	        			        	        	 hidden: !ad.actionVariables.CDActivarNIV,
	        			        	        	 disabled: !ad.actionVariables.CDActivarNIV,
	        			        	        	 labelSeparator : "",
	        			        	        	 allowBlank: false,
	        			        	        	 maxLength: 10,
	        			  			    	   	 enforceMaxLength: true,
	        			        	        	 vtype: 'fieldNivValidator'
	        			        	         },  
					                    	
					                        Ext.create('front.ComboPrioritiesCD', {
					                            store: Ext.create('front.StorePrioritiesCD', {
					                                id: me + '_StorePriorities'
					                            }),
					                            id: me + '_idComboPriorities',
					                            name: 'PRIORITY_ID',
					                            labelSeparator: "",
						        	        	style: 'margin: 0px 10px 0px 0px',
					                            emptyText: 'Seleccione Prioridad..',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.petitionForm.priority[front.language]+'</b>',
					                            allowBlank: !ad.actionVariables.CDModificarPrioridadPet,
					                            colspan: 1,
					                            /*Por defecto el valor de la prioridad seria normal*/
					                            value: 1,
					                            /*Si el usuario es admin mostramos el combo de prioridad*/
					                            hidden: !ad.actionVariables.CDModificarPrioridadPet,
					                            disable: !ad.actionVariables.CDModificarPrioridadPet
					                        }),
					                        {
					                            xtype: 'textfield',
					                            id: me + '_idBeforeRequestIdText',
					                            name: 'BEFORE_REQUEST_ID',
					                            labelSeparator: "",
					                            anchor: '100%',
						        	        	style: 'margin: 0px 0px 0px 0px',
					                            emptyText: 'Introduzca el c\u00f3digo de una Petici\u00f3n Anterior Relacionada..',
					                            fieldLabel: '<b>'+front.multilanguage.frontDAPI.petitionForm.beforeRequestId[front.language]+'</b>',
					                            allowBlank: true,
					                            maxLength: 25,
					                            colspan: 1,
					                            enforceMaxLength: true,
					                            vtype: 'beforeRequestIdValidator'
					                        }
					                    ]
					                }, {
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
					                            id: me + '_DeliveryPointHIA',
					                            name: 'DELIVERY_POINT_HIA',
					                            labelSeparator: "",
					                            anchor: '100%',
					                            fieldLabel: '<b>'+front.multilanguage.frontDAPI.petitionForm.deliveryHIA[front.language]+'</b>',
					                            allowBlank: true,
					                            /*Se deshabilita el campo ya que no va a usarse con la configuracion actual del FTP.*/
					                            hidden: true
					                        },
					                        {
					                            xtype: 'textfield',
					                            id: me + '_DeliveryPointHIB',
					                            name: 'DELIVERY_POINT_HIB',
					                            labelSeparator: "",
					                            anchor: '100%',
					                            fieldLabel: '<b>'+front.multilanguage.frontDAPI.petitionForm.deliveryHIB[front.language]+'</b>',
					                            allowBlank: true,
					                            /*Se deshabilita el campo ya que no va a usarse con la configuracion actual FTP.*/
					                            hidden: true
					                        }
					
					                    ]
					
					                },
					                /*Formulario con menos campos para filtrado de peticiones del catalogo.*/
					                {
					                    xtype: 'form',
					                    /*hiddeComplexFormRequestFilteringes una propiedad definida en el fichero configuration.properties
					                     * que usaremos para mostrar el formulario con unos combos u otros en funcion del valor.
					                     * Si es false, ocultaremos el formulario simple y mostraremos el de filtrado complejo*/
					                    layout: {
					                        type: 'table',
					                        // The total column count must be specified here
					                        columns: 3,
							        		tdAttrs: { style: 'padding: 0 10px;' }
					                    },
					                    defaults: {
					                        // applied to each contained panel
					                        labelAlign: 'top',
					                        width: '100%'
					                    },
					                    items: [
					                        Ext.create('front.ComboCsps', {
					                            store: Ext.create('front.StoreCsps', {
					                                id: me + '_StoreCsps_simpleForm'
					                            }),
					                            id: me + '_idComboCSP_simpleForm',
					                            name: 'CSP_ID_SIMPLE_FORM',
					                            labelSeparator: "",
					                            emptyText: 'Seleccione Operadora...',
					                            fieldLabel: '<b>'+front.multilanguage.frontDAPI.petitionSimpleForm.csp[front.language]+'</b>',
					                            disabled: true,
					                            allowBlank: false,
					                            listeners: {
					                                select: function() {
					                                    onCspSelectNoServiceBlockFront(this, me);
					                                }
					                            }
					                        }),
					                        Ext.create('front.ComboServices', {
					                            store: Ext.create('front.StoreServices', {
					                                id: me + '_StoreServices_simpleForm'
					                            }),
					                            id: me + '_idComboServices_simpleForm',
					                            name: 'SERVICE_ID_SIMPLE_FORM',
					                            labelSeparator: "",
					                            emptyText: 'Seleccione Servicio...',
					                            fieldLabel: '<b>'+front.multilanguage.frontDAPI.petitionSimpleForm.service[front.language]+'</b>',
					                            allowBlank: false,
					                            disabled: true,
					                            listConfig: {
					                                emptyText: 'No existe ning&uacute;n servicio para los datos seleccionados'
					                            },
					                            listeners: {
					                                select: function() {
					                                	if (formView == front.globalVariables.formModeView){
					                                		onServiceSelectFormModeView(this, me);
					                                	} else {
						                                    onServiceSelectNoServiceBlockFront(this, me);
					                                	}
					                                }
					                            }
					                        }),
					                        Ext.create('front.ComboInputFieldTypesLocal', {
					                        	store: Ext.create('front.hiA.StoreInputFieldTypes', {
					                        		id: me + '_StoreInputFieldTypes_simpleForm'
					                        	}),
					                            id: me + '_idComboInputFieldTypes_simpleForm',
					                            name: 'IN_FIELD_TYPE_ID_SIMPLE_FORM',
					                            labelSeparator: "",
					                            emptyText: 'Seleccione Dato Aportado...',
					                            fieldLabel: '<b>'+front.multilanguage.frontDAPI.petitionSimpleForm.data[front.language]+'</b>',
					                            disabled: true,
					                            allowBlank: false,
					                            listeners: {
					                                select: function() {
					                                	if (formView == front.globalVariables.formModeView){
					                                		/**Funcion que esta en RdhiControlModule*/
					                                		onInputFieldTypeIdSelect(this, me);
					                                	} else {
					                                		/**Funcion que esta en FrontDAPI*/
					                                		onFilterCatalogueRequestNoServiceBlockFront(this, me);
					                                	}
					                                	
					                                }                                
					                            }
					                        })
					                    ]
					                },
					                /*Formulario para el CATALOGUE REQUEST solo visible en caso de que el formulario sea de "view" o de "edit"*/
					                {
					                    xtype: 'form',
					                    /*hiddeComplexFormRequestFilteringes una propiedad definida en el fichero configuration.properties
					                     * que usaremos para mostrar el formulario con unos combos u otros en funcion del valor.
					                     * Si es false, ocultaremos el formulario simple y mostraremos el de filtrado complejo*/
					                    layout: {
					                        type: 'table',
					                        // The total column count must be specified here
					                        columns: 1,
							        		tdAttrs: { style: 'padding: 0 10px;' }
					                    },
					                    defaults: {
					                        // applied to each contained panel
					                        labelAlign: 'top',
					                        width: '100%'
					                    },
					                    items: [
												Ext.create('front.ComboCatalogueRequests', {
													 store: Ext.create('front.StoreCatalogueRequests', {
														 id: me +'_StoreCatalogueRequests'
													 }),
													 id: me +'_idComboCatalogueRequests',
													 name: 'CR_ID',
													 labelSeparator : "",
													 emptyText:'Seleccione Petici\u00f3n...',
													 fieldLabel: '<b>Petici&oacute;n del cat&aacute;logo</b>',
													 allowBlank: true,
													 hidden: true,
													 disabled: false,
													 anchor: '97.5%',
													 listConfig:{
														 emptyText: 'No existe ninguna petici&oacute;n para los datos seleccionados'
													 },
													 listeners:{
														 select : function(){
															 onCatalogueRequestSelect(this,me);
														 }
													 }
												})
					                      ]
					                }
					          ]
                }
            ]
        });
        form.callParent(arguments);
    }
});