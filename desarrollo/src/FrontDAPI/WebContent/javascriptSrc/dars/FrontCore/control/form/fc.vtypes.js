/******************************************/
//Validadores para los campos de la aplicacion

//Ext.define('Override.form.field.VTypes', {
//override: 'Ext.form.field.VTypes',

//// vtype validation function
//time: function(value) {
//return this.timeRe.test(value);
//},
//// RegExp for the value to be tested against within the validation function
//timeRe: /^([1-9]|1[0-9]):([0-5][0-9])(\s[a|p]m)$/i,
//// vtype Text property: The error text to display when the validation function returns false
//timeText: 'Not a valid time.  Must be in the format "12:34 PM".',
//// vtype Mask property: The keystroke filter mask
//timeMask: /[\d\s:amp]/i
//});




/********************************/




//Ext.define('Override.form.field.VTypes', {
//override: 'Ext.form.field.VTypes',
//// vtype validation function
//imei: function(value, component) {
//console.log('prueba imei', component);
////comprobacion de la funcion
////return this.timeHourRe.test(value);
//return false;
//},
//// vtype Text property: The error text to display when the validation function returns false
//imeiText: 'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de 15 n&uacute;meros'
//});

//Ext.apply(Ext.form.VTypes, {
//	imei: function(value, component) {
//		//comprobacion de la funcion
//		//return this.timeHourRe.test(value);
//		return false;
//	},
//	// vtype Text property: The error text to display when the validation function returns false
//	imeiText: 'IMEI no v&aacute;lido.\nLa longitud del IMEI debe ser de 15 n&uacute;meros'
//})

/****************************************/




/* Clase que contiene la definicion de validadores para los campos de la app*/

/***EJEMPLOS**/
//Ext.form.VTypes["hostnameVal1"] = /^[a-zA-Z][-.a-zA-Z0-9]{0,254}$/;
//Ext.form.VTypes["hostnameVal2"] = /^[a-zA-Z]([-a-zA-Z0-9]{0,61}[a-zA-Z0-9]){0,1}([.][a-zA-Z]([-a-zA-Z0-9]{0,61}[a-zA-Z0-9]){0,1}){0,}$/;
//Ext.form.VTypes["ipVal"] = /^([1-9][0-9]{0,1}|1[013-9][0-9]|12[0-689]|2[01][0-9]|22[0-3])([.]([1-9]{0,1}[0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])){2}[.]([1-9][0-9]{0,1}|1[0-9]{2}|2[0-4][0-9]|25[0-4])$/;
//Ext.form.VTypes["netmaskVal"] = /^(128|192|224|24[08]|25[245].0.0.0)|(255.(0|128|192|224|24[08]|25[245]).0.0)|(255.255.(0|128|192|224|24[08]|25[245]).0)|(255.255.255.(0|128|192|224|24[08]|252))$/;
//Ext.form.VTypes["portVal"] = /^(0|[1-9][0-9]{0,3}|[1-5][0-9]{4}|6[0-4][0-9]{3}|65[0-4][0-9]{2}|655[0-2][0-9]|6553[0-5])$/;
//Ext.form.VTypes["multicastVal"] = /^((22[5-9]|23[0-9])([.](0|[1-9][0-9]{0,1}|1[0-9]{2}|2[0-4][0-9]|25[0-5])){3})|(224[.]([1-9][0-9]{0,1}|1[0-9]{2}|2[0-4][0-9]|25[0-5])([.](0|[1-9][0-9]{0,1}|1[0-9]{2}|2[0-4][0-9]|25[0-5])){2})|(224[.]0[.]([1-9][0-9]{0,1}|1[0-9]{2}|2[0-4][0-9]|25[0-5])([.](0|[1-9][0-9]{0,1}|1[0-9]{2}|2[0-4][0-9]|25[0-5])))$/;
//Ext.form.VTypes["usernameVal"] = /^[a-zA-Z][-_.a-zA-Z0-9]{0,30}$/;
//Ext.form.VTypes["passwordVal1"] = /^.{6,31}$/;
//Ext.form.VTypes["passwordVal2"] = /[^a-zA-Z].*[^a-zA-Z]/;
//Ext.form.VTypes["hostname"]=function(v){
//if(!Ext.form.VTypes["hostnameVal1"].test(v)){
//Ext.form.VTypes["hostnameText"]="Must begin with a letter and not exceed 255 characters"
//return false;
//}
//Ext.form.VTypes["hostnameText"]="L[.L][.L][.L][...] where L begins with a letter, ends with a letter or number, and does not exceed 63 characters";
//return Ext.form.VTypes["hostnameVal2"].test(v);
//}
//Ext.form.VTypes["hostnameText"]="Invalid Hostname"
//Ext.form.VTypes["hostnameMask"]=/[-.a-zA-Z0-9]/;
//Ext.form.VTypes["ip"]=function(v){
//return Ext.form.VTypes["ipVal"].test(v);
//}
//Ext.form.VTypes["ipText"]="1.0.0.1 - 223.255.255.254 excluding 127.x.x.x"
//Ext.form.VTypes["ipMask"]=/[.0-9]/;
//Ext.form.VTypes["netmask"]=function(v){
//return Ext.form.VTypes["netmaskVal"].test(v);
//}
//Ext.form.VTypes["netmaskText"]="128.0.0.0 - 255.255.255.252"
//Ext.form.VTypes["netmaskMask"]=/[.0-9]/;
//Ext.form.VTypes["port"]=function(v){
//return Ext.form.VTypes["portVal"].test(v);
//}
//Ext.form.VTypes["portText"]="0 - 65535"
//Ext.form.VTypes["portMask"]=/[0-9]/;
//Ext.form.VTypes["multicast"]=function(v){
//return Ext.form.VTypes["multicastVal"].test(v);
//}
//Ext.form.VTypes["multicastText"]="224.0.1.0 - 239.255.255.255"
//Ext.form.VTypes["multicastMask"]=/[.0-9]/;
//Ext.form.VTypes["username"]=function(v){
//return Ext.form.VTypes["usernameVal"].test(v);
//}
//Ext.form.VTypes["usernameText"]="Username must begin with a letter and cannot exceed 255 characters"
//Ext.form.VTypes["usernameMask"]=/[-_.a-zA-Z0-9]/;
//Ext.form.VTypes["password"]=function(v){
//if(!Ext.form.VTypes["passwordVal1"].test(v)){
//Ext.form.VTypes["passwordText"]="Password length must be 6 to 31 characters long";
//return false;
//}
//Ext.form.VTypes["passwordText"]="Password must include atleast 2 numbers or symbols";
//return Ext.form.VTypes["passwordVal2"].test(v);
//}
//Ext.form.VTypes["passwordText"]="Invalid Password"
//Ext.form.VTypes["passwordMask"]=/./;
/*************/

//Espacio para vTypes anadidos
Ext.form.VTypes["numericVal"] = /^[0-9]+$/;
Ext.form.VTypes["numeric"]=function(v){
	return Ext.form.VTypes["numericVal"].test(v);
};
Ext.form.VTypes["numericText"]="S&oacute;lo se admiten valores n&uacute;mericos";
Ext.form.VTypes["numericMask"]=/[0-9]/;

Ext.form.VTypes["timeVal"] = /^([0-9]|[0-9][0-9]):([0-5][0-9])$/i;
Ext.form.VTypes["time"]=function(v){
	return Ext.form.VTypes["timeVal"].test(v);
};
Ext.form.VTypes["timeMask"] = /[\d\s:]/i;
Ext.form.VTypes["timeText"] = 'No es una hora valida. Debe tener el formato "00:00 - 23:59".';

//Fin de espacio para vTypes anadidos





/*VALIDADOR DE RANGO DE FECHAS */
/**
 * Clase js para la definicion de validadores de los campos 
 */
/**
 * Validador para campos de fecha inicial y final
 */
Ext.apply(Ext.form.VTypes, {
	daterange: function(val, field) {
		var date = field.parseDate(val);
		if (!date) {
			this.daterangeText = "La fecha introducida no es una cadena válida"
			return false;
		}
		if (field.startDateField && (!this.dateRangeMax || (date.getTime() != this.dateRangeMax.getTime()))) {
			var start = field.up('form').down('datefield[vfield=start_date]');
			start.setMaxValue(date);
			start.validate();
			this.dateRangeMax = date;
		}
		else if (field.endDateField && (!this.dateRangeMin || (date.getTime() != this.dateRangeMin.getTime()))) {
			var end = field.up('form').down('datefield[vfield=end_date]');
			end.setMinValue(date);
			end.validate();
			this.dateRangeMin = date;
		}
		return true;
	},
	//TODO multilang
	daterangeText: 'La fecha de inicio debe ser menor que la de fin'
});


/**
 * Definicion de validador para los campos de horas
 */
//Ext.define('Override.form.field.VTypes', {
//	override: 'Ext.form.field.VTypes',
//	// vtype validation function
//	timeHour: function(value) {
//		return this.timeHourRe.test(value);
//	},
//	// RegExp for the value to be tested against within the validation function
//	timeHourRe: /^([1-9]|1[0-9]):([0-5][0-9]):([0-5][0-9])\s/i,
//	// vtype Text property: The error text to display when the validation function returns false
//	timeHourText: 'Formato de hora no válido, debe ser hh:mm:ss',
//	// vtype Mask property: The keystroke filter mask
//	//timeHourMask: /[\d\s:amp]/i
//});

//TODO repasar como hacer la validacion entre campos de hora+fechas cruzadas
//FIXME hacer un unico validador de fecha+hora con campos combinados
/**
 * Validador para campos de hora inicial y hora final
 */
Ext.apply(Ext.form.VTypes, {
	daterangeHour: function(val, field) {
		var date = field.parseDate(val);
		if (!date) {
			this.daterangeHourText = "La hora introducida no es válida"
			return false;
		}
		if (field.startDateField && (!this.dateRangeMax || (date.getTime() != this.dateRangeMax.getTime()))) {
			var start = field.up('form').down('datefield[vfield=start_hour]');
			start.setMaxValue(date);
			start.validate();
			this.dateRangeMax = date;
		}
		else if (field.endDateField && (!this.dateRangeMin || (date.getTime() != this.dateRangeMin.getTime()))) {
			var end = field.up('form').down('datefield[vfield=end_hour]');
			end.setMinValue(date);
			end.validate();
			this.dateRangeMin = date;
		}
		return true;
	},
	//TODO multilang
	daterangeHourText: 'La hora de inicio debe ser menor que la de fin'
});


/******************************************************************************************/
/**
 * 
 * DEFINICION DE FUNCIONES UTILIZADAS EN LOS VALIDADORES DE 'front.validators.js'
 * 
 */

// FUNCIONES DE LUHN - CHEQUEO DE IMEI
function calculateLuhn(Luhn)
 {
    var sum = 0;
    for (i=0; i<Luhn.length; i++ )
    {
		sum += parseInt(Luhn.substring(i,i+1));
    }
	var delta = new Array (0,1,2,3,4,-4,-3,-2,-1,0);
	for (i=Luhn.length-1; i>=0; i-=2 )
    {
		var deltaIndex = parseInt(Luhn.substring(i,i+1));
		var deltaValue = delta[deltaIndex];
		sum += deltaValue;
	}
	var mod10 = sum % 10;
	mod10 = 10 - mod10;
	if (mod10==10)
	{
		mod10=0;
	}
	return mod10;
 }

 function validateLuhn(Luhn)
 {
	var LuhnDigit = parseInt(Luhn.substring(Luhn.length-1,Luhn.length));
	var LuhnLess = Luhn.substring(0,Luhn.length-1);
	if (calculateLuhn(LuhnLess)==parseInt(LuhnDigit))
	{
		return true;
	}
	return false;
 }
 
 /**
  * Funcion para validar la letra de control del DNI.
  * 
  * Se calcula cogiendo todas las letras en un orden concreto, que no es el orden alfabetico logico, sino este TRWAGMYFPDXBNJZSQVHLCKE
  * y seleccionando la que coincide en la posicion igual al resto de dividir el numero del dni entre 23.
  */
 function validateDni(dni)
 {
	 var letras = 'TRWAGMYFPDXBNJZSQVHLCKE';
	 var numDni = parseInt(dni.substring(0,dni.length-1));
	 var letraOk = letras.charAt(numDni % 23);
	 if (letraOk == (dni.substring(dni.length-1,dni.length)).toUpperCase())
	 {
		 return true;
	 }
	 return false;
 }
 
 /**
  * Funcion para validar CIF. 
  * 
  * El primer digito es una letra que indica el tipo de la organizacion. Los siete digitos siguientes son numeros y 
  * el ultimo es el digito de control que puede ser un numero o una letra. 
  * Las operaciones para calcular el digito de control se realizan sobre los siete digitos centrales.
  * 
  * 	(A) Sumar los digitos de las posiciones pares.
  * 	(B) Para cada uno de los digitos de la posiciones impares, multiplicarlo por 2 y sumar los digitos del resultado.
  * 
  * Sumar A y B, quedarse con el digito de las unidades, restarselo a 10 y comparar el digito de control recibido con ese valor o con la letra correspondiente. 
  * 
  */
 function validateCif(cif)
 {
	 var odd = 0;
	 var even = 0;
	 var n;
	 //nos quedamos con los digitos centrales
	 var numbers = cif.substring(1,cif.length-1);
	 
	 for (var i = 0; i < numbers.length; ++i)
	 {
		 n = parseInt(numbers[i]);
		 //sumar digitos impares y pares por separado
		 if (i%2 == 0)
		 {
			 n *= 2;
			 odd += n < 10 ? n : n - 9;
		 }
		 else
		 {
			 even += n;
		 }
	 }
	 
	 var control_digit;
	 //nos quedamos con el ultimo digito de la suma
	 var suma = (even + odd).toString();
	 var c = suma.substr(suma.length-1, suma.length);
	 if (parseInt(c) > 0)
		 control_digit = (10 - c);
	 else
		 control_digit = 0;
	 var control_letter = 'JABCDEFGHI'.substring(control_digit, control_digit+1);
	 
	 //comprobamos si el ultimo caracter se corresponde con la letra o con el digito de control
	 if (cif.substring(cif.length-1, cif.length) == control_letter || cif.substring(cif.length-1, cif.length) == control_digit)
		 return true;
	 
	 return false;
 }
 
 /**
  * Funcion para validar NIE. Para calcular la letra final de este numero, se sustituye la primera letra por los 
  * siguientes valores X=0, Y=1, y Z=2 y con esta sustitucion hecha se hace el mismo proceso que para calcular la 
  * letra del DNI.
  * 
  * @param nie
  * @returns {Boolean}
  */
 function validateNie(nie){
	 var letra = nie.charAt(0);//primera letra
	 var valido = false;
	 
	 switch (letra)
	 {
	 	case 'x':
	 	case 'X':
	 		valido = validateDni("0"+nie.substring(1,nie.length));
	 	break;
	 	case 'y':
	 	case 'Y':
	 		valido = validateDni("1"+nie.substring(1,nie.length));
	 	break;
	 	case 'z':
	 	case 'Z':
	 		valido = validateDni("2"+nie.substring(1,nie.length));
 		break;
	 }
	 
	 return valido;
 }
 
 
 
 
 /* Clase que contiene la definicion de validadores
  * para campos de formularios*/

 //Espacio para vTypes anadidos
 Ext.form.VTypes["numericVal"] = /^[0-9]+$/;
 Ext.form.VTypes["numeric"]=function(v){
  return Ext.form.VTypes["numericVal"].test(v);
 };
 Ext.form.VTypes["numericText"]="S&oacute;lo se admiten valores n&uacute;mericos";
 Ext.form.VTypes["numericMask"]=/[0-9]/;

 Ext.form.VTypes["timeVal"] = /^([0-9]|[0-9][0-9]):([0-5][0-9])$/i;
 Ext.form.VTypes["time"]=function(v){
  return Ext.form.VTypes["timeVal"].test(v);
 };
 Ext.form.VTypes["timeMask"] = /[\d\s:]/i;
 Ext.form.VTypes["timeText"] = 'No es una hora valida. Debe tener el formato "00:00 - 23:59".';

 //Fin de espacio para vTypes anadidos


// /* VALIDADOR DE RANGO DE FECHAS */
// Ext.apply(Ext.form.VTypes, {
// 	daterange : function(val, field) {
// 		var date = field.parseDate(val);
// 		var currentDate = new Date();
//
// 		if(!date){
// 			return;
// 		}
// 		if (field.startDateField && (!field.dateRangeMax || (date.getTime() != field.dateRangeMax.getTime()))) {
// 			var start = Ext.getCmp(field.startDateField);
// 			start.setMaxValue(date);
// 			field.dateRangeMax = date;
// 			start.validate();
// 			if (date > currentDate){
// 				return false;
// 			} else {
// 				return true;
// 			}
// 		}
// 		else if (field.endDateField && (!field.dateRangeMin || (date.getTime() != field.dateRangeMin.getTime()))) {
// 			var end = Ext.getCmp(field.endDateField);
// 			end.setMinValue(date);
// 			field.dateRangeMin = date;
// 			end.validate();
// 			if (date > currentDate){
// 				return false;
// 			} else {
// 				return true;
// 			}
// 		}
//
// 		/*
// 		 * Devolvemos siempre true, ya que utilizamos este vtype para
// 		 * configurar el rango de fechas permitido
// 		 */
// 		  	
//     	return true;
// 	
// 	}
//     
// });

 /*Validador de rango de fechas para HI1*/
 Ext.apply(Ext.form.VTypes, {
 	daterange_hi1 : function(val, field) {
 		var date = field.parseDate(val);

 		if(!date){
 			return;
 		}
 		if (field.startDateField && (!field.dateRangeMax || (date.getTime() != field.dateRangeMax.getTime()))) {
 			var start = Ext.getCmp(field.startDateField);
 			start.setMaxValue(date);
 			field.dateRangeMax = date;
 			start.validate();
 		}
 		else if (field.endDateField && (!field.dateRangeMin || (date.getTime() != field.dateRangeMin.getTime()))) {
 			var end = Ext.getCmp(field.endDateField);
 			end.setMinValue(date);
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

 /*Validador para fechas ANTERIORES al d�a de hoy. Validador para la Fecha del Mandamiento Judicial*/
 Ext.apply(Ext.form.VTypes, {
     warrantDateValidator : function(val, field) {  
     
     	var fieldDate = field.parseDate(val);
     	var currentDate = new Date();
     	
     	if (fieldDate > currentDate) {
     		this.warrantDateValidatorText = 'La fecha no es valida. La Fecha del Mandamiento Judicial debe ser hoy o anterior a hoy.';
     		return false;
     	} else {
     		return true;
     	}
     }
 });

 /* VALIDADOR DE RANGO DE TIEMPOS*/
 Ext.apply(Ext.form.VTypes, {
     timerange_inicial : function(val, field) {  	

     	if (Ext.getCmp(field.startDateField).getValue()!=null && Ext.getCmp(field.endDateField).getValue()!=null){  	
     		
     		if (Ext.getCmp(field.endTimeField).getValue()!=null && Ext.getCmp(field.id).getValue()!=null){    // Validamos una vez que los 4 campos no esten vac�os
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
     	
     	return true;
     	
     }

 });

 Ext.apply(Ext.form.VTypes, {
     timerange_final : function(val, field) {  	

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
 	    	//element.setFieldLabel('<b>IMEI   </b><img title="Aviso. El d&iacute;gito de control no es correcto" src=images/warning-icon.png alt="Aviso. El d&iacute;gito de control no es correcto";>');
 	    	element.setFieldLabel('<b>IMEI   </b> '+ 'Aviso. El d&iacute;gito de control no es correcto');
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
 /***********************/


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

 /* VALIDADOR PARA NUMEROS DE TELEFONO */
 Ext.apply(Ext.form.VTypes, {
     numTelValidatorSgi: function(value, element) {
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

 /* VALIDADOR PARA NUMEROS DE DNI PARA CASOS CON NACIONALIDAD ESPA�OLA*/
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
 /* VALIDADOR PARA NUMEROS DE DNI QUE NO SEAN ESPA�OLES */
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

 /* VALIDADOR PARA NUMEROS DE TELEFONO QUE SEAN ESPAÑOLES */
 Ext.apply(Ext.form.VTypes, {
 	phoneCodeSpainValidator: function(value, element) {
 		if (/^[0-9]{9}$/.test(value))
 	    {
 	 		return true;
 	 	}
 		else
 		{
 	        return false;
 	    }
 	},	
 	phoneCodeSpainValidatorText:'N&uacute;mero de tel&eacute;fono no v&aacute;lido. Tiene que tener 9 d&iacute;gitos.'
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
  * Como primer d�gito solo se permite un conjunto de letras (http://es.wikipedia.org/wiki/C%C3%B3digo_de_identificaci%C3%B3n_fiscal)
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
 /* VALIDADOR PARA NUMEROS DE CIF QUE NO SEAN ESPA�OLES */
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
 /* VALIDADOR PARA NUMEROS DE PASAPORTE QUE NO SEAN ESPA�OLES */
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
 /* VALIDADOR PARA NUMEROS DE NIE QUE NO SEAN ESPA�OLES */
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
 //Para 2G/3G: 15 d�gitos, repartidos en 4 campos. 214;01;19911;10559
 //Para 4G: 15 d�gitos separados en 4 campos. 214;01;0081911;005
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

 /* VALIDADOR PARA EL NUMERO DE PROCEDIMIENTO NUMERICO*/
 Ext.apply(Ext.form.VTypes, {
 	warrantNumberValidator: function(value, element) {
 		//Validador númerico
 		if (/^[0-9]{1,11}\/[0-9]{4}$/.test(value)){
 			return true;
 		}	
 		else{
 			return false;
 		}
 	},
 	warrantNumberValidatorText:'N&ordm; de procedimiento no v&aacute;lido para la operadora seleccionada.\nDebe tener formato N/AAAA donde N solo puede ser numerico y una longitud de entre 6 y 16 caracteres.'
 });


 /* VALIDADOR PARA EL NUMERO DE PROCEDIMIENTO ALFANUMERICO*/
 Ext.apply(Ext.form.VTypes, {
 	warrantAlphaNumericValidator: function(value, element) {
 		//Validador alfanúmerico
 		if (/^[0-9a-zA-Z.,-;]{1,11}\/[0-9]{4}$/.test(value)){
 			return true;
 		}
 		else{
 			return false;
 		}
 	},
 	warrantAlphaNumericValidatorText:'N&ordm; de procedimiento no v&aacute;lido.\nDebe tener formato N/AAAA y una longitud de entre 6 y 16 caracteres.'
 });
 
 Ext.apply(Ext.form.VTypes, {
		hi1ManualLiidValidator: function(value, element) {
			//Validador alfanúmerico
			if (/^[a-zA-Z0-9_\/-]+$/.test(value)){
				return true;
			}
			else{
				return false;
			}
		},
		hi1ManualLiidValidatorText:'El Liid introducido no es v&aacute;lido. Solo puede contener letras, n&uacute;meros, -, _ y /'
	});
 
 Ext.apply(Ext.form.VTypes, {
	 	procedureNumberValidator: function(value, element) {
	 		//Validador alfanúmerico
	 		if (/^[0-9a-zA-Z.,-;]{1,11}\/[0-9]{4}$/.test(value)){
	 			return true;
	 		}
	 		else{
	 			return false;
	 		}
	 	},
	 	procedureNumberValidatorText:'N&ordm; de procedimiento no v&aacute;lido.\nDebe tener formato N/AAAA y una longitud de entre 6 y 16 caracteres.'
	 });
 //////////////////////////////////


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
 
 /* VALIDADOR PARA EL CAMPO N.I.V */
 Ext.apply(Ext.form.VTypes, {
 	fieldNivValidator: function(value, element) {
 		var formatoNiv = '<br/>-Tiene una longitud de 10 caracteres' +
 		'<br/>-El primer carácter es una letra.' +
 		'<br/>-El segundo carácter es una letra o una “/”' +
 		'<br/>-Los siguientes 5 caracteres son numéricos' +
 		'<br/>-El siguiente carácter es siempre una “/”' +
 		'<br/>-Los dos últimos caracteres son dígitos y corresponden al año en curso.';
 		
 		if (value.length != 10)
 		{
    			this.fieldNivValidatorText = 'La longitud de la cadena debe ser de 10 caracteres y cumplir el siguiente formato: ' +formatoNiv;
        		return false;
    		}
 		
 		if (/^[a-zA-Z\xF1\xD1]{1}[a-zA-Z\xF1\xD1/]{1}[0-9]{5}[/]{1}[0-9]{2}$/.test(value))
        		return true;
  		else
  		{
  			this.fieldNivValidatorText = 'El NIV introducido no es v&aacute;lido. Debe tener el siguiente formato: ' +formatoNiv;
        		return false;
  		}
 		
 	},
 	fieldNivValidatorText: 'El NIV introducido no es v&aacute;lido. Debe tener el siguiente formato: '+
						 	'<br/>-Tiene una longitud de 10 caracteres' +
								'<br/>-El primer carácter es una letra.' +
								'<br/>-El segundo carácter es una letra o una “/”' +
								'<br/>-Los siguientes 5 caracteres son numéricos' +
								'<br/>-El siguiente carácter es siempre una “/”' +
								'<br/>-Los dos últimos caracteres son dígitos y corresponden al año en curso.'
 });
 
 
 function relatedCountryFieldVtype(field, relatedField, inputType){
		var value = field.getValue();
		relatedField.clearInvalid();
		//if(value == "ES"){
		if(value == 1){
			switch(inputType){
				case "6":
					Ext.apply(relatedField,{ vtype :'dniValidator'});
					break;
				case "7":
					Ext.apply(relatedField,{ vtype :'cifValidator'});
					break;
				case "8":
					Ext.apply(relatedField,{ vtype :'passportValidator'});
					break;
				case "9":
					Ext.apply(relatedField,{ vtype :'nieValidator'});
					break;
			}
		}else{
			switch(inputType){
				case "6":
					Ext.apply(relatedField,{ vtype :'dniNonValidator'});
					break;
				case "7":
					Ext.apply(relatedField,{ vtype :'cifNonValidator'});
					break;
				case "8":
					Ext.apply(relatedField,{ vtype :'passportNonValidator'});
					break;
				case "9":
					Ext.apply(relatedField,{ vtype :'nieNonValidator'});
					break;
			}
		}
		relatedField.validate();
	}
 
 
 
 
// /*VALIDADOR DEL CAMPO BEFOREREQUESTID DEL FORMULARIO DE ENVIO DE PETICIONES */
// Ext.apply(Ext.form.VTypes, {
// 	beforeRequestIdValidator: function(value, element){
// 		
// 		element.clearInvalid();
// 		/*Por defecto definiremos el mensaje de validaci�n como id de la petici�n erroneo.
// 		 *Cuando el usuario escriba sobre el combo, validaremos la longitud en primer lugar,
// 		 *por lo que en el caso de no ser v�lida, cambiaremos el mensaje de validaci�n que
// 		 *mostramos al usuario. */
// 		this.beforeRequestIdValidatorText= 'La petici&oacuten no se encuentra, es posible que no exista o el id introducido sea incorrecto.';
// 		
// 		if(value.length!=25){
// 			//Cambiamos el mensaje de error para mostrar el de la longitud.
// 			this.beforeRequestIdValidatorText = 'La longitud de la cadena debe ser de 25 caracteres.' ;
// 			return false;
// 		}else{			
// 			Ext.Ajax.request({
// 				  url : '/FrontDAPI/ValidarBeforeRequestId?bRequest_id='+value,
// 				  method: 'POST',
// 				  success: function (result,request)
// 				  {
// 						var json = doJSON(result.responseText);
// 						if(json.success && result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") == null)
// 						{
// 							 element.clearInvalid();
// 							 element.setValidation(true);
// 						}
// 						else if(result.responseText.match("<script type=\'text/javascrip\' src=\'js/ext-all.js\'><\/script>") != null)
// 						{
// 							showSessionExpiredWindow();
// 							element.setValidation(false);
// 						}
// 						else
// 						{
// 							this.beforeRequestIdValidatorText= 'La petici&oacuten no se encuentra, es posible que no exista o el id introducido sea incorrecto.';
// 							element.setValidation(false);		
// 						}
// 						 
// 				 	},
// 				  failure: function (result,request){
// 				 		
// 					  	Ext.MessageBox.show('ERROR', 'No se ha podido validar el Request Number referenciado.'); 			    	 
// 						Ext.Ajax.request({
// 							url : 'WriteLog?error_info=error&mensaje=ERROR en la llamada al servlet ValidarBeforeRequestId',
// 							method: 'POST'
// 						});
// 												
// 						element.setValidation(false);
// 					}
// 				  });
//
// 			if(element.getValidation()== true){
// 				return true;
// 			}
// 			else{
// 				return false;
// 			}
// 		 }
// 		},
// 	//Mensaje de validaci�n por defecto.	  
// 	beforeRequestIdValidatorText: 'La petici&oacute;n no se encuentra, es posible que no exista o el id sea incorrecto.'
//})