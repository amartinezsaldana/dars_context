Ext.onReady(
	/**
	 * Recibe el color del fichero de configuración
	 */
	function(){
	switch(lec.globalVariables.color){
	case 'BLUE':
		tema('#157fcc');
		break;
	case 'BLACK':
		tema('#151515');
		break;
	case 'GREEN':
		tema('#01603e');
		break;
	case 'RED':
		tema('#d00808');
		break;
	default:
		tema(lec.globalVariables.color);
		break;
	}
	}
)

/**
 * Saca el gradiente entre el _color_1 y el _color_2 teniendo en cuenta el peso(weight)
 * hacia uno de ellos
 * Cuanto más grande sea weight, se usará mas _color_1 y cuanto más pequeño sea, se usará más _color_2
 * @param {*} _color_1 
 * @param {*} _color_2 
 * @param {*} weight 
 */
function mix(_color_1, _color_2, weight) {
    var color_1=_color_1.substr(1,6);
    var color_2=_color_2.substr(1,6);
    //Decimal a hexadecimal
    function d2h(d) { 
        return d.toString(16); 
    }

    //Hexadecimal a decimal
    function h2d(h) { 
        return parseInt(h, 16); 
    }
    
    //Pone peso a 50 si no se omite el argumento
    weight = (typeof(weight) !== 'undefined') ? weight : 50; 
  
    var color = "#";
  
    //Recorre los tres pares de colores en hexadecimal, rojo, verde y azul
    for(var i = 0; i <= 5; i += 2) {
    
      //Se extrae cada par
      var v1 = h2d(color_1.substr(i, 2)),
          v2 = h2d(color_2.substr(i, 2)),
          
          
          //Combina los pares actuales para cada color teniendo en cuenta el peso
          val = d2h(Math.floor(v2 + (v1 - v2) * (weight / 100.0))); 
  
      //Pone un 0 por delante si el resultado es de un sólo dígito
      while(val.length < 2) { val = '0' + val; }
      
      //Concatena el resultado a el nuevo color
      color += val;
    }
    
    //Se devuelve el color en hexadecimal
    return color;
  };

/**
 * Función para generar los colores del tema a partit del color base
 * @param {String} color_base Color base del tema en hexadecimal
 */
function tema(color_base){
    
    //Degradados generales 
     
    var base_color=color_base;
    var base_highlight_color=mix('#ffffff',base_color,15);
    var base_dark_color=mix('#000000',base_color,14);
    var base_light_color=mix('#ffffff',base_color,65);
    var base_very_dark_color=mix('#000000',base_color,70);

    //Asignación colores a las variables CSS
    
    setCssVar('--theme_base_color', base_color);
    setCssVar('--theme_color_1', mix(base_light_color, base_color,14));
    setCssVar('--theme_color_2', mix('#dddddd', base_color, 20));
    setCssVar('--theme_color_3', base_highlight_color);
    setCssVar('--theme_color_4', mix('#ffffff', base_highlight_color, 10));
    setCssVar('--theme_color_5', mix('#ffffff', base_color, 15));
    setCssVar('--theme_color_6', base_dark_color);
    setCssVar('--theme_color_7', mix('#ffffff', base_color, 58));
    setCssVar('--theme_color_8', mix('#ffffff', base_color, 83));
    setCssVar('--theme_color_9', mix('#000000', base_color, 21));
    setCssVar('--theme_color_10', mix('#ffffff', base_dark_color, 15));
    setCssVar('--theme_color_11', mix('#ffffff', base_dark_color, 23));
    setCssVar('--theme_color_12', mix('#ffffff', base_dark_color, 13));
    setCssVar('--theme_color_13', mix('#ffffff', base_color, 83));
    setCssVar('--theme_color_14', mix('#000000', base_color, 35));
    setCssVar('--theme_color_15', mix(base_highlight_color, base_very_dark_color, 65));
    setCssVar('--theme_color_16', mix(base_highlight_color, base_very_dark_color, 60));
    setCssVar('--theme_color_17', mix('#6b6b6b', base_color, 46));
    setCssVar('--theme_color_18', mix('#ffffff', base_dark_color, 82));
    setCssVar('--theme_color_19', mix('#f5f5f5', base_color, 20));
    setCssVar('--theme_color_20', mix('#ffffff', base_color, 87));
    setCssVar('--theme_color_21', mix('#3d3d3d', base_very_dark_color, 67));
    setCssVar('--theme_color_22', mix('#ffffff', base_color, 70));
    setCssVar('--theme_color_23', mix('#ffffff', base_color, 50));
    setCssVar('--theme_color_24', mix('#ffffff', base_light_color, 80));
    setCssVar('--theme_color_25', mix('#ffffff', base_color, 62));
    setCssVar('--theme_color_26', mix('#ffffff', base_color, 32));
    setCssVar('--theme_color_27', base_light_color);
    setCssVar('--theme_color_28', mix('#ffffff', base_color, 33));
    setCssVar('--theme_color_29', mix('#ffffff', base_light_color, 25));
    setCssVar('--theme_color_30', mix('#ffffff', base_light_color, 65));
    setCssVar('--theme_color_31', mix('#3d3d3d', base_very_dark_color, 60));
    setCssVar('--theme_color_32', mix('#ffffff', base_highlight_color, 20));
    setCssVar('--theme_color_33', mix('#3d3d3d', base_color, 85));
    setCssVar('--theme_color_34', mix('#c1c1c1', base_dark_color, 92));
    setCssVar('--theme_color_35', mix('#2b2b2b', base_color, 88));
    setCssVar('--theme_color_36', mix('#f5f5f5', base_very_dark_color, 31));
    setCssVar('--theme_color_37', mix('#ffffff', base_color, 56));
    setCssVar('--theme_color_38', mix('#ffffff', base_light_color, 50));
    setCssVar('--theme_color_39', mix(base_light_color, '#ffffff', 25));
    setCssVar('--theme_color_41', mix(base_light_color, '#ffffff', 30));
    setCssVar('--theme_color_42', mix('#525252', base_color, 62));
    setCssVar('--theme_color_43', mix('#ffffff', base_color, 85));
    setCssVar('--theme_color_44', mix(base_light_color, '#f5f5f5', 30));
    setCssVar('--theme_color_45', mix('#ffffff', base_color, 13));
    setCssVar('--theme_color_46', mix('#ffffff', base_color, 47));
    setCssVar('--theme_color_47', mix('#ffffff', base_color, 97));
    setCssVar('--theme_color_48', mix('#afafaf', base_dark_color, 93));
}
 /**
  * Función para aplicar a cada variable del CSS su color correspondiente
  * @param {String} variable Nombre variable CSS
  * @param {String} color Valor de la variable CSS
  */
const setCssVar = (variable, color) => document.documentElement.style.setProperty(variable, color);