// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.AuditActionsBean;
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

public class AuditActionsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "AUDIT_ACTIONS";
	public static final String ALIAS = "audit_actions";

	public static final String PRIMARY_KEY_COLUMN_NAME = "ACTION_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long ACTION_ID;
	private long MODULE_ID;
	private String ACTION_NAME;
	private String ACTION_DESC;
	private String ACTION_SHOW;

	public AuditActionsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AuditActionsDAO(String dbConnection) {
		super(dbConnection);
	}

	public AuditActionsDAO(String dbConnection, long ACTION_ID, long MODULE_ID, String ACTION_NAME) {
		super(dbConnection);
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
	}

	public AuditActionsDAO(String dbConnection, long ACTION_ID, long MODULE_ID, String ACTION_NAME, String ACTION_DESC,
			String ACTION_SHOW) {
		super(dbConnection);
		this.ACTION_ID = ACTION_ID;
		this.MODULE_ID = MODULE_ID;
		this.ACTION_NAME = ACTION_NAME;
		this.ACTION_DESC = ACTION_DESC;
		this.ACTION_SHOW = ACTION_SHOW;
	}

	public long getACTION_ID() {
		return ACTION_ID;
	}

	public void setACTION_ID(long ACTION_ID) {
		this.ACTION_ID = ACTION_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getACTION_NAME() {
		return Utiles.esNulo(ACTION_NAME);
	}

	public void setACTION_NAME(String ACTION_NAME) {
		this.ACTION_NAME = ACTION_NAME;
	}

	public String getACTION_DESC() {
		return Utiles.esNulo(ACTION_DESC);
	}

	public void setACTION_DESC(String ACTION_DESC) {
		this.ACTION_DESC = ACTION_DESC;
	}

	public String getACTION_SHOW() {
		return Utiles.esNulo(ACTION_SHOW);
	}

	public void setACTION_SHOW(String ACTION_SHOW) {
		this.ACTION_SHOW = ACTION_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ACTION_ID = r.getLong("ACTION_ID");
			MODULE_ID = r.getLong("MODULE_ID");
			ACTION_NAME = r.getString("ACTION_NAME");
			ACTION_DESC = r.getString("ACTION_DESC");
			ACTION_SHOW = r.getString("ACTION_SHOW");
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
			if (jsonData.has("ACTION_ID")) {
				ACTION_ID = jsonData.getLong("ACTION_ID");
			}

			if (jsonData.has("MODULE_ID")) {
				MODULE_ID = jsonData.getLong("MODULE_ID");
			}

			if (jsonData.has("ACTION_NAME")) {
				ACTION_NAME = jsonData.getString("ACTION_NAME");
			}

			if (jsonData.has("ACTION_DESC")) {
				ACTION_DESC = jsonData.getString("ACTION_DESC");
			}

			if (jsonData.has("ACTION_SHOW")) {
				ACTION_SHOW = jsonData.getString("ACTION_SHOW");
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

		String[] var = { "ACTION_ID" };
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
				+ " ( MODULE_ID, ACTION_NAME, ACTION_DESC, ACTION_SHOW ) Values ( :MODULE_ID, :ACTION_NAME, :ACTION_DESC, :ACTION_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( ACTION_ID, MODULE_ID, ACTION_NAME, ACTION_DESC, ACTION_SHOW ) Values ( :ACTION_ID, :MODULE_ID, :ACTION_NAME, :ACTION_DESC, :ACTION_SHOW )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where ACTION_ID=:ACTION_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".ACTION_ID=:ACTION_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".ACTION_ID=:ACTION_ID," + ALIAS
				+ ".MODULE_ID= :MODULE_ID ," + ALIAS + ".ACTION_NAME= :ACTION_NAME ," + ALIAS
				+ ".ACTION_DESC= :ACTION_DESC ," + ALIAS + ".ACTION_SHOW= :ACTION_SHOW " + " where " + ALIAS
				+ ".ACTION_ID=:ACTION_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AuditActionsBean
	 */
	public AuditActionsBean toBean() throws RdhiDAOException {
		try {
			AuditActionsBean obj = new AuditActionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
