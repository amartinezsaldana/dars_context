// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CourtTypesBean;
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

public class CourtTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "COURT_TYPES";
	public static final String ALIAS = "court_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "COURT_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long COURT_TYPE_ID;
	private String COURT_TYPE_NAME;
	private String COURT_TYPE_CODE;
	private String COURT_INITIALS;

	public CourtTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CourtTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public CourtTypesDAO(String dbConnection, long COURT_TYPE_ID, String COURT_TYPE_NAME) {
		super(dbConnection);
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public CourtTypesDAO(String dbConnection, long COURT_TYPE_ID, String COURT_TYPE_NAME, String COURT_TYPE_CODE,
			String COURT_INITIALS) {
		super(dbConnection);
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
		this.COURT_INITIALS = COURT_INITIALS;
	}

	public long getCOURT_TYPE_ID() {
		return COURT_TYPE_ID;
	}

	public void setCOURT_TYPE_ID(long COURT_TYPE_ID) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
	}

	public String getCOURT_TYPE_NAME() {
		return Utiles.esNulo(COURT_TYPE_NAME);
	}

	public void setCOURT_TYPE_NAME(String COURT_TYPE_NAME) {
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public String getCOURT_TYPE_CODE() {
		return Utiles.esNulo(COURT_TYPE_CODE);
	}

	public void setCOURT_TYPE_CODE(String COURT_TYPE_CODE) {
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
	}

	public String getCOURT_INITIALS() {
		return Utiles.esNulo(COURT_INITIALS);
	}

	public void setCOURT_INITIALS(String COURT_INITIALS) {
		this.COURT_INITIALS = COURT_INITIALS;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COURT_TYPE_ID = r.getLong("COURT_TYPE_ID");
			COURT_TYPE_NAME = r.getString("COURT_TYPE_NAME");
			COURT_TYPE_CODE = r.getString("COURT_TYPE_CODE");
			COURT_INITIALS = r.getString("COURT_INITIALS");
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
			if (jsonData.has("COURT_TYPE_ID")) {
				COURT_TYPE_ID = jsonData.getLong("COURT_TYPE_ID");
			}

			if (jsonData.has("COURT_TYPE_NAME")) {
				COURT_TYPE_NAME = jsonData.getString("COURT_TYPE_NAME");
			}

			if (jsonData.has("COURT_TYPE_CODE")) {
				COURT_TYPE_CODE = jsonData.getString("COURT_TYPE_CODE");
			}

			if (jsonData.has("COURT_INITIALS")) {
				COURT_INITIALS = jsonData.getString("COURT_INITIALS");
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

		String[] var = { "COURT_TYPE_ID" };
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
				+ " ( COURT_TYPE_NAME, COURT_TYPE_CODE, COURT_INITIALS ) Values ( :COURT_TYPE_NAME, :COURT_TYPE_CODE, :COURT_INITIALS )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( COURT_TYPE_ID, COURT_TYPE_NAME, COURT_TYPE_CODE, COURT_INITIALS ) Values ( :COURT_TYPE_ID, :COURT_TYPE_NAME, :COURT_TYPE_CODE, :COURT_INITIALS )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where COURT_TYPE_ID=:COURT_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COURT_TYPE_ID=:COURT_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".COURT_TYPE_ID=:COURT_TYPE_ID," + ALIAS
				+ ".COURT_TYPE_NAME= :COURT_TYPE_NAME ," + ALIAS + ".COURT_TYPE_CODE= :COURT_TYPE_CODE ," + ALIAS
				+ ".COURT_INITIALS= :COURT_INITIALS " + " where " + ALIAS + ".COURT_TYPE_ID=:COURT_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CourtTypesBean
	 */
	public CourtTypesBean toBean() throws RdhiDAOException {
		try {
			CourtTypesBean obj = new CourtTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
