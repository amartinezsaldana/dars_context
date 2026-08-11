// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.HiIntegrationStatesBean;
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

public class HiIntegrationStatesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI_INTEGRATION_STATES";
	public static final String ALIAS = "hi_integration_states";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INTEGRATION_REQUESTS_STATE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INTEGRATION_REQUESTS_STATE_ID;
	private String REQUEST_STATE_RECEPTION_DATE;
	private long REQUEST_INTEGRATION_ID;
	private long CSP_STATUS_ID;
	private String CSP_MESSAGE;
	private long WMS_STATUS_ID;
	private String WMS_MESSAGE;
	private long MC_STATUS_ID;
	private String MC_MESSAGE;
	private String INTEGRATION_STATE_FILENAME;
	private String INTEGRATION_FILE_PATH;

	public HiIntegrationStatesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public HiIntegrationStatesDAO(String dbConnection) {
		super(dbConnection);
	}

	public HiIntegrationStatesDAO(String dbConnection, long INTEGRATION_REQUESTS_STATE_ID,
			String REQUEST_STATE_RECEPTION_DATE) {
		super(dbConnection);
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
	}

	public HiIntegrationStatesDAO(String dbConnection, long INTEGRATION_REQUESTS_STATE_ID,
			String REQUEST_STATE_RECEPTION_DATE, long REQUEST_INTEGRATION_ID, long CSP_STATUS_ID, String CSP_MESSAGE,
			long WMS_STATUS_ID, String WMS_MESSAGE, long MC_STATUS_ID, String MC_MESSAGE,
			String INTEGRATION_STATE_FILENAME, String INTEGRATION_FILE_PATH) {
		super(dbConnection);
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_MESSAGE = WMS_MESSAGE;
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_MESSAGE = MC_MESSAGE;
		this.INTEGRATION_STATE_FILENAME = INTEGRATION_STATE_FILENAME;
		this.INTEGRATION_FILE_PATH = INTEGRATION_FILE_PATH;
	}

	public long getINTEGRATION_REQUESTS_STATE_ID() {
		return INTEGRATION_REQUESTS_STATE_ID;
	}

	public void setINTEGRATION_REQUESTS_STATE_ID(long INTEGRATION_REQUESTS_STATE_ID) {
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
	}

	public String getREQUEST_STATE_RECEPTION_DATE() {
		return Utiles.esNulo(REQUEST_STATE_RECEPTION_DATE);
	}

	public void setREQUEST_STATE_RECEPTION_DATE(String REQUEST_STATE_RECEPTION_DATE) {
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
	}

	public long getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;
	}

	public void setREQUEST_INTEGRATION_ID(long REQUEST_INTEGRATION_ID) {
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public long getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(long CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);
	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public long getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(long WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getWMS_MESSAGE() {
		return Utiles.esNulo(WMS_MESSAGE);
	}

	public void setWMS_MESSAGE(String WMS_MESSAGE) {
		this.WMS_MESSAGE = WMS_MESSAGE;
	}

	public long getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(long MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public String getMC_MESSAGE() {
		return Utiles.esNulo(MC_MESSAGE);
	}

	public void setMC_MESSAGE(String MC_MESSAGE) {
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public String getINTEGRATION_STATE_FILENAME() {
		return Utiles.esNulo(INTEGRATION_STATE_FILENAME);
	}

	public void setINTEGRATION_STATE_FILENAME(String INTEGRATION_STATE_FILENAME) {
		this.INTEGRATION_STATE_FILENAME = INTEGRATION_STATE_FILENAME;
	}

	public String getINTEGRATION_FILE_PATH() {
		return Utiles.esNulo(INTEGRATION_FILE_PATH);
	}

	public void setINTEGRATION_FILE_PATH(String INTEGRATION_FILE_PATH) {
		this.INTEGRATION_FILE_PATH = INTEGRATION_FILE_PATH;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTEGRATION_REQUESTS_STATE_ID = r.getLong("INTEGRATION_REQUESTS_STATE_ID");
			REQUEST_STATE_RECEPTION_DATE = r.getString("REQUEST_STATE_RECEPTION_DATE");
			REQUEST_INTEGRATION_ID = r.getLong("REQUEST_INTEGRATION_ID");
			CSP_STATUS_ID = r.getLong("CSP_STATUS_ID");
			CSP_MESSAGE = r.getString("CSP_MESSAGE");
			WMS_STATUS_ID = r.getLong("WMS_STATUS_ID");
			WMS_MESSAGE = r.getString("WMS_MESSAGE");
			MC_STATUS_ID = r.getLong("MC_STATUS_ID");
			MC_MESSAGE = r.getString("MC_MESSAGE");
			INTEGRATION_STATE_FILENAME = r.getString("INTEGRATION_STATE_FILENAME");
			INTEGRATION_FILE_PATH = r.getString("INTEGRATION_FILE_PATH");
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
			if (jsonData.has("INTEGRATION_REQUESTS_STATE_ID")) {
				INTEGRATION_REQUESTS_STATE_ID = jsonData.getLong("INTEGRATION_REQUESTS_STATE_ID");
			}

			if (jsonData.has("REQUEST_STATE_RECEPTION_DATE")) {
				REQUEST_STATE_RECEPTION_DATE = jsonData.getString("REQUEST_STATE_RECEPTION_DATE");
			}

			if (jsonData.has("REQUEST_INTEGRATION_ID")) {
				REQUEST_INTEGRATION_ID = jsonData.getLong("REQUEST_INTEGRATION_ID");
			}

			if (jsonData.has("CSP_STATUS_ID")) {
				CSP_STATUS_ID = jsonData.getLong("CSP_STATUS_ID");
			}

			if (jsonData.has("CSP_MESSAGE")) {
				CSP_MESSAGE = jsonData.getString("CSP_MESSAGE");
			}

			if (jsonData.has("WMS_STATUS_ID")) {
				WMS_STATUS_ID = jsonData.getLong("WMS_STATUS_ID");
			}

			if (jsonData.has("WMS_MESSAGE")) {
				WMS_MESSAGE = jsonData.getString("WMS_MESSAGE");
			}

			if (jsonData.has("MC_STATUS_ID")) {
				MC_STATUS_ID = jsonData.getLong("MC_STATUS_ID");
			}

			if (jsonData.has("MC_MESSAGE")) {
				MC_MESSAGE = jsonData.getString("MC_MESSAGE");
			}

			if (jsonData.has("INTEGRATION_STATE_FILENAME")) {
				INTEGRATION_STATE_FILENAME = jsonData.getString("INTEGRATION_STATE_FILENAME");
			}

			if (jsonData.has("INTEGRATION_FILE_PATH")) {
				INTEGRATION_FILE_PATH = jsonData.getString("INTEGRATION_FILE_PATH");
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

		String[] var = { "INTEGRATION_REQUESTS_STATE_ID" };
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
				+ " ( REQUEST_STATE_RECEPTION_DATE, REQUEST_INTEGRATION_ID, CSP_STATUS_ID, CSP_MESSAGE, WMS_STATUS_ID, WMS_MESSAGE, MC_STATUS_ID, MC_MESSAGE, INTEGRATION_STATE_FILENAME, INTEGRATION_FILE_PATH ) Values ( :REQUEST_STATE_RECEPTION_DATE, :REQUEST_INTEGRATION_ID, :CSP_STATUS_ID, :CSP_MESSAGE, :WMS_STATUS_ID, :WMS_MESSAGE, :MC_STATUS_ID, :MC_MESSAGE, :INTEGRATION_STATE_FILENAME, :INTEGRATION_FILE_PATH )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INTEGRATION_REQUESTS_STATE_ID, REQUEST_STATE_RECEPTION_DATE, REQUEST_INTEGRATION_ID, CSP_STATUS_ID, CSP_MESSAGE, WMS_STATUS_ID, WMS_MESSAGE, MC_STATUS_ID, MC_MESSAGE, INTEGRATION_STATE_FILENAME, INTEGRATION_FILE_PATH ) Values ( :INTEGRATION_REQUESTS_STATE_ID, :REQUEST_STATE_RECEPTION_DATE, :REQUEST_INTEGRATION_ID, :CSP_STATUS_ID, :CSP_MESSAGE, :WMS_STATUS_ID, :WMS_MESSAGE, :MC_STATUS_ID, :MC_MESSAGE, :INTEGRATION_STATE_FILENAME, :INTEGRATION_FILE_PATH )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INTEGRATION_REQUESTS_STATE_ID=:INTEGRATION_REQUESTS_STATE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTEGRATION_REQUESTS_STATE_ID=:INTEGRATION_REQUESTS_STATE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".INTEGRATION_REQUESTS_STATE_ID=:INTEGRATION_REQUESTS_STATE_ID," + ALIAS
				+ ".REQUEST_STATE_RECEPTION_DATE= :REQUEST_STATE_RECEPTION_DATE ," + ALIAS
				+ ".REQUEST_INTEGRATION_ID= :REQUEST_INTEGRATION_ID ," + ALIAS + ".CSP_STATUS_ID= :CSP_STATUS_ID ,"
				+ ALIAS + ".CSP_MESSAGE= :CSP_MESSAGE ," + ALIAS + ".WMS_STATUS_ID= :WMS_STATUS_ID ," + ALIAS
				+ ".WMS_MESSAGE= :WMS_MESSAGE ," + ALIAS + ".MC_STATUS_ID= :MC_STATUS_ID ," + ALIAS
				+ ".MC_MESSAGE= :MC_MESSAGE ," + ALIAS + ".INTEGRATION_STATE_FILENAME= :INTEGRATION_STATE_FILENAME ,"
				+ ALIAS + ".INTEGRATION_FILE_PATH= :INTEGRATION_FILE_PATH " + " where " + ALIAS
				+ ".INTEGRATION_REQUESTS_STATE_ID=:INTEGRATION_REQUESTS_STATE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return HiIntegrationStatesBean
	 */
	public HiIntegrationStatesBean toBean() throws RdhiDAOException {
		try {
			HiIntegrationStatesBean obj = new HiIntegrationStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
