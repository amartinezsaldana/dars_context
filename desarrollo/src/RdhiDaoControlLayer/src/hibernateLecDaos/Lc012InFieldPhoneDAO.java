// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc012InFieldPhoneBean;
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

public class Lc012InFieldPhoneDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC012_IN_FIELD_PHONE";
	public static final String ALIAS = "lc012_in_field_phone";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC012_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC012_LC019_ID;
	private long LC012_COUNTRY_ID;
	private String LC012_PHONE_NUMBER;

	public Lc012InFieldPhoneDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc012InFieldPhoneDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc012InFieldPhoneDAO(String dbConnection, long LC012_LC019_ID, long LC012_COUNTRY_ID) {
		super(dbConnection);
		this.LC012_LC019_ID = LC012_LC019_ID;
		this.LC012_COUNTRY_ID = LC012_COUNTRY_ID;
	}

	public Lc012InFieldPhoneDAO(String dbConnection, long LC012_LC019_ID, long LC012_COUNTRY_ID,
			String LC012_PHONE_NUMBER) {
		super(dbConnection);
		this.LC012_LC019_ID = LC012_LC019_ID;
		this.LC012_COUNTRY_ID = LC012_COUNTRY_ID;
		this.LC012_PHONE_NUMBER = LC012_PHONE_NUMBER;
	}

	public long getLC012_LC019_ID() {
		return LC012_LC019_ID;
	}

	public void setLC012_LC019_ID(long LC012_LC019_ID) {
		this.LC012_LC019_ID = LC012_LC019_ID;
	}

	public long getLC012_COUNTRY_ID() {
		return LC012_COUNTRY_ID;
	}

	public void setLC012_COUNTRY_ID(long LC012_COUNTRY_ID) {
		this.LC012_COUNTRY_ID = LC012_COUNTRY_ID;
	}

	public String getLC012_PHONE_NUMBER() {
		return Utiles.esNulo(LC012_PHONE_NUMBER);
	}

	public void setLC012_PHONE_NUMBER(String LC012_PHONE_NUMBER) {
		this.LC012_PHONE_NUMBER = LC012_PHONE_NUMBER;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC012_LC019_ID = r.getLong("LC012_LC019_ID");
			LC012_COUNTRY_ID = r.getLong("LC012_COUNTRY_ID");
			LC012_PHONE_NUMBER = r.getString("LC012_PHONE_NUMBER");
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
			if (jsonData.has("LC012_LC019_ID")) {
				LC012_LC019_ID = jsonData.getLong("LC012_LC019_ID");
			}

			if (jsonData.has("LC012_COUNTRY_ID")) {
				LC012_COUNTRY_ID = jsonData.getLong("LC012_COUNTRY_ID");
			}

			if (jsonData.has("LC012_PHONE_NUMBER")) {
				LC012_PHONE_NUMBER = jsonData.getString("LC012_PHONE_NUMBER");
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

		String[] var = { "LC012_LC019_ID" };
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
				+ " ( LC012_COUNTRY_ID, LC012_PHONE_NUMBER ) Values ( :LC012_COUNTRY_ID, :LC012_PHONE_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC012_LC019_ID, LC012_COUNTRY_ID, LC012_PHONE_NUMBER ) Values ( :LC012_LC019_ID, :LC012_COUNTRY_ID, :LC012_PHONE_NUMBER )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC012_LC019_ID=:LC012_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC012_LC019_ID=:LC012_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC012_LC019_ID=:LC012_LC019_ID," + ALIAS
				+ ".LC012_COUNTRY_ID= :LC012_COUNTRY_ID ," + ALIAS + ".LC012_PHONE_NUMBER= :LC012_PHONE_NUMBER "
				+ " where " + ALIAS + ".LC012_LC019_ID=:LC012_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc012InFieldPhoneBean
	 */
	public Lc012InFieldPhoneBean toBean() throws RdhiDAOException {
		try {
			Lc012InFieldPhoneBean obj = new Lc012InFieldPhoneBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
