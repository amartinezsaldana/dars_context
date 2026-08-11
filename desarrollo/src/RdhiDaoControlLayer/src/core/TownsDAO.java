// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.TownsBean;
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

public class TownsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "TOWNS";
	public static final String ALIAS = "towns";

	public static final String PRIMARY_KEY_COLUMN_NAME = "TOWN_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long TOWN_ID;
	private String TOWN_NAME;
	private long HAS_COURT;
	private String TOWN_SHOW;
	private String PROVINCE_CODE;
	private String TOWN_CODE;
	private String TOWN_CODE_XML;

	public TownsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public TownsDAO(String dbConnection) {
		super(dbConnection);
	}

	public TownsDAO(String dbConnection, long TOWN_ID, String TOWN_NAME, long HAS_COURT, String TOWN_SHOW,
			String PROVINCE_CODE, String TOWN_CODE) {
		super(dbConnection);
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
	}

	public TownsDAO(String dbConnection, long TOWN_ID, String TOWN_NAME, long HAS_COURT, String TOWN_SHOW,
			String PROVINCE_CODE, String TOWN_CODE, String TOWN_CODE_XML) {
		super(dbConnection);
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public long getTOWN_ID() {
		return TOWN_ID;
	}

	public void setTOWN_ID(long TOWN_ID) {
		this.TOWN_ID = TOWN_ID;
	}

	public String getTOWN_NAME() {
		return Utiles.esNulo(TOWN_NAME);
	}

	public void setTOWN_NAME(String TOWN_NAME) {
		this.TOWN_NAME = TOWN_NAME;
	}

	public long getHAS_COURT() {
		return HAS_COURT;
	}

	public void setHAS_COURT(long HAS_COURT) {
		this.HAS_COURT = HAS_COURT;
	}

	public String getTOWN_SHOW() {
		return Utiles.esNulo(TOWN_SHOW);
	}

	public void setTOWN_SHOW(String TOWN_SHOW) {
		this.TOWN_SHOW = TOWN_SHOW;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);
	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public String getTOWN_CODE() {
		return Utiles.esNulo(TOWN_CODE);
	}

	public void setTOWN_CODE(String TOWN_CODE) {
		this.TOWN_CODE = TOWN_CODE;
	}

	public String getTOWN_CODE_XML() {
		return Utiles.esNulo(TOWN_CODE_XML);
	}

	public void setTOWN_CODE_XML(String TOWN_CODE_XML) {
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			TOWN_ID = r.getLong("TOWN_ID");
			TOWN_NAME = r.getString("TOWN_NAME");
			HAS_COURT = r.getLong("HAS_COURT");
			TOWN_SHOW = r.getString("TOWN_SHOW");
			PROVINCE_CODE = r.getString("PROVINCE_CODE");
			TOWN_CODE = r.getString("TOWN_CODE");
			TOWN_CODE_XML = r.getString("TOWN_CODE_XML");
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
			if (jsonData.has("TOWN_ID")) {
				TOWN_ID = jsonData.getLong("TOWN_ID");
			}

			if (jsonData.has("TOWN_NAME")) {
				TOWN_NAME = jsonData.getString("TOWN_NAME");
			}

			if (jsonData.has("HAS_COURT")) {
				HAS_COURT = jsonData.getLong("HAS_COURT");
			}

			if (jsonData.has("TOWN_SHOW")) {
				TOWN_SHOW = jsonData.getString("TOWN_SHOW");
			}

			if (jsonData.has("PROVINCE_CODE")) {
				PROVINCE_CODE = jsonData.getString("PROVINCE_CODE");
			}

			if (jsonData.has("TOWN_CODE")) {
				TOWN_CODE = jsonData.getString("TOWN_CODE");
			}

			if (jsonData.has("TOWN_CODE_XML")) {
				TOWN_CODE_XML = jsonData.getString("TOWN_CODE_XML");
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

		String[] var = { "TOWN_ID" };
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
				+ " ( TOWN_NAME, HAS_COURT, TOWN_SHOW, PROVINCE_CODE, TOWN_CODE, TOWN_CODE_XML ) Values ( :TOWN_NAME, :HAS_COURT, :TOWN_SHOW, :PROVINCE_CODE, :TOWN_CODE, :TOWN_CODE_XML )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( TOWN_ID, TOWN_NAME, HAS_COURT, TOWN_SHOW, PROVINCE_CODE, TOWN_CODE, TOWN_CODE_XML ) Values ( :TOWN_ID, :TOWN_NAME, :HAS_COURT, :TOWN_SHOW, :PROVINCE_CODE, :TOWN_CODE, :TOWN_CODE_XML )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where TOWN_ID=:TOWN_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".TOWN_ID=:TOWN_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".TOWN_ID=:TOWN_ID," + ALIAS
				+ ".TOWN_NAME= :TOWN_NAME ," + ALIAS + ".HAS_COURT= :HAS_COURT ," + ALIAS + ".TOWN_SHOW= :TOWN_SHOW ,"
				+ ALIAS + ".PROVINCE_CODE= :PROVINCE_CODE ," + ALIAS + ".TOWN_CODE= :TOWN_CODE ," + ALIAS
				+ ".TOWN_CODE_XML= :TOWN_CODE_XML " + " where " + ALIAS + ".TOWN_ID=:TOWN_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return TownsBean
	 */
	public TownsBean toBean() throws RdhiDAOException {
		try {
			TownsBean obj = new TownsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
