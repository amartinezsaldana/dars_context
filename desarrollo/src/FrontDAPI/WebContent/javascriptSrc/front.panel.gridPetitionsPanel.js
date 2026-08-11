
Ext.define('front.panel.gridPetitionPanel.GridDrReqs', {
    extend: 'Ext.grid.Panel',
    initComponent: function() {
        var me = this;
        Ext.apply(me, {
            title: front.multilanguage.frontDAPI.drPetitionsGrid.titleForm[front.language],
            anchor: '100% 100%',
            height: '70%',
            collapsible: false,
            loadMask: true,
            autoScroll: true,
            //region: 'center',
            
            bodyPadding: 10,
            /*Utilizamos la propiedad enableTextSelection, para permitir a los
            usuarios seleccionar texto de las filas del grid*/
            viewConfig: {
                enableTextSelection: true,
				markDirty:false,
				hideMode : 'display'
                //emptyText: 'No hay datos para mostrar',
            },
           // emptyText: 'No hay datos para mostrar',
            selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
                allowDeselect: true,
                mode: 'SIMPLE',
                showHeaderCheckbox: true,
                listeners: {
                	
                    selectionchange: function(sm, selections) {
                        var cantidad = this.getStore().getCount();
                        var thisGrid = sm.view.ownerGrid;
                        var buttonsToolbar = thisGrid.getComponent('front.drPetitionsGrid.gridPeticionesCdEnviar' + front.globalVariables.formOrGrid);
                        var sendButtonParent = me.up('panel').up('panel').up('panel');
                        if (selections.length >= 1 && buttonsToolbar != null) {
                            buttonsToolbar.getComponent('rdhiGridRejectedButton' + front.globalVariables.formOrGrid).setDisabled(false);
                            buttonsToolbar.getComponent('rdhiGridAdditionalInfo' + front.globalVariables.formOrGrid).setDisabled(false);
                            if (selections.length == cantidad) {
                            	 //El formulario de Datos del Mandamiento Judicial debe ser correcto para poder generar el Mandamiento.
                            	 var formularioMandamientos = Ext.getCmp(sendButtonParent.id+'_warrantFormWithoutFile').getForm();
                            	 if(formularioMandamientos.isValid()){
	                                //Se ha seleccionado todas las peticiones, por lo que se puede enviar la solicitud.
	                                Ext.getCmp(sendButtonParent.id + '_sendButtonCd').setDisabled(false);
                            	 }
                            }else{
                                Ext.getCmp(sendButtonParent.id + '_sendButtonCd').setDisabled(true);
                            }
                        } else {
                            buttonsToolbar.getComponent('rdhiGridRejectedButton' + front.globalVariables.formOrGrid).setDisabled(true);
                            buttonsToolbar.getComponent('rdhiGridAdditionalInfo' + front.globalVariables.formOrGrid).setDisabled(true);
                            Ext.getCmp(sendButtonParent.id + '_sendButtonCd').setDisabled(true);
                        }
                    }
                }
            }),
            columns: [ 
		            {
		                text: front.multilanguage.frontDAPI.drPetitionsGrid.consulta[front.language],
		                dataIndex: 'PREALTA_SHOW',
		                width: 250,
		                align: 'center',
		                sortable: true,
//		                filter: {
//		    				type: 'string',
//		    				itemDefaults: {
//		    	                emptyText: ''
//		    	            }
//		    	        }
		            }, 
		            {
		                text: front.multilanguage.frontDAPI.drPetitionsGrid.data[front.language],
		                dataIndex: 'DATO_APORTADO',
		                //flex: 1,
		                width: 180,
		                align: 'center',
		                sortable: true,
//		                filter: {
//		    				type: 'string',
//		    				itemDefaults: {
//		    	                emptyText: ''
//		    	            }
//		    	        }
		            },
		            {
                	 	text: front.multilanguage.frontDAPI.drPetitionsGrid.csp[front.language],
		                dataIndex: 'CSP_SHOW',
		                //flex: 1,
		                width: 180,
		                align: 'center',
		                sortable: true,
//		                filter: {
//		    				type: 'string',
//		    				itemDefaults: {
//		    	                emptyText: ''
//		    	            }
//		    	        }
                 	}, 
		            {
		                text: front.multilanguage.frontDAPI.drPetitionsGrid.fechaInicio[front.language],
		                dataIndex: 'FECHA_INICIO',
		                id: me.id + '_fromDate_column',
		                width: 180,
		                align: 'center',
		                sortable: true,
		                format: 'd/m/Y',
//		    	        filter: {
//		    				type: 'string',
//		    				itemDefaults: {
//		    	                emptyText: ''
//		    	            }
//		    	        }
		            }, {
		                text: front.multilanguage.frontDAPI.drPetitionsGrid.horaInicio[front.language],
		                dataIndex: 'HORA_INICIO',
		                id: me.id + '_fromHour_column',
		                width: 120,
			        	format: 'H:i:s',
		                align: 'center',
		                sortable: true,
//		                filter: {
//		    				type: 'string',
//		    				itemDefaults: {
//		    	                emptyText: ''
//		    	            }
//		    	        }
		            }, {
		                text: front.multilanguage.frontDAPI.drPetitionsGrid.fechaFinal[front.language],
		                dataIndex: 'FECHA_FIN',
		                id: me.id + '_toDate_column',
		                width: 180,
		                align: 'center',
		                sortable: true,
		                format: 'd/m/Y',
//		    	        filter: {
//		    				type: 'string',
//		    				itemDefaults: {
//		    	                emptyText: ''
//		    	            }
//		    	        }
		            }, {
		                text: front.multilanguage.frontDAPI.drPetitionsGrid.horaFinal[front.language],
		                dataIndex: 'HORA_FIN',
		                id: me.id + '_toHour_column',
		                width: 120,
		                align: 'center',
		                sortable: true,
		                format: 'H:i:s',
			        	vtype: 'timerange_final',
//		    	        filter: {
//		    				type: 'string',
//		    				itemDefaults: {
//		    	                emptyText: ''
//		    	            }
//		    	        }
		            }
            ]/*,
            
            
            tools: [{
                type: 'clearFilter',
                tooltip: front.multilanguage.frontDAPI.drPetitionsGrid.filters[front.language],
                handler: function() {
                    var grid = this.up('grid');
                    grid.filters.clearFilters();
                }
            }]*/
        });
       
        me.callParent(arguments);
    }
});