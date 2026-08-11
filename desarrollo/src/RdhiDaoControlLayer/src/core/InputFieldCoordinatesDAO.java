// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldCoordinatesBean;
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

public class InputFieldCoordinatesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_COORDINATES";
	public static final String ALIAS = "input_field_coordinates";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_COORD_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_COORD_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String LATITUDE;
	private String LONGITUDE;
	private String MAP_DATUM;
	private String AZIMUTH;

	public InputFieldCoordinatesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldCoordinatesDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldCoordinatesDAO(String dbConnection, long INPUT_FIELD_COORD_ID, long INPUT_FIELD_TYPE_ID) {
		super(dbConnection);
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldCoordinatesDAO(String dbConnection, long INPUT_FIELD_COORD_ID, long INPUT_FIELD_TYPE_ID,
			String LATITUDE, String LONGITUDE, String MAP_DATUM, String AZIMUTH) {
		super(dbConnection);
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.LATITUDE = LATITUDE;
		this.LONGITUDE = LONGITUDE;
		this.MAP_DATUM = MAP_DATUM;
		this.AZIMUTH = AZIMUTH;
	}

	public long getINPUT_FIELD_COORD_ID() {
		return INPUT_FIELD_COORD_ID;
	}

	public void setINPUT_FIELD_COORD_ID(long INPUT_FIELD_COORD_ID) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getLATITUDE() {
		return Utiles.esNulo(LATITUDE);
	}

	public void setLATITUDE(String LATITUDE) {
		this.LATITUDE = LATITUDE;
	}

	public String getLONGITUDE() {
		return Utiles.esNulo(LONGITUDE);
	}

	public void setLONGITUDE(String LONGITUDE) {
		this.LONGITUDE = LONGITUDE;
	}

	public String getMAP_DATUM() {
		return Utiles.esNulo(MAP_DATUM);
	}

	public void setMAP_DATUM(String MAP_DATUM) {
		this.MAP_DATUM = MAP_DATUM;
	}

	public String getAZIMUTH() {
		return Utiles.esNulo(AZIMUTH);
	}

	public void setAZIMUTH(String AZIMUTH) {
		this.AZIMUTH = AZIMUTH;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_COORD_ID = r.getLong("INPUT_FIELD_COORD_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			LATITUDE = r.getString("LATITUDE");
			LONGITUDE = r.getString("LONGITUDE");
			MAP_DATUM = r.getString("MAP_DATUM");
			AZIMUTH = r.getString("AZIMUTH");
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
			if (jsonData.has("INPUT_FIELD_COORD_ID")) {
				INPUT_FIELD_COORD_ID = jsonData.getLong("INPUT_FIELD_COORD_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("LATITUDE")) {
				LATITUDE = jsonData.getString("LATITUDE");
			}

			if (jsonData.has("LONGITUDE")) {
				LONGITUDE = jsonData.getString("LONGITUDE");
			}

			if (jsonData.has("MAP_DATUM")) {
				MAP_DATUM = jsonData.getString("MAP_DATUM");
			}

			if (jsonData.has("AZIMUTH")) {
				AZIMUTH = jsonData.getString("AZIMUTH");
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

		String[] var = { "INPUT_FIELD_COORD_ID" };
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
				+ " ( INPUT_FIELD_TYPE_ID, LATITUDE, LONGITUDE, MAP_DATUM, AZIMUTH ) Values ( :INPUT_FIELD_TYPE_ID, :LATITUDE, :LONGITUDE, :MAP_DATUM, :AZIMUTH )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_COORD_ID, INPUT_FIELD_TYPE_ID, LATITUDE, LONGITUDE, MAP_DATUM, AZIMUTH ) Values ( :INPUT_FIELD_COORD_ID, :INPUT_FIELD_TYPE_ID, :LATITUDE, :LONGITUDE, :MAP_DATUM, :AZIMUTH )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_COORD_ID=:INPUT_FIELD_COORD_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_COORD_ID=:INPUT_FIELD_COORD_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INPUT_FIELD_COORD_ID=:INPUT_FIELD_COORD_ID,"
				+ ALIAS + ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS + ".LATITUDE= :LATITUDE ," + ALIAS
				+ ".LONGITUDE= :LONGITUDE ," + ALIAS + ".MAP_DATUM= :MAP_DATUM ," + ALIAS + ".AZIMUTH= :AZIMUTH "
				+ " where " + ALIAS + ".INPUT_FIELD_COORD_ID=:INPUT_FIELD_COORD_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldCoordinatesBean
	 */
	public InputFieldCoordinatesBean toBean() throws RdhiDAOException {
		try {
			InputFieldCoordinatesBean obj = new InputFieldCoordinatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
