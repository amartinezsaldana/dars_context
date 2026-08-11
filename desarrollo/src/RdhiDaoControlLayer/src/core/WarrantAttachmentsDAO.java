// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.WarrantAttachmentsBean;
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

public class WarrantAttachmentsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "WARRANT_ATTACHMENTS";
	public static final String ALIAS = "warrant_attachments";

	public static final String PRIMARY_KEY_COLUMN_NAME = "WARRANT_ATTACHMENT_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long WARRANT_ATTACHMENT_ID;
	private String WARRANT_ATTACHMENT_PATH;
	private String WARRANT_FILENAME;

	public WarrantAttachmentsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public WarrantAttachmentsDAO(String dbConnection) {
		super(dbConnection);
	}

	public WarrantAttachmentsDAO(String dbConnection, long WARRANT_ATTACHMENT_ID) {
		super(dbConnection);
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public WarrantAttachmentsDAO(String dbConnection, long WARRANT_ATTACHMENT_ID, String WARRANT_ATTACHMENT_PATH,
			String WARRANT_FILENAME) {
		super(dbConnection);
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public long getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getWARRANT_ATTACHMENT_PATH() {
		return Utiles.esNulo(WARRANT_ATTACHMENT_PATH);
	}

	public void setWARRANT_ATTACHMENT_PATH(String WARRANT_ATTACHMENT_PATH) {
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
	}

	public String getWARRANT_FILENAME() {
		return Utiles.esNulo(WARRANT_FILENAME);
	}

	public void setWARRANT_FILENAME(String WARRANT_FILENAME) {
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_ATTACHMENT_ID = r.getLong("WARRANT_ATTACHMENT_ID");
			WARRANT_ATTACHMENT_PATH = r.getString("WARRANT_ATTACHMENT_PATH");
			WARRANT_FILENAME = r.getString("WARRANT_FILENAME");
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
			if (jsonData.has("WARRANT_ATTACHMENT_ID")) {
				WARRANT_ATTACHMENT_ID = jsonData.getLong("WARRANT_ATTACHMENT_ID");
			}

			if (jsonData.has("WARRANT_ATTACHMENT_PATH")) {
				WARRANT_ATTACHMENT_PATH = jsonData.getString("WARRANT_ATTACHMENT_PATH");
			}

			if (jsonData.has("WARRANT_FILENAME")) {
				WARRANT_FILENAME = jsonData.getString("WARRANT_FILENAME");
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

		String[] var = { "WARRANT_ATTACHMENT_ID" };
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
				+ " ( WARRANT_ATTACHMENT_PATH, WARRANT_FILENAME ) Values ( :WARRANT_ATTACHMENT_PATH, :WARRANT_FILENAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( WARRANT_ATTACHMENT_ID, WARRANT_ATTACHMENT_PATH, WARRANT_FILENAME ) Values ( :WARRANT_ATTACHMENT_ID, :WARRANT_ATTACHMENT_PATH, :WARRANT_FILENAME )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where WARRANT_ATTACHMENT_ID=:WARRANT_ATTACHMENT_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_ATTACHMENT_ID=:WARRANT_ATTACHMENT_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".WARRANT_ATTACHMENT_ID=:WARRANT_ATTACHMENT_ID,"
				+ ALIAS + ".WARRANT_ATTACHMENT_PATH= :WARRANT_ATTACHMENT_PATH ," + ALIAS
				+ ".WARRANT_FILENAME= :WARRANT_FILENAME " + " where " + ALIAS
				+ ".WARRANT_ATTACHMENT_ID=:WARRANT_ATTACHMENT_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return WarrantAttachmentsBean
	 */
	public WarrantAttachmentsBean toBean() throws RdhiDAOException {
		try {
			WarrantAttachmentsBean obj = new WarrantAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
