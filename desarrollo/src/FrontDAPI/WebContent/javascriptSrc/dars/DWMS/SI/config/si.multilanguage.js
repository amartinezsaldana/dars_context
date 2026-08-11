/**Definimos el texto para el modulo de sistema de gestion de incidencias*/
Ext.define('front.multilanguage.sgi.incidenceForm.fieldSets',{
	statics:{
		datosUser : {
			es: 'Datos del usuario'
		},
		datosInc: {
			es: 'Datos de la incidencia'
		},
		datosCierre: {
			es: 'Datos de cierre'
		},
		datosRechazo: {
			es: 'Datos rechazo'
		}
	}
}
);

Ext.define('front.multilanguage.sgi.incTypePanel.fields',{
	statics:{
		courtCombo_emptyText : {
			es: 'Seleccione Juzgado..'
		},
		courtCombo_label : {
			es: 'Juzgado'
		},
		procTypeCombo_emptyText : {
			es: 'Seleccione tipo de procedimiento..'
		},
		procTypeCombo_label : {
			es: 'Tipo de Procedimiento'
		},
		cspsCombo_label: {
			es: 'Operadora'
		},
		cspsCombo_emptyText: {
			es: 'Seleccione operadora..'
		},
		leaCombo_label: {
			es: 'Sistema de Monitorizaci&oacute;n'
		},
		leaCombo_emptyText: {
			es: 'Seleccione sistema..'
		},
		drId_label : {
			es: 'DR ID asociado'
		},
		ilcId_label: {
			es: 'ILC ID asociado'
		},
		procNumber_label:{
			es: 'N&uacute;mero de procedimiento'
		}
	}
}
);

Ext.define('front.multilanguage.sgi.incidenceForm.fields',{
	statics:{
		codGrupo : {
			es: 'C&oacute;digo de grupo'
		},
		codUser: {
			es: 'C&oacute;digo de usuario'
		},
		contactPhone: {
			es: 'Tel&eacute;fono de contacto'
		},
		contactMail:{
			es: 'Email de contacto'
		},
		incDate:{
			es: 'Fecha de la incidencia'
		},
		incHour:{
			es: 'Hora de la Incidencia'
		},
		incDate_reject:{
			es: 'Fecha de rechazo de la incidencia'
		},
		incHour_reject:{
			es: 'Hora de rechazo de la Incidencia'
		},
		incDate_close:{
			es: 'Fecha de cierre de la incidencia'
		},
		incHour_close:{
			es: 'Hora de cierre de la Incidencia'
		},
		incType:{
			es: 'Tipo de incidencia'
		},
		incState:{
			es: 'Estado de la incidencia'
		},
		txtArea_short_desc:{
			es: 'Resumen de la Incidencia'
		},
		txtArea_short_desc_emptyText:{
			es: 'Introduzca un breve resumen de la incidencia.'
		},
		newTxtArea:{
			es: 'Descripci&oacute;n detallada de la incidencia'
		},
		newTxtArea_emptyText:{
			es: 'Introduzca los datos adicionales de la incidencia...'
		},
		rejectTxtArea:{
			es: 'Motivo de rechazo'
		},
		rejectTxtArea_emptyText:{
			es: 'Introduzca el motivo de rechazo de la incidencia...'
		},
		closeTxtArea:{
			es: 'Descripci&oacute;n del cierre de la incidencia'
		},
		closeTxtArea_emptyText:{
			es: 'Introduzca el motivo del cierre de la incidencia...'
		},
		updloadAttach_label:{
			es: 'Adjuntos de la incidencia'
		},
		updloadAttach_button:{
			es: 'Subir nuevo adjunto'
		},
		updloadRejectAttach_label:{
			es: 'Adjunto de rechazo'
		},
		updloadRejectAttach_button:{
			es: 'Subir adjunto'
		},
		uploadCloseAttach_label:{
			es: 'Adjunto de cierre'
		},
		uploadCloseAttach_button:{
			es: 'Subir adjunto'
		}
	}
}
);

Ext.define('front.multilanguage.sgi.incidenceForm.buttons',{
	statics:{
		createInc_text: {
			es: 'Crear'
		},
		editInc_text : {
			es: 'Editar'
		},
		confirm_editInc_text:{
			es: 'Aceptar'
		},
		rejectInc_text : {
			es: 'Rechazar'
		},
		closeInc_text : {
			es: 'Cerrar'
		},
		processInc_text:{
			es: 'Tramitar'
		},
		cancel_text:{
			es: 'Cancelar'
		},
		download_text:{
			es: 'Descargar'
		}
	}
});

Ext.define('front.multilanguage.sgi.messages.windowText',{
	statics:{
		title_error:{
			es: 'ERROR'
		},
		title_info:{
			es: 'INFO'
		},
		title_warning:{
			es: 'ALERTA'
		},
		msg_attach_maxLength_error:{
			es: "La longitud del fichero es demasiado grande, el m&aacute;ximo son 200 MB"
		},
		msg_inc_edit_ok:{
			es: "Se ha modificado la incidencia correctamente."
		},
		msg_inc_edit_fail:{
			es: "Se ha producido un error al editar la incidencia."
		},
		msg_inc_creation_ok:{
			es: "Incidencia creada correctamente."
		},
		msg_inc_creation_fail:{
			es: "Se ha producido un error al crear la incidencia."
		},
		msg_reject_inc_alert:{
			es: "Es necesario adjuntar algun archivo o al menos un comentario para rechazar la incidencia."
		},
		msg_reject_inc_ok:{
			es: "Se ha rechazado la incidencia correctamente."
		},
		msg_reject_inc_fail:{
			es: "Se ha producido un error al rechazar la incidencia."
		},
		msg_close_inc_alert:{
			es: "Es necesario adjuntar algun archivo o al menos un comentario para cerrar la incidencia."
		},
		msg_close_inc_ok:{
			es: "Se ha cerrado la incidencia correctamente."
		},
		msg_close_inc_fail:{
			es: "Se ha producido un error al cerrar la incidencia."
		},
		msg_confirm_inc_ok:{
			es: "Se ha confirmado la incidencia correctamente."
		},
		msg_confirm_inc_fail:{
			es: "Se ha producido un error al confirmar la incidencia."
		},
		msg_attach_download_fail:{
			es: "Se ha producido un error al confirmar la incidencia."
		},
		msg_attach_delete_fail:{
			es: "Se ha producido un error al confirmar la incidencia."
		},
		msg_attach_upload_fail:{
			es: "Se ha producido un error al subir el adjunto."
		},
		msg_attach_move_fail:{
			es: "Incidencia creada pero con errores en los adjuntos, editela y añadalos de nuevo, si el problema persiste contacte con el equipo de soporte."
		}
	}
});

Ext.define('front.multilanguage.sgi.text.grid',{
	statics:{
		column_states:{
			//es: 'Estado de la Incidencia'
			es: 'Estado'
		},
		column_reference_number:{
			es: 'N&uacute;mero de referencia'
		},
		column_creation_date:{
			es: 'Fecha de creaci&oacute;n'
		},
		column_short_desc:{
			es: 'Resumen de la Incidencia'
		},
		column_inc_type:{
			es: 'Tipo de Incidencia'
		}
	}
});
