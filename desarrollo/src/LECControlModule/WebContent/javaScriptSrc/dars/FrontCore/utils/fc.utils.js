/**
 * 
 */
/**
 * Funcion encargada de parsear a JSON, comprobando previamente que la sesion no ha expirado.
 * @param {String} stringData Cadena a parsear.
 */
const doJSON = stringData => {
    try {
        let jsonData = '';
        //si en la respuesta no va el contenido de index.jsp
        //NOTA: Cuando la sesi�n ha expirado, stringData lleva el c�digo contenido en index.jsp
        if (!stringData.match('<script type="text/javascript" src="js/ext-all.js"></script>')) {
            stringData = stringData.split('\r').join('\\r');
            stringData = stringData.split('\n').join('\\n');
            jsonData = Ext.util.JSON.decode(stringData);
        }
        return jsonData;
    } catch (err) {
        // Variables de la excepcion serian, err.message, err.description.
        Message.Slide.short(dv.ml.messageUtiles.errorMensaje[App.Language], Color.Red);
        WriteLog.error(Utiles.Modules.SilcDataViewer, 'Ha producido un error en el proceso: ' + err.message, false);
    }
};


/**
 * Metodo utlilizado para obtener el parametro con clave determinada de entre una array de parametros
 */
const getParametro = (array, clave) => {
	for(var i=0; i<array.length; i++){
		var param=array[i];
		if(param.clave==clave)
			return param;
	}
	return null;
}


/**** LOGS ***/
/**
 * Metodo para insertar en el log un mensaje de info desde frontEnd.
 * @param moduleName
 * @param message
 * @param auditFlag
 */
function callWritelogInfo(moduleName, message, auditFlag){
	Ext.Ajax.request({
		url : '/'+moduleName+'/WriteLog',
		method: 'POST',
		params:{
			error_info: 'info',
			mensaje: message,
			audit: auditFlag
		}
	});
}

/**
 * Metodo para insertar en el log un mensaje de error desde frontEnd.
 * @param moduleName
 * @param message
 * @param auditFlag
 */
function callWritelogError(moduleName, message, auditFlag){
	Ext.Ajax.request({
		url : '/'+moduleName+'/WriteLog',
		method: 'POST',
		params:{
			error_info: 'error',
			mensaje: message,
			audit: auditFlag
		}
	});
}