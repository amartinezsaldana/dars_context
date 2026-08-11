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