/**
 * Definicion del panel del Mandamiento Judicial
 */
Ext.define('front.warrantFormPanel', {
	extend: 'Ext.form.Panel',
	initComponent: function() {
		var warrantForm = this;
		var moduleId = this.attributes.module;
		var fpId = this.attributes.fpId;
		Ext.apply(warrantForm, {
			fieldDefaults: {
				labelAlign: 'top'
			},
			bodyPadding: '10%',
			defaults: {
				// applied to each contained panel
				labelAlign: 'top',
				width: '100%'
			},
			autoScroll: true,
			items: [
			        
				{
					  xtype: 'customFieldset',
					  id: fpId + '_warrantFieldset',
					  width: '100%',
					  title: front.multilanguage.frontDAPI.warrantForm.titleForm[front.language],
					  items: [ 
						        {
						        	xtype: 'form',
						        	id: fpId + '_warrantFormWithoutFile',								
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
						        	        // FILA 1 DEL FORMULARIO
						        	        Ext.create('front.ComboProvinces', {
						        	        	store: Ext.create('front.StoreProvinces', {
						        	        		id: fpId + '_StoreProvinces'
						        	        	}),
						        	        	id: fpId + '_idComboProvinces',
						        	        	//TODO Cuando tengamos que crear los classes de la UAH
						        	        	//cls: 'warrants.comboProvincias',
						        	        	//uiCls: 'warrants.comboProvincias',
						        	        	//componentCls: 'warrants.comboProvincias',
						        	        	name: 'PROVINCE_ID',
						        	        	labelSeparator: "",
						        	        	emptyText: 'Seleccione Provincia..',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.province[front.language]+'</b>',
						        	        	colspan: 1,
						        	        	allowBlank: false,
						        	        	listeners: {
						        	        		select: function() {
						        	        			onProvinceSelect(this, fpId);
						        	        		}
						        	        	}
						        	        }),
						        	        Ext.create('front.ComboTowns', {
						        	        	store: Ext.create('front.StoreTowns', {
						        	        		id: fpId + '_StoreTowns'
						        	        	}),
						        	        	id: fpId + '_idComboTowns',
						        	        	name: 'TOWN_ID',
						        	        	labelSeparator: "",
						        	        	disabled: true,
						        	        	colspan: 1,
						        	        	emptyText: 'Seleccione Localidad..',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.town[front.language]+'</b>',
						        	        	allowBlank: false,
						        	        	listeners: {
						        	        		select: function() {
						        	        			onTownSelect(this, fpId);
						        	        		}
						        	        	}
						        	        }),
			
						        	        // FILA 2 --> Juzgado
						        	        Ext.create('front.ComboCourts', {
						        	        	store: Ext.create('front.StoreCourts', {
						        	        		id: fpId + '_StoreCourts'
						        	        	}),
						        	        	id: fpId + '_idComboCourts',
						        	        	name: 'COURT_ID',
						        	        	colspan: 2,
						        	        	labelSeparator: "",
						        	        	disabled: true,
						        	        	emptyText: 'Seleccione Juzgado..',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.judge[front.language]+'</b>',
						        	        	allowBlank: false
						        	        }),
						        	        
						        	        //FILA 3 --> Tipo de Procedimiento y Numero de Procedimiento
			
						        	        Ext.create('front.ComboProcedureTypes', {
						        	        	store: Ext.create('front.StoreProcedureTypes', {
						        	        		id: fpId + '_StoreProcedureTypes'
						        	        	}),
						        	        	id: fpId + '_idComboProcedureTypes',
						        	        	name: 'PROCEDURE_TYPE_ID',
						        	        	labelSeparator: "",
						        	        	colspan: 1,
						        	        	emptyText: 'Selecciona Tipo de Procedimiento..',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.procedureType[front.language]+'</b>',
						        	        	allowBlank: false
						        	        }), 
						        	        {
						        	        	xtype: 'textfield',
						        	        	id: fpId + '_ProcedureNumber',
						        	        	name: 'PROCEDURE_NUMBER',
						        	        	labelSeparator: "",
						        	        	colspan: 1,
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.procedureNumber[front.language]+'</b>',
						        	        	allowBlank: false,
						        	        	 vtype: 'warrantAlphaNumericValidator',
						        	        	 maxLength: 16,
							  			    	 enforceMaxLength: true,
						        	        	 //Funcion para cambiar el validador en caso de que cambie el CSP
						        	        	 refreshValidator: function(cspId){
						        	        		 if(front.globalVariables.validatorModifier == front.auditVariables.ILC_MODULE){
						        	        			 var resCsp =  front.globalVariables.restrictedCsp.split(",");
						        	        			 if (front.globalVariables.numericProcedureNumber == 'true' && resCsp.includes(String(cspId)) ){
						        	        				 //Aplicamos el nuevo validador
						        	        				 Ext.apply(this, {vtype: 'warrantNumberValidator'});
						        	        				 this.validate();
						        	        			 }else{
						        	        				 //Restauramos el validador
						        	        				 Ext.apply(this, {vtype: 'warrantAlphaNumericValidator'});
						        	        				 this.validate();
						        	        			 }
						        	        		 }
						        	        		 //console.log(this.vtype);
						        	        	 }	
						        	        }, 
						        	        {
						        	        	xtype: 'numberfield',
						        	        	id: fpId + '_idDiligPrevHidden',
						        	        	name: 'DILIG_PREV_ID',
						        	        	labelSeparator: "",
						        	        	hidden: true,
						        	        	allowBlank: true
			
						        	        }, 
						        	        {
						        	        	xtype: 'numberfield',
						        	        	id: fpId + '_warrantAttachmentId',
						        	        	name: 'WARRANT_ATTACHMENT_ID',
						        	        	labelSeparator: "",
						        	        	hidden: true,
						        	        	allowBlank: true
						        	        },
							        		{
					                            xtype: 'numberfield',
					                            id: fpId + '_warrantHiddenId',
					                            name: 'WARRANT_ID_HIDDEN',
					                            labelSeparator: "",
					                            hidden: true,
					                            allowBlank: true
							        		 },
						        	        //FILA 4 --> Operadora y Sistema
						        	        Ext.create('front.ComboCsps', {	
						        	        	store: Ext.create('front.StoreCsps.Pagin', {
			        	        	        			id: fpId + '_StoreCsps_Warrant',
			        	        	        			// Se añade este extraParam para el ticket 4844
			        	        	        			proxy: {			        	        	        				
			        	        	        				extraParams:{module_id: moduleId}	
			        	        	        			}
			        	        	        	}),
			        	        	        	pageSize: 15,
						        	        	id: fpId + '_idComboCSPWarrant',
						        	        	name: 'CSP_ID',
						        	        	colspan: 1,
						        	        	labelSeparator: "",
						        	        	emptyText: 'Seleccione Operadora...',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.csp[front.language]+'</b>',
						        	        	allowBlank: false,
						        	        	listeners:{
						        	        		select: function(combo, records){
						        	        			//Si estamos en el modulo de Conservacion de Datos
						        	        			if (moduleId == front.auditVariables.CD_MODULE || moduleId == front.auditVariables.WARRANT_MODULE) {
						        	        				onCspSelectWarrant(this, fpId);
						        	        				if(Ext.getCmp(fpId + '_idComboCSP_simpleForm') != null){
						        	        					Ext.getCmp(fpId + '_idComboCSP_simpleForm').setValue(Ext.getCmp(fpId + '_idComboCSPWarrant').getValue());
						        	        				}
						        	        				// Si estamos en el modulo de Intervencion
						        	        			} else if (moduleId == front.auditVariables.ILC_MODULE) {
						        	        				if( Ext.getCmp(fpId +'_hi1MainFormPanel' + '_idComboCSP') != null ){
						        	        					Ext.getCmp(fpId + '_hi1MainFormPanel' + '_idComboCSP').setValue(Ext.getCmp(fpId + '_idComboCSPWarrant').getValue());
						        	        				}
						        	        			}
						        	        			//Actualiazmos el validador del numero de procedimiento
						        	        			var form = this.up('form');
						        	        			var procedureField = form.down('textfield[name=PROCEDURE_NUMBER]');
						        	        			procedureField.refreshValidator(combo.getValue());
						        	        		},
						        	        		change: function(combo, newValue, oldValue){
						        	        			//Actualiazmos el validador del numero de procedimiento	        	        			
						        	        			var form = this.up('form');
						        	        			var procedureField = form.down('textfield[name=PROCEDURE_NUMBER]');
						        	        			procedureField.refreshValidator(newValue);
						        	        		}
						        	        	}
						        	        }),
						        	        Ext.create('front.ComboLeas', {
						        	        	store: Ext.create('front.StoreLeas', {
						        	    			id: fpId + '_StoreLeas',
						        	    			proxy:
						        	    			{
						        	    				extraParams : {module: front.globalVariables.LEAcomboModuleId, userName: front.globalVariables.userName}
						        	    			}
						        	    		}),
						        	        	id: fpId + '_idComboLeasWarrant',
						        	        	name: 'LEA_ID',
						        	        	labelSeparator: "",
						        	        	disabled: false,
						        	        	colspan: 1,
						        	        	emptyText: 'Seleccione un Sistema..',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.system[front.language]+'</b>',
						        	        	anchor: '100%',
						        	        	allowBlank: false,
						        	        	listeners:{
						        	        		afterrender: function(combo, opts){
						        	        				/*Cargamos el forMode definido en el formulario del mandamiento*/
						        	        				var formMode = combo.up('form[itemId=container_attr_panel]').attributes.formMode;
						        	        				//Si el modo de formulario es creacion o edicion.
						        	        				if(formMode === front.globalVariables.formModeCreation){
							        	        				loadLeaComboByUserGroup(combo);
						        	        				}else if(formMode === front.globalVariables.formModeEdit){
						        	        					checkComboLeaEditable();
						        	        				}
						        	        		}
						        	        	}
						        	        }),
						        	        Ext.create('front.ComboUserGroups', {
						        	        	store:  Ext.create('front.StoreCodGrupo', {
						        	    			id: fpId + '_StoreCodGrupo',
						        	    			pageSize: 10,
						        	    			proxy:
						        	    			{						        	    				
						        	    				extraParams : {userName: front.globalVariables.userName}
						        	    			}
						        	        	}),
			        	        	        	pageSize: 10,
			        	        				itemId: 'ComboCodGrupo',
						        	        	id: fpId + '_idComboUserGroupsWarrant',
						        	        	name: 'USER_GROUPS',
						        	        	labelSeparator: "",
						        	        	disabled: false,
						        	        	colspan: 2,
						        	        	hidden: !(front.globalVariables.ShowCodGrupoCombo.toLowerCase() == "true"),
						        	        	emptyText: 'Seleccione un Grupo..',
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.userGroups[front.language]+'</b>',
						        	        	anchor: '100%',
						        	        	allowBlank: false,
						        	        	listeners:{
						        	        		select: function () {
						        	        			loadLeaIdByCodGrupoCombo(this, fpId);
						        	        		},
						        	        		afterrender: function(combo, opts){

						        	        			/*Cargamos el forMode definido en el formulario del mandamiento*/
					        	        				var formMode = combo.up('form[itemId=container_attr_panel]').attributes.formMode;
					        	        				//Si el modo de formulario es creacion o edicion.
					        	        				if(formMode === front.globalVariables.formModeCreation){
						        	        				//Recarga del combo Grupo
						        	        				Ext.getCmp(fpId + '_idComboUserGroupsWarrant').getStore().load({
						        	        					params:{
						        	        						'userName': front.globalVariables.userName,
						        	        						'codGrupo': front.globalVariables.codGrupo
						        	        					},
						        	        					callback : function(records, options, success) {
						        	        						combo.setValue(front.globalVariables.codGrupo);
						        	        				    }
						        	        				});
						        	        			}
					        	        			}						        	        		
						        	        	}
						        	        }),
						        	     	
						        	        // FILA 5 --> Fecha del Mandamiento Judicial
						        	        {
						        	        	xtype: 'datefield',
						        	        	id: fpId + '_warrantDocumentDate',
						        	        	name: 'WARRANT_DOCUMENT_DATE',
						        	        	labelSeparator: "",
						        	        	startDay: 1,
						        	        	vtype : 'warrantDateValidator',
						        	        	colspan: !ad.actionVariables.MJVerNumRefInt ? 2 : 1,
						        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.warrantDate[front.language]+'</b>',
						        	        	allowBlank: false,
						        	        	listeners: {
						        	        		focus: function(datefield, event, eOpts) {
						        	        			 if(!datefield.readOnly && datefield.editable){
						        	        				 datefield.expand();
						        	        			 }
						        	        		}
						        	        	}
						        	        },
						        	        {
						        	        	xtype: 'textfield',
						        	        	id: fpId+'_numRefInternaId',
						        	        	name: 'NUM_REF_INTERNA',
						        	        	labelSeparator : "",
						        	        	colspan: !ad.actionVariables.MJVerNumRefInt ? 0 : 1,
						        	        	fieldLabel: '<b>N&ordm; de Referencia Interna</b>',
						        	        	vtype: 'refIntWarrantValidator',
						        	        	//controlamos el uso del campo segun la propiedad del fichero de configuracion.
						        	        	allowBlank: !ad.actionVariables.MJVerNumRefInt,
						        	        	hidden: !ad.actionVariables.MJVerNumRefInt,
						        	        	disable: !ad.actionVariables.MJVerNumRefInt
						        	        }
						        	        ,
						        	        //FILA 6 --> Archivo del Mandamiento Judicial
						        	        {
						        	        	xtype: 'form',
						        	        	id: fpId + '_formWarrantAttachment',
						        	        	colspan: 2,
						        	        	defaults: {
						        	        		// applied to each contained panel
						        	        		labelAlign: 'top'
						        	        	},
						        	        	items: [
						        	        	        //Archivo del Mandamiento Judicial
						        	        	        {
						        	        	        	xtype: 'fieldcontainer',
						        	        	        	id: fpId + '_warrantAttachmentFieldContainer',
						        	        	        	labelSeparator: "",
						        	        	        	fieldLabel: '<b>'+front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language]+'</b>',
						        	        	        	layout: {
						        				        		type: 'hbox',
						        	        	        		align: 'stretchmax'
						        				        	},
						        	        	        	
						        	        	        	items: [
						        	        	        	        Ext.create('front.fileField', {
						        	        	        	        	id: fpId + '_warrantFile',
						        	        	        	        	name: 'warrantFile',
						        	        	        	        	fieldLabel: '',
						        	        	        	        	allowBlank: false,
						        	        	        	        	flex: 8,
						        	        	        	        	buttonText: 'Seleccione Archivo...',
						        	        	        	        	clearOnSubmit: false,
						        	        	        	        	style: 'margin: 0px 10px 0px 0px',
						        	        	        	        	listeners: {
						        	        	        	        		change: function(fld, value) {
						        	        	        	        			var newValue = value.substring(value.lastIndexOf("\\") + 1); //Nos quedamos con el nombre del archivo solamente                    		 
																				fld.setRawValue(newValue);

						        	        	        	        			if (value == "") { //En Chrome con el boton cancelar del browse de un archivo se borra el archivo que hubiese cargado
						        	        	        	        				Ext.getCmp(fpId + '_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
						        	        	        	        				Ext.getCmp(fpId + '_warrantAttachmentId').setValue(0);
						        	        	        	        				if(Ext.getCmp(fpId + '_PDF_panel') != null){
						        	        	        	        					resetPDFPanel(Ext.getCmp(fpId + '_PDF_panel'));
						        	        	        	        				}
						        	        	        	        			}else if(!validateFileName(newValue)){
						        	        	        	        				clearFileUpload("warrantFile", fpId);
						        	        	        	        				Ext.getCmp(fpId + '_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
						        	        	        	        				Ext.getCmp(fpId + '_warrantAttachmentId').setValue(0);
						        	        	        	        				if(Ext.getCmp(fpId + '_PDF_panel') != null){
						        	        	        	        					resetPDFPanel(Ext.getCmp(fpId + '_PDF_panel'));
						        	        	        	        				}
						        	        	        	        				var title = 'ALERTA';
						        		                    						var msgInfo =  'No puede a&ntilde;adir un Archivo del Mandamiento que incluya puntos o espacios en su nombre';
						        		                    						var windInfo = createWindowInfo(title, msgInfo,  fpId, front.globalVariables.WARNING);
						        		                    						windInfo.show();
						        		                    						
						        		                    						Ext.getCmp(fpId + '_warrantFormWithoutFile').getForm().isValid();
						        	        	        	        			} else {
						        	        	        	        				loadWarrantFileWarrantForm(fpId);
						        	        	        	        			}
						        	        	        	        		}
						        	        	        	        	}
			
						        	        	        	        }), {
						        	        	        	        	xtype: 'button',
						        	        	        	        	id: fpId + '_resetWarrantFileButtonId',
						        	        	        	        	text: 'Resetear Archivo',
						        	        	        	        	flex: 2,
						        	        	        	        	style: 'margin: 0px 0px 0px 10px',
						        	        	        	        	handler: function() {
						        	        	        	        		clearFileUpload("warrantFile", fpId);
						        	        	        	        		Ext.getCmp(fpId + '_warrantAttachmentId').setValue(0);
						        	        	        	        		Ext.getCmp(fpId + '_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
						        	        	        	        		if(Ext.getCmp(fpId + '_PDF_panel') != null){
				        	        	        	        					resetPDFPanel(Ext.getCmp(fpId + '_PDF_panel'));
				        	        	        	        				}
						        	        	        	        	}
						        	        	        	        }
						        	        	        	        ]
						        	        	        }
						        	        	        ]
						        	        },
						        	        //FILA 7 --> Etiqueta del Original del Mandamiento
						        	        {
						        	        	xtype: 'fieldcontainer',
						        	        	id: fpId+'_originalWarrantCheckForm',
						        	        	layout: 'hbox',
						        	        	hidden: true,
			
						        	        	items: [
						        	        	        {
						        	        	        	xtype: 'label',
						        	        	        	id: fpId+'_originalWarrantText'
						        	        	        },
						        	        	        {
						        	        	        	xtype: 'splitter',
						        	        	        	disabled: true			            	
						        	        	        },
						        	        	        {
						        	        	        	xtype: 'label',
						        	        	        	id: fpId+'_originalWarrantDate',
						        	        	        	margin: '4 0 0 15'
						        	        	        }
						        	        	        ]
						        	        }
						        	        ],
						        	        getInvalidFields: function() {
						        	        	var invalidFields = [];
						        	        	Ext.suspendLayouts();
						        	        	this.form.getFields().filterBy(function(field) {
						        	        		if (field.validate()) return;
						        	        		invalidFields.push(field);
						        	        	});
						        	        	Ext.resumeLayouts(true);
						        	        	return invalidFields;
						        	        }
						        }				
					]
				}
			 ],
      	    buttons: [
	                    editButton = Ext.create('front.button', {
	                    	id: fpId +'_editButtonId',
	                    	text: 'Editar',
	                    	hidden: false,
	                    	itemId: 'warrantEditButton',
	                    	handler : function(){
	                    		var warrantWindowId = this.up('window').id;
	                    		var warrantPkId = Ext.getCmp(fpId + '_warrantHiddenId').getValue();
	                    		var editingUserName = '';
	                    		var num = -1;
	                    		/*Comprueba el estado de las peticiones*/
	            		    	Ext.Ajax.request({
	            		    		url : "CheckPetitionsState" ,
	            		    		method: 'POST',
	            		    		params: {
	            		    			warrantPkId: warrantPkId,
	            		    			canConfirmPetitionCD: ad.actionVariables.MJConfirmarPetCd,
	            		    			canConfirmPetitionILC: ad.actionVariables.MJConfirmarPetIlc
	            		    	    },
	            		    		success: function(response){			
	            		    			var json = doJSON(response.responseText);			
	            		    			if(json.success){
	            		    				num = getParametro(json.parametros, "numPetitions").valor;
	            		    			}
	            		    		},
	            		    		failure: function (response){	
	            		    			Ext.Ajax.request({
	            		    				url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
	            		    				method: 'POST'
	            		    			}); 	
	            		    		},
	            		    		callback: function() {
	    	                    			if(num == 0){
		            		    				/*Comprobamos si hay algun usuario editando la peticion actualmente*/
					                    		Ext.Ajax.request({
				                    				 url : "GetWarrantEditingUser" ,
				                    				 method: 'POST',
				                    				 params: {
				                    					warrant_pk_id: warrantPkId,
				                    					userName: front.globalVariables.userName
				                    				 },
				                    				 success: function(result,request){
				                    					 var json = doJSON(result.responseText);		
				                    					 if(json.success)
				                    					 {
				                    						 editingUserName = getParametro(json.parametros, "editingUserName");
				                    					 }											
				                    				 },
				                    				 failure: function (result,request){
				                    					 Ext.Ajax.request({
				                    						 url : 'WriteLog?error_info=error&mensaje=ERROR al actualizar el estado RDHI de la peticion al editar cambiar el usuario propietario&audit=false',
				                    						 method: 'POST'
				                    					 });  
				                    				 }, 
				                    				 callback: function(result,request){
				                    		
				                    					 if(editingUserName === ''){		   					   
				                    						 //Se habilita el formulario para modificar el Mandamiento		   			
				                    						 enableWarrant(fpId);
				                    						 Ext.getCmp(fpId + '_editButtonId').setHidden(true);
				                    						 Ext.getCmp(fpId + '_editConfirmButtonId').setHidden(false);
				                    					 } else {
				                    						 var title = 'ALERTA';
				                    						 var msgInfo=  'No se puede realizar esta acci&oacute;n. La petici&oacute;n esta siendo modificada por el usuario: ' +editingUserName.valor;
				                    						 var windInfo = createWindowInfo(title, msgInfo,  warrantWindowId, front.globalVariables.WARNING);
				                    						 windInfo.show();
				                    					 }	
				                    		
				                    				 }
					                    		});	
	    	                    			}else{
		            		    				 var title = 'ALERTA';
	                    						 var msgInfo=  'Hay peticiones con un Estado de Monitorizaci&oacute;n que impiden que se pueda modificar el mandamiento';
	                    						 var windInfo = createWindowInfo(title, msgInfo,  fpId, front.globalVariables.WARNING);
	                    						 windInfo.show();
		            		    			}
	    	                    		}
	            		    	});
	                    	}
	                    }),
	                    confirmEditButton = Ext.create('front.button', {
	                    	id: fpId +'_editConfirmButtonId',
	                    	text: 'Guardar',
	                    	hidden: true,
	                    	handler : function(){
	                    		/*Comprueba el estado de las peticiones*/
	                    		var num = -1;
	            		    	Ext.Ajax.request({
	            		    		url : "CheckPetitionsState" ,
	            		    		method: 'POST',
	            		    		params: {
	            		    			warrantPkId: Ext.getCmp(fpId + '_warrantHiddenId').getValue(),
	            		    			canConfirmPetitionCD: ad.actionVariables.MJConfirmarPetCd,
	            		    			canConfirmPetitionILC: ad.actionVariables.MJConfirmarPetIlc
	            		    		},
	            		    		success: function(response){			
	            		    			var json = doJSON(response.responseText);			
	            		    			if(json.success){
	            		    				num = getParametro(json.parametros, "numPetitions").valor;
	            		    			}
	            		    		},
	            		    		failure: function (response){	
	            		    			Ext.Ajax.request({
	            		    				url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
	            		    				method: 'POST'
	            		    			}); 	
	            		    		},
	            		    		callback: function() {
	            		    			if(num == 0){
				                    		var warrantPkId = Ext.getCmp(fpId + '_warrantHiddenId').getValue();
				                    		if(Ext.getCmp(fpId + '_warrantFormWithoutFile').getForm().isValid() == true){
				                    			updateWarrant(fpId, warrantPkId, fpId);
				                    		} else {
				                    			var title = 'INFO';
				                    			var msgInfo=  'Hay algun campo vacio o invalido.';
				                    			var windInfo = createWindowInfo(title, msgInfo , fpId, front.globalVariables.INFO);
				                    			windInfo.show();
				                    		}			
	            		    			}else{
	            		    				 var title = 'ALERTA';
                    						 var msgInfo=  'Hay peticiones con un Estado de Monitorizaci&oacute;n que impiden que se pueda modificar el mandamiento';
                    						 var windInfo = createWindowInfo(title, msgInfo,  fpId, front.globalVariables.WARNING);
                    						 windInfo.show();
	            		    			}
	                    			}
	                    		});
	                    	}
	                    })
	                    ]
			,
			listeners:{
				/* Debido a que en GC el combo no se muestra, es necesario realizar la carga del combo
				 * al renderizar el formulario, para poder usar el valor correcto del COD_GRUPO
				 * ver ticket: 0002874: GC Sigma - El formulario es inv�lido o faltan campos por rellenar si el campo grupo est� oculto.*/
				afterrender: function(form, opts){
					var combo = Ext.getCmp(fpId + '_idComboUserGroupsWarrant');
					if(combo.isHidden()){
						//Si el modo de formulario es creacion.
						if(form.attributes.formMode === front.globalVariables.formModeCreation){
							//Recarga del combo Grupo
							combo.getStore().load({
								params:{
									'userName': front.globalVariables.userName,
									'codGrupo': front.globalVariables.codGrupo
								},
								callback : function(records, options, success) {
									combo.setValue(front.globalVariables.codGrupo);
								}
							});
						}
					}
				}
			}
		});

		warrantForm.callParent([arguments]);
	}

});