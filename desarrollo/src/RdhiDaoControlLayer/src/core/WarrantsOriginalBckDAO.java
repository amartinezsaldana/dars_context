// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.WarrantsOriginalBckBean;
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

public class WarrantsOriginalBckDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "WARRANTS_ORIGINAL_BCK";
	public static final String ALIAS = "warrants_original_bck";

	public static final String PRIMARY_KEY_COLUMN_NAME = "WARRANT_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long WARRANT_PK_ID;
	private long WARRANT_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private long PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private long NUM_CONTAINED_REQUESTS;
	private String NUM_REF_INTERNA;
	private long DILIG_PREV_ID;
	private long COURT_ID;
	private String EDITING_USER_NAME;
	private long CSP_ID;
	private long WARRANT_ATTACHMENT_ID;
	private String ORIGINAL_WARRANT_DATE;
	private long WARRANT_STATE_ID;
	private long WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_DOCUMENT_DATE;
	private long IS_DELETED;
	private long LEA_ID;
	private long WARRANT_ROOT_ID;

	public WarrantsOriginalBckDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public WarrantsOriginalBckDAO(String dbConnection) {
		super(dbConnection);
	}

	public WarrantsOriginalBckDAO(String dbConnection, long WARRANT_PK_ID, long WARRANT_ID, long NUM_CONTAINED_REQUESTS,
			String NUM_REF_INTERNA, long DILIG_PREV_ID, long COURT_ID, long WARRANT_ROOT_ID) {
		super(dbConnection);
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.COURT_ID = COURT_ID;
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public WarrantsOriginalBckDAO(String dbConnection, long WARRANT_PK_ID, long WARRANT_ID, String WARRANT_ID_XML,
			String WARRANT_CREATION_DATE, long PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER, long NUM_CONTAINED_REQUESTS,
			String NUM_REF_INTERNA, long DILIG_PREV_ID, long COURT_ID, String EDITING_USER_NAME, long CSP_ID,
			long WARRANT_ATTACHMENT_ID, String ORIGINAL_WARRANT_DATE, long WARRANT_STATE_ID,
			long WARRANT_REQUEST_TYPE_ID, String WARRANT_DOCUMENT_DATE, long IS_DELETED, long LEA_ID,
			long WARRANT_ROOT_ID) {
		super(dbConnection);
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.COURT_ID = COURT_ID;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.CSP_ID = CSP_ID;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.ORIGINAL_WARRANT_DATE = ORIGINAL_WARRANT_DATE;
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
		this.WARRANT_DOCUMENT_DATE = WARRANT_DOCUMENT_DATE;
		this.IS_DELETED = IS_DELETED;
		this.LEA_ID = LEA_ID;
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public long getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}

	public void setWARRANT_PK_ID(long WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public long getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(long WARRANT_ID) {
		this.WARRANT_ID = WARRANT_ID;
	}

	public String getWARRANT_ID_XML() {
		return Utiles.esNulo(WARRANT_ID_XML);
	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return Utiles.esNulo(WARRANT_CREATION_DATE);
	}

	public void setWARRANT_CREATION_DATE(String WARRANT_CREATION_DATE) {
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
	}

	public long getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(long PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);
	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public long getNUM_CONTAINED_REQUESTS() {
		return NUM_CONTAINED_REQUESTS;
	}

	public void setNUM_CONTAINED_REQUESTS(long NUM_CONTAINED_REQUESTS) {
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
	}

	public String getNUM_REF_INTERNA() {
		return Utiles.esNulo(NUM_REF_INTERNA);
	}

	public void setNUM_REF_INTERNA(String NUM_REF_INTERNA) {
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
	}

	public long getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(long DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public long getCOURT_ID() {
		return COURT_ID;
	}

	public void setCOURT_ID(long COURT_ID) {
		this.COURT_ID = COURT_ID;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);
	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public long getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return Utiles.esNulo(ORIGINAL_WARRANT_DATE);
	}

	public void setORIGINAL_WARRANT_DATE(String ORIGINAL_WARRANT_DATE) {
		this.ORIGINAL_WARRANT_DATE = ORIGINAL_WARRANT_DATE;
	}

	public long getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;
	}

	public void setWARRANT_STATE_ID(long WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public long getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;
	}

	public void setWARRANT_REQUEST_TYPE_ID(long WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return Utiles.esNulo(WARRANT_DOCUMENT_DATE);
	}

	public void setWARRANT_DOCUMENT_DATE(String WARRANT_DOCUMENT_DATE) {
		this.WARRANT_DOCUMENT_DATE = WARRANT_DOCUMENT_DATE;
	}

	public long getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(long IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public long getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(long LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public long getWARRANT_ROOT_ID() {
		return WARRANT_ROOT_ID;
	}

	public void setWARRANT_ROOT_ID(long WARRANT_ROOT_ID) {
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_PK_ID = r.getLong("WARRANT_PK_ID");
			WARRANT_ID = r.getLong("WARRANT_ID");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			WARRANT_CREATION_DATE = r.getString("WARRANT_CREATION_DATE");
			PROCEDURE_TYPE_ID = r.getLong("PROCEDURE_TYPE_ID");
			PROCEDURE_NUMBER = r.getString("PROCEDURE_NUMBER");
			NUM_CONTAINED_REQUESTS = r.getLong("NUM_CONTAINED_REQUESTS");
			NUM_REF_INTERNA = r.getString("NUM_REF_INTERNA");
			DILIG_PREV_ID = r.getLong("DILIG_PREV_ID");
			COURT_ID = r.getLong("COURT_ID");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			CSP_ID = r.getLong("CSP_ID");
			WARRANT_ATTACHMENT_ID = r.getLong("WARRANT_ATTACHMENT_ID");
			ORIGINAL_WARRANT_DATE = r.getString("ORIGINAL_WARRANT_DATE");
			WARRANT_STATE_ID = r.getLong("WARRANT_STATE_ID");
			WARRANT_REQUEST_TYPE_ID = r.getLong("WARRANT_REQUEST_TYPE_ID");
			WARRANT_DOCUMENT_DATE = r.getString("WARRANT_DOCUMENT_DATE");
			IS_DELETED = r.getLong("IS_DELETED");
			LEA_ID = r.getLong("LEA_ID");
			WARRANT_ROOT_ID = r.getLong("WARRANT_ROOT_ID");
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
			if (jsonData.has("WARRANT_PK_ID")) {
				WARRANT_PK_ID = jsonData.getLong("WARRANT_PK_ID");
			}

			if (jsonData.has("WARRANT_ID")) {
				WARRANT_ID = jsonData.getLong("WARRANT_ID");
			}

			if (jsonData.has("WARRANT_ID_XML")) {
				WARRANT_ID_XML = jsonData.getString("WARRANT_ID_XML");
			}

			if (jsonData.has("WARRANT_CREATION_DATE")) {
				WARRANT_CREATION_DATE = jsonData.getString("WARRANT_CREATION_DATE");
			}

			if (jsonData.has("PROCEDURE_TYPE_ID")) {
				PROCEDURE_TYPE_ID = jsonData.getLong("PROCEDURE_TYPE_ID");
			}

			if (jsonData.has("PROCEDURE_NUMBER")) {
				PROCEDURE_NUMBER = jsonData.getString("PROCEDURE_NUMBER");
			}

			if (jsonData.has("NUM_CONTAINED_REQUESTS")) {
				NUM_CONTAINED_REQUESTS = jsonData.getLong("NUM_CONTAINED_REQUESTS");
			}

			if (jsonData.has("NUM_REF_INTERNA")) {
				NUM_REF_INTERNA = jsonData.getString("NUM_REF_INTERNA");
			}

			if (jsonData.has("DILIG_PREV_ID")) {
				DILIG_PREV_ID = jsonData.getLong("DILIG_PREV_ID");
			}

			if (jsonData.has("COURT_ID")) {
				COURT_ID = jsonData.getLong("COURT_ID");
			}

			if (jsonData.has("EDITING_USER_NAME")) {
				EDITING_USER_NAME = jsonData.getString("EDITING_USER_NAME");
			}

			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("WARRANT_ATTACHMENT_ID")) {
				WARRANT_ATTACHMENT_ID = jsonData.getLong("WARRANT_ATTACHMENT_ID");
			}

			if (jsonData.has("ORIGINAL_WARRANT_DATE")) {
				ORIGINAL_WARRANT_DATE = jsonData.getString("ORIGINAL_WARRANT_DATE");
			}

			if (jsonData.has("WARRANT_STATE_ID")) {
				WARRANT_STATE_ID = jsonData.getLong("WARRANT_STATE_ID");
			}

			if (jsonData.has("WARRANT_REQUEST_TYPE_ID")) {
				WARRANT_REQUEST_TYPE_ID = jsonData.getLong("WARRANT_REQUEST_TYPE_ID");
			}

			if (jsonData.has("WARRANT_DOCUMENT_DATE")) {
				WARRANT_DOCUMENT_DATE = jsonData.getString("WARRANT_DOCUMENT_DATE");
			}

			if (jsonData.has("IS_DELETED")) {
				IS_DELETED = jsonData.getLong("IS_DELETED");
			}

			if (jsonData.has("LEA_ID")) {
				LEA_ID = jsonData.getLong("LEA_ID");
			}

			if (jsonData.has("WARRANT_ROOT_ID")) {
				WARRANT_ROOT_ID = jsonData.getLong("WARRANT_ROOT_ID");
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

		String[] var = { "WARRANT_PK_ID" };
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
				+ " ( WARRANT_ID, WARRANT_ID_XML, WARRANT_CREATION_DATE, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, NUM_CONTAINED_REQUESTS, NUM_REF_INTERNA, DILIG_PREV_ID, COURT_ID, EDITING_USER_NAME, CSP_ID, WARRANT_ATTACHMENT_ID, ORIGINAL_WARRANT_DATE, WARRANT_STATE_ID, WARRANT_REQUEST_TYPE_ID, WARRANT_DOCUMENT_DATE, IS_DELETED, LEA_ID, WARRANT_ROOT_ID ) Values ( :WARRANT_ID, :WARRANT_ID_XML, :WARRANT_CREATION_DATE, :PROCEDURE_TYPE_ID, :PROCEDURE_NUMBER, :NUM_CONTAINED_REQUESTS, :NUM_REF_INTERNA, :DILIG_PREV_ID, :COURT_ID, :EDITING_USER_NAME, :CSP_ID, :WARRANT_ATTACHMENT_ID, :ORIGINAL_WARRANT_DATE, :WARRANT_STATE_ID, :WARRANT_REQUEST_TYPE_ID, :WARRANT_DOCUMENT_DATE, :IS_DELETED, :LEA_ID, :WARRANT_ROOT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( WARRANT_PK_ID, WARRANT_ID, WARRANT_ID_XML, WARRANT_CREATION_DATE, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, NUM_CONTAINED_REQUESTS, NUM_REF_INTERNA, DILIG_PREV_ID, COURT_ID, EDITING_USER_NAME, CSP_ID, WARRANT_ATTACHMENT_ID, ORIGINAL_WARRANT_DATE, WARRANT_STATE_ID, WARRANT_REQUEST_TYPE_ID, WARRANT_DOCUMENT_DATE, IS_DELETED, LEA_ID, WARRANT_ROOT_ID ) Values ( :WARRANT_PK_ID, :WARRANT_ID, :WARRANT_ID_XML, :WARRANT_CREATION_DATE, :PROCEDURE_TYPE_ID, :PROCEDURE_NUMBER, :NUM_CONTAINED_REQUESTS, :NUM_REF_INTERNA, :DILIG_PREV_ID, :COURT_ID, :EDITING_USER_NAME, :CSP_ID, :WARRANT_ATTACHMENT_ID, :ORIGINAL_WARRANT_DATE, :WARRANT_STATE_ID, :WARRANT_REQUEST_TYPE_ID, :WARRANT_DOCUMENT_DATE, :IS_DELETED, :LEA_ID, :WARRANT_ROOT_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where WARRANT_PK_ID=:WARRANT_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_PK_ID=:WARRANT_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".WARRANT_PK_ID=:WARRANT_PK_ID," + ALIAS
				+ ".WARRANT_ID= :WARRANT_ID ," + ALIAS + ".WARRANT_ID_XML= :WARRANT_ID_XML ," + ALIAS
				+ ".WARRANT_CREATION_DATE= :WARRANT_CREATION_DATE ," + ALIAS
				+ ".PROCEDURE_TYPE_ID= :PROCEDURE_TYPE_ID ," + ALIAS + ".PROCEDURE_NUMBER= :PROCEDURE_NUMBER ," + ALIAS
				+ ".NUM_CONTAINED_REQUESTS= :NUM_CONTAINED_REQUESTS ," + ALIAS + ".NUM_REF_INTERNA= :NUM_REF_INTERNA ,"
				+ ALIAS + ".DILIG_PREV_ID= :DILIG_PREV_ID ," + ALIAS + ".COURT_ID= :COURT_ID ," + ALIAS
				+ ".EDITING_USER_NAME= :EDITING_USER_NAME ," + ALIAS + ".CSP_ID= :CSP_ID ," + ALIAS
				+ ".WARRANT_ATTACHMENT_ID= :WARRANT_ATTACHMENT_ID ," + ALIAS
				+ ".ORIGINAL_WARRANT_DATE= :ORIGINAL_WARRANT_DATE ," + ALIAS + ".WARRANT_STATE_ID= :WARRANT_STATE_ID ,"
				+ ALIAS + ".WARRANT_REQUEST_TYPE_ID= :WARRANT_REQUEST_TYPE_ID ," + ALIAS
				+ ".WARRANT_DOCUMENT_DATE= :WARRANT_DOCUMENT_DATE ," + ALIAS + ".IS_DELETED= :IS_DELETED ," + ALIAS
				+ ".LEA_ID= :LEA_ID ," + ALIAS + ".WARRANT_ROOT_ID= :WARRANT_ROOT_ID " + " where " + ALIAS
				+ ".WARRANT_PK_ID=:WARRANT_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return WarrantsOriginalBckBean
	 */
	public WarrantsOriginalBckBean toBean() throws RdhiDAOException {
		try {
			WarrantsOriginalBckBean obj = new WarrantsOriginalBckBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
