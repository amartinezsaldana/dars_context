// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1IntegrationMessagesBean;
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

public class Hi1IntegrationMessagesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_INTEGRATION_MESSAGES";
	public static final String ALIAS = "hi1_integration_messages";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HI1_INTEGRATION_MESSAGES_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HI1_INTEGRATION_MESSAGES_PK_ID;
	private long REQUEST_INTEGRATION_ID;
	private String CSP_MESSAGE;
	private String WMS_MESSAGE;
	private String MC_MESSAGE;

	public Hi1IntegrationMessagesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1IntegrationMessagesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1IntegrationMessagesDAO(String dbConnection, long HI1_INTEGRATION_MESSAGES_PK_ID,
			long REQUEST_INTEGRATION_ID) {
		super(dbConnection);
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public Hi1IntegrationMessagesDAO(String dbConnection, long HI1_INTEGRATION_MESSAGES_PK_ID,
			long REQUEST_INTEGRATION_ID, String CSP_MESSAGE, String WMS_MESSAGE, String MC_MESSAGE) {
		super(dbConnection);
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.WMS_MESSAGE = WMS_MESSAGE;
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public long getHI1_INTEGRATION_MESSAGES_PK_ID() {
		return HI1_INTEGRATION_MESSAGES_PK_ID;
	}

	public void setHI1_INTEGRATION_MESSAGES_PK_ID(long HI1_INTEGRATION_MESSAGES_PK_ID) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
	}

	public long getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;
	}

	public void setREQUEST_INTEGRATION_ID(long REQUEST_INTEGRATION_ID) {
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);
	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public String getWMS_MESSAGE() {
		return Utiles.esNulo(WMS_MESSAGE);
	}

	public void setWMS_MESSAGE(String WMS_MESSAGE) {
		this.WMS_MESSAGE = WMS_MESSAGE;
	}

	public String getMC_MESSAGE() {
		return Utiles.esNulo(MC_MESSAGE);
	}

	public void setMC_MESSAGE(String MC_MESSAGE) {
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_INTEGRATION_MESSAGES_PK_ID = r.getLong("HI1_INTEGRATION_MESSAGES_PK_ID");
			REQUEST_INTEGRATION_ID = r.getLong("REQUEST_INTEGRATION_ID");
			CSP_MESSAGE = r.getString("CSP_MESSAGE");
			WMS_MESSAGE = r.getString("WMS_MESSAGE");
			MC_MESSAGE = r.getString("MC_MESSAGE");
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
			if (jsonData.has("HI1_INTEGRATION_MESSAGES_PK_ID")) {
				HI1_INTEGRATION_MESSAGES_PK_ID = jsonData.getLong("HI1_INTEGRATION_MESSAGES_PK_ID");
			}

			if (jsonData.has("REQUEST_INTEGRATION_ID")) {
				REQUEST_INTEGRATION_ID = jsonData.getLong("REQUEST_INTEGRATION_ID");
			}

			if (jsonData.has("CSP_MESSAGE")) {
				CSP_MESSAGE = jsonData.getString("CSP_MESSAGE");
			}

			if (jsonData.has("WMS_MESSAGE")) {
				WMS_MESSAGE = jsonData.getString("WMS_MESSAGE");
			}

			if (jsonData.has("MC_MESSAGE")) {
				MC_MESSAGE = jsonData.getString("MC_MESSAGE");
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

		String[] var = { "HI1_INTEGRATION_MESSAGES_PK_ID" };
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
				+ " ( REQUEST_INTEGRATION_ID, CSP_MESSAGE, WMS_MESSAGE, MC_MESSAGE ) Values ( :REQUEST_INTEGRATION_ID, :CSP_MESSAGE, :WMS_MESSAGE, :MC_MESSAGE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HI1_INTEGRATION_MESSAGES_PK_ID, REQUEST_INTEGRATION_ID, CSP_MESSAGE, WMS_MESSAGE, MC_MESSAGE ) Values ( :HI1_INTEGRATION_MESSAGES_PK_ID, :REQUEST_INTEGRATION_ID, :CSP_MESSAGE, :WMS_MESSAGE, :MC_MESSAGE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HI1_INTEGRATION_MESSAGES_PK_ID=:HI1_INTEGRATION_MESSAGES_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_INTEGRATION_MESSAGES_PK_ID=:HI1_INTEGRATION_MESSAGES_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".HI1_INTEGRATION_MESSAGES_PK_ID=:HI1_INTEGRATION_MESSAGES_PK_ID," + ALIAS
				+ ".REQUEST_INTEGRATION_ID= :REQUEST_INTEGRATION_ID ," + ALIAS + ".CSP_MESSAGE= :CSP_MESSAGE ," + ALIAS
				+ ".WMS_MESSAGE= :WMS_MESSAGE ," + ALIAS + ".MC_MESSAGE= :MC_MESSAGE " + " where " + ALIAS
				+ ".HI1_INTEGRATION_MESSAGES_PK_ID=:HI1_INTEGRATION_MESSAGES_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1IntegrationMessagesBean
	 */
	public Hi1IntegrationMessagesBean toBean() throws RdhiDAOException {
		try {
			Hi1IntegrationMessagesBean obj = new Hi1IntegrationMessagesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
