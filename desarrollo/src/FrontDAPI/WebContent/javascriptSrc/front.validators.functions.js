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