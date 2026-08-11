/**
 * Funcion que nos muestra los diferentes grids de HIA como de HI1.
 */
function getRequestsPanel(windowId, warrantPkId, panelId, gridItemId){

	requestsPanel = Ext.create('Ext.tab.Panel', {
		xtype: 'basic-tabs',
		region: 'center',
		layout: 'fit',
		items: [	         
			Ext.create('warrant.panelHIARequests',{
				title: front.multilanguage.warrantModule.confirmForm.titleDR[front.language],
				attributes: {
					warrantPkId: warrantPkId,
					panelId: panelId,
					originGridItemId: gridItemId
				}
			})				
			,
			Ext.create('warrant.panelHI1Requests',{
				title: front.multilanguage.warrantModule.confirmForm.titleLI[front.language],
				attributes: {
					warrantPkId: warrantPkId,
					panelId: panelId
					//FIXME revisar la apertura de ventanas para HI1
					,originGridItemId: gridItemId
				}
			})
			]
	});

	return requestsPanel;
}

Ext.define('warrant.panelHIARequests', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			layout: 'fit',
			items:[
				getGridHIA(this.attributes.warrantPkId, this.attributes.panelId,  this.attributes.originGridItemId),
				]
		});
		me.callParent(arguments);
	}
});

Ext.define('warrant.panelHI1Requests', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			layout: 'fit',
			items:[
				//FIXME revisar los ids para la generacion de incidencias
				getGridHi1(this.attributes.warrantPkId, this.attributes.panelId,  this.attributes.originGridItemId),
				]
		});
		me.callParent(arguments);
	}
});

function getGridHIA(warrantPkId, panelId, originGridItemId) {

	var defaultStore = Ext.create('warrant.storeRequestHIA',{
		filters: [{
			property: 'WARRANT_PK_ID',
			operator: '=',
			value: warrantPkId,
			dbTable: 'SENT_REQUEST_GRID_VIEW',
			type: 'NUMERIC'
		}]
	});


	var gridHIA = Ext.create('front.panelGridHIA',{
		/*Se pone un ID estatico para poder ordenar las columnas del grid. Vease el store correspondiente.*/
		id: 'requestGridHIA'+warrant.globalVariables.formOrGrid,
		itemId: 'warrantRequestGridHIA',
		store: defaultStore,
		attributes:{
			panelId: panelId
			,originGridItemId: originGridItemId
		},
		selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
			allowDeselect: true,
			mode: 'SIMPLE',
			showHeaderCheckbox: true,
			listeners: {
				selectionchange: function(sm, selections) {
					var cantidad = this.getStore().getCount();
					var thisGrid = sm.view.ownerGrid;
					var buttonsToolbar = thisGrid.getComponent('frontGridToolbarButtonHIA');
					if (selections.length != 0 && buttonsToolbar != null){	
						var longitud = selections.length;
						//Cuando las seleccionadas son mas de uno
						if (longitud > 1){
							//Implementar la logica para los botones de seleccion multiple
							var num1 = 0;		//Se pueden confirmar y rechazar
							var num2 = 0;		//No se pueden ni confirmar ni rechazar
							for(var i=0;i<longitud;i++){
								if (selections[i].getData().RDHI_STATE === 3 || selections[i].getData().RDHI_STATE === 4){
									num1++;
								} else {
									num2++;
								}
							}
							//Todas las seleccionadas se pueden confirmar y rechazar
							if (num2 == 0){
								if (num1!=0){
									buttonsToolbar.getComponent('confirmRequestHIA').setDisabled(false);
									buttonsToolbar.getComponent('rejectRequestHIA').setDisabled(false);
								} else {
									buttonsToolbar.getComponent('confirmRequestHIA').setDisabled(true);
									buttonsToolbar.getComponent('rejectRequestHIA').setDisabled(true);
								}
							} else {
								buttonsToolbar.getComponent('confirmRequestHIA').setDisabled(true);
								buttonsToolbar.getComponent('rejectRequestHIA').setDisabled(true);
							}
							//Si solo seleccionamos una 	
						} else if (longitud == 1){
							if (selections[0].getData().RDHI_STATE === 3 || selections[0].getData().RDHI_STATE === 4){
								buttonsToolbar.getComponent('confirmRequestHIA').setDisabled(false);
								buttonsToolbar.getComponent('rejectRequestHIA').setDisabled(false);
							} else {
								buttonsToolbar.getComponent('confirmRequestHIA').setDisabled(true);
								buttonsToolbar.getComponent('rejectRequestHIA').setDisabled(true);
							}			
						}
					} else {
						buttonsToolbar.getComponent('confirmRequestHIA').setDisabled(true);
						buttonsToolbar.getComponent('rejectRequestHIA').setDisabled(true);
					}   	
				}
			}
		}),
		dockedItems: [
			{
				itemId : 'frontGridToolbarButtonHIA',  
				xtype: 'toolbar',
				dock: 'left',
				padding: '10 0 0 0',
				items: [
					Ext.create('front.button',{
						itemId:'confirmRequestHIA',
						iconCls : 'confirmRequestHIA',
						tooltip: 'Confirmar Petici&oacute;n',
						scale: 'large',
						hidden: !ad.actionVariables.MJConfirmarPetCd,
						disabled: true,
						listeners:{
							click: function() {
								//Funcion para confirmar peticiones
								var warrantWindow = this.up('window');
								var gridHIAId = this.up('grid').id;										
								selections = Ext.getCmp(gridHIAId).getSelectionModel().getSelection();
								var requestPkIdArray = [];
								
								for(var i = 0; i < selections.length; i++){
									requestPkIdArray.push(selections[i].get('SENT_REQUEST_PK_ID'));
								}

								//Si la revision de duplicidades esta activada
								if(ad.actionVariables.ADActionCheckReqExists){
									var auxfunc = function(){gridConfirmHiaRequests(requestPkIdArray, warrantWindow.id, gridHIAId);};
									var index = 0;
									var numRecords = selections.length;
									checkRequestListDuplicated(warrantWindow, auxfunc, selections, index, numRecords, false);

								}else{
									gridConfirmHiaRequests(requestPkIdArray, warrantWindow.id, gridHIAId);
								}										
							},
							beforeClose: function(window, eopts){
								reloadGridByCompId(gridId);		
							}
						}
					}),
					Ext.create('front.button',{
						itemId:'rejectRequestHIA',
						iconCls : 'rejectRequestHIA',
						tooltip: 'Rechazar Petici&oacute;n',
						scale: 'large',
						hidden: !ad.actionVariables.MJRechazarPetCd,
						disabled: true,
						listeners:{
							click: function() {
								var warrantWindowId = this.up('window').id;
								var warrantWindow = Ext.getCmp(warrantWindowId);
								var gridId = this.up('grid').id;
								selections = Ext.getCmp(gridId).getSelectionModel().getSelection();																				

								//Formulario de Panel de Rechazo
								var rejectPanelWindow = Ext.create('Ext.window.Window',{
									title: 'Introducir Motivo del Rechazo',
									renderTo: this.up('window').id,
									width: '75%',
									height: '25%',
									closeAction:'destroy',
									resizable: false,
									maximizable: false,
									draggable:false,
									monitorResize:true,
									layout: 'border',
									items: [
										Ext.create('front.rejectPanel',{
											buttons: {
												xtype: 'toolbar',
												weight: -1,
												items: [
													rejectButton = Ext.create('front.button', {
														text: 'Rechazar',
														formBind: true,
														handler : function()
														{
															var rejectWindowId = this.up('window').id;
															var panelId = this.up('panel').id;	
															var rejectComment = Ext.getCmp(panelId+'_rejectTextArea').getValue();
															rejectRequestHIA(panelId, selections, rejectComment, warrantWindowId, rejectWindowId, gridId, warrantPkId);

														}
													})
													]
											}
										})  
										],
										listeners: {
											beforerender: function() {
												warrantWindow.mask();

											},
											beforeclose: function() {
												warrantWindow.unmask();
											}
										}
								});
								rejectPanelWindow.show();
							}
						}
					})	
					]
			}
			],
			bbar: Ext.create('Ext.PagingToolbar', {
				id:'warrantGridPaginationHiaId'+warrant.globalVariables.formOrGrid,
				store: defaultStore,
				displayInfo: true
			})

	});

	return gridHIA;

}

function getGridHi1(warrantPkId, panelId /**/, originGridItemId){

	var defaultStore = Ext.create('warrant.storeRequestsHi1',{
		filters: [{
			property: 'WARRANT_PK_ID',
			operator: '=',
			value: warrantPkId,
			dbTable: 'HI1_REQUEST_GRID_VIEW',
			type: 'NUMERIC'
		}]
	});


	var gridHi1 = Ext.create('front.panelGridHI1',{
		/*Se pone un ID estatico para poder ordenar las columnas del grid. Vease el store correspondiente.*/
		id: 'requestGridHI1'+warrant.globalVariables.formOrGrid,
		itemId: 'warrantRequestGridHI1',
		store: defaultStore,
		attributes:{
			panelId: panelId
			//FIXME a�adir el item id del grid de mandamientos para la geenracion de incidencias
			,originGridItemId: originGridItemId
		},
		selModel: Ext.create('Ext.selection.CheckboxModel', { //checkbox para seleccionar las peticiones
			allowDeselect: true,
			mode: 'SIMPLE',
			showHeaderCheckbox: true,
			listeners: {
				selectionchange: function(sm, selections) {
					var cantidad = this.getStore().getCount();
					var thisGrid = sm.view.ownerGrid;
					var buttonsToolbar = thisGrid.getComponent('frontGridToolbarButtonHi1');
					if (selections.length != 0 && buttonsToolbar != null){	
						var longitud = selections.length;
						//Cuando las seleccionadas son mas de uno
						if (longitud > 1){
							//Implementar la logica para los botones de seleccion multiple
							var num1 = 0;		//Se pueden confirmar y rechazar
							var num2 = 0;		//No se pueden ni confirmar ni rechazar
							for(var i=0;i<longitud;i++){
								if (selections[i].getData().HI_STATE_ID === 3 || selections[i].getData().HI_STATE_ID === 4){
									num1++;
								} else {
									num2++;
								}
							}
							//Todas las seleccionadas se pueden confirmar y rechazar
							if (num2 == 0){
								if (num1!=0){
									buttonsToolbar.getComponent('confirmRequestHi1').setDisabled(false);
									buttonsToolbar.getComponent('rejectRequestHi1').setDisabled(false);
								} else {
									buttonsToolbar.getComponent('confirmRequestHi1').setDisabled(true);
									buttonsToolbar.getComponent('rejectRequestHi1').setDisabled(true);
								}
							} else {
								buttonsToolbar.getComponent('confirmRequestHi1').setDisabled(true);
								buttonsToolbar.getComponent('rejectRequestHi1').setDisabled(true);
							}
							//Si solo seleccionamos una 	
						} else if (longitud == 1){
							if (selections[0].getData().HI_STATE_ID === 3 || selections[0].getData().HI_STATE_ID === 4){
								buttonsToolbar.getComponent('confirmRequestHi1').setDisabled(false);
								buttonsToolbar.getComponent('rejectRequestHi1').setDisabled(false);
							} else {
								buttonsToolbar.getComponent('confirmRequestHi1').setDisabled(true);
								buttonsToolbar.getComponent('rejectRequestHi1').setDisabled(true);
							}			
						}
					} else {
						buttonsToolbar.getComponent('confirmRequestHi1').setDisabled(true);
						buttonsToolbar.getComponent('rejectRequestHi1').setDisabled(true);
					}  

				}
			}
		}),
		dockedItems: [
			{
				itemId : 'frontGridToolbarButtonHi1',  
				xtype: 'toolbar',
				dock: 'left',					    
				padding: '10 0 0 0',
				items: [
					Ext.create('front.button',{
						itemId:'confirmRequestHi1',
						iconCls : 'confirmRequestHIA',
						tooltip: 'Confirmar Peticion',
						scale: 'large',
						hidden: !ad.actionVariables.MJConfirmarPetIlc,
						disabled: true,
						listeners:{
							click: function() {
								var warrantWindow = this.up('window');
								var gridHi1Id = this.up('grid').id;										
								var selections = Ext.getCmp(gridHi1Id).getSelectionModel().getSelection();

								//Si la revision de duplicidades esta activada
								if(ad.actionVariables.ADActionCheckReqExistsHi1){

									auxfunc = function(){
										//Generaremos los XML para modo GAITA sin insertar los casos especiales en la BBDD
										confirmHi1RequestListFromWarrant(front.globalVariables.isAPI, warrantPkId, selections, warrantWindow, gridHi1Id);
									};

									//Sustituit por el confirmar de las promesas
									var index = 0;
									var numRecords = selections.length;
									checkHi1RequestListDuplicated(warrantWindow, auxfunc, selections, index, numRecords, false);

								}else{
									//Confirmamos la peticion
									confirmHi1RequestListFromWarrant(front.globalVariables.isAPI, warrantPkId, selections, warrantWindow, gridHi1Id);
								}		

							}
						}
					}),
					Ext.create('front.button',{
						itemId:'rejectRequestHi1',
						iconCls : 'rejectRequestHIA',
						tooltip: 'Rechazar Peticion',
						scale: 'large',
						hidden: !ad.actionVariables.MJRechazarPetIlc,
						disabled: true,
						listeners:{
							click: function() {
								var warrantWindowId = this.up('window').id;
								var warrantWindow = Ext.getCmp(warrantWindowId);
								var gridId = this.up('grid').id;
								selections = Ext.getCmp(gridId).getSelectionModel().getSelection();
								//Formulario de Panel de Rechazo
								var rejectPanelWindow = Ext.create('Ext.window.Window',{
									title: 'Introducir Motivo del Rechazo',
									renderTo: this.up('window').id,
									width: '75%',
									height: '25%',
									closeAction:'destroy',
									resizable: false,
									maximizable: false,
									draggable:false,
									monitorResize:true,
									layout: 'border',
									items: [
										Ext.create('front.rejectPanel',{
											buttons: {
												xtype: 'toolbar',
												weight: -1,
												items: [
													rejectButton = Ext.create('front.button', {
														text: 'Rechazar',
														hidden: false,
														formBind: true,
														handler : function()
														{
															var rejectWindowId = this.up('window').id;
															var panelId = this.up('panel').id;															    		
															rejectRequestHI1(panelId, selections, warrantWindowId, rejectWindowId, gridId);
														}
													})
													]
											}
										})  
										],
										listeners: {
											beforerender: function() {
												warrantWindow.mask();
											},
											beforeclose: function() {
												warrantWindow.unmask();
											}
										}
								});
								rejectPanelWindow.show();
							}
						}
					})
					]
			}
			],
			bbar: Ext.create('Ext.PagingToolbar', {
				id:'warrantGridPaginationHi1Id'+warrant.globalVariables.formOrGrid,
				store: defaultStore,
				width: 200,
				displayInfo: true
			})	
	});

	return gridHi1;

}
