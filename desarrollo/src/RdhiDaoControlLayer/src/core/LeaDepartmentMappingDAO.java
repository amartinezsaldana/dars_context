// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.LeaDepartmentMappingBean;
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

public class LeaDepartmentMappingDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LEA_DEPARTMENT_MAPPING";
	public static final String ALIAS = "lea_department_mapping";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LEA_DEPARTMENT_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LEA_DEPARTMENT_ID;
	private String USER_ORGANIZATION;
	private String GAITA_LEA_GROUP_NAME;

	public LeaDepartmentMappingDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public LeaDepartmentMappingDAO(String dbConnection) {
		super(dbConnection);
	}

	public LeaDepartmentMappingDAO(String dbConnection, long LEA_DEPARTMENT_ID) {
		super(dbConnection);
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public LeaDepartmentMappingDAO(String dbConnection, long LEA_DEPARTMENT_ID, String USER_ORGANIZATION,
			String GAITA_LEA_GROUP_NAME) {
		super(dbConnection);
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
		this.USER_ORGANIZATION = USER_ORGANIZATION;
		this.GAITA_LEA_GROUP_NAME = GAITA_LEA_GROUP_NAME;
	}

	public long getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;
	}

	public void setLEA_DEPARTMENT_ID(long LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public String getUSER_ORGANIZATION() {
		return Utiles.esNulo(USER_ORGANIZATION);
	}

	public void setUSER_ORGANIZATION(String USER_ORGANIZATION) {
		this.USER_ORGANIZATION = USER_ORGANIZATION;
	}

	public String getGAITA_LEA_GROUP_NAME() {
		return Utiles.esNulo(GAITA_LEA_GROUP_NAME);
	}

	public void setGAITA_LEA_GROUP_NAME(String GAITA_LEA_GROUP_NAME) {
		this.GAITA_LEA_GROUP_NAME = GAITA_LEA_GROUP_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LEA_DEPARTMENT_ID = r.getLong("LEA_DEPARTMENT_ID");
			USER_ORGANIZATION = r.getString("USER_ORGANIZATION");
			GAITA_LEA_GROUP_NAME = r.getString("GAITA_LEA_GROUP_NAME");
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
			if (jsonData.has("LEA_DEPARTMENT_ID")) {
				LEA_DEPARTMENT_ID = jsonData.getLong("LEA_DEPARTMENT_ID");
			}

			if (jsonData.has("USER_ORGANIZATION")) {
				USER_ORGANIZATION = jsonData.getString("USER_ORGANIZATION");
			}

			if (jsonData.has("GAITA_LEA_GROUP_NAME")) {
				GAITA_LEA_GROUP_NAME = jsonData.getString("GAITA_LEA_GROUP_NAME");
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

		String[] var = { "LEA_DEPARTMENT_ID" };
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
				+ " ( USER_ORGANIZATION, GAITA_LEA_GROUP_NAME ) Values ( :USER_ORGANIZATION, :GAITA_LEA_GROUP_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LEA_DEPARTMENT_ID, USER_ORGANIZATION, GAITA_LEA_GROUP_NAME ) Values ( :LEA_DEPARTMENT_ID, :USER_ORGANIZATION, :GAITA_LEA_GROUP_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LEA_DEPARTMENT_ID=:LEA_DEPARTMENT_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LEA_DEPARTMENT_ID=:LEA_DEPARTMENT_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LEA_DEPARTMENT_ID=:LEA_DEPARTMENT_ID," + ALIAS
				+ ".USER_ORGANIZATION= :USER_ORGANIZATION ," + ALIAS + ".GAITA_LEA_GROUP_NAME= :GAITA_LEA_GROUP_NAME "
				+ " where " + ALIAS + ".LEA_DEPARTMENT_ID=:LEA_DEPARTMENT_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return LeaDepartmentMappingBean
	 */
	public LeaDepartmentMappingBean toBean() throws RdhiDAOException {
		try {
			LeaDepartmentMappingBean obj = new LeaDepartmentMappingBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
