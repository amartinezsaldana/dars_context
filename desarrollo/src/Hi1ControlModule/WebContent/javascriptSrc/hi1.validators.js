/**
 *  VALIDADOR DE RANGO DE FECHAS deL CESE
 **/
Ext.apply(Ext.form.VTypes, {
	daterange_cese : function(val, field) {
		var date = field.parseDate(val);

		if(!date){
			return;
		}
		if (field.startDateField && (!field.dateRangeMax || (date.getTime() != field.dateRangeMax.getTime()))) {
			var start = Ext.getCmp(field.startDateField);
			start.setMaxValue(date);
			field.dateRangeMax = date;
			//start.validate();
		}
		else if (field.endDateField && (!field.dateRangeMin || (date.getTime() != field.dateRangeMin.getTime()))) {
			var end = Ext.getCmp(field.endDateField);
			if(hi1.globalVariables.cessationDateValidation == 'true'){				
				end.setMinValue(new Date());
			}else{
				end.setMinValue(date);
			}
			//end.setMinValue(date);
			//debe poder cesarse desde la fecha actual
			//end.setMinValue(new Date());
			field.dateRangeMin = date;
			end.validate();
		}

		/*
		 * Devolvemos siempre true, ya que utilizamos este vtype para
		 * configurar el rango de fechas permitido
		 */
		
		  	
    	return true;
		
		
	}
    
});

/** 
 * VALIDADOR DE RANGO DE TIEMPOS
 **/
Ext.apply(Ext.form.VTypes, {
	timerange_inicial : function(val, field) {  	
		var startDateValue = Ext.getCmp(field.startDateField).getValue();
		var endDateValue = Ext.getCmp(field.endDateField).getValue();
		//A�adimos una comprobacion para verificar si la cadena escrita en el campo es una fecha para evitar errores js.
		if ( (Object.prototype.toString.call(startDateValue) === "[object Date]") &&  (Object.prototype.toString.call(endDateValue) === "[object Date]") ) {

			if (Ext.getCmp(field.startDateField).getValue()!=null && Ext.getCmp(field.endDateField).getValue()!=null){  	

				if (Ext.getCmp(field.endTimeField).getValue()!=null && Ext.getCmp(field.id).getValue()!=null){    // Validamos una vez que los 4 campos no esten vac�os

					var fechaInicio = "";
					var fechaFinal = "";

					//Si introducimos las fechas desde el teclado, el objeto es de tipo string y getValue nos devuelve la fecha en formato valido
					//No se puede obtener el dia, mes y anio por separado
					if (typeof(Ext.getCmp(field.startDateField).getValue()) != 'string'){
						fechaInicio = Ext.getCmp(field.startDateField).getValue().getDate()+"/"+Ext.getCmp(field.startDateField).getValue().getMonth()+"/"+Ext.getCmp(field.startDateField).getValue().getFullYear();
					}
					else{
						fechaInicio = Ext.getCmp(field.startDateField).getValue();
					}

					if (typeof(Ext.getCmp(field.endDateField).getValue()) != 'string'){
						fechaFinal = Ext.getCmp(field.endDateField).getValue().getDate()+"/"+Ext.getCmp(field.endDateField).getValue().getMonth()+"/"+Ext.getCmp(field.endDateField).getValue().getFullYear();
					}
					else{
						fechaFinal = Ext.getCmp(field.endDateField).getValue();
					}

//					var fechaInicio = Ext.getCmp(field.startDateField).getValue().getDate()+"/"+Ext.getCmp(field.startDateField).getValue().getMonth()+"/"+Ext.getCmp(field.startDateField).getValue().getFullYear();
//					var fechaFinal = Ext.getCmp(field.endDateField).getValue().getDate()+"/"+Ext.getCmp(field.endDateField).getValue().getMonth()+"/"+Ext.getCmp(field.endDateField).getValue().getFullYear();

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
		//A�adimos una comprobacion para verificar si la cadena escrita en el campo es una fecha para evitar errores js.
		if ( (Object.prototype.toString.call(startDateValue) === "[object Date]") &&  (Object.prototype.toString.call(endDateValue) === "[object Date]") ) {

			if (Ext.getCmp(field.startDateField).getValue()!=null && Ext.getCmp(field.endDateField).getValue()!=null){  	

				if (Ext.getCmp(field.id).getValue()!=null && Ext.getCmp(field.startTimeField).getValue()!=null){    // Validamos una vez que los 4 campos no esten vac�os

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

/**
 * VALIDADOR PARA FECHAS POSTERIORES A HOY
 */
Ext.apply(Ext.form.VTypes, {
    date_final_hoy : function(val, field) {  
    
    	var fieldDate = field.parseDate(val);
    	var currentDate = new Date();
    	
    	if (fieldDate > currentDate) {
    		return true;
    	} else {
    		return false;
    	}
    	
    	
    }
});



/** 
 * VALIDADOR PARA IMSI 
 * International Mobile Subscriber Identity tiene una longitud maxima de 15 digitos.
 * BOE definido como OctetString de longitud entre 3 y 8.
 * 
 * http://en.wikipedia.org/wiki/International_Mobile_Subscriber_Identity
 */
Ext.apply(Ext.form.VTypes, {
    imsiValidator: function(value, element) {
    element.setFieldLabel('<b>IMSI </b>');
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


/** 
 * VALIDADOR PARA NUMEROS DE IMEI 
 **/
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


/*************/
/**CAMBIO REQUERIDO PARA EL TICKET 	0003163*/
/** 
 * VALIDADOR PARA NUMEROS DE IMEI 
 **/
Ext.apply(Ext.form.VTypes, {
	hi1ImeiValidator: function(value, element) {
	  if (value.length < 15)
	  {
		  this.hi1ImeiValidatorText = 'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de 15 n&uacute;meros';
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
	  else if (/^([0-9]{15})+$/.test(value))
	  {
		  element.setFieldLabel('<b>IMEI   </b>');
		  return true;
	  }
	  else
	  {
		  hi1ImeiValidatorText:'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de entre 15 n&uacute;meros';
		  return false;
	  }
	},
	hi1ImeiValidatorText:'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de entre 15 n&uacute;meros'
});
/*************/

/** 
 * VALIDADOR PARA NUMEROS MOVILES 
 **/

Ext.apply(Ext.form.VTypes, {
    phone: function (value, field) {
//    	field.setFieldLabel('<b>MOVIL   </b>');
        return value.replace(/[ \-\(\)]/g, '').length == 9;
    },
    phoneText: 'Numero de telefono incorrecto. La longitud del numero debe ser de 9 digitos.',
    phoneMask: /[ \d\-\(\)]/
});

/**
 *  VALIDADOR PARA NUMEROS DE TELEFONO FIJOS
 **/

Ext.apply(Ext.form.VTypes, {
    numTelValidator: function(value, element) {
//    	element.setFieldLabel('<b>FIJO  </b>');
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

/** 
 * VALIDADOR PARA EL NUMERO DE MANDAMIENTO
 **/
/*Ext.apply(Ext.form.VTypes, {
	warrantNumberValidator: function(value, element) {
		if (/^[0-9a-zA-Z.,-;]{1,11}\/[0-9]{4}$/.test(value))
       		return true;
 		else
       		return false;
	},
	warrantNumberValidatorText:'N&ordm; de procedimiento no v&aacute;lido.\nDebe tener formato N/AAAA y una longitud de entre 6 y 16 caracteres.'
});*/

/** 
 * VALIDADOR REFERENCIA INTERNA DEL MANDAMIENTO 
 **/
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

/** 
 * VALIDADOR PARA EL NUMERO DE MANDAMIENTOS DE VALIDADOR AL CREAR O MODIFICAR UN MANDAMIENTO 
 **/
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
