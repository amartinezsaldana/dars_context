// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.PrealtaRequestsBean;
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

public class PrealtaRequestsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PREALTA_REQUESTS";
	public static final String ALIAS = "prealta_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PREALTA_REQUEST_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PREALTA_REQUEST_ID;
	private long INPUT_FIELD_ID;
	private long INPUT_FIELD_TYPE_ID;
	private long CSP_ID;
	private long IS_HIA;
	private String START_DATE;
	private String END_DATE;
	private long PREALTA_ID;
	private long CR_ID;
	private long PREALTA_REQUEST_STATE_ID;
	private String COMMENTS_TO_CSP;
	private String COMMENTS_TO_ADMIN;
	private long ADDITIONAL_ATTACHMENT_ID;

	public PrealtaRequestsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public PrealtaRequestsDAO(String dbConnection) {
		super(dbConnection);
	}

	public PrealtaRequestsDAO(String dbConnection, long PREALTA_REQUEST_ID, long INPUT_FIELD_ID,
			long INPUT_FIELD_TYPE_ID, long CSP_ID, long IS_HIA, long PREALTA_ID, long CR_ID) {
		super(dbConnection);
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.CSP_ID = CSP_ID;
		this.IS_HIA = IS_HIA;
		this.PREALTA_ID = PREALTA_ID;
		this.CR_ID = CR_ID;
	}

	public PrealtaRequestsDAO(String dbConnection, long PREALTA_REQUEST_ID, long INPUT_FIELD_ID,
			long INPUT_FIELD_TYPE_ID, long CSP_ID, long IS_HIA, String START_DATE, String END_DATE, long PREALTA_ID,
			long CR_ID, long PREALTA_REQUEST_STATE_ID, String COMMENTS_TO_CSP, String COMMENTS_TO_ADMIN,
			long ADDITIONAL_ATTACHMENT_ID) {
		super(dbConnection);
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.CSP_ID = CSP_ID;
		this.IS_HIA = IS_HIA;
		this.START_DATE = START_DATE;
		this.END_DATE = END_DATE;
		this.PREALTA_ID = PREALTA_ID;
		this.CR_ID = CR_ID;
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
		this.COMMENTS_TO_CSP = COMMENTS_TO_CSP;
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public long getPREALTA_REQUEST_ID() {
		return PREALTA_REQUEST_ID;
	}

	public void setPREALTA_REQUEST_ID(long PREALTA_REQUEST_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getIS_HIA() {
		return IS_HIA;
	}

	public void setIS_HIA(long IS_HIA) {
		this.IS_HIA = IS_HIA;
	}

	public String getSTART_DATE() {
		return Utiles.esNulo(START_DATE);
	}

	public void setSTART_DATE(String START_DATE) {
		this.START_DATE = START_DATE;
	}

	public String getEND_DATE() {
		return Utiles.esNulo(END_DATE);
	}

	public void setEND_DATE(String END_DATE) {
		this.END_DATE = END_DATE;
	}

	public long getPREALTA_ID() {
		return PREALTA_ID;
	}

	public void setPREALTA_ID(long PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public long getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getPREALTA_REQUEST_STATE_ID() {
		return PREALTA_REQUEST_STATE_ID;
	}

	public void setPREALTA_REQUEST_STATE_ID(long PREALTA_REQUEST_STATE_ID) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
	}

	public String getCOMMENTS_TO_CSP() {
		return Utiles.esNulo(COMMENTS_TO_CSP);
	}

	public void setCOMMENTS_TO_CSP(String COMMENTS_TO_CSP) {
		this.COMMENTS_TO_CSP = COMMENTS_TO_CSP;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return Utiles.esNulo(COMMENTS_TO_ADMIN);
	}

	public void setCOMMENTS_TO_ADMIN(String COMMENTS_TO_ADMIN) {
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
	}

	public long getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(long ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_REQUEST_ID = r.getLong("PREALTA_REQUEST_ID");
			INPUT_FIELD_ID = r.getLong("INPUT_FIELD_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			CSP_ID = r.getLong("CSP_ID");
			IS_HIA = r.getLong("IS_HIA");
			START_DATE = r.getString("START_DATE");
			END_DATE = r.getString("END_DATE");
			PREALTA_ID = r.getLong("PREALTA_ID");
			CR_ID = r.getLong("CR_ID");
			PREALTA_REQUEST_STATE_ID = r.getLong("PREALTA_REQUEST_STATE_ID");
			COMMENTS_TO_CSP = r.getString("COMMENTS_TO_CSP");
			COMMENTS_TO_ADMIN = r.getString("COMMENTS_TO_ADMIN");
			ADDITIONAL_ATTACHMENT_ID = r.getLong("ADDITIONAL_ATTACHMENT_ID");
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
			if (jsonData.has("PREALTA_REQUEST_ID")) {
				PREALTA_REQUEST_ID = jsonData.getLong("PREALTA_REQUEST_ID");
			}

			if (jsonData.has("INPUT_FIELD_ID")) {
				INPUT_FIELD_ID = jsonData.getLong("INPUT_FIELD_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("IS_HIA")) {
				IS_HIA = jsonData.getLong("IS_HIA");
			}

			if (jsonData.has("START_DATE")) {
				START_DATE = jsonData.getString("START_DATE");
			}

			if (jsonData.has("END_DATE")) {
				END_DATE = jsonData.getString("END_DATE");
			}

			if (jsonData.has("PREALTA_ID")) {
				PREALTA_ID = jsonData.getLong("PREALTA_ID");
			}

			if (jsonData.has("CR_ID")) {
				CR_ID = jsonData.getLong("CR_ID");
			}

			if (jsonData.has("PREALTA_REQUEST_STATE_ID")) {
				PREALTA_REQUEST_STATE_ID = jsonData.getLong("PREALTA_REQUEST_STATE_ID");
			}

			if (jsonData.has("COMMENTS_TO_CSP")) {
				COMMENTS_TO_CSP = jsonData.getString("COMMENTS_TO_CSP");
			}

			if (jsonData.has("COMMENTS_TO_ADMIN")) {
				COMMENTS_TO_ADMIN = jsonData.getString("COMMENTS_TO_ADMIN");
			}

			if (jsonData.has("ADDITIONAL_ATTACHMENT_ID")) {
				ADDITIONAL_ATTACHMENT_ID = jsonData.getLong("ADDITIONAL_ATTACHMENT_ID");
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

		String[] var = { "PREALTA_REQUEST_ID" };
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
				+ " ( INPUT_FIELD_ID, INPUT_FIELD_TYPE_ID, CSP_ID, IS_HIA, START_DATE, END_DATE, PREALTA_ID, CR_ID, PREALTA_REQUEST_STATE_ID, COMMENTS_TO_CSP, COMMENTS_TO_ADMIN, ADDITIONAL_ATTACHMENT_ID ) Values ( :INPUT_FIELD_ID, :INPUT_FIELD_TYPE_ID, :CSP_ID, :IS_HIA, :START_DATE, :END_DATE, :PREALTA_ID, :CR_ID, :PREALTA_REQUEST_STATE_ID, :COMMENTS_TO_CSP, :COMMENTS_TO_ADMIN, :ADDITIONAL_ATTACHMENT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PREALTA_REQUEST_ID, INPUT_FIELD_ID, INPUT_FIELD_TYPE_ID, CSP_ID, IS_HIA, START_DATE, END_DATE, PREALTA_ID, CR_ID, PREALTA_REQUEST_STATE_ID, COMMENTS_TO_CSP, COMMENTS_TO_ADMIN, ADDITIONAL_ATTACHMENT_ID ) Values ( :PREALTA_REQUEST_ID, :INPUT_FIELD_ID, :INPUT_FIELD_TYPE_ID, :CSP_ID, :IS_HIA, :START_DATE, :END_DATE, :PREALTA_ID, :CR_ID, :PREALTA_REQUEST_STATE_ID, :COMMENTS_TO_CSP, :COMMENTS_TO_ADMIN, :ADDITIONAL_ATTACHMENT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PREALTA_REQUEST_ID=:PREALTA_REQUEST_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_REQUEST_ID=:PREALTA_REQUEST_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PREALTA_REQUEST_ID=:PREALTA_REQUEST_ID," + ALIAS
				+ ".INPUT_FIELD_ID= :INPUT_FIELD_ID ," + ALIAS + ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS
				+ ".CSP_ID= :CSP_ID ," + ALIAS + ".IS_HIA= :IS_HIA ," + ALIAS + ".START_DATE= :START_DATE ," + ALIAS
				+ ".END_DATE= :END_DATE ," + ALIAS + ".PREALTA_ID= :PREALTA_ID ," + ALIAS + ".CR_ID= :CR_ID ," + ALIAS
				+ ".PREALTA_REQUEST_STATE_ID= :PREALTA_REQUEST_STATE_ID ," + ALIAS
				+ ".COMMENTS_TO_CSP= :COMMENTS_TO_CSP ," + ALIAS + ".COMMENTS_TO_ADMIN= :COMMENTS_TO_ADMIN ," + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID= :ADDITIONAL_ATTACHMENT_ID " + " where " + ALIAS
				+ ".PREALTA_REQUEST_ID=:PREALTA_REQUEST_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return PrealtaRequestsBean
	 */
	public PrealtaRequestsBean toBean() throws RdhiDAOException {
		try {
			PrealtaRequestsBean obj = new PrealtaRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
