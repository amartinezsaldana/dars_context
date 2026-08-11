// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc017InFieldCoordinatesBean;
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

public class Lc017InFieldCoordinatesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC017_IN_FIELD_COORDINATES";
	public static final String ALIAS = "lc017_in_field_coordinates";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC017_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC017_LC019_ID;
	private String LC017_LATITUDE;
	private String LC017_LONGITUDE;
	private String LC017_MAP_DATUM;
	private String LC017_AZIMUTH;

	public Lc017InFieldCoordinatesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc017InFieldCoordinatesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc017InFieldCoordinatesDAO(String dbConnection, long LC017_LC019_ID) {
		super(dbConnection);
		this.LC017_LC019_ID = LC017_LC019_ID;
	}

	public Lc017InFieldCoordinatesDAO(String dbConnection, long LC017_LC019_ID, String LC017_LATITUDE,
			String LC017_LONGITUDE, String LC017_MAP_DATUM, String LC017_AZIMUTH) {
		super(dbConnection);
		this.LC017_LC019_ID = LC017_LC019_ID;
		this.LC017_LATITUDE = LC017_LATITUDE;
		this.LC017_LONGITUDE = LC017_LONGITUDE;
		this.LC017_MAP_DATUM = LC017_MAP_DATUM;
		this.LC017_AZIMUTH = LC017_AZIMUTH;
	}

	public long getLC017_LC019_ID() {
		return LC017_LC019_ID;
	}

	public void setLC017_LC019_ID(long LC017_LC019_ID) {
		this.LC017_LC019_ID = LC017_LC019_ID;
	}

	public String getLC017_LATITUDE() {
		return Utiles.esNulo(LC017_LATITUDE);
	}

	public void setLC017_LATITUDE(String LC017_LATITUDE) {
		this.LC017_LATITUDE = LC017_LATITUDE;
	}

	public String getLC017_LONGITUDE() {
		return Utiles.esNulo(LC017_LONGITUDE);
	}

	public void setLC017_LONGITUDE(String LC017_LONGITUDE) {
		this.LC017_LONGITUDE = LC017_LONGITUDE;
	}

	public String getLC017_MAP_DATUM() {
		return Utiles.esNulo(LC017_MAP_DATUM);
	}

	public void setLC017_MAP_DATUM(String LC017_MAP_DATUM) {
		this.LC017_MAP_DATUM = LC017_MAP_DATUM;
	}

	public String getLC017_AZIMUTH() {
		return Utiles.esNulo(LC017_AZIMUTH);
	}

	public void setLC017_AZIMUTH(String LC017_AZIMUTH) {
		this.LC017_AZIMUTH = LC017_AZIMUTH;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC017_LC019_ID = r.getLong("LC017_LC019_ID");
			LC017_LATITUDE = r.getString("LC017_LATITUDE");
			LC017_LONGITUDE = r.getString("LC017_LONGITUDE");
			LC017_MAP_DATUM = r.getString("LC017_MAP_DATUM");
			LC017_AZIMUTH = r.getString("LC017_AZIMUTH");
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
			if (jsonData.has("LC017_LC019_ID")) {
				LC017_LC019_ID = jsonData.getLong("LC017_LC019_ID");
			}

			if (jsonData.has("LC017_LATITUDE")) {
				LC017_LATITUDE = jsonData.getString("LC017_LATITUDE");
			}

			if (jsonData.has("LC017_LONGITUDE")) {
				LC017_LONGITUDE = jsonData.getString("LC017_LONGITUDE");
			}

			if (jsonData.has("LC017_MAP_DATUM")) {
				LC017_MAP_DATUM = jsonData.getString("LC017_MAP_DATUM");
			}

			if (jsonData.has("LC017_AZIMUTH")) {
				LC017_AZIMUTH = jsonData.getString("LC017_AZIMUTH");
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

		String[] var = { "LC017_LC019_ID" };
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
				+ " ( LC017_LATITUDE, LC017_LONGITUDE, LC017_MAP_DATUM, LC017_AZIMUTH ) Values ( :LC017_LATITUDE, :LC017_LONGITUDE, :LC017_MAP_DATUM, :LC017_AZIMUTH )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC017_LC019_ID, LC017_LATITUDE, LC017_LONGITUDE, LC017_MAP_DATUM, LC017_AZIMUTH ) Values ( :LC017_LC019_ID, :LC017_LATITUDE, :LC017_LONGITUDE, :LC017_MAP_DATUM, :LC017_AZIMUTH )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC017_LC019_ID=:LC017_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC017_LC019_ID=:LC017_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC017_LC019_ID=:LC017_LC019_ID," + ALIAS
				+ ".LC017_LATITUDE= :LC017_LATITUDE ," + ALIAS + ".LC017_LONGITUDE= :LC017_LONGITUDE ," + ALIAS
				+ ".LC017_MAP_DATUM= :LC017_MAP_DATUM ," + ALIAS + ".LC017_AZIMUTH= :LC017_AZIMUTH " + " where " + ALIAS
				+ ".LC017_LC019_ID=:LC017_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc017InFieldCoordinatesBean
	 */
	public Lc017InFieldCoordinatesBean toBean() throws RdhiDAOException {
		try {
			Lc017InFieldCoordinatesBean obj = new Lc017InFieldCoordinatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
