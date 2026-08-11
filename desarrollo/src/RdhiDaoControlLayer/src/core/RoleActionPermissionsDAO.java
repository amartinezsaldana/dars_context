// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.RoleActionPermissionsBean;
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

public class RoleActionPermissionsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "ROLE_ACTION_PERMISSIONS";
	public static final String ALIAS = "role_action_permissions";

	public static final String PRIMARY_KEY_COLUMN_NAME = "ROLE_ACTION_PERMISSION_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long ROLE_ACTION_PERMISSION_ID;
	private long VALUE;
	private String ROLE_NAME;
	private String ACTION_ATTR_NAME;

	public RoleActionPermissionsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public RoleActionPermissionsDAO(String dbConnection) {
		super(dbConnection);
	}

	public RoleActionPermissionsDAO(String dbConnection, long ROLE_ACTION_PERMISSION_ID, long VALUE, String ROLE_NAME,
			String ACTION_ATTR_NAME) {
		super(dbConnection);
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
		this.VALUE = VALUE;
		this.ROLE_NAME = ROLE_NAME;
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public long getROLE_ACTION_PERMISSION_ID() {
		return ROLE_ACTION_PERMISSION_ID;
	}

	public void setROLE_ACTION_PERMISSION_ID(long ROLE_ACTION_PERMISSION_ID) {
		this.ROLE_ACTION_PERMISSION_ID = ROLE_ACTION_PERMISSION_ID;
	}

	public long getVALUE() {
		return VALUE;
	}

	public void setVALUE(long VALUE) {
		this.VALUE = VALUE;
	}

	public String getROLE_NAME() {
		return Utiles.esNulo(ROLE_NAME);
	}

	public void setROLE_NAME(String ROLE_NAME) {
		this.ROLE_NAME = ROLE_NAME;
	}

	public String getACTION_ATTR_NAME() {
		return Utiles.esNulo(ACTION_ATTR_NAME);
	}

	public void setACTION_ATTR_NAME(String ACTION_ATTR_NAME) {
		this.ACTION_ATTR_NAME = ACTION_ATTR_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ROLE_ACTION_PERMISSION_ID = r.getLong("ROLE_ACTION_PERMISSION_ID");
			VALUE = r.getLong("VALUE");
			ROLE_NAME = r.getString("ROLE_NAME");
			ACTION_ATTR_NAME = r.getString("ACTION_ATTR_NAME");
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
			if (jsonData.has("ROLE_ACTION_PERMISSION_ID")) {
				ROLE_ACTION_PERMISSION_ID = jsonData.getLong("ROLE_ACTION_PERMISSION_ID");
			}

			if (jsonData.has("VALUE")) {
				VALUE = jsonData.getLong("VALUE");
			}

			if (jsonData.has("ROLE_NAME")) {
				ROLE_NAME = jsonData.getString("ROLE_NAME");
			}

			if (jsonData.has("ACTION_ATTR_NAME")) {
				ACTION_ATTR_NAME = jsonData.getString("ACTION_ATTR_NAME");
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

		String[] var = { "ROLE_ACTION_PERMISSION_ID" };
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
				+ " ( VALUE, ROLE_NAME, ACTION_ATTR_NAME ) Values ( :VALUE, :ROLE_NAME, :ACTION_ATTR_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( ROLE_ACTION_PERMISSION_ID, VALUE, ROLE_NAME, ACTION_ATTR_NAME ) Values ( :ROLE_ACTION_PERMISSION_ID, :VALUE, :ROLE_NAME, :ACTION_ATTR_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where ROLE_ACTION_PERMISSION_ID=:ROLE_ACTION_PERMISSION_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ROLE_ACTION_PERMISSION_ID=:ROLE_ACTION_PERMISSION_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".ROLE_ACTION_PERMISSION_ID=:ROLE_ACTION_PERMISSION_ID," + ALIAS + ".VALUE= :VALUE ," + ALIAS
				+ ".ROLE_NAME= :ROLE_NAME ," + ALIAS + ".ACTION_ATTR_NAME= :ACTION_ATTR_NAME " + " where " + ALIAS
				+ ".ROLE_ACTION_PERMISSION_ID=:ROLE_ACTION_PERMISSION_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return RoleActionPermissionsBean
	 */
	public RoleActionPermissionsBean toBean() throws RdhiDAOException {
		try {
			RoleActionPermissionsBean obj = new RoleActionPermissionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
