// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.PrealtaDoctextTitleBean;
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

public class PrealtaDoctextTitleDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PREALTA_DOCTEXT_TITLE";
	public static final String ALIAS = "prealta_doctext_title";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PREALTA_TITLE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PREALTA_TITLE_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String DOC_TEXT_TITLE;

	public PrealtaDoctextTitleDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public PrealtaDoctextTitleDAO(String dbConnection) {
		super(dbConnection);
	}

	public PrealtaDoctextTitleDAO(String dbConnection, long PREALTA_TITLE_ID, long INPUT_FIELD_TYPE_ID,
			String DOC_TEXT_TITLE) {
		super(dbConnection);
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public long getPREALTA_TITLE_ID() {
		return PREALTA_TITLE_ID;
	}

	public void setPREALTA_TITLE_ID(long PREALTA_TITLE_ID) {
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getDOC_TEXT_TITLE() {
		return Utiles.esNulo(DOC_TEXT_TITLE);
	}

	public void setDOC_TEXT_TITLE(String DOC_TEXT_TITLE) {
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_TITLE_ID = r.getLong("PREALTA_TITLE_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			DOC_TEXT_TITLE = r.getString("DOC_TEXT_TITLE");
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
			if (jsonData.has("PREALTA_TITLE_ID")) {
				PREALTA_TITLE_ID = jsonData.getLong("PREALTA_TITLE_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("DOC_TEXT_TITLE")) {
				DOC_TEXT_TITLE = jsonData.getString("DOC_TEXT_TITLE");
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

		String[] var = { "PREALTA_TITLE_ID" };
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
				+ " ( INPUT_FIELD_TYPE_ID, DOC_TEXT_TITLE ) Values ( :INPUT_FIELD_TYPE_ID, :DOC_TEXT_TITLE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PREALTA_TITLE_ID, INPUT_FIELD_TYPE_ID, DOC_TEXT_TITLE ) Values ( :PREALTA_TITLE_ID, :INPUT_FIELD_TYPE_ID, :DOC_TEXT_TITLE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PREALTA_TITLE_ID=:PREALTA_TITLE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_TITLE_ID=:PREALTA_TITLE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PREALTA_TITLE_ID=:PREALTA_TITLE_ID," + ALIAS
				+ ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS + ".DOC_TEXT_TITLE= :DOC_TEXT_TITLE "
				+ " where " + ALIAS + ".PREALTA_TITLE_ID=:PREALTA_TITLE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return PrealtaDoctextTitleBean
	 */
	public PrealtaDoctextTitleBean toBean() throws RdhiDAOException {
		try {
			PrealtaDoctextTitleBean obj = new PrealtaDoctextTitleBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
