// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.FilesWithAckBean;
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

public class FilesWithAckDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "FILES_WITH_ACK";
	public static final String ALIAS = "files_with_ack";

	public static final String PRIMARY_KEY_COLUMN_NAME = "FILENAME_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long FILENAME_ID;
	private String FILENAME;

	public FilesWithAckDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public FilesWithAckDAO(String dbConnection) {
		super(dbConnection);
	}

	public FilesWithAckDAO(String dbConnection, long FILENAME_ID, String FILENAME) {
		super(dbConnection);
		this.FILENAME_ID = FILENAME_ID;
		this.FILENAME = FILENAME;
	}

	public long getFILENAME_ID() {
		return FILENAME_ID;
	}

	public void setFILENAME_ID(long FILENAME_ID) {
		this.FILENAME_ID = FILENAME_ID;
	}

	public String getFILENAME() {
		return Utiles.esNulo(FILENAME);
	}

	public void setFILENAME(String FILENAME) {
		this.FILENAME = FILENAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FILENAME_ID = r.getLong("FILENAME_ID");
			FILENAME = r.getString("FILENAME");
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
			if (jsonData.has("FILENAME_ID")) {
				FILENAME_ID = jsonData.getLong("FILENAME_ID");
			}

			if (jsonData.has("FILENAME")) {
				FILENAME = jsonData.getString("FILENAME");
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

		String[] var = { "FILENAME_ID" };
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
		insert = "Insert into " + TABLA + " ( FILENAME ) Values ( :FILENAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( FILENAME_ID, FILENAME ) Values ( :FILENAME_ID, :FILENAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where FILENAME_ID=:FILENAME_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".FILENAME_ID=:FILENAME_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".FILENAME_ID=:FILENAME_ID," + ALIAS
				+ ".FILENAME= :FILENAME " + " where " + ALIAS + ".FILENAME_ID=:FILENAME_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return FilesWithAckBean
	 */
	public FilesWithAckBean toBean() throws RdhiDAOException {
		try {
			FilesWithAckBean obj = new FilesWithAckBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
