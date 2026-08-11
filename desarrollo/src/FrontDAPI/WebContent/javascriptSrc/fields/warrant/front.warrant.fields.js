/**
 * Panel de mandamiento generado para el formulario de copia de peticiones.
 */
Ext.define('warrant.panel',{
	extend: 'Ext.panel.Panel',
	initComponent: function() {
		var warrantPanel = this;
		Ext.apply(warrantPanel, {
			itemId: 'warrant.panel',
			region: 'north',
			pack  : 'center',
			moduleId:'',
			pdfPanel:'',
			items:[
	{
		xtype: 'customFieldset',
		itemId: 'Datos_del_Mandamiento',
		title: front.multilanguage.frontDAPI.warrantForm.titleForm[front.language],
		width: '98%',
		layout:{
			type: 'table',
			columns: 2
		},
		//colums: 4,
		bodyPadding: 10,
		defaults: {
			labelAlign: 'top',
			width: '100%',
			tdAttrs: { style: 'padding: 0 10px;' }
		},
	items: 
	[
				       
			       Ext.create('front.ComboProvinces', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.StoreProvinces',{}),
			    	   itemId: 'panel.warrant.combo.provincies',
			    	   name: 'PROVINCE_ID',
			    	   colspan: 1,
			    	   labelAlign: 'top',
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.frontDAPI.warrantForm.province_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.frontDAPI.warrantForm.province[front.language],
			    	   /*Validadores*/
			    	   forceSelection: false,
			    	   allowBlank: false,
			    	   cls: 'front.panel.warrant.combo.provincia',
			    	   listeners: {
       	        		select: function() {
       	        			onProvinceSelectItemDown(warrantPanel);
       	        		}
       	        	   }
			       }),
			       Ext.create('front.ComboTowns', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.StoreTowns',{}),
			    	   itemId: 'panel.warrant.combo.towns',
			    	   name: 'TOWN_ID',
			    	   colspan: 1,
			    	   labelAlign: 'top',
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.frontDAPI.warrantForm.town_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.frontDAPI.warrantForm.town[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false,
			    	   cls: 'front.panel.warrant.combo.localidad_del_juzgado',
			    	   listeners: {
	       	        		select: function() {
	       	        			onTownSelectItemDown(warrantPanel);
	       	        		}
			    	   }
			       })
			       ,
			       Ext.create('front.ComboCourts', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.StoreCourts',{}),
			    	   itemId: 'front.panel.warrant.combo.courts',
			    	   name: 'COURT_ID',
			    	   colspan: 2,
			    	   labelAlign: 'top',
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.frontDAPI.warrantForm.judge_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.frontDAPI.warrantForm.judge[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false,
			    	   cls: 'front.panel.warrant.combo.juzgado'
			       }),
			       Ext.create('front.ComboProcedureTypes', {
			    	   labelCls: 'label_bold_style',
			    	   store: Ext.create('front.StoreProcedureTypes',{}),
			    	   itemId: 'front.panel.warrant.combo.procedureTypes',
			    	   name: 'PROCEDURE_TYPE_ID',
			    	   colspan: 1,
			    	   labelAlign: 'top',
			    	   labelSeparator: "",
			    	   disabled: false,
			    	   emptyText: front.multilanguage.frontDAPI.warrantForm.procedureType_emptyText[front.language],
			    	   fieldLabel: front.multilanguage.frontDAPI.warrantForm.procedureType[front.language],
			    	   /*Validadores*/
			    	   forceSelection: true,
			    	   allowBlank: false,
			    	   cls: 'front.panel.warrant.combo.tipo_de_procedimiento'
			       }),
			       {
	        			 xtype: 'textfield',
	        			 itemId:'PROCEDURE_NUMBER',
	        			 name: 'PROCEDURE_NUMBER',
	        			 labelCls: 'label_bold_style',
	        			 labelAlign: 'top',
	        			 labelSeparator : "",
	        			 fieldLabel: front.multilanguage.frontDAPI.warrantForm.procedureNumber[front.language],
	        			 hidden: false,
	        			 cls: 'front.panel.warrant.field.numero_de_procedimiento',
        				 /*Validadores*/
	  			    	 allowBlank: false,
	  			    	 maxLength: 16,
	  			    	 enforceMaxLength: true,
        	        	 vtype: 'warrantAlphaNumericValidator',
        	        	 //Funcion para cambiar el validador en caso de que cambie el CSP
        	        	 refreshValidator: function(cspId){
        	        		 if(front.globalVariables.validatorModifier == front.auditVariables.ILC_MODULE){
        	        			 var resCsp =  front.globalVariables.restrictedCsp.split(",");
        	        			 if (front.globalVariables.numericProcedureNumber == 'true' && resCsp.includes(String(cspId)) ){        	        				 
        	        				 //Aplicamos el nuevo validador
        	        				 Ext.apply(this, {vtype: 'warrantNumberValidator'});
        	        				 this.validate();
        	        			 }else{
        	        				 //Restauramos el validador original
        	        				 Ext.apply(this, {vtype: 'warrantAlphaNumericValidator'});
        	        				 this.validate();
        	        			 }
        	        		 }
        	        	 }
	        		 },
	        		 Ext.create('front.ComboCsps', {
	        			 labelCls: 'label_bold_style',
	        			 store: Ext.create('front.StoreCsps.Pagin',{	 
	        				// Se añade este extraParam para el ticket 4844
     	        			proxy: {			        	        	        				
     	        				extraParams:{module_id: warrantPanel.moduleId}	
     	        			}
	        			 }),
	        			 pageSize: 15,
	        			 itemId: 'front.panel.warrant.combo.csp',
	        			 name: 'CSP_ID',
	        			 colspan: 1,
	        			 labelAlign: 'top',
	        			 labelSeparator: "",
	        			 disabled: false,
	        			 emptyText: front.multilanguage.frontDAPI.warrantForm.csp_emptyText[front.language],
	        			 fieldLabel: front.multilanguage.frontDAPI.warrantForm.csp[front.language],
	        			 /*Validadores*/
	        			 forceSelection: true,
	        			 allowBlank: false,
	        			 cls: 'front.panel.warrant.combo.operadora',
	        			 listeners:{
	        					 select: function(combo, records){	        			
	        						 var form = this.up('form');
	        						 var procedureField = form.down('textfield[name=PROCEDURE_NUMBER]');
	        						 procedureField.refreshValidator(combo.getValue());
	        					 },
	        					 change: function(combo, newValue, oldValue){
	        						 var form = this.up('form');
	        						 var procedureField = form.down('textfield[name=PROCEDURE_NUMBER]');
	        						 procedureField.refreshValidator(newValue);
	        					 }
	        				 }
	        		 }),
				      Ext.create('front.ComboLeas', {
				    	  labelCls: 'label_bold_style',
				    	  store: Ext.create('front.StoreLeas',{
	        	    			itemId: '_StoreLeas',
	        	    			proxy:
	        	    			{
	        	    				extraParams : {module: warrantPanel.moduleId, userName: front.globalVariables.userName}
	        	    			}
	        	    		}),
				    	  itemId: 'front.panel.warrant.combo.leas',
				    	  name: 'LEA_ID',
				    	  colspan: 1,
				    	  labelAlign: 'top',
				    	  labelSeparator: "",
				    	  disabled: false,
				    	  emptyText: front.multilanguage.frontDAPI.warrantForm.system_emptyText[front.language],
				    	  fieldLabel: front.multilanguage.frontDAPI.warrantForm.system[front.language],
				    	  /*Validadores*/
				    	  forceSelection: true,
				    	  allowBlank: false,
				    	  cls: 'front.panel.warrant.combo.sistema_de_monitorizacion',
				    	  //al usar este afterrender siempre nos cargar� de inicio el combo de lea, es mejor hacer un .load con lo que buscamos al crear el form
//				    	  listeners:{
////	        	        		afterrender: function(combo, opts){
////	        	        				//if(formMode === front.globalVariables.formModeCreation){
////		        	        				loadLeaComboByUserGroupItemDown(combo);
//////	        	        				}else if(formMode === front.globalVariables.formModeEdit){
//////	        	        					checkComboLeaEditable();
//////	        	        				}
////	        	        		}
//	        	        	}
				      }),
				      Ext.create('front.ComboUserGroups', {
				    	  labelCls: 'label_bold_style',
				    	  store: Ext.create('front.StoreCodGrupo',{
				    		  itemId: 'warrant.StoreLeas',
	        	    			proxy:
	        	    			{
	        	    				extraParams : {module: front.globalVariables.LEAcomboModuleId, userName: front.globalVariables.userName}
	        	    			}
				    	  }),
				    	  itemId: 'front.panel.warrant.combo.group',
				    	  name: 'COD_GRUPO',
				    	  colspan: 2,
				    	  labelAlign: 'top',
				    	  labelSeparator: "",
				    	  disabled: false,
				    	  hidden: !(front.globalVariables.ShowCodGrupoCombo.toLowerCase() == "true"),
				    	  fieldLabel: front.multilanguage.frontDAPI.warrantForm.userGroups[front.language],
				    	  /*Validadores*/
				    	  forceSelection: true,
				    	  allowBlank: false,
				    	  cls: 'front.panel.warrant.combo.grupo',
				    	  listeners:{
	        	        		select: function () {
	        	        			loadLeaIdByCodGrupoComboItemDown(warrantPanel);
	        	        		},
	        	        		afterrender: function(combo, opts){

	        	        			/*Cargamos el forMode definido en el formulario del mandamiento*/
//      	        				var formMode = combo.up('form[itemId=container_attr_panel]').attributes.formMode;
//      	        				//Si el modo de formulario es creacion o edicion.
//      	        				if(formMode === front.globalVariables.formModeCreation){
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
//	        	        			}
      	        			}						        	        		
	        	        	}
				      }),
				      {
				        	xtype: 'datefield',
				        	labelCls: 'label_bold_style',
				        	colspan: 2,
				        	labelAlign: 'top',
				        	itemId: 'front.panel.warrant.field.warrantDocumentDate',
				        	name: 'WARRANT_DOCUMENT_DATE',
				        	labelSeparator: "",
	        	        	startDay: 1,
	        	        	vtype : 'warrantDateValidator',
	        	        	colspan: !ad.actionVariables.MJVerNumRefInt ? 2 : 1,
	        	        	fieldLabel: front.multilanguage.frontDAPI.warrantForm.warrantDate[front.language],
	        	        	allowBlank: false,
	        	        	cls: 'front.panel.warrant.field.fecha_del_mandamiento_judicial',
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
				        	labelCls: 'label_bold_style',
				        	itemId: 'front.panel.warrant.field.warrantIdXml',
				        	name: 'WARRANT_ID_XML',
				        	hidden: true,
				        	editable: false
				        },
				        {
	        	        	xtype: 'numberfield',
	        	        	itemId: 'front.panel.warrant.combo.warrantAttachmentId',
	        	        	name: 'WARRANT_ATTACHMENT_ID',
	        	        	labelSeparator: "",
	        	        	hidden: true,
	        	        	allowBlank: true,
	        	        	cls: 'front.panel.warrant.combo.warrantAttachmentId'
	        	        },
	        	        
	        	        
	        	        
	        	        {
	        	        	xtype: 'textfield',
	        	        	itemId: 'front.panel.warrant.field.numRefInterna',
	        	        	name: 'NUM_REF_INTERNA', 
	        	        	labelSeparator : "",
	        	        	colspan: !ad.actionVariables.MJVerNumRefInt ? 0 : 1,
	        	        	fieldLabel: '<b>N&ordm; de Referencia Interna</b>',
	        	        	vtype: 'refIntWarrantValidator',
	        	        	//controlamos el uso del campo segun la propiedad del fichero de configuracion.
	        	        	allowBlank: !ad.actionVariables.MJVerNumRefInt,
	        	        	hidden: !ad.actionVariables.MJVerNumRefInt,
	        	        	disable: !ad.actionVariables.MJVerNumRefInt,
	        	        	cls: 'front.panel.warrant.field.numero_de_referencia_interna',
	        	        },
	        	        
	        	        
  	        
				        {
	        	        	xtype: 'form',
	        	        	itemId: 'WARRANT_FILE_FORM',
	        	        	colspan: 2,
	        	        	defaults: {
	        	        		// applied to each contained panel
	        	        		labelAlign: 'top'
	        	        	},
	        	        	items: [
	        	        	        //Archivo del Mandamiento Judicial
	        	        	        {
	        	        	        	xtype: 'fieldcontainer',
	        	        	        	labelCls: 'label_bold_style',
	        	        	        	itemId: 'WARRANT_FILE_CONTAINER',
	        	        	        	labelSeparator: "",
	        	        	        	fieldLabel: front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language],
	        	        	        	cls: 'front.panel.warrant.form.warrantFileForm.field.archivo_del_mandamiento',
	        	        	        	layout: {
	        				        		type: 'hbox',
	        	        	        		align: 'stretchmax'
	        				        	},
	        	        	        	
	        	        	        	items: [
	        	        	        	        Ext.create('front.fileField', {
	        	        	        	        	itemId: 'front.panel.warrant.form.warrantFileForm.field.warrantFileName',
	        	        	        	        	name: 'WARRANT_FILENAME',
	        	        	        	        	fieldLabel: '',
	        	        	        	        	allowBlank: false,
	        	        	        	        	flex: 8,
	        	        	        	        	buttonText: 'Seleccione Archivo...',
	        	        	        	        	clearOnSubmit: false,
	        	        	        	        	style: 'margin: 0px 10px 0px 0px',
	        	        	        	        	cls: 'front.panel.warrant.form.warrantFileForm.btn.seleccione_archivo',
	        	        	        	        	listeners: {
	        	        	        	        		change: function(fld, value) {
	        	        	        	        			var newValue = value.substring(value.lastIndexOf("\\") + 1); //Nos quedamos con el nombre del archivo solamente                    		 
															fld.setRawValue(newValue);
															pdfPanel=warrantPanel.up('component[itemId/="warrantWindow"]').down('component[itemId/="PDF.panel"]');

	        	        	        	        			if (value == "") { //En Chrome con el boton cancelar del browse de un archivo se borra el archivo que hubiese cargado
	        	        	        	        				warrantPanel.down('component[itemId/="WARRANT_FILE_CONTAINER"]').setFieldLabel(front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language]);
	        	        	        	        				
	        	        	        	        				warrantPanel.down('component[itemId/="front.panel.warrant.combo.warrantAttachmentId"]').setValue(0);
	        	        	        	        				
	        	        	        	        				if(pdfPanel != null){
	        	        	        	        					resetPDFPanel(pdfPanel);
	        	        	        	        				}
	        	        	        	        			}else if(!validateFileName(newValue)){
	        	        	        	        				clearFileUploadItemDown(warrantPanel);
	        	        	        	        				warrantPanel.down('component[itemId/="WARRANT_FILE_CONTAINER"]').setFieldLabel(front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language]);
	        	        	        	        				warrantPanel.down('component[itemId/="front.panel.warrant.combo.warrantAttachmentId"]').setValue(0);
	        	        	        	        				if(pdfPanel != null){
	        	        	        	        					resetPDFPanel(pdfPanel);
	        	        	        	        				}
	        	        	        	        				var title = 'ALERTA';
	        		                    						var msgInfo =  'No puede a&ntilde;adir un Archivo del Mandamiento que incluya puntos o espacios en su nombre';
	        		                    						var windInfo = createWindowInfo(title, msgInfo,  warrantPanel.id, front.globalVariables.WARNING);
	        		                    						windInfo.show();
	        		                    						
	        		                    						warrantPanel.down('component[itemId/="WARRANT_FILE_FORM"]').getForm().isValid();
	        	        	        	        			} else {
	        	        	        	        				loadWarrantFileWarrantFormItemDown(warrantPanel);
	        	        	        	        			}
	        	        	        	        		}
	        	        	        	        	}

	        	        	        	        }), {
	        	        	        	        	xtype: 'button',
	        	        	        	        	labelCls: 'label_bold_style',
	        	        	        	        	itemId: 'resetWarrantFileButtonId',
	        	        	        	        	text: 'Resetear Archivo',
	        	        	        	        	flex: 2,
	        	        	        	        	style: 'margin: 0px 0px 0px 10px',
	        	        	        	        	cls: 'front.panel.warrant.form.warrantFileForm.btn.resetear_archivo',
	        	        	        	        	handler: function() {
	        	        	        	        		clearFileUploadItemDown(warrantPanel);
	        	        	        	        		warrantPanel.down('component[itemId/="front.panel.warrant.combo.warrantAttachmentId"]').setValue(0);
	        	        	        	        		warrantPanel.down('component[itemId/="WARRANT_FILE_CONTAINER"]').setFieldLabel(front.multilanguage.frontDAPI.warrantForm.warrantAttachment[front.language]);
	        	        	        	        		if(pdfPanel != null){
    	        	        	        					resetPDFPanel(pdfPanel);
    	        	        	        				}
	        	        	        	        	}
	        	        	        	        }
	        	        	        	        ]
	        	        	        }
	        	        	        ]
	        	        },
	        		 
			       
	 	]
	}]
		});
		warrantPanel.callParent([arguments]);
	}


});