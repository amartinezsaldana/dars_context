Ext.define('front.drPetitionsGrid.gridPeticionesCdEnviar', {
	extend: 'Ext.Panel',
	initComponent: function() {
		var me = this;
		Ext.apply(me, {
			items: [
			        Ext.create('front.panel.gridPetitionPanel.GridDrReqs', {
			        	store: Ext.create('front.StoreCatalogueRequestsMultiRequestGrid', {}),
			        	id : me.attributes.fpId + '_peticionCdCatalogue_grid',
			        	attributes:{
			        		fpId: me.attributes.fpId
			        	},
			        	dockedItems: [{
			        		itemId: 'front.drPetitionsGrid.gridPeticionesCdEnviar' + front.globalVariables.formOrGrid,
			        		xtype: 'toolbar',
			        		dock: 'left',
			        		padding: '10 0 0 0',
			        		items: [

			        		        //Botón de RECHAZO de peticiones
			        		        Ext.create('front.button', {
			        		        	itemId: 'rdhiGridRejectedButton' + front.globalVariables.formOrGrid,
			        		        	tooltip: front.multilanguage.frontDAPI.drPetitionsGrid.eliminarPeticionesTooltip[front.language],
			        		        	iconCls: 'deleteHiaPetition',
			        		        	iconAlign: 'left',
			        		        	scale: 'large',
			        		        	disabled: true,
			        		        	listeners: {
			        		        		click: function() {
			        		        			//Conservacion de datos o Modulo de Mandamientos
			        		        			if(front.globalVariables.ModuleId == front.auditVariables.CD_MODULE || front.globalVariables.ModuleId == front.auditVariables.WARRANT_MODULE){
			        		        				borradoPeticionesConservacionDatos(me.attributes.fpId);
			        		        			}
			        		        			else if(front.globalVariables.ModuleId == front.auditVariables.PREALTA_MODULE){
			        		        				borradoPeticionesPreAlta(me.attributes.fpId);
			        		        			}
			        		        		}
			        		        	}
			        		        }),
			        		        // Botón que genera DATOS ADICIONALES  
			        		        Ext.create('front.button', {
			        		        	itemId: 'rdhiGridAdditionalInfo' + front.globalVariables.formOrGrid,
			        		        	tooltip: front.multilanguage.frontDAPI.drPetitionsGrid.addInfoButton[front.language],
			        		        	iconCls: 'additionalInfo',
			        		        	iconAlign: 'left',
			        		        	scale: 'large',
			        		        	disabled: true,
			        		        	listeners: {
			        		        		click: function() {
			        		        			//Conservacion de datos o Modulo de Mandamientos
			        		        			if(front.globalVariables.ModuleId == front.auditVariables.CD_MODULE || front.globalVariables.ModuleId == front.auditVariables.WARRANT_MODULE){
			        		        				ventanaInformacionAdicionalConservacionDatos(me.attributes.fpId,this);
			        		        			}
			        		        			else if(front.globalVariables.ModuleId == front.auditVariables.PREALTA_MODULE){
			        		        				ventanaInformacionAdicionalPrealta(me.attributes.fpId,this);
			        		        			}

			        		        		}
			        		        	}
			        		        })
			        		        ]
			        	}]
			        })
			        ]
		});
		me.callParent(arguments);
	}
});


function borradoPeticionesConservacionDatos(fpId){
	//Eliminamos del grid las peticioens de CD a Enviar.
	var grid =  Ext.getCmp(fpId+'_peticionCdCatalogue_grid');
	var selection = grid.getView().getSelectionModel().getSelection();
	//Eliminamos las peticiones del store
	grid.store.remove(selection);
	
	//Habilitamos el combo de Operadora tras haberlo deshabilitado al ir anadiendo peticiones.
	if(grid.store.data.length == 0){
			Ext.getCmp(fpId + '_idComboCSPWarrant').setDisabled(false);
	}
	deleteAdditionalAttach(selection, grid.store);
	
	var title = 'INFO';
	var msgError = 'Se han eliminado las peticiones seleccionadas correctamente.';
	var windError = createWindowInfo(title, msgError , fpId, front.globalVariables.INFO);
    windError.show();
    
}

function ventanaInformacionAdicionalPrealta(fpId, me){
	var panelPrincipal = Ext.getCmp('preAltasMainPanel' + front.globalVariables.formOrGrid);
	panelPrincipalId = 'preAltasMainPanel' + front.globalVariables.formOrGrid;
	selections = Ext.getCmp('gridPreAltaReqId' + front.globalVariables.formOrGrid).getSelectionModel().getSelection();
	var rechazadas = 0;
	var pendientes = 0;
	for (var i = 0; i < selections.length; i++) {
		var row = selections[i];
		if (row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestPendiente) {
			pendientes++;
		} else if (row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestRechazada) {
			rechazadas++;
		}
	}
	//Formulario de Informacion Adicional
	var informacionAdicionalWindow = Ext.create('Ext.window.Window', {
		title: 'Informaci&oacute;n Adicional de la Petici&oacute;n ',
		id: Ext.id() + me.id + '_additionalInfoWindow',
		renderTo: me.up('panel').up('panel').id,
		width: '80%',
		closeAction: 'destroy',
		resizable: false,
		maximizable: false,
		draggable: false,
		monitorResize: true,
		layout: 'fit',
		items: [
		        //Llamamos al formulario de informacion Adicional que tenemos en el FrontDAPI
		        getAdditionalInfoFormPreAlta(fpId, selections, this.id)
		        ],
		        listeners: {
		        	beforeclose: function(panel, eOpts) {
		        		panelPrincipal.unmask();
		        	},
		        	beforerender: function(panel, eOpts) {
		        		panelPrincipal.mask();
		        	}
		        }
	});
	//Formamos la lista de prealtaRequestId de las seleccionadas
	var info = 0;
	var keys = [];

	for (var i = 0; i < selections.length; i++) {
		var row = selections[i];
		var id = row.get('PREALTA_REQUEST_ID');
		keys.push(id);
	}
	//Llamamos al servlet para que compruebe si existe infoAdicional o no.
	//Todo lo que hagamos, lo hacemos en el callback
	Ext.Ajax.request({
		url: 'SearchAdditionalInfo',
		params: {
			array: keys
		},
		method: 'POST',
		success: function(result, request) {
			var json = doJSON(result.responseText);
			if (json.success) {
				info++;
			}
		},
		failure: function(result, request) {
			Ext.Ajax.request({
				url: 'WriteLog?error_info=error&mensaje=Error al verificar la Informacion Adicional',
				method: 'POST'
			});
		},
		callback: function(result, request) {
			if (info != 0) {
				if (rechazadas != 0) {
					//Si alguna de las peticiones tienen informacion Adicional
					var buttonFunction = function(button, event) {
						Ext.getCmp(me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow').close();
						informacionAdicionalWindow.show();
					};
					var title = "INFO";
					var msg = "&Uacute;nicamente se a&ntildeadira Informaci&oacute;n Adicional a aquellas peticiones que <b>NO</b> est&eacute;n en estado <b>Rechazada</b>. " +
					"Alguna de las peticiones tiene Informaci&oacute;n Adicional. Si acepta, se sobreescribir&aacute;. ";
					var messageWindow = Ext.create('front.customMessageWindow', {
						id: me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow',
						attributes: {
							title: title,
							value: msg,
							compId: panelPrincipalId,
							windType: front.globalVariables.INFO,
							buttFunc: buttonFunction,
							msgWindowId: me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow'
						}
					});
					messageWindow.show();
				} else {
					//Si alguna de las peticiones seleccionadas tiene Informacion Adicional
					var buttonFunction = function(button, event) {
						Ext.getCmp(me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow').close();
						informacionAdicionalWindow.show();
					};
					var title = "INFO";
					var msg = "Alguna de las peticiones contiene Informaci&oacute;n Adicional. Si acepta, se sobreescribir&aacute;.";
					var messageWindow = Ext.create('front.customMessageWindow', {
						id: me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow',
						attributes: {
							title: title,
							value: msg,
							compId: panelPrincipalId,
							windType: front.globalVariables.INFO,
							buttFunc: buttonFunction,
							msgWindowId: me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow'
						}
					});
					messageWindow.show();
				}
			} else {
				if (rechazadas != 0) {
					//Si ninguna de las peticiones tiene Informacion Adicional
					//Mostramos mensaje avisando de que la informacion adicional se añadira a aquellas peticiones que no esten RECHAZADAS.
					var buttonFunction = function(button, event) {
						Ext.getCmp(me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow').close();
						informacionAdicionalWindow.show();
					};
					var title = "INFO";
					var msg = "&Uacute;nicamente se a&ntildeadira Informaci&oacute;n Adicional a aquellas peticiones que <b>NO</b> est&eacute;n en estado <b>Rechazada</b>";
					var messageWindow = Ext.create('front.customMessageWindow', {
						id: me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow',
						attributes: {
							title: title,
							value: msg,
							compId: panelPrincipalId,
							windType: front.globalVariables.INFO,
							buttFunc: buttonFunction,
							msgWindowId: me.id + '_additionalInfoWindow' + '_' + front.globalVariables.INFO + '_msgWindow'
						}
					});
					messageWindow.show();
				} else {
					//Si las peticiones no tienen Informacion Adicional, mostramos el formulario
					informacionAdicionalWindow.show();
				}
			}
		}
	});
}


function ventanaInformacionAdicionalConservacionDatos(fpId,me){
	
	var panelPrincipal = Ext.getCmp(fpId + '_formWithoutFile').up();
	var selections = Ext.getCmp(fpId + '_peticionCdCatalogue_grid').getSelectionModel().getSelection();

	//Formulario de Informacion Adicional
	var informacionAdicionalWindow = Ext.create('Ext.window.Window', {
		title: 'Informaci&oacute;n Adicional de la Petici&oacute;n ',
		id: fpId + '_additionalInfoWindow',
		renderTo: me.up('panel').up('panel').up('panel').up('panel').id,
		width: '80%',
	    height: '33%',
	    closeAction:'destroy',
	    resizable: false,
	    maximizable: false,
	    draggable:false,
	    monitorResize:true,
	    layout: 'border',
		items: [
		        //Llamamos al formulario de informacion Adicional que tenemos en el FrontDAPI
		        getAdditionalInfoFormCd(fpId, selections)
		        ],
		        listeners: {
		        	beforeclose: function(panel, eOpts) {
		        		panelPrincipal.unmask();
		        	},
		        	beforerender: function(panel, eOpts) {
		        		panelPrincipal.mask();
		        	}
		        }
	});

	informacionAdicionalWindow.show();
}