/**
 * Definicion de la ventana de Informacion Adicional para el modulo de CD
 */

Ext.define('front.additionalInfoForm', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var additionalInfo = this;
		Ext.apply(additionalInfo, {
			fieldDefaults: {
				labelAlign: 'top'
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: '10%',
			items: [
					{  
						 //Se ha creado un formulario aparte con el filefield para evitar que se envie dicho campo junto con el resto del formulario
						 xtype: 'customFieldset',
						 id: additionalInfo.id+'_attachmentsFieldset',
						 title: 'Datos Adicionales a la Petici&oacute;n',
						 items: [
							         {
							        	 xtype:'form',
							        	 id: additionalInfo.id+'_formAdditionalAttachment',
							        	 items:[
							        	        {
							        	        	xtype: 'fieldcontainer', 
							        	        	id: additionalInfo.id+'_additionalAttachmentFieldContainer',
							        	        	fieldLabel: '<b>Archivo Adjunto</b>',
							        	        	labelSeparator : "",
							        	        	layout: 'hbox',
							        	        	anchor: '85%',
							        	        	emptyText: "Seleccione un Archivo Adjunto adicional...",
							        	        	items: [
									   	        	        Ext.create('front.fileField',{
									   	        	        	flex: 1,
									   	        	        	id: additionalInfo.id+'_additionalFile',
									   	        	        	name: 'additionalFile',
									   	        	        	fieldLabel: '',
									   	        	        	//allowBlank: false,
									   	        	        	allowBlank: true,
									   	        	        	buttonText: 'Seleccione Archivo...',
									   	        	        	clearOnSubmit: false,
									   	        	        	listeners: {
									   	        	        		change: function(fld, value) 
									   	        	        		{
									   	        	        			var newValue = value.substring(value.lastIndexOf("\\")+1);    //Nos quedamos con el nombre del archivo solamente      
																		fld.setRawValue(newValue);
									
									   	        	        			if(value == ""){
									   	        	        				Ext.getCmp(additionalInfo.id+'_additionalAttachmentId').setValue(0);
									   	        	        				Ext.getCmp(additionalInfo.id+'_downloadAdditionalFile').setDisabled(true);
									   	        	        			}else if(!validateFileName(newValue)){
											        	        			clearFileUpload("additionalFile",additionalInfo.id);	
											        	        			Ext.getCmp(additionalInfo.id+'_additionalAttachmentFieldContainer').setFieldLabel('<b>Archivo Adjunto</b>');
									   	        	        				Ext.getCmp(additionalInfo.id+'_additionalAttachmentId').setValue(0);
											        	        			var title = 'ALERTA';
				        		                    						var msgInfo =  'No puede a&ntilde;adir un Archivo Adjunto que incluya puntos o espacios en su nombre';
				        		                    						var windInfo = createWindowInfo(title, msgInfo,  additionalInfo.id, front.globalVariables.WARNING);
				        		                    						windInfo.show();
				        	        	        	        			}	
									   	        	        			else{
									   	        	        				loadAdditionalFile(additionalInfo.id);
									   	        	        			}	
									   	        	        		}
									   	        	        	}
									   	        	        }),	  
									        	        	{
									        	        		xtype: 'splitter',
									        	        		disabled: true			            	
									        	        	},									        	        	
									        	        	{
									        	        		xtype:'button',
									        	        		id: additionalInfo.id+'resetAttachmentId',
									        	        		text: 'Resetear Archivo',
									        	        		flex: 0.35,
									        	        		handler: function() {
									        	        			Ext.getCmp(additionalInfo.id+'_downloadAdditionalFile').setDisabled(true);
									        	        			clearFileUpload("additionalFile",additionalInfo.id);	
							   	        	        				Ext.getCmp(additionalInfo.id+'_additionalAttachmentId').setValue(0);
									        	        			Ext.getCmp(additionalInfo.id+'_additionalAttachmentFieldContainer').setFieldLabel('<b>Archivo Adjunto</b>');
									        	        			additionalInfo.isValid();
									        	        		}
									        	        	},
									        	        	{
									        	        		xtype: 'splitter',
									        	        		disabled: true			            	
									        	        	},
									        	        	{
									        	        		xtype:'button',
									        	        		id: additionalInfo.id+'_downloadAdditionalFile',
									        	        		text: 'Descargar Archivo',
									        	        		disabled: true,
									        	        		flex: 0.35,
									        	        		handler: function() {
									        	        			var additionalAttachmentId = Ext.getCmp(additionalInfo.id+'_additionalAttachmentId').getValue();
									        	        			downloadAdditionalAttachment(additionalInfo.id, additionalAttachmentId);
									        	        		}
									        	        	}
							        	        ]
							        	     }	        
							        	  ]
							         },
							         {  
							        	 //Se ha creado un formulario aparte que hay que aNadir al principal antes de guardar la peticion
							        	 xtype: "form",
							        	 id: additionalInfo.id+"_formCommentsId",
							        	 items: [{
							        		 xtype: 'textareafield',
							        		 id: additionalInfo.id+'_commentstextarea',
							        		 grow: true,
							        		 labelSeparator: "",
							        		 fieldLabel: '<b>Comentario para la Operadora</b>',
							        		 emptyText: "Introduzca un comentario adicional...",
							        		 name: 'COMMENTS',
							        		 maxLength: 500,
							        		 enforceMaxLength: true,
							        		 anchor: '100%',
							        		 allowBlank: true,
							        		 /*Si el usuario es administrador mostramos el campo*/
							        		 hidden: !canSendComentToCsp(front.auditVariables.CD_MODULE),
							        		 disable: !canSendComentToCsp(front.auditVariables.CD_MODULE),
							        	 },
							        	 {
							        		 xtype: 'textareafield',
							        		 id: additionalInfo.id+'_commentstextareaToAdmin',
							        		 grow: true,
							        		 labelSeparator: "",
							        		 fieldLabel: '<b>Comentario para el Administrador</b>',
							        		 emptyText: "Introduzca un comentario adicional...",
							        		 name: 'COMMENTS_TO_ADMIN',
							        		 maxLength: 500,
							        		 enforceMaxLength: true,
							        		 anchor: '100%',
							        		 allowBlank: true,
							        		 hidden: !canSendComentToAdmin(front.auditVariables.CD_MODULE),
							        		 disable: !canSendComentToAdmin(front.auditVariables.CD_MODULE)
							        	 },
							        	 {
						        			 xtype: 'numberfield',
						        			 id: additionalInfo.id+'_additionalAttachmentId',
						        			 name: 'ADDITIONAL_ATTACHMENT_ID',
						        			 labelSeparator : "",
						        			 hidden: true,
						        			 allowBlank: true
						        		 }
							        	 ]
							         }
							   ]		        
						}
			        
			        ]
			  
		});
		additionalInfo.callParent(arguments);
	}
});

/**
 * Panel de Informacion Adicional para el modulo de HI1
 */
Ext.define('front.hi1AdditionalInfoForm', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var additionalInfo = this;
		Ext.apply(additionalInfo, {
			fieldDefaults: {
				labelAlign: 'top'
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: '10%',
			items: [
					{  
						 //Se ha creado un formulario aparte con el filefield para evitar que se envie dicho campo junto con el resto del formulario
						 xtype: 'customFieldset',
						 id: additionalInfo.id+'_attachmentsFieldset',
						 title: 'Datos Adicionales a la Petici&oacute;n',
						 items: [							         
							         {  
							        	 //Se ha creado un formulario aparte que hay que aNadir al principal antes de guardar la peticion
							        	 xtype: "form",
							        	 id: additionalInfo.id+"_formCommentsId",
							        	 items: [{
							        		 xtype: 'textareafield',
							        		 id: additionalInfo.id+'_commentstextarea',
							        		 grow: true,
							        		 labelSeparator: "",
							        		 fieldLabel: '<b>Comentario para la Operadora</b>',
							        		 emptyText: "Introduzca un comentario adicional...",
							        		 name: 'COMMENTS',
							        		 maxLength: 500,
							        		 enforceMaxLength: true,
							        		 anchor: '100%',
							        		 allowBlank: true,
							        		 /*Si el usuario es administrador mostramos el campo*/
							        		 hidden: !canSendComentToCsp(front.auditVariables.ILC_MODULE),
							        	 },
							        	 {
							        		 xtype: 'textareafield',
							        		 id: additionalInfo.id+'_commentstextareaToAdmin',
							        		 grow: true,
							        		 labelSeparator: "",
							        		 fieldLabel: '<b>Comentario para el administrador</b>',
							        		 emptyText: "Introduzca un comentario adicional...",
							        		 name: 'COMMENTS_TO_ADMIN',
							        		 maxLength: 500,
							        		 enforceMaxLength: true,
							        		 anchor: '100%',
							        		 allowBlank: true,
							        		 hidden: !canSendComentToAdmin(front.auditVariables.ILC_MODULE),
							        		 readOnly: !canSendComentToAdmin(front.auditVariables.ILC_MODULE)
							        	 }
							       ]
							 }
						]		        
					}
			        
			 ]
			  
		});
		additionalInfo.callParent(arguments);
	}
});

/**
 * Definicion de la clase 'rdhi.fileField.js', 
 * clase que contendra definicion de todos los botones 
 * en el proyecto RDHI
 */
Ext.define('front.fileField', {
	extend: 'Ext.form.field.File',
	listeners: {
		/* Sobreescribimos la funcionalidad de la tecla TAB en chrome para los fileField debido a un bug encontrado */
		specialkey: function (field, event, eOpts ){
			try{
				if (Ext.browser.is.Chrome) {
					if(event.keyCode ==  event.TAB) {
						if(event.preventDefault) {
							//Evitamos que se ejecute la accion especial de la tecla TAB
							event.preventDefault();    					
							//Con el metodo nextSibling(), recuperamos el siguiente campo segun el orden establecido por los tabIndex.
							var nextfield = field.nextSibling();
							//Si el tipo de campo que encontramos es un splitter, saltaremos al campo siguiente.
							if(nextfield.xtype == 'splitter'){
								//nextfield.focus(true);
								nextfield = nextfield.nextSibling(); 						 
							}    					
							nextfield.focus(true);
						}
					}
				}
			}catch(err){};
		}
	}
});