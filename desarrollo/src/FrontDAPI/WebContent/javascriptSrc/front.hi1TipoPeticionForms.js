/**
 * Clase que definira los diferentes tipos de formulario que puede haber,
 * segun el tipo de petici�n que se quiera generar
 */

/* Formulario que contiene el input field: EMAIL */
Ext.define('front.hi1InputForm_1', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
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
								anchor: '97.5%',
								fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.email[front.language]+'</b>',
								name: 'INPUT_FIELD_VALUE',
								labelSeparator : "",
								id: me.attributes.fpId+'_inputFieldType_1',
								vtype: 'email', //Definida en extjs 4
								maxLength: 250,
								allowBlank: false
							},
							//COMBO DE NETWORK_ID
							Ext.create('front.hi1ComboNetworkId', {
								 store: Ext.create('front.hi1StoreNetworkId', {
			        	        		id: me.attributes.fpId + '_StoreNetworkId'
			        	        	}),
		        	        	 id: me.attributes.fpId+'_inputFieldType_networkId',
		        	        	 name: 'NETWORK_ID',
		        	        	 anchor: '95%',
		        	        	 labelSeparator : "",
		        	        	 emptyText:'Seleccione el tipo de red...',
		        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.tipoRed[front.language]+'</b>',
		        	        	 allowBlank: false,
		        	        	 hidden: false,
		        	         }),
		        	         //Combo de Interception_mode
		        	         Ext.create('front.hi1ComboInterceptionMode', {
		        	        	 store: Ext.create('front.StoreInterceptionMode', {
 		                            id: me.attributes.fpId + '_StoreInterceptionMode '
 		                         }),
		        	        	 id: me.attributes.fpId+'_idComboInterceptionMode',
		        	        	 name: 'INTERCEPTION_MODE_ID',
		        	        	 /* Valor por defecto sera DATOS*/
		        	        	 value : 1,
		        	        	 disabled: true,
		        	        	 labelSeparator : "",
		        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.modoInterceptacion[front.language]+'</b>',
		        	        	 emptyText: "Seleccione un Modo de Interceptacion...",
		        	        	 allowBlank: false
		        	         })
					]
				}
			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: INTERNET */
Ext.define('front.hi1InputForm_2', {
	extend:'Ext.form.Panel',	

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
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
								 width: '97%'
							 },
							 items: [	
										{
											xtype: 'textfield',
											anchor: '97%',
											fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.textoInternet[front.language]+'</b>',
											name: 'INPUT_FIELD_VALUE',
											labelSeparator : "",
											id: me.attributes.fpId+'_inputFieldType_2',
											maxLength: 255,
											allowBlank: false
										},
										//COMBO DE NETWORK_ID
										Ext.create('front.hi1ComboNetworkId', {
											 store: Ext.create('front.hi1StoreNetworkId', {
						        	        		id: me.attributes.fpId + '_StoreNetworkId'
						        	        	}),
					        	        	 id: me.attributes.fpId+'_inputFieldType_networkId',
					        	        	 name: 'NETWORK_ID',
					        	        	 anchor: '95%',
					        	        	 labelSeparator : "",
					        	        	 emptyText:'Seleccione el tipo de red...',
					        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.tipoRed[front.language]+'</b>',
					        	        	 allowBlank: false,
					        	        	 hidden: false,
					        	         }),
					        	       //Combo de Interception_mode
					        	         Ext.create('front.hi1ComboInterceptionMode', {
					        	        	 store: Ext.create('front.StoreInterceptionMode', {
						                            id: me.attributes.fpId + '_StoreInterceptionMode '
						                         }),
					        	        	 id: me.attributes.fpId+'_idComboInterceptionMode',
					        	        	 name: 'INTERCEPTION_MODE_ID',
					        	        	 /* Valor por defecto sera DATOS*/
					        	        	 value : 1,
					        	        	 labelSeparator : "",
					        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.modoInterceptacion[front.language]+'</b>',
					        	        	 emptyText: "Seleccione un Modo de Interceptacion...",
					        	        	 disabled: true,
					        	        	 allowBlank: false
					        	         })
					        	   ]
						}

			]
		});
		me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: INTERCEPTACION TELEFONICA */
Ext.define('front.hi1InputForm_3', {
	extend:'Ext.form.Panel',

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		Ext.apply(me, {
			
			frame: false,
			items: [
			        //PArte del formulario con codigo de pais y prefijo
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
							 width: '97%'
						 },
						 items: [
								Ext.create('front.ComboPhoneCode', {
									store: Ext.create('front.StorePhoneCode', {
										id:  me.attributes.fpId+'_StorePhoneCode_1'
									}),
									id: me.attributes.fpId+'_countryCode',
									name: 'countryCode',
									labelSeparator : "",
									emptyText:'Selecciona el c\u00F3digo de pa\u00EDs',
									fieldLabel: '<b>C&oacute;digo de pa&iacute;s</b>',
									hidden: true,
									allowBlank: true,
									value: 1,
									listeners:{
										select: function (){
											onPhoneCodeSelectForHi1(this, me.attributes.fpId);
										},
										afterrender: function(combo, opts){
											//Ponemos por defecto a Espana
											//se pone en el value
//											combo.setValue(1);
											//ponemos el validador de telefono de espa�a si el valor del combo es el de espa�a
											if(combo.getValue()!=1){
												Ext.apply(Ext.getCmp(me.attributes.fpId+'_inputFieldType_3'),{ vtype :'numTelValidator'});
											}else{
												Ext.apply(Ext.getCmp(me.attributes.fpId+'_inputFieldType_3'),{ vtype :'phoneCodeSpainValidator'});
											}
											
										}
									}
								}),
								{
							        xtype: 'label',
							        id: me.attributes.fpId+'_PhoneCode_label',
							        text: '34',
							        margin: '26 0 6 0',
							        padding: '3 2 2 0',
							        height: '24.2px',
							        border: 1,
							        componentCls: 'prefijoLabel',
							        hidden: true,
							        disabled: true
							    },
								{
									xtype: 'textfield',
									anchor: '97%',
									fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.dato[front.language]+'</b>',
									name: 'INPUT_FIELD_VALUE',
									labelSeparator : "",
									disabled: false,
									id: me.attributes.fpId+'_inputFieldType_3',
									maxLength: 255,
									allowBlank: false
								}
						]
			        },
			        //Parte del formulario con NETWORK_ID, INTERCEPTION_MODE_ID y DELIVERY_AUDIO_TYPE(isStereo)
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
							 width: '97%'
						 },
						 items: [
								//COMBO DE NETWORK_ID
								Ext.create('front.hi1ComboNetworkId', {
									 store: Ext.create('front.hi1StoreNetworkId', {
				        	        		id: me.attributes.fpId + '_StoreNetworkId'
				        	        	}),
			        	        	 id: me.attributes.fpId+'_inputFieldType_networkId',
			        	        	 name: 'NETWORK_ID',
			        	        	 anchor: '95%',
			        	        	 labelSeparator : "",
			        	        	 emptyText:'Seleccione el tipo de red...',
			        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.tipoRed[front.language]+'</b>',
			        	        	 allowBlank: false,
			        	        	 disabled: false,
			        	         }),
			        	         //Combo de Interception_mode
			        	         Ext.create('front.hi1ComboInterceptionMode', {
			        	        	 store: Ext.create('front.StoreInterceptionMode', {
     		                            id: me.attributes.fpId + '_StoreInterceptionMode '
     		                         }),
			        	        	 id: me.attributes.fpId+'_idComboInterceptionMode',
			        	        	 name: 'INTERCEPTION_MODE_ID',
			        	        	 /* Valor por defecto sera DATOS*/
			        	        	 value : 1,
			        	        	 disabled: true,
			        	        	 labelSeparator : "",
			        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.modoInterceptacion[front.language]+'</b>',
			        	        	 emptyText: "Seleccione un Modo de Interceptacion...",
			        	        	 allowBlank: false
			        	         }),
			        	         //Combo de IS_STEREO
			        	         Ext.create('front.hi1ComboIsStereo', {
			        	        	 store: Ext.create('front.StoreIsStereo', {
     		                            id: me.attributes.fpId + '_StoreIsStereo '
     		                         }),
			        	        	 id: me.attributes.fpId+'_idComboIsStereo',
			        	        	 name: 'HI1_DELIVERY_AUDIO_TYPE_ID',
			        	        	 /* Valor por defecto sera DATOS*/
			        	        	 value: loadHi1SoundModeFromOrg(),
			        	        	 disabled: false,
			        	        	 labelSeparator : "",
			        	        	 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.isStereo[front.language]+'</b>',
			        	        	 emptyText: "Seleccione...",
			        	        	 allowBlank: false
			        	        	 
			        	         })
						   ]
						}
			 ]
		});
	me.callParent(arguments);
	}
});

/* Formulario que contiene el input field: INTERCEPTACION TELEFONICA */
Ext.define('front.hi1DateForm', {
	extend:'Ext.form.Panel',

	//Usamos initComponent para que cada vez que se cree el inputForm se aplique toda la configuracion. Es necesario usarlo para elementos dinamicos.
	initComponent: function () {
		var me = this;

		var today = new Date();
		var cadenafecha1 = '';
		if(today.getDate().toString().length==1){
			cadenafecha1 +='0';
		}
		cadenafecha1+=today.getDate() + '/';
		if((today.getMonth()+1).toString().length==1){
			cadenafecha1 +='0';
		}
		cadenafecha1+= (today.getMonth()+1) + '/' + today.getFullYear();
		
		Ext.apply(me, {
			
			frame: false,
			items: [
					{
						 xtype: 'form',
						 layout: {
							 type: 'table',
							 // The total column count must be specified here
							 columns: 4
						 },
						 defaults: {
							 // applied to each contained panel
							 labelAlign: 'top',
							 width: '95%'
						 },
						 items: [
								//Tenemos 4 items,
								// 1. FechaInicial	2.HoraInicial	3.FechaFinal	4.HoraFinal
								{
									 xtype: 'datefield',	//1.FechaInicial
									 id: me.attributes.fpId+'_fromDate',
									 name: 'START_DATE',
									 labelSeparator : "",
									 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.fechaInicial[front.language]+'</b>',
									 vtype: 'daterange_hi1',
									 endDateField: me.attributes.fpId+'_toDate',
									 startDay: 1,
									 value: cadenafecha1,
									 //0003202: Se solicita eliminar la restricci�n de fechas en altas
									 //minValue: today,
									 emptyText:'Seleccione Fecha Inicial...',
									 dateRangeMin: '', //necesario para el validador de fechas
									 allowBlank: false,
									 listeners:
									 {
										 focus: function(datefield,event,eOpts)
										 {
											 if(!datefield.readOnly && datefield.editable ){
												 datefield.expand();
												 onFechaInicioInputFieldTypes(this,me.attributes.fpId);
												 Ext.getCmp(me.attributes.fpId+'_fromHour').validate();
												 Ext.getCmp(me.attributes.fpId+'_toHour').validate();
									    		}
										 },
										 select: function()
										 {
											 onFechaInicioInputFieldTypes(this,me.attributes.fpId);
											 Ext.getCmp(me.attributes.fpId+'_fromHour').validate();
											 Ext.getCmp(me.attributes.fpId+'_toHour').validate();
										 }
									 }
								},
								{
									 xtype: 'timefield',		//2.HoraInicial
									 id: me.attributes.fpId+'_fromHour',
									 name: 'START_HOUR',
									 labelSeparator : "",
									 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.horaInicial[front.language]+'</b>',
									 startDateField: me.attributes.fpId+'_fromDate',
									 endDateField: me.attributes.fpId+'_toDate',
									 endTimeField: me.attributes.fpId+'_toHour',
									 vtype: 'timerange_inicial',
									 vtypeText:'La hora es inv&aacute;lida',
									 format: 'H:i:s',
									 value: '00:00:00',
									 minValue: '00:00:00',
									 maxValue: '23:59:59',
									 disabled: false,
									 allowBlank: false,
									 listeners:
									 {
										 focus: function(timefield,event,eOpts)
										 {
											 if(!timefield.readOnly && timefield.editable ){
												 timefield.expand();
									    		}
										 },
										 select: function()
										 {
											 if (Ext.getCmp(me.attributes.fpId+'_fromHour')<=Ext.getCmp(me.attributes.fpId+'_toHour')){
												 Ext.getCmp(me.attributes.fpId+'_toHour').clearInvalid();
												 this.validate();
											 }
										 }
									 }
								},
								{
									 xtype: 'datefield',		//3. FechaFinal
									 id: me.attributes.fpId+'_toDate',
									 name: 'END_DATE',
									 labelSeparator : "",
									 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.fechaFinal[front.language]+'</b>',
									 vtype: 'daterange_hi1',
									 startDateField: me.attributes.fpId+'_fromDate',
									 emptyText:'Seleccione Fecha Final...',
									 startDay: 1,
									 dateRangeMax: '', //necesario para el validador de fechas
									 allowBlank: false,
									 listeners:
									 {
										 focus: function(datefield,event,eOpts)
										 {
											 if(!datefield.readOnly && datefield.editable ){
												 datefield.expand();
												 onFechaFinalInputFieldTypes(this,me.attributes.fpId);
												 Ext.getCmp(me.attributes.fpId+'_toHour').validate();
												 Ext.getCmp(me.attributes.fpId+'_fromHour').validate();
									    		}
										 },
										 select: function()
										 {
											 onFechaFinalInputFieldTypes(this,me.attributes.fpId);
											 Ext.getCmp(me.attributes.fpId+'_toHour').validate();
											 Ext.getCmp(me.attributes.fpId+'_fromHour').validate();
								
										 }
									 }
								}, 
								{
									 xtype: 'timefield',		//4. HoraFinal
									 id: me.attributes.fpId+'_toHour',
									 name: 'END_HOUR',
									 labelSeparator : "",
									 fieldLabel: '<b>'+front.multilanguage.frontDAPI.hi1Form.horaFinal[front.language]+'</b>',
									 startDateField: me.attributes.fpId+'_fromDate',
									 endDateField: me.attributes.fpId+'_toDate',
									 startTimeField: me.attributes.fpId+'_fromHour',
									 vtype: 'timerange_final',
									 vtypeText:'La hora es inv&aacute;lida',
									 format: 'H:i:s',
									 minValue: '00:00:00',
									 maxValue: '23:59:59',
									 value: '23:59:59',
									 disabled: true,
									 allowBlank: false,
									 listeners: 
									 {   								    	
										 focus: function(timefield,event,eOpts)
										 {
											 if(!timefield.readOnly && timefield.editable ){
												 timefield.expand();
									    		}
										 },
										 select: function()
										 {
											 if (Ext.getCmp(me.attributes.fpId+'_fromHour')<=Ext.getCmp(me.attributes.fpId+'_toHour')){
												 Ext.getCmp(me.attributes.fpId+'_fromHour').clearInvalid();
												 this.validate();
											 }
										 }
									 }
								}
						     ]    	
					}
			        
			        ],
			        listeners:
					 {
			        		afterrender: function()
							 {
			        			
			        			panelUp = Ext.getCmp(me.attributes.fpId.split('_')[0]);
			        			//se comprueba si tiene un panel padre ( en caso de creaci�n es undefined)
			        			if(panelUp!=undefined){
			        				
			        				//comprobamos el estado de la peticion para cambiar los validadores
									var selectRecord = Ext.getCmp(panelUp.attributes.gridId).getSelectionModel().getSelection()[0];
									var hiStateId = selectRecord.data.HI_STATE_ID;
									
			                    	if(hiStateId==front.globalVariables.hiStateModificacionRechazada || hiStateId==front.globalVariables.hiStateEnviado){	
			                    		fromDate = Ext.getCmp(me.attributes.fpId+'_fromDate');
			                    		endDate = Ext.getCmp(me.attributes.fpId+'_toDate');
			                    			
			                    		fromHour = Ext.getCmp(me.attributes.fpId+'_fromHour');
			                    		endhour = Ext.getCmp(me.attributes.fpId+'_toHour');
			                    		if(selectRecord.data.CREATION_DATE<selectRecord.data.START_DATE){
			                    			fromDate.setMinValue(selectRecord.data.CREATION_DATE);
			                    		}else{
			                    			fromDate.setMinValue(selectRecord.data.START_DATE);
			                    		}
			                    		
			                    		
			                    		fromDate.setValue(selectRecord.data.START_DATE);
			                    		endDate.setValue(selectRecord.data.END_DATE);
			                    		
			                    		fromHour.setValue(selectRecord.data.START_HOUR);
			                    		endhour.setValue(selectRecord.data.END_HOUR);
			                    		
			                    		endhour.enable();
			                    	}
			        			}
									
							 }
					 }
		});
		me.callParent(arguments);
	}
});