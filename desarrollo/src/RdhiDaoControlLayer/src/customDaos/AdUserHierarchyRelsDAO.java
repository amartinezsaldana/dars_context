package customDaos;

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import oracle.jdbc.OracleConnection;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.AdUserHierarchyRelsBean;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

/**
 * Debido a que la tabla que se corresponde con este DAO tiene una clave primaria compuesta
 * no podemos actualmente autogenerar la clase con hibernate, por lo que esta codificada a mano.
 * @author DARS
 */
public class AdUserHierarchyRelsDAO extends AbstractDAO {

	public static final String TABLA = "AD_USER_HIERARCHY_RELS";
	public static final String ALIAS = "ad_user_hierarchy_rels";

	private int USER_ID;
	private int H_NODE_ID;


	public AdUserHierarchyRelsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AdUserHierarchyRelsDAO(String dbConnection) {
		super(dbConnection);
	}

	public int getUSER_ID() {
		return USER_ID;
	}

	public void setUSER_ID(int uSER_ID) {
		USER_ID = uSER_ID;
	}


	public int getH_NODE_ID() {
		return H_NODE_ID;
	}

	public void setH_NODE_ID(int h_NODE_ID) {
		H_NODE_ID = h_NODE_ID;
	}

	/**
	 * CustomUpdate
	 */
	@Override
	public String getUpdate() {
		update = "Update " + TABLA + " " + ALIAS + " set "+ ALIAS + ".USER_ID= :USER_ID ," + ALIAS + ".H_NODE_ID= :H_NODE_ID ";
		return update;
	}

	/**
	 * CustomInsert
	 */
	@Override
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( USER_ID, H_NODE_ID ) Values ( :USER_ID, :H_NODE_ID )";
		return insert;
	}

	/**
	 * CustomSelect
	 */
	@Override
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".USER_ID= :USER_ID";
		return select;
	}

	@Override
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".USER_ID= :USER_ID";
		return delete;
	}

	/**
	 * CustomGetTabla
	 */
	@Override
	public String getTabla() {
		return TABLA;
	}

	/**
	 * CustomGetAlias
	 */
	@Override
	public String getAlias() {
		return ALIAS;
	}

	/**
	 * CustomToBean
	 */
	@Override
	public Object toBean() throws RdhiDAOException {
		try {
			AdUserHierarchyRelsBean obj = new AdUserHierarchyRelsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

	/**
	 * No debe usarse este método
	 */
	@Override
	public String getPkColumnName() {		
		return null;
	}



	/***************************************************************/
	/**
	 * 
	 * @param groupList
	 * @throws RdhiDAOException
	 * @throws SQLException
	 * @throws RdhiManagerException
	 */
	public void executeProcedure(List<String> groupList, int userPkId) throws RdhiDAOException, SQLException,RdhiManagerException {

		Connection con = null;
		OracleConnection ocon = null;
		CallableStatement callableStatement = null;
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String insertGroupsRelsProc ="{call INSERT_AD_USER_HIERARCHY_RELS(?,?)}";

		try {
			if(con==null){
				con = getBDP().getConnection(0);
			}			
			/**************************************/

			ocon = getBDP().castToOracleConnection(con);
			Utiles.log.debugLog("Creada conexion oracle para procesar los grupos en BBDD");
			callableStatement = ocon.prepareCall(insertGroupsRelsProc);

			//give you the underlying Connection Object
			Utiles.log.infoLog("Creando array de grupos para el procedimiento");
			//Array de atributos
			String[] groupArray = new String[groupList.size()];
			groupArray = groupList.toArray(groupArray);

			Utiles.log.debugLog("Obtenidos "+ groupArray.length + " nombres");
			Array arrayIds =  ocon.createOracleArray("T_GROUPS_ARRAY", groupArray);
			Utiles.log.debugLog("Creado array de Grupos");

			callableStatement.setArray(1, arrayIds);
			callableStatement.setInt(2, userPkId);

			//Ejcutamos el procedimiento almacenado
			Utiles.log.infoLog("Llamada al procedimiento");
			callableStatement.execute();

			/**************************************/

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} 
		catch (Exception e) {

			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());

		}finally {
			SQLException ex1 = null;
			SQLException ex2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					ex1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					ex2 = e;
				}
			}
			if(ex1 != null) {
				logError.errorLog(this.getClass(), ex1.getMessage(), ex1);
				throw ex1;
			}
			if(ex2 != null) {
				logError.errorLog(this.getClass(), ex2.getMessage(), ex2);
				throw ex2;
			}
		}
	}
}
