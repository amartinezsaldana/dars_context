/*Definición de la ventana para creación de peticiones con diferente dato aportado.*/
Ext.define('rdhi.formWinRespSolicitada', {
	extend: 'Ext.form.Panel',
	initComponent: function () {
		var formWinRespSolicitada = this;
		Ext.apply(formWinRespSolicitada, {
			header:false,
			fieldDefaults: {
				labelAlign: 'top',
			},
			autoScroll: true,

			items: [ 

			        {  		 
			        	xtype: 'customFieldset',
			        	id: formWinRespSolicitada.attributes.windId+'_requestFieldsetGrid',
			        	anchor: '85%',
			        	title: 'Introduzca los datos de la Petici&oacute;n',
			        	border: false,
			        	margin: '10 0 0 0',
			        	collapsible:false,
			        	items: [			        	        
//			        	        {
//			        	        	xtype: 'form',
//			        	        	id: formWinRespSolicitada.attributes.windId+'_formWarrantAttachment',
//			        	        	defaults: {
//			        	        		labelAlign: 'top',
//			        	        	},
//			        	        	items: [
//			        	        	        {		        	
//			        	        	        	xtype: 'fieldcontainer', 
//			        	        	        	id: formWinRespSolicitada.attributes.windId+'_warrantAttachmentFieldContainer',
//			        	        	        	labelSeparator : "",
//			        	        	        	fieldLabel: '<b>Archivo del Mandamiento</b>',
//			        	        	        	layout: 'hbox',
//			        	        	        	anchor: '100%',
//			        	        	        	items: [
//														Ext.create('rdhi.fileField',{
//															id: formWinRespSolicitada.attributes.windId+'_warrantFile',
//															name: 'warrantFile',
//															flex: 1,
//															fieldLabel: '',
//															allowBlank: false,
//															buttonText: 'Seleccione Archivo...',
//															clearOnSubmit: false,
//															listeners: {
//																change: function(fld, value) {									
//																	var newValue = value.substring(value.lastIndexOf("\\")+1);    //Nos quedamos con el nombre del archivo solamente                    		 
//																	fld.setRawValue(newValue);		                       		 
//																	if(value == ""){  //En Chrome con el boton cancelar del browse de un archivo se borra el archivo que hubiese cargado
//																		Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentId').setValue(0);
//																		Ext.getCmp(formWinRespSolicitada.attributes.windId+'_visualizeWarrantFileButtonId').setDisabled(true);
//																		Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
//																	}else{
//																		loadWarrantFile(formWinRespSolicitada.attributes.windId);
//																	}
//																}
//															}
//														}),
//			        	        	        	        {
//			        	        	        	        	xtype: 'splitter',
//			        	        	        	        	disabled: true
//			        	        	        	        },
//			        	        	        	        {
//			        	        	        	        	xtype:'button',
//			        	        	        	        	id: formWinRespSolicitada.attributes.windId+'_resetWarrantFileButtonId',
//			        	        	        	        	text: 'Resetear Archivo',
//			        	        	        	        	flex: 0.3,
//			        	        	        	        	handler: function() {
//			        	        	        	        		clearFileUpload("warrantFile",formWinRespSolicitada.attributes.windId);
//			        	        	        	        		Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentId').setValue(0);
//			        	        	        	        		Ext.getCmp(formWinRespSolicitada.attributes.windId+'_visualizeWarrantFileButtonId').setDisabled(true);
//			        	        	        	        		Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
//			        	        	        	        		formWinRespSolicitada.isValid();
//			        	        	        	        	}
//			        	        	        	        },
//			        	        	        	        {
//			        	        	        	        	xtype: 'splitter',
//			        	        	        	        	disabled: true
//			        	        	        	        },
//			        	        	        	        {
//			        	        	        	        	xtype:'button',
//			        	        	        	        	id: formWinRespSolicitada.attributes.windId+'_visualizeWarrantFileButtonId',
//			        	        	        	        	text: 'Descargar Archivo',
//			        	        	        	        	flex: 0.3,
//			        	        	        	        	disabled: true,
//						        	        	        	handler: function() {
//				        	        	        				var warrant_hidden = Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentId').value;
//				        	        	        				//Comprobamos que exista el Archivo de Mandamiento dentro del sistema de ficheros.
//				        	        	        				Ext.Ajax.request({
//				        				        					 url : 'LoadWarrantAttachmentFileSystemServlet',
//				        				        					 params: {
//				        				        						 warrant_id: warrant_hidden
//							        			        			 },
//				        				        					 method: 'POST',
//				        				        					 success: function (result,request)
//				        				        					 {
//				        				        						 	var json = doJSON(result.responseText);
//
//				        				        						 	if(json.success){																		
//																				 Ext.DomHelper.append(document.body, {
//																		                tag: 'iframe',
//																		                id:'downloadAdditionalAttachmentIframe',
//																		                frameBorder: 0,
//																		                width: 0,
//																		                height: 0,
//																		                css: 'display:none;visibility:hidden;height:0px;',
//																		                src: 'DownloadWarrantAttachmentServlet?warrant_id='+warrant_hidden
//																		            });
//											        	        	        	
//				        				        						 	}else{
//				        				        						 		 var title = 'ERROR';
//						        	        			    			    	 var msgError =  getParametro(json.parametros, "msg").valor;
//						        	        			    			    	 var windError = createWindowInfo(title, msgError , formWinRespSolicitada.attributes.windId, rdhi.globalVariables.ERROR);
//						        	        			    			    	 windError.show();
//						        	        			    			    	 
//						        				        						 Ext.Ajax.request({
//						        				        							 url : 'WriteLog?error_info=error&mensaje=No se ha podido visualizar el Archivo Adjunto',
//						        				        							 method: 'POST'
//						        				        						 });  
//						        				        						 return;
//				        				        						 	}
//				        				        					 },
//				        				        					 failure: function (result,request){
//				        				        						 
//				        				        						 var json = doJSON(result.responseText);
//				        				        						 	
//				        				        						 var title = 'ERROR';
//				        	        			    			    	 var msgError =  getParametro(json.parametros, "msg").valor;
//				        	        			    			    	 var windError = createWindowInfo(title, msgError , formWinRespSolicitada.attributes.windId, rdhi.globalVariables.ERROR);
//				        	        			    			    	 windError.show();
//				        	        			    			    	 
//				        				        						 Ext.Ajax.request({
//				        				        							 url : 'WriteLog?error_info=error&mensaje=No se ha podido visualizar el Archivo Adjunto',
//				        				        							 method: 'POST'
//				        				        						 });  
//				        				        						 return;
//				        				        					 }
//				        				        				 });
//						        	        	        	}
//						        	        	        }
//			        	        	        	        ]
//			        	        	        }]
//			        	        },
			        	        {
			        	        	xtype: 'form',
			        	        	layout: {
			        	        		type: 'table',
			        	        		columns: 2
			        	        	},
			        	        	defaults: {
			        	        		labelAlign: 'top',
			        	        		width: '95%',
			        	        		padding: '10 0 5 0'
			        	        	},
			        	        	items: [
			        	        	        Ext.create('rdhi.ComboRequestRspDataTypes', {
			        	        	        	store: Ext.create('rdhi.StoreRequestRspDataTypes', {
			        	        	        		id: formWinRespSolicitada.attributes.windId+ '_StoreRequestRspDataTypes'
			        	        	        	}),
			        	        	        	id: formWinRespSolicitada.attributes.windId+'_idRecDataCombo',
			        	        	        	emptyText:'Seleccione el dato de respuesta a solicitar',
			        	        	        	fieldLabel: 'Respuesta Solicitada',
			        	        	        	typeAhead: true,
			        	        	        	triggerAction: 'all',
			        	        	        	disabled: false,
			        	        	        	allowBlank: false,
			        	        	        	listeners:{
			        	        	        		select : function(combo){								
			        	        	        			catalogueRequestfilterRespSolicitada(combo, formWinRespSolicitada.attributes.windId);

			        	        	        			Ext.getCmp(formWinRespSolicitada.attributes.windId+'_addRequest').setDisabled(true);
			        	        	        			Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idSendRequestListButton').setDisabled(true);
			        	        	        		}
			        	        	        	}
			        	        	        }),

			        	        	        Ext.create('rdhi.ComboCatalogueRequests', {
			        	        	        	store: Ext.create('rdhi.StoreCatalogueRequests', {
			        	        	        		id: formWinRespSolicitada.attributes.windId+'_StoreCatalogueRequests'
			        	        	        	}),
			        	        	        	id: formWinRespSolicitada.attributes.windId+'_idComboCatalogRequest',
			        	        	        	fieldLabel:  'Petici&oacute;n del cat&aacute;logo',
			        	        	        	emptyText:'Seleccione la peticion',
			        	        	        	typeAhead: true,
			        	        	        	triggerAction: 'all',
			        	        	        	disabled: true,
			        	        	        	allowBlank: false,
			        	        	        	listConfig:{
			        	        	        		valueNotFoundText:'No hay peticiones para los datos seleccionados, cambie el tipo de respuesta solicitada.', 
			        	        	        		emptyText: 'No hay peticiones para los datos seleccionados, cambie el tipo de respuesta solicitada.'
			        	        	        	},
			        	        	        	listeners:{
			        	        	        		select: function(combo){
			        	        	        			if(Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idRecDataCombo').isValid() && combo.isValid() 
			        	        	        					/*&& Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantFile').isValid()*/ ){
			        	        	        				Ext.getCmp(formWinRespSolicitada.attributes.windId+'_addRequest').enable();
			        	        	        			}else{
			        	        	        				Ext.getCmp(formWinRespSolicitada.attributes.windId+'_addRequest').setDisabled(true);
			        	        	        				Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idSendRequestListButton').setDisabled(true);
			        	        	        			}
			        	        	        		}
			        	        	        	}
			        	        	        })

			        	        	        ],

			        	        }

			        	        ]
			        }],
			        //botonera del formulario.
			        bbar:{ 
			        	items:[

			        	       //Componente auxiliar usado para desplazar los elementos dentro de un toolbar.
			        	       {xtype: 'tbfill'},
			        	       {
			        	    	   id:formWinRespSolicitada.attributes.windId+'_addRequest',
			        	    	   text: 'A&ntilde;adir',
			        	    	   tooltip:'A&ntilde;adimos una nueva petici&oacute;n a la lista',
			        	    	   formBind:true,
			        	    	   disabled:true,
			        	    	   handler : function() {
			        	    		   //Finalizamos la edicion que tenemos en progreso.
			        	    		   var mainGridSelectedRow = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];

			        	    		   var requestNumber = mainGridSelectedRow.get('REQUEST_NUMBER');
			        	    		   var inFieldTypeValue = mainGridSelectedRow.get('IN_FIELD_TYPE_VALUE');
			        	    		   var inFieldTypeId = mainGridSelectedRow.get('IN_FIELD_TYPE_ID');
			        	    		   //var inputFieldDataValue= mainGridSelectedRow.get('');
			        	    		   var multiRequestGrid = Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idGridWinRespSolicitada');
			        	    		   
			        	    		   recDataType =Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idRecDataCombo').getRawValue();

			        	    		   //Creamos una nueva instancia del modelo que anadiremos al store
			        	    		   var newRow = Ext.create('rdhi.multiRequestRespSolDatamodel', {			        	    			                	                      	       	  
			        	    			   requestNumber: requestNumber, // Obtenemos este dato pasandolo desde la fila del grid principal
			        	    			   inFieldType: inFieldTypeValue,
			        	    			   inFieldTypeId: inFieldTypeId,
			        	    			   rData: Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idRecDataCombo').getRawValue(),
			        	    			   catalogRequest: Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idComboCatalogRequest').getRawValue(),
			        	    			   catalogRequestId: Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idComboCatalogRequest').getValue(),
			        	    			   status: rdhi.globalVariables.multiRequestStatusPending,
			        	    			   //warrantAttachmentId: Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentId').getValue()

			        	    		   });

			        	    		   multiRequestGrid.getStore().insert(0, newRow);

			        	    		   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idRecDataCombo').clearValue();
			        	    		   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idRecDataCombo').clearInvalid();
			        	    		   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idComboCatalogRequest').setDisabled(true);
			        	    		   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idComboCatalogRequest').clearValue();
			        	    		   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idComboCatalogRequest').clearInvalid();
			        	    		   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_addRequest').setDisabled(true);
			        	    		   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idSendRequestListButton').enable();

			        	    		   /** Reseteamos los valores del inputFile y el campo oculto con el id*/
			        	    		   //Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
			        	    		   //Ext.getCmp(formWinRespSolicitada.attributes.windId+'_warrantAttachmentId').getValue();
			        	    		   //clearFileUpload("warrantFile", formWinRespSolicitada.attributes.windId);

			        	    	   }
			        	       },
			        	       {
			        	    	   id: formWinRespSolicitada.attributes.windId+'_removeRequest',
			        	    	   text: 'Eliminar',
			        	    	   tooltip: 'Eliminamos la petici&oacute;n seleccionada',
			        	    	   disabled: false,
			        	    	   handler: function() {
			        	    		   var multiRequestGrid = Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idGridWinRespSolicitada');
			        	    		   var selectecItem = multiRequestGrid.getSelectionModel();

			        	    		   if (multiRequestGrid.getStore().getCount() > 0) {
			        	    			   //Eliminamos del store local el registro seleccionado.
			        	    			   multiRequestGrid.getStore().remove(selectecItem.getSelection());
			        	    			   selectecItem.select(0);
			        	    		   } 
			        	    		   if (multiRequestGrid.getStore().getCount()== 0){
			        	    			   Ext.getCmp(formWinRespSolicitada.attributes.windId+'_idSendRequestListButton').setDisabled(true);
			        	    		   }

			        	    	   }

			        	       }]
			        }
		});
		formWinRespSolicitada.callParent(arguments);
	}
});     

/*grid de peticiones que se generaran al pulsar el boton.*/
Ext.define('rdhi.gridWinRespSolicitada', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
		var gridWinRespSolicitada = this;
		Ext.apply(gridWinRespSolicitada, {
			store: Ext.create('rdhi.StoreNewRequestRespuestaSol', {
				id: Ext.id()
			}),
			id: gridWinRespSolicitada.attributes.windId+'_idGridWinRespSolicitada',
			draggable: false,
			enableColumnMove: false,
			autoScroll: true,
			sortableColumns: false,
			buttonalign: 'right',
			align:'stretchmax',
			flex: 1,
			viewConfig:{
				markDirty:false
			},
			selType:'rowmodel',

			columns: [
			          {
			        	  //Campo de la tabla que mostrara un icono con un tooltip para la validación.
			        	  id: gridWinRespSolicitada.attributes.windId+'_idColumnEstado',
			        	  header: 'Estado',
			        	  dataIndex: 'status',
			        	  width: '8%',
			        	  sortable:false,
			        	  menuDisabled:true,
			        	  renderer: function (value, metadata, record){
			        		  metadata.css = 'column_status_'+record.get('status').toLowerCase();
			        		  metadata.tdAttr = 'data-qtip="'+statusToQtip(value)+'" ';
			        	  }
			          },
			          {
			        	  id: gridWinRespSolicitada.attributes.windId+'_idRequestNumberColumn',
			        	  header: 'Request Number',
			        	  dataIndex: 'requestNumber',
			        	  width: '30%',
			        	  sortable:false,
			        	  menuDisabled:true
			          },
			          {
			        	  id: gridWinRespSolicitada.attributes.windId+'_idColumnGivData',
			        	  header: 'Tipo de dato aportado',
			        	  dataIndex: 'inFieldType',
			        	  width: '18%',
			        	  sortable:false,
			        	  menuDisabled:true
			          },

			          {
			        	  id: gridWinRespSolicitada.attributes.windId+'_idColumnRecData',
			        	  header: 'Respuesta solicitada',
			        	  dataIndex: 'rData',
			        	  width: '18%',
			        	  sortable:false,
			        	  menuDisabled:true
			          },
			          {
			        	  id: gridWinRespSolicitada.attributes.windId+'idCatalogRequest',
			        	  header: 'Petici&oacute;n del cat&aacute;logo',
			        	  dataIndex: 'catalogRequest',
			        	  width: '35%',
			        	  sortable:false,
			        	  menuDisabled:true,
			        	  renderer: function (value, metadata, record){
			        		  //Asignamos el valor del input data para que sea mostrado en el campo.
			        		  metadata.tdAttr = 'data-qtip="'+value+'" ';
			        		  metadata.css = value.toLowerCase()+'inputDataValue';
			        		  return value;
			        	  }
			          }
			          ],

			          buttons:[

			                   {
			                	   id: gridWinRespSolicitada.attributes.windId+'_idSendRequestListButton',
			                	   text: 'Generar',
			                	   tooltip: 'Generamos las peticiones de la lista.',
			                	   disabled: true,
			                	   handler: function() {
			                		   // Generación de las peticiones
                					   var requestNumber = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0].get('REQUEST_NUMBER');
                					   var numRecords = gridWinRespSolicitada.getStore().getCount();

                					   var ventanaValidacion = Ext.MessageBox.wait('Validando el n&uacute;mero de peticiones del mandamiento');

                					   //Llamada al Servlet que validara el numero de peticiones del mandamiento para mostrar o no un mensaje al usuario.
                					   Ext.Ajax.request({
                						   url : 'ValidarMaxNumWarrants',	
                						   method: 'POST',
                						   params: 
                						   { 
                							   requestNumberFromGrid: requestNumber,
                							   numRecordsFromGrid: numRecords
                						   },
                						   success: function (result,request){

                							   ventanaValidacion.close();

                							   var json = doJSON(result.responseText);
                							   if(json.success)
                							   {
                								   var requestIncNum = getParametro(json.parametros, 'requestIncrementNumber').valor;	
                								   var warranIdUpt = getParametro(json.parametros, 'warrantId').valor;
                								   var newNumContainedReq = getParametro(json.parametros, 'newNumContainedReq').valor;

                								   //Llamada al servlet de generación.
                								   if(requestIncNum>0){
                									   Ext.Msg.show({
                										   title:'Exceso en el n&uacute;mero de peticiones del mandamiento',
                										   message: 'El n&uacute;mero de peticiones a generar exceden el n&uacute;mero m&aacute;ximo de peticiones del mandamiento, &iquest;Desea aumentar el m&aacute;ximo de peticiones del mandamiento?',
                										   closable: false,
                										   buttons: Ext.Msg.YESNO,			    							    
                										   buttonText: {yes: 'Aceptar',
                											   no:'Cancelar'
                										   },
                										   icon: Ext.Msg.INFO,
                										   fn: function(btn) {
                											   if (btn === 'yes') {    							        	
                												   updateWarrantContainedReqNum(result, request, warranIdUpt, newNumContainedReq, requestNumber, gridWinRespSolicitada.attributes.windId); 
                											   } 
                										   }
                									   });
                								   }
                								   else{
                									   //En caso de que no tengamos que incrementar el número de mandamientos.
                									   generateRequestNewRespuestaSolicitada(result,request, requestNumber, gridWinRespSolicitada.attributes.windId);
                								   }			                  								                  			           					              				
                							   }
                						   },
                						   failure: function (result,request){

                							   ventanaValidacion.close();
                							  
                							   var title = 'ERROR';
			                				   var msgError = 'Se ha producido un error al validar el n&uacute;mero de peticiones del mandamiento.';
			                				   var windError = createWindowInfo(title, msgError , gridWinRespSolicitada.attributes.windId, rdhi.globalVariables.ERROR);
			                				   windError.show();
			                				   
                							   Ext.Ajax.request({
                								   url : 'WriteLog?error_info=error&mensaje=Error en la llamada al servlet ValidarMaxNumWarrants',
                								   method: 'POST'
                							   });  
                							   return;	                      				
                						   }

                					   });
                				   }
			                 }
			          ]         
		});
		gridWinRespSolicitada.callParent(arguments);
	}
});     

/*Ventana de peticiones con diferente dato aportado.*/
Ext.define('rdhi.window.multiRequestRespSolicitada',{
	extend: 'Ext.window.Window',
	initComponent: function () {
		var winMultiRespSolicitada = this;
		Ext.apply(winMultiRespSolicitada, {
			title: 'Listado de nuevas peticiones con distinta respuesta solicitada.',
			width: 150,
			height: 150,
			closeAction:'hide',
			layout: {
				type: 'vbox',
				pack: 'start',
				align: 'stretch'
			},
			renderTo: winMultiRespSolicitada.attributes.gridId,
			region: 'center',
			border: false,
			bodyBorder: false,
			draggable: false,
			resizable:false,
			items: [

			        Ext.create('rdhi.formWinRespSolicitada', {
			        	id: winMultiRespSolicitada.id+'_idFormWinRespSolicitada',
			        	attributes:{
			        		windId: winMultiRespSolicitada.id
			        	}
			        }),
			        Ext.create('rdhi.gridWinRespSolicitada', {
			        	id: winMultiRespSolicitada.id+'_idGridWinRespSolicitada',
			        	attributes:{
			        		windId: winMultiRespSolicitada.id
			        	}
			        })
			        //,
//			        /**Campo oculto que usaremos para pasar el id del adjunto del mandamiento.*/
//			        {
//			        	xtype: 'numberfield',
//			        	id: winMultiRespSolicitada.id+'_warrantAttachmentId',
//			        	name: 'WARRANT_ATTACHMENT_ID_HIDDEN',
//			        	labelSeparator : "",
//			        	hidden: true,
//			        	allowBlank: false
//			        }
			        ] ,
			        listeners:{
			        	beforeclose: function(window, opts){
			        		//Limpiar datos del grid.
			        		Ext.getCmp(window.id+'_idGridWinRespSolicitada').getStore().removeAll();
			        		Ext.getCmp(window.id+'_idComboCatalogRequest').setDisabled(true);
			        		Ext.getCmp(window.id+'_idComboCatalogRequest').clearValue();
			        		Ext.getCmp(window.id+'_idComboCatalogRequest').clearInvalid();
			        		Ext.getCmp(window.id+'_addRequest').setDisabled(true);
			        		Ext.getCmp(window.id+'_idSendRequestListButton').setDisabled(true);

			        		//
			        		Ext.getCmp(window.attributes.gridId).unmask();
			        		Ext.getCmp(window.attributes.gridId).store.load();
			        	},
			        	afterrender: function(window, opts){
			        		Ext.getCmp(window.attributes.gridId).mask();
			        		//Realizamos una carga inicial de los stores que necesitaremos para procesar datos.
			        		Ext.getCmp(window.id+'_idComboCatalogRequest').getStore().load();
			        	},
			        	beforerender: function(window, opts){
			        		window.setWidth((rdhi.globalVariables.windowsWidth*7)/8);
			        		window.setHeight((rdhi.globalVariables.windowsHeight*2)/3); 				 
			        	}

			        }
		});
		winMultiRespSolicitada.callParent(arguments);
	}	
});