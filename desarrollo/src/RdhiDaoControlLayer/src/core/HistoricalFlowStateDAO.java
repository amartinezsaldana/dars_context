// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.HistoricalFlowStateBean;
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

public class HistoricalFlowStateDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HISTORICAL_FLOW_STATE";
	public static final String ALIAS = "historical_flow_state";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HISTORICAL_FLOW_STATE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HISTORICAL_FLOW_STATE_ID;
	private long HI_REQUEST_ID;
	private long MODULE_ID;
	private String FILE_PATH;
	private String FILE_NAME;

	public HistoricalFlowStateDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public HistoricalFlowStateDAO(String dbConnection) {
		super(dbConnection);
	}

	public HistoricalFlowStateDAO(String dbConnection, long HISTORICAL_FLOW_STATE_ID) {
		super(dbConnection);
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public HistoricalFlowStateDAO(String dbConnection, long HISTORICAL_FLOW_STATE_ID, long HI_REQUEST_ID,
			long MODULE_ID, String FILE_PATH, String FILE_NAME) {
		super(dbConnection);
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_ID = MODULE_ID;
		this.FILE_PATH = FILE_PATH;
		this.FILE_NAME = FILE_NAME;
	}

	public long getHISTORICAL_FLOW_STATE_ID() {
		return HISTORICAL_FLOW_STATE_ID;
	}

	public void setHISTORICAL_FLOW_STATE_ID(long HISTORICAL_FLOW_STATE_ID) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public long getHI_REQUEST_ID() {
		return HI_REQUEST_ID;
	}

	public void setHI_REQUEST_ID(long HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getFILE_PATH() {
		return Utiles.esNulo(FILE_PATH);
	}

	public void setFILE_PATH(String FILE_PATH) {
		this.FILE_PATH = FILE_PATH;
	}

	public String getFILE_NAME() {
		return Utiles.esNulo(FILE_NAME);
	}

	public void setFILE_NAME(String FILE_NAME) {
		this.FILE_NAME = FILE_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HISTORICAL_FLOW_STATE_ID = r.getLong("HISTORICAL_FLOW_STATE_ID");
			HI_REQUEST_ID = r.getLong("HI_REQUEST_ID");
			MODULE_ID = r.getLong("MODULE_ID");
			FILE_PATH = r.getString("FILE_PATH");
			FILE_NAME = r.getString("FILE_NAME");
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
			if (jsonData.has("HISTORICAL_FLOW_STATE_ID")) {
				HISTORICAL_FLOW_STATE_ID = jsonData.getLong("HISTORICAL_FLOW_STATE_ID");
			}

			if (jsonData.has("HI_REQUEST_ID")) {
				HI_REQUEST_ID = jsonData.getLong("HI_REQUEST_ID");
			}

			if (jsonData.has("MODULE_ID")) {
				MODULE_ID = jsonData.getLong("MODULE_ID");
			}

			if (jsonData.has("FILE_PATH")) {
				FILE_PATH = jsonData.getString("FILE_PATH");
			}

			if (jsonData.has("FILE_NAME")) {
				FILE_NAME = jsonData.getString("FILE_NAME");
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

		String[] var = { "HISTORICAL_FLOW_STATE_ID" };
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
				+ " ( HI_REQUEST_ID, MODULE_ID, FILE_PATH, FILE_NAME ) Values ( :HI_REQUEST_ID, :MODULE_ID, :FILE_PATH, :FILE_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HISTORICAL_FLOW_STATE_ID, HI_REQUEST_ID, MODULE_ID, FILE_PATH, FILE_NAME ) Values ( :HISTORICAL_FLOW_STATE_ID, :HI_REQUEST_ID, :MODULE_ID, :FILE_PATH, :FILE_NAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HISTORICAL_FLOW_STATE_ID=:HISTORICAL_FLOW_STATE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HISTORICAL_FLOW_STATE_ID=:HISTORICAL_FLOW_STATE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".HISTORICAL_FLOW_STATE_ID=:HISTORICAL_FLOW_STATE_ID," + ALIAS + ".HI_REQUEST_ID= :HI_REQUEST_ID ,"
				+ ALIAS + ".MODULE_ID= :MODULE_ID ," + ALIAS + ".FILE_PATH= :FILE_PATH ," + ALIAS
				+ ".FILE_NAME= :FILE_NAME " + " where " + ALIAS
				+ ".HISTORICAL_FLOW_STATE_ID=:HISTORICAL_FLOW_STATE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return HistoricalFlowStateBean
	 */
	public HistoricalFlowStateBean toBean() throws RdhiDAOException {
		try {
			HistoricalFlowStateBean obj = new HistoricalFlowStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
