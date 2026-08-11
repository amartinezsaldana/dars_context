package utilities.DAOs;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;
import utilities.constants.DBConstants;
import utilities.dbUtil.BDproxy;
import utilities.filters.FilterObject;
import utilities.filters.GroupByObject;
import utilities.filters.GroupFilter;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import exceptions.RdhiDAOException;

/**
 * Esta es una clase abstracta que agrupa el comportamiento que han de tener los objetos persitentes en la aplicación.
 * Las acciones CRUD Generan Exception
 */
public abstract class AbstractDAO implements Serializable {

	private static final long serialVersionUID = 1L;
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();

	public String select;
	public String update;
	public String insert;
	public String delete;
	public BDproxy BDP;

	//public HashMap<String, Object> bindParamHash = new HashMap<String, Object>();
	protected HashMap<String, Object> bindParamHash = new HashMap<String, Object>();
	//
	/*Contador utilizado para renombrar los bindParam de los filtros de forma que no obtengamos parámetros repetidos
	 * Ex: Si recibimos la cadena ID_COLUMN, la transformaremos en ID_COLUMN_1 (ID_COLUMN_contador)*/	
	//private static int bindParamCounter = 1;
	//

	private NamedParameterJdbcTemplate namedJdbcTemplate =null;

	public void setDataSource(DataSource dataSource) {
		namedJdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
	}

	public BDproxy getBDP() {
		return BDP;
	}
	public void setBDP(BDproxy bdp) {
		BDP = bdp;
	}

	public void setDelete(String delete) {
		this.delete = delete;
	}
	public void setInsert(String insert) {
		this.insert = insert;
	}
	public void setSelect(String select) {
		this.select = select;
	}
	public void setUpdate(String update) {
		this.update = update;
	}

	public HashMap<String, Object> getHashMap(){
		return bindParamHash;
	}
	public void setHashMapValue(String key, Object obj) throws Exception{
		//Si no existe el valor en el hashmap
		if(!bindParamHash.containsKey(key)){
			bindParamHash.put(key, obj);
		}else{
			throw new Exception("Hay una clave duplicada en el DAO: "+this.getClass());
		}
	}

	@SuppressWarnings("static-access")
	public AbstractDAO(String dbConnection) {
		BDP = new BDproxy(dbConnection);
		/*Si no hemos inicializado el JdbcTemplate, lo inicializamos utilizando el datasource del BDproxy */
		//if(namedJdbcTemplate==null){
			this.initDataSource();
			namedJdbcTemplate = new NamedParameterJdbcTemplate((DataSource) BDP.hash.get(0));
		//}
	}

	/**
	 * Método que inicializa el datasource con los datos correspondientes.
	 */
	@SuppressWarnings("static-access")
	private void initDataSource(){
		try{
			BDP.inicializarDataSource();	
		}catch(Exception e){
			logError.errorLog(AbstractDAO.class, e.getMessage(), e);
		}
	}

	/**
	 * Este metodo abstracto definirá en las clases que hereden de esta, una politica de obtencion de la cadena de caracteres con la sentencia SQL que ha de lanzarse a la base de datos para modificar el objeto que estuviera ya persistente en dicha base de datos.
	 * @return Una cadena en formato sql que representa la actualización de la fila de la Base de Datos correspondiente a dicho objeto

	 */
	public abstract String getUpdate();

	/**
	 * Este metodo abstracto que devuelve un String con la sentencia SQL que ha de lanzarse a la BD para hacer el objeto persistente en la Base de datos.
	 * @return Una cadena en formato sql que representa la inserción de la fila de la Base de Datos correspondiente a dicho objeto

	 */
	public abstract String getInsert();

	/**
	 * Este metodo abstracto nos devuelve un String con la sentencia SQL que ha de lanzarse a la BD para recuperar los valores que tuviera el objeto.
	 * @return Una cadena en formato sql que representa la fila de la Base de Datos correspondiente a dicho objeto

	 */
	public abstract String getSelect();



	/**
	 * Este método abstracto nos devuelve un String con la sentencia SQL que ha de lanzarse a la base de datos para realizar el borrado de un objeto persistente.
	 * @return Una cadena en formato sql que representa el borrado de la fila de la Base de Datos correspondiente a dicho objeto

	 */
	public abstract String getDelete();

	public abstract String getTabla(); //Devuelve el nombre de la tabla del objeto que hereda del padre

	public abstract String getAlias(); //Devuelve el alias de la tabla del objeto que hereda del padre

	public abstract String getPkColumnName(); //Devuelve el nombre de la columna PK_ID de la tabla del objeto que hereda del padre

	public abstract Object toBean() throws RdhiDAOException; //Devuelve el objeto Bean a partir del objeto persistente

	public String getQuerySelectAllData(){
		String selectQ = "SELECT "+getAlias()+".* FROM "+getTabla()+" "+getAlias();
		return selectQ;
	}

	public String getQuerySelectNumReg(){
		String selectQ = "SELECT COUNT(*) FROM " +getTabla()+" "+getAlias();
		return selectQ;
	}

	public void beanToODB(Object origen) throws RdhiDAOException{
		try{
			BeanUtils.copyProperties(origen, this);
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error durante el proceso de carga de parametros.");
		}
	}

	/** Desarrollo de la nueva capa de abstractDAOs*/
	/*******************************************************************************************************/

	/*********************************
	 ******* GESTION DE QUERY ********
	 ********************************/
	/**
	 * 
	 * @param query
	 * @param listaFiltros
	 * @param ordenation
	 * @param pagination
	 * @return
	 * @throws RdhiDAOException
	 * @throws Exception
	 */
	public String getFilterQueryString(String query, ArrayList <FilterObject> listaFiltros, OrderFilter ordenation, PaginationFilter pagination, GroupFilter group) throws RdhiDAOException{

//		try{
		select = query;

		select = addWhereToStringQuery(select);

		select = addFilterToStringQuery(select, listaFiltros);

		select = addGroupToStringQuery(select, group);
		
		select = addOrderToStringQuery(select, ordenation);

		select = addPaginToStringQuery(select, pagination);
		
//		}catch(RdhiDAOException e){
//			throw new RdhiDAOException(e.getMessage(),e);
//		}

		return select;
	}

	/**
	 * Metodo para añadir la clausula where a una query que no lo tenga.
	 * @param concatQuery
	 * @return
	 * @throws Exception
	 */
	public String addWhereToStringQuery(String concatQuery)throws RdhiDAOException{
		try{
			if(!concatQuery.toLowerCase().contains("where")){
				concatQuery+=" where 1=1";
			}
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al añadir la clausula 'where' a la query: "+concatQuery +" en el método 'addWhereToStringQuery()'--");
			throw new RdhiDAOException(e.getMessage());
		}

		return concatQuery;
	}

	/**
	 * Metodo para añadir a una query la cadena correspondiente al filtrado.
	 * @param concatQuery
	 * @param listaFiltros
	 * @return
	 * @throws Exception
	 */
	public String addFilterToStringQuery(String concatQuery, ArrayList <FilterObject> listaFiltros)throws RdhiDAOException{
		try{
			if(listaFiltros!=null && !listaFiltros.isEmpty()){
				concatQuery+= getQueryStringFilter(listaFiltros);
			}
		}
		catch(Exception e){
			Utiles.log.debugLog(" -- Error al añadir los filtros a la query: "+concatQuery+" en el método addFilterToStringQuery() --");
			throw new RdhiDAOException(e.getMessage());
		}
		return concatQuery;
	}

	/**
	  * Metodo para añadir a una query la cadena correspondiente al group by.
	  * @param concatQuery
	  * @param ordenation
	  * @return
	  * @throws Exception
	  */
	 public String addGroupToStringQuery(String concatQuery, GroupFilter groupBy)throws RdhiDAOException{
	  if (groupBy != null){
	   ArrayList<GroupByObject> list = groupBy.getGroupByList();
	   concatQuery += " GROUP BY ";
	   
	   for (GroupByObject groupObj : list){
		   concatQuery += groupObj.getTableName()+"."+groupObj.getColumnName()+",";
	   }
	   //Eliminamos la ultima coma del groupBy
	   concatQuery = StringUtils.chop(concatQuery);
	  }

	  return concatQuery;
	 }
	
	/**
	 * Metodo para añadir a una query la cadena correspondiente a la ordenacion.
	 * @param concatQuery
	 * @param ordenation
	 * @return
	 * @throws Exception
	 */
	public String addOrderToStringQuery(String concatQuery, OrderFilter ordenation)throws RdhiDAOException{
		try{
			if(ordenation != null){
				if(ordenation.getPropertyColumn()!=null && !ordenation.getPropertyColumn().isEmpty() ){
					concatQuery+=" order by "+ordenation.getPropertyColumn()+" "+ordenation.getDirection();
				}
			}
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al añadir los filtros de ordenacion a la query: "+concatQuery+" en el método addOrderToStringQuery() --");
			throw new RdhiDAOException(e.getMessage());
		}

		return concatQuery;
	}

	/**
	 * Metodo para añadir a una query la cadena correspondiente a la paginacion.
	 * @param concatQuery
	 * @param pagination
	 * @return
	 * @throws Exception
	 */
	public String addPaginToStringQuery(String concatQuery, PaginationFilter pagination)throws RdhiDAOException{

		try{
			if(pagination !=null && pagination.getLimit() > 0)
			{
				/*Reemplazamos el select para añadir el paginado*/
				//concatQuery = "SELECT * FROM (SELECT ROWNUM AS NUM, "+this.getAlias()+".*  FROM ("+select+") "+this.getAlias()+" ) "+" WHERE NUM > "+pagination.getInit()+" AND NUM <="+ pagination.getLimit();
				concatQuery = "SELECT * FROM (SELECT ROWNUM AS R_NUM, "+this.getAlias()+".*  FROM ("+select+") "+this.getAlias()+" WHERE ROWNUM <="+ pagination.getLimit() +" ) "+" WHERE R_NUM > "+pagination.getInit(); 
			}
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al añadir los filtros de paginado a la query: "+concatQuery+" en el método addPaginToStringQuery() --");
			throw new RdhiDAOException(e.getMessage());
		}

		return concatQuery;
	}

	/**
	 * Metodo para generar el trozo de la query correspondiente a los filtrados, a partir del array de filtros que pasamos como parametros.
	 * @param listaFiltros
	 * @return
	 * @throws Exception
	 */
	public String getQueryStringFilter(ArrayList <FilterObject> listaFiltros) throws RdhiDAOException{

		String filterQuery = "";
		/*Contador utilizado para renombrar los bindParam de los filtros de forma que no obtengamos parámetros repetidos
		 * Ex: Si recibimos la cadena ID_COLUMN, la transformaremos en ID_COLUMN_1 (ID_COLUMN_contador)*/
		int bindParamCounter = 1;
		try{		
			for(FilterObject filter : listaFiltros){
				//Reformateamos la cadena del bindParam
				String param = filter.getBindParam();
				filter.setBindParam(param.concat(DBConstants.LOW_BAR+bindParamCounter));

				//parseamos los datos del filtro para obtener la query resultante
				filterQuery += " "+filter.getOperador()+" ";
				filterQuery += filter.parseToString();

				/*Tras hacer el parse del filtro a query, asignamos los bind params 
				en un hashmap para usarlo en la ejecucion de la query en funcion
				del tipo de filtro*/
				/*Formateamos el bind param para almacenarlo en el hashMap con el nombre de la propiedad como corresponde*/
				String propertyName = filter.getBindParam().replace(DBConstants.DOUBLE_DOTS, "");
				if(filter.getType().equalsIgnoreCase(FilterObject.LIST)){
					//bindParamHash.put(filter.getHashPropertyName(), filter.getList());
					bindParamHash.put(propertyName, filter.getList());
				}else{
					bindParamHash.put(propertyName, filter.getBindParamValue());					
				}
				//Incrementamos el contador que usamos para renombrar los bindparam
				bindParamCounter++;
			}
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al montar la cadena de filtros de la query. método getQueryStringFilter() --");
			throw new RdhiDAOException(e.getMessage());
		}

		return filterQuery;	
	}

	/**********************************
	 ******* METODOS GENERICOS ********
	 *********************************/
	/**
	 * Método para realizar select de una tabla (DAO) de BBDD y cargarla en el tipo de objeto bean pasado como parámetro
	 * @param bean
	 * @return
	 * @throws RdhiDAOException
	 */
	public Object SelectData(Object bean) throws RdhiDAOException {
		try{
			Object beanResult;
			beanResult = selectObjectFromDAO(this.getSelect(), bean);

			return beanResult;
		}catch (SQLException e){
			Utiles.log.debugLog("-- Error sql al obtener un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());
		}catch (Exception e){
			Utiles.log.debugLog("-- Error al obtener un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());
		}
	}

	/**
	 * Método para realizar insert en BBDD del objeto DAO y devolver el ID insertado
	 * @param bean
	 * @return
	 * @throws RdhiDAOException
	 */
	public int InsertData() throws RdhiDAOException {
		try{
			int insertedId = 0;
			insertedId = insertObjectDDBB(this.getInsert());

			if(insertedId==0){
				throw new RdhiDAOException("Error en Base de datos al insertar el registro. ");
			}
			return insertedId;
		}catch (SQLException e){
			Utiles.log.debugLog("-- Error sql al insertar un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());			
		}catch (Exception e){
			Utiles.log.debugLog("-- Error al insertar un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());
		}
	}

	/**
	 * Método para hacer update del objeto DAO en BBDD
	 * @throws RdhiDAOException
	 */
	public void updateData() throws RdhiDAOException {
		try{
			executeUpdateDDBB(this.getUpdate());

		}catch (SQLException e){
			Utiles.log.debugLog("-- Error sql al actualizar un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());
		}catch (Exception e){
			Utiles.log.debugLog("-- Error al actualizar un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());
		}
	}

	/**
	 * Método para hacer delete del objeto DAO en BBDD
	 * @throws RdhiDAOException
	 */
	public void deleteData() throws RdhiDAOException {
		try{
			executeDeleteDDBB(this.getDelete());

		}catch (SQLException e){
			Utiles.log.debugLog("-- Error sql al borrar un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());
		}catch (Exception e){
			Utiles.log.debugLog("-- Error al borrar un registro de BBDD--");
			throw new RdhiDAOException(e.getMessage());
		}
	}

	/**************************
	 ********* INSERT *********
	 **************************/

	/**
	 * Método para insertar un objeto en BBDD.
	 * @param sqlBindedQuery
	 * @return
	 * @throws Exception
	 */
	public int insertObjectDDBB(String sqlBindedQuery) throws Exception{
		int idResultado = 0;
		try{

			//Almacenador de id generado
			KeyHolder keyHolder = new GeneratedKeyHolder();
			//String var -> columnas que devolveremos tras la query al hacer el insert.
			//TODO revisar la implementacion del getPkColumnName para el insert en tablas con claves compuestas.
			String[] var = {this.getPkColumnName()};
			SqlParameterSource bindedParamValues = new BeanPropertySqlParameterSource(this);

			namedJdbcTemplate.update(sqlBindedQuery, bindedParamValues,  keyHolder ,var);

			idResultado = keyHolder.getKey().intValue();
			
			return idResultado;
			
		}catch(IncorrectResultSizeDataAccessException inRe){
			Utiles.log.debugLog("-- Error al insertar un registro de BBDD --");
			throw new Exception(inRe.getMessage());
		}catch(DataAccessException inRe){
			Utiles.log.debugLog("-- Error al insertar un registro de BBDD --");
			throw new Exception(inRe.getMessage());
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al insertar un registro de BBDD --");
			throw new Exception(e.getMessage());
		}
	}

	/**
	 *  Método para insertar un objeto en BBDD pasando los parametros de las bind variables contenidos en un hashmap
	 * @param sqlBindedQuery
	 * @param bean
	 * @param hashMap
	 * @return
	 * @throws Exception
	 */
	public int insertObjectDDBB(String sqlBindedQuery, Object bean, HashMap<String, Object> hashMap) throws Exception{
		int idResultado =0;
		try{

			//Almacenador de id generado
			KeyHolder keyHolder = new GeneratedKeyHolder();
			//String var -> columnas que devolveremos tras la query al hacer el insert.
			String[] var = {this.getPkColumnName()};
			SqlParameterSource bindedParamValues = new BeanPropertySqlParameterSource(this);

			namedJdbcTemplate.update(sqlBindedQuery, bindedParamValues,  keyHolder ,var);
			idResultado = keyHolder.getKey().intValue();
			return idResultado;
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al insertar un registro de BBDD --");
			throw new Exception(e.getMessage());
		}
	}


	/**************************
	 ********* SELECT *********
	 **************************/


	/**
	 * Método para devolver los objetos de BBDD cargados con la query pasada como parámetro.
	 * @param sqlBindedQuery
	 * @param bean - objeto Bean contra el que mapearemos los resultados obtenidos de BBDD.
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList<?> selectItemsFromDDBB(String sqlBindedQuery, Object bean) throws Exception{

		try{
			//Objeto que contiene los datos clave/valor del BEAN/DAO para setear con las bindVariables de la query.
			/**This es el objeto DAO que hereda del abstract*/
			SqlParameterSource beanParams = new BeanPropertySqlParameterSource(this);

			BeanPropertyRowMapper<?> rowMap = new BeanPropertyRowMapper(bean.getClass());
			List<?> result = namedJdbcTemplate.query(sqlBindedQuery, beanParams, rowMap);
			ArrayList<?> itemsList = (ArrayList<?>) result;
			
			return itemsList;
			
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al buscar registros de BBDD --");
			throw new Exception(e.getMessage());
		}
	}
	
	/**
	 * Método para recuperar los datos de una única columna de una tabla de la BBDD, esta funcion se utilizará para recuperar
	 * principalmente una lista de valores de una columna determinada de una tabla.
	 * @param sqlBindedQuery
	 * @param bean
	 * @return
	 * @throws Exception
	 */
	public ArrayList<?> selectItemsColumnFromDDBB(String sqlBindedQuery, Object column) throws Exception{

		try{
			//Objeto que contiene los datos clave/valor del BEAN/DAO para setear con las bindVariables de la query.
			/**This es el objeto DAO que hereda del abstract*/
			SqlParameterSource beanParams = new BeanPropertySqlParameterSource(this);

			List<?> result = namedJdbcTemplate.queryForList(sqlBindedQuery, beanParams, column.getClass());
			ArrayList<?> itemsList = (ArrayList<?>) result;
			
			return itemsList;
			
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al buscar registros de BBDD --");
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Método para devolver los objetos de BBDD cargados con la query pasada como parámetro y los datos contenidos en el hasmap.
	 * @param sqlBindedQuery
	 * @param bean
	 * @param hashMap
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public ArrayList<?> selectItemsFromDDBB(String sqlBindedQuery, Object bean, HashMap<String, Object> hashMap) throws Exception{

		try{
			
			BeanPropertyRowMapper<?> rowMap = new BeanPropertyRowMapper(bean.getClass());
			/*El Hashmap tendrá los valors que se corresponden con las bind variables definidas en la query*/
			List<?> result = namedJdbcTemplate.query(sqlBindedQuery, hashMap, rowMap);
			ArrayList<?> itemsList = (ArrayList<?>) result;
			
			return itemsList;
			
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al buscar registros de BBDD --" + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}	


	/**
	 * Método para devolver un objeto de BBDD recuperado con la query pasada como parámetro.
	 * @param sqlBindedQuery
	 * @param bean - objeto Bean contra el que mapearemos los resultados obtenidos de BBDD.
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public Object selectObjectFromDAO(String sqlBindedQuery, Object bean) throws Exception{

		try{
			Object itemFromDB = bean;
			//Objeto que almacenara los datos de cada atributo del BEAN/DAO para usar en la query como corresponda.
			//SqlParameterSource beanParams = new BeanPropertySqlParameterSource(bean);
			/**This es el objeto DAO que hereda del abstract*/
			SqlParameterSource beanParams = new BeanPropertySqlParameterSource(this);

			//Implementación de ROWMAPPER que mapea los datos de un registro recuperado de BBDD (row) contra la clase pasada como parámetro.
			BeanPropertyRowMapper<?> rowMap = new BeanPropertyRowMapper(bean.getClass());
			/*Para evitar errores en caso de no obtener registros en la consulta a BBDD (campos opcionales del formulario),
			 * devolveremos el primer registro de la lista obtenida al ejecutar 'namedJdbcTemplate.query' aunque nosotros 
			 * estemos esperando unicamente un registro, aunque puede no haberlo.*/
			List<?> objList = namedJdbcTemplate.query(sqlBindedQuery, beanParams, rowMap);

			//Si no se encuentra ningun registro devolvemos un bean vacio.
			if(objList.size()>0){
				itemFromDB = objList.get(0);
			}

			return itemFromDB;

		}catch(Exception e){
			Utiles.log.debugLog("-- Error al recuperar un registro concreto de BBDD --");
			throw new Exception(e.getMessage());
		}
	}	

	/* Se sustituye el método para utilizar el hashMap definido en el la clase AbstractDAO en lugar de un hashMap pasado como parámetro
	 * Será necesario tener en cuenta que hay que utilizar el método "setHashMapValue" dentro de la clase Abstract para añadir claves+valor
	 * de cada uno de los bindParams definidos a mano sobre una query*/
	/**
	 * Método para devolver los objetos de BBDD cargados con la query pasada como parámetro y los datos contenidos en el hasmap del DAO.
	 * @param sqlBindedQuery
	 * @param bean
	 * @param hashMap
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public Object selectObjectWithHash(String sqlBindedQuery, Object bean) throws RdhiDAOException{

		try{
			Object itemFromDB = bean;
			//Implementación de ROWMAPPER que mapea los datos de un registro recuperado de BBDD (row) contra la clase pasada como parámetro.
			BeanPropertyRowMapper<?> rowMap = new BeanPropertyRowMapper(bean.getClass());
			/*Para evitar errores en caso de no obtener registros en la consulta a BBDD (campos opcionales del formulario),
			 * devolveremos el primer registro de la lista obtenida al ejecutar 'namedJdbcTemplate.query' aunque nosotros 
			 * estemos esperando unicamente un registro, aunque puede no haberlo.*/
			List<?> objList = namedJdbcTemplate.query(sqlBindedQuery, this.bindParamHash, rowMap);
			
			//Si no se encuentra ningun registro devolvemos un bean vacio.
			if(objList.size()>0){
				itemFromDB = objList.get(0);
			}

			return itemFromDB;
		}
		catch(Exception e){
			Utiles.log.debugLog("-- Error al recuperar un registro concreto de BBDD usando el hash --");
			throw new RdhiDAOException(e.getMessage());
		}
	}

	/**
	 * Método para ejecutar una query select count(*) en BBDD y devolver el numero de registros.
	 * @param sqlBindedQuery
	 * @param hashMap
	 * @return
	 * @throws Exception
	 */
	public int executeSelectCount(String sqlBindedQuery, HashMap<String, Object> hashMap)throws Exception{

		try{
			int countResult = 0;
			countResult = (Integer) namedJdbcTemplate.queryForObject(sqlBindedQuery, hashMap, Integer.class);

			return countResult;
		}
		catch(Exception e){
			Utiles.log.debugLog("-- Error al ejecutar un select count en BBDD --");
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Método para ejecutar una query select count(*) en BBDD y devolver el numero de registros
	 * utilizando para ello el valor de las propiedades mapeadas en el DAO.
	 * @param sqlBindedQuery
	 * @param hashMap
	 * @return
	 * @throws Exception
	 */
	public int executeSelectCount(String sqlBindedQuery)throws Exception{

		try{
			int countResult = 0;
			SqlParameterSource beanParams = new BeanPropertySqlParameterSource(this);
			countResult = (Integer) namedJdbcTemplate.queryForObject(sqlBindedQuery, beanParams, Integer.class);

			return countResult;
		}
		catch(Exception e){
			Utiles.log.debugLog("-- Error al ejecutar un select count en BBDD --");
			throw new Exception(e.getMessage());
		}
	}
	
	/**************************
	 ********* UPDATE *********
	 **************************/

	/**
	 * Método para ejecutar una query de update en BBDD usando los valores mapeados en el DAO para las bind variables de la query
	 * @param sqlBindedQuery
	 * @throws Exception
	 */
	public void executeUpdateDDBB(String sqlBindedQuery) throws Exception{
		try{

			SqlParameterSource bindedParamValues = new BeanPropertySqlParameterSource(this);

			namedJdbcTemplate.update(sqlBindedQuery, bindedParamValues);

		}catch(Exception e){
			
			Utiles.log.debugLog("-- Error al ejecutar un update en BBDD --");
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Método para ejecutar una query de update en BBDD usando los valores del hashmap para las bind variables de la query
	 * @param sqlBindedQuery
	 * @param hashMap
	 * @throws Exception
	 */
	public void executeUpdateDDBB(String sqlBindedQuery, HashMap<String, Object> hashMap) throws RdhiDAOException, Exception{

		try{
			namedJdbcTemplate.update(sqlBindedQuery, hashMap);

		}catch(Exception e){
			Utiles.log.debugLog("-- Error al ejecutar un update en BBDD --");
			
			throw new Exception(e.getMessage());
		}
	}


	/**************************
	 ********* DELETE *********
	 **************************/

	/**
	 * Método para ejecutar una query de delete en BBDD usando los valores mapeados en el DAO para las bind variables de la query
	 * @param sqlBindedQuery
	 * @throws Exception
	 */
	public void executeDeleteDDBB(String sqlBindedQuery) throws RdhiDAOException, Exception{
		try{
			SqlParameterSource bindedParamValues = new BeanPropertySqlParameterSource(this);
			namedJdbcTemplate.update(sqlBindedQuery, bindedParamValues);

		}catch(Exception e){
			Utiles.log.debugLog("-- Error al ejecutar un delete en BBDD --");
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Método para ejecutar una query de delete en BBDD usando los valores del hashmap para las bind variables de la query
	 * @param sqlBindedQuery
	 * @param hashMap
	 * @throws Exception
	 */
	public void executeDeleteDDBB(String sqlBindedQuery, HashMap<String, Object> hashMap) throws RdhiDAOException, Exception{
		try{
			namedJdbcTemplate.update(sqlBindedQuery, hashMap);

		}catch(Exception e){
			Utiles.log.debugLog("-- Error al ejecutar un delete en BBDD --");
			throw new Exception(e.getMessage());
		}
	}

	/**
	 * Método para ejecutar un procedimiento almacenado de BBDD a partir de los datos del DAO
	 * @param procedureName
	 * @param bean (variable del tipo de dato que retorna el procedimiento almacenado)
	 * Más info -> http://docs.spring.io/spring-framework/docs/2.5.6/api/org/springframework/jdbc/core/simple/SimpleJdbcCall.html
	 * @return
	 * @throws RdhiDAOException
	 * @throws Exception
	 */
	@SuppressWarnings("static-access")
	public Object executeProcedure(String procedureName, Object bean)throws RdhiDAOException, Exception{

		try{
			DataSource ds = (DataSource) BDP.hash.get(0);
			SimpleJdbcCall simpleCall = new SimpleJdbcCall(ds).withProcedureName(procedureName);

			SqlParameterSource paramValues = new BeanPropertySqlParameterSource(this);
			Object data  = simpleCall.executeObject(bean.getClass(), paramValues);

			return data;
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al ejecutar el procedimiento:"+procedureName+" --");
			throw new Exception(e.getMessage());
		}
	}

	@SuppressWarnings("static-access")
	public Object executeProcedureFromPkg(String procedureName, String pkgName, Object bean)throws RdhiDAOException, Exception{

		try{
			DataSource ds = (DataSource) BDP.hash.get(0);
			//SimpleJdbcCall simpleCall = new SimpleJdbcCall(ds).withCatalogName(pkgName).withProcedureName(procedureName).withoutProcedureColumnMetaDataAccess();
			SimpleJdbcCall simpleCall = new SimpleJdbcCall(ds);
			simpleCall.withCatalogName(pkgName);
			simpleCall.withProcedureName(procedureName);
			//simpleCall.withoutProcedureColumnMetaDataAccess();
			
			SqlParameterSource paramValues = new BeanPropertySqlParameterSource(this);
			Object data  = simpleCall.executeObject(bean.getClass(), paramValues);

			return data;
		}catch(Exception e){
			Utiles.log.debugLog("-- Error al ejecutar el procedimiento:"+procedureName+" --");
			throw new Exception(e.getMessage());
		}
	}
	
	
	/**
	 * Método para ejecutar un procedimiento almacenado de BBDD a partir de los datos del hMap pasado como parámetro.
	 * @param procedureName
	 * @param bean (variable del tipo de dato que retorna el procedimiento almacenado)
	 * @return
	 * @throws RdhiDAOException
	 * @throws Exception
	 */
	@SuppressWarnings("static-access")
	public Object executeProcedure(String procedureName, Object bean,  HashMap<String, Object> hashMap)throws RdhiDAOException, Exception{

		try{
			DataSource ds = (DataSource) BDP.hash.get(0);
			SimpleJdbcCall simpleCall = new SimpleJdbcCall(ds).withProcedureName(procedureName);
			Object data  = simpleCall.executeObject(bean.getClass(), hashMap);

			return data;
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}
	}
	
	/**
	 * Metodo para ejecutar un procedimiento y recuperar todos los parametros de salida del mismo en un hashmap
	 * @param procedureName
	 * @param bean
	 * @return
	 * @throws RdhiDAOException
	 * @throws Exception
	 */
	@SuppressWarnings("static-access")
	public HashMap<String, Object> executeProcedureGetHmap(String procedureName, Object bean, HashMap<String, Object> hmap)throws RdhiDAOException, Exception{

		try{
			DataSource ds = (DataSource) BDP.hash.get(0);
			SimpleJdbcCall simpleCall = new SimpleJdbcCall(ds).withProcedureName(procedureName);
			HashMap<String, Object> hashMap  = (HashMap<String, Object>) simpleCall.execute(hmap);

			return hashMap;
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}
	}
}
