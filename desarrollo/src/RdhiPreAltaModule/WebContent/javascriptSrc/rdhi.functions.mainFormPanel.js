///* CLASE QUE CONTIENE LAS FUNCIONES UTILIZADAS EN EL PANEL PRINCIPAL DE RDHI */
//

/*Funcion que carga el combo de servicio del formulario simple*/
//function onCspSelectNoServiceBlock(obj, fpId) {
//
//	var service = Ext.getCmp(fpId + '_idComboServices_datosPeticionForm');
//	var comboInputField = Ext
//			.getCmp(fpId + '_idComboInputField_datosAportados');
//	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
//	var csp_id = Ext.getCmp(fpId + '_idComboCsps_datosPeticionForm').getValue();
//
//	service.getStore().load({
//		params : {
//			'csp_id' : csp_id
//		}
//	});
//
//	service.enable();
//
//	var service_id = service.getValue();
//	var input_id = comboInputField.getValue();
//
//	var resp;
//	if (service_id != null && input_id != null) {
//		Ext.Ajax.request({
//			url : 'CheckOnCspChange',
//			method : 'POST',
//			params : {
//				service_id : service_id,
//				input_id : input_id
//			},
//			success : function(result) {
//				resp = result.responseText;
//				if (resp == null) {
//					service.clearValue();
//					service.clearInvalid();
//					service.store.clearFilter(false); // limpiamos el filtro
//														// de busqueda del combo
//
//					comboInputField.disable();
//					comboInputField.clearValue();
//					comboInputField.clearInvalid();
//					comboInputField.store.clearFilter(false);
//
//					catalogueRequest.getStore().loadData([], false);
//
//					// eliminar el formulario que hubiese
//					removeInputForm(fpId + '_datosPeticion_fieldset');
//				}
//			}
//		});
//	}
//}

/* Funcion que carga el combo de input field del formulario simple */
//function onServiceSelectNoServiceBlock(obj, fpId) {
//	var comboInputField = Ext
//			.getCmp(fpId + '_idComboInputField_datosAportados');
//	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
//
//	comboInputField
//			.getStore()
//			.load(
//					{
//						params : {
//							'csp_id' : Ext.getCmp(
//									fpId + '_idComboCsps_datosPeticionForm')
//									.getValue(),
//							'service_id' : Ext
//									.getCmp(
//											fpId
//													+ '_idComboServices_datosPeticionForm')
//									.getValue()
//						}
//					});
//
//	comboInputField.enable();
//	comboInputField.clearValue();
//	comboInputField.clearInvalid();
//	comboInputField.store.clearFilter(false); // limpiamos el filtro de
//												// busqueda del combo
//
//	catalogueRequest.getStore().loadData([], false);
//
//	// eliminar el formulario que hubiese
//	removeInputForm(fpId + '_datosPeticion_fieldset');
//}

/* Funcion que carga el combo de input field del formulario generacion HIA */
//function onServiceSelectNoServiceBlockHIA(obj, fpId) {
//	var comboInputField = Ext
//			.getCmp(fpId + '_idComboInputField_datosAportados');
//
//	comboInputField
//			.getStore()
//			.load(
//					{
//						params : {
//							'csp_id' : Ext.getCmp(
//									fpId + '_idComboCsps_datosPeticionForm')
//									.getValue(),
//							'service_id' : Ext
//									.getCmp(
//											fpId
//													+ '_idComboServices_datosPeticionForm')
//									.getValue()
//						}
//					});
//
//	comboInputField.enable();
//	comboInputField.clearValue();
//	comboInputField.clearInvalid();
//	comboInputField.store.clearFilter(false); // limpiamos el filtro de
//												// busqueda del combo
//
//	// eliminar el formulario que hubiese
//	removeInputForm(fpId + '_datosPeticion_fieldset');
//}
//
//// Funcion que se ejecuta cuando se selecciona el input field que se va a
//// rellenar
//function onInputFieldSelectNoServiceBlock(obj, fpId) {
//
//	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
//
//	var serv_id = Ext.getCmp(fpId + '_idComboServices_datosPeticionForm')
//			.getValue();
//
//	var input_id = Ext.getCmp(fpId + '_idComboInputField_datosAportados')
//			.getValue();
//
//	catalogueRequest.getStore().load({
//		params : {
//			'service_id' : serv_id,
//			'input_field_id' : input_id
//		}
//	});
//
//	catalogueRequest.enable();
//	getInputField(obj, fpId + '_datosPeticion_fieldset', input_id);
//
//}
//
//// Esta funcion es la de generacion HIA
//function onInputFieldSelect(obj, fpId) {
//
//	var catalogueRequest = Ext.getCmp(fpId + '_idComboCatalogueRequests');
//
//	var serv_id = Ext.getCmp(fpId + '_idComboServices_datosPeticionForm')
//			.getValue();
//
//	var input_id = Ext.getCmp(fpId + '_idComboInputField_datosAportados')
//			.getValue();
//
//	catalogueRequest.getStore().load({
//		params : {
//			'service_id' : serv_id,
//			'input_field_id' : input_id
//		}
//	});
//
//	catalogueRequest.enable();
//	getInputFieldComboHIA(obj, fpId + '_datosPeticion', fpId, input_id);
//
//}

// Funcion que obtiene el input field necesario para la peticion
//function getInputFieldComboHIA(obj, fpId, parent, input_id) {
//
//	// codigo de limpieza
//	try {
//		var inputFormToAddId = Ext.getCmp(parent).attributes.formToAddId;
//
//		if (inputFormToAddId != '') {
//			var formDateId = Ext.getCmp(parent).attributes.formDateId;
//			if (formDateId != '') {
//
//				Ext.getCmp(fpId).remove(Ext.getCmp(formDateId), true);
//				Ext.getCmp(parent).attributes.formDateId = '';
//
//			}
//			Ext.getCmp(fpId).remove(Ext.getCmp(inputFormToAddId));
//			Ext.getCmp(parent).attributes.formToAddId = '';
//			Ext.getCmp(parent).updateLayout();
//		}
//	} catch (error) {
//		console.log("Error limpiando el formulario");
//	}
//	// End codigo limpieza
//
//	// Se anade el campo extra
//	formType = 'front.inputForm_' + input_id;
//
//	formToAdd = Ext.create(formType, {
//		id : fpId + '_inputForm_' + input_id,
//		attributes : {
//			fpId : fpId
//		}
//	});
//
//	Ext.getCmp(fpId).add(formToAdd);
//
//	/*
//	 * Anadimos el formulario que contiene los combos de fechas y horas salvo
//	 * para los tipos 21 y 22
//	 */
//	if (input_id != 21 && input_id != 22) {
//		formDate = Ext.create('front.dateForm', {
//			id : fpId + '_dateForm' + '_inputForm_' + input_id,
//			attributes : {
//				fpId : fpId
//			}
//		});
//		Ext.getCmp(fpId).add(formDate);
//		Ext.getCmp(parent).attributes.formDateId = formDate.id;
//	}
//
//	// Almacenamos el id de los formularios anadidos para luego poder
//	// eliminarlos en el modo edicion del formulario
//	Ext.getCmp(parent).attributes.formToAddId = formToAdd.id;
//
//}
//
//// Funcion que obtiene el input field necesario para la peticion
//function getInputField(obj, fpId, input_id) {
//
//	// Limpiamos el campo extra si ya habia uno
//	removeInputForm(fpId);
//
//	// Si es la peticion 9Z01 hace falta que adjunte un archivo
//	// if (paramInputFieldTypeId.valor == 99) // 99 => ID de este tipo de input
//	// field en la tabla INPUT_FIELD_TYPES
//	// {
//	// Ext.getCmp(fpId+'_additionalFile').allowBlank = false;
//	// //Validamos para comprobar si el fichero se ha aNadido y activar o
//	// desactivar el boton de envio
//	// Ext.getCmp(fpId+'_additionalFile').validate();
//	// }
//	// else
//	// Ext.getCmp(fpId+'_additionalFile').allowBlank = true;
//
//	// Se anade el campo extra
//	formType = 'front.inputForm_' + input_id;
//
//	formToAdd = Ext.create(formType, {
//		id : fpId + '_inputForm_' + input_id,
//		attributes : {
//			fpId : fpId
//		}
//	});
//
//	Ext.getCmp(fpId).add(formToAdd);
//
//	/*
//	 * Anadimos el formulario que contiene los combos de fechas y horas salvo
//	 * para los tipos 21 y 22
//	 */
//	if (input_id != 21 && input_id != 22) {
//		formDate = Ext.create('front.dateForm', {
//			id : fpId + '_dateForm' + '_inputForm_' + input_id,
//			attributes : {
//				fpId : fpId
//			}
//		});
//		Ext.getCmp(fpId).add(formDate);
//		Ext.getCmp(fpId).attributes.formDateId = formDate.id;
//	}
//
//	// Almacenamos el id de los formularios anadidos para luego poder
//	// eliminarlos en el modo edicion del formulario
//	Ext.getCmp(fpId).up('panel').attributes.formToAddId = formToAdd.id;
//
//}
//
//// Funcion que elimina el formulario que habia, si estaba definido.
//// formToAdd contendra el formulario que se esta mostrando
//function removeInputForm(fpId) {
//
//	try {
//		var inputFormToAddId = Ext.getCmp(fpId).attributes.formToAddId;
//
//		if (inputFormToAddId != '') {
//			var formDateId = Ext.getCmp(fpId).attributes.formDateId;
//			if (formDateId != '') {
//
//				Ext.getCmp(fpId).remove(Ext.getCmp(formDateId), true);
//				Ext.getCmp(fpId).attributes.formDateId = '';
//
//			}
//			Ext.getCmp(fpId).remove(Ext.getCmp(inputFormToAddId));
//			Ext.getCmp(fpId).attributes.formToAddId = '';
//			Ext.getCmp(fpId).updateLayout();
//		}
//	} catch (error) {
//		console.log("Error limpiando el formulario");
//	}
//}

//function onButtonAnadirClicked(obj, fpId) {
//
//	var catalogueRequest = Ext.getCmp(fpId + '_HIAgrid');
//	//TODO Revisar preAltaRequest
//	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
//	var formularioId = Ext.getCmp(fpId).up('panel').attributes.formToAddId;
//	var formularioFecha = Ext.getCmp(fpId).attributes.formDateId;
//	var arrayDatos = Ext.getCmp(formularioId).items.items; // Array con los
//															// campos de los
//															// datos aportados
//	var input_id = Ext.getCmp(fpId + '_idComboInputField_datosAportados')
//			.getValue();
//
//	// Validador
//	// Formula que valida si el dato no es correcto
//	var validadorDatos = function(p, q, r, s) {
//		// alert("p: " + p + "\nq: " + q + "\nr: " + r + "\ns: " + s);
//		return !((!p && !q && !r && s) || (!p && !q && r && s) || (p && !q && r && s));
//	};
//
//	for (index = 0; index < arrayDatos.length; ++index) {
//		// alert(arrayDatos[index].fieldLabel);
//		arrayDatos[index].safeWasValid = (arrayDatos[index].wasValid === undefined) ? true
//				: arrayDatos[index].wasValid;
//		arrayDatos[index].safeOptional = (arrayDatos[index].allowBlank === undefined) ? true
//				: arrayDatos[index].allowBlank;
//		if (validadorDatos(arrayDatos[index].value == '',
//				arrayDatos[index] == null, arrayDatos[index].safeOptional,
//				arrayDatos[index].safeWasValid)) {
//			/*
//			 * if ((arrayDatos[index].value == '' || arrayDatos[index].value ==
//			 * null) && arrayDatos[index].initialConfig.allowBlank == false &&
//			 * !arrayDatos[index].wasValid){
//			 */
//			Ext.create('rdhi.infoMessage').show(
//					'Error en campo de entrada',
//					arrayDatos[index].fieldLabel
//							+ " no tiene un valor correcto")
//			return false;
//		}
//	}
//
//	var arrayOld = preAltaRequest.getStore().data.items; // Array con los
//															// datos que habia
//															// en el grid de
//															// presalta
//															// anteriormente
//
//	// Concatenamos los datos aportados
//	var datos = "";
//	for (i in arrayDatos) {
//		if (arrayDatos[i].value != "") {
//			if (arrayDatos[i].xtype != 'button') {
//				datos += arrayDatos[i].value + " ";
//			}
//		} else {
//			datos += "-" + " ";
//		}
//	}
//
//	var datos_format = "";
//	var fechaInicio = "";
//	var fechaFin = "";
//
//	if (input_id == 11 || input_id == 13) {
//		datos_format += arrayDatos[0].value + ",";
//		datos_format += arrayDatos[7].rawValue + " ";
//	} else if (input_id == 15) {
//		datos_format += arrayDatos[0].value + "-";
//		datos_format += arrayDatos[1].value + "/";
//		datos_format += arrayDatos[3].value + "/";
//		if (arrayDatos[2].value == null) {
//			datos_format += "";
//		} else {
//			datos_format += arrayDatos[2].value;
//		}
//	} else if (input_id == 16 || input_id == 18) {
//		datos_format += arrayDatos[0].value + ":";
//		datos_format += arrayDatos[1].value;
//	} else if (input_id == 10) {
//		datos_format += arrayDatos[1].value + " ";
//		datos_format += arrayDatos[3].value;
//	} else if (input_id == 21 || input_id == 22) {
//		datos_format += arrayDatos[0].value + "-";
//		datos_format += arrayDatos[1].value;
//		var fecha = arrayDatos[2].rawValue + ' ' + arrayDatos[3].rawValue;
//		fechaInicio = Ext.Date.parse(fecha, 'd/m/Y H:i');
//	} else {
//		for (i in arrayDatos) {
//			if (arrayDatos[i].value != "") {
//				if (arrayDatos[i].xtype != 'button') {
//					if ((i == (arrayDatos.length - 1))
//							|| (arrayDatos[1].xtype == 'button')) { // Si es el
//																	// ultimo
//																	// elemento
//																	// no
//																	// concatenamos
//																	// -
//						datos_format += arrayDatos[i].value;
//					} else {
//						datos_format += arrayDatos[i].value + "-";
//					}
//				}
//			}
//		}
//	}
//
//	var selected = catalogueRequest.getSelectionModel().getSelection();
//
//	if (input_id != 21 && input_id != 22) {
//		var dato_fecha = Ext.getCmp(formularioFecha).items.items; // Array con
//																	// los
//																	// campos
//																	// del
//																	// formulario
//																	// de fecha
//		// Fecha inicio con fecha + hora
//
//		// Por si hay algun contador 'i' para no hacer conflictos.
//		for (var fechasArrayContador = 0; fechasArrayContador < dato_fecha.length; fechasArrayContador++)
//			if (!dato_fecha[fechasArrayContador].wasValid) {
//				Ext.create('rdhi.errorMessage').show(
//						"Error en campo de fecha",
//						"Un dato en los campos de fechas no es correcto.\nCampo: "
//								+ dato_fecha[fechasArrayContador].fieldLabel);
//				return;
//			}
//
//		var stringFechaInicio = dato_fecha[0].rawValue + ' '
//				+ dato_fecha[1].rawValue;
//		fechaInicio = Ext.Date.parse(stringFechaInicio, 'd/m/Y H:i:s');
//
//		// Fecha final con fecha + hora
//		var stringFechaFin = dato_fecha[2].rawValue + ' '
//				+ dato_fecha[3].rawValue;
//		fechaFin = Ext.Date.parse(stringFechaFin, 'd/m/Y H:i:s');
//	}
//
//	var csp_id = Ext.getCmp(fpId + '_idComboCsps_datosPeticionForm').getValue();
//
//	Ext.Ajax
//			.request({
//				url : 'LoadCspShow',
//				params : {
//					csp_id : csp_id
//				},
//				success : function(response) {
//
//					var csp_show = response.responseText;
//					var arraySelected = [];
//					for (i in selected) {
//						arraySelected[i] = {
//							consulta : selected[i],
//							PREALTA_SHOW : selected[i].data.CATALOGUE_REQUEST_SHOW,
//							DATO_APORTADO : datos_format,
//							DATO_APORTADO_FORMAT : datos,
//							FECHA_INICIO : fechaInicio,
//							HORA_INICIO : fechaInicio,
//							FECHA_FIN : fechaFin,
//							HORA_FIN : fechaFin,
//							CSP_SHOW : csp_show,
//							CSP_ID : csp_id,
//							INPUT_FIELD_TYPE_ID : input_id
//						};
//					}
//
//					// Comprueba que no se repitan valores en el campo de datos
//					// aportados para el mismo tipo de peticion
//					for (i in arrayOld) {
//						for (j in arraySelected) {
//							// Misma consulta, mismo dato aportado y mismo csp
//							if (arrayOld[i].data.PREALTA_SHOW == arraySelected[j].PREALTA_SHOW
//									&& arrayOld[i].data.DATO_APORTADO == arraySelected[j].DATO_APORTADO
//									&& arrayOld[i].data.CSP_SHOW == arraySelected[j].CSP_SHOW) {
//								arraySelected.splice(j, 1);
//								break;
//							}
//						}
//					}
//
//					var arrayFinal = arraySelected.concat(arrayOld);
//
//					preAltaRequest.getStore().loadData(arrayFinal);
//					preAltaRequest.doLayout();
//				}
//			});
//}

//function clearHashMap() {
//	Ext.Ajax.request({
//		url : 'ClearHashMap',
//		method : 'POST'
//	});
//}

//function onButtonGuardarClicked(obj, fpId, progressBar) {
//
//	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
//	var date = new Date();
//	var fecha = Ext.Date.format(date, 'YmdHisO');
//	var year = Ext.Date.format(date, 'Y');
//
//	var selected = preAltaRequest.getSelectionModel().getSelection();
//	var total = selected.length;
//	var correcto = 0;
//	var incorrecto = 0;
//	var no_repetido = 0;
//
//	var csp_string = "";
//	var dict = {};
//	for (i in selected) {
//		var csp = selected[i].data.CSP_ID;
//		if (!dict[csp]) {
//			dict[csp] = csp;
//			csp_string = csp_string + csp + " ";
//		}
//	}
//
//	Ext.Ajax
//			.request({
//				// Obtiene el prealta_pk_id para todos los csp
//				url : 'GetPrealtaPkId',
//				method : 'POST',
//				params : {
//					'csp_string' : csp_string,
//					'date' : fecha,
//					'year' : year
//				},
//				success : function(resultado) {
//					var dict_prealtas = JSON.parse(resultado.responseText);
//
//					if (Object.keys(dict_prealtas).length == 0) {
//						// FALTA
//						// mensaje de error, no ha podido sacar el prealta_pk_id
//						return;
//					}
//					var c = 0;
//					var max = selected.length - 1;
//					for (i in selected) {
//
//						// Comprueba que sea el mismo csp
//						var csp_id = selected[i].data.CSP_ID;
//
//						var input_id = selected[i].data.INPUT_FIELD_TYPE_ID;
//						var fecha1 = Ext.Date.format(
//								selected[i].data.FECHA_INICIO, 'Ymd');
//						var hora1 = Ext.Date.format(
//								selected[i].data.HORA_INICIO, 'HisO');
//						var fecha2 = Ext.Date.format(
//								selected[i].data.FECHA_FIN, 'Ymd');
//						var hora2 = Ext.Date.format(selected[i].data.HORA_FIN,
//								'HisO');
//
//						Ext.Ajax
//								.request({
//									url : 'InsertPreAlta',
//									method : 'POST',
//									params : {
//										'input_field_type_id' : input_id,
//										'csp_id' : csp_id,
//										'cr_id' : selected[i].data.PREALTA_SHOW,
//										'start_date' : fecha1 + hora1,
//										'end_date' : fecha2 + hora2,
//										'dato_aportado' : selected[i].data.DATO_APORTADO_FORMAT,
//										'prealta_pk_id' : dict_prealtas[csp_id]
//									},
//									success : function(result) {
//										progressBar.updateProgress(c / max,
//												(c + 1) + " de " + (max + 1),
//												true);
//										c++;
//										var resp = result.responseText;
//										if (resp != 0) {
//											correcto++;
//											if (correcto + incorrecto == total) {
//												if (correcto == 1) {
//													progressBar.close();
//													Ext
//															.create(
//																	'rdhi.infoMessage')
//															.show(
//																	"Atenci&oacute;n",
//																	correcto
//																			+ " petici&oacute;n se ha insertado correctamente en la Base de Datos");
//												} else {
//													progressBar.close();
//													Ext
//															.create(
//																	'rdhi.infoMessage')
//															.show(
//																	"Atenci&oacute;n",
//																	correcto
//																			+ " peticiones se han insertado correctamente en la Base de Datos");
//												}
//											}
//										} else {
//											incorrecto++;
//											if (correcto + incorrecto == total) {
//												if (correcto == 0) {
//													progressBar.close();
//													Ext
//															.create(
//																	'rdhi.errorMessage')
//															.show('ERROR',
//																	'No se ha podido insertar ninguna petici&oacute;n en la Base de Datos');
//												} else if (no_repetido == 1) {
//													progressBar.close();
//													Ext
//															.create(
//																	'rdhi.infoMessage')
//															.show(
//																	"Atenci&oacute;n",
//																	correcto
//																			+ " petici&oacute;n se ha insertado correctamente en la Base de Datos");
//												} else {
//													progressBar.close();
//													Ext
//															.create(
//																	'rdhi.infoMessage')
//															.show(
//																	"Atenci&oacute;n",
//																	correcto
//																			+ " peticiones se han insertado correctamente en la Base de Datos");
//												}
//											}
//										}
//									},
//									error : function(result) {
//										progressBar.updateProgress(c / max,
//												(c + 1) + " de " + (max + 1),
//												true);
//										c++;
//										incorrecto++;
//										if (correcto + incorrecto == total) {
//											if (correcto == 0) {
//												progressBar.close();
//												Ext
//														.create(
//																'rdhi.errorMessage')
//														.show('ERROR',
//																'No se ha podido insertar ninguna petici&oacute;n en la Base de Datos');
//											} else if (no_repetido == 1) {
//												progressBar.close();
//												Ext
//														.create(
//																'rdhi.infoMessage')
//														.show(
//																"Atenci&oacute;n",
//																correcto
//																		+ " petici&oacute;n se ha insertado correctamente en la Base de Datos");
//											} else {
//												progressBar.close();
//												Ext
//														.create(
//																'rdhi.infoMessage')
//														.show(
//																"Atenci&oacute;n",
//																correcto
//																		+ " peticiones se han insertado correctamente en la Base de Datos");
//											}
//										}
//									}
//								});
//					}
//				}
//			});
//}

//function onButtonEliminarClicked(obj, fpId) {
//
//	var preAltaRequest = Ext.getCmp(fpId + '_peticionCdCatalogue_grid');
//
//	var selected = preAltaRequest.getSelectionModel().getSelection();
//
//	for (i in selected) {
//		preAltaRequest.getStore().remove(selected[i]);
//	}
//
//}
//
//function onFechaInicio(obj, fpId) {
//	var horaInicio = Ext.getCmp(fpId + '_fromHour');
//
//	horaInicio.enable();
//
//	horaInicio.setValue('00:00:00');
//	if (Ext.getCmp(fpId + '_fromHour').getValue() <= Ext.getCmp(
//			fpId + '_toHour').getValue()) {
//		Ext.getCmp(fpId + '_toHour').clearInvalid();
//	}
//	horaInicio.clearInvalid();
//	horaInicio.store.clearFilter(false); // limpiamos el filtro de busqueda
//											// del combo
//
//}
//
//function onFechaFinal(obj, fpId) {
//	var horaFinal = Ext.getCmp(fpId + '_toHour');
//
//	horaFinal.enable();
//
//	horaFinal.setValue('23:59:59');
//	if (Ext.getCmp(fpId + '_fromHour').getValue() <= Ext.getCmp(
//			fpId + '_toHour').getValue()) {
//		Ext.getCmp(fpId + '_fromHour').clearInvalid();
//	}
//	horaFinal.clearInvalid();
//	horaFinal.store.clearFilter(false); // limpiamos el filtro de busqueda del
//										// combo
//
//}
//
//function onSelectRequest(obj, fpId, selected) {
//	var gridVisualizacionIzq = Ext.getCmp(fpId + '_visualizacionGridIzquierda');
//	var gridVisualizacionDer = Ext.getCmp(fpId + '_visualizacionGridDerecha');
//
//	var prealta_pk_id = selected.data.PREALTA_PK_ID;
//
//	gridVisualizacionDer.prealta_pk_id = prealta_pk_id;
//
//	rdhi.StoreVisualizacionPreAltaRequest.load({
//		params : {
//			'prealta_pk_id' : prealta_pk_id,
//			'currentPage' : 1
//		}
//	});
//
//}

//function onDeSelectRequest(obj, fpId, selected) {
//
//	var gridVisualizacionIzq = Ext.getCmp(fpId + '_visualizacionGridIzquierda');
//	var gridVisualizacionDer = Ext.getCmp(fpId + '_visualizacionGridDerecha');
//
//	gridVisualizacionDer.getStore().loadData([]);
//	gridVisualizacionDer.getView().refresh();
//
//}

//function onRejectHIAButtonClick(id, selectionModel) {
//	if (selectionModel.hasSelection()) {
//		var rows = selectionModel.getSelection();
//		for (i = 0; i < rows.length; i++) {
//			var row = rows[i];
//			Ext.Ajax.request({
//				url : 'RejectHIA',
//				params : {
//					'prealta_request_id' : row.get('PREALTA_REQUEST_ID')
//				},
//				success : function(response) {
//					var text = response.responseText;
//					Ext.create('rdhi.infoMessage').show('HIA',
//							"Petici&oacute;n rechazada.");
//					var gridDerecha = Ext.getCmp(id
//							+ '_visualizacionGridDerecha');
//					gridDerecha.getStore().reload();
//				}
//			});
//		}
//	} else {
//		// FALTA
//	}
//}

//function onNextFormButtonClick(id, selectionModel) {
//	if (selectionModel.hasSelection()) {
//		var rows = selectionModel.getSelection();
//		for (i = 0; i < rows.length; i++) {
//			Ext.Ajax.request({
//				url : '/RdhiPreAltaModule/generacionHIA.jsp',
//				params : {
//					'csp_id' : rows[i].get('CSP_ID'),
//					'input_id' : rows[i].get('INPUT_FIELD_TYPE_ID'),
//					'dato_aportado' : rows[i].get('DATO_APORTADO'),
//					'start_date' : rows[i].get('START_DATE'),
//					'end_date' : rows[i].get('END_DATE')
//				}
//			});
//		}
//	} else {
//	}
//}

//function onDoubleClickRequestedRedirect(obj, id) {
//	Ext.Ajax
//			.request({
//				url : '/RdhiPreAltaModule/generacionHIA.jsp',
//				method : 'POST',
//				success : function(result, request) {
//					var json = doJSON(result.responseText);
//					if (json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null) {
//						//rdhi.saveAudit(rdhi.globalVariables.auditValidateUser, 0); // Guardamos en la auditoria la validacion
//									// del usuario
//					} else if (result.responseText
//							.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null) {
//						showSessionExpiredWindow();
//					} else {
//						var msg = getParametro(json.parametros, 'msg').valor;
//						Ext.create('rdhi.errorMessage').show('ERROR', msg);
//						Ext.Ajax
//								.request({
//									url : 'WriteLog?error_info=error&mensaje=Success False en el servlet Validar',
//									method : 'POST'
//								});
//					}
//
//				},
//				failure : function(result, request) {
//					Ext.create('rdhi.errorMessage').show('Error RDHI',
//							'No se ha podido validar la identidad del usuario');
//					Ext.Ajax
//							.request({
//								url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet Validar',
//								method : 'POST'
//							});
//					return;
//				}
//			});
//
//}

//function generateDocButtonHandler(selectionModel) {
//	if (selectionModel.hasSelection()) {
//		var row = selectionModel.getSelection()[0];
//		//console.log('Id seleccionado:', row.get('PREALTA_PK_ID'));
//
////		window.open('LoadDataForWordDoc?prealta_id=' + row.get('PREALTA_PK_ID')
////				+ '&prealta_name=' + row.get('PREALTA_ID'), '_blank');
//		Ext.DomHelper.append(document.body, {
//            tag: 'iframe',
//            id:'generateDocIframe',
//            frameBorder: 0,
//            width: 0,
//            height: 0,
//            css: 'display:none;visibility:hidden;height:0px;',
//            src: 'LoadDataForWordDoc?prealta_id=' + row.get('PREALTA_PK_ID')+ '&prealta_name=' + row.get('PREALTA_ID')
//        });
//
//	} else {
//		Ext.create('rdhi.infoMessage').show("Atenci&oacute;n",
//				"Debe seleccionar una prealta.");
//	}
//
//}

// Funcion que filtra el combo de Localidades al seleccionar una Provincia en la
// Info de las direcciones
//function onProvinceAddressSelect(obj, fpId) {
//	var id = obj.getId().substring(fpId.length + 1);
//	id = id.substring(0, 18); // Nos quedamos con la primera parte del id para
//								// identificar si es un domicilio de instalacion
//								// o de facturacion
//	var townAddress = Ext.getCmp(fpId + '_' + id + 'Town_'+ rdhi.globalVariables.rdhiUserTypeName + '_'+ front.globalVariables.rdhiRequestId);
//
//	townAddress.getStore().load({
//		params : {
//			'province_code' : obj.getValue()
//		}
//	});
//
//	townAddress.enable();
//	townAddress.clearValue();
//	townAddress.clearInvalid();
//	townAddress.store.clearFilter(false); // limpiamos el filtro de busqueda
//											// del combo
//}
