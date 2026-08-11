/** Clase para definicion de funciones "utiles", 
 * utilizadas en todo el espacio de trabajo del proyecto RDHI */
preAltaUtil = function(){
    var msgCt;

    function createBox(t, s){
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
		preAltaUtil.slideInfo('<font color="red">ERROR </font>','<font color="red">Se ha producido un error en el proceso. Por favor, p&oacute;ngase en contacto con el equipo de soporte.</font>');
	}
}

function getParametro(array, clave){
	for(var i=0; i<array.length; i++){
		var param=array[i];
		if(param.clave==clave)
			return param;
	}
	return null;
}

