package utilities;

import java.util.regex.Pattern;

import utilities.constants.InputFieldsConstants;
import utilities.constants.RegExpConstants;

public class ValidatorsFunctions {
	/**
	 * 
	 * @param luhn
	 * @return
	 */
	public static synchronized int calculateLuhn(String luhn)
	{
		int sum = 0;
	    for (int i=0; i < luhn.length(); i++ )
	    {
			sum += Integer.parseInt(luhn.substring(i,i+1));
	    }
	    int[]  delta = {0,1,2,3,4,-4,-3,-2,-1,0};
		for (int i= luhn.length()-1; i>=0; i-=2 )
	    {
			int deltaIndex = Integer.parseInt(luhn.substring(i,i+1));
			int deltaValue = delta[deltaIndex];
			sum += deltaValue;
		}
		
		int mod10 = sum % 10;
		mod10 = 10 - mod10;
		if (mod10==10)
		{
			mod10=0;
		}
		return mod10;
	}
	
	/**
	 * 
	 * @param luhn
	 * @return
	 */
	public static synchronized boolean validateLuhn(String luhn)
	{
		int LuhnDigit = Integer.parseInt(luhn.substring(luhn.length()-1,luhn.length()));
		String LuhnLess = luhn.substring(0,luhn.length()-1);
		if (calculateLuhn(LuhnLess) == LuhnDigit)
		{
			return true;
		}
		return false;
	}
	
	/**
	 * Metodo para obtener el tipo de IP
	 * 
	 * @param ip
	 * @returns -1 si el tipo de IP es desconocido
	 */
	 public static int getIpType(String ip){  
		 int type = -1;
		 if (Pattern.matches(RegExpConstants.RDHI_REGEX_IPv4, ip))
		 {
			 type = InputFieldsConstants.RDHI_IPV4_TYPE;
		 }
		 else if (Pattern.matches(RegExpConstants.RDHI_REGEX_IPv6, ip))
		 {
			 type = InputFieldsConstants.RDHI_IPV6_TYPE;
		 }
		 else if (Pattern.matches(RegExpConstants.RDHI_REGEX_IP_TEXT_ADDR, ip))
		 {
			 type = InputFieldsConstants.RDHI_IP_TEXT_ADDR_TYPE;
		 }
		 return type;
	 }

	/**
	 * Funcion para validar la letra de control del DNI.
	 * 
	 * Se calcula cogiendo todas las letras en un orden concreto, que no es el orden alfabetico logico, sino este TRWAGMYFPDXBNJZSQVHLCKE
	 * y seleccionando la que coincide en la posicion igual al resto de dividir el numero del dni entre 23.
	 * 
	 * @param dni
	 * @return
	 */
	public static synchronized boolean validateDni(String dni)
	{
		char[] letras = { 'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D',
				'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E' };
		int numDni = Integer.parseInt(dni.substring(0, dni.length() - 1));
		char letraOk = letras[numDni % 23];
		String letraDni = (dni.substring(dni.length() - 1, dni.length())).toUpperCase();
		if (letraOk == letraDni.charAt(0)) 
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
	public static synchronized boolean validateCif(String cif)
	{
		int odd = 0;
		int even = 0;
		int n;
		
		//nos quedamos con los digitos centrales
		String numbers = cif.substring(1,cif.length()-1);
		for (int i = 0; i < numbers.length(); ++i)
		{
			n = Integer.parseInt(numbers.substring(i, i+1));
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
		 
		int control_digit;
		//nos quedamos con el ultimo digito de la suma
		int c = (even + odd)%10;
		if (c > 0)
			control_digit = (10 - c);
		else
			control_digit = 0;
		
		String control_letter = "JABCDEFGHI".substring(control_digit, control_digit+1);	 
		//comprobamos si el ultimo caracter se corresponde con la letra o con el digito de control
		if (cif.substring(cif.length()-1, cif.length()).equals(control_letter) || cif.substring(cif.length()-1, cif.length()).equals(Integer.toString(control_digit)))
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
	public static synchronized boolean validateNie(String nie){
		 char letra = nie.charAt(0);//primera letra
		 boolean valido = false;
		 
		 switch (letra)
		 {
		 	case 'x':
		 	case 'X':
		 		valido = validateDni("0"+nie.substring(1,nie.length()));
		 	break;
		 	case 'y':
		 	case 'Y':
		 		valido = validateDni("1"+nie.substring(1,nie.length()));
		 	break;
		 	case 'z':
		 	case 'Z':
		 		valido = validateDni("2"+nie.substring(1,nie.length()));
	 		break;
		 }
		 
		 return valido;
	 }
}
