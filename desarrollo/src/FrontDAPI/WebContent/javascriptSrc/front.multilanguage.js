/*************************FRONT DAPI***************************/
Ext.define('front.multilanguage.frontDAPI.panelPdf', {
	statics:{
		pdfView: {
			es: 'Visualizaci&oacute;n del PDF de Mandamiento'
		}
	}
});

Ext.define('front.multilanguage.frontDAPI.warrantForm', {
	statics:{
		titleForm: {
			es: 'Datos del Mandamiento Judicial'
		},
		province: {
			es: 'Provincia'
		},
		province_emptyText: {
			es: 'Seleccione Provincia...'
		},
		town: {
			es: 'Localidad del Juzgado'
		},
		town_emptyText: {
			es: 'Seleccione Localidad...'
		},
		judge: {
			es: 'Juzgado'
		},
		judge_emptyText: {
			es: 'Seleccione Juzgado...'
		},
		procedureType: {
			es: 'Tipo de Procedimiento'
		},
		procedureType_emptyText: {
			es: 'Seleccione Tipo de Procedimiento...'
		},
		procedureNumber: {
			es: 'N&uacute;mero de Procedimiento'
		},
		csp: {
			es: 'Operadora'
		},
		csp_emptyText: {
			es: 'Seleccione Operadora...'
		},
		system: {
			es: 'Sistema de Monitorizaci&oacute;n'
		},
		system_emptyText: {
			es: 'Seleccione Sistema...'
		},
		warrantDate: {
			es: 'Fecha del Mandamiento Judicial'
		},
		warrantAttachment: {
			es: 'Archivo del Mandamiento'
		},
		originalWarrant: {
			es: 'Original del Mandamiento Recibido'
		},
		userGroups: {
			es: 'Grupo'
		}
	}
});


Ext.define('front.multilanguage.frontDAPI.petitionSimpleForm',{
		statics:{
			csp: {
				es: 'Operadora'
			},
			service: {
				es: 'Servicio'
			},
			data: {
				es: 'Dato Aportado'
			}
		}
	}
);

Ext.define('front.multilanguage.frontDAPI.drPanel',{
	statics:{
		titleForm: {
			es: 'Solicitud de Conservaci&oacute;n de Datos',
		},
		hiaCatalogue:{
			es: 'Cat&aacute;logo de peticiones HIA'
		}
	}
}
);
Ext.define('front.multilanguage.frontDAPI.petitionForm',{
	statics:{
		titleForm: {
			es: 'Datos de la Petici&oacute;n'
		},
		priority: {
			es: 'Prioridad de la Petici&oacute;n'
		},
		beforeRequestId: {
			es: 'Identificador de la Petici&oacute;n Anterior Relacionada (Opcional)'
		},
		deliveryHIA: {
			es: 'Punto de Entrega HIA (Opcional)'
		},
		deliveryHIB: {
			es: 'Punto de Entrega HIB (Opcional)'
		},
		csp: {
			es: 'Operadora'
		},
		service: {
			es: 'Servicio'
		},
		data: {
			es: 'Dato Aportado'
		},
		bloqueServicio: {
			es: 'Bloque del Servicio'
		},
		respuestaSolicitada: {
			es: 'Respuesta Solicitada (Opcional)'
		}
	}
});

Ext.define('front.multilanguage.frontDAPI.drPetitionsGrid',{
	statics:{
		titleForm: {
			es: 'Peticiones de Conservaci&oacute;n de Datos a Enviar',
		},
		addInfoButton: {
			es: 'A&ntilde;adir Informaci&oacute;n Adicional'
		},
		eliminarPeticionesTooltip: {
			es: 'Eliminar peticiones seleccionadas'
		},
		csp: {
			es: 'Operadora'
		},
		consulta: {
			es: 'Consulta'
		},
		data: {
			es: 'Dato Aportado'
		},
	    fechaInicio: {
    	   es: 'Fecha de Inicio'
        },
        horaInicio: {
    	   es: 'Hora de Inicio'
        },
        fechaFinal: {
    	   es: 'Fecha final'
        },
        horaFinal: {
    	   es: 'Hora final'
        },
        filters: {
	       es: 'Limpiar Filtros'
	    }
	}
});

Ext.define('front.multilanguage.frontDAPI.hi1Form', {
	statics: {
		titleForm:{
            es: 'Datos de la Petici&oacute;n'
       },
       csp:{
    	   es: 'Operadora'
       },
       priority :{
    	   es: 'Prioridad de la Petici&oacute;n'
       },
       tipoPeticion: {
    	   es: 'Tipo de Petici&oacute;n'
       },
       modoInterceptacion: {
    	   es: 'Modo de Interceptaci&oacute;n'
       },
       email: {
    	   es: 'Email'
       },
       fechaInicial: {
    	   es: 'Fecha Inicial'
       },
       fechaFinal: {
    	   es: 'Fecha Final'
       },
       horaInicial: {
    	   es: 'Hora Inicial'
       },
       horaFinal: {
    	   es: 'Hora Final'
       },
       textoInternet: {
    	   es: 'Conexi&oacute;n'
       },
       tipoDato: {
    	   es: 'Tipo de Dato Aportado'
       },
       dato: {
    	   es: 'Dato'
       },
       tipoRed: {
    	   es: 'Red'
       },
       isStereo: {
    	   es: 'Modo de Audio'
       }
	}
});

/*************************WARRANT MODULE***************************/
Ext.define('front.multilanguage.warrantModule.confirmForm', {
	   statics:{
	       titleDR:{
	           es: 'Peticiones CD' 
	       },
	       titleLI:{
	           es: 'Peticiones IL' 
	       },
	       titleWindow: {
	    	   es: 'Datos del Mandamiento Judicial'
	       }
	   }
	});

Ext.define('front.multilanguage.warrantModule.grid', {
	   statics:{
	       buttonAddHi1: {
	    	   es: 'A&ntilde;adir peticiones de Intervenci&oacute;n '
	       },
	       buttonAddHia: {
	    	   es: 'A&ntilde;adir solicitudes de Conservaci&oacute;n de Datos'
	       },
	       buttonCopyWarrant: {
	    	   es: 'Copia de peticiones del mandamiento. '
	       },
	       buttonWarrantConfirmation: {
	    	   es: 'Confirmaci&oacute;n de Mandamientos'
	       }
	   }
	});

Ext.define('front.multilanguage.warrantModule.copyWarrant', {
	 statics:{
		 copyButton:{
			es: 'Copiar' 
		 },
		 closeButton:{
			 es: 'Cancelar'
		 }	 
	 }
});

/*************************RDHI CONTROL MODULE***************************/

Ext.define('front.multilanguage.rdhiControlModule.grid', {
	statics:{
			titleIncidenceWindow: {
				es: 'Incidencias - Conservaci&oacute;n de datos'
			}
		}
});

/*************************HI1 CONTROL MODULE***************************/
Ext.define('front.multilanguage.hi1ControlModule.form', {
	   statics:{
	       title1: {
	    	   es: 'Solicitudes de Intervenci&oacute;n'
	       },
	       title2: {
	    	   es: 'Datos del Mandamiento Judicial'
	       },
	       buttonAnadir: {
	    	   es: 'A&ntilde;adir'
	       }, 
	       cancelButton: {
	    	   es: 'Cancelar'
	       },
	       prorrogaTitle: {
	    	   es: 'Pr&oacute;rroga de la Petici&oacute;n'
	       },
	       ceseTitle: {
	    	   es: 'Cese de la Petici&oacute;n'
	       },
	       sendButton: {
	    	   es: 'Enviar'
	       },
	       changeForRefusedButton: {
	    	   es: 'Modificar por Rechazo'
	       },
	       aceptChangeForRefusedButton: {
	    	   es: 'Aceptar Cambios'
	       },
	       confirmChangeForRefusedButton: {
	    	   es: 'Confirmar Cambios'
	       },
	       rejectChangeForRefusedButton: {
	    	   es: 'Rechazar Cambios'
	       }
	   }
	});

Ext.define('front.multilanguage.hi1ControlModule.hi1Requestsgrid', {
	statics:{
	       titleGrid:{
	    	   es: 'Peticiones de Intervenci&oacute;n a Enviar'
	       },
	       sendButton: {
	    	   es: 'Enviar Solicitudes'
	       },
	       tipoPeticion: {
	    	   es: 'Tipo de Petici&oacute;n'
	       },
	       tipoDatoAportado: {
	    	   es: 'Tipo de Dato Aportado'
	       },
	       datoAportado: {
	    	   es: 'Dato Aportado'
	       },
	       fechaInicio: {
	    	   es: 'Fecha de Inicio'
	       },
	       horaInicio: {
	    	   es: 'Hora de Inicio'
	       },
	       fechaFinal: {
	    	   es: 'Fecha final'
	       },
	       horaFinal: {
	    	   es: 'Hora final'
	       },
	       filters: {
	    	   es: 'Limpiar Filtros'
	       },
	       buttonDelete: {
	    	   es: 'Eliminar Peticiones'
	       },
	       addInfoButton: {
	    	   es: 'A&ntilde;adir Informaci&oacute;n Adicional'
	       },
	       addInfoTitle: {
	    	   es: 'Informaci&oacute;n Adicional de la Petici&oacute;n',
	       }
	       
	}
});

Ext.define('front.multilanguage.hi1ControlModule.grid', {
	statics:{
			titleIncidenceWindow: {
				es: 'Incidencias - Intervenci&oacute;n'
			}
		}
});

/************GRID DUPLICADOS********************/
Ext.define('front.multilanguage.gridDuplicated', {
	statics:{
		titleGrid:{
			es: 'Peticiones existentes en el sistema'
		},
		column_warrant_date:{
			es: 'Fecha del mandamiento'
		},
		column_warrant_creation_date:{
			es: 'Fecha de creaci�n del mandamiento'
		},
		column_creation_date:{
			es: 'Fecha de creaci\u00f3n'
		},
		column_start_date:{
			es: 'Fecha inicial'
		},
		column_end_date:{
			es: 'Fecha final'
		},
		column_dr_id:{
			es: 'DR Id'
		},
		column_user:{
			es: 'Creada por usuario:'
		},
		column_data_type:{
			es: 'Tipo de dato'
		},
		column_input_data:{
			es: 'Dato aportado'
		},
		column_proc_number:{
			es: 'N\u00ba procedimiento'
		},
		column_warrant_number:{
			es: 'N\u00ba mandamiento judicial'
		},
		column_cr_petition:{
			es: ' Petici\u00f3n'
		},
		column_csp:{
			es:'Operadora'
		},		
		column_monitoring_state:{
			es: 'Estado de monitorizaci\u00f3n'
		},
		column_state:{
			es: 'Estado'
		},
		column_court:{
			es: 'Juzgado'
		},
		column_province:{
			es: 'Provincia'
		},
		column_town:{
			es: 'Localidad'
		}
	}
});

/**************Modulo de Evidencia Legal**********************/
Ext.define('front.multilanguage.Le', {
	statics:{
		downloadLeButtonTooltip:{
			es: 'Descargar Evidencia Legal'
		},
		textFormNoValido:{
			es: 'El formulario no es v&aacute;lido. Revise los datos introducidos '
		},
		titleFueraDeCatalogo:{
			es: 'INFO'
		},
		textFueraDeCatalogo:{
			es: 'Las peticiones seleccionadas no est&aacute;n disponibles para esta operadora '
		}
	}
});

/**************Mensajes INFO******************/
Ext.define('front.multilanguage.copyRequest', {
	statics:{
		titleFormNoValido:{
			es: 'INFO'
		},
		textFormNoValido:{
			es: 'El formulario no es v&aacute;lido. Revise los datos introducidos '
		},
		titleFueraDeCatalogo:{
			es: 'INFO'
		},
		textFueraDeCatalogo:{
			es: 'Las peticiones seleccionadas no est&aacute;n disponibles para esta operadora '
		}
	}
});


/*******/
Ext.define('front.multilanguage.warrant.window', {
	statics:{
		titleWarning:{
			es: 'WARNING'
		},
		textInfoWindowProcValidator:{
			es: 'No se pueden a&ntildeadir peticiones de intervenci&oacuten a este mandamiento debido a su n&uacutemero de procedimiento '
		},
	}
});