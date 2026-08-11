// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.LeasBean;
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

public class LeasDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LEAS";
	public static final String ALIAS = "leas";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LEA_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LEA_ID;
	private String LEA_DESC;
	private String LEA_SHOW;
	private String LEA_ALIAS;
	private long LEA_HI1_ID_PATH_DEFAULT;
	private long LEA_HI1_ID_PATH_INTEGRATION;
	private long LEA_HIA_ID_PATH_DEFAULT;
	private long LEA_HIA_ID_PATH_INTEGRATION;
	private long MODULE_ID;
	private long ROOT_ID;
	private long LEA_HIB_ID_PATH_INTEGRATION;
	private long LEA_HI1_OMV_ID_PATH_INT;
	private long LEA_MC_SYSTEM_ID;
	private long LEA_DEPARTMENT_ID;

	public LeasDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public LeasDAO(String dbConnection) {
		super(dbConnection);
	}

	public LeasDAO(String dbConnection, long LEA_ID, String LEA_ALIAS) {
		super(dbConnection);
		this.LEA_ID = LEA_ID;
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public LeasDAO(String dbConnection, long LEA_ID, String LEA_DESC, String LEA_SHOW, String LEA_ALIAS,
			long LEA_HI1_ID_PATH_DEFAULT, long LEA_HI1_ID_PATH_INTEGRATION, long LEA_HIA_ID_PATH_DEFAULT,
			long LEA_HIA_ID_PATH_INTEGRATION, long MODULE_ID, long ROOT_ID, long LEA_HIB_ID_PATH_INTEGRATION,
			long LEA_HI1_OMV_ID_PATH_INT, long LEA_MC_SYSTEM_ID, long LEA_DEPARTMENT_ID) {
		super(dbConnection);
		this.LEA_ID = LEA_ID;
		this.LEA_DESC = LEA_DESC;
		this.LEA_SHOW = LEA_SHOW;
		this.LEA_ALIAS = LEA_ALIAS;
		this.LEA_HI1_ID_PATH_DEFAULT = LEA_HI1_ID_PATH_DEFAULT;
		this.LEA_HI1_ID_PATH_INTEGRATION = LEA_HI1_ID_PATH_INTEGRATION;
		this.LEA_HIA_ID_PATH_DEFAULT = LEA_HIA_ID_PATH_DEFAULT;
		this.LEA_HIA_ID_PATH_INTEGRATION = LEA_HIA_ID_PATH_INTEGRATION;
		this.MODULE_ID = MODULE_ID;
		this.ROOT_ID = ROOT_ID;
		this.LEA_HIB_ID_PATH_INTEGRATION = LEA_HIB_ID_PATH_INTEGRATION;
		this.LEA_HI1_OMV_ID_PATH_INT = LEA_HI1_OMV_ID_PATH_INT;
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public long getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(long LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public String getLEA_DESC() {
		return Utiles.esNulo(LEA_DESC);
	}

	public void setLEA_DESC(String LEA_DESC) {
		this.LEA_DESC = LEA_DESC;
	}

	public String getLEA_SHOW() {
		return Utiles.esNulo(LEA_SHOW);
	}

	public void setLEA_SHOW(String LEA_SHOW) {
		this.LEA_SHOW = LEA_SHOW;
	}

	public String getLEA_ALIAS() {
		return Utiles.esNulo(LEA_ALIAS);
	}

	public void setLEA_ALIAS(String LEA_ALIAS) {
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public long getLEA_HI1_ID_PATH_DEFAULT() {
		return LEA_HI1_ID_PATH_DEFAULT;
	}

	public void setLEA_HI1_ID_PATH_DEFAULT(long LEA_HI1_ID_PATH_DEFAULT) {
		this.LEA_HI1_ID_PATH_DEFAULT = LEA_HI1_ID_PATH_DEFAULT;
	}

	public long getLEA_HI1_ID_PATH_INTEGRATION() {
		return LEA_HI1_ID_PATH_INTEGRATION;
	}

	public void setLEA_HI1_ID_PATH_INTEGRATION(long LEA_HI1_ID_PATH_INTEGRATION) {
		this.LEA_HI1_ID_PATH_INTEGRATION = LEA_HI1_ID_PATH_INTEGRATION;
	}

	public long getLEA_HIA_ID_PATH_DEFAULT() {
		return LEA_HIA_ID_PATH_DEFAULT;
	}

	public void setLEA_HIA_ID_PATH_DEFAULT(long LEA_HIA_ID_PATH_DEFAULT) {
		this.LEA_HIA_ID_PATH_DEFAULT = LEA_HIA_ID_PATH_DEFAULT;
	}

	public long getLEA_HIA_ID_PATH_INTEGRATION() {
		return LEA_HIA_ID_PATH_INTEGRATION;
	}

	public void setLEA_HIA_ID_PATH_INTEGRATION(long LEA_HIA_ID_PATH_INTEGRATION) {
		this.LEA_HIA_ID_PATH_INTEGRATION = LEA_HIA_ID_PATH_INTEGRATION;
	}

	public long getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public long getROOT_ID() {
		return ROOT_ID;
	}

	public void setROOT_ID(long ROOT_ID) {
		this.ROOT_ID = ROOT_ID;
	}

	public long getLEA_HIB_ID_PATH_INTEGRATION() {
		return LEA_HIB_ID_PATH_INTEGRATION;
	}

	public void setLEA_HIB_ID_PATH_INTEGRATION(long LEA_HIB_ID_PATH_INTEGRATION) {
		this.LEA_HIB_ID_PATH_INTEGRATION = LEA_HIB_ID_PATH_INTEGRATION;
	}

	public long getLEA_HI1_OMV_ID_PATH_INT() {
		return LEA_HI1_OMV_ID_PATH_INT;
	}

	public void setLEA_HI1_OMV_ID_PATH_INT(long LEA_HI1_OMV_ID_PATH_INT) {
		this.LEA_HI1_OMV_ID_PATH_INT = LEA_HI1_OMV_ID_PATH_INT;
	}

	public long getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;
	}

	public void setLEA_MC_SYSTEM_ID(long LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public long getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;
	}

	public void setLEA_DEPARTMENT_ID(long LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LEA_ID = r.getLong("LEA_ID");
			LEA_DESC = r.getString("LEA_DESC");
			LEA_SHOW = r.getString("LEA_SHOW");
			LEA_ALIAS = r.getString("LEA_ALIAS");
			LEA_HI1_ID_PATH_DEFAULT = r.getLong("LEA_HI1_ID_PATH_DEFAULT");
			LEA_HI1_ID_PATH_INTEGRATION = r.getLong("LEA_HI1_ID_PATH_INTEGRATION");
			LEA_HIA_ID_PATH_DEFAULT = r.getLong("LEA_HIA_ID_PATH_DEFAULT");
			LEA_HIA_ID_PATH_INTEGRATION = r.getLong("LEA_HIA_ID_PATH_INTEGRATION");
			MODULE_ID = r.getLong("MODULE_ID");
			ROOT_ID = r.getLong("ROOT_ID");
			LEA_HIB_ID_PATH_INTEGRATION = r.getLong("LEA_HIB_ID_PATH_INTEGRATION");
			LEA_HI1_OMV_ID_PATH_INT = r.getLong("LEA_HI1_OMV_ID_PATH_INT");
			LEA_MC_SYSTEM_ID = r.getLong("LEA_MC_SYSTEM_ID");
			LEA_DEPARTMENT_ID = r.getLong("LEA_DEPARTMENT_ID");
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
			if (jsonData.has("LEA_ID")) {
				LEA_ID = jsonData.getLong("LEA_ID");
			}

			if (jsonData.has("LEA_DESC")) {
				LEA_DESC = jsonData.getString("LEA_DESC");
			}

			if (jsonData.has("LEA_SHOW")) {
				LEA_SHOW = jsonData.getString("LEA_SHOW");
			}

			if (jsonData.has("LEA_ALIAS")) {
				LEA_ALIAS = jsonData.getString("LEA_ALIAS");
			}

			if (jsonData.has("LEA_HI1_ID_PATH_DEFAULT")) {
				LEA_HI1_ID_PATH_DEFAULT = jsonData.getLong("LEA_HI1_ID_PATH_DEFAULT");
			}

			if (jsonData.has("LEA_HI1_ID_PATH_INTEGRATION")) {
				LEA_HI1_ID_PATH_INTEGRATION = jsonData.getLong("LEA_HI1_ID_PATH_INTEGRATION");
			}

			if (jsonData.has("LEA_HIA_ID_PATH_DEFAULT")) {
				LEA_HIA_ID_PATH_DEFAULT = jsonData.getLong("LEA_HIA_ID_PATH_DEFAULT");
			}

			if (jsonData.has("LEA_HIA_ID_PATH_INTEGRATION")) {
				LEA_HIA_ID_PATH_INTEGRATION = jsonData.getLong("LEA_HIA_ID_PATH_INTEGRATION");
			}

			if (jsonData.has("MODULE_ID")) {
				MODULE_ID = jsonData.getLong("MODULE_ID");
			}

			if (jsonData.has("ROOT_ID")) {
				ROOT_ID = jsonData.getLong("ROOT_ID");
			}

			if (jsonData.has("LEA_HIB_ID_PATH_INTEGRATION")) {
				LEA_HIB_ID_PATH_INTEGRATION = jsonData.getLong("LEA_HIB_ID_PATH_INTEGRATION");
			}

			if (jsonData.has("LEA_HI1_OMV_ID_PATH_INT")) {
				LEA_HI1_OMV_ID_PATH_INT = jsonData.getLong("LEA_HI1_OMV_ID_PATH_INT");
			}

			if (jsonData.has("LEA_MC_SYSTEM_ID")) {
				LEA_MC_SYSTEM_ID = jsonData.getLong("LEA_MC_SYSTEM_ID");
			}

			if (jsonData.has("LEA_DEPARTMENT_ID")) {
				LEA_DEPARTMENT_ID = jsonData.getLong("LEA_DEPARTMENT_ID");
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

		String[] var = { "LEA_ID" };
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
				+ " ( LEA_DESC, LEA_SHOW, LEA_ALIAS, LEA_HI1_ID_PATH_DEFAULT, LEA_HI1_ID_PATH_INTEGRATION, LEA_HIA_ID_PATH_DEFAULT, LEA_HIA_ID_PATH_INTEGRATION, MODULE_ID, ROOT_ID, LEA_HIB_ID_PATH_INTEGRATION, LEA_HI1_OMV_ID_PATH_INT, LEA_MC_SYSTEM_ID, LEA_DEPARTMENT_ID ) Values ( :LEA_DESC, :LEA_SHOW, :LEA_ALIAS, :LEA_HI1_ID_PATH_DEFAULT, :LEA_HI1_ID_PATH_INTEGRATION, :LEA_HIA_ID_PATH_DEFAULT, :LEA_HIA_ID_PATH_INTEGRATION, :MODULE_ID, :ROOT_ID, :LEA_HIB_ID_PATH_INTEGRATION, :LEA_HI1_OMV_ID_PATH_INT, :LEA_MC_SYSTEM_ID, :LEA_DEPARTMENT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LEA_ID, LEA_DESC, LEA_SHOW, LEA_ALIAS, LEA_HI1_ID_PATH_DEFAULT, LEA_HI1_ID_PATH_INTEGRATION, LEA_HIA_ID_PATH_DEFAULT, LEA_HIA_ID_PATH_INTEGRATION, MODULE_ID, ROOT_ID, LEA_HIB_ID_PATH_INTEGRATION, LEA_HI1_OMV_ID_PATH_INT, LEA_MC_SYSTEM_ID, LEA_DEPARTMENT_ID ) Values ( :LEA_ID, :LEA_DESC, :LEA_SHOW, :LEA_ALIAS, :LEA_HI1_ID_PATH_DEFAULT, :LEA_HI1_ID_PATH_INTEGRATION, :LEA_HIA_ID_PATH_DEFAULT, :LEA_HIA_ID_PATH_INTEGRATION, :MODULE_ID, :ROOT_ID, :LEA_HIB_ID_PATH_INTEGRATION, :LEA_HI1_OMV_ID_PATH_INT, :LEA_MC_SYSTEM_ID, :LEA_DEPARTMENT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LEA_ID=:LEA_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LEA_ID=:LEA_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LEA_ID=:LEA_ID," + ALIAS
				+ ".LEA_DESC= :LEA_DESC ," + ALIAS + ".LEA_SHOW= :LEA_SHOW ," + ALIAS + ".LEA_ALIAS= :LEA_ALIAS ,"
				+ ALIAS + ".LEA_HI1_ID_PATH_DEFAULT= :LEA_HI1_ID_PATH_DEFAULT ," + ALIAS
				+ ".LEA_HI1_ID_PATH_INTEGRATION= :LEA_HI1_ID_PATH_INTEGRATION ," + ALIAS
				+ ".LEA_HIA_ID_PATH_DEFAULT= :LEA_HIA_ID_PATH_DEFAULT ," + ALIAS
				+ ".LEA_HIA_ID_PATH_INTEGRATION= :LEA_HIA_ID_PATH_INTEGRATION ," + ALIAS + ".MODULE_ID= :MODULE_ID ,"
				+ ALIAS + ".ROOT_ID= :ROOT_ID ," + ALIAS
				+ ".LEA_HIB_ID_PATH_INTEGRATION= :LEA_HIB_ID_PATH_INTEGRATION ," + ALIAS
				+ ".LEA_HI1_OMV_ID_PATH_INT= :LEA_HI1_OMV_ID_PATH_INT ," + ALIAS
				+ ".LEA_MC_SYSTEM_ID= :LEA_MC_SYSTEM_ID ," + ALIAS + ".LEA_DEPARTMENT_ID= :LEA_DEPARTMENT_ID "
				+ " where " + ALIAS + ".LEA_ID=:LEA_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return LeasBean
	 */
	public LeasBean toBean() throws RdhiDAOException {
		try {
			LeasBean obj = new LeasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
