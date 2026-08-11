package dao;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Enumeration;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.BeanUtilsBean;

import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;
import utilities.constants.InputFieldsConstants;
import exceptions.RdhiDAOException;

/**
 * Esta es una clase abstracta que agrupa el comportamiento que han de tener los objetos persitentes en la aplicación.
 * Las acciones CRUD Generan Exception, el resto de métodos generar MiExcepción, asi podemos diferencias entre estas
 * acciones y el resto...
 */
public abstract class AbstractAuditDAO implements Serializable {

	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();

	public String select;
	public String update;
	public String insert;
	public String delete;
	public BDproxyAUDIT BDP;


    public BDproxyAUDIT getBDP() {
		return BDP;
	}
	public void setBDP(BDproxyAUDIT bdp) {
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
	/**
     * Constructor de la clase

     */

	public String escapeString(String param){
		return param.replace("\'", "\'\'");
	}

    public AbstractAuditDAO() {
    	BDP = new BDproxyAUDIT();
    }

	public int getIntValueDB(ResultSet r, String nombre){
		try{
			return r.getInt(nombre);
		}catch(Exception e){return 0;}
	}

	public String getStringValueDB(ResultSet r, String nombre){
		try{
			return r.getString(nombre);
		}catch(Exception e){return new String();}
	}

	public double getDoubleValueDB(ResultSet r, String nombre){
		try{
			return r.getDouble(nombre);
		}catch(Exception e){return 0;}
	}


    /**
     * Este metodo abstracto definirá en las clases que hereden de esta, una politica de carga en el objeto concreto de los datos obtenidos en la ejecución del metodo select
     * @return boolean Informa sobre si se ha realizado la carga correctamente
     * @param ResultSet Resultado de la consulta a la base de datos
     * @see ResultSet

     */
    public abstract void load(ResultSet r) throws RdhiDAOException;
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

    public abstract Object toBean() throws RdhiDAOException; //Devuelve el objeto Bean a partir del objeto persistente



    /**
     * Con este método conseguimos el seleccionado de registros de objetos persistentes en la base de datos.
     * @param Connection con Esta será la conexión con la cual haremos las consultas de selección en la base de datos
     * La cadena SQL que representa la actualizacion será obtenida mediante el método getSelect
     * Si con es null, el método gestionará la conexion autonomamente.
     * @return Devolverá true si se actualizó el registro y false en caso contrario
     * @exception Exception, no devuelve RdhiDAOException, pq esta función será llamada por métodos intermedios
     * que la encapsulan y son los que procesan la excepción lanzada, por ejemplo el método getByPk
     * @see Connection
     * @see ResultSet
     * @see Statement
     */
    public void select(Connection con, int auditId) throws Exception
    {
        boolean _cerrarConexion=false;
    	try
    	{
            if(con==null){
                con = getBDP().getConnection(auditId);
                _cerrarConexion=true;
            }
            try
            {
            	Statement _stm = con.createStatement();
            	try
            	{
            		ResultSet _rs = _stm.executeQuery(this.getSelect());
            		try
            		{
            			if (_rs.next())
         	               this.load(_rs);
         	            else
         	            	throw new Exception("No existe ningún resultado en Base de Datos para la consulta realizada.");
            		}
            		catch (SQLException e)
            		{
            			logError.errorLog(this.getClass(), e.getMessage(), e);
        	            throw new Exception(e.getMessage());
        	        }
            		finally
            		{
        	        	getBDP().closeResultSet(_rs);
        	        }
            	}
            	catch (SQLException e){
            		logError.errorLog(this.getClass(), e.getMessage(), e);
    	            throw new Exception(e.getMessage());
    	        }finally {
    	        	getBDP().closeStatement(_stm);
    	        }

            }
        	catch (SQLException e)
        	{
	            logError.errorLog(this.getClass(), e.getMessage(), e);
	            throw new Exception(e.getMessage());
	        }
        	finally
        	{
	        	if(_cerrarConexion)getBDP().closeConnection(con);
	        }
        }
    	catch (Exception e)
    	{
    		logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new Exception(e.getMessage());
        }
    }
    
    /**
     * Con este método conseguimos la inserción de registros de objetos persistentes en la base de datos.
     * La cadena SQL que representa la actualizacion será obtenida mediante el método getInsert
     * Si con es null, el método gestionará la conexion autonomamente.
     * @return Devolvera el Id del registro insertado en BBDD
     * @param Connection con Esta será la conexión con la cual haremos las inserciones en la base de datos
     * @exception Exception
     * @see Connection

     */
    public String insertAudit(Connection con, int rdhiId) throws RdhiDAOException {
    	try{
	        String result="";
	        result=getBDP().ejecutarQueryAudit(con,this.getInsert(), rdhiId);
	        if (result.isEmpty()){
	        	throw new Exception("Error durante el proceso de insercción en Base de datos.");
	        }
	        return result;
        }catch (SQLException e){
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            String msg = "Error en Base de datos. ";
            throw new RdhiDAOException(msg, e);
        }catch (Exception e){
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException("Error en Base de datos. ");
		}

    }

//	Paso previo asignar valores a las claves primarias del objeto
	public void getByPk(int auditId) throws RdhiDAOException{
		try{
			//La funcion select del padre se encarga de llamar al metodo load
			select(null, auditId);
		}
		catch(Exception e){
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}

    private void getRegistro(Connection _con, String query, int auditId) throws RdhiDAOException{
    	boolean cerrarConexion = false;

    	try
    	{
	    	if(_con == null){
	    		_con = getBDP().getConnection(auditId);
	    		cerrarConexion = true;
	    	}

    		Statement _stmt = _con.createStatement();
        	try
        	{
        		ResultSet _rs = _stmt.executeQuery(query);
        		try
        		{
        			if (_rs.next()) {
                        this.load(_rs);
                    }
        		}
        		catch(SQLException e)
            	{
        			logError.errorLog(this.getClass(), e.getMessage(), e);
                    throw new RdhiDAOException("Error en Base de datos. ");
            	}
            	finally {
                	getBDP().closeResultSet(_rs);
                }
        	}
        	catch(SQLException e)
        	{
        		logError.errorLog(this.getClass(), e.getMessage(), e);
                throw new RdhiDAOException("Error en Base de datos. ");
        	}
        	finally {
        		getBDP().closeStatement(_stmt);
            }
        }
    	catch (SQLException e){
    		logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException("Error en Base de datos. ");

        }catch (Exception e){
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException("Error en Base de datos. ");
        }finally {
        	if(cerrarConexion)getBDP().closeConnection(_con);
        }
    }

    public void getBean(Connection con, String query, int auditId) throws RdhiDAOException{
    	try{
    		getRegistro(con, query, auditId);
    	}catch (Exception e) {
    		throw new RdhiDAOException("Error al obtener el objeto de Base de datos");
		}
    }
    
    public Vector getBeans(int auditId)  throws RdhiDAOException{
    	return getBeans(auditId, -1, -1, null, null, null);
    }
    
    public Object getBeanObject(int auditId)  throws RdhiDAOException{
    	return getBeanObject(auditId, -1, -1, null, null, null);
    }
    
	public Vector getBeans(int auditId, Vector filtros) throws RdhiDAOException{
		return getBeans(auditId, -1, -1, filtros, null, null);
	}
	
	public Object getBeanObject(int auditId, Vector filtros)  throws RdhiDAOException{
    	return getBeanObject(auditId, -1, -1, filtros, null, null);
    }
	
	public Vector getBeans(int auditId, String orderby, String dir) throws RdhiDAOException{
		return getBeans(auditId, -1, -1, null, orderby, dir);
	}
	
	public Object getBeanObject(int auditId, String orderby, String dir) throws RdhiDAOException{
    	return getBeanObject(auditId, -1, -1, null, orderby, dir);
    }
	
	public Vector getBeans(int auditId, Vector filtros, String orderby, String dir) throws RdhiDAOException{
		return getBeans(auditId, -1, -1, filtros, orderby, dir);
	}
	
	public Object getBeanObject(int auditId, Vector filtros, String orderby, String dir) throws RdhiDAOException{
    	return getBeanObject(auditId, -1, -1, filtros, orderby, dir);
    }
	
	public Vector getBeans(int auditId, int inicio, int numRegistros) throws RdhiDAOException{
		return getBeans(auditId, inicio, numRegistros, null, null, null);
	}
	
	public Object getBeanObject(int auditId, int inicio, int numRegistros) throws RdhiDAOException{
    	return getBeanObject(auditId, inicio, numRegistros, null, null, null);
    }
	
	public Vector getBeans(int auditId, int inicio, int numRegistros, Vector filtros) throws RdhiDAOException{
		return getBeans(auditId, inicio, numRegistros, filtros, null, null);
	}

	public Object getBeanObject(int auditId, int inicio, int numRegistros, Vector filtros) throws RdhiDAOException{
    	return getBeanObject(auditId, inicio, numRegistros, filtros, null, null);
    }
	
	public String getQueryGetBeans(){
		if(select == null || select.isEmpty())
		{
			select = "SELECT "+getAlias()+".* FROM "+getTabla()+" "+getAlias();
		}
		
		return select;
	}

	public String getQueryGetNumReg(){
		if(null == select || select.isEmpty())
		{
			select = "SELECT COUNT(*) FROM " +getTabla()+" "+getAlias();
		}
		return select;
	}

	public Vector getBeans(int auditId, int inicio, int numRegistros, Vector filtros, String orderby, String dir) throws RdhiDAOException{

		String sql = getQueryGetBeans();
		int fin = inicio+numRegistros;

		if(!getQueryGetBeans().toLowerCase().contains("where"))
			sql+=" where 1=1";

		if(filtros!=null && !filtros.isEmpty())
			sql+= getFiltro(filtros);


		if(orderby!=null )
			sql+=" order by "+orderby+" "+dir;
		if(inicio >= 0 && numRegistros > 0)
		{
			sql = sql.replaceFirst("SELECT ", "SELECT ROWNUM as NUM, ");
			sql = "SELECT * FROM ("+sql+") WHERE NUM BETWEEN "+inicio+" AND "+ fin;
		}

		log.infoLog("getQueryGetBeans(): "+sql);
		return getVectorBeans(sql, auditId);
	}
	
	public Object getBeanObject(int auditId, int inicio, int numRegistros, Vector filtros, String orderby, String dir) throws RdhiDAOException{

		String sql = getQueryGetBeans();
		int fin = inicio+numRegistros;

		if(!getQueryGetBeans().toLowerCase().contains("where"))
			sql+=" where 1=1";

		if(filtros!=null && !filtros.isEmpty())
			sql+= getFiltro(filtros);


		if(orderby!=null )
			sql+=" order by "+orderby+" "+dir;
		if(inicio >= 0 && numRegistros > 0)
		{
			sql = sql.replaceFirst("SELECT ", "SELECT ROWNUM as NUM, ");
			sql = "SELECT * FROM ("+sql+") WHERE NUM BETWEEN "+inicio+" AND "+ fin;
		}

		log.infoLog("getQueryGetBeans(): "+sql);
		return getBeanObject(sql, auditId);
	}

	//Metodo similar al anterior, pero en este caso en lugar de pasarle los filtros como vector lo pasamos como cadena sql
	public Vector getBeansFiltroQuery(int auditId, int inicio, int numRegistros, String filtro, String orderby, String dir ) throws RdhiDAOException{
		String sql = getQueryGetBeans();
		if(filtro!=null)
			sql+= filtro;

		if(orderby!=null )
			sql+=" order by "+orderby+" "+dir;

		if(inicio >= 0 && numRegistros > 0)
		{
			if (!getAlias().equals("interceptions_journal"))
				sql = sql.replaceFirst("select", "SELECT ROWNUM as NUM,");

			sql = "SELECT * FROM ("+sql+") WHERE NUM BETWEEN "+inicio+" AND "+numRegistros;
		}

		return getVectorBeans(sql, auditId);
	}


	   /**
     * Este método devuelve una enumeración de objetos persistentes a partir de una query y de un
     * objeto persistente pasados como parámetros. Esta enumeración será recorrida para sacar los objetos.
     * @return Enumeration Enumeración de objetos persistentes
     * @param query Representa una consulta a una base de datos que corresponde con el tipo de Objeto Persistente
     * @exception Exception
     * @see Enumeration del Objetos del tipo pasado en el parametro obj.
     * @see AbstractAuditDAO
     * @see Vector
     * @see Connection
     * @see Statement
     * @see ResultSet
     */
    public Enumeration getEnumerationBeans(String query, int auditId) throws Exception{
        return getVectorBeans(query, auditId).elements();
    }


    /**
     * Este método devuelve un vector de objetos persistentes a partir de una query y de un
     * objeto persistente pasados como parámetros. Esta enumeración será recorrida en los JSP.
     * @return Vector Vector de objetos persistentes
     * @param String Representa una consulta a una base de datos que corresponde con el tipo de objeto persistente del parameto obj
     * @param BDobject Es el tipo de objeto sobre el que haremos el vector
     * @exception Exception
     * @see Enumeration
     * @see AbstractAuditDAO
     * @see Vector
     * @see Connection
     * @see Statement
     * @see ResultSet
     */
    public Vector getVectorBeans(String query, int auditId) throws RdhiDAOException{
        Vector beans = new Vector();
        try
        {
        	Connection con = getBDP().getConnection(auditId);
        	try
        	{
        		Statement stmt = con.createStatement();
        		try
        		{
        			ResultSet rs = stmt.executeQuery(query);
        			try
        			{
        				while (rs.next()) {
                            AbstractAuditDAO op = (AbstractAuditDAO)this.getClass().newInstance();
                            op.load(rs);
                            beans.addElement(op.toBean());
                        }
        			}
        			catch(SQLException e)
            		{
        				logError.errorLog(this.getClass(), e.getMessage(), e);
                    	throw new RdhiDAOException("Error en Base de datos.");
            		}
            		finally
            		{
            			getBDP().closeResultSet(rs);
            		}
        		}
        		catch(SQLException e)
        		{
        			logError.errorLog(this.getClass(), e.getMessage(), e);
                	throw new RdhiDAOException("Error en Base de datos.");
        		}
        		finally
        		{
        			getBDP().closeStatement(stmt);
        		}
        	}
        	catch(SQLException e)
        	{
        		logError.errorLog(this.getClass(), e.getMessage(), e);
            	throw new RdhiDAOException("Error en Base de datos.");
        	}
    		finally
    		{
    			getBDP().closeConnection(con);
    		}

        }
        catch (Exception e)
        {
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException("Error durante el proceso.");
        }
        return beans;
    }
    
    @SuppressWarnings("finally")
	public Object getBeanObject(String query, int rdhi) throws RdhiDAOException{
        Connection con=null;
        Statement stmt=null;
        Object bean = null;
        ResultSet rs = null;
        try{
            con = getBDP().getConnection(rdhi);
            stmt = con.createStatement();
            if (query.toLowerCase().startsWith("update") || query.toLowerCase().startsWith("delete"))
            	stmt.executeUpdate(query);
            else
            {
            	rs = stmt.executeQuery(query);
            	while (rs.next()) {
            		AbstractAuditDAO op = (AbstractAuditDAO)this.getClass().newInstance();
            		op.load(rs);
            		bean = op.toBean();
            	}
            }
        }catch (SQLException e){
        	logError.errorLog(this.getClass(), e.getMessage(), e);
        	throw new RdhiDAOException("Error en Base de datos.");
        }catch (Exception e){
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException("Error durante el proceso.");
        }finally {
        	getBDP().closeResultSet(rs);
        	getBDP().closeStatement(stmt);
        	getBDP().closeConnection(con);
        	
        	return bean;
        }
    }


    /**
     * Metodo utilizado para saber el numero de registros de la tabla indicada como parametro
     * @param table
     * @return
     */
    public int getNumRegistros(int auditId){
    	return getNumRegistros(auditId, null);
    }

    public int getNumRegistros(int auditId, Vector filtros){
        String numero=null;
        try {
            String sql=getQueryGetNumReg();
            if(!getQueryGetBeans().toLowerCase().contains("where")){
    			sql+=" where 1=1 ";
            }
            if(filtros!=null && !filtros.isEmpty()){
            	sql+=getFiltro(filtros);
            }
            log.infoLog("getNumRegistros(): "+sql);
            numero=getBDP().selectString(null, sql, auditId);
        } catch (Exception e) {
        	logError.errorLog(this.getClass(), e.getMessage(), e);
        }
        return Utiles.parseInt(numero, 0);
    }

    public int getNumRegistrosFiltroQuery(String filtro, int auditId){
        String numero=null;
        try {
            String sql = "Select count(*) as num from "+getTabla();
            if(filtro!=null ){
            	sql+=filtro;
            }
            log.infoLog("getNumRegistros(): "+sql);
            numero=getBDP().selectString(null, sql, auditId);
        } catch (Exception e) {
        	logError.errorLog(this.getClass(), e.getMessage(), e);
        }
        return Utiles.parseInt(numero, 0);
    }


 	public void beanToODB(Object origen) throws RdhiDAOException{
 		try{
 			BeanUtils.copyProperties(this, origen);
 		}catch (Exception e) {
 			logError.errorLog(this.getClass(), e.getMessage(), e);
 			throw new RdhiDAOException("Error durante el proceso de carga de parametros.");
		}
 	}
 	
 	public void beanToODBDates(Object origen) throws RdhiDAOException{
 		try{
 			BeanUtilsBean.getInstance().getConvertUtils().register(false, false, 0);
 			BeanUtils.copyProperties(this, origen);
 		}catch (Exception e) {
 			logError.errorLog(this.getClass(), e.getMessage(), e);
 			throw new RdhiDAOException("Error durante el proceso de carga de parametros.");
		}
 	}

 	/**
 	 * Método utilizado para generar el filtro de la consulta dado el Vector con todos los filtros..
 	 * @return
 	 */

 	public String getFiltro(Vector filtros){

 		String ret=new String();
 		for(int i=0; i<filtros.size(); i++){
 			FiltroRDHI filtro = (FiltroRDHI)filtros.get(i);
 			String filterName = filtro.getNombre();
 			//Caso especial para filtrar desde el grid por input Field
 			//No se aNaden los filtros, se aNaden en otro parte de la query
 			if (!(InputFieldsConstants.RDHI_ALIAS_FIELD_GENERIC.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_NAME.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH.equals(filterName) || InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS.equals(filterName)))
 			{
 				ret+=" and ";
 				ret+=filtro.convertToString("oracle");
 			}
 		}

 		return ret;


 	}
 		

	/**
	 * Método para ejecutar la query pasada como parámetro
	 * @param auditIdId
	 * @param query
	 * @throws SQLException
	 * @throws RdhiDAOException
	 */
	public void executeParamQuery(int auditId, String query)  throws SQLException, RdhiDAOException{

		Statement stm = null;
		boolean cerrarConexion=false;
		Connection con = null;

		try {
			if(con==null){
				con = getBDP().getConnection(auditId);
				cerrarConexion=true;
			}

			stm = con.createStatement();

			log.infoLog("Ejecutamos la query: "+query);
			stm.execute(query);

		}catch (SQLException e){
        	if(con != null) {
        		con.rollback();
        	}
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}catch (Exception e){
        	if(con != null) {
        		con.rollback();
        	}
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}finally {
			getBDP().closeStatement(stm);
			if (cerrarConexion){
				getBDP().closeConnection(con);
			}
		}
	}	
}
