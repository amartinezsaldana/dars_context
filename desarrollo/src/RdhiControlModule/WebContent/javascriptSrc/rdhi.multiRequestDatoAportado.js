/*Definición de la ventana para creación de peticiones con diferente dato aportado.*/

/*Formulario para el adjunto del mandamiento de la peticion.*/
//Ext.define('rdhi.formWarrantAttachment', {
//	extend: 'Ext.form.Panel',
//	initComponent: function () {
//		var formWarrantAttachment = this;
//		Ext.apply(formWarrantAttachment, {
//			header:false,
//			fieldDefaults: {
//				labelAlign: 'top',
//			},
//			autoScroll: true,
//
//			items: [ 
//			        {		        	
//			        	xtype: 'fieldcontainer', 
//			        	id: formWarrantAttachment.attributes.windId+'_warrantAttachmentFieldContainer',
//			        	labelSeparator : "",
//			        	fieldLabel: '<b>Archivo del Mandamiento</b>',
//			        	layout: 'hbox',
//			        	anchor: '85%',
//			        	items: [
//								Ext.create('rdhi.fileField',{
//			        	        	id: formWarrantAttachment.attributes.windId+'_warrantFile',
//			        	        	name: 'warrantFile',
//			        	        	flex: 1,
//			        	        	fieldLabel: '',
//			        	        	allowBlank: false,
//			        	        	buttonText: 'Seleccione Archivo...',
//			        	        	clearOnSubmit: false,
//			        	        	listeners: {
//			        	        		change: function(fld, value) {									
//			        	        			var newValue = value.substring(value.lastIndexOf("\\")+1);    //Nos quedamos con el nombre del archivo solamente                    		 
//			        	        			fld.setRawValue(newValue);		                       		 
//			        	        			if(value == ""){  //En Chrome con el boton cancelar del browse de un archivo se borra el archivo que hubiese cargado
//			        	        				Ext.getCmp(formWarrantAttachment.attributes.windId+'_warrantAttachmentId').setValue(0);
//												Ext.getCmp(formWarrantAttachment.attributes.windId+'_visualizeWarrantFileButtonId').setDisabled(true);
//												Ext.getCmp(formWarrantAttachment.attributes.windId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
//			        	        			}else{
//			        	        				loadWarrantFile(formWarrantAttachment.attributes.windId);
//			        	        			}
//			        	        		}
//			        	        	}
//								}),				    
//			        	        {
//			        	        	xtype: 'splitter',
//			        	        	disabled: true
//			        	        },
//			        	        {
//			        	        	xtype:'button',
//			        	        	id: formWarrantAttachment.attributes.windId+'_resetWarrantFileButtonId',
//			        	        	text: 'Resetear Archivo',
//			        	        	flex: 0.3,
//			        	        	handler: function() {
//			        	        		clearFileUpload("warrantFile", formWarrantAttachment.attributes.windId);
//			        	        		Ext.getCmp(formWarrantAttachment.attributes.windId+'_warrantAttachmentId').setValue(0);
//			        	        		Ext.getCmp(formWarrantAttachment.attributes.windId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
//			        	        		Ext.getCmp(formWarrantAttachment.attributes.windId+'_visualizeWarrantFileButtonId').setDisabled(true);
//			        	        		formWarrantAttachment.isValid();
//			        	        		
//			        	        	}
//			        	        },
//			        	        {
//			        	        	xtype: 'splitter',
//			        	        	disabled: true
//			        	        },
//			        	        {
//        	        	        	xtype:'button',
//        	        	        	id: formWarrantAttachment.attributes.windId+'_visualizeWarrantFileButtonId',
//        	        	        	text: 'Descargar Archivo',
//        	        	        	flex: 0.3,
//        	        	        	disabled: true,
//        	        	        	handler: function() {
//	        	        				var warrant_hidden = Ext.getCmp(formWarrantAttachment.attributes.windId+'_warrantAttachmentId').value;
//	        	        				//Comprobamos que exista el Archivo de Mandamiento dentro del sistema de ficheros.
//	        	        				Ext.Ajax.request({
//				        					 url : 'LoadWarrantAttachmentFileSystemServlet',
//				        					 params: {
//				        						 warrant_id: warrant_hidden
//	        			        			 },
//				        					 method: 'POST',
//				        					 success: function (result,request)
//				        					 {
//				        						 	var json = doJSON(result.responseText);
//
//				        						 	if(json.success){																		
//														 Ext.DomHelper.append(document.body, {
//												                tag: 'iframe',
//												                id:'downloadAdditionalAttachmentIframe',
//												                frameBorder: 0,
//												                width: 0,
//												                height: 0,
//												                css: 'display:none;visibility:hidden;height:0px;',
//												                src: 'DownloadWarrantAttachmentServlet?warrant_id='+warrant_hidden
//												            });
//					        	        	        	
//				        						 	}else{
//				        						 		 var title = 'ERROR';
//        	        			    			    	 var msgError =  getParametro(json.parametros, "msg").valor;
//        	        			    			    	 var windError = createWindowInfo(title, msgError , formWarrantAttachment.attributes.windId, rdhi.globalVariables.ERROR);
//        	        			    			    	 windError.show();
//        	        			    			    	 
//        				        						 Ext.Ajax.request({
//        				        							 url : 'WriteLog?error_info=error&mensaje=No se ha podido visualizar el Archivo Adjunto',
//        				        							 method: 'POST'
//        				        						 });  
//        				        						 return;
//				        						 	}
//				        					 },
//				        					 failure: function (result,request){
//				        						 
//				        						 var json = doJSON(result.responseText);
//				        						 	
//				        						 var title = 'ERROR';
//	        			    			    	 var msgError =  getParametro(json.parametros, "msg").valor;
//	        			    			    	 var windError = createWindowInfo(title, msgError , me.id, rdhi.globalVariables.ERROR);
//	        			    			    	 windError.show();
//	        			    			    	 
//				        						 Ext.Ajax.request({
//				        							 url : 'WriteLog?error_info=error&mensaje=No se ha podido visualizar el Archivo Adjunto',
//				        							 method: 'POST'
//				        						 });  
//				        						 return;
//				        					 }
//				        				 });
//        	        	        	}
//        	        	        }
//			        	        
//			        	        ]
//			        }
//			        ]
//
//		});
//		formWarrantAttachment.callParent(arguments);
//	}
//});     

//Formulario del dato aportado.
Ext.define('rdhi.formWinDatoAportado', {
	extend: 'Ext.form.Panel',
	initComponent: function () {
		var formWinDatoAportado = this;
		Ext.apply(formWinDatoAportado, {
			header:false,
			fieldDefaults: {
				labelAlign: 'top',
			},
			autoScroll: true,

			items: [ 
			        {  		 
			        	xtype: 'customFieldset',
			        	id: formWinDatoAportado.attributes.windId+'_requestFieldsetGrid',
			        	anchor: '100%',
			        	title: 'Introduzca los datos de la Petici&oacute;n',
			        	border: false,
			        	margin: '10 0 0 0',
			        	collapsible:false,
			        	items: [        	        	        	        	        	        
//			        	        Ext.create('rdhi.formWarrantAttachment', {
//			        	        	id: formWinDatoAportado.attributes.windId+'_formWarrantAttachment',
//			        	        	attributes:{
//			        	        		windId: formWinDatoAportado.attributes.windId,        	        	    			
//			        	        	}
//			        	        }),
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
			        	        	        //Combo oculto que usaremos para cargar las respuestas.
			        	        	        Ext.create('rdhi.ComboRequestRspDataTypes', {
			        	        	        	store: Ext.create('rdhi.StoreRequestRspDataTypes', {
			        	        	        		id: formWinDatoAportado.attributes.windId+ '_StoreRequestRspDataTypes'
			        	        	        	}),
			        	        	        	id:formWinDatoAportado.attributes.windId+ '_idRecDataComboWAD',
			        	        	        	readOnly:true,
			        	        	        	disabled: true,
			        	        	        	allowBlank: false,
			        	        	        	editable:false,
			        	        	        	hidden: true
			        	        	        }),

			        	        	        Ext.create('rdhi.ComboInputFieldTypes', {
			        	        	        	store: Ext.create('rdhi.StoreInputFieldTypes', {
			        	        	        		id: formWinDatoAportado.attributes.windId+'_StoreInputFieldTypes'
			        	        	        	}),
			        	        	        	id: formWinDatoAportado.attributes.windId+'_idInputFieldComboWAD',
			        	        	        	emptyText:'Seleccione el tipo de dato aportado',
			        	        	        	fieldLabel: 'Dato aportado',
			        	        	        	typeAhead: true,
			        	        	        	triggerAction: 'all',
			        	        	        	disabled: false,
			        	        	        	allowBlank: false,
			        	        	        	listeners:{
			        	        	        		select : function(combo){								
			        	        	        			catalogReqFilterWindDatoAp(combo, formWinDatoAportado.attributes.windId);	   					     				
			        	        	        			removeInputFormFromPanel(formWinDatoAportado.attributes.windId);
			        	        	        			Ext.getCmp(formWinDatoAportado.attributes.windId+'_addRequestWAD').setDisabled(true);
			        	        	        		}
			        	        	        	}
			        	        	        }),

			        	        	        Ext.create('rdhi.ComboCatalogueRequests', {
			        	        	        	store: Ext.create('rdhi.StoreCatalogueRequests', {
			        	        	        		id: formWinDatoAportado.attributes.windId+'_StoreCatalogueRequests'
			        	        	        	}),			        	        	        	
			        	        	        	id: formWinDatoAportado.attributes.windId+'_idCatalogRequestComboWAD',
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
			        	        	        		select: function(){
			        	        	        			if(Ext.getCmp(formWinDatoAportado.attributes.windId+'_idInputFieldComboWAD').isValid() && Ext.getCmp(formWinDatoAportado.attributes.windId+'_idCatalogRequestComboWAD').isValid()){

			        	        	        				onGridCatalogReqSelect(Ext.getCmp(formWinDatoAportado.attributes.windId+'_idInputFieldComboWAD'),formWinDatoAportado.attributes.windId);
			        	        	        			}else{
			        	        	        				Ext.getCmp(formWinDatoAportado.attributes.windId+'_addRequestWAD').setDisabled(true);
			        	        	        				Ext.getCmp(formWinDatoAportado.attributes.windId+'_idSendRequestListButtonWAD').setDisabled(true);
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
			        	    	   id:formWinDatoAportado.attributes.windId+'_addRequestWAD',
			        	    	   text: 'A&ntilde;adir',
			        	    	   tooltip:'A&ntilde;adimos una nueva petici&oacute;n a la lista',
			        	    	   formBind:true,
			        	    	   disabled:true,
			        	    	   handler : function() {
			        	    		   //Finalizamos la edicion que tenemos en progreso.
			        	    		   var mainGridSelectedRow = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0];
			        	    		   var requestNumber= mainGridSelectedRow.get('REQUEST_NUMBER');
			        	    		   var reqRspDataId = mainGridSelectedRow.get('REQ_RSP_DATA_TYPE_ID');
			        	    		   var multiRequestGrid = Ext.getCmp(formWinDatoAportado.attributes.windId+'_idGridWinDatoAportado');
			        	    		   //Cargamos el valor del combo oculto.
			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idRecDataComboWAD').setValue(reqRspDataId);
			        	    		   //Seteamos el valor obtenido para almacenarlo en el modelo y cargarlo en el campo de texto.
			        	    		   recDataType =Ext.getCmp(formWinDatoAportado.attributes.windId+'_idRecDataComboWAD').getRawValue();

			        	    		   //Creamos una nueva instancia del modelo que anadiremos al store
			        	    		   var newRow = setModelData(requestNumber, recDataType, reqRspDataId, formWinDatoAportado.attributes.windId);

			        	    		   multiRequestGrid.getStore().insert(0, newRow);

			        	    		   removeInputFormFromPanel(formWinDatoAportado.attributes.windId);

			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idInputFieldComboWAD').clearValue();
			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idInputFieldComboWAD').clearInvalid();
			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idCatalogRequestComboWAD').setDisabled(true);
			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idCatalogRequestComboWAD').clearValue();
			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idCatalogRequestComboWAD').clearInvalid();
			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_addRequestWAD').setDisabled(true);
			        	    		   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idSendRequestListButtonWAD').enable();

			        	    		   /** Reseteamos los valores del inputFile y el campo oculto con el id*/
			        	    		   //Ext.getCmp(formWinDatoAportado.attributes.windId+'_warrantAttachmentFieldContainer').setFieldLabel('<b>Archivo del Mandamiento</b>');
			        	    		   //Ext.getCmp(formWinDatoAportado.attributes.windId+'_warrantAttachmentId').getValue();
			        	    		   //clearFileUpload("warrantFile", formWinDatoAportado.attributes.windId);
			        	    	   }
			        	       },
			        	       {
			        	    	   id: formWinDatoAportado.attributes.windId+'_removeRequestWAD',
			        	    	   text: 'Eliminar',
			        	    	   tooltip: 'Eliminamos la petici&oacute;n seleccionada',
			        	    	   disabled: false,
			        	    	   handler: function() {
			        	    		   var multiRequestGrid = Ext.getCmp(formWinDatoAportado.attributes.windId+'_idGridWinDatoAportado');
			        	    		   var selectecItem = multiRequestGrid.getSelectionModel();

			        	    		   if (multiRequestGrid.getStore().getCount() > 0) {
			        	    			   //Eliminamos del store local el registro seleccionado.
			        	    			   multiRequestGrid.getStore().remove(selectecItem.getSelection());
			        	    			   selectecItem.select(0);
			        	    		   } 
			        	    		   if (multiRequestGrid.getStore().getCount()== 0){
			        	    			   Ext.getCmp(formWinDatoAportado.attributes.windId+'_idSendRequestListButtonWAD').setDisabled(true);
			        	    		   }

			        	    	   }
			        	       }]
			        }
		});
		formWinDatoAportado.callParent(arguments);
	}
});     

/*grid de peticiones que se generaran al pulsar el boton.*/
Ext.define('rdhi.gridWinDatoAportado', {
	extend: 'Ext.grid.Panel',
	initComponent: function () {
		var gridWinDatoAportado = this;
		Ext.apply(gridWinDatoAportado, {
			store: Ext.create('rdhi.StoreMultiRequestDatoAportado', {
				id: Ext.id()
			}),
			id: gridWinDatoAportado.attributes.windId+'_idGridWinDatoAportado',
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
			        	  id: gridWinDatoAportado.attributes.windId+'_idColumnEstadoWAD',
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
			        	  id: gridWinDatoAportado.attributes.windId+'_idRequestNumberColumnWAD',
			        	  header: 'Request Number',
			        	  dataIndex: 'requestNumber',
			        	  width: '30%',
			        	  sortable:false,
			        	  menuDisabled:true
			          },
			          {
			        	  id: gridWinDatoAportado.attributes.windId+'_idGivDataColumnWAD',
			        	  header: 'Tipo de dato aportado',
			        	  dataIndex: 'inFieldData',
			        	  width: '18%',
			        	  sortable:false,
			        	  menuDisabled:true
			          },

			          {
			        	  id: gridWinDatoAportado.attributes.windId+'_idColumnRecDataWAD',
			        	  header: 'Respuesta solicitada',
			        	  dataIndex: 'rData',
			        	  width: '18%',
			        	  sortable:false,
			        	  menuDisabled:true
			          },
			          {
			        	  id: gridWinDatoAportado.attributes.windId+'_idCatalogRequestColumnWAD',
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
			          },
			          //Campo de la tabla que mostrara un icono con un tooltip para la validación.
			          {
			        	  id: gridWinDatoAportado.attributes.windId+'_idDatosQtip',
			        	  header: 'Dato aportado',
			        	  dataIndex: 'inputData',             
			        	  width: '20%',
			        	  sortable:false,
			        	  menuDisabled:true,
			        	  renderer: function (value, metadata, record){
			        		  var inputDataValue = record.get('qTip');
			        		  metadata.tdAttr = 'data-qtip="'+inputDataValue+'" ';
			        		  metadata.css = inputDataValue.toLowerCase()+'inputDataValue';
			        		  //Asignamos el valor del input data para que sea mostrado en el campo.
			        		  value=record.get('inputData');
			        		  return value;
			        	  }

			          }

			          ],

			          buttons:[

			                   {
			                	   id: gridWinDatoAportado.attributes.windId+'_idSendRequestListButtonWAD',
			                	   text: 'Generar',
			                	   tooltip: 'Generamos las peticiones de la lista.',
			                	   disabled: true,
			                	   handler: function() {
			                		   // Generación de las peticiones
                					   var requestNumber = Ext.getCmp('rdhiGridId'+rdhi.globalVariables.formOrGrid).getSelection()[0].get('REQUEST_NUMBER');
                					   var numRecords = gridWinDatoAportado.getStore().getCount();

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
                												   updateWarrantContainedRequestNumWAD(result, request, warranIdUpt, newNumContainedReq, requestNumber, gridWinDatoAportado.attributes.windId); 
                											   } 
                										   }
                									   });
                								   }
                								   else{
                									   //En caso de que no tengamos que incrementar el número de mandamientos.
                									   generateRequestNewDatoAportado(result,request, requestNumber, gridWinDatoAportado.attributes.windId);
                								   }			                  								                  			           					              				
                							   }
                						   },
                						   failure: function (result,request){

                							   ventanaValidacion.close();
                							   
                							   var title = 'ERROR';
                								var msgError = 'Se ha producido un error al validar el numero de peticiones del mandamiento.';
                								var windError = createWindowInfo(title, msgError , gridWinDatoAportado.attributes.windId, rdhi.globalVariables.ERROR);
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
		gridWinDatoAportado.callParent(arguments);
	}
});     

/*Ventana de peticiones con diferente dato aportado.*/
Ext.define('rdhi.window.multiRequestDatoAportado',{
	extend: 'Ext.window.Window',
	initComponent: function () {
		var winMultiDatoAportado = this;
		Ext.apply(winMultiDatoAportado, {
			title: 'Listado de nuevas peticiones con distinto dato aportado.',
			width: 150,
			height: 150,
			closeAction:'hide',
			layout: {
				type: 'vbox',
				pack: 'start',
				align: 'stretch'
			},
			renderTo: winMultiDatoAportado.attributes.gridId,
			region: 'center',
			border: false,
			bodyBorder: false,
			draggable: false,
			resizable:false,
			items: [					
			        Ext.create('rdhi.formWinDatoAportado', {
			        	id: winMultiDatoAportado.id+'_formWinDatoAportado',
			        	attributes:{
			        		windId: winMultiDatoAportado.id
			        	}
			        }),
			        Ext.create('rdhi.gridWinDatoAportado', {
			        	id: winMultiDatoAportado.id+'_gridWinDatoAportado',
			        	attributes:{
			        		windId: winMultiDatoAportado.id
			        	}
			        })
			        //, 
//			        /**Campo oculto que usaremos para pasar el id del adjunto del mandamiento.*/
//			        {
//			        	xtype: 'numberfield',
//			        	id: winMultiDatoAportado.id+'_warrantAttachmentId',
//			        	name: 'WARRANT_ATTACHMENT_ID_HIDDEN',
//			        	labelSeparator : "",
//			        	hidden: true,
//			        	allowBlank: false
//			        }
			        ] ,
			        listeners:{
			        	beforeclose: function(window, opts){
			        		//Limpiar datos del grid.
			        		Ext.getCmp(window.id+'_idGridWinDatoAportado').getStore().removeAll();
			        		
			        		//Función para ocultar panel del formulario.
			        		removeInputFormFromPanel(window.id);
			        		Ext.getCmp(window.id+'_idInputFieldComboWAD').clearValue();
			        		Ext.getCmp(window.id+'_idInputFieldComboWAD').clearInvalid();
			        		Ext.getCmp(window.id+'_idCatalogRequestComboWAD').setDisabled(true);
			        		Ext.getCmp(window.id+'_idCatalogRequestComboWAD').clearValue();
			        		Ext.getCmp(window.id+'_idCatalogRequestComboWAD').clearInvalid();
			        		Ext.getCmp(window.id+'_addRequestWAD').setDisabled(true);
			        		Ext.getCmp(window.id+'_idSendRequestListButtonWAD').setDisabled(true);

			        		//			        		
			        		Ext.getCmp(window.attributes.gridId).unmask();
			        		Ext.getCmp(window.attributes.gridId).store.load();
			        	},
			        	afterrender: function(window, opts){

			        		Ext.getCmp(window.attributes.gridId).mask();
			        		//Realizamos una carga inicial de los stores que necesitaremos para procesar datos.			        		
			        		Ext.getCmp(window.id+'_idInputFieldComboWAD').getStore().load();
			        	},
			        	beforerender: function(window, opts){
			        		window.setWidth((rdhi.globalVariables.windowsWidth*7)/8);
			        		window.setHeight((rdhi.globalVariables.windowsHeight*2)/3); 				 
			        	}

			        }
		});
		winMultiDatoAportado.callParent(arguments);
	}	
});


