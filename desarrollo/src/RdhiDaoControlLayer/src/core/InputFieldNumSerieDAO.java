// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldNumSerieBean;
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

public class InputFieldNumSerieDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_NUM_SERIE";
	public static final String ALIAS = "input_field_num_serie";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_NUM_SERIE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_NUM_SERIE_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String DEVICE_ID_TYPE;
	private String TELEPHONY_DEVICE_ID;
	private String SUBSCRIBER_ID;
	private String NATIONAL_TELEPHONY_DEVICE;

	public InputFieldNumSerieDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldNumSerieDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldNumSerieDAO(String dbConnection, long INPUT_FIELD_NUM_SERIE_ID, long INPUT_FIELD_TYPE_ID) {
		super(dbConnection);
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldNumSerieDAO(String dbConnection, long INPUT_FIELD_NUM_SERIE_ID, long INPUT_FIELD_TYPE_ID,
			String DEVICE_ID_TYPE, String TELEPHONY_DEVICE_ID, String SUBSCRIBER_ID, String NATIONAL_TELEPHONY_DEVICE) {
		super(dbConnection);
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.DEVICE_ID_TYPE = DEVICE_ID_TYPE;
		this.TELEPHONY_DEVICE_ID = TELEPHONY_DEVICE_ID;
		this.SUBSCRIBER_ID = SUBSCRIBER_ID;
		this.NATIONAL_TELEPHONY_DEVICE = NATIONAL_TELEPHONY_DEVICE;
	}

	public long getINPUT_FIELD_NUM_SERIE_ID() {
		return INPUT_FIELD_NUM_SERIE_ID;
	}

	public void setINPUT_FIELD_NUM_SERIE_ID(long INPUT_FIELD_NUM_SERIE_ID) {
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getDEVICE_ID_TYPE() {
		return Utiles.esNulo(DEVICE_ID_TYPE);
	}

	public void setDEVICE_ID_TYPE(String DEVICE_ID_TYPE) {
		this.DEVICE_ID_TYPE = DEVICE_ID_TYPE;
	}

	public String getTELEPHONY_DEVICE_ID() {
		return Utiles.esNulo(TELEPHONY_DEVICE_ID);
	}

	public void setTELEPHONY_DEVICE_ID(String TELEPHONY_DEVICE_ID) {
		this.TELEPHONY_DEVICE_ID = TELEPHONY_DEVICE_ID;
	}

	public String getSUBSCRIBER_ID() {
		return Utiles.esNulo(SUBSCRIBER_ID);
	}

	public void setSUBSCRIBER_ID(String SUBSCRIBER_ID) {
		this.SUBSCRIBER_ID = SUBSCRIBER_ID;
	}

	public String getNATIONAL_TELEPHONY_DEVICE() {
		return Utiles.esNulo(NATIONAL_TELEPHONY_DEVICE);
	}

	public void setNATIONAL_TELEPHONY_DEVICE(String NATIONAL_TELEPHONY_DEVICE) {
		this.NATIONAL_TELEPHONY_DEVICE = NATIONAL_TELEPHONY_DEVICE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_NUM_SERIE_ID = r.getLong("INPUT_FIELD_NUM_SERIE_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			DEVICE_ID_TYPE = r.getString("DEVICE_ID_TYPE");
			TELEPHONY_DEVICE_ID = r.getString("TELEPHONY_DEVICE_ID");
			SUBSCRIBER_ID = r.getString("SUBSCRIBER_ID");
			NATIONAL_TELEPHONY_DEVICE = r.getString("NATIONAL_TELEPHONY_DEVICE");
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
			if (jsonData.has("INPUT_FIELD_NUM_SERIE_ID")) {
				INPUT_FIELD_NUM_SERIE_ID = jsonData.getLong("INPUT_FIELD_NUM_SERIE_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("DEVICE_ID_TYPE")) {
				DEVICE_ID_TYPE = jsonData.getString("DEVICE_ID_TYPE");
			}

			if (jsonData.has("TELEPHONY_DEVICE_ID")) {
				TELEPHONY_DEVICE_ID = jsonData.getString("TELEPHONY_DEVICE_ID");
			}

			if (jsonData.has("SUBSCRIBER_ID")) {
				SUBSCRIBER_ID = jsonData.getString("SUBSCRIBER_ID");
			}

			if (jsonData.has("NATIONAL_TELEPHONY_DEVICE")) {
				NATIONAL_TELEPHONY_DEVICE = jsonData.getString("NATIONAL_TELEPHONY_DEVICE");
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

		String[] var = { "INPUT_FIELD_NUM_SERIE_ID" };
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
				+ " ( INPUT_FIELD_TYPE_ID, DEVICE_ID_TYPE, TELEPHONY_DEVICE_ID, SUBSCRIBER_ID, NATIONAL_TELEPHONY_DEVICE ) Values ( :INPUT_FIELD_TYPE_ID, :DEVICE_ID_TYPE, :TELEPHONY_DEVICE_ID, :SUBSCRIBER_ID, :NATIONAL_TELEPHONY_DEVICE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_NUM_SERIE_ID, INPUT_FIELD_TYPE_ID, DEVICE_ID_TYPE, TELEPHONY_DEVICE_ID, SUBSCRIBER_ID, NATIONAL_TELEPHONY_DEVICE ) Values ( :INPUT_FIELD_NUM_SERIE_ID, :INPUT_FIELD_TYPE_ID, :DEVICE_ID_TYPE, :TELEPHONY_DEVICE_ID, :SUBSCRIBER_ID, :NATIONAL_TELEPHONY_DEVICE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_NUM_SERIE_ID=:INPUT_FIELD_NUM_SERIE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_NUM_SERIE_ID=:INPUT_FIELD_NUM_SERIE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".INPUT_FIELD_NUM_SERIE_ID=:INPUT_FIELD_NUM_SERIE_ID," + ALIAS
				+ ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS + ".DEVICE_ID_TYPE= :DEVICE_ID_TYPE ," + ALIAS
				+ ".TELEPHONY_DEVICE_ID= :TELEPHONY_DEVICE_ID ," + ALIAS + ".SUBSCRIBER_ID= :SUBSCRIBER_ID ," + ALIAS
				+ ".NATIONAL_TELEPHONY_DEVICE= :NATIONAL_TELEPHONY_DEVICE " + " where " + ALIAS
				+ ".INPUT_FIELD_NUM_SERIE_ID=:INPUT_FIELD_NUM_SERIE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldNumSerieBean
	 */
	public InputFieldNumSerieBean toBean() throws RdhiDAOException {
		try {
			InputFieldNumSerieBean obj = new InputFieldNumSerieBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
