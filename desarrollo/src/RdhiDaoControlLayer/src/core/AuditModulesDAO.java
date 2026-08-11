// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.AuditModulesBean;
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

public class AuditModulesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "AUDIT_MODULES";
	public static final String ALIAS = "audit_modules";

	public static final String PRIMARY_KEY_COLUMN_NAME = "MODULE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long MODULE_ID;
	private String MODULE_NAME;
	private String MODULE_SHOW;

	public AuditModulesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AuditModulesDAO(String dbConnection) {
		super(dbConnection);
	}

	public AuditModulesDAO(String dbConnection, long MODULE_ID, String MODULE_NAME) {
		super(dbConnection);
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
	}

	public AuditModulesDAO(String dbConnection, long MODULE_ID, String MODULE_NAME, String MODULE_SHOW) {
		super(dbConnection);
		this.MODULE_ID = MODULE_ID;
		this.MODULE_NAME = MODULE_NAME;
		this.MODULE_SHOW = MODULE_SHOW;
	}

	public long getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getMODULE_NAME() {
		return Utiles.esNulo(MODULE_NAME);
	}

	public void setMODULE_NAME(String MODULE_NAME) {
		this.MODULE_NAME = MODULE_NAME;
	}

	public String getMODULE_SHOW() {
		return Utiles.esNulo(MODULE_SHOW);
	}

	public void setMODULE_SHOW(String MODULE_SHOW) {
		this.MODULE_SHOW = MODULE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			MODULE_ID = r.getLong("MODULE_ID");
			MODULE_NAME = r.getString("MODULE_NAME");
			MODULE_SHOW = r.getString("MODULE_SHOW");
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
			if (jsonData.has("MODULE_ID")) {
				MODULE_ID = jsonData.getLong("MODULE_ID");
			}

			if (jsonData.has("MODULE_NAME")) {
				MODULE_NAME = jsonData.getString("MODULE_NAME");
			}

			if (jsonData.has("MODULE_SHOW")) {
				MODULE_SHOW = jsonData.getString("MODULE_SHOW");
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

		String[] var = { "MODULE_ID" };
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
		insert = "Insert into " + TABLA + " ( MODULE_NAME, MODULE_SHOW ) Values ( :MODULE_NAME, :MODULE_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( MODULE_ID, MODULE_NAME, MODULE_SHOW ) Values ( :MODULE_ID, :MODULE_NAME, :MODULE_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where MODULE_ID=:MODULE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".MODULE_ID=:MODULE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".MODULE_ID=:MODULE_ID," + ALIAS
				+ ".MODULE_NAME= :MODULE_NAME ," + ALIAS + ".MODULE_SHOW= :MODULE_SHOW " + " where " + ALIAS
				+ ".MODULE_ID=:MODULE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AuditModulesBean
	 */
	public AuditModulesBean toBean() throws RdhiDAOException {
		try {
			AuditModulesBean obj = new AuditModulesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
