/**
 * Funcion general para la visualizacion de los datos de las peticiones en el grid de HI1
 * @param record
 * @param gridId
 * @returns
 */

function getHi1DataFormPanel(record, gridId, windowId){
	hi1DataFormPanel = Ext.create('hi1MainFormPanel',{
		region: 'center',
		//Pasamos el id del grid como atributo para poder manipular componentes con ids dinamicos.
		 /**
		  * Propiedad del formulario utilizada para que al comprobar si han cambiado campos con 
		  * la funcion form.isDirty() o se haga un form.reset(), se usen los originalValues fijados
		  * de cada campo en lugar de los valores iniciales al crear el formulario por primera vez.
		  **/
		 trackResetOnLoad : true,
		 attributes:{
			 formMode: front.globalVariables.formModeView
		 },
		 listeners: {
	    	beforeRender: function(myForm, eOpts){

	    		//Pasamos el id del grid como atributo para poder manipular componentes con ids dinamicos.
	    		myForm.attributes.gridId = gridId;
	    		var form = myForm.getForm();
	    		
	    		//Definimos el tipo de modo del formulario a 'vista'
	    		myForm.attributes.formMode = hi1.globalVariables.formModeView;
	    		var id = myForm.id;
	    		
				/*Creamos el inputForm correspondiente*/
				var gridFormType = 'front.hi1InputForm_'+record.get('HI1_REQUEST_TYPE_ID');		//Recuperamos el tipo de inputField de los datos de la fila seleccionada
				var gridInputFormAdd = Ext.create(gridFormType, {
					  id: id+'_inputForm_'+record.get('HI1_REQUEST_TYPE_ID'),
					  attributes:{
						  fpId: id
					  }
				  });
				var gridFormDate = Ext.create('front.hi1DateForm',{
					id: id+'_dateForm',
					  attributes:{
						  fpId: id
					  }
				});
				
				//Almacenamos el id de los formularios a�adidos para luego poder eliminarlos en el modo edicion del formulario
				var hi1Form = Ext.getCmp(myForm.id + '_hi1MainFormPanel');
				hi1Form.attributes.formToAddId = gridInputFormAdd.id;
				hi1Form.attributes.formDateId = gridFormDate.id;
				//Rellenamos el valor del C�digo de Grupo
				Ext.getCmp(myForm.id + '_hi1MainFormPanel' + '_hi1PanelFormCodGrupo').setValue(front.globalVariables.codGrupo);
				var priority = Ext.getCmp(myForm.id + '_hi1MainFormPanel' +'_idComboPriorities');
				var cspcombo = Ext.getCmp(myForm.id + '_hi1MainFormPanel' +'_idComboCSP');			
				
				var liidFormatCombo = hi1Form.down('component[itemId="front.combos.hi1LiidFormat"]');
				var manualLiidText = hi1Form.down('component[itemId="front.field.manualLiid"]');
				var niv = hi1Form.down('component[itemId="front.field.NIV"]');

				Ext.getCmp(myForm.id + '_hi1MainFormPanel'+'_requestFieldset').add(gridInputFormAdd);
				Ext.getCmp(myForm.id + '_hi1MainFormPanel'+'_requestFieldset').add(gridFormDate);
				//Campos ocultos del formulario que usamos para pasar los ids al hacer el submit.
				var tipoPeticion = Ext.getCmp(myForm.id + '_hi1MainFormPanel'+'_idComboTipoPeticion');
				var warrantAtachmentIdHidden = Ext.getCmp(myForm.id + '_warrantAttachmentId');
				/*Campo oculto para el filtrado de mandamientos.*/
				var warrantIdHidden = Ext.getCmp(myForm.id + '_warrantIdHidden');
				var warrantFile = Ext.getCmp(myForm.id + '_warrantFile');
				var comments = Ext.getCmp(myForm.id + '_additionalForm' + '_commentstextarea');
				var commentsToAdmin = Ext.getCmp(myForm.id + '_additionalForm' + '_commentstextareaToAdmin');
				var intCriteria = Ext.getCmp(myForm.id +'_hi1MainFormPanel' + '_interceptionCriteriaId');
				intCriteria.setDisabled(false);
				var network = Ext.getCmp(myForm.id + '_inputFieldType_networkId');
				
				var sentButton = Ext.getCmp(myForm.id + 'sendButtonId');			
				sentButton.hide();
				var validateButton = Ext.getCmp(myForm.id + '_validateButon');
				validateButton.hide();
				var editButton = Ext.getCmp(myForm.id + '_editButton');
				var modifyByRefused = Ext.getCmp(myForm.id + '_modifyRefusedButton');
//				var confirmButton = Ext.getCmp(myForm.id + '_confirmHi1Button');
//				confirmButton.hide();
				var confirmModifyByRefused = Ext.getCmp(myForm.id + '_confirmChangeForRefusedButtonId');
				var rejectModifyByRefused = Ext.getCmp(myForm.id + '_rejectChangeForRefusedButtonId');
				
				Ext.Ajax.request({				// Llamar al servlet para que cargue los datos antes de mostrarlos.
					url : '/FrontDAPI/LoadHiState',
					method: 'POST',
					params: {
						hi1RequestPkId: record.get('HI1_REQUEST_PK_ID')	// Pasamos el parametro PK_ID
					},
					success: function (result, request) {
						/*Dependiendo del estado de la peticion, mostraremos el bot�n de Editar o no*/
						if (result.responseText == hi1.globalVariables.hiStateEditando || result.responseText == hi1.globalVariables.hiStateConfirmado ||
								result.responseText == hi1.globalVariables.hiStateEnviado || result.responseText == hi1.globalVariables.hiStateCerrado || 
								result.responseText == front.globalVariables.hiStateCerradoTemporal ||
								result.responseText == hi1.globalVariables.hiStateCerradoRechazo || 
								result.responseText == front.globalVariables.hiStateModificacionPtevalidar ||
								result.responseText == front.globalVariables.hiStateModificacionConfirmada ||
								result.responseText == front.globalVariables.hiStateModificacionRechazada ||
								(result.responseText == hi1.globalVariables.hiStateVistoAdmin && !ad.actionVariables.MJConfirmarPetIlc)) {
							if((result.responseText == hi1.globalVariables.hiStateEnviado || result.responseText == front.globalVariables.hiStateModificacionRechazada) &&
									ad.actionVariables.ADActionCambioPorRechazoILC){
								modifyByRefused.setHidden(false);
							}
							if(result.responseText == front.globalVariables.hiStateModificacionPtevalidar){//comprobar el atributo del directorio activo
								if(ad.actionVariables.ADActionConfirmarCambioPorRechazoILC){
									confirmModifyByRefused.setHidden(false);
								}
								if(ad.actionVariables.ADActionRechazarCambioPorRechazoILC){
									rejectModifyByRefused.setHidden(false);
								}
								
							}
								editButton.setHidden(true);
								/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
								 * correspondiente al boton de Editar*/
								//myForm.dockedItems.getAt(0).hide();
						} else {
							editButton.setHidden(false);
						}
						
						
						
					},
					callback: function(result, request){
						/*Para borrar el peque�o toolbar que aparece debajo del formulario del Mandamiento Judicial
						 * correspondiente al boton de Editar*/
						var warrantForm = Ext.getCmp(myForm.id+'_warrantFormPanel');
						warrantForm.dockedItems.getAt(0).hide();
													 
						// Deshabilitamos los botones	    	
						Ext.getCmp(myForm.id + '_resetWarrantFileButtonId').setDisabled(true);	//boton de resetMandamiento
						
						/*Dependiendo de si el tipo de Dato Aportado es 1 o 8, debemos mostrar el prefijo de 34,
						 * en caso contrario, no debemos mostrarlo*/
						var countryCode = Ext.getCmp(myForm.id + '_countryCode');
						var prefijo = Ext.getCmp(myForm.id + '_PhoneCode_label');
						if (record.get('HI1_REQUEST_TYPE_ID') == 3){	//Si la peticion a mostrar es Interceptacion Telefonica
							if (record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaFijo 
									|| record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaMovil){
								countryCode.setHidden(false);
							} else {
								countryCode.setHidden(true);
							}
						}

						enableForm(myForm, record.get('HI1_REQUEST_TYPE_ID'));
						makeNoEditable(myForm, record.get('HI1_REQUEST_TYPE_ID'));			//Hacemos el formulario no editable
						
						//Cargamos los combos
						loadStores(record, network, intCriteria);
						
						Ext.Ajax.request({				// Llamar al servlet para que cargue los datos antes de mostrarlos.
							url : '/Hi1ControlModule/LoadHi1RequestData',
							method: 'POST',
							params: {
								hi1RequestPkId: record.get('HI1_REQUEST_PK_ID')	// Pasamos el parametro PK_ID
							},
							success: function (result, request) {
								//Formamos el record entero de datos
								var json = doJSON(result.responseText);
								var keys = [];
								for(var key in json){
									keys.push(key);
								}
								for(keyPosition in keys){
									var value = json[keys[keyPosition]];
									if (record.data[keys[keyPosition]] == undefined){
										record.data[keys[keyPosition]]=value;
									}
								}
								/*Cargaremos los datos relativos al juzgado*/
								initCourtCombos(record.get('COURT_ID'), record.get('WARRANT_PK_ID'), myForm.id);					
								
								/* Metodo de ExtJs que carga los datos del formulario a partir de un datamodel
								 * mapeando los campos del datamodel con aquellos campos del formulario cuyo nombre
								 * coincide con el atributo 'name' del componente o con su 'itemId' */
								form.loadRecord(record);

								priority.setValue(record.get('HI1_PRIORITY_ID'));
								comments.setValue(record.get('CSP_MESSAGE'));
								commentsToAdmin.setHidden(!ad.actionVariables.ILCVerComentarioAdmin);					
								commentsToAdmin.setValue(record.get('COMMENTS_TO_ADMIN'));
								
								
								liidFormatCombo.setValue(record.get('LI_LIID_FORMAT_ID'));
								
								if(record.get('LI_LIID_FORMAT_ID') == 2){
									manualLiidText.setValue(record.get('FINAL_LIID'));
									manualLiidText.setDisabled(false);
								}else{
									manualLiidText.setDisabled(true);
								}
								
								niv.setValue(record.get('NIV'));
								
								intCriteria.setValue(record.get('INTERCEPTION_CRITERIA_ID'));
								network.setValue(record.get('NETWORK_ID'));

								if(record.get('REJECTION_CAUSE') && Ext.getCmp(gridId+'_rejectFormPanel'+'_rejectTextArea').readOnly== true){
									Ext.getCmp(gridId+'_rejectFormPanel'+'_rejectTextArea').setValue(record.get('REJECTION_CAUSE'));
								}
								
								
								//TODO, cargar tambien el ID del adjunto del mandamiento
								//console.log('valor del adjunto del mandamiento: hi1.customForm: '+ record.get('WARRANT_ATTACHMENT_ID'));
								loadWarrant(myForm.id, record.get('WARRANT_PK_ID'), record.get('COURT_ID'), record.get('PROCEDURE_NUMBER'), record.get('PROCEDURE_TYPE_ID'),
										record.get('CSP_ID'), record.get('WARRANT_DOCUMENT_DATE'), record.get('WARRANT_FILENAME'), record.get('WARRANT_ID_XML'), json.COD_GRUPO,
										record.get('NUM_REF_INTERNA'));
							
								cspcombo.setValue(record.get('CSP_ID'));
								cspcombo.setHidden(true);
								tipoPeticion.setValue(record.get('HI1_REQUEST_TYPE_ID'));
								
								warrantAtachmentIdHidden.setValue(record.get('WARRANT_ATTACHMENT_ID'));											
								
								/*Cargamos el warrant_pk_id que usaremos para el filtrado del combo de mandamientos.*/
								warrantIdHidden.setValue(record.get('WARRANT_PK_ID'));	
								
								warrantFile.button.setDisabled(true);
								
								/*Dependiendo de si el tipo de Dato Aportado es 1 o 8, debemos mostrar el prefijo de 34,
								 * en caso contrario, no debemos mostrarlo*/
								if (record.get('HI1_REQUEST_TYPE_ID') == 3){	
									//Si la peticion a mostrar es Interceptacion Telefonica
									if (record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaFijo || record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaMovil){
											var countryCode = Ext.getCmp(myForm.id + '_countryCode');
											var prefijo = Ext.getCmp(myForm.id + '_PhoneCode_label');	
											countryCode.setValue(record.get('COUNTRY_ID'));
											if(record.get('COUNTRY_ID') == 1){
												Ext.apply(Ext.getCmp(myForm.id+'_inputFieldType_3'),{ vtype :'phoneCodeSpainValidator'});
											} else {
												prefijo.setText('+');
												Ext.getCmp(myForm.id+'_inputFieldType_3').setValue(record.get('INPUT_FIELD_VALUE'));
												Ext.apply(Ext.getCmp(myForm.id+'_inputFieldType_3'),{ vtype :'numTelValidator'});
											}
									}
									/*Vamos a sustituir el nombre del field*/
									if (record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaFijo){
										Ext.getCmp(myForm.id+'_inputFieldType_3').setFieldLabel("<b>Tel&eacute;fono Fijo</b>");
									} else if(record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaImsi){
										Ext.getCmp(myForm.id+'_inputFieldType_3').setFieldLabel("<b>IMSI</b>");
										Ext.getCmp(myForm.id+'_inputFieldType_3').vtype = 'imsiValidator';
									} else if (record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaImei){
										Ext.getCmp(myForm.id+'_inputFieldType_3').setFieldLabel("<b>IMEI</b>");
										//Ext.getCmp(myForm.id+'_inputFieldType_3').vtype = 'imeiValidator';
										Ext.getCmp(myForm.id+'_inputFieldType_3').vtype = applyImeiValidatorByOrg();
									} else if (record.get('INTERCEPTION_CRITERIA_ID') == front.globalVariables.intCriteriaMovil){
										Ext.getCmp(myForm.id+'_inputFieldType_3').setFieldLabel("<b>Tel&eacute;fono M&oacute;vil</b>");
									}
								}
								
								//Funcion para mostrar el label de mandamiento original recibido.
								showOriginalWarrantLabel(myForm.id, record.get('ORIGINAL_WARRANT_DATE'), myForm.id);
								
								/*En caso de que el estado de la incidencia lo permita y el usuario tenga permisos, mostramos el boton
								* que permite la creacion de incidencias desde el modulo de HI1*/
								var hiStateId = record.get('HI_STATE_ID');
								if(hiStateId==front.globalVariables.hiStateConfirmado
										|| hiStateId==front.globalVariables.hiStateEnviado
										|| hiStateId==front.globalVariables.hiStateCerrado
										|| hiStateId==front.globalVariables.hiStateCerradoTemporal
										|| hiStateId==front.globalVariables.hiStateCerradoRechazo
										|| hiStateId==front.globalVariables.hiStateModificacionConfirmada
										|| hiStateId==front.globalVariables.hiStateModificacionRechazada){
									if(ad.actionVariables.ILCCreateInc) {
										var button = myForm.down('component[itemId="sgi.create.button"]');
										//var toolBar = myForm.down('component[itemId="botonera_hi1"]');
										//toolBar.setHidden(false);
										button.show();
									}
								}
								
								if(ad.actionVariables.ADActionVerTodasIncSGI && record.get('INCIDENCE_COUNT') > 0){
									var buttonShowInc = myForm.down('component[itemId="sgi.showIncidences"]');
									buttonShowInc.show();
									}
								
								
								//En las modificaciones por rechazo la fecha minima debe ser la del dia en la que se crearon las peticiones
								if(!modifyByRefused.isHidden() || !rejectModifyByRefused.isHidden()){
									dateFieldFromData = Ext.getCmp(myForm.id+'_fromDate');
									dateFieldFromData.setMinValue(record.get('CREATION_DATE'));
									Ext.getCmp(myForm.id+'_fromHour').validate();
									dateFieldFromData.validate();
								}
							},
							callback: function(result, request){
							
								if (record.get('HI1_REQUEST_TYPE_ID') == 3){					 
									var intMode = Ext.getCmp(myForm.id + '_idComboInterceptionMode');
									intMode.setDisabled(false);
									intMode.setValue(record.get('INTERCEPTION_MODE_ID'));
									var isStereo = Ext.getCmp(myForm.id + '_idComboIsStereo');
									isStereo.setValue(record.get('DELIVERY_AUDIO_TYPE_ID'));
								}
							}
						}); 
					}
				}); 
	    		
	    	}
	    }
	});
	hi1DataFormPanel.setTitle('');
	return hi1DataFormPanel;
}

/**
 * Funcion para habilitar los campos deshabilitados
 * @param myForm
 * @param inputFieldType
 */

function enableForm(myForm, inputFieldType){
	
	if (inputFieldType == 1){
		
		var fromHour = Ext.getCmp(myForm.id +'_fromHour');
		var toHour = Ext.getCmp(myForm.id +'_toHour');
		
		fromHour.setDisabled(false);
		toHour.setDisabled(false);
		fromHour.setEditable(false);
		fromHour.setReadOnly(true);
		toHour.setEditable(false);
		toHour.setReadOnly(true);
		
		
	} else if (inputFieldType == 2){
		
		var fromHour = Ext.getCmp(myForm.id +'_fromHour');
		var toHour = Ext.getCmp(myForm.id +'_toHour');
		
		fromHour.setDisabled(false);
		toHour.setDisabled(false);
		fromHour.setEditable(false);
		fromHour.setReadOnly(true);
		toHour.setEditable(false);
		toHour.setReadOnly(true);
		
	} else if (inputFieldType == 3){
		
		var fromHour = Ext.getCmp(myForm.id +'_fromHour');
		var toHour = Ext.getCmp(myForm.id + '_toHour');
		
		fromHour.setDisabled(false);
		toHour.setDisabled(false);
		fromHour.setEditable(false);
		fromHour.setReadOnly(true);
		toHour.setEditable(false);
		toHour.setReadOnly(true);
		
	}

}


/**
 * Panel para el motivo de RECHAZO de la peticion seleccionada del grid.
 **/
Ext.define('hi1RejectFormPanel', {
	extend:'Ext.form.Panel', 
	
	initComponent: function () {
		var me = this;
		Ext.apply(me, {
	
			 width:'95%',
			 border: true,
			 anchor: '95%',
			 bodyPadding: '10,20,10,20',
			 collapseMode : 'mini',
			 collapsed: true,
			 buttonAlign: 'right',
			 defaults: {
				 // applied to each contained panel
				 labelAlign: 'top',
			 },
			 items: [
		         {
		   			width: '100%',
			    	height:'95%',
			    	id: me.id+'_rejectTextArea',
			        xtype: 'textareafield', 							        
			        fieldLabel: '<b>Motivo del rechazo</b>',
			        allowBlank: false,
			        maxLength: 500,
			        enforceMaxLength: true
			 	 }
			 ],
			 bbar:[
			       {xtype: 'tbfill'},
			  	 	{
			  		 xtype: 'button',
			     	  	 id:me.id+'_aceptarRechazo',
			           text: 'Aceptar',
			           formBind: true,
			           handler: function(){
			         	  var grid = Ext.getCmp(me.attributes.gridId);
			         	  var selectedRecord = grid.getSelectionModel().getSelection()[0];
			         	  
			         	  var progresoRechazo = Ext.MessageBox.wait('Rechazando la peticion');
			         	  
			         	  Ext.Ajax.request({
			  					 url : 'RejectHi1Request',
			  					 method: 'POST',
			  					 params: {
			  						hi1RequestPkId : selectedRecord.data.HI1_REQUEST_PK_ID,
			  						rejectCause: Ext.getCmp(me.id+'_rejectTextArea').getValue()
			  					 },
			  					 success: function (result,request)
			  					 {
			  						 var json = doJSON(result.responseText);
			  						 if(json.success){
			  							 
			  							 /* Al rechazar la petici�n tendremos que cambiar el valor de la variable oculta 'hi1PrevStatus'
			  							  ya que no nos interesa revertir a ese valor cuando cerremos la ventana.*/
			  							 Ext.getCmp(me.attributes.gridId+'_hi1PrevStatus').setValue(0);
			  							
			  							 var title = 'INFO';
			  							 var msgInfo = 'La peticion seleccionada ha sido rechazada.';
			  							 var windInfo = hi1CreateWindowInfoOnWindow(title, msgInfo , me.attributes.gridId+'_datosPeticion', front.globalVariables.INFO, me.attributes.gridId);
			  							 windInfo.show();		  										
			  							 
			  						 }else{	  						 	
			  							var title = 'ERROR';
			 							var msgError = 'No se ha podido rechazar la peticion seleccionada';
			 							var windError = hi1CreateWindowInfo(title, msgError , me.attributes.gridId, front.globalVariables.ERROR);
			 							windError.show();	
			  						 }
			  						 
			  					 },
			  					 failure: function (result,request){
			  						 progresoRechazo.close();
			  						 
			  						 var title = 'ERROR';
		 							 var msgError = 'No se ha podido rechazar la peticion seleccionada';
		 							 var windError = hi1CreateWindowInfo(title, msgError , me.attributes.gridId, front.globalVariables.ERROR);
		 							 windError.show();	 
			  						 
			  						 
			  						 Ext.Ajax.request({
			  							 url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet rejectRequest',
			  							 method: 'POST'
			  						 });  
			  						 return;
			  					 },
			  					 callback: function(result, request){
			  						 progresoRechazo.close();	  						
			  						 Ext.getCmp(me.attributes.gridId).refreshNode(selectedRecord);
			  					 }
			  				 });  
			           }
			  	 	}
			       ]
		
		});
		
	me.callParent(arguments);
}
});	

/**
 * Funcion en la que cargamos los combos para la visualizacion de los datos de una peticion
 * hi1.customForms.js
 * @param cspCombo
 * @param service
 * @param datoAportado
 * @param record
 * @param crId
 */
function loadStores(record, network, intCriteria){
	
	/*Carga del combo de Dato Aportado*/
	intCriteria.getStore().load({
		params: {
			'hi1_request_type_id': record.get('HI1_REQUEST_TYPE_ID')
		}
	});

	/*Combo de Network (Red)*/
	network.getStore().load({
		params: {
			'interc_crit_id': record.get('INTERCEPTION_CRITERIA_ID')
		}
	});
	
}
/**
 * Funcion para crear el formulario de datos de la peticion
 * @param hi1FormId
 * @param hi1PkId
 */
function datosPeticionProrrogasCeses(hi1FormId, hi1PkId, isCese){
		//	0003128: [HI1] Visualizaci�n de objetivo en ceses y prorrogas
	//recogemos los datos de la petici�n
	//se recogen de copia de peticiones porque vienen m�s limpios y tienen success
	Ext.Ajax.request({
	  	url : '/Hi1ControlModule/LoadHi1RequestCopyData',
		method: 'POST',
		params: {
			hi1RequestPkId: hi1PkId 
	    },
	    success: function (result, request) {
	    	
	    	var json = doJSON(result.responseText);
	    	if(json.success){
	    		//parseamos los datos que vienen con formato JSON
	    		data = JSON.parse(getParametro(json.parametros, "Hi1Request").valor);
	    		var mainPanel = Ext.getCmp(hi1FormId);
	    		//despues de actualizar cada campo con los de la petici�n, los ponemos en readOnly para que solo se puedan ver
	    		var priority = Ext.getCmp(hi1FormId+'_idComboPriorities');
				var niv = mainPanel.down('component[itemId="front.field.NIV"]');
				var liidFormatCombo = mainPanel.down('component[itemId="front.combos.hi1LiidFormat"]');
				var manualLiidText = mainPanel.down('component[itemId="front.field.manualLiid"]');
	    		
	    		//priority.setValue(data.HI1_PRIORITY_ID);
	    		//priority.setReadOnly(true);
	    		
	    		//0004075 Se establece la prioridad al valor por defecto (Normal) y editable para prorrogas y ceses
	    		priority.setValue(front.priorityType.normal);
	    		priority.setReadOnly(false);
	    		priority.setEditable(true);
	    		
	    		liidFormatCombo.setDisabled(true);
	    		liidFormatCombo.setValue(data.LI_LIID_FORMAT_ID);
	    		
	    		
	    		manualLiidText.setDisabled(true);
	    		
	    		if(data.LI_LIID_FORMAT_ID == 2){
	    			manualLiidText.setValue(data.FINAL_LIID);
	    		}
	    		
	    		niv.setValue(data.NIV);
	    		if(isCese){
	    			niv.setHidden(true);
	    			niv.setDisabled(true);
	    		}
	    		
	    		//creamos el formulario de datos de la peticion
	    		var formType = 'front.hi1InputForm_'+data.HI1_REQUEST_TYPE_ID;
				var inputFormAdd = Ext.create(formType, {
					  id: hi1FormId+'_inputForm_'+data.HI1_REQUEST_TYPE_ID,
					  attributes:{
						  fpId: hi1FormId
					  }
				  });
				//a�adimos el formulario que hemos creado antes
				Ext.getCmp(hi1FormId+'_requestFieldset').add(inputFormAdd);
				
	    		Ext.getCmp(hi1FormId+'_idComboCSP').setHidden(true);
	    		
	    		comboTipoPeticion = Ext.getCmp(hi1FormId+'_idComboTipoPeticion');
	    		comboTipoPeticion.setValue(data.HI1_REQUEST_TYPE_ID);
	    		comboTipoPeticion.setReadOnly(true);
	    		
	    		if (data.HI1_REQUEST_TYPE_ID == 3){					 
					var intMode = Ext.getCmp(hi1FormId+'_idComboInterceptionMode');
					intMode.setDisabled(false);
					intMode.setValue(data.INTERCEPTION_MODE_ID);
					intMode.setReadOnly(true);
					var isStereo = Ext.getCmp(hi1FormId+'_idComboIsStereo');
					isStereo.setValue(data.DELIVERY_AUDIO_TYPE_ID);
					isStereo.setReadOnly(true);
				}
	    		
	    		
	    		
				if (data.HI1_REQUEST_TYPE_ID == 3){	//Si la peticion a mostrar es Interceptacion Telefonica
					var countryCode = Ext.getCmp(hi1FormId+'_countryCode');
					var prefijo = Ext.getCmp(hi1FormId+ '_PhoneCode_label');
					if (data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaFijo 
							|| data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaMovil){
						countryCode.setHidden(false);
					} else {
						countryCode.setHidden(true);
					}
					
				}
				
				intCriteria = Ext.getCmp(hi1FormId+'_interceptionCriteriaId');
	    		intCriteria.setDisabled(false);
				network = Ext.getCmp(hi1FormId+'_inputFieldType_networkId');
				
				
				/*Carga del combo de Dato Aportado*/
				intCriteria.getStore().load({
					params: {
						'hi1_request_type_id': data.HI1_REQUEST_TYPE_ID
					},
					callback: function(){
						intCriteria.setValue(data.INTERCEPTION_CRITERIA_ID);
						intCriteria.setReadOnly(true);
					}
				});
				
				/*Combo de Network (Red)*/
				network.getStore().load({
					params: {
						'interc_crit_id': data.INTERCEPTION_CRITERIA_ID
					},
					callback: function(){
						network.setValue(data.NETWORK_ID);
						network.setReadOnly(true);
					}
				});
				
				if (data.HI1_REQUEST_TYPE_ID == 3){
					//Si la peticion a mostrar es Interceptacion Telefonica
					if (data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaFijo || data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaMovil){
							var countryCode = Ext.getCmp(hi1FormId + '_countryCode');
							var prefijo = Ext.getCmp(hi1FormId + '_PhoneCode_label');
							

							countryCode.setReadOnly(true);
							countryCode.setEditable(false);
							var countryId = parseInt(data.COUNTRY_ID);
							countryCode.setValue(countryId);
							countryCode.setReadOnly(true);
							if(data.COUNTRY_ID == 1){
								var inputValue = data.INPUT_FIELD_VALUE;
								Ext.apply(Ext.getCmp(hi1FormId+'_inputFieldType_3'),{ vtype :'phoneCodeSpainValidator'});
								Ext.getCmp(hi1FormId+'_inputFieldType_3').setValue(inputValue);
								
							} else {
								prefijo.setText('+');
								Ext.apply(Ext.getCmp(hi1FormId+'_inputFieldType_3'),{ vtype :'numTelValidator'});
								Ext.getCmp(hi1FormId+'_inputFieldType_3').setValue(data.INPUT_FIELD_VALUE); 
								
							}
							
					}else{
						Ext.getCmp(hi1FormId+'_inputFieldType_3').setValue(data.INPUT_FIELD_VALUE); 
					}
					if (data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaFijo){
						Ext.getCmp(hi1FormId+'_inputFieldType_3').setFieldLabel("<b>Tel&eacute;fono Fijo</b>");
					} else if(data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaImsi){
						Ext.getCmp(hi1FormId+'_inputFieldType_3').setFieldLabel("<b>IMSI</b>");
						Ext.getCmp(hi1FormId+'_inputFieldType_3').vtype = 'imsiValidator';
					} else if (data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaImei){
						Ext.getCmp(hi1FormId+'_inputFieldType_3').setFieldLabel("<b>IMEI</b>");
						//Ext.getCmp(hi1FormId+'_inputFieldType_3').vtype = 'imeiValidator';
						Ext.getCmp(hi1FormId+'_inputFieldType_3').vtype = applyImeiValidatorByOrg();
					} else if (data.INTERCEPTION_CRITERIA_ID == front.globalVariables.intCriteriaMovil){
						Ext.getCmp(hi1FormId+'_inputFieldType_3').setFieldLabel("<b>Tel&eacute;fono M&oacute;vil</b>");
					}
					Ext.getCmp(hi1FormId+'_inputFieldType_3').setReadOnly(true);
				}else if (data.HI1_REQUEST_TYPE_ID == 1){
					Ext.getCmp(hi1FormId+'_inputFieldType_1').setValue(data.INPUT_FIELD_VALUE);
				}
	    	}else{
	    		callWritelogError(front.modules.hi1_module, '-- ERROR al recuperar los datos en el servlet LoadHi1RequestCopyData', false);
	    	}
	    }, 
	    failure: function(result, request) {
	    	callWritelogError(front.modules.hi1_module, '-- ERROR en la llamada al servlet LoadHi1RequestCopyData', false);
	    }							    
  });
}