// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc014InFieldIpPortBean;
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

public class Lc014InFieldIpPortDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC014_IN_FIELD_IP_PORT";
	public static final String ALIAS = "lc014_in_field_ip_port";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC014_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC014_LC019_ID;
	private String LC014_IP_V4_BINARY_ADD;
	private String LC014_IP_V6_BINARY_ADD;
	private String LC014_IP_TEXT_ADD;
	private long LC014_PORT_NUMBER;
	private long LC014_LC020_ID;

	public Lc014InFieldIpPortDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc014InFieldIpPortDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc014InFieldIpPortDAO(String dbConnection, long LC014_LC019_ID, long LC014_LC020_ID) {
		super(dbConnection);
		this.LC014_LC019_ID = LC014_LC019_ID;
		this.LC014_LC020_ID = LC014_LC020_ID;
	}

	public Lc014InFieldIpPortDAO(String dbConnection, long LC014_LC019_ID, String LC014_IP_V4_BINARY_ADD,
			String LC014_IP_V6_BINARY_ADD, String LC014_IP_TEXT_ADD, long LC014_PORT_NUMBER, long LC014_LC020_ID) {
		super(dbConnection);
		this.LC014_LC019_ID = LC014_LC019_ID;
		this.LC014_IP_V4_BINARY_ADD = LC014_IP_V4_BINARY_ADD;
		this.LC014_IP_V6_BINARY_ADD = LC014_IP_V6_BINARY_ADD;
		this.LC014_IP_TEXT_ADD = LC014_IP_TEXT_ADD;
		this.LC014_PORT_NUMBER = LC014_PORT_NUMBER;
		this.LC014_LC020_ID = LC014_LC020_ID;
	}

	public long getLC014_LC019_ID() {
		return LC014_LC019_ID;
	}

	public void setLC014_LC019_ID(long LC014_LC019_ID) {
		this.LC014_LC019_ID = LC014_LC019_ID;
	}

	public String getLC014_IP_V4_BINARY_ADD() {
		return Utiles.esNulo(LC014_IP_V4_BINARY_ADD);
	}

	public void setLC014_IP_V4_BINARY_ADD(String LC014_IP_V4_BINARY_ADD) {
		this.LC014_IP_V4_BINARY_ADD = LC014_IP_V4_BINARY_ADD;
	}

	public String getLC014_IP_V6_BINARY_ADD() {
		return Utiles.esNulo(LC014_IP_V6_BINARY_ADD);
	}

	public void setLC014_IP_V6_BINARY_ADD(String LC014_IP_V6_BINARY_ADD) {
		this.LC014_IP_V6_BINARY_ADD = LC014_IP_V6_BINARY_ADD;
	}

	public String getLC014_IP_TEXT_ADD() {
		return Utiles.esNulo(LC014_IP_TEXT_ADD);
	}

	public void setLC014_IP_TEXT_ADD(String LC014_IP_TEXT_ADD) {
		this.LC014_IP_TEXT_ADD = LC014_IP_TEXT_ADD;
	}

	public long getLC014_PORT_NUMBER() {
		return LC014_PORT_NUMBER;
	}

	public void setLC014_PORT_NUMBER(long LC014_PORT_NUMBER) {
		this.LC014_PORT_NUMBER = LC014_PORT_NUMBER;
	}

	public long getLC014_LC020_ID() {
		return LC014_LC020_ID;
	}

	public void setLC014_LC020_ID(long LC014_LC020_ID) {
		this.LC014_LC020_ID = LC014_LC020_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC014_LC019_ID = r.getLong("LC014_LC019_ID");
			LC014_IP_V4_BINARY_ADD = r.getString("LC014_IP_V4_BINARY_ADD");
			LC014_IP_V6_BINARY_ADD = r.getString("LC014_IP_V6_BINARY_ADD");
			LC014_IP_TEXT_ADD = r.getString("LC014_IP_TEXT_ADD");
			LC014_PORT_NUMBER = r.getLong("LC014_PORT_NUMBER");
			LC014_LC020_ID = r.getLong("LC014_LC020_ID");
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
			if (jsonData.has("LC014_LC019_ID")) {
				LC014_LC019_ID = jsonData.getLong("LC014_LC019_ID");
			}

			if (jsonData.has("LC014_IP_V4_BINARY_ADD")) {
				LC014_IP_V4_BINARY_ADD = jsonData.getString("LC014_IP_V4_BINARY_ADD");
			}

			if (jsonData.has("LC014_IP_V6_BINARY_ADD")) {
				LC014_IP_V6_BINARY_ADD = jsonData.getString("LC014_IP_V6_BINARY_ADD");
			}

			if (jsonData.has("LC014_IP_TEXT_ADD")) {
				LC014_IP_TEXT_ADD = jsonData.getString("LC014_IP_TEXT_ADD");
			}

			if (jsonData.has("LC014_PORT_NUMBER")) {
				LC014_PORT_NUMBER = jsonData.getLong("LC014_PORT_NUMBER");
			}

			if (jsonData.has("LC014_LC020_ID")) {
				LC014_LC020_ID = jsonData.getLong("LC014_LC020_ID");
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

		String[] var = { "LC014_LC019_ID" };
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
				+ " ( LC014_IP_V4_BINARY_ADD, LC014_IP_V6_BINARY_ADD, LC014_IP_TEXT_ADD, LC014_PORT_NUMBER, LC014_LC020_ID ) Values ( :LC014_IP_V4_BINARY_ADD, :LC014_IP_V6_BINARY_ADD, :LC014_IP_TEXT_ADD, :LC014_PORT_NUMBER, :LC014_LC020_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC014_LC019_ID, LC014_IP_V4_BINARY_ADD, LC014_IP_V6_BINARY_ADD, LC014_IP_TEXT_ADD, LC014_PORT_NUMBER, LC014_LC020_ID ) Values ( :LC014_LC019_ID, :LC014_IP_V4_BINARY_ADD, :LC014_IP_V6_BINARY_ADD, :LC014_IP_TEXT_ADD, :LC014_PORT_NUMBER, :LC014_LC020_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC014_LC019_ID=:LC014_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC014_LC019_ID=:LC014_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC014_LC019_ID=:LC014_LC019_ID," + ALIAS
				+ ".LC014_IP_V4_BINARY_ADD= :LC014_IP_V4_BINARY_ADD ," + ALIAS
				+ ".LC014_IP_V6_BINARY_ADD= :LC014_IP_V6_BINARY_ADD ," + ALIAS
				+ ".LC014_IP_TEXT_ADD= :LC014_IP_TEXT_ADD ," + ALIAS + ".LC014_PORT_NUMBER= :LC014_PORT_NUMBER ,"
				+ ALIAS + ".LC014_LC020_ID= :LC014_LC020_ID " + " where " + ALIAS + ".LC014_LC019_ID=:LC014_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc014InFieldIpPortBean
	 */
	public Lc014InFieldIpPortBean toBean() throws RdhiDAOException {
		try {
			Lc014InFieldIpPortBean obj = new Lc014InFieldIpPortBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
