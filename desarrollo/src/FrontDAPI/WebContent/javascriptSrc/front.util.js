/* Clase para definicion de funciones "utiles",
 * utilizadas en todo el espacio de trabajo
 * */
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
		front.Message.slideInfo('<font color="red">ERROR </font>','<font color="red">Se ha producido un error en el proceso. Por favor, p&oacute;ngase en contacto con el equipo de soporte.</font>');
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
	for(var i=0; i<array.length; i++){
		var param=array[i];
		if(param.clave==clave)
			return param;
	}
	return null;
}

front.Message = function(){
    var msgCt="";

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

/**
 * Muestra un mensaje advirtiendo de que la sesion ha expirado
 * @param sessionExpired
 */
function showSessionExpiredWindow()
{
	Ext.create('front.warningMessage').show('Sesi&oacute;n Expirada', 'Su sesi&oacute;n ha expirado. Por favor, vuelva a cargar la p&aacute;gina.');
}

function validarInputFormFields(fpId){
	//Id del formulario segun el catalogueRequest
	var formularioId;
	
	if(Ext.getCmp(fpId).attributes != null && Ext.getCmp(fpId).attributes.formToAddId!='' && Ext.getCmp(fpId).attributes.formToAddId!=undefined){
		formularioId = Ext.getCmp(fpId).attributes.formToAddId;		
	}
	//En el caso de ser invocado desde el mainFormPanel.
	else if(Ext.getCmp(fpId + '_warrantPetitionsForm').attributes != null && Ext.getCmp(fpId + '_warrantPetitionsForm').attributes.formToAddId!='' && Ext.getCmp(fpId + '_warrantPetitionsForm').attributes.formToAddId!=undefined){
		formularioId = Ext.getCmp(fpId + '_warrantPetitionsForm').attributes.formToAddId;
	}
	var formInputField = Ext.getCmp(formularioId);	

	var length = formInputField.getForm().getFields().length;

	for (var i=0; i<length; i++){
		var field = formInputField.getForm().getFields().get(i);
		if (field.validate() == false){
			return false;
		}
	}

}

/**
 * Funcion para habilitar o deshabilitar los campos de un formulario segun el parametro 'bool' de la funcion
 * si pasamos el valor 'true', el formulario será editable, mientras que si pasamos el valor 'false', los campos
 * del formulario quedarán deshabilitados.
 * @param myForm
 * @param bool
 */
front.makeFormEditable = function makeFormEditable(myForm, bool){
	
	for (var i=0; i<myForm.getForm().getFields().length; i++){
		var field = myForm.getForm().getFields().get(i);
		field.setEditable(bool);
		field.setReadOnly(!bool);
	}	
};

/**
 * Funcion para recargar un grid
 * @param grid
 */
front.reloadGrid = function reloadGrid(grid){
	grid.store.load();
};

// old school cookie functions grabbed off the web
/*var Cookies = {};
Cookies.set = function(name, value){
     var argv = arguments;
     var argc = arguments.length;
     var expires = (argc > 2) ? argv[2] : null;
     var path = (argc > 3) ? argv[3] : '/';
     var domain = (argc > 4) ? argv[4] : null;
     var secure = (argc > 5) ? argv[5] : false;

     document.cookie = name + "=" + escape (value) +
       ((expires == null) ? "" : ("; expires=" + expires.toGMTString())) +
       ((path == null) ? "" : ("; path=" + path)) +
       ((domain == null) ? "" : ("; domain=" + domain)) +
       ((secure == true) ? "; secure" : "");

};

Cookies.get = function(name){
	var arg = name + "=";
	var alen = arg.length;
	var clen = document.cookie.length;
	var i = 0;
	var j = 0;
	while(i < clen){
		j = i + alen;
		if (document.cookie.substring(i, j) == arg)
			return Cookies.getCookieVal(j);
		i = document.cookie.indexOf(" ", i) + 1;
		if(i == 0)
			break;
	}
	return null;
};

Cookies.clear = function(name) {
  if(Cookies.get(name)){
    document.cookie = name + "=" +
    "; expires=Thu, 01-Jan-70 00:00:01 GMT";
  }
};

Cookies.getCookieVal = function(offset){
   var endstr = document.cookie.indexOf(";", offset);
   if(endstr == -1){
       endstr = document.cookie.length;
   }
   return unescape(document.cookie.substring(offset, endstr));
};*/
