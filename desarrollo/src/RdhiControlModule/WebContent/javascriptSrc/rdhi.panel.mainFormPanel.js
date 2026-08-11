/* Definicion del formulario principal RDHI */

/* formulario principal */
//rdhiMainForm = Ext.create('Ext.form.Panel', {
Ext.define('rdhiMainFormPanel', {
	extend:'Ext.form.Panel', 
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
			title: 'Solicitud de Conservaci&oacute;n de Datos',
			anchor:'100% 100%',
			fieldDefaults: {
				labelAlign: 'top',
			},
			autoScroll: true,
			region: 'center',
			bodyPadding: '10%',
			//atributos utilizados para almacenar los ids de los formularios de input field que anadimos.
			attributes:{
				formToAddId:'',
				formDateId:'',
				gridId:'',
				formMode: front.globalVariables.formModeView,
				warrantIdXml:''
			},
			items: [
			         //Formulario de Mandamiento Judicial
	        		 Ext.create('front.warrantFormPanel',{
						 id: me.id+'_warrantFormPanel',
						 bodyPadding: '10%',                        		
	                     itemId: 'container_attr_panel',
	                     attributes: {
	                    			/*Atributo que utilizamos para indicar el modo del formulario de mandamiento,
	                	 			* se usara para comprobaciones en el combo de sistema de monitorizacion*/
	                    			formMode: front.globalVariables.formModeView,
	                    			fpId: me.id,
	                    			module: front.auditVariables.CD_MODULE
	                    		}
					 }),	
					 //Datos de la Peticion
					 Ext.create('front.peticionesForm',{
						 id: me.id + '_peticionesForm',
						 attributes: {
	        				 fpId: me.id,
	        				 formMode: front.globalVariables.formModeView
	        			 }
					 }),
					 
                     /**Definicion de campos ocultos con el id/reqNumber de la peticion*/
         	        {
         	        	xtype: 'numberfield',
         	        	itemId: 'field.sentReqPkid',
         	        	name: 'HIDDEN_REQUEST_PK_ID',
         	        	labelSeparator: "",
         	        	hidden: true,
         	        	allowBlank: true,
         	        	mouseWheelEnabled:false
         	        }
         	        ,
         	        {
         	        	xtype: 'textfield',
         	        	itemId: 'field.reqNumber',
         	        	name: 'HIDDEN_REQUEST_NUMBER',
         	        	labelSeparator: "",
         	        	hidden: true,
         	        	allowBlank: true
         	        },					 
	        		 //INFORMACION ADICIONAL
	        		 Ext.create('front.additionalInfoForm',{
	        			 id: me.id + '_additionalForm',
	        			 listeners: {
	        			 }
	        		 })
			 ],
			buttons: {
				xtype: 'toolbar',
				weight: -1,
				items: [
			         /* Boton del formulario */
			         validButton = Ext.create('front.button', {
			        	 id: me.id+'_validateButon',
			        	 text: 'Verificar Datos',
			        	 disabled: false,
			        	 handler : function() {
			        		 if(!Ext.getCmp(me.id+'_warrantFile').isValid()){
			        			 Ext.getCmp(me.id+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento  </b><img src=images/error.png>');
			        		 }
			        		 if(Ext.getCmp(me.id).isValid()){			        			        			 
			        			 var title = 'INFO';
			        			 var msgInfo=  'El formulario es v&aacute;lido puede continuar con la petici&oacute;n';
			        			 var windInfo = createWindowInfo(title, msgInfo , me.id, rdhi.globalVariables.INFO);
			        			 windInfo.show();			        			        			 
			        		 }
			        	 }
			         }),
			         sendButton = Ext.create('front.button', {
			        	 id: me.id+'sendButtonId',
			        	 text: 'Enviar',
			        	 formBind: true,
			        	 disabled: false,
			        	 handler : function()
			        	 { 			        		 
			        		 var warrant_hidden = Ext.getCmp(me.id+'_warrantHiddenId').value;

			        		 Ext.Ajax.request({
			        			 url : "CheckMaxWarrantRequest" ,
			        			 method: 'POST',
			        			 params: {
			        				 warrant_pk_id: warrant_hidden
			        			 },
			        			 success: function(result,request){
			        				 var json = doJSON(result.responseText);

        							 if(json.success)
        							 {
    									 sendRequest(me.id,  checkUsingCombo(me.id+'_idComboCSP_simpleForm', me.id+'_idComboCSP' ));	        								 
        							 }
        							 else{				
        								 var title = 'INFO';
        			        			 var msgInfo=  'El mandamiento ha alcanzado el maximo de peticiones. No se puede generar la petici&oacute;n';
        			        			 var windInfo = createWindowInfo(title, msgInfo , me.id, rdhi.globalVariables.INFO);
        			        			 windInfo.show();   
    								 }
        						 },
        						 failure: function (result,request){
        							 Ext.Ajax.request({
        								 url : 'WriteLog?error_info=error&mensaje=ERROR al generar la petici&oacute;n&audit=false',
        								 method: 'POST'
        							 });
        						 }
        					 });
			        	 }
			         }),
			         
			       //Boton para abrir la ventana de creacion de incidencias a partir de una peticion de conservacion de datos.
			         incButton = Ext.create('front.button',{
			        	 text: 'Nueva Incidencia',
			        	 tooltip: 'Crear una incidencia sobre la petici&oacute;n',
			        	 itemId: 'sgi.create.button',
			        	 hidden: true,
			        	 handler : function()
			        	 {
			        		 var grid = Ext.getCmp(me.attributes.gridId);								
			        		 var selGridRecord = grid.getSelectionModel().getSelection()[0].data;
			        		 openSgiWindowOnModule(grid.up('panel').up(), sgi.incTypes.inc_cd, selGridRecord.SENT_REQUEST_PK_ID);
			        	 }
			         }),
			         
						//Boton para mostrar las incidencias relacionadas con la peticion
						showIncButton = Ext.create('front.button',{
							text: 'Ver Incidencias',
							tooltip: 'Mostrar las incidencias de la petici&oacute;n',			        		
							itemId: 'sgi.showIncidences',
							hidden: true,
							handler : function()
							{							
								var grid = Ext.getCmp(me.attributes.gridId);				        		
								var selGridRecord = grid.getSelectionModel().getSelection()[0].data;
								var renderCmp = grid.up('panel').up();

								sgi.openIncidenceWindowHIA(renderCmp, selGridRecord.SENT_REQUEST_PK_ID, false);
							}
						}),
			         /* Boton del formulario */
			         confirmEditButton = Ext.create('front.button', {
			        	 id: me.id+'_confirmEditButtonId',
			        	 text: 'Aceptar',
			        	 formBind: true,
			        	 disabled: false,
			        	 hidden: true,
			        	 handler : function(button, event)
			        	 { 	
			        		 var selGridRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0].data;
			        		 //Llamamos a la funcion que actualizara los datos de la peticion en BBDD
			        		 /*comprobamos si los valores iniciales del formulario han sido cambiados,
							 si es asi realizaremos la llamada al servlet que actualizara los datos del formulario. */
			        		 if(me.isDirty()){
			        			 /*Cuando confirmemos editar una peticion tendremos que cambiar el valor del campo oculto 
	  							 'prev_status', para no revertir a su valor inicial que pasar� a ser pendiente de revisi�n.*/
			        			 Ext.getCmp(me.attributes.gridId+'_prevStatus').setValue(0);
			        			 editRequestHIA(me.id, selGridRecord);
			        		 }else{
			        			 //Ext.create('rdhi.infoMessage').show('INFO', 'No se ha modificado la peticion');
			        			 var title = 'INFO';
			        			 var msgInfo=  'No se ha modificado ningun dato de la peticion';
			        			 var windInfo = createWindowInfo(title, msgInfo , me.attributes.gridId+'_datosPeticion', rdhi.globalVariables.INFO);
			        			 windInfo.show();	
			        		 }	
			        	 }
			         }),
			         
			         editButton = Ext.create('front.button',{
			        	 id: me.id+'_editButton',
			        	 text: 'Editar',
			        	 hidden: true,
			        	 handler: function(button, event){

			        		 var selectRecord = Ext.getCmp(me.attributes.gridId).getSelectionModel().getSelection()[0];
			        		 var editingUserName = '';
			        		 var validState = false;
			        		 Ext.Ajax.request({
				 					url: "/FrontDAPI/LoadRdhiState",
				 					//Pasamos como parametro el PkId del mandamiento seleccionado
				 					method: 'POST',
				 					params: {
				 							sentRequestId: selectRecord.get('SENT_REQUEST_PK_ID')
				 						},
				 						success: function (result)
				 						{
				 							/*En funcion del estado de la peticion y comprobando si el user es admin o no, permitimos la edici�n*/
											if(result.responseText == rdhi.globalVariables.hiStateRechazado ||
											   result.responseText == rdhi.globalVariables.hiStatePteValidar ||
											   result.responseText == rdhi.globalVariables.hiStateEditando ||
											   (result.responseText == rdhi.globalVariables.hiStateVistoAdmin && ad.actionVariables.MJConfirmarPetCd)){
												validState = true;
											}				
				 						},
				 						callback: function(result)
				 						{
				 							if(validState){
 				        					 Ext.Ajax.request({
 				        							url : "/WarrantManagementModule/GetWarrantEditingUser" ,
 				        							method: 'POST',
 				        							params: {
 				        								warrant_pk_id: selectRecord.data.WARRANT_PK_ID,
 				        								userName: front.globalVariables.userName
 				        							},
 				        							success: function(response){			
 				        								var json = doJSON(response.responseText);			
 				        								if(json.success){
 				        									editingUserName = getParametro(json.parametros, "editingUserName");
 				        								}
 				        							},
 				        							failure: function (response){	
 				        								Ext.Ajax.request({
 				        									url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
 				        									method: 'POST'
 				        								}); 
 				        							}, 
 				        							callback: function(result,request){
 				        								if(editingUserName === ''){		
 				        									
 				        									var userName = null;
 					       						        	 var editable = 'true';
 					       		        					 //Comprobamos si algun usuario esta editando el Mandamiento Judicial
 					       		        					 Ext.Ajax.request({
 					       						            		url: '/FrontDAPI/LockItemEditUser',
 					       						            		method: 'POST',
 					       						            		params: {
 					       						            			'sentRequestPkId' : selectRecord.get('SENT_REQUEST_PK_ID'),
 					       						                		'module_id': front.auditVariables.CD_MODULE,
 					       						                		'connected_user': front.globalVariables.userName
 					       						            		},
 					       		        							success: function(response){			
 					       		        								var json = doJSON(response.responseText);			
 					       		        								if(json.success){
 					       		        									//Recuperamos los parametros de control.
 					       						                    		userName = getParametro(json.parametros, "editUserName").valor;
 					       						                    		editable = getParametro(json.parametros, "editable").valor;
 					       		        								}
 					       		        							},
 					       		        							failure: function (response){	
 					       		        								Ext.Ajax.request({
 					       		        									url : 'WriteLog?error_info=error&mensaje=ERROR al comprobar el estado de las peticiones.',
 					       		        									method: 'POST'
 					       		        								}); 
 					       		        							}, 
 					       		        							callback: function(result,request){

 					       						        				 //Comprobamos si se ha encontrado algun usuario
 					       		        								if(editable != null && editable === 'true'){
 								       					        									
 								       						        				
 								        									
 					       		        								//Se habilita el formulario para modificar el Mandamiento		   			
 				 				        									 makeEditable(me);
 				 								        					 disableWarrant(me.id);
 				 								        					 			        			        					 
 				 								        					 Ext.getCmp(me.id+'_additionalForm'+'_additionalFile').button.enable();
 				 								        					 Ext.getCmp(me.id+'_additionalForm'+'resetAttachmentId').setDisabled(false);
 				 					
 				 								        					 confirmEditButton.setHidden(false);
 				 								        					 confirmEditButton.setDisabled(false);
 				 								        					 //continueConfirmButton.setHidden(true);
 				 								        					 
 				 								        					 validButton.setHidden(false);
 				 								        					 validButton.enable();
 				 								        					 button.setHidden(true);
 				 								        					 /*Comentario al Administrador*/
 				 								        					 var commentsToAdmin = Ext.getCmp(me.id + '_additionalForm' + '_commentstextareaToAdmin');
 				 								        					 var boolean = ad.actionVariables.CDEnviarComentarioAdmin;
 				 								        					 if (boolean == true){
 				 								        						 commentsToAdmin.setDisabled(!boolean);
 				 								        						 commentsToAdmin.setReadOnly(!boolean); 
 				 								        					 } else if (boolean == false){
 				 								        						 commentsToAdmin.setDisabled(boolean);
 				 								        						 commentsToAdmin.setReadOnly(!boolean);
 				 								        					 }
 				 					
 				 								        					 //Validar campos de DNI, CIF,Pasaporte o NIE
 				 								        					 validateFields(me.id, selectRecord);
 				 					
 				 								        					 /*Almacenamos en un campo oculto el estado anterior de la peticion*/
 				 								        					 Ext.getCmp(me.attributes.gridId+'_prevStatus').setValue(selectRecord.data.RDHI_STATE);
 				 								        					 actualizarRdhiStatus(selectRecord.data.REQUEST_NUMBER, rdhi.globalVariables.hiStateEditando);
 												        					 
 																			}else{
 																				 var title = 'ALERTA';
 																				 var msgInfo=  'No se puede realizar esta acci&oacute;n. La petici&oacute;n esta siendo modificada por el usuario: ' +userName;
 																				 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
 																						 windInfo.show();
 																					 }															
 																			 }
 																			});
 					       		        					 
 				        								}
 				        								else{
 				        									var title = 'ALERTA';
 								        					 var msgInfo=  'No se puede realizar esta acci&oacute;n. El mandamiento judicial esta siendo modificado por el usuario: ' +editingUserName.valor;
 								        					 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
 								        					 windInfo.show();
 				        								}
 				        							}
 				        						});
//				 				        				 }else{
//				 				        					 var title = 'ALERTA';
//				 				        					 var msgInfo=  'No se puede realizar esta acci&oacute;n. La petici&oacute;n esta siendo modificada por el usuario: ' +editingUserName.valor;
//				 				        					 var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
//				 				        					 windInfo.show();
//				 				        				 }															
//				 				        			 }
//
//				 				        		 });
						        	 	}else{
						        	 		var title = 'ALERTA';
				        					var msgInfo=  'No se puede realizar esta acci&oacute;n. La petici&oacute;n tiene un Estado de Monitorizaci&oacute;n no editable';
				        					var windInfo = createWindowInfo(title, msgInfo ,  me.attributes.gridId+'_datosPeticion', front.globalVariables.WARNING);
				        					windInfo.show();
						        	 	}
			 						}
						         });
				        	 }
			         	})			
			         ]
			},
    		 listeners: {
    			 afterRender: function(form){   //Se recomienda a partir de ExtJS 4.1 no utilizar el listener render, sino el beforeRender o afterRender

    				 /*Si el formulario de la peticion esta en modo VISUALIZACION, ocultaremos el campo de
    				 comentarios para el administrador.*/
    				 if (form.attributes.formMode===front.globalVariables.formModeView) {
    					 Ext.getCmp(me.id+'_additionalForm'+'_commentstextareaToAdmin').setHidden(ad.actionVariables.canSeeAdminContent);
    					 Ext.getCmp(me.id+'_additionalForm'+'_commentstextareaToAdmin').setDisabled(ad.actionVariables.canSeeAdminContent);
    					 Ext.getCmp(me.id+'_additionalForm'+'_commentstextareaToAdmin').setReadOnly(!ad.actionVariables.canSeeAdminContent);
    				 }
    			 }
    		 }
		});
		me.callParent(arguments);
	}
});
