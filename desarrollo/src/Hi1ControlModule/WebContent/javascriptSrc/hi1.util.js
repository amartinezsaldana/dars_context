/** 
 * Clase para definicion de funciones "utiles",
 * utilizadas en todo el espacio de trabajo del
 * proyecto RDHI 
 **/

hi1.Message = function(){
    var msgCt;

    function createBox(t, s){
        //return ['<div class="msg">',
        //        '<div class="x-box-tl"><div class="x-box-tr"><div class="x-box-tc"></div></div></div>',
        //        '<div class="x-box-ml"><div class="x-box-mr"><div class="x-box-mc"><h3>', t, '</h3>', s, '</div></div></div>',
        //        '<div class="x-box-bl"><div class="x-box-br"><div class="x-box-bc"></div></div></div>',
        //        '</div>'].join('');
       return '<div style="display: inline-block;" class="msg" style=><h3>' + t + '</h3><p>' + s + '</p></div>';
    }
    return {
        slideInfo : function(title, format){
            if(!msgCt){
                msgCt = Ext.DomHelper.insertFirst(document.body, {id:'msg-div'}, true);
            }
            var s = Ext.String.format.apply(String, Array.prototype.slice.call(arguments, 1));
            var m = Ext.DomHelper.append(msgCt, createBox(title, s), true);
            m.hide();
            m.slideIn('t').ghost("t", { delay: 1000, remove: true});
        },
	    slideInfoLong : function(title, format, time){
	            if(!msgCt){
	                msgCt = Ext.DomHelper.insertFirst(document.body, {id:'msg-div'}, true);
	            }
	            var s = Ext.String.format.apply(String, Array.prototype.slice.call(arguments, 1));
	            var m = Ext.DomHelper.append(msgCt, createBox(title, s), true);
	            m.hide();
	            m.slideIn('t').ghost("t", { delay: time, remove: true});
	        }
    };
}();

function doJSON(stringData) {
	try
	{
		var jsonData='';
		//si en la respuesta no va el contenido de index.jsp
		//NOTA: Cuando la sesión ha expirado, stringData lleva el código contenido en index.jsp
		if(stringData.match('<script type="text/javascript" src="js/ext-all.js"></script>') == null)
		{
			stringData = stringData.split('\r').join('\\r');
			stringData = stringData.split('\n').join('\\n');
			jsonData = Ext.JSON.decode(stringData);
		}
		return jsonData;
	}
	catch (err) {
		//Variables de la excepcion serian, err.message, err.description
		hi1.Message.slideInfo('<font color="red">ERROR </font>','<font color="red">Se ha producido un error en el proceso. Por favor, p&oacute;ngase en contacto con el equipo de soporte.</font>');
	}
}
function doHTMLformat(stringData) {
	try {
		stringData = stringData.split("\'").join("\\'");
		stringData = stringData.split('\r\n').join('');
		return stringData;
	}
	catch (err) {
		//Variables de la excepcion serian, err.message, err.description
		Ext.MessageBox.alert('ERROR', 'No es posible interpretar los datos a codificar.<br>Vuelva a intentarlo. '+err.description);
	}
}

//Método utilizado para pasar una cadena de texto a HTML y sustituir los \n por <br>
function Text2Html(cadena){
	var result = Ext.util.Format.htmlEncode(cadena);
	result = cadena.split('\n').join('<br/>');
	return result;
}

//Método utlilizado para obtener el parametro con clave determinada de entre una array de parametros
function getParametro(array, clave){
	for(i=0; i<array.length; i++){
		var param=array[i];
		if(param.clave==clave)
			return param;
	}
	return null;
}



/**
 * Muestra un mensaje advirtiendo de que la sesion ha expirado
 * @param sessionExpired
 */
function showSessionExpiredWindow()
{
	Ext.create('hi1.warningMessage').show('Sesi&oacute;n Expirada', 'Su sesi&oacute;n ha expirado. Por favor, vuelva a cargar la p&aacute;gina.');
}