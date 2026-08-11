// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldIpPortBean;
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

public class InputFieldIpPortDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_IP_PORT";
	public static final String ALIAS = "input_field_ip_port";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_IP_PORT_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_IP_PORT_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String IP_V4_BINARY_ADD;
	private String IP_V6_BINARY_ADD;
	private String IP_TEXT_ADD;
	private long PORT_NUMBER;

	public InputFieldIpPortDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldIpPortDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldIpPortDAO(String dbConnection, long INPUT_FIELD_IP_PORT_ID, long INPUT_FIELD_TYPE_ID) {
		super(dbConnection);
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldIpPortDAO(String dbConnection, long INPUT_FIELD_IP_PORT_ID, long INPUT_FIELD_TYPE_ID,
			String IP_V4_BINARY_ADD, String IP_V6_BINARY_ADD, String IP_TEXT_ADD, long PORT_NUMBER) {
		super(dbConnection);
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.IP_V4_BINARY_ADD = IP_V4_BINARY_ADD;
		this.IP_V6_BINARY_ADD = IP_V6_BINARY_ADD;
		this.IP_TEXT_ADD = IP_TEXT_ADD;
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public long getINPUT_FIELD_IP_PORT_ID() {
		return INPUT_FIELD_IP_PORT_ID;
	}

	public void setINPUT_FIELD_IP_PORT_ID(long INPUT_FIELD_IP_PORT_ID) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getIP_V4_BINARY_ADD() {
		return Utiles.esNulo(IP_V4_BINARY_ADD);
	}

	public void setIP_V4_BINARY_ADD(String IP_V4_BINARY_ADD) {
		this.IP_V4_BINARY_ADD = IP_V4_BINARY_ADD;
	}

	public String getIP_V6_BINARY_ADD() {
		return Utiles.esNulo(IP_V6_BINARY_ADD);
	}

	public void setIP_V6_BINARY_ADD(String IP_V6_BINARY_ADD) {
		this.IP_V6_BINARY_ADD = IP_V6_BINARY_ADD;
	}

	public String getIP_TEXT_ADD() {
		return Utiles.esNulo(IP_TEXT_ADD);
	}

	public void setIP_TEXT_ADD(String IP_TEXT_ADD) {
		this.IP_TEXT_ADD = IP_TEXT_ADD;
	}

	public long getPORT_NUMBER() {
		return PORT_NUMBER;
	}

	public void setPORT_NUMBER(long PORT_NUMBER) {
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_IP_PORT_ID = r.getLong("INPUT_FIELD_IP_PORT_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			IP_V4_BINARY_ADD = r.getString("IP_V4_BINARY_ADD");
			IP_V6_BINARY_ADD = r.getString("IP_V6_BINARY_ADD");
			IP_TEXT_ADD = r.getString("IP_TEXT_ADD");
			PORT_NUMBER = r.getLong("PORT_NUMBER");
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
			if (jsonData.has("INPUT_FIELD_IP_PORT_ID")) {
				INPUT_FIELD_IP_PORT_ID = jsonData.getLong("INPUT_FIELD_IP_PORT_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("IP_V4_BINARY_ADD")) {
				IP_V4_BINARY_ADD = jsonData.getString("IP_V4_BINARY_ADD");
			}

			if (jsonData.has("IP_V6_BINARY_ADD")) {
				IP_V6_BINARY_ADD = jsonData.getString("IP_V6_BINARY_ADD");
			}

			if (jsonData.has("IP_TEXT_ADD")) {
				IP_TEXT_ADD = jsonData.getString("IP_TEXT_ADD");
			}

			if (jsonData.has("PORT_NUMBER")) {
				PORT_NUMBER = jsonData.getLong("PORT_NUMBER");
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

		String[] var = { "INPUT_FIELD_IP_PORT_ID" };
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
				+ " ( INPUT_FIELD_TYPE_ID, IP_V4_BINARY_ADD, IP_V6_BINARY_ADD, IP_TEXT_ADD, PORT_NUMBER ) Values ( :INPUT_FIELD_TYPE_ID, :IP_V4_BINARY_ADD, :IP_V6_BINARY_ADD, :IP_TEXT_ADD, :PORT_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_IP_PORT_ID, INPUT_FIELD_TYPE_ID, IP_V4_BINARY_ADD, IP_V6_BINARY_ADD, IP_TEXT_ADD, PORT_NUMBER ) Values ( :INPUT_FIELD_IP_PORT_ID, :INPUT_FIELD_TYPE_ID, :IP_V4_BINARY_ADD, :IP_V6_BINARY_ADD, :IP_TEXT_ADD, :PORT_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_IP_PORT_ID=:INPUT_FIELD_IP_PORT_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_IP_PORT_ID=:INPUT_FIELD_IP_PORT_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INPUT_FIELD_IP_PORT_ID=:INPUT_FIELD_IP_PORT_ID,"
				+ ALIAS + ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS
				+ ".IP_V4_BINARY_ADD= :IP_V4_BINARY_ADD ," + ALIAS + ".IP_V6_BINARY_ADD= :IP_V6_BINARY_ADD ," + ALIAS
				+ ".IP_TEXT_ADD= :IP_TEXT_ADD ," + ALIAS + ".PORT_NUMBER= :PORT_NUMBER " + " where " + ALIAS
				+ ".INPUT_FIELD_IP_PORT_ID=:INPUT_FIELD_IP_PORT_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldIpPortBean
	 */
	public InputFieldIpPortBean toBean() throws RdhiDAOException {
		try {
			InputFieldIpPortBean obj = new InputFieldIpPortBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
