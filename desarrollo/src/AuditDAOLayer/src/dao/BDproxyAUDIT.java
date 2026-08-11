package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Vector;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.tomcat.dbcp.dbcp2.DelegatingConnection;

import oracle.jdbc.OracleConnection;
import oracle.jdbc.OracleTypes;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;



/**
 * Con esta clase obtendremos las conexiones necesarias para interactuar
 * con la base de datos. Nos ofrecerá una serie de métodos para realizar
 * operaciones de lectura y escritura con dicha base de datos.
 */
public class BDproxyAUDIT {

	private static final String DB_CONNECTION_AUDIT = "db_connection_audit";
    // public static Vector conexiones = new Vector();
    public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
    public static DataSource dsAudit = null;
    public static HashMap hash = null;

    
    public static void inicializarDataSource() throws Exception{

    	try{
        	String [] dbConecctionAuditArray = Utiles.obtenerArrayProperty(DB_CONNECTION_AUDIT, "DwmsConfig");
			DataSource dsAUDITaux = null;
			int i;

			hash = new HashMap();
        	for (i=0; i < dbConecctionAuditArray.length ; i++){
        		InitialContext ctx = new InitialContext();
        		dsAUDITaux = (DataSource) ctx.lookup(dbConecctionAuditArray[i]);
        		if(Utiles.log.isDebugLevel()){
        			Utiles.log.debugLog("--------------------------");
        			Utiles.log.debugLog("Obtenidos datos de conexion:");
        			Connection con = dsAUDITaux.getConnection();
        			Utiles.log.debugLog("url->"+con.getMetaData().getURL());
        			con.close();
        			Utiles.log.debugLog("--------------------------");
        		}
        		hash.put(i, dsAUDITaux);
        	}

        }catch(NamingException e){
        	logError.errorLog(BDproxyAUDIT.class, e.getMessage(), e);
        	throw new SQLException(e.getMessage());
        }catch(Exception e){
        	logError.errorLog(BDproxyAUDIT.class, e.getMessage(), e);
        	throw new SQLException(e.getMessage());
        }
    }

    public Connection getConnection(int auditId) throws SQLException{
        Connection con=null;

        try{

        	if (hash==null)
            	inicializarDataSource();

        	dsAudit = (DataSource)hash.get(auditId);
            con=dsAudit.getConnection();
            //Debug Conexiones...
            /*Exception e = new Exception("Debug de Conexiones");
            String traza="";
	    	StringBuffer sb=new StringBuffer("");

    	    StackTraceElement[] elementos=e.getStackTrace();
    	    for(int i=0;i<elementos.length;i++)
    	    {
    	    	sb.append(elementos[i].toString());
    	    }
    	    traza+=" "+sb.toString();

    	    int tamano = conexiones.size();
    	    int borrar = 0;
    	    ConexionDebug conect;
    	    if(tamano > 200)
    	    	for(int j=0; j<tamano; j++){
    	    		conect = (ConexionDebug)conexiones.get(borrar);
    	    		if(conect.getCon().isClosed())
    	    			conexiones.remove(borrar);
    	    		else
    	    			borrar++;
    	    	}

            Calendario cal = new Calendario();
    	    ConexionDebug cd = new ConexionDebug(con, cal.getFechaFormato("dd/MM/yyyy HH:mm:ss"), traza);
    	    conexiones.add(cd);*/

        }catch(Exception e){
            con=null;
            logError.errorLog(this.getClass(),"BDProxyAUDIT::getConnection Error -> dsAudit:"+dsAudit.toString(),e);
            logError.errorLog(this.getClass(),"BDProxyAUDIT::getConnection Error ->"+ e.getMessage(), e);
            throw new SQLException("Error al obtener la conexion.");
        }
        return con;
    }

    public OracleConnection castToOracleConnection(Connection con) throws SQLException{
    	OracleConnection oracleConnection = null;

		try {
			DelegatingConnection del = new DelegatingConnection(con);
			Utiles.log.debugLog("creada DelegatingConnection");
			
			Connection conAux = del.getInnermostDelegate();
			Utiles.log.debugLog("obtenido getInnermostDelegate");
			
			oracleConnection = (OracleConnection) conAux;
			Utiles.log.debugLog("oracleConnection DelegatingConnection: "+ oracleConnection.toString());
			
		} catch (Throwable e) {
			throw new SQLException("Error al obtener la conexion Oracle:"+e.getMessage());
		}
    	
    	return oracleConnection;
    }
	//Método utilizado para hacer rollback y capturar la excepción en caso de producirse.
	public void rollback(Connection con){
		try {
			con.rollback();
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
		}
	}

	public void closeConnection(Connection con){
		try{
			if(con!=null && !con.isClosed())
				con.close();
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
		}
	}


	public void closeResultSet(ResultSet rs){
		try{
			if(rs!=null)
				rs.close();
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
		}
	}

	public void closeStatement(Statement st){
		try{
			if(st!=null)
				st.close();
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
		}
	}

    /**
     * Este método estatico ejecuta acciones modificables sobre una base de datos. Estas acciones modificables serán del
     * tipo delete e insert. Si en el parámetro Connection que define la conexion,
     * le pasamos como valor null, el propio método crea y cierra la conexion.
     * @return int Número de filas que ha logrado borrar,insertar o modificar en la base de datos.
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sql Cadena de caracteres que representará el comando SQL que se ejecutara contra la base de datos.
     * @exception Exception
     * @see Statement
     * @see Connection
     * @throws Exception
     */
    public int ejecutarQuery( Connection con, String sql, int auditId)  throws Exception{
        boolean cerrarConexion=false;
        int n=0;
        String columnPrimaryKey = null;

        try
        {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            try
            {
            	//Obtenemos el nombre de la columna que es PK de la tabla en la que se va a hacer el Insert
            	DatabaseMetaData meta = con.getMetaData();
            	ResultSet rs = meta.getPrimaryKeys(null, meta.getUserName(), sql.substring(sql.lastIndexOf("Insert into ") + 12, sql.indexOf(" (")));
     			while (rs.next()) {
     			     columnPrimaryKey = rs.getString("COLUMN_NAME");
     			    }
            	
            	sql = "BEGIN " + sql + " returning "+columnPrimaryKey+" into ?; END;";
	            log.infoLog("Consulta a Ejecutar -- "+sql);
	            
	             CallableStatement cs = con.prepareCall(sql);
	             cs.registerOutParameter(1, OracleTypes.NUMBER);
                try
                {
                 
                	cs.execute();
                
                	try
                	{	  						                    
			             int id = cs.getInt(1);
			             log.infoLog("ID OBTENIDO -- "+id);
			             return id;

                	}
                    finally
                    {
                    	closeResultSet(rs);
                    }
                }
                catch(SQLException e)
                {
                	n=-1;
                	logError.errorLog(this.getClass(), e.getMessage(), e);
                    throw e;
                }
                finally
                {
                	closeStatement(cs);
                }

            }
            catch(SQLException e)
            {
            	n=-1;
            	logError.errorLog(this.getClass(), e.getMessage(), e);
                throw e;
            }
            finally
            {
            	if (cerrarConexion) closeConnection(con);
            }

        }
        catch (Exception e)
        {
            n=-1;
            logError.errorLog(this.getClass(), e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Este método estatico ejecuta acciones modificables sobre una base de datos. Estas acciones modificables serán del
     * tipo delete e insert. Si en el parámetro Connection que define la conexion,
     * le pasamos como valor null, el propio método crea y cierra la conexion.
     * @return Id del registro insertado en BBDD.
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sql Cadena de caracteres que representará el comando SQL que se ejecutara contra la base de datos.
     * @exception Exception
     * @see Statement
     * @see Connection
     * @throws Exception
     */
    public String ejecutarQueryAudit( Connection con, String sql, int auditId)  throws Exception{
        boolean cerrarConexion=false;
        String strId = "";
        String columnPrimaryKey = null;

        try
        {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            try
            {
            	//Obtenemos el nombre de la columna que es PK de la tabla en la que se va a hacer el Insert
            	DatabaseMetaData meta = con.getMetaData();
            	ResultSet rs = meta.getPrimaryKeys(null, meta.getUserName(), sql.substring(sql.lastIndexOf("Insert into ") + 12, sql.indexOf(" (")));
     			while (rs.next()) {
     			     columnPrimaryKey = rs.getString("COLUMN_NAME");
     			    }
            	
            	sql = "BEGIN " + sql + " returning "+columnPrimaryKey+" into ?; END;";
	            log.infoLog("Consulta a Ejecutar -- "+sql);
	            
	            //Statement stm = con.createStatement();
	             CallableStatement cs = con.prepareCall(sql);
	             cs.registerOutParameter(1, OracleTypes.VARCHAR);
                try
                {
                 
                	cs.execute();
                
                	try
                	{	  						                    
			             int id = cs.getInt(1);
			             log.infoLog("ID OBTENIDO -- "+id);
			             return strId;

                	}
                    finally
                    {
                    	closeResultSet(rs);
                    }
                }
                catch(SQLException e)
                {
                	strId="";
                	logError.errorLog(this.getClass(), e.getMessage(), e);
                    throw e;
                }
                finally
                {
                	closeStatement(cs);
                }

            }
            catch(SQLException e)
            {
            	strId="";
            	logError.errorLog(this.getClass(), e.getMessage(), e);
                throw e;
            }
            finally
            {
            	if (cerrarConexion) closeConnection(con);
            }

        }
        catch (Exception e)
        {
        	strId="";
            logError.errorLog(this.getClass(), e.getMessage(), e);
            throw e;
        }
    }
    
    /**
     * Este método estatico ejecuta acciones modificables sobre una base de datos. Estas acciones modificables serán del
     * tipo update. Si en el parámetro Connection que define la conexion,
     * le pasamos como valor null, el propio método crea y cierra la conexion.
     * @return int Número de filas que ha logrado borrar,insertar o modificar en la base de datos.
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sql Cadena de caracteres que representará el comando SQL que se ejecutara contra la base de datos.
     * @exception Exception
     * @see Statement
     * @see Connection
     */
    public int ejecutarUpdate( Connection con, String sql, int auditId)  throws SQLException{
        Statement stm = null;
        ResultSet rs = null;
        boolean cerrarConexion=false;
        int n=0;
        try {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            log.infoLog("Update a Ejecutar -- "+sql);
            stm = con.createStatement();
            n=stm.executeUpdate(sql);
            //rs=stm.getGeneratedKeys();
            //Si era un comando insert, devolvemos la key generada...
            /*if(rs.next())
            	n = rs.getInt(1);*/ //Devolvemos la key generada en caso de que se haya generado.

            return n;

        }catch (SQLException e){
            n=-1;
            logError.errorLog(this.getClass(), e.getMessage(), e);
            throw e;
        }finally {
            closeResultSet(rs);
            closeStatement(stm);
            if (cerrarConexion) closeConnection(con);
        }

    }
    
    /**
     * Este método estatico ejecuta acciones modificables sobre una base de datos. Estas acciones modificables serán del
     * tipo delete. Si en el parámetro Connection que define la conexion,
     * le pasamos como valor null, el propio método crea y cierra la conexion.
     * @return int Número de filas que ha logrado borrar,insertar o modificar en la base de datos.
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sql Cadena de caracteres que representará el comando SQL que se ejecutara contra la base de datos.
     * @exception Exception
     * @see Statement
     * @see Connection
     * @throws Exception
     */
    public int ejecutarDeleteQuery( Connection con, String sql, int auditId)  throws Exception{
        boolean cerrarConexion=false;
        int n=0;
        try
        {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            try
            {
            	log.infoLog("Consulta a Ejecutar >>>> "+sql);
                Statement stm = con.createStatement();
                try
                {
                	ResultSet rs=stm.executeQuery(sql);
                	try
                	{
                        return n;
                	}
                    finally
                    {
                    	closeResultSet(rs);
                    }
                }
                catch(SQLException e)
                {
                	n=-1;
                	logError.errorLog(this.getClass(), e.getMessage(), e);
                    throw e;
                }
                finally
                {
                	closeStatement(stm);
                }

            }
            catch(SQLException e)
            {
            	n=-1;
            	logError.errorLog(this.getClass(), e.getMessage(), e);
                throw e;
            }
            finally
            {
            	if (cerrarConexion) closeConnection(con);
            }

        }
        catch (Exception e)
        {
            n=-1;
            logError.errorLog(this.getClass(), e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Este método estatico ejecuta acciones modificables sobre una base de datos. Estas acciones modificables serán del
     * tipo delete,insert y update. Si en el parámetro Connection que define la conexion,
     * le pasamos como valor null, el propio método crea y cierra la conexion.
     * Este método no cierra la conexión ya que está orientado a reutilizar la misma conexión en acciones posteriores
     * para crear transacciones.
     * @return int Número de filas que ha logrado borrar,insertar o modificar en la base de datos.
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sql Cadena de caracteres que representará el comando SQL que se ejecutara contra la base de datos.
     * @exception Exception
     * @see Statement
     * @see Connection
     */
    public ResultSet ejecutarSQLparaAutoIncrementables( Connection con, String sql, int auditId)  throws SQLException{
        Statement stm = null;
        ResultSet rs=null;
        boolean cerrarConexion=false;
        try {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            con.setAutoCommit(false);
            stm = con.createStatement();
            stm.executeUpdate(sql);
            rs=stm.getGeneratedKeys();

        }catch (SQLException e){
            closeResultSet(rs);
            closeStatement(stm);
            if (cerrarConexion) closeConnection(con);
            throw e;
        }

        return rs;
    }



    /**
     * Este método estatico ejecuta acciones modificables sobre una base de datos. Estas acciones modificables serán del
     * tipo delete,insert y update. Si en el parámetro Connection que define la conexion,
     * le pasamos como valor null, el propio método crea y cierra la conexion.
     * @return no devuelve nada
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sqla Enumeration con la lista de querys a ejecutar.
     * @exception Exception
     * @see Statement
     * @see Connection
     */
    public void ejecutarTransaccion( Connection con, Enumeration sqls, int auditId)  throws SQLException{
        Statement stm = null;
        boolean cerrarConexion=false;
        String query="";
        try {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            con.setAutoCommit(false);
            stm = con.createStatement();

            log.infoLog("********************** INICIO DE TRANSACCIÓN *************************");
            while(sqls.hasMoreElements()) {
                query=(String)sqls.nextElement();
                log.infoLog("Query: "+query);
                stm.executeUpdate(query);
            }
            log.infoLog("********************** FIN DE TRANSACCIÓN *************************");

            //Si todo ha ido bien hacemos commit;
            con.commit();

        }catch (SQLException e){
        	if(con != null) {
        		con.rollback();
        	}
            logError.errorLog(this.getClass(), e.getMessage(), e);
            throw e;
        }finally {
        	closeStatement(stm);
            if (cerrarConexion) closeConnection(con);
        }
    }

    public int selectInt( Connection con, String sql, int auditId)  throws SQLException {
    	try{
    		String aux = selectString(con, sql, auditId);
    		return Integer.parseInt(aux);
    	}catch (Exception e) {
    		return 0;
		}
    }

    public double selectDouble( Connection con, String sql, int auditId)  throws SQLException {
    	try{
    		String aux = selectString(con, sql, auditId);
    		return Double.parseDouble(aux);
    	}catch (Exception e) {
    		return 0;
		}
    }

    /**
     * Obtiene un String a partir de una query. Esta cadena corresponde al valor del primer campo de la query,
     * teniendo que ser este campo de tipo String
     * @see Connection
     * @see Statement
     * @see ResultSet
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sql Consulta SQL que vamos a realizar contra la base de datos
     * @return String que representa el primer campo que obtenemos de la query
     * @exception Exception Cuando no se pueda cerrar correctamente la conexión con la base de datos
     */
    public String selectString( Connection con, String sql, int auditId)  throws SQLException {
        Statement stm = null;
        ResultSet rs =null;
        boolean cerrarConexion=false;
        String resultado=null;
        try {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            //log.infoLog("selectString: "+sql);
            stm = con.createStatement();
            rs = stm.executeQuery(sql);
            if (rs.next())  resultado=rs.getString(1);
        }catch (SQLException e){
            logError.errorLog(this.getClass(), e.getMessage(), e);
            throw e;
        }finally {
            closeResultSet(rs);
            closeStatement(stm);
            if (cerrarConexion) closeConnection(con);
        }
        return resultado;
    }
    /**
     * Obtiene una enumeración a partir de una query. Esta enumeración está formada por los valores del primer campo de la query,
     * teniendo que ser estos campos de tipo String
     * @see Enumeration
     * @see Connection
     * @see Statement
     * @see ResultSet
     * @see Vector
     * @param con Conexión a la base de datos. Si este es null, el metodo creará y destruira la conexion.
     * @param sql Consulta SQL que vamos a realizar contra la base de datos
     * @return Enumeración que representa los primeros campos que obtenemos de la query
     * @exception Exception Cuando no se pueda cerrar correctamente la conexión con la base de datos
     */
    public Vector selectVectorString(Connection con,String sql, int auditId) throws SQLException {
        Statement stm = null;
        ResultSet rs = null;
        boolean cerrarConexion=false;
        Vector v = new Vector();
        try {
            if(con==null){
                con = getConnection(auditId);
                cerrarConexion=true;
            }
            stm = con.createStatement();
            rs = stm.executeQuery(sql);
            while (rs.next()) {
                v.addElement( rs.getString(1) );
            }
        }catch (SQLException e){
        	logError.errorLog(this.getClass(), e.getMessage(), e);
            throw e;
        }finally {
            closeResultSet(rs);
            closeStatement(stm);
            if (cerrarConexion) closeConnection(con);
        }
        return v;
    }

	//Método utilizado para obtener el ultimo id insertado en la tabla.
	public int getMaxID(String tabla, String campo, int auditId) throws SQLException{
		try {
			String res = selectString(null, "SELECT max("+campo+") from "+tabla, auditId);
			return Utiles.parseInt(res);
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new SQLException("Error al obtener el último ID de la tabla.");
		}
	}

	public static String getFecha(ResultSet r, String nombre){
		try{
			return Utiles.formateaFecha(r.getString(nombre));
		}catch (Exception e) {
			return new String();
		}
	}

	public static String getFechaHora(ResultSet r, String nombre){
		try{
			return Utiles.formateaFechaHora(r.getString(nombre));
		}catch (Exception e) {
			return new String();
		}
	}

	public static String getHoraItem(ResultSet r, String nombre){
		try{
			return Utiles.formateaHoraMiliSeg(r.getString(nombre),1);
		}catch (Exception e) {
			return new String();
		}
	}
}


