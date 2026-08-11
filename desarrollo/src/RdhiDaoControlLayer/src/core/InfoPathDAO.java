// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InfoPathBean;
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

public class InfoPathDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INFO_PATH";
	public static final String ALIAS = "info_path";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INFO_PATH_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INFO_PATH_ID;
	private long INFO_FTP_ID;
	private String PATH_STRING;
	private long PATH_TYPE_ID;

	public InfoPathDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InfoPathDAO(String dbConnection) {
		super(dbConnection);
	}

	public InfoPathDAO(String dbConnection, long INFO_PATH_ID, long PATH_TYPE_ID) {
		super(dbConnection);
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public InfoPathDAO(String dbConnection, long INFO_PATH_ID, long INFO_FTP_ID, String PATH_STRING,
			long PATH_TYPE_ID) {
		super(dbConnection);
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.INFO_FTP_ID = INFO_FTP_ID;
		this.PATH_STRING = PATH_STRING;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public long getINFO_PATH_ID() {
		return INFO_PATH_ID;
	}

	public void setINFO_PATH_ID(long INFO_PATH_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
	}

	public long getINFO_FTP_ID() {
		return INFO_FTP_ID;
	}

	public void setINFO_FTP_ID(long INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public String getPATH_STRING() {
		return Utiles.esNulo(PATH_STRING);
	}

	public void setPATH_STRING(String PATH_STRING) {
		this.PATH_STRING = PATH_STRING;
	}

	public long getPATH_TYPE_ID() {
		return PATH_TYPE_ID;
	}

	public void setPATH_TYPE_ID(long PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INFO_PATH_ID = r.getLong("INFO_PATH_ID");
			INFO_FTP_ID = r.getLong("INFO_FTP_ID");
			PATH_STRING = r.getString("PATH_STRING");
			PATH_TYPE_ID = r.getLong("PATH_TYPE_ID");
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
			if (jsonData.has("INFO_PATH_ID")) {
				INFO_PATH_ID = jsonData.getLong("INFO_PATH_ID");
			}

			if (jsonData.has("INFO_FTP_ID")) {
				INFO_FTP_ID = jsonData.getLong("INFO_FTP_ID");
			}

			if (jsonData.has("PATH_STRING")) {
				PATH_STRING = jsonData.getString("PATH_STRING");
			}

			if (jsonData.has("PATH_TYPE_ID")) {
				PATH_TYPE_ID = jsonData.getLong("PATH_TYPE_ID");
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

		String[] var = { "INFO_PATH_ID" };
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
				+ " ( INFO_FTP_ID, PATH_STRING, PATH_TYPE_ID ) Values ( :INFO_FTP_ID, :PATH_STRING, :PATH_TYPE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INFO_PATH_ID, INFO_FTP_ID, PATH_STRING, PATH_TYPE_ID ) Values ( :INFO_PATH_ID, :INFO_FTP_ID, :PATH_STRING, :PATH_TYPE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INFO_PATH_ID=:INFO_PATH_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INFO_PATH_ID=:INFO_PATH_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INFO_PATH_ID=:INFO_PATH_ID," + ALIAS
				+ ".INFO_FTP_ID= :INFO_FTP_ID ," + ALIAS + ".PATH_STRING= :PATH_STRING ," + ALIAS
				+ ".PATH_TYPE_ID= :PATH_TYPE_ID " + " where " + ALIAS + ".INFO_PATH_ID=:INFO_PATH_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InfoPathBean
	 */
	public InfoPathBean toBean() throws RdhiDAOException {
		try {
			InfoPathBean obj = new InfoPathBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
