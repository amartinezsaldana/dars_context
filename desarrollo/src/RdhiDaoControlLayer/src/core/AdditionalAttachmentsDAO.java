// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.AdditionalAttachmentsBean;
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

public class AdditionalAttachmentsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "ADDITIONAL_ATTACHMENTS";
	public static final String ALIAS = "additional_attachments";

	public static final String PRIMARY_KEY_COLUMN_NAME = "ADDITIONAL_ATTACHMENT_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long ADDITIONAL_ATTACHMENT_ID;
	private String ADDITIONAL_ATTACHMENT_PATH;
	private String ADDITIONAL_ATTACHMENT_FILENAME;

	public AdditionalAttachmentsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AdditionalAttachmentsDAO(String dbConnection) {
		super(dbConnection);
	}

	public AdditionalAttachmentsDAO(String dbConnection, long ADDITIONAL_ATTACHMENT_ID) {
		super(dbConnection);
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public AdditionalAttachmentsDAO(String dbConnection, long ADDITIONAL_ATTACHMENT_ID,
			String ADDITIONAL_ATTACHMENT_PATH, String ADDITIONAL_ATTACHMENT_FILENAME) {
		super(dbConnection);
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public long getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(long ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getADDITIONAL_ATTACHMENT_PATH() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_PATH);
	}

	public void setADDITIONAL_ATTACHMENT_PATH(String ADDITIONAL_ATTACHMENT_PATH) {
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
	}

	public String getADDITIONAL_ATTACHMENT_FILENAME() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_FILENAME);
	}

	public void setADDITIONAL_ATTACHMENT_FILENAME(String ADDITIONAL_ATTACHMENT_FILENAME) {
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ADDITIONAL_ATTACHMENT_ID = r.getLong("ADDITIONAL_ATTACHMENT_ID");
			ADDITIONAL_ATTACHMENT_PATH = r.getString("ADDITIONAL_ATTACHMENT_PATH");
			ADDITIONAL_ATTACHMENT_FILENAME = r.getString("ADDITIONAL_ATTACHMENT_FILENAME");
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
			if (jsonData.has("ADDITIONAL_ATTACHMENT_ID")) {
				ADDITIONAL_ATTACHMENT_ID = jsonData.getLong("ADDITIONAL_ATTACHMENT_ID");
			}

			if (jsonData.has("ADDITIONAL_ATTACHMENT_PATH")) {
				ADDITIONAL_ATTACHMENT_PATH = jsonData.getString("ADDITIONAL_ATTACHMENT_PATH");
			}

			if (jsonData.has("ADDITIONAL_ATTACHMENT_FILENAME")) {
				ADDITIONAL_ATTACHMENT_FILENAME = jsonData.getString("ADDITIONAL_ATTACHMENT_FILENAME");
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

		String[] var = { "ADDITIONAL_ATTACHMENT_ID" };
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
				+ " ( ADDITIONAL_ATTACHMENT_PATH, ADDITIONAL_ATTACHMENT_FILENAME ) Values ( :ADDITIONAL_ATTACHMENT_PATH, :ADDITIONAL_ATTACHMENT_FILENAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( ADDITIONAL_ATTACHMENT_ID, ADDITIONAL_ATTACHMENT_PATH, ADDITIONAL_ATTACHMENT_FILENAME ) Values ( :ADDITIONAL_ATTACHMENT_ID, :ADDITIONAL_ATTACHMENT_PATH, :ADDITIONAL_ATTACHMENT_FILENAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where ADDITIONAL_ATTACHMENT_ID=:ADDITIONAL_ATTACHMENT_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID=:ADDITIONAL_ATTACHMENT_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID=:ADDITIONAL_ATTACHMENT_ID," + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_PATH= :ADDITIONAL_ATTACHMENT_PATH ," + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_FILENAME= :ADDITIONAL_ATTACHMENT_FILENAME " + " where " + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID=:ADDITIONAL_ATTACHMENT_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AdditionalAttachmentsBean
	 */
	public AdditionalAttachmentsBean toBean() throws RdhiDAOException {
		try {
			AdditionalAttachmentsBean obj = new AdditionalAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
