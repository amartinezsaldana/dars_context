package customDaos.WithControl;

import hibernateDaos.PrealtasDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.ADUtiles;
import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.Utiles;
import utilities.constants.Constants;
import customBeans.CustomPrealtasBean;
import dao.BDproxyRDHI;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomPrealtaDAO extends PrealtasDAO {
	public static final String TABLA = "PREALTAS";
	public static final String ALIAS = "prealtas";

	private String UNIDAD;
	private String ESPECIALIDAD;
	private String ORGANIZACION;
	
	public String getUNIDAD() {
		return UNIDAD;
	}

	public void setUNIDAD(String uNIDAD) {
		UNIDAD = uNIDAD;
	}

	public String getESPECIALIDAD() {
		return ESPECIALIDAD;
	}

	public void setESPECIALIDAD(String eSPECIALIDAD) {
		ESPECIALIDAD = eSPECIALIDAD;
	}
	
	public String getORGANIZACION() {
		return ORGANIZACION;
	}

	public void setORGANIZACION(String oRGANIZACION) {
		ORGANIZACION = oRGANIZACION;
	}

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	public CustomPrealtaDAO() {
		
	}

	private int PREALTA_ID_SEQ = -1;
	
	/**
	 * Método que devuelve la query necesaria para obtener el siguiente valor de la secuencia PREALTA_ID_SEQ
	 * 
	 * @param alias
	 * @return
	 */
	public String selectAll(Vector<FiltroRDHI> filtros, int adUserPkId) {
		
		select = "SELECT * " +
				" FROM "+TABLA+" "+ALIAS+
				//Hacemos el join con la tabla de grupos por usuario
				" INNER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = " +adUserPkId ;
				
		
		if(filtros!=null && !filtros.isEmpty())
		{
			//select+=" where 1=1";
			select+= getFiltro(filtros);
		}
		select = "SELECT COUNT(*) FROM (" + select + ")";
		
		return select;
	}
		
	public String getSelectPreAltasForGrid(int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, int adUserPkId){

		select = "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum, " +
				""+ALIAS+".* " + 
				" FROM "+TABLA+" "+ALIAS + 
				//Hacemos el join con la tabla de grupos por usuario
				" INNER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = " +adUserPkId ;

		
		if(filtros!=null && !filtros.isEmpty())
		{
			select = "select * from ("+select;
			select += getFiltro(filtros);
			select += ") ";
		}
		//terminamos el select para la paginacion
		select += ") where seqnum > "+inicio+" AND seqnum <= "+numRegistros;
		
		return select;
	}
	
	public String getDeleteQueryFromPreAltas(List<String> listaIds){

		String lista = listaIds.toString().replace("[", "");
		lista = lista.replace("]", "");
		
		String query="DELETE FROM "+ TABLA +" WHERE PREALTA_PK_ID IN ("+lista+")" ;
		return query;
	}
	
	public String getCountQuery()
	{
		select = "SELECT COUNT(*) FROM PREALTAS";
		return select;
	}
	
	public String getNextPrealtaId()
	{
		select = "SELECT PREALTA_ID_SEQ.nextval from dual";
		return select;
	}
	
	public String getNextPrealtaPkId()
	{
		select = "SELECT PREALTA_PK_ID_SEQ.nextval from dual";
		return select;
	}
	
	public String getUpdateReleaseEditingUserQuery(String userName){
		
		select = "UPDATE PREALTAS SET EDITING_USER_NAME = '' WHERE PREALTA_ID = '"+this.getPREALTA_ID()+"' AND EDITING_USER_NAME = '"+userName+"'";
		return select;		
	}

	/**
	 * Query para limpiar el EDITING_USER_ID de las peticiones que tenia el usuario que sale de 
	 * la aplicación.
	 * @param userName
	 * @return
	 */
	public String updateEditUserOnExitQuery(String userName){
		
		String update ="UPDATE PREALTAS set EDITING_USER_NAME = '' WHERE EDITING_USER_NAME = '"+userName+"'";
				
		return update;
	}
	
	public int getCount() throws RdhiManagerException {
		long count = 0;
		ResultSet rs = null;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(getCountQuery());
			synchronized( this ) {
			   rs = pst.executeQuery();
			   if(rs.next()){
				 count = rs.getInt(1);	 
				}else {
					new Log4jGenerator().infoErrorLog("Excepcion en clase CustomPrealtaDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
					throw new RdhiManagerException("Excepcion en clase CustomPrealtaDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
				}	
			}
		} catch (SQLException e) {
			logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO:: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
			try { if (rs != null) rs.close(); } catch (Exception e) {
				logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
				exMsg=e.getMessage();
			}
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return (int)count;
	}
	
	public int obtainNextValIdNum(String query) throws RdhiManagerException {
		long lastOne = 0;
		long limiteSecuencia = 999999;

		ResultSet rs = null;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(query);
			synchronized( this ) {
			   rs = pst.executeQuery();
			   if(rs.next()){
				 lastOne = rs.getInt(1);
				 //Controlamos el limite de la secuencia para no superarlo		 
				 if (lastOne > limiteSecuencia)
					 lastOne = 1;
				}else {
					new Log4jGenerator().infoErrorLog("Excepcion en clase CustomPrealtaDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
					throw new RdhiManagerException("Excepcion en clase CustomPrealtaDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
				}	
			}
		} catch (SQLException e) {
			logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO:: "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
			try { if (rs != null) rs.close(); } catch (Exception e) {
				logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
				exMsg=e.getMessage();
			}
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return (int)lastOne;
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		try {
			super.setPREALTA_PK_ID(r.getInt("PREALTA_PK_ID"));
			super.setPREALTA_ID(r.getString("PREALTA_ID"));
			super.setCREATION_DATE(r.getString("CREATION_DATE"));
			super.setCSP_ID(r.getInt("CSP_ID"));
			//necesario para mostrar solo el nombre del grupo, no el DN completo
			super.setCOD_GRUPO(ADUtiles.getCodGrupo(r.getString("COD_GRUPO")));
			super.setPREALTA_STATE_NAME(r.getString("PREALTA_STATE_NAME"));
			//Se carga la unidad y especialidad para mostrarlo en el grid
			/*Ver ticket 0003087: Agregar columnas de Unidad y Especialidad*/
			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
				this.setUNIDAD(ADUtiles.getUnidad(r.getString("COD_GRUPO")));
				this.setESPECIALIDAD(ADUtiles.getEspecialidad(r.getString("COD_GRUPO")));
				this.setORGANIZACION(ADUtiles.getOrganizacion(r.getString("COD_GRUPO")));
			}
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}
	
	public CustomPrealtasBean toBean() throws RdhiDAOException {
		try {
			CustomPrealtasBean obj = new CustomPrealtasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}
}
