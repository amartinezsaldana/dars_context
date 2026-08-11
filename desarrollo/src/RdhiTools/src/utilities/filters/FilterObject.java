package utilities.filters;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

import utilities.Utiles;

/**
 * Clase utilizada para montar los filtros para las querys contra BBDD
 * @author DARS
 *
 */
public class FilterObject {

	private String propertyColumn;
	private String value;
	private Set<Object> list;
	private String type;
	private String comparation;
	private String bindParam;
	private String dbTable;
	private String alias;
	private String operador;
	//private String hashPropertyName;
	/*Valor que tomará la variable para el bindParamDefinido*/
	private String bindParamValue;

	public static final String STRING = "string";
	public static final String DATE = "date";
	public static final String DBDATE = "dbdate";
	public static final String NUMERIC = "numeric";
	public static final String BOOLEAN = "boolean";
	public static final String BOOLEAN_NUMBER = "booleanNumber";
	public static final String LIST = "list";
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

	public FilterObject(){}

	public FilterObject(String propertyColumn, String value, String type, String comparation, String bindParam, String dbTable, String alias, String operador, Set<Object> list) {
		this.propertyColumn = propertyColumn;
		this.value = value;
		this.type = type;
		this.comparation = comparation;
		this.bindParam = bindParam;
		this.dbTable = dbTable;
		this.alias = alias;
		this.operador = operador;
		this.list = list;
		/*Al setear un bind param automaticamente setearemos el nombre que tendra el par key,value en el 
		 * hashmap de datos a setear en la query con spring	*/
		//this.hashPropertyName = bindParam.replace(DBConstants.DOUBLE_DOTS, "");
	}

	public Set<Object> getList() {
		return list;
	}
	public void setList(Set<Object> list) {
		this.list = list;
	}
	//
	public String getPropertyColumn() {
		return propertyColumn;
	}

	public void setPropertyColumn(String propertyColumn) {
		this.propertyColumn = propertyColumn;
	}

	public String getValue() {
		if (comparation.equalsIgnoreCase(LIKE)){

			return Utiles.esNulo(formatLikeString(value));
		}
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getComparation() {
		comparation = Utiles.esNulo(comparation);
		comparation=comparation.replace("gt", MAYOR);
		comparation=comparation.replace("lt", MENOR);
		comparation=comparation.replace("get", MAYOR_IGUAL);
		comparation=comparation.replace("let", MENOR_IGUAL);
		comparation=comparation.replace("eq", IGUAL);

		return comparation;
	}

	public void setComparation(String comparation) {
		this.comparation = comparation;
	}

	public String getBindParam() {
		return bindParam;
	}

	public void setBindParam(String bindParam) {
		this.bindParam = bindParam;
		/*Al setear un bind param automaticamente setearemos el nombre que tendra el par key,value en el 
		 * hashmap de datos a setear en la query con spring	*/
		//this.setHashPropertyName(bindParam.replace(DBConstants.DOUBLE_DOTS, ""));
	}

	public String getDbTable() {
		return dbTable;
	}

	public void setDbTable(String dbTable) {
		this.dbTable = dbTable;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getOperador() {
		if(null==operador || operador.isEmpty()){
			operador = "AND";
		}
		return operador;
	}

	public void setOperador(String operador) {
		this.operador = operador;
	}

	/*public String getHashPropertyName() {
		return hashPropertyName;
	}

	public void setHashPropertyName(String hashPropertyName) {
		this.hashPropertyName = hashPropertyName;
	}*/

	public String getBindParamValue() {
		return bindParamValue;
	}

	public void setBindParamValue(String bindParamValue) {
		this.bindParamValue = bindParamValue;
	}

	private String formatLikeString(String str){
		//Formateamos la cadena sql para escapar las comillas
		String newStr = str.replace("'", "''");

		return newStr;
	}

	public String parseToString() throws Exception{
		String filterParsed = "";
		//Para aquellos casos en los que no tenemos el dbTable disponible por funcionalidades custom o similares.
		String propertyStr = this.getPropertyColumn();
		if(this.dbTable != null && !this.dbTable.isEmpty()){
			propertyStr = this.dbTable+"."+this.getPropertyColumn();
		}		
		/*Completar cuando se vayan observando todos aquellos casos que deben filtrarse*/
		if(this.getComparation().equalsIgnoreCase(IN) || this.getComparation().equalsIgnoreCase(NOT_IN)){
			//Formateamos los valores pasados como parametro para poder usar la lista en la clausula SQL
			list = this.formatListToSet();
			//filterParsed = this.dbTable+"."+this.getPropertyColumn()+" "+this.getComparation()+" ("+this.getBindParam()+") ";
			filterParsed = propertyStr+" "+this.getComparation()+" ("+this.getBindParam()+") ";
			
			/**En lugar de usar el bind param, si se observan problemas de rendimiento, o hubiese limitaciones en el numero de parametros
			 * como en el caso de los grupos de un usuario de la tabla CACHE_USER_GROUP */
			//filterParsed = this.dbTable+"."+this.getPropertyColumn()+" "+this.getComparation()+" ("+this.getValue()+") ";
		}
		else if(this.getComparation().equalsIgnoreCase(LIKE)){
			//filterParsed = "UPPER ("+ this.dbTable+"."+this.getPropertyColumn()+ ") like UPPER ("+this.getBindParam()+") ";
			filterParsed = "UPPER ("+ propertyStr+ ") like UPPER ("+this.getBindParam()+") ";
			/*Con los bind parameter de spring, es necesario incluir los procentajes para la comparacion LIKE en el valor a comparar.
			 * En lugar de en la cadena de la query*/
			this.setBindParamValue("%"+this.getValue().trim()+"%");
		}
		//Si el tipo del filtro es fecha, se tratará el filtro de una forma específica
		else if(type.equalsIgnoreCase(DATE)){
			String formatDateToSql = formatDateToDwmsString();
			if(this.getComparation().equalsIgnoreCase(IGUAL)){
				//filterParsed = "UPPER (" + this.dbTable+"."+this.getPropertyColumn()+ ") LIKE UPPER ("+this.getBindParam()+") ";
				filterParsed = "UPPER (" + propertyStr+ ") LIKE UPPER ("+this.getBindParam()+") ";
				//Nos quedamos con el dia sin la hora.
				this.setBindParamValue("%"+formatDateToSql.substring(0, 8)+"%");

			}else{
				//filterParsed = this.dbTable+"."+this.getPropertyColumn()+" "+this.getComparation()+" "+this.getBindParam()+" ";
				filterParsed = propertyStr+" "+this.getComparation()+" "+this.getBindParam()+" ";
				this.setBindParamValue(formatDateToSql);
			}
		} else if (type.equalsIgnoreCase(DBDATE)) {

			filterParsed = propertyStr + " " + this.getComparation() + " to_timestamp( " + this.getBindParam()
					+ ", 'DD/MM/YYYY HH24:MI:SS, FF9') ";
			this.setBindParamValue(this.getValue());
			
		}else if(type.equalsIgnoreCase(BOOLEAN)){
			
			if (Boolean.parseBoolean(value)==true){
				//filterParsed = this.dbTable+"."+this.getPropertyColumn()+ " IS NOT NULL ";
				filterParsed = propertyStr+ " IS NOT NULL ";
			}else if(Boolean.parseBoolean(value)==false){
				//filterParsed = this.dbTable+"."+this.getPropertyColumn()+" IS NULL ";
				filterParsed = propertyStr+" IS NULL ";
			}
			
		}
		/*Es el mismo caso que BOOLEAN pero para 0 (false) y cualquier otro valor (true)*/
		else if(type.equalsIgnoreCase(BOOLEAN_NUMBER)){
			if(Boolean.parseBoolean(value)==true) {
				filterParsed = propertyStr + " > 0";
			}
			else if(Boolean.parseBoolean(value)==false) {
				filterParsed = propertyStr+" = 0";
			}
		}
		else if(this.getComparation().equalsIgnoreCase(IGUAL)){
			//filterParsed = this.dbTable+"."+this.getPropertyColumn()+" "+this.getComparation()+" "+this.getBindParam()+" ";
			filterParsed = propertyStr+" "+this.getComparation()+" "+this.getBindParam()+" ";
			this.setBindParamValue(this.getValue());
			
		}else{
			//filterParsed = this.dbTable+"."+this.getPropertyColumn()+" "+this.getComparation()+" "+this.getBindParam()+" ";
			filterParsed = propertyStr+" "+this.getComparation()+" "+this.getBindParam()+" ";
			this.setBindParamValue(this.getValue());
		}

		return filterParsed;
	}

	/**
	 * Metodo para formatear una lista de valores y adaptarlo al formato necesario para su uso con spring y
	 * los nameParameterStatement (bindParams)
	 * @param values
	 * @return
	 */
	private Set<Object> formatListToSet()throws Exception{

		Set<Object> valuesList = new HashSet<Object>();
		String lista = ((String) this.getValue()).replace("[", "");
		lista = lista.replace("]", "");
		lista = lista.replace("\"", "'");

		String[] list = lista.split(",");

		for (String string : list) {
			valuesList.add(Integer.parseInt(string));
		}
		return valuesList;	
	}
	
	/**
	 * Metodo para formatear la cadena de fecha recibida para la comparacion con los datos de la BBDD.
	 * @return
	 */
	private String formatDateToDwmsString() throws Exception{
		String formatDate= null;
		DateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeInMillis(Long.valueOf(this.getValue()));
		
		formatDate = formatter.format(calendar.getTime());
		return formatDate;
	}
	
	/**
	 * Metodo que devuelve una copia del FilterObject pasado por parametro
	 * 
	 * @param filter
	 * @return
	 */
	public FilterObject copyFilter(FilterObject filter) {
		FilterObject newFilter = new FilterObject();
		
		newFilter.setPropertyColumn(filter.getPropertyColumn());
		newFilter.setValue(filter.getValue());
		newFilter.setList(filter.getList());
		newFilter.setType(filter.getType());
		newFilter.setComparation(filter.getComparation());
		newFilter.setBindParam(filter.getBindParam());
		newFilter.setDbTable(filter.getDbTable());
		newFilter.setAlias(filter.getAlias());
		newFilter.setOperador(filter.getOperador());
		newFilter.setBindParamValue(filter.getBindParamValue());
		
		return newFilter;
	}
	
}
