// Generated 29-may-2019 9:02:57 by Hibernate Tools 3.5.0.Final
package hibernateLecRspDaos;

import hibernateLecRspBeans.Lc028ResponseErrorInfoBean;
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

public class Lc028ResponseErrorInfoDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC028_RESPONSE_ERROR_INFO";
	public static final String ALIAS = "lc028_response_error_info";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC0028_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC0028_ID;
	private long LC0028_LC025_ID;
	private String LC028_ERROR_INFO;
	private String LC028_ERROR_CONTACT_INFO;

	public Lc028ResponseErrorInfoDAO() {
		super(DBConstants.DB_CONNECTION_LEC_RSP);
	}

	public Lc028ResponseErrorInfoDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc028ResponseErrorInfoDAO(String dbConnection, long LC0028_ID, long LC0028_LC025_ID) {
		super(dbConnection);
		this.LC0028_ID = LC0028_ID;
		this.LC0028_LC025_ID = LC0028_LC025_ID;
	}

	public Lc028ResponseErrorInfoDAO(String dbConnection, long LC0028_ID, long LC0028_LC025_ID, String LC028_ERROR_INFO,
			String LC028_ERROR_CONTACT_INFO) {
		super(dbConnection);
		this.LC0028_ID = LC0028_ID;
		this.LC0028_LC025_ID = LC0028_LC025_ID;
		this.LC028_ERROR_INFO = LC028_ERROR_INFO;
		this.LC028_ERROR_CONTACT_INFO = LC028_ERROR_CONTACT_INFO;
	}

	public long getLC0028_ID() {
		return LC0028_ID;
	}

	public void setLC0028_ID(long LC0028_ID) {
		this.LC0028_ID = LC0028_ID;
	}

	public long getLC0028_LC025_ID() {
		return LC0028_LC025_ID;
	}

	public void setLC0028_LC025_ID(long LC0028_LC025_ID) {
		this.LC0028_LC025_ID = LC0028_LC025_ID;
	}

	public String getLC028_ERROR_INFO() {
		return Utiles.esNulo(LC028_ERROR_INFO);
	}

	public void setLC028_ERROR_INFO(String LC028_ERROR_INFO) {
		this.LC028_ERROR_INFO = LC028_ERROR_INFO;
	}

	public String getLC028_ERROR_CONTACT_INFO() {
		return Utiles.esNulo(LC028_ERROR_CONTACT_INFO);
	}

	public void setLC028_ERROR_CONTACT_INFO(String LC028_ERROR_CONTACT_INFO) {
		this.LC028_ERROR_CONTACT_INFO = LC028_ERROR_CONTACT_INFO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC0028_ID = r.getLong("LC0028_ID");
			LC0028_LC025_ID = r.getLong("LC0028_LC025_ID");
			LC028_ERROR_INFO = r.getString("LC028_ERROR_INFO");
			LC028_ERROR_CONTACT_INFO = r.getString("LC028_ERROR_CONTACT_INFO");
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
			if (jsonData.has("LC0028_ID")) {
				LC0028_ID = jsonData.getLong("LC0028_ID");
			}

			if (jsonData.has("LC0028_LC025_ID")) {
				LC0028_LC025_ID = jsonData.getLong("LC0028_LC025_ID");
			}

			if (jsonData.has("LC028_ERROR_INFO")) {
				LC028_ERROR_INFO = jsonData.getString("LC028_ERROR_INFO");
			}

			if (jsonData.has("LC028_ERROR_CONTACT_INFO")) {
				LC028_ERROR_CONTACT_INFO = jsonData.getString("LC028_ERROR_CONTACT_INFO");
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

		String[] var = { "LC0028_ID" };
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
				+ " ( LC0028_LC025_ID, LC028_ERROR_INFO, LC028_ERROR_CONTACT_INFO ) Values ( :LC0028_LC025_ID, :LC028_ERROR_INFO, :LC028_ERROR_CONTACT_INFO )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC0028_ID, LC0028_LC025_ID, LC028_ERROR_INFO, LC028_ERROR_CONTACT_INFO ) Values ( :LC0028_ID, :LC0028_LC025_ID, :LC028_ERROR_INFO, :LC028_ERROR_CONTACT_INFO )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC0028_ID=:LC0028_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC0028_ID=:LC0028_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC0028_ID=:LC0028_ID," + ALIAS
				+ ".LC0028_LC025_ID= :LC0028_LC025_ID ," + ALIAS + ".LC028_ERROR_INFO= :LC028_ERROR_INFO ," + ALIAS
				+ ".LC028_ERROR_CONTACT_INFO= :LC028_ERROR_CONTACT_INFO " + " where " + ALIAS
				+ ".LC0028_ID=:LC0028_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc028ResponseErrorInfoBean
	 */
	public Lc028ResponseErrorInfoBean toBean() throws RdhiDAOException {
		try {
			Lc028ResponseErrorInfoBean obj = new Lc028ResponseErrorInfoBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
