// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc016InFieldNumSerieBean;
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

public class Lc016InFieldNumSerieDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC016_IN_FIELD_NUM_SERIE";
	public static final String ALIAS = "lc016_in_field_num_serie";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC016_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC016_LC019_ID;
	private String LC016_DEVICE_ID_TYPE;
	private String LC016_PHONE_DEVICE_ID;
	private String LC016_SUBSCRIBER_ID;
	private String LC016_NATIONAL_PHONE_DEVICE;

	public Lc016InFieldNumSerieDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc016InFieldNumSerieDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc016InFieldNumSerieDAO(String dbConnection, long LC016_LC019_ID, String LC016_PHONE_DEVICE_ID) {
		super(dbConnection);
		this.LC016_LC019_ID = LC016_LC019_ID;
		this.LC016_PHONE_DEVICE_ID = LC016_PHONE_DEVICE_ID;
	}

	public Lc016InFieldNumSerieDAO(String dbConnection, long LC016_LC019_ID, String LC016_DEVICE_ID_TYPE,
			String LC016_PHONE_DEVICE_ID, String LC016_SUBSCRIBER_ID, String LC016_NATIONAL_PHONE_DEVICE) {
		super(dbConnection);
		this.LC016_LC019_ID = LC016_LC019_ID;
		this.LC016_DEVICE_ID_TYPE = LC016_DEVICE_ID_TYPE;
		this.LC016_PHONE_DEVICE_ID = LC016_PHONE_DEVICE_ID;
		this.LC016_SUBSCRIBER_ID = LC016_SUBSCRIBER_ID;
		this.LC016_NATIONAL_PHONE_DEVICE = LC016_NATIONAL_PHONE_DEVICE;
	}

	public long getLC016_LC019_ID() {
		return LC016_LC019_ID;
	}

	public void setLC016_LC019_ID(long LC016_LC019_ID) {
		this.LC016_LC019_ID = LC016_LC019_ID;
	}

	public String getLC016_DEVICE_ID_TYPE() {
		return Utiles.esNulo(LC016_DEVICE_ID_TYPE);
	}

	public void setLC016_DEVICE_ID_TYPE(String LC016_DEVICE_ID_TYPE) {
		this.LC016_DEVICE_ID_TYPE = LC016_DEVICE_ID_TYPE;
	}

	public String getLC016_PHONE_DEVICE_ID() {
		return Utiles.esNulo(LC016_PHONE_DEVICE_ID);
	}

	public void setLC016_PHONE_DEVICE_ID(String LC016_PHONE_DEVICE_ID) {
		this.LC016_PHONE_DEVICE_ID = LC016_PHONE_DEVICE_ID;
	}

	public String getLC016_SUBSCRIBER_ID() {
		return Utiles.esNulo(LC016_SUBSCRIBER_ID);
	}

	public void setLC016_SUBSCRIBER_ID(String LC016_SUBSCRIBER_ID) {
		this.LC016_SUBSCRIBER_ID = LC016_SUBSCRIBER_ID;
	}

	public String getLC016_NATIONAL_PHONE_DEVICE() {
		return Utiles.esNulo(LC016_NATIONAL_PHONE_DEVICE);
	}

	public void setLC016_NATIONAL_PHONE_DEVICE(String LC016_NATIONAL_PHONE_DEVICE) {
		this.LC016_NATIONAL_PHONE_DEVICE = LC016_NATIONAL_PHONE_DEVICE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC016_LC019_ID = r.getLong("LC016_LC019_ID");
			LC016_DEVICE_ID_TYPE = r.getString("LC016_DEVICE_ID_TYPE");
			LC016_PHONE_DEVICE_ID = r.getString("LC016_PHONE_DEVICE_ID");
			LC016_SUBSCRIBER_ID = r.getString("LC016_SUBSCRIBER_ID");
			LC016_NATIONAL_PHONE_DEVICE = r.getString("LC016_NATIONAL_PHONE_DEVICE");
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
			if (jsonData.has("LC016_LC019_ID")) {
				LC016_LC019_ID = jsonData.getLong("LC016_LC019_ID");
			}

			if (jsonData.has("LC016_DEVICE_ID_TYPE")) {
				LC016_DEVICE_ID_TYPE = jsonData.getString("LC016_DEVICE_ID_TYPE");
			}

			if (jsonData.has("LC016_PHONE_DEVICE_ID")) {
				LC016_PHONE_DEVICE_ID = jsonData.getString("LC016_PHONE_DEVICE_ID");
			}

			if (jsonData.has("LC016_SUBSCRIBER_ID")) {
				LC016_SUBSCRIBER_ID = jsonData.getString("LC016_SUBSCRIBER_ID");
			}

			if (jsonData.has("LC016_NATIONAL_PHONE_DEVICE")) {
				LC016_NATIONAL_PHONE_DEVICE = jsonData.getString("LC016_NATIONAL_PHONE_DEVICE");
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

		String[] var = { "LC016_LC019_ID" };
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
				+ " ( LC016_DEVICE_ID_TYPE, LC016_PHONE_DEVICE_ID, LC016_SUBSCRIBER_ID, LC016_NATIONAL_PHONE_DEVICE ) Values ( :LC016_DEVICE_ID_TYPE, :LC016_PHONE_DEVICE_ID, :LC016_SUBSCRIBER_ID, :LC016_NATIONAL_PHONE_DEVICE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC016_LC019_ID, LC016_DEVICE_ID_TYPE, LC016_PHONE_DEVICE_ID, LC016_SUBSCRIBER_ID, LC016_NATIONAL_PHONE_DEVICE ) Values ( :LC016_LC019_ID, :LC016_DEVICE_ID_TYPE, :LC016_PHONE_DEVICE_ID, :LC016_SUBSCRIBER_ID, :LC016_NATIONAL_PHONE_DEVICE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC016_LC019_ID=:LC016_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC016_LC019_ID=:LC016_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC016_LC019_ID=:LC016_LC019_ID," + ALIAS
				+ ".LC016_DEVICE_ID_TYPE= :LC016_DEVICE_ID_TYPE ," + ALIAS
				+ ".LC016_PHONE_DEVICE_ID= :LC016_PHONE_DEVICE_ID ," + ALIAS
				+ ".LC016_SUBSCRIBER_ID= :LC016_SUBSCRIBER_ID ," + ALIAS
				+ ".LC016_NATIONAL_PHONE_DEVICE= :LC016_NATIONAL_PHONE_DEVICE " + " where " + ALIAS
				+ ".LC016_LC019_ID=:LC016_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc016InFieldNumSerieBean
	 */
	public Lc016InFieldNumSerieBean toBean() throws RdhiDAOException {
		try {
			Lc016InFieldNumSerieBean obj = new Lc016InFieldNumSerieBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
