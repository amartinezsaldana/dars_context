/**
 * Formulario de rechazo de incidencia
 */
Ext.define('Ext.form.rejectInc', {
	extend: 'Ext.form.Panel',
	initComponent: function() {
		var rejectForm = this;
		Ext.apply(rejectForm, {
			itemId: 'sgi.subForm.attach.reject',
			layout:{
				type: 'table',
				columns: 2,
				tdAttrs: { style: 'padding: 0 10px;' }
			},
			defaults: {
				labelAlign: 'top',
				width: '100%',
				labelCls: 'label_bold_style'
			},
			items: [
			        {
			        	xtype: 'customFieldDate',
			        	colspan: 1,
			        	labelAlign: 'top',
			        	itemId: rejectForm.itemId+'.field.date.reject',
			        	name: 'INC_REJECT_DATE',
			        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incDate_reject[front.language],
			        	//Limitamos la fecha de creacion de la incidencia al dia actual
			        	maxValue: new Date(),
			        	//propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	submitValue : false
			        },
			        {
			        	xtype: 'customFieldTime',
			        	colspan: 1,
			        	labelAlign: 'top',
			        	itemId: rejectForm.itemId+'.field.hour.reject',
			        	name: 'INC_REJECT_HOUR',
			        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incHour_reject[front.language],
			        	//propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	submitValue : false
			        },
			        {
			        	xtype: 'customTextArea',
			        	colspan: 2,
			        	itemId: rejectForm.itemId+'.field.rejectTextArea',
			        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.rejectTxtArea[front.language],
			        	emptyText: front.multilanguage.sgi.incidenceForm.fields.rejectTxtArea_emptyText[front.language],
			        	name: 'INC_REJECT_COMMENTS',
			        	//propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	submitValue : false
			        }
			        ,
			        Ext.create('front.fileField', {
			        	itemId:  rejectForm.itemId+'.field.rejectFile',
			        	name: 'INC_REJECT_FILE',
			        	labelAlign: 'top',
			        	labelCls: 'label_bold_style',
			        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.updloadRejectAttach_label[front.language],
			        	colspan: 1,
			        	buttonText: front.multilanguage.sgi.incidenceForm.fields.updloadRejectAttach_button[front.language],
			        	clearOnSubmit: false,
			        	listeners: {
			        		change: function(fld, value) {
			        			fld.setRawValue(getFileNameValue(value));
			        			if (value == "") { 
			        				//En Chrome con el boton cancelar del browse de un archivo se borra el archivo que hubiese cargado
			        				var hiddenField = rejectForm.down('component[itemId/=".field.rejectAttachId"]');
			        				hiddenField.setValue(0);
			        			} else {			        				
			        				//Comprobamos que la longitud del fichero sea válida.
			        				if(IsValidFileSize(fld, front.globalVariables.maxFileSize)){
			        					var hiddenField = rejectForm.down('component[itemId/=".field.rejectAttachId"]');
			        					updloadAttachment(rejectForm, hiddenField, fld);
			        				}else{

			        					var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			        					var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_maxLength_error[front.language];
			        					createMsgWindow(title, msgError ,rejectForm.id, front.windowsType.error);
			        				}
			        			}
			        		}
			        	}
			        })
			        //Boton de descarga de ficheros
			        , {
			        	xtype: 'button',
			        	colspan: 1,
			        	scale: 'small',
			        	width: '35%',
			        	style: 'margin: 15px 0px 0px 0px',
			        	disabled: true,
			        	text: front.multilanguage.sgi.incidenceForm.buttons.download_text[front.language],
			        	itemId: rejectForm.itemId+'.button.download.rejectAttach',
			        	handler : function(){
			        		var hiddenField = rejectForm.down('component[itemId/=".field.rejectAttachId"]');
			        		downloadAttachment(hiddenField.getValue());
			        	}
			        }
			        ,
			        {
			        	xtype: 'numberfield',
			        	colspan: 1,
			        	itemId: rejectForm.itemId+'.field.rejectAttachId',
			        	name: 'INC_REJECT_ATTACH_ID',
			        	mouseWheelEnabled:false,
			        	allowBlank: true,
			        	editable: false,
			        	//propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	submitValue : false,
			        	hidden: true
			        }
			        ]
		});
		rejectForm.callParent([arguments]);
	}
});

/**
 * Formulario de cierre de una incidencia
 */
Ext.define('Ext.form.closeInc', {
	extend: 'Ext.form.Panel',
	initComponent: function() {
		var closeForm = this;
		Ext.apply(closeForm, {
			itemId: 'sgi.subForm.attach.close',
			layout:{
				type: 'table',
				columns: 2,
				tdAttrs: { style: 'padding: 0 10px;' }
			},
			defaults: {
				labelAlign: 'top',
				width: '100%',
				labelCls: 'label_bold_style'
			},items:[
			         {
			        	 xtype: 'customFieldDate',
			        	 colspan: 1,
			        	 itemId: closeForm.itemId+'.field.date.close',
			        	 name: 'INC_CLOSE_DATE',
			        	 fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incDate_close[front.language],
			        	 //Limitamos la fecha de creacion de la incidencia al dia actual
			        	 maxValue: new Date(),
			        	 //propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	 submitValue : false
			         },
			         {
			        	 xtype: 'customFieldTime',
			        	 colspan: 1,
			        	 itemId: closeForm.itemId+'.field.hour.close',
			        	 name: 'INC_CLOSE_HOUR',
			        	 fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incHour_close[front.language],
			        	 //propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	 submitValue : false
			         },
			         {
			        	 xtype: 'customTextArea',
			        	 colspan: 2,
			        	 itemId: closeForm.itemId+'.field.closeTextArea',
			        	 fieldLabel: front.multilanguage.sgi.incidenceForm.fields.closeTxtArea[front.language],
			        	 emptyText: front.multilanguage.sgi.incidenceForm.fields.closeTxtArea_emptyText[front.language],
			        	 name: 'INC_CLOSE_COMMENTS',
			        	 //propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	 submitValue : false
			         },
			         Ext.create('front.fileField', {
			        	 itemId:  closeForm.itemId+'.field.closeFile',
			        	 name: 'INC_CLOSE_FILE',
			        	 labelCls: 'label_bold_style',
			        	 labelAlign: 'top',
			        	 fieldLabel: front.multilanguage.sgi.incidenceForm.fields.uploadCloseAttach_label[front.language],
			        	 colspan: 1,
			        	 buttonText: front.multilanguage.sgi.incidenceForm.fields.uploadCloseAttach_button[front.language],
			        	 clearOnSubmit: false,
			        	 listeners: {
			        		 change: function(fld, value) {
			        			 fld.setRawValue(getFileNameValue(value));
			        			 if (value == "") {
			        				 //En Chrome con el boton cancelar del browse de un archivo se borra el archivo que hubiese cargado
			        				 var hiddenField = closeForm.down('component[itemId/=".field.closeAttachId"]');
			        				 hiddenField.setValue(0);
			        			 } else {
			        				 //Comprobamos que la longitud del fichero sea válida.
			        				 if(IsValidFileSize(fld, front.globalVariables.maxFileSize)){
			        					 var hiddenField = closeForm.down('component[itemId/=".field.closeAttachId"]');
			        					 updloadAttachment(closeForm, hiddenField, fld);
			        				 }else{
			        					 //--mostrar error
			        					 var title = front.multilanguage.sgi.messages.windowText.title_error[front.language];
			        					 var msgError = front.multilanguage.sgi.messages.windowText.msg_attach_maxLength_error[front.language];
			        					 createMsgWindow(title, msgError ,closeForm.id, front.windowsType.error);
			        				 }
			        			 }
			        		 }
			        	 }
			         })
			         //Boton de descarga de ficheros
			         , {
			        	 xtype: 'button',
			        	 colspan: 1,
			        	 scale: 'small',
			        	 width: '35%',
			        	 style: 'margin: 15px 0px 0px 0px',
			        	 disabled: true,
			        	 text: front.multilanguage.sgi.incidenceForm.buttons.download_text[front.language],
			        	 itemId: closeForm.itemId+'.button.download.closeAttach',
			        	 handler : function(){
			        		 var hiddenField = closeForm.down('component[itemId/=".field.closeAttachId"]');
			        		 downloadAttachment(hiddenField.getValue());
			        	 }
			         }
			         ,
			         {
			        	 xtype: 'numberfield',
			        	 colspan: 1,
			        	 itemId: closeForm.itemId+'.field.closeAttachId',
			        	 name: 'INC_CLOSE_ATTACH_ID',
			        	 mouseWheelEnabled:false,
			        	 allowBlank: true,
			        	 editable: false,
			        	 //propiedad para no tener en cuenta este campo al realizar el submit del formulario.
			        	 submitValue : false,
			        	 hidden: true
			         }
			         ]
		});
		closeForm.callParent([arguments]);
	}
});
/**
 * Formulario para creacion de incidencias en el sistema.
 */
Ext.define('sgi.mainForm', {
	extend: 'Ext.form.Panel',

	initComponent: function() {
		var incForm = this;
		var itemIdString = 'sgi.form.inc';
		Ext.apply(incForm, {
			autoScroll: true,
			bodyPadding: '10%',
			collapsible: false,
			/**Atributos adicionales a definir para usar segun corresponda. Estos atributos no estan en la documentacion de EXTJs
			 * ya que seran definidos por el programador*/
			customFormAttr:{
				formMode: '',
				incTypeParam: 0,
				itemLoadId: 0
			},
			defaults: {
				labelAlign: 'top'
			},
			title: '',
			itemId: itemIdString,
			width: '100%',
			items: [
			        {
			        	xtype: 'customFieldset',
			        	itemId: itemIdString+'.fieldset.userData',
			        	width: '100%',
			        	padding: '10px',
			        	title:  front.multilanguage.sgi.incidenceForm.fieldSets.datosUser[front.language],
			        	layout:{
			        		type: 'table',
			        		columns: 2,
			        		tdAttrs: { style: 'padding: 0 10px;' }
			        	},
			        	defaults: {
			        		labelAlign: 'top',
			        		width: '100%',
			        		labelCls: 'label_bold_style'
			        	},
			        	items: [
			        	        Ext.create('front.ComboUserGroups', {
			        	        	store:  Ext.create('front.StoreCodGrupo', {
			        	    			pageSize: 10,
			        	    			proxy:
			        	    			{
			        	    				//extraParams : {userName: front.globalVariables.userName, codGrupo: front.globalVariables.codGrupo}
			        	    				extraParams : {userName: front.globalVariables.userName}
			        	    			}
			        	        	}),
        	        	        	pageSize: 10,
			        	        	itemId: itemIdString+'.field.codGrupo',
			        	        	name: 'CREATION_COD_GRUPO',
			        	        	labelSeparator: "",
			        	        	disabled: false,
			        	        	colspan: 1,
			        	        	emptyText: 'Seleccione un Grupo..',
			        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.codGrupo[front.language],
			        	        	allowBlank: false,
			        	        	editable: false,
			        	        	readOnly: true,
			        	        	labelCls: 'label_bold_style',
			        	        	listeners:{
			        	        		afterrender: function(combo, opts){
			        	        			var form = combo.up('form');
			        	        			//Recarga del combo Grupo solo en la creacion de una Incidencia.
			        	        			if("view" == form.getFormMode()){			        	        				
			        	        				combo.getStore().load({
			        	        					params:{
			        	        						'userName': front.globalVariables.userName,
			        	        						'codGrupo': front.globalVariables.codGrupo
			        	        					},
			        	        					callback : function(records, options, success) {
			        	        						//var form = combo.up('form');
			        	        						//if("view" != form.getFormMode()){
			        	        							combo.setValue(front.globalVariables.codGrupo);
			        	        						//}
			        	        					}
			        	        				});
			        	        			}
		        	        			}						        	        		
			        	        	}
			        	        }),
			        	        {
			        	        	xtype: 'textfield',
			        	        	itemId: itemIdString+'.field.codUser',
			        	        	name: 'CREATION_USER_CODE',
			        	        	value: front.globalVariables.userName,
			        	        	editable: false,
			        	        	readOnly: true,
			        	        	labelSeparator: "",
			        	        	colspan: 1,
			        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.codUser[front.language],
			        	        	/*Validadores*/
			        	        	allowBlank: false,
			        	        	allowOnlyWhitespace: false,
			        	        	maxLength: 255,
			        	        	enforceMaxLength: true
			        	        },
			        	        {
			        	        	xtype: 'textfield',
			        	        	itemId: itemIdString+'.field.contactPhone',
			        	        	name: 'PHONE_NUMBER',
			        	        	labelSeparator: "",
			        	        	colspan: 1,
			        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.contactPhone[front.language],
			        	        	/*Validadores*/
			        	        	allowBlank: false,
			        	        	allowOnlyWhitespace: false,
			        	        	vtype: 'numTelValidatorSgi',
			        	        	maxLength: 15,
			        	        	enforceMaxLength: true
			        	        },
			        	        {
			        	        	xtype: 'textfield',
			        	        	itemId: itemIdString+'.field.contactMail',
			        	        	name: 'EMAIL',
			        	        	labelSeparator: "",
			        	        	colspan: 1,
			        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.contactMail[front.language],
			        	        	/*Validadores*/
			        	        	allowBlank: false,
			        	        	allowOnlyWhitespace: false,
			        	        	vtype: 'email',
			        	        	maxLength: 255,
			        	        	enforceMaxLength: true
			        	        }
			        	        ]
			        },
			        {
			        	xtype: 'customFieldset',
			        	itemId: itemIdString+'.fieldset.incData',
			        	width: '100%',
			        	padding: '10px',
			        	title: front.multilanguage.sgi.incidenceForm.fieldSets.datosInc[front.language],
			        	layout: 'fit',
			        	defaults: {
			        		labelAlign: 'top'
			        	},
			        	items: [
			        	        Ext.create('Ext.panel.Panel',{
			        	        	itemId: itemIdString+'.panel.field.common',
			        	        	layout:{
			        	        		type: 'table',
			        	        		columns: 2,
			        	        		tdAttrs: { style: 'padding: 0 10px;' }
			        	        	},
			        	        	defaults: {
			        	        		labelAlign: 'top',
			        	        		width: '100%',
			        	        		labelCls: 'label_bold_style'
			        	        	},
			        	        	items: [
			        	        	        {
			        	        	        	xtype: 'customFieldDate',
			        	        	        	colspan: 1,
			        	        	        	labelAlign: 'top',
			        	        	        	itemId: itemIdString+'.field.date',
			        	        	        	name: 'CREATION_DATE',
			        	        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incDate[front.language],
			        	        	        	//Limitamos la fecha de creacion de la incidencia al dia actual
			        	        	        	maxValue: new Date(),
			        	        	        	//El campo permanecerá oculto salvo que nos encontremos en modo vista u edicion
			        	        	        	hidden: true,
			        	        	        	readOnly: true,
			        	        	        	editable: false
			        	        	        },
			        	        	        {
			        	        	        	xtype: 'customFieldTime',
			        	        	        	colspan: 1,
			        	        	        	labelAlign: 'top',
			        	        	        	itemId: itemIdString+'.field.hour',
			        	        	        	name: 'CREATION_HOUR',
			        	        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incHour[front.language],
			        	        	        	//El campo permanecerá oculto salvo que nos encontremos en modo vista u edicion
			        	        	        	hidden: true,
			        	        	        	readOnly: true,
			        	        	        	editable: false
			        	        	        },

			        	        	        Ext.create('front.sgi.incTypeCombo', {
			        	        	        	store: Ext.create('front.sgi.store.IncTypes',{}),
			        	        	        	itemId: itemIdString+'.field.incType',
			        	        	        	name: 'INC_TYPE_ID',
			        	        	        	colspan: 1,
			        	        	        	labelCls: 'label_bold_style',
			        	        	        	labelSeparator: "",
			        	        	        	disabled: false,
			        	        	        	emptyText: 'Seleccione el Tipo de Incidencia..',
			        	        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incType[front.language] ,
			        	        	        	valueNotFoundText: 'No se han encontrado datos',
			        	        	        	/*Validadores*/
			        	        	        	forceSelection: true,
			        	        	        	allowBlank: false,
			        	        	        	listeners: {
			        	        	        		select: function(fld){
			        	        	        			loadFieldsByIncType(incForm, fld.getValue());
			        	        	        		}
//			        	        	        change: function(fld){
//			        	        	        if(Ext.isNumeric(fld.getValue()) && !Ext.isNumeric(fld.getRawValue())){
//			        	        	        loadFieldsByIncType(incForm, fld.getValue());
//			        	        	        }
//			        	        	        }
			        	        	        	}
			        	        	        }),
			        	        	        Ext.create('front.sgi.incStatusCombo', {
			        	        	        	store: Ext.create('front.sgi.store.IncStatus',{}),
			        	        	        	itemId: itemIdString+'.field.incState',
			        	        	        	name: 'STATE_ID',
			        	        	        	colspan: 1,
			        	        	        	labelCls: 'label_bold_style',
			        	        	        	labelSeparator: "",
			        	        	        	disabled: false,			        	        	        	
			        	        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.incState[front.language],
			        	        	        	/*Validadores*/
			        	        	        	forceSelection: true,
			        	        	        	allowBlank: true,
			        	        	        	//configuracion de lectura del campo
			        	        	        	editable: false,
			        	        	        	readOnly: true,
			        	        	        	//hidden: true
			        	        	        })
			        	        	        ]
			        	        }),

			        	        /*Componente que usaremos para sustituirlo por los campos en funcion del tipo de incidencia*/
			        	        {
			        	        	xtype: 'splitter',
			        	        	disabled: true,
			        	        	hidden: true,
			        	        	itemId: itemIdString+'.field.dummy'
			        	        },	
			        	        //CAMPO RESUMEN
			        	        {
			        	        	xtype: 'textfield',
			        	        	labelCls: 'label_bold_style',
			        	        	itemId: itemIdString+'.field.summaryTextArea',
			        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.txtArea_short_desc[front.language],
			        	        	emptyText: front.multilanguage.sgi.incidenceForm.fields.txtArea_short_desc_emptyText[front.language] ,
			        	        	name: 'SHORT_DESC',
			        	        	margin: '0 10px 10px 10px',
			        	        	grow: true,
			        	        	labelSeparator: "",
			        	        	//Validadores
			        	        	maxLength: 100,
			        	        	enforceMaxLength: true,
			        	        	allowBlank: false,
			        	        	maxHeight: 250
			        	        },
			        	        //DATOS ADICIONALES
			        	        {
			        	        	xtype: 'customTextArea',
			        	        	labelCls: 'label_bold_style',
			        	        	itemId: itemIdString+'.field.commentTextArea',
			        	        	fieldLabel: front.multilanguage.sgi.incidenceForm.fields.newTxtArea[front.language],
			        	        	emptyText: front.multilanguage.sgi.incidenceForm.fields.newTxtArea_emptyText[front.language] ,
			        	        	//name: 'INC_COMMENTS',
			        	        	name: 'INC_COMMENTS',
			        	        	margin: '0 10px 10px 10px'
			        	        },

			        	        /**Grid de adjuntos de la incidencia*/
			        	        {xtype: 'customGridAttach'}

			        	        /**Definicion de campos ocultos para datos de la incidencia*/
			        	        ,
			        	        {
			        	        	xtype: 'numberfield',
			        	        	itemId: '.field.incPkId',
			        	        	name: 'INC_PK_ID',
			        	        	labelSeparator: "",
			        	        	colspan: 1,
			        	        	hidden: true,
			        	        	allowBlank: true,
			        	        	mouseWheelEnabled:false
			        	        }
			        	        ,
			        	        {
			        	        	xtype: 'textfield',
			        	        	itemId: '.field.referenceNumber',
			        	        	name: 'REFERENCE_NUMBER',
			        	        	labelSeparator: "",
			        	        	colspan: 1,
			        	        	hidden: true,
			        	        	allowBlank: true
			        	        }
			        	        ]

			        },

			        {
			        	xtype: 'customFieldset',
			        	hidden: true,
			        	itemId: itemIdString+'.fieldset.incReject',
			        	width: '100%',
			        	padding: '10px',
			        	title: front.multilanguage.sgi.incidenceForm.fieldSets.datosRechazo[front.language],
			        	layout: 'fit',
			        	items:[
			        	       Ext.create('Ext.form.rejectInc',{})
			        	       ]
			        },
			        {
			        	xtype: 'customFieldset',
			        	hidden: true,
			        	itemId: itemIdString+'.fieldset.incClose',
			        	width: '100%',
			        	padding: '10px',
			        	title: front.multilanguage.sgi.incidenceForm.fieldSets.datosCierre[front.language],			        	
			        	layout: 'fit',
			        	items:[
			        	       Ext.create('Ext.form.closeInc',{})
			        	       ]
			        }
			        ]
			, 
			buttons: [
			          {
			        	  xtype: 'frontButton',
			        	  text: front.multilanguage.sgi.incidenceForm.buttons.createInc_text[front.language],
			        	  hidden: false,
			        	  itemId: itemIdString+'.button.create',
			        	  formBind: true,
			        	  handler : function(button){
			        		  var attachGrid = incForm.down('component[itemId="sgi.form.inc.grid.data.attachment"]');
			        		  createTicket(incForm, attachGrid);
			        	  }
			          },
			          {
			        	  xtype: 'frontButton',
			        	  text: front.multilanguage.sgi.incidenceForm.buttons.processInc_text[front.language],
			        	  hidden: true,
			        	  itemId: itemIdString+'.button.process',
			        	  handler : function(button){
			        		  var incPkId = incForm.down('component[itemId=".field.incPkId"]').getValue();
			        		  /*Declaramos la funcion usando una funcion auxiliar anonima, de modo que podamos ejecutar la funcion
			        		   * deseada en el callback del checkEditingUser con sus parametros ya definidos.*/
			        		  var auxfunc = function(){sgi.processInc(incPkId, incForm);};
			        		  checkEditingUser(incForm, incPkId, auxfunc);
			        	  }
			          },
			          {
			        	  xtype: 'frontButton',
			        	  text: front.multilanguage.sgi.incidenceForm.buttons.editInc_text[front.language],
			        	  hidden: true,
			        	  itemId: itemIdString+'.button.edit',
			        	  handler : function(button){
			        		  //Identificador de la incidencia
			        		  var incPkId = incForm.down('component[itemId=".field.incPkId"]').getValue();
			        		  //Comprobamos si algun usuario esta editando la incidencia.
			        		  var auxFunc = function(){ unlockUpdate(incForm); };
			        		  checkEditingUser(incForm, incPkId, auxFunc);

			        	  }
			          },
			          /*Boton para confirmar la edición*/
			          {
			        	  xtype: 'frontButton',
			        	  text: front.multilanguage.sgi.incidenceForm.buttons.confirm_editInc_text[front.language],
			        	  hidden: true,
			        	  itemId: itemIdString+'.button.confirm.edit',
			        	  formBind: true,
			        	  handler : function(button){
			        		  //Aceptar los cambios realizados
			        		  /*En este caso no es necesario comprobar el editing user, por que se ha comprobado antes de habilitar el boton.*/
			        		  updateTicket(incForm);
			        	  }
			          },
			          {
			        	  xtype: 'frontButton',
			        	  text: front.multilanguage.sgi.incidenceForm.buttons.rejectInc_text[front.language],
			        	  hidden: true,
			        	  itemId: itemIdString+'.button.reject',
			        	  handler : function(button){
			        		  var incPkId = incForm.down('component[itemId=".field.incPkId"]').getValue();
			        		  /*Declaramos la funcion usando una funcion auxiliar anonima, de modo que podamos ejecutar la funcion
			        		   * deseada en el callback del checkEditingUser con sus parametros ya definidos.*/
			        		  var auxfunc = function(){sgi.openRejectWin(incForm);};
			        		  //Enmascaramos el formulario para que no se pueda clicar sobre el mientras se abre la ventana
			        		  incForm.up('window').mask();
			        		  checkEditingUser(incForm, incPkId, auxfunc);
			        	  }
			          },
			          {
			        	  xtype: 'frontButton',
			        	  text: front.multilanguage.sgi.incidenceForm.buttons.closeInc_text[front.language],
			        	  hidden: true,
			        	  itemId: itemIdString+'.button.close',
			        	  handler : function(){
			        		  var incPkId = incForm.down('component[itemId=".field.incPkId"]').getValue();
			        		  /*Declaramos la funcion usando una funcion auxiliar anonima, de modo que podamos ejecutar la funcion
			        		   * deseada en el callback del checkEditingUser con sus parametros ya definidos.*/
			        		  var auxfunc = function(){sgi.openCloseWin(incForm);};
			        		  //Enmascaramos el formulario para que no se pueda clicar sobre el mientras se abre la ventana
			        		  incForm.up('window').mask();
			        		  checkEditingUser(incForm, incPkId, auxfunc);
			        	  }
			          }
			          ],
			          /**Funciones custom para administrar el modo del formulario.*/
			          setFormMode: function(formMode){
			        	  this.customFormAttr.formMode = formMode;
			        	  /*Procesamos el formMode para precargar la configuracion del formulario.*/
			        	  sgi.processFormMode(incForm);
			          },
			          getFormMode: function(){
			        	  return this.customFormAttr.formMode; 
			          },
			          setIncTypeParam: function(incTypeParam){
			        	  this.customFormAttr.incTypeParam = incTypeParam;
			          },
			          getIncTypeParam: function(){
			        	  return this.customFormAttr.incTypeParam;
			          },
			          setItemToLoadId: function(itemLoadId){
			        	  this.customFormAttr.itemLoadId = itemLoadId;
			          },
			          getItemToLoadId: function(){
			        	  return this.customFormAttr.itemLoadId;
			          },
			          listeners: {
			        	  //afterrender : function(thisForm){
			        	  beforerender : function(thisForm){
			        		  /* Si en el formulario pasamos como parametro el valor del tipo de incidencia cargaremos 
			        		  el formulario, en otro caso, no cargaremos nada*/
			        		  initializeForm(thisForm);
			        	  },
			        	  /*Al destruir el formulario por cerrar el elemento padre que lo contiene por ejemplo
			        	   * restauraremos el edit_user de la incidencia a vacio.*/
			        	  beforedestroy: function(thisForm){
			        		  var incPkId = thisForm.down('component[itemId=".field.incPkId"]').getValue();
			        		  //Comprobamos si algun usuario esta editando la incidencia.
			        		  releaseLockUser(incForm, incPkId);
			        	  }
			          }
		});
		incForm.callParent([arguments]);
	}
});