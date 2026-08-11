// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.UserReqPermissionsBean;
import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class UserReqPermissionsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "USER_REQ_PERMISSIONS";
	public static final String ALIAS = "user_req_permissions";

	public static final String PRIMARY_KEY_COLUMN_NAME = "USER_REQ_PERM_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long USER_REQ_PERM_ID;
	private String USER_NAME;
	private long HI_REQUEST_ID;
	private long MODULE_REQ_ID;
	private long VISIBILITY;

	public UserReqPermissionsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public UserReqPermissionsDAO(String dbConnection) {
		super(dbConnection);
	}

	public UserReqPermissionsDAO(String dbConnection, long USER_REQ_PERM_ID, String USER_NAME, long HI_REQUEST_ID,
			long MODULE_REQ_ID, long VISIBILITY) {
		super(dbConnection);
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
		this.USER_NAME = USER_NAME;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_REQ_ID = MODULE_REQ_ID;
		this.VISIBILITY = VISIBILITY;
	}

	public long getUSER_REQ_PERM_ID() {
		return USER_REQ_PERM_ID;
	}

	public void setUSER_REQ_PERM_ID(long USER_REQ_PERM_ID) {
		this.USER_REQ_PERM_ID = USER_REQ_PERM_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public long getHI_REQUEST_ID() {
		return HI_REQUEST_ID;
	}

	public void setHI_REQUEST_ID(long HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public long getMODULE_REQ_ID() {
		return MODULE_REQ_ID;
	}

	public void setMODULE_REQ_ID(long MODULE_REQ_ID) {
		this.MODULE_REQ_ID = MODULE_REQ_ID;
	}

	public long getVISIBILITY() {
		return VISIBILITY;
	}

	public void setVISIBILITY(long VISIBILITY) {
		this.VISIBILITY = VISIBILITY;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			USER_REQ_PERM_ID = r.getLong("USER_REQ_PERM_ID");
			USER_NAME = r.getString("USER_NAME");
			HI_REQUEST_ID = r.getLong("HI_REQUEST_ID");
			MODULE_REQ_ID = r.getLong("MODULE_REQ_ID");
			VISIBILITY = r.getLong("VISIBILITY");
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de " + this.getClass().getName());
		}
	}

	/**  
	* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	*/
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.has("USER_REQ_PERM_ID")) {
				USER_REQ_PERM_ID = jsonData.getLong("USER_REQ_PERM_ID");
			}

			if (jsonData.has("USER_NAME")) {
				USER_NAME = jsonData.getString("USER_NAME");
			}

			if (jsonData.has("HI_REQUEST_ID")) {
				HI_REQUEST_ID = jsonData.getLong("HI_REQUEST_ID");
			}

			if (jsonData.has("MODULE_REQ_ID")) {
				MODULE_REQ_ID = jsonData.getLong("MODULE_REQ_ID");
			}

			if (jsonData.has("VISIBILITY")) {
				VISIBILITY = jsonData.getLong("VISIBILITY");
			}

		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de " + this.getClass().getName());
		}
	}

	/**
	* 
	* @return 
	*/
	public String[] getPkColumnNames() {

		String[] var = { "USER_REQ_PERM_ID" };
		return var;
	}

	/**
	* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
	* No deberíamos utilizarla manualmente nunca
	* 
	* @return 
	*/
	protected SqlParameterSource getSqlParameterSource() {
		SqlParameterSource namedParameters = new BeanPropertySqlParameterSource(this);
		return namedParameters;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase sin utilizar los ids. Esta query esta pensada para las tablas que tienen
	* una clave secuencial autogenerada. no enviamos el id y es la bd la que la genera
	* 
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsert() {
		insert = "Insert into " + TABLA
				+ " ( USER_NAME, HI_REQUEST_ID, MODULE_REQ_ID, VISIBILITY ) Values ( :USER_NAME, :HI_REQUEST_ID, :MODULE_REQ_ID, :VISIBILITY )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( USER_REQ_PERM_ID, USER_NAME, HI_REQUEST_ID, MODULE_REQ_ID, VISIBILITY ) Values ( :USER_REQ_PERM_ID, :USER_NAME, :HI_REQUEST_ID, :MODULE_REQ_ID, :VISIBILITY )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where USER_REQ_PERM_ID=:USER_REQ_PERM_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".USER_REQ_PERM_ID=:USER_REQ_PERM_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".USER_REQ_PERM_ID=:USER_REQ_PERM_ID," + ALIAS
				+ ".USER_NAME= :USER_NAME ," + ALIAS + ".HI_REQUEST_ID= :HI_REQUEST_ID ," + ALIAS
				+ ".MODULE_REQ_ID= :MODULE_REQ_ID ," + ALIAS + ".VISIBILITY= :VISIBILITY " + " where " + ALIAS
				+ ".USER_REQ_PERM_ID=:USER_REQ_PERM_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return UserReqPermissionsBean
	 */
	public UserReqPermissionsBean toBean() throws RdhiDAOException {
		try {
			UserReqPermissionsBean obj = new UserReqPermissionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
