/* Clase que contiene la definicion de validadores
 * para campos de formularios en el proyecto RDHI */

//Espacio para vTypes anadidos
Ext.form.VTypes["numericVal"] = /^[0-9]+$/;
Ext.form.VTypes["numeric"]=function(v){
 return Ext.form.VTypes["numericVal"].test(v);
}
Ext.form.VTypes["numericText"]="S&oacute;lo se admiten valores n&uacute;mericos";
Ext.form.VTypes["numericMask"]=/[0-9]/;

Ext.form.VTypes["timeVal"] = /^([0-9]|[0-9][0-9]):([0-5][0-9])$/i;
Ext.form.VTypes["time"]=function(v){
 return Ext.form.VTypes["timeVal"].test(v);
}
Ext.form.VTypes["timeMask"] = /[\d\s:]/i;
Ext.form.VTypes["timeText"] = 'No es una hora valida. Debe tener el formato "00:00 - 23:59".';

//Fin de espacio para vTypes anadidos


/* VALIDADOR DE RANGO DE FECHAS */
Ext.apply(Ext.form.VTypes, {
	daterange : function(val, field) {
		var date = field.parseDate(val);
		var currentDate = new Date();

		if(!date){
			return;
		}
		if (field.startDateField && (!field.dateRangeMax || (date.getTime() != field.dateRangeMax.getTime()))) {
			var start = Ext.getCmp(field.startDateField);
			start.setMaxValue(date);
			field.dateRangeMax = date;
			start.validate();
			if (date > currentDate){
				return false;
			} else {
				return true;
			}
		}
		else if (field.endDateField && (!field.dateRangeMin || (date.getTime() != field.dateRangeMin.getTime()))) {
			var end = Ext.getCmp(field.endDateField);
			end.setMinValue(date);
			field.dateRangeMin = date;
			end.validate();
			if (date > currentDate){
				return false;
			} else {
				return true;
			}
		}

		/*
		 * Devolvemos siempre true, ya que utilizamos este vtype para
		 * configurar el rango de fechas permitido
		 */
		
		  	
    	return true;
		
		
	}
    
});

/* VALIDADOR DE RANGO DE TIEMPOS*/
Ext.apply(Ext.form.VTypes, {
	timerange_inicial : function(val, field) {  	

		var startDateValue = Ext.getCmp(field.startDateField).getValue();
		var endDateValue = Ext.getCmp(field.endDateField).getValue();
		//Añadimos una comprobacion para verificar si la cadena escrita en el campo es una fecha para evitar errores js.
		if ( (Object.prototype.toString.call(startDateValue) === "[object Date]") &&  (Object.prototype.toString.call(endDateValue) === "[object Date]") ) {

			if (Ext.getCmp(field.startDateField).getValue()!=null && Ext.getCmp(field.endDateField).getValue()!=null){  	

				if (Ext.getCmp(field.endTimeField).getValue()!=null && Ext.getCmp(field.id).getValue()!=null){    // Validamos una vez que los 4 campos no esten vacíos
					var fechaInicio = "";
					var fechaFinal = "";

					//Si introducimos las fechas desde el teclado, el objeto es de tipo string y getValue nos devuelve la fecha en formato valido
					//No se puede obtener el dia, mes y anio por separado
					if (typeof(Ext.getCmp(field.startDateField).getValue()) != 'string'){
						fechaInicio = Ext.getCmp(field.startDateField).getValue().getDate()+"/"+(Ext.getCmp(field.startDateField).getValue().getMonth()+1)+"/"+Ext.getCmp(field.startDateField).getValue().getFullYear();
					}
					else{
						fechaInicio = Ext.getCmp(field.startDateField).getValue();
					}

					if (typeof(Ext.getCmp(field.endDateField).getValue()) != 'string'){
						fechaFinal = Ext.getCmp(field.endDateField).getValue().getDate()+"/"+(Ext.getCmp(field.endDateField).getValue().getMonth()+1)+"/"+Ext.getCmp(field.endDateField).getValue().getFullYear();
					}
					else{
						fechaFinal = Ext.getCmp(field.endDateField).getValue();
					}

					if (fechaInicio == fechaFinal){ 

						var time = field.parseDate(val);  			
						if (time > Ext.getCmp(field.endTimeField).getValue()){				//  Si time es mayor que la hora final, devolvemos false
							return false;
						}

					} 

				}
			}
			}else{
				return false;
			}

			return true;

		}

	});

/**
 * Validador para el campo de horas
 **/
Ext.apply(Ext.form.VTypes, {
	timerange_final : function(val, field) {  	

		var startDateValue = Ext.getCmp(field.startDateField).getValue();
		var endDateValue = Ext.getCmp(field.endDateField).getValue();
		//Añadimos una comprobacion para verificar si la cadena escrita en el campo es una fecha para evitar errores js.
		if ( (Object.prototype.toString.call(startDateValue) === "[object Date]") &&  (Object.prototype.toString.call(endDateValue) === "[object Date]") ) {
			if (Ext.getCmp(field.startDateField).getValue()!=null && Ext.getCmp(field.endDateField).getValue()!=null){  	

				if (Ext.getCmp(field.id).getValue()!=null && Ext.getCmp(field.startTimeField).getValue()!=null){    // Validamos una vez que los 4 campos no esten vacíos

					var fechaInicio = Ext.getCmp(field.startDateField).getValue().getDate()+"/"+Ext.getCmp(field.startDateField).getValue().getMonth()+"/"+Ext.getCmp(field.startDateField).getValue().getFullYear();
					var fechaFinal = Ext.getCmp(field.endDateField).getValue().getDate()+"/"+Ext.getCmp(field.endDateField).getValue().getMonth()+"/"+Ext.getCmp(field.endDateField).getValue().getFullYear();

					if (fechaInicio == fechaFinal){    				

						var time = field.parseDate(val);
						if (time <  Ext.getCmp(field.startTimeField).getValue()){					// Si time es menor que la hora inicio, devolvemos false
							return false;
						}	  			

					} 

				}

			}
		}else{
			return false;
		}

		return true;
	}

});

/* VALIDADOR PARA NUMEROS DE IMEI */
Ext.apply(Ext.form.VTypes, {
	imeiValidator: function(value, element) {
	  if (value.length < 14 || value.length > 17)
	  {
		  this.imeiValidatorText = 'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de entre 14 y 17 n&uacute;meros';
		  return false;
	  }
	  
	  //Si el IMEI tiene 15 digitos, comprobamos el digito de control
	  if (/^([0-9]{15})+$/.test(value))
	    if (validateLuhn(value))
	    {
	    	element.setFieldLabel('<b>IMEI   </b>');
	    	return true;
	    }
	    else
	    {
	    	//Si el digito de control no es correcto, lo indicamos con un icono de aviso
	    	element.setFieldLabel('<b>IMEI   </b><img title="Aviso. El d&iacute;gito de control no es correcto" src=images/warning-icon.png alt="Aviso. El d&iacute;gito de control no es correcto";>');
       		return true;
	    }
	  else if (/^([0-9]{14,17})+$/.test(value))
	  {
		  element.setFieldLabel('<b>IMEI   </b>');
		  return true;
	  }
	  else
	  {
		  imeiValidatorText:'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de entre 14 y 17 n&uacute;meros';
		  return false;
	  }
	},
	imeiValidatorText:'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de entre 14 y 17 n&uacute;meros'
});

/* VALIDADOR PARA NUMEROS DE TELEFONO */
Ext.apply(Ext.form.VTypes, {
    numTelValidator: function(value, element) {
      if (value.length < 5 || value.length > 15)
   	  {
   		  this.numTelValidatorText = 'N&ordm; de tel&eacute;fono no v&aacute;lido.\nLa longitud debe ser entre 5 y 15 n&uacute;meros.';
   		  return false;
   	  }
      if (/^[0-9]{5,15}$/.test(value))
    	  return true;
      else
      {
    	  this.numTelValidatorText = 'N&uacute;mero no v&aacute;lido.\nLa longitud debe ser de entre 5 y 15 n&uacute;meros.';
    	  return false;
      }
    },
    numTelValidatorText:'N&uacute;mero no v&aacute;lido.\nLa longitud debe ser de entre 5 y 15 n&uacute;meros.'
});

/* VALIDADOR PARA MSISDN */
/**
 * Mobile Station Integrated Services Digital Network tiene una longitud maxima de 15 digitos. La longitud minima no esta definida.
 * 
 * MSISDN = CC + NDC + SN
 * CC = Country Code -> No existen codigos que empiecen por 0
 * NDC = National Destination Code
 * SN = Subscriber Number
 * 
 * http://en.wikipedia.org/wiki/MSISDN
 */
Ext.apply(Ext.form.VTypes, {
    msisdnValidator: function(value, element) {
	  if (value.length < 5 || value.length > 15)
 	  {
 		  this.msisdnValidatorText = 'MSISDN no v&aacute;lido.\nLa longitud debe ser entre 5 y 15 n&uacute;meros.';
 		  return false;
 	  }
      if (/^\+?[0-9]{5,15}$/.test(value))
    	  return true;
      else
      {
    	  this.msisdnValidatorText = 'N&uacute;mero no v&aacute;lido. Debe tener el formato "34123456789" o "+34123456789" o "0034123456789", incluyendo el c&oacute;digo de pa&iacute;s';
    	  return false;
      }
    },
    msisdnValidatorText:'N&uacute;mero no v&aacute;lido. Debe tener el formato "34123456789" o "+34123456789" o "0034123456789", incluyendo el c&oacute;digo de pa&iacute;s'
  });

/* VALIDADOR PARA IMSI */
/**
 * International Mobile Subscriber Identity tiene una longitud maxima de 15 digitos.
 * BOE definido como OctetString de longitud entre 3 y 8.
 * 
 * http://en.wikipedia.org/wiki/International_Mobile_Subscriber_Identity
 */
Ext.apply(Ext.form.VTypes, {
    imsiValidator: function(value, element) {
      if (value.length < 14 || value.length > 20)
      {
 		  this.imsiValidatorText = 'IMSI no v&aacute;lido.\nLa longitud debe ser entre 14 y 20 n&uacute;meros.';
 		  return false;
 	  }
      if (/^[0-9]{14,20}$/.test(value))
    	  return true;
      else
      {
    	  this.imsiValidatorText = 'N&uacute;mero no v&aacute;lido. S&oacute;lo se aceptan n&uacute;meros';
    	  return false;
      }
    },
    imsiValidatorText:'N&uacute;mero no v&aacute;lido. Debe tener entre 14 y 20 n&uacute;meros'
});

/* VALIDADOR PARA NUMEROS DE ICCID */
/**
 * Integrated Circuit Card ID tiene un maximo de 22 digitos, pero para GSM esta definida la longitud maxima a 20.
 * El ultimo digito esta calculado con el algoritmo de Luhn.
 * 
 * Segun el documento E.118 donde se define, la longitud maxima es de 19 caracteres y la minima de 15.
 * 
 * http://en.wikipedia.org/wiki/Subscriber_identity_module
 */
Ext.apply(Ext.form.VTypes, {
	iccidValidator: function(value, element) {
	  if (value.length < 15 || value.length > 19)
      {
 		  this.iccidValidatorText = 'ICCID no v&aacute;lido.\nLa longitud debe ser entre 15 y 19 n&uacute;meros.';
 		  return false;
 	  }
	  if (/^[0-9]{15,19}$/.test(value))
		  if(validateLuhn(value))
		  {
			  return true;
		  }
		  else
		  {
			  this.iccidValidatorText = 'ICCID no v&aacute;lido.\nD&iacute;gito de control incorrecto.';
			  return false;
		  }
	  else
	  {
		  this.iccidValidatorText = 'ICCID no v&aacute;lido.\nS&oacute;lo se aceptan n&uacute;meros.';
		  return false;
	  }
	},
	iccidValidatorText:'ICCID no v&aacute;lido.\nDebe tener entre 15 y 19 n&uacute;meros, incluyendo el d&iacute;gito de control.'
});

/* VALIDADOR PARA NUMEROS DE DNI PARA CASOS CON NACIONALIDAD ESPAÑOLA*/
Ext.apply(Ext.form.VTypes, {
	dniValidator: function(value, element) {
	  if (value.length != 9)
      {
 		  this.dniValidatorText = 'DNI no v&aacute;lido.\nLa longitud del DNI debe ser de 9 caracteres.';
 		  return false;
 	  }
	  if (/^[0-9]{8}[a-zA-Z]$/.test(value))
		  if (validateDni(value))
		  {
			  return true;
		  }
		  else
		  {
			  this.dniValidatorText = 'DNI no v&aacute;lido.\nLetra de control incorrecta.';
			  return false;
		  }
	  else
	  {
		  this.dniValidatorText = 'DNI no v&aacute;lido.\nDebe tener 8 n&uacute;meros y una letra de control.';
		  return false;
	  }
	},
	dniValidatorText:'DNI no v&aacute;lido.\nDebe tener 8 n&uacute;meros y una letra de control.'
});
/* VALIDADOR PARA NUMEROS DE DNI QUE NO SEAN ESPAÑOLES */
Ext.apply(Ext.form.VTypes, {
	dniNonValidator: function(value, element) {
		if (/^[\u00F1\u00D1a-zA-Z0-9]+$/.test(value))			  
		{
			return true;
	    }
		else
		{
	        return false;
	    }
},	
dniNonValidatorText:'DNI no v&aacute;lido.\nContiene caracteres inesperados.'
});

/* VALIDADOR PARA EL NUMERO DE MANDAMIENTOS DE VALIDADOR AL CREAR O MODIFICAR UN MANDAMIENTO */
Ext.apply(Ext.form.VTypes, {
	numeroMandamientosValidator: function(value, element) {
		if (value > 0 && value < 1000000)			  
		{
			return true;
	    }
		else
		{
			return false;
		}},
		numeroMandamientosValidatorText:'N&uacute;mero de peticiones inv&aacute;lido.\nDebe estar entre 1 y 999999 peticiones.'
	});


/* VALIDADOR PARA NUMEROS DE CIF */
/**
 * El CIF esta formado por 9 digitos, 1 letra, 7 digitos, codigo de control letra o digito.
 * 
 * El primer digito es una letra que indica el tipo de la organizacion. Los siete digitos siguientes son numeros y 
 * el ultimo es el digito de control que puede ser un numero o una letra.
 * 
 * Como primer dígito solo se permite un conjunto de letras (http://es.wikipedia.org/wiki/C%C3%B3digo_de_identificaci%C3%B3n_fiscal)
 * 
 */
Ext.apply(Ext.form.VTypes, {
	cifValidator: function(value, element) {
      if (value.length != 9)
      {
 		  this.cifValidatorText = 'CIF no v&aacute;lido.\nLa longitud del CIF debe ser de 9 caracteres.';
 		  return false;
 	  }
	  if (/^([ABCDEFGHJKLMN\u00D1PQRSUVW])(\d{7})([0-9A-J])$/.test(value.toUpperCase()))
		  if (validateCif(value.toUpperCase()))
		  {
			  return true;
		  }
		  else{
			  this.cifValidatorText = 'CIF no v&aacute;lido.\nD&iacute;gito de control incorrecto.';
			  return false;
		  }
	  else
	  {
		  this.cifValidatorText = 'CIF no v&aacute;lido.\nDebe tener el formato A12345674.';
		  return false;
	  }
	},
	cifValidatorText:'CIF no v&aacute;lido.\nDebe tener el formato A12345674.'
});
/* VALIDADOR PARA NUMEROS DE CIF QUE NO SEAN ESPAÑOLES */
Ext.apply(Ext.form.VTypes, {
	cifNonValidator: function(value, element) {
		if (/^[\u00F1\u00D1a-zA-Z0-9]+$/.test(value))			  
		{
			return true;
	    }
		else
		{
	        return false;
	    }
},	
cifNonValidatorText:'CIF no v&aacute;lido.\nContiene caracteres inesperados.'
});
/* VALIDADOR PARA NUMEROS DE PASAPORTE */
//Tiene que tener una longitud igual a 9. Cada pais elige el sistema de generacion.
Ext.apply(Ext.form.VTypes, {
	passportValidator: function(value, element) {
	  if(value.length < 6 || value.length > 12)	
      {
		  this.passportValidatorText = 'N&ordm; pasaporte no v&aacute;lido.\nLa longitud del pasaporte debe ser de 6 a 12 caracteres.';
 		  return false;
 	  }
	  if (/^[\u00F1\u00D10-9a-zA-Z]{6,12}$/.test(value))
		  return true;
	  else
	  {
		  this.passportValidatorText = 'N&uacute;mero no v&aacute;lido.\nSe aceptan letras y n&uacute;meros.';
		  return false;
	  }
	},
	passportValidatorText:'N&uacute;mero no v&aacute;lido.\nDebe tener longitud 9.'
});
/* VALIDADOR PARA NUMEROS DE PASAPORTE QUE NO SEAN ESPAÑOLES */
Ext.apply(Ext.form.VTypes, {
	passportNonValidator: function(value, element) {
		if (/^[\u00F1\u00D1a-zA-Z0-9]+$/.test(value))			  
		{
			return true;
	    }
		else
		{
	        return false;
	    }
},	
passportNonValidatorText:'PASAPORTE no v&aacute;lido.\nContiene caracteres inesperados.'
});
/* VALIDADOR PARA NUMEROS DE NIE */
//compuesto por una letra inicial X,Y,Z, siete digitos y un caracter de verificacion alfabetico. 
Ext.apply(Ext.form.VTypes, {
	nieValidator: function(value, element) {
	  if (value.length != 9)
      {
 		  this.nieValidatorText = 'NIE no v&aacute;lido.\nLa longitud del NIE debe ser de 9 caracteres.';
 		  return false;
 	  }
	  if (/^[xyzXYZ][0-9]{7}[\u00F1\u00D1a-zA-Z]$/.test(value))
		  if (validateNie(value))
		  {
			  return true;
		  }
		  else{
			  this.nieValidatorText = 'NIE no v&aacute;lido.\nLetra de control incorrecta.';
			  return false;
		  }
	  else
	  {
		  this.nieValidatorText = 'N&uacute;mero no v&aacute;lido.\nDebe tener el formato Z1234567A.';
		  return false;
	  }
	},
	nieValidatorText:'N&uacute;mero no v&aacute;lido.\nDebe tener el formato Z1234567A.'
});
/* VALIDADOR PARA NUMEROS DE NIE QUE NO SEAN ESPAÑOLES */
Ext.apply(Ext.form.VTypes, {
	nieNonValidator: function(value, element) {
		if (/^[\u00F1\u00D1a-zA-Z0-9]+$/.test(value))			  
		{
			return true;
	    }
		else
		{
	        return false;
	    }
},	
nieNonValidatorText:'NIE no v&aacute;lido.\nContiene caracteres inesperados.'
});

/* VALIDADOR PARA SOPORTE CABINA */
Ext.apply(Ext.form.VTypes, {
	cabinSupportValidator: function(value, element) {
	  if (value.length != 19)
      {
 		  this.cabinSupportValidatorText = 'N&uacute;mero no v&aacute;lido.\nLa longitud del soporte de cabina debe ser de 19 caracteres.';
 		  return false;
 	  }
	  if (/^[0-9a-zA-Z]{19}$/.test(value))
		  return true;
	  else
	  {
		  this.cabinSupportValidatorText = 'N&uacute;mero no v&aacute;lido.\nSe aceptan letras o n&uacute;meros.';
		  return false;
	  }
	},
	cabinSupportValidatorText:'N&uacute;mero no v&aacute;lido.\nSe aceptan letras o n&uacute;meros.'
});

/* VALIDADOR PARA IDENTIFICADOR DE CELDA */
//Para 2G/3G: 15 dígitos, repartidos en 4 campos. 214;01;19911;10559
//Para 4G: 15 dígitos separados en 3 campos. 214;01;0081911005
Ext.apply(Ext.form.VTypes, {
	cellIdValidator: function(value, element) {
		  if (/^[0-9]{3}[;][0-9]{2}[;]([0-9]{5}[;][0-9]{5}|[0-9]{7}[;][0-9]{3})$/.test(value))
			  return true;
		  else
		  {
			  this.cellIdValidatorText = 'N&uacute;mero no v&aacute;lido.<br/>S&oacute;lo se aceptan dos criterios:<br/>Formato <b>2G/3G</b>: 000;00;12345;12345<br/>Formato <b>4G</b>:000;00;1234567;890';
			  return false;
		  }
		},
		cellIdValidatorText:'N&uacute;mero no v&aacute;lido.<br/>S&oacute;lo se aceptan dos criterios:<br/>Formato <b>2G/3G</b>: 000;00;12345;12345<br/>Formato <b>4G</b>:000;00;1234567;890'
	});

/* VALIDADOR PARA LA DIRECCION IP */
Ext.apply(Ext.form.VTypes, {
	ipValidator: function(value, element) {
	  if (/^(([01]?\d\d?|2[0-4]\d|25[0-5])\.){3}([01]?\d\d?|2[0-4]\d|25[0-5])$/.test(value))
		  return true;
	  else if (/^([0-9A-F]{4}:){7}[0-9A-F]{4}$/.test(value.toUpperCase()))
		  return true;
	  else if (/^[\W\w\d]{7,45}$/.test(value.toUpperCase()))
		  return true;
	  else
		  return false;
	},
	ipValidatorText:'Direcci&oacute;n IP no v&aacute;lida.\nDebe tener el formato IPv4 (127.0.0.1) o IPv6 (1111:2222:3333:4444:5555:6666:7777:8888)\no un texto de longitud entre 7 y 45.'
});

/* VALIDADOR PARA PUERTO */
Ext.apply(Ext.form.VTypes, {
	portValidator: function(value, element) {
	  if (value >= 0 && value <= 65535)
		  return true;
	  else
		  return false;
	},
	portValidatorText:'Puerto no v&aacute;lido.\n.Debe ser un valor entre 0 y 65535.'
});

/* VALIDADOR PARA MAC*/
//Compuesto por 6 grupos de 2 elementos separados por : o -
Ext.apply(Ext.form.VTypes, {
	macValidator: function(value, element) {
	  
	if (value.indexOf(":") >-1 && value.indexOf("-") >-1)
		  return false;
	else if (/^([0-9a-fA-F]{2}[:|-]){5}([0-9a-fA-F]{2})$/.test(value))
		  return true;
	else
		  return false;
	},
	macValidatorText:'MAC no v&aacute;lida.\nDebe tener el formato 11:11:11:11:11:11.'
});

/* VALIDADOR PARA CODIGO POSTAL*/
Ext.apply(Ext.form.VTypes, {
	postalCodeValidator: function(value, element) {
   	  if (value.length < 3 || value.length > 10)
      {
		  this.postalCodeValidatorText = 'C&oacute;digo postal no v&aacute;lido.\nLa longitud debe ser entre 3 y 10 caracteres.';
 		  return false;
 	  }
	  if (/^[0-9a-zA-Z]{3,10}$/.test(value))
		  return true;
	  else
	  {
		  this.postalCodeValidatorText = 'C&oacute;digo postal no v&aacute;lido.\nSe aceptan letras o n&uacute;meros.';
		  return false;
	  }
	},
	postalCodeValidatorText:'C&oacute;digo postal no v&aacute;lido.\nSe aceptan letras o n&uacute;meros.'
});

/* VALIDADOR PARA CODIGO DE PAIS*/
//Codigos definidos en ISO_3166-1 de dos letras
Ext.apply(Ext.form.VTypes, {
	countryCodeValidator: function(value, element) {
		if (/^[a-zA-Z]{2}$/.test(value))
			return true;
		else
			return false;
	},
	countryCodeValidatorText:'C&oacute;digo de pa&iacute;s no v&aacute;lido.\nDebe tener 2 letras.'
});

/* Funcion de validacion para el campo hora*/
Ext.apply(Ext.form.VTypes, {
	horaValidator: function(value, element) {
		if (!(/^([01][0-9]|2[0-3])((:[0-5][0-9]){0,2})$/.test(value)))
       		return false;
 		else
       		return true;
	},
   	horaValidatorText:'Introduzca una hora del d&iacute;a (<b>hh:mm:ss</b>).'
});

/* VALIDADOR PARA LONGITUDE*/
Ext.apply(Ext.form.VTypes, {
	longitudeValidator: function(value, element) {
		if (/^(([0][0-9][0-9])|([0-1][0-7][0-9])|([1][8][0]))[W|E]([0-5][0-9]){2}[,]([0-9]){2}$/.test(value.toUpperCase()))
       		return true;
 		else
       		return false;
	},
	longitudeValidatorText:'Longitud incorrecta.\nDebe tener longitud 11 con el formato GGGLMMSS,CC. Donde G = grados, L = punto cardinal (W o E) , M = minutos, S = segundos, C = centesimas de segundo.'
});

/* VALIDADOR PARA LATITUDE*/
Ext.apply(Ext.form.VTypes, {
	latitudeValidator: function(value, element) {
		if (/^([0-8][0-9]|[9][0])[N|S]([0-5][0-9]){2}[,]([0-9]){2}$/.test(value.toUpperCase()))
       		return true;
 		else
       		return false;
	},
	latitudeValidatorText:'Latitud incorrecta.\nDebe tener longitud 10 con el formato GGLMMSS,CC. Donde G = grados, L = punto cardinal (N o S), M = minutos, S = segundos, C = centesimas de segundo.'
});

/* VALIDADOR PARA RUMBO AZIMUTH*/
Ext.apply(Ext.form.VTypes, {
	azimuthValidator: function(value, element) {
		if (value >= 0 && value < 360)
       		return true;
 		else
       		return false;
	},
	azimuthValidatorText:'Rumbo incorrecto.\nDebe ser un n&uacute;mero entre 0 y 359'
});

/* VALIDADOR PARA CADENAS CON TILDES*/
//http://www.javascripter.net/faq/accentedcharacters.htm - lista de codigos para los caracteres 
Ext.apply(Ext.form.VTypes, {
	cadenaValidator: function(value, element) {
		if (value.length > 50)
		{
   			this.cadenaValidatorText = 'La longitud m&aacute;ximo de la cadena son 50 caracteres.';
       		return false;
   		}
		
		if (/^[a-zA-Z_\xE1\xE9\xED\xF3\xFA\xC1\xC9\xCD\xD3\xDA\xD1\xF1\x2E\x2D\xC4\xCB\xCF\xC7\xD6\xDC\s]+$/.test(value.toUpperCase()))
		{
       		return true;
		} 
		else
		{
 			this.cadenaValidatorText = 'S&oacute;lo se permiten letras y espacios en blanco.';
 			return false;
 		}
	},
	cadenaValidatorText:'S&oacute;lo se permiten letras y espacios en blanco.'
});

/* VALIDADOR PARA CADENAS CON TILDES Y NUMEROS*/
Ext.apply(Ext.form.VTypes, {
	cadenaNumValidator: function(value, element) {
		if (value.length > 50)
		{
   			this.cadenaNumValidatorText = 'La longitud m&aacute;ximo de la cadena son 50 caracteres.';
       		return false;
   		}
		
		if (/^[a-zA-Z0-9_\xE1\xE9\xED\xF3\xFA\xC1\xC9\xCD\xD3\xDA\xD1\xF1\x2E\x2D\xC4\xCB\xCF\xC7\xD6\xDC\xBA\xAA\s]+$/.test(value.toUpperCase()))
		{
       		return true;
		} 
		else
		{
 			this.cadenaNumValidatorText = 'S&oacute;lo se permiten letras, espacios en blanco y n&uacute;meros.';
       		return false;
 		}
	},
	cadenaNumValidatorText:'S&oacute;lo se permiten letras, espacios en blanco y n&uacute;meros.'
});

/* VALIDADOR PARA EL NUMERO DE TARJETA DE CREDITO*/
//http://en.wikipedia.org/wiki/Bank_card_number
Ext.apply(Ext.form.VTypes, {
	creditCardValidator: function(value, element) {
		if (/^[0-9]{13}([0-9])*$/.test(value))
       		return true;
		else
			return false;
	},
	creditCardValidatorText:'N&ordm; de tarjeta de cr&eacute;dito no v&aacute;lida.\nDebe tener 13 d&iacute;gitos o m&aacute;s.'
});

/* VALIDADOR PARA EL NUMERO DE CUENTA BANCARIO*/
Ext.apply(Ext.form.VTypes, {
	accountNumberValidator: function(value, element) {
		if (value.length < 20)
		{
   			this.accountNumberValidatorText = 'La longitud m&iacute;nima de la cadena es de 20 caracteres.';
       		return false;
   		}
		
		if (/^[0-9]{20}([0-9])*$/.test(value))
       		return true;
 		else
 		{
 			this.accountNumberValidatorText = 'N&ordm; de cuenta no v&aacute;lido.\nDebe tener formato CCC (20770024003102575766).';
       		return false;
 		}
	},
	accountNumberValidatorText:'N&ordm; de cuenta no v&aacute;lido.\nDebe tener formato CCC (20770024003102575766).'
});

/* VALIDADOR PARA EL NUMERO DE MANDAMIENTO*/
Ext.apply(Ext.form.VTypes, {
	warrantNumberValidator: function(value, element) {
		if (/^[0-9a-zA-Z.,-;]{1,11}\/[0-9]{4}$/.test(value))
       		return true;
 		else
       		return false;
	},
	warrantNumberValidatorText:'N&ordm; de procedimiento no v&aacute;lido.\nDebe tener formato N/AAAA y una longitud de entre 6 y 16 caracteres.'
});

/* VALIDADOR PARA CADENAS HEXADECIMALES */
Ext.apply(Ext.form.VTypes, {
	hexValidator: function(value, element) {
		if (/^[0-9a-fA-F]+$/.test(value))
       		return true;
 		else
       		return false;
	},
	hexValidatorText:'Valor inv&aacute;lido, debe contener una cadena hexadecimal.'
});

/* VALIDADOR REFERENCIA INTERNA DEL MANDAMIENTO */
Ext.apply(Ext.form.VTypes, {
	refIntWarrantValidator: function(value, element) {
		if (value.length > 20)
		{
   			this.refIntWarrantValidatorText = 'La longitud m&aacute;xima de la cadena es de 20 caracteres.';
       		return false;
   		}
		else
			return true;
	},
	refIntWarrantValidatorText:'La longitud m&aacute;xima de la cadena es de 20 caracteres.'//'Este campo no puede contener espacios ni tabuladores.'
});

/*VALIDADOR DEL CAMPO BEFOREREQUESTID DEL FORMULARIO DE ENVIO DE PETICIONES */
Ext.apply(Ext.form.VTypes, {
	beforeRequestIdValidator: function(value, element){
		
		element.clearInvalid();
		/*Por defecto definiremos el mensaje de validación como id de la petición erroneo.
		 *Cuando el usuario escriba sobre el combo, validaremos la longitud en primer lugar,
		 *por lo que en el caso de no ser válida, cambiaremos el mensaje de validación que
		 *mostramos al usuario. */
		this.beforeRequestIdValidatorText= 'La petici&oacuten no se encuentra, es posible que no exista o el id introducido sea incorrecto.';
		
		if(value.length!=25){
			//Cambiamos el mensaje de error para mostrar el de la longitud.
			this.beforeRequestIdValidatorText = 'La longitud de la cadena debe ser de 25 caracteres.' ;
			return false;
		}else{			
			Ext.Ajax.request({
				  url : '/FrontDAPI/ValidarBeforeRequestId?bRequest_id='+value,
				  method: 'POST',
				  success: function (result,request)
				  {
						var json = doJSON(result.responseText);
						if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
						{
							 element.clearInvalid();
							 element.setValidation(true);
						}
						else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
						{
							showSessionExpiredWindow();
							element.setValidation(false);
						}
						else
						{
							this.beforeRequestIdValidatorText= 'La petici&oacuten no se encuentra, es posible que no exista o el id introducido sea incorrecto.';
							element.setValidation(false);		
						}
						 
				 	},
				  failure: function (result,request){
				 		
					  	Ext.MessageBox.show('ERROR', 'No se ha podido validar el Request Number referenciado.'); 			    	 
						Ext.Ajax.request({
							url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet ValidarBeforeRequestId',
							method: 'POST'
						});
												
						element.setValidation(false);
					}
				  });

			if(element.getValidation()== true){
				return true;
			}
			else{
				return false;
			}
		 }
		},
	//Mensaje de validación por defecto.	  
	beforeRequestIdValidatorText: 'La petici&oacute;n no se encuentra, es posible que no exista o el id sea incorrecto.'
});