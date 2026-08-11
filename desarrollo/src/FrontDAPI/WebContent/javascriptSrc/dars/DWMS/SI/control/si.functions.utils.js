/**
 * Funcion para recuperar el nombre del fichero de la ruta obtenida de un campo fileField
 * @param fieldValue
 * @returns showValue
 */
function getFileNameValue(fieldValue){
	//Nos quedamos con el nombre del archivo solamente
	var showValue = fieldValue.substring(fieldValue.lastIndexOf("\\") + 1); 
	return showValue;
}

/**
 * Funcion para comprobar si el usuario del sistema de incidencias es un admin o no
 * @returns {Boolean}
 */
function isSgiAdmin(){
	var bool = false;
	if(ad.actionVariables.ADActionTramitarIncidenciaSGI && ad.actionVariables.ADActionCerrarIncidenciaSGI){
		bool = true;
	}
	return bool;
}

/**
 * Funcion para comprobar si la longitud de un fichero es valida antes de subirlo.
 * @param fileField
 * @param maxFileSize
 * @returns {Boolean}
 * Detalles: -> http://extjs-senchatouch.com/index.php/2015/12/08/file-field-validate-file-size-and-type/
 */
function IsValidFileSize(fileField, maxFileSize){
	var sizeInMB = 0;
	if (Ext.ieVersion > 0 && Ext.ieVersion <= 9) {
		sizeInMB = fileField.fileInputEl.dom.size / (1024 * 1024);
	}else if((Ext.ieVersion === 0 || Ext.ieVersion > 9) &&
			fileField.fileInputEl.dom.files.length > 0){
		sizeInMB = fileField.fileInputEl.dom.files[0].size / (1024 * 1024);
	}
	if(sizeInMB>0){
		if (sizeInMB <= maxFileSize) {
			return true;
		} 
	}
	return false;
}


/**
 * Funcion para insertar los datos en las tablas de auditoria
 * @param incPkId
 * @param auditActionCode
 */
function callAuditSgi(incPkId, auditActionCode){
	Ext.Ajax.request({
		url: "/SGIControlModule/LoadIncAuditData",
		//Pasamos como parametro el PkId del mandamiento seleccionado
		method: 'POST',
		params: {
			inc_pk_id: incPkId
		},
		success: function (result,request)
		{
			var json = doJSON(result.responseText);
			if (json.success){
				var incRefNumber = getParametro(json.parametros, 'ref_number').valor;
				//var auditDate = getParametro(json.parametros, 'audit_date').valor;
				front.AuditSgi(auditActionCode, front.globalVariables.connectedUserName, incRefNumber, front.globalVariables.codGrupo);
				callWritelogInfo(front.modules.sgi_module, '-- Insertado correctamente la auditoria de incidencias', false);
			}else{
				callWritelogError(front.modules.sgi_module, '-- Error al insertar la auditoria de la incidencia', false);
			}
		},
		failure: function(){
			callWritelogError(front.modules.sgi_module, '-- error al insertar la auditoria de la incidencia (servletError)', false);
		}
	});
}
