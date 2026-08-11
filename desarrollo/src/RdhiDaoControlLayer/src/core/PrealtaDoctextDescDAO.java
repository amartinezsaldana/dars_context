// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.PrealtaDoctextDescBean;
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

public class PrealtaDoctextDescDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PREALTA_DOCTEXT_DESC";
	public static final String ALIAS = "prealta_doctext_desc";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PREALTA_TEXT_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PREALTA_TEXT_ID;
	private long CR_ID;
	private String DOC_TEXT;

	public PrealtaDoctextDescDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public PrealtaDoctextDescDAO(String dbConnection) {
		super(dbConnection);
	}

	public PrealtaDoctextDescDAO(String dbConnection, long PREALTA_TEXT_ID, long CR_ID, String DOC_TEXT) {
		super(dbConnection);
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
		this.CR_ID = CR_ID;
		this.DOC_TEXT = DOC_TEXT;
	}

	public long getPREALTA_TEXT_ID() {
		return PREALTA_TEXT_ID;
	}

	public void setPREALTA_TEXT_ID(long PREALTA_TEXT_ID) {
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
	}

	public long getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public String getDOC_TEXT() {
		return Utiles.esNulo(DOC_TEXT);
	}

	public void setDOC_TEXT(String DOC_TEXT) {
		this.DOC_TEXT = DOC_TEXT;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_TEXT_ID = r.getLong("PREALTA_TEXT_ID");
			CR_ID = r.getLong("CR_ID");
			DOC_TEXT = r.getString("DOC_TEXT");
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
			if (jsonData.has("PREALTA_TEXT_ID")) {
				PREALTA_TEXT_ID = jsonData.getLong("PREALTA_TEXT_ID");
			}

			if (jsonData.has("CR_ID")) {
				CR_ID = jsonData.getLong("CR_ID");
			}

			if (jsonData.has("DOC_TEXT")) {
				DOC_TEXT = jsonData.getString("DOC_TEXT");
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

		String[] var = { "PREALTA_TEXT_ID" };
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
		insert = "Insert into " + TABLA + " ( CR_ID, DOC_TEXT ) Values ( :CR_ID, :DOC_TEXT )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PREALTA_TEXT_ID, CR_ID, DOC_TEXT ) Values ( :PREALTA_TEXT_ID, :CR_ID, :DOC_TEXT )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PREALTA_TEXT_ID=:PREALTA_TEXT_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_TEXT_ID=:PREALTA_TEXT_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PREALTA_TEXT_ID=:PREALTA_TEXT_ID," + ALIAS
				+ ".CR_ID= :CR_ID ," + ALIAS + ".DOC_TEXT= :DOC_TEXT " + " where " + ALIAS
				+ ".PREALTA_TEXT_ID=:PREALTA_TEXT_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return PrealtaDoctextDescBean
	 */
	public PrealtaDoctextDescBean toBean() throws RdhiDAOException {
		try {
			PrealtaDoctextDescBean obj = new PrealtaDoctextDescBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
