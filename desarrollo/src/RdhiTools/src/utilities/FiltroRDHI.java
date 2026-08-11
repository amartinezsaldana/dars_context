package utilities;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;



public class FiltroRDHI {

	private String nombre;
	private String valor;
	private String tipo;
	private String comparacion;
	
	private String tabla;

	public static final String STRING = "string";
	public static final String DATE = "date";
	public static final String NUMERIC = "numeric";
	public static final String BOOLEAN = "boolean";
	public static final String LIST = "list";
	//Listas de 1 valor para N columnas
	public static final String LIST1N = "list1n";
	public static final String DURATION = "duration";
	public static final String DURATION_ITEM = "durationItem";
	public static final String IGUAL = "=";
	public static final String LIKE = "like";
	public static final String MAYOR = ">";
	public static final String MAYOR_IGUAL = ">=";
	public static final String MENOR = "<";
	public static final String MENOR_IGUAL = "<=";
	public static final String DISTINTO = "!=";
	public static final String IN = "IN";
	public static final String NOT_IN = "NOT IN";
	public static final String START = "start";

	public static final String MYSQL_UPPERCASE = "UCASE";
	public static final String ORACLE_UPPERCASE = "UPPER";


	public FiltroRDHI(){}

	public FiltroRDHI(String nombre, long valor) {
		this.nombre = nombre;
		this.valor = Long.toString(valor);
		tipo=NUMERIC;
		comparacion = IGUAL;
	}

	public FiltroRDHI(String nombre, int valor) {
		this.nombre = nombre;
		this.valor = Integer.toString(valor);
		tipo=NUMERIC;
		comparacion = IGUAL;
	}

	public FiltroRDHI(String nombre, String valor) {
		this.nombre = nombre;
		this.valor = valor;
		tipo=STRING;
		comparacion = IGUAL;
	}

	public FiltroRDHI(String nombre, String valor, String tipo) {
		this.nombre = nombre;
		this.valor = valor;
		this.tipo = tipo;
		comparacion = IGUAL;
	}

	public FiltroRDHI(String nombre, String valor, String tipo, String comparacion) {
		this.nombre = nombre;
		this.valor = valor;
		this.tipo = tipo;
		this.comparacion = comparacion;
	}
	
	public FiltroRDHI(String nombre, String valor, String tipo, String comparacion, String tabla) {
		this.nombre = nombre;
		this.valor = valor;
		this.tipo = tipo;
		this.comparacion = comparacion;
		this.tabla = tabla;
	}
	
	public String getComparacion() {
		comparacion = Utiles.esNulo(comparacion);
		comparacion=comparacion.replace("gt", MAYOR);
		comparacion=comparacion.replace("lt", MENOR);
		comparacion=comparacion.replace("get", MAYOR_IGUAL);
		comparacion=comparacion.replace("let", MENOR_IGUAL);
		comparacion=comparacion.replace("eq", IGUAL);
		return comparacion;
	}
	public void setComparacion(String comparacion) {
		this.comparacion = comparacion;
	}
	public String getNombre() {
		return Utiles.esNulo(nombre);
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo() {
		return Utiles.esNulo(tipo);
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getValor() {
		if (comparacion.contains(LIKE)){
			return Utiles.esNulo(valor.replace("_", "\\_"));
		}
		return Utiles.esNulo(valor);
	}

	public void setValor(String valor) {
		this.valor = valor;
	}
	
	public String getTabla() {		
		return Utiles.esNulo(tabla);
	}

	public void setTabla(String tabla) {
		this.tabla = tabla;
	}

	public String convertToUnicode(String stringToConvert){
		String convertedValue = stringToConvert;
		String [] original = {"á","à","ä","é","è","ë","í","ì","ï","ó","ò","ö","ú","ù","ü",
				"ñ","Á","À","Ä","É","È","Ë","Í","Ì","Ï","Ó","Ò","Ö","Ú","Ù","Ü","Ñ","ç","Ç","€"};
	    // Cadena de caracteres ASCII que reemplazarán los originales.

	    String [] ascii = {"\\\\\\\\\\\\\\\\u225?","\\\\\\\\\\\\\\\\u224?","\\\\\\\\\\\\\\\\u228?","\\\\\\\\\\\\\\\\u233?","\\\\\\\\\\\\\\\\u232?","\\\\\\\\\\\\\\\\u235?","\\\\\\\\\\\\\\\\u237?",
	    		"\\\\\\\\\\\\\\\\u236?","\\\\\\\\\\\\\\\\u239?","\\\\\\\\\\\\\\\\u243?","\\\\\\\\\\\\\\\\u242?","\\\\\\\\\\\\\\\\u246?","\\\\\\\\\\\\\\\\u250?","\\\\\\\\\\\\\\\\u249?","\\\\\\\\\\\\\\\\u252?",
	    		"\\\\\\\\\\\\\\\\u241?","\\\\\\\\\\\\\\\\u193?","\\\\\\\\\\\\\\\\u192?","\\\\\\\\\\\\\\\\u196?","\\\\\\\\\\\\\\\\u201?","\\\\\\\\\\\\\\\\u200?","\\\\\\\\\\\\\\\\u203?","\\\\\\\\\\\\\\\\u205?",
	    		"\\\\\\\\\\\\\\\\u204?","\\\\\\\\\\\\\\\\u207?","\\\\\\\\\\\\\\\\u211?","\\\\\\\\\\\\\\\\u210?","\\\\\\\\\\\\\\\\u214?","\\\\\\\\\\\\\\\\u218?","\\\\\\\\\\\\\\\\u217?","\\\\\\\\\\\\\\\\u220?",
	    		"\\\\\\\\\\\\\\\\u209?","\\\\\\\\\\\\\\\\u231?","\\\\\\\\\\\\\\\\u199?","\\\\\\\\\\\\\\\\u128?"};

	    for (int i=0; i< original.length; i++) {
	        // Reemplazamos los caracteres especiales.
	    	convertedValue = convertedValue.replaceAll(original[i], ascii[i]);
	    }
	    return convertedValue;
	}
	public String convertToString(String sgdb) {
		String valor = "";
		String nombre = null;
		String upperFn = MYSQL_UPPERCASE; // Valor por defecto

		String tabla=null;
		
		if(sgdb.equals("oracle"))
			upperFn = ORACLE_UPPERCASE;
		else if(sgdb.equals("mysql"))
			upperFn = MYSQL_UPPERCASE; //Caso no necesario en este momento por ser ya el valor por defecto
		

		nombre = getNombre();
		tabla = getTabla();
		//Comprobamos si hemos pasado la tabla, en caso negativo, añadimos SENT_REQUEST como tabla sobre la que tratar el REQUEST_NUMBER
		if(nombre.toUpperCase().contains("REQUEST_NUMBER") && (null==tabla || tabla.isEmpty())){
			nombre = "SENT_REQUESTS." +nombre;
			
		//OJO	
		//SI CAMBIA LA JERARQUIA EN EL ARBOL DE USUARIOS Y EL CODIGO DE GRUPO NO ES EL PRIMER OU HALLADO		
		//SERIA NECESARIO MODIFICARLO

		//Si tenemos un filtrado por CODIGO DE GRUPO filtraremos por el campo legible, por la primera OU.
		}else if(nombre.toUpperCase().contains("SENT_REQUESTS.COD_GRUPO")){
			//Mandamientos Judiciales
			nombre = "substr(substr(SENT_REQUESTS.COD_GRUPO,1, instr(SENT_REQUESTS.COD_GRUPO,',')-1),4)";
			
		}else if(nombre.toUpperCase().contains("HI1_REQUESTS.COD_GRUPO")){
			nombre = "substr(substr(HI1_REQUESTS.COD_GRUPO,1, instr(HI1_REQUESTS.COD_GRUPO,',')-1),4)";
			
		/*Se añade caso especial para las diligencias previas, de tal forma que el arbol de
		administración de usuarios funcione correctamente.*/
		}else if(nombre.toUpperCase().contains("DILIGENCIAS_PREVIAS.COD_GRUPO")){
			nombre = "( SENT_REQUESTS.COD_GRUPO || HI1_REQUESTS.COD_GRUPO )";
		}
		else if(nombre.toUpperCase().contains("COD_GRUPO")) {
	    	//Conservacion de Datos.
			nombre = "substr(substr(COD_GRUPO,1, instr(COD_GRUPO,',')-1),4)";
		}
		
		if(getComparacion().equalsIgnoreCase(IN))
		{
			//Caso especial para el filtrado de la columna de Mandamiento Original del grid.
			//Hay dos columnas que hacen referencia a la misma columna pero se filtran de diferente manera
			if(nombre.equalsIgnoreCase("ORIGINAL_WARRANT_DATE")){
				String formatValue = getValor().replace("[", "");
				formatValue = formatValue.replace("]", "");
				formatValue = formatValue.replace("\"", "'");
				
				if (Boolean.parseBoolean(formatValue)==true){
					valor = nombre + " IS NOT NULL ";
				}else{
					valor = nombre + " IS NULL ";
				}
			} else {
				//Formateamos la lista para poder usarla en la query de Oracle. Se eliminan los caracteres innecesarios
				String lista = getValor().replace("[", "");
				lista = lista.replace("]", "");
				lista = lista.replace("\"", "'");
				//Se controlan los casos especiales para los filtros de tipo lista en el grid. Especificando la tabla en la que esta el campo se evita que la query sea ambigua
				if(nombre.toUpperCase().contains("FLOW_STATE_ID"))
					valor = "SENT_REQUESTS."+nombre+ " IN (" +lista+")";
				else if(nombre.toUpperCase().contains("REQUEST_STATUS_ID"))
					valor = "REQUEST_STATUS."+nombre+ " IN (" +lista+")";
	 			//Caso especial para el filtrado de la columna de prioridad del grid
	 			//Para evitar ambiguedad de la columna PRIORITY_ID de la tabla PRIORITIES y SENT_REQUESTS
				else if(nombre.toUpperCase().contains("PRIORITY_ID"))
					valor = "SENT_REQUESTS."+nombre+ " IN (" +lista+")";
				else if (nombre.toUpperCase().contains("WARRANT_REQUEST_TYPE_ID") || nombre.toUpperCase().contains("WARRANT_STATE_ID"))
					valor = "WARRANTS."+nombre+ " IN (" +lista+")";
				else
					valor = nombre+ " IN (" +lista+")";
			}	
		}
		else if(getComparacion().equalsIgnoreCase(NOT_IN))
		{
			//Formateamos la lista para poder usarla en la query de Oracle. Se eliminan los caracteres innecesarios
			String lista = getValor().replace("[", "");
			lista = lista.replace("]", "");
			lista = lista.replace("\"", "'");
			if(nombre.toUpperCase().contains("FLOW_STATE_ID"))
				valor = "SENT_REQUESTS."+nombre+ " NOT IN (" +lista+")";
			else
				valor = nombre+ " NOT IN (" +lista+")";
		}

		else if(START.equalsIgnoreCase(getComparacion()))
			valor = upperFn+"(" + nombre+ ") like "+upperFn+"('"+getValor()+"%') ";
		
		else if(LIKE.equalsIgnoreCase(getComparacion()) && nombre.contains("_") && !getTipo().equals(LIST1N) && (null==tabla || tabla.isEmpty()) && nombre.toUpperCase().contains("USER_NAME"))
			valor = upperFn+"(" + "SENT_REQUESTS."+nombre+ ") like "+upperFn+"('%"+getValor()+"%') escape '\\' ";
		
		else if(LIKE.equalsIgnoreCase(getComparacion()) && nombre.contains("_") && !getTipo().equals(LIST1N))
			valor = upperFn+"(" + nombre+ ") like "+upperFn+"('%"+getValor()+"%') escape '\\' ";
		
		else if(LIKE.equalsIgnoreCase(getComparacion()) && !getTipo().equals(LIST1N))
			valor = upperFn+"(" + nombre+ ") like "+upperFn+"('%"+getValor()+"%') ";
		
		else if(getComparacion().equals("not like ini")){
			valor = upperFn+"(" + nombre+") not like "+upperFn+"('"+getValor()+"%') ";
		}
		else if(getComparacion().equals("like ini")){
			valor = upperFn+"(" +nombre+") like "+upperFn+"('"+getValor()+"%') ";
		}
		else if(getComparacion().equals("not like end")){
			valor = upperFn+"("+nombre+") not like "+upperFn+"('%"+getValor()+"') ";
		}
		else if(getComparacion().equals("like end")){
			valor = upperFn+"("+nombre+") like "+upperFn+"('%"+getValor()+"') ";
		}
		else if(getComparacion().equals("not like ini end")){
			valor = upperFn+"("+ nombre+") not like "+upperFn+"('%"+getValor()+"%') ";
		}
		else if(nombre.toUpperCase().contains("_DATE"))
		{
			//Las fechas que se reciben desde el grid vienen en milisegundos desde January 1, 1970 00:00:00.000 GMT (Gregorian)
			//Es necesario convertirlas al formato en el que se guardan en la base de datos para poder hacer la comparacion
			DateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
			Calendar calendar = Calendar.getInstance();
			calendar.setTimeInMillis(Long.valueOf(getValor()));
			//Para obtener todas las peticiones de un dia en concreto hay que usar el operador LIKE para comparar solo el día y no la hora de la peticion, que no se puede seleccionar desde el grid
			//Se hace el substring para quedarnos solo con yyyyMMdd
			if (getComparacion().equalsIgnoreCase(IGUAL))
				valor = upperFn+"(" + nombre+ ") LIKE "+upperFn+"('%"+formatter.format(calendar.getTime()).substring(0, 8)+"%') ";
			else
				valor = nombre+" "+getComparacion()+" '"+formatter.format(calendar.getTime())+"' ";
		}
		else if(getTipo().equals(LIST1N)){
			String values = getValor();
			/*Para el filtro de los arboles que es de tipo LIST1N, será necesario eliminar el escapado del caracter '_'
			 para poder filtrar correctamente nombres que contengan dicho caracter el nombre, como por ejemplo diligencias previas
			 o request_number de una petición.
			 En caso de ser necesaria la utilización del filtro o de los escapados en el listin, será necesario revisar la eliminación del escapado.*/
			values = values.replace("\\", "");
			String[] listaNombres = nombre.split("\\,");
			valor= "(";

			for (int i = 0; i < listaNombres.length; ++i){
	    		if (valor != "(")
		    		valor= valor + " or ";
	    		valor = valor + upperFn + "("+ listaNombres[i] +") like "+upperFn+"('%" + Utiles.escapeStringFilter(values) + "%') ";
		    }
		    valor= valor + ")";
		}
		else
			valor = nombre+" "+getComparacion()+" '"+getValor()+"' ";

		return valor;
	}



}

