package utilities.dbUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.tomcat.dbcp.dbcp2.DelegatingConnection;

import oracle.jdbc.OracleConnection;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;



/**
 * Con esta clase obtendremos las conexiones necesarias para interactuar
 * con la base de datos. Nos ofrecerá una serie de métodos para realizar
 * operaciones de lectura y escritura con dicha base de datos.
 */
public class BDproxy {

	private static String DB_CONNECTION = "";
    public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
    public static DataSource dataSource = null;
    public static HashMap hash = null;

    /**/
    public BDproxy(String dbConnection){
    	DB_CONNECTION = dbConnection;
    }
    
    public static void inicializarDataSource() throws Exception{

    	try{
        	String [] dbConecctionArray = Utiles.obtenerArrayProperty(DB_CONNECTION, "DwmsConfig");
    		//String [] dbConecctionAuditArray = {"java:comp/env/jdbc/DataSourceSGI_DWMS"};
			DataSource dsAux = null;
			int i;

			hash = new HashMap();
        	for (i=0; i < dbConecctionArray.length ; i++){
        		InitialContext ctx = new InitialContext();
        		dsAux = (DataSource) ctx.lookup(dbConecctionArray[i]);
        		if(Utiles.log.isDebugLevel()){
        			Utiles.log.debugLog("--------------------------");
        			Utiles.log.debugLog("Obtenidos datos de conexion:");
        			Connection con = dsAux.getConnection();
        			Utiles.log.debugLog("url->"+con.getMetaData().getURL());
        			con.close();
        			Utiles.log.debugLog("--------------------------");
        		}
        		hash.put(i, dsAux);
        	}

        }catch(NamingException e){
        	logError.errorLog(BDproxy.class, e.getMessage(), e);
        	throw new SQLException(e.getMessage());
        }catch(Exception e){
        	logError.errorLog(BDproxy.class, e.getMessage(), e);
        	throw new SQLException(e.getMessage());
        }
    }

    public Connection getConnection(int dsId) throws SQLException{
        Connection con=null;

        try{

        	if (hash==null)
            	inicializarDataSource();

        	dataSource = (DataSource)hash.get(dsId);
            con=dataSource.getConnection();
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
            logError.errorLog(this.getClass(),"BDProxy::getConnection Error -> dataSource:"+dataSource.toString(),e);
            logError.errorLog(this.getClass(),"BDProxy::getConnection Error ->"+ e.getMessage(), e);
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

}


