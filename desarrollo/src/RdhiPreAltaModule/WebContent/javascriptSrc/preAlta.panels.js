Ext.define('panelPreAltas', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			items:[
				getGridPreAltas(me.attributes.fpId)
			],
			dockedItems: [
				{
				 	itemId : 'rdhiGridPreAltasToolbarButton'+preAltas.globalVariables.formOrGrid,  
					    xtype: 'toolbar',
					    dock: 'left',
					    padding: '10 0 0 0',
					    items: [
							Ext.create('front.button',{
								itemId:'rdhiGridGenerateDocButton'+preAltas.globalVariables.formOrGrid,
								iconCls : 'generatePreAltaDoc',
								tooltip: 'Generar documento',
								scale: 'large',
								disabled: true,
								hidden: !ad.actionVariables.PreAltaGenerarDocumento,
								listeners:{
									click: function() {
										var panelPreAltas = Ext.getCmp('gridPreAltasId'+preAltas.globalVariables.formOrGrid); 
										generateDocButtonHandler(panelPreAltas.getSelectionModel());
									}
								}
							})
							
							,
							{
								itemId: 'prealta.excel',
								xtype: 'button',
								itemId: 'prealta.excel.generation.button',
								iconCls : 'generate_from_excel',
								tooltip: 'Generar preAltas de Excel',
								scale: 'large',
								disabled: true,
								hidden: !ad.actionVariables.ADActionCrearPreAltasExcel,
								handler: function(button){
									const grid = button.up('panel').down('grid');
									console.log(grid);
									const record = grid.getSelectionModel().getSelection()[0];
									//Mostramos la ventana de generacion de peticiones multiples a partir de plantilla excel
									Ext.create('prealta.window.excelGeneration',{
										renderTo: grid.up('panel').up('panel').id,
										width: '80%',
										height: 350,
										customConfig:{
											cspIdParam: record.data.CSP_ID,
											prealtaId: record.data.PREALTA_PK_ID
										},
										 listeners:{
								        	  beforeclose: function(window){						        		
								        		  grid.up('panel').up('panel').unmask();
								        	  },
								        	  afterrender: function(window){
								        		  grid.up('panel').up('panel').mask();
								        	  }
								          }
									}).show();
								}
							}
					  ]
				}
			 ]
		});
		me.callParent(arguments);
	}
});

Ext.define('panelPreAltasReqs', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			items:[
				getGridPreAltaReq(me.attributes.fpId)
		    ],
		    dockedItems:[
				{
				 	itemId : 'rdhiGridPreAltasRequestToolbarButton'+preAltas.globalVariables.formOrGrid,  
					    xtype: 'toolbar',
					    dock: 'left',
					    padding: '10 0 0 0',
					    items: [ 
					            
					        //Bot�n de RECHAZO de peticiones
					        Ext.create('front.button',{
								itemId:'rdhiGridRejectedButton'+preAltas.globalVariables.formOrGrid,
								tooltip: 'Rechazar Peticion',
								iconCls : 'prealtaRejectButton',
								iconAlign : 'left',
								scale: 'large',
								disabled: true,
								hidden : !ad.actionVariables.PreAltaRechazarPrealta,
								listeners: {
									click: function(){ 
										selectionModel = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).getSelectionModel();
										rechazarPeticionesPreAlta(selectionModel); 	
									}
								}
							}),
					        // Bot�n que genera DATOS ADICIONALES  
							Ext.create('front.button',{
								itemId:'rdhiGridAdditionalInfo'+preAltas.globalVariables.formOrGrid,
								tooltip: 'A&ntilde;adir Informaci&oacute;n Adicional',
								iconCls : 'prealtaAdditionalInfo',
								iconAlign : 'left',
								scale: 'large',
								disabled: true,	
								hidden: !ad.actionVariables.PreAltaCrearPetCd,
								listeners: {
									click: function(){
										var panelPrincipal = Ext.getCmp('preAltasMainPanel'+preAltas.globalVariables.formOrGrid);
										panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
										selections = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).getSelectionModel().getSelection();
										 var rechazadas = 0;
										 var pendientes = 0;
										 for (var i=0;i<selections.length;i++){
											 var row = selections[i];
											 if (row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestPendiente){
												 pendientes++;
											 } else if (row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestRechazada){
												 rechazadas++;
											 }
										 }
										//Formulario de Informacion Adicional
										var informacionAdicionalWindow = Ext.create('Ext.window.Window',{
							         		    title: 'Informaci&oacute;n Adicional de la Petici&oacute;n ',
							         		    id: Ext.id()+me.id+'_additionalInfoWindow',
							         		    renderTo: this.up('panel').up('panel').id,
							         		    width: '80%',
							         		    height: '33%',
							         		    closeAction:'destroy',
							         		    resizable: false,
							         		    maximizable: false,
							         		    draggable:false,
							         		    monitorResize:true,
							         		    layout: 'fit',
							         		    items: [
							         		         //Llamamos al formulario de informacion Adicional que tenemos en el FrontDAPI
							         		          getAdditionalInfoForm(me.attributes.fpId, selections, this.id),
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
										//Formamos la lista de prealtaRequestId de las seleccionadas
										var info = 0;
										var keys = [];
										
										for (var i=0;i<selections.length; i++){
											var row = selections[i];
											var id = row.get('PREALTA_REQUEST_ID');
											keys.push(id);
										}
										//Llamamos al servlet para que compruebe si existe infoAdicional o no.
										//Todo lo que hagamos, lo hacemos en el callback
										Ext.Ajax.request({
											 url : 'SearchAdditionalInfo',
											 params: {
												 array: keys
											 },
											 method: 'POST',
											 success: function (result, request) {
												 var json = doJSON(result.responseText);
												 if (json.success){
													 info++;
												 }
											 },
											 failure: function (result, request) {
												 Ext.Ajax.request({
														url : 'WriteLog?error_info=error&mensaje=Error al verificar la Informacion Adicional',
														method: 'POST'
													});
											 },
											 callback: function (result, request) {
												 if (info!=0){
													 if (rechazadas!=0){
														//Si alguna de las peticiones tienen informacion Adicional
														 var buttonFunction =  function(button, event)
															{ 
																Ext.getCmp(me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow').close();
																Ext.getCmp(panelPrincipalId).mask();
																informacionAdicionalWindow.show();
															};
															var title = "INFO";
															var msg = "&Uacute;nicamente se a&ntildeadira Informaci&oacute;n Adicional a aquellas peticiones que <b>NO</b> est&eacute;n en estado <b>Rechazada</b>. " +
																	"Alguna de las peticiones tiene Informaci&oacute;n Adicional. Si acepta, se sobreescribir&aacute;. ";
															var messageWindow = Ext.create('front.customMessageWindow',{
																id: me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow',
																attributes:{
																	title: title,
																	value: msg,
																	compId: panelPrincipalId,
																	windType: front.globalVariables.INFO,
																	buttFunc: buttonFunction,
																	msgWindowId: me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow'
																}
															});
															messageWindow.show();
													 } else {
														//Si alguna de las peticiones seleccionadas tiene Informacion Adicional
														 var buttonFunction =  function(button, event)
															{ 
																Ext.getCmp(me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow').close();
																Ext.getCmp(panelPrincipalId).mask();
																informacionAdicionalWindow.show();
															};
															var title = "INFO";
															var msg = "Alguna de las peticiones contiene Informaci&oacute;n Adicional. Si acepta, se sobreescribir&aacute;.";
															var messageWindow = Ext.create('front.customMessageWindow',{
																id: me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow',
																attributes:{
																	title: title,
																	value: msg,
																	compId: panelPrincipalId,
																	windType: front.globalVariables.INFO,
																	buttFunc: buttonFunction,
																	msgWindowId: me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow'
																}
															});
															messageWindow.show();
													 }
												 } else {
													 if (rechazadas!=0) {
														//Si ninguna de las peticiones tiene Informacion Adicional
															//Mostramos mensaje avisando de que la informacion adicional se a�adira a aquellas peticiones que no esten RECHAZADAS.
																var buttonFunction =  function(button, event)
																{ 
																	Ext.getCmp(me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow').close();
																	Ext.getCmp(panelPrincipalId).mask();
																	informacionAdicionalWindow.show();
																};
																var title = "INFO";
																var msg = "&Uacute;nicamente se a&ntildeadira Informaci&oacute;n Adicional a aquellas peticiones que <b>NO</b> est&eacute;n en estado <b>Rechazada</b>";
																var messageWindow = Ext.create('front.customMessageWindow',{
																	id: me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow',
																	attributes:{
																		title: title,
																		value: msg,
																		compId: panelPrincipalId,
																		windType: front.globalVariables.INFO,
																		buttFunc: buttonFunction,
																		msgWindowId: me.id+'_additionalInfoWindow'+'_'+front.globalVariables.INFO+'_msgWindow'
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
								}
							}),
							
					       //Bot�n que genera las peticiones HIA    
					       Ext.create('front.button',{
							itemId:'rdhiGridSendToHiaButton'+preAltas.globalVariables.formOrGrid,
							tooltip: 'Generar peticiones de Conservaci&oacute;n de Datos',
							iconCls : 'prealtaGenerateHIA',
							iconAlign : 'left',
							scale: 'large',
							disabled: true,
							hidden: !ad.actionVariables.PreAltaCrearPetCd,
							listeners:
							{
								click: function()
								{
									var panelPrincipal = Ext.getCmp('preAltasMainPanel'+preAltas.globalVariables.formOrGrid);
									panelPrincipalId = 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid;
									selections = Ext.getCmp('gridPreAltaReqId'+preAltas.globalVariables.formOrGrid).getSelectionModel().getSelection();
									var rechazadas = 0;
									var pendientes = 0;
									var validList = true;
									
									for (var i=0;i<selections.length;i++){
										var row = selections[i];
										
										if(row.get('INPUT_FIELD_TYPE_ID') == 99){
											/*Si no se ha a�adido adjunto a la peticion, mostraremos un mensaje informativo para el usuario*/
											if(row.get('ADDITIONAL_ATTACHMENT_ID')== 0){
												validList = false;
												/*Salimos del bucle al encontrar un registro no valido*/
												 break;
											}
										}
										
										if (row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestPendiente){
											pendientes++;
										} else if (row.get('PREALTA_REQUEST_STATE_ID') == preAltas.globalVariables.prealtaRequestRechazada){
											rechazadas++;
										}
									 } 
									 
									 var cspId = selections[0].get('CSP_ID');
									 var id = Ext.id();
									//Ventana del formulario de Datos del Mandamiento Judicial
									var warrantWindow = Ext.create('Ext.window.Window',{
						         		    id: id + '_generateHIAwindow',
						         		    title: 'Generaci&oacute;n de peticiones de Conservaci&oacute;n de Datos',
						         		    width: '80%',
						         		    layout: 'fit',
						         		    closeAction:'destroy',
						         		    resizable: false,
						         		    maximizable: false,
						         		    draggable:false,
						         		    monitorResize:true,
						         		    renderTo: this.up('panel').up('panel').id,	
						         		    items: [
													Ext.create('Ext.panel.Panel',{
									         		    autoScroll: true,
														layout: 'fit',
														items: [														
															getWarrantFormPanel(parseInt(cspId), selections, pendientes, id)
														]														
													})
						         		    ],
						         		    listeners: {
						         		    	beforeclose: function(panel,eOpts){
						         		    		panelPrincipal.unmask();
	      	        	        				},
	      	        	        				beforerender:function(panel,eOpts){
	      	        	        					panelPrincipal.mask();
	      	        	        				} 
						         		    } 
										});
									/*Si todas las peticiones de pre-alta tipo 99 tienen adjunto mostramos la ventana del mandamiento*/	
									if(validList){
										
										if (rechazadas != 0){
											 //Mostramos mensaje avisando de que las peticiones generadas se realizaran sobre las que estan PENDIENTES.
											 	var buttonFunction =  function(button, event){ 
													Ext.getCmp(me.id+'_generateHIAWindow'+'_'+preAltas.globalVariables.INFO+'_msgWindow').close();
													panelPrincipal.mask();
													warrantWindow.show();
												};
												var title = "INFO";
												var msg = "&Uacute;nicamente se generar&aacute;n las peticiones que <b>NO</b> est&eacute;n en estado <b>Rechazada</b> ";
												var messageWindow = Ext.create('front.customMessageWindow',{
													id: me.id+'_generateHIAWindow'+'_'+preAltas.globalVariables.INFO+'_msgWindow',
													attributes:{
														title: title,
														value: msg,
														compId: panelPrincipalId,
														windType: preAltas.globalVariables.INFO,
														buttFunc: buttonFunction,
														msgWindowId: me.id+'_generateHIAWindow'+'_'+preAltas.globalVariables.INFO+'_msgWindow'
													}
												});
											 messageWindow.show();
										 } else {
											 //Mostrar la ventana del Mandamiento Judicial
											  warrantWindow.show();
										 }
									}else{
										var title = "INFO";
										var msg = "Es obligatorio incluir un fichero adjunto a las peticiones de dato aportado 'Texto no Estructurado'. Adjunte los ficheros e intentelo de nuevo ";
										var msgInfo = createWindowInfo(title, msg, panelPrincipalId, preAltas.globalVariables.INFO);
										msgInfo.show();
									}
								}
							}
						})
				     ]
				  }
		    ]
		});
		me.callParent(arguments);
	}
});

Ext.define('preAltasMainPanel', {
	extend: 'Ext.Panel',
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			layout: 'border',
			id: 'preAltasMainPanel'+preAltas.globalVariables.formOrGrid,
			items:[
				Ext.create('panelPreAltas', {
					region:'north',
					layout:'fit',
					autoScroll: false,
					border:true,
					collapsible:false,
					//width: '40%',
					height: '50%',
					attributes:{
						fpId: me.id
					}
				}),
				Ext.create('panelPreAltasReqs', {
					region:'south',
					layout:'fit',
					autoScroll: false,
					border:true,
					collapsible:false,
					//width: '60%',
					height: '50%',
					attributes:{
						fpId: me.id
					}
				})
		    ]
		});
		me.callParent(arguments);
	}
});

function getMainGridPanelId(){
	return 'preAltasMainGridPanelId';
}

function getMainGridPanel(){
	aumMainGridPanel = Ext.create('preAltasMainPanel', {
		/* Se aNade Ext.id() para que el main form panel siempre tenga un id dinamico.
		 * Esta funcion nos devolvera una secuencia de numeros que siempre ser� distinta en cada ejecucion.
		 * Esto nos resolvera el ticket 0002194*/
		id: Ext.id()+'_'+getMainGridPanelId(),
		attributes:{
			fpId: id
		}
	});
	return aumMainGridPanel;
}