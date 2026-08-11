// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.AdminCommentsHistoryBean;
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

public class AdminCommentsHistoryDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "ADMIN_COMMENTS_HISTORY";
	public static final String ALIAS = "admin_comments_history";

	public static final String PRIMARY_KEY_COLUMN_NAME = "ADM_COMMENT_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long ADM_COMMENT_ID;
	private long SENT_REQUEST_PK_ID;
	private String USER_NAME;
	private String COMMENT_TEXT;
	private String CREATION_DATE;

	public AdminCommentsHistoryDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AdminCommentsHistoryDAO(String dbConnection) {
		super(dbConnection);
	}

	public AdminCommentsHistoryDAO(String dbConnection, long ADM_COMMENT_ID, long SENT_REQUEST_PK_ID, String USER_NAME,
			String COMMENT_TEXT, String CREATION_DATE) {
		super(dbConnection);
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.USER_NAME = USER_NAME;
		this.COMMENT_TEXT = COMMENT_TEXT;
		this.CREATION_DATE = CREATION_DATE;
	}

	public long getADM_COMMENT_ID() {
		return ADM_COMMENT_ID;
	}

	public void setADM_COMMENT_ID(long ADM_COMMENT_ID) {
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
	}

	public long getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;
	}

	public void setSENT_REQUEST_PK_ID(long SENT_REQUEST_PK_ID) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getCOMMENT_TEXT() {
		return Utiles.esNulo(COMMENT_TEXT);
	}

	public void setCOMMENT_TEXT(String COMMENT_TEXT) {
		this.COMMENT_TEXT = COMMENT_TEXT;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ADM_COMMENT_ID = r.getLong("ADM_COMMENT_ID");
			SENT_REQUEST_PK_ID = r.getLong("SENT_REQUEST_PK_ID");
			USER_NAME = r.getString("USER_NAME");
			COMMENT_TEXT = r.getString("COMMENT_TEXT");
			CREATION_DATE = r.getString("CREATION_DATE");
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
			if (jsonData.has("ADM_COMMENT_ID")) {
				ADM_COMMENT_ID = jsonData.getLong("ADM_COMMENT_ID");
			}

			if (jsonData.has("SENT_REQUEST_PK_ID")) {
				SENT_REQUEST_PK_ID = jsonData.getLong("SENT_REQUEST_PK_ID");
			}

			if (jsonData.has("USER_NAME")) {
				USER_NAME = jsonData.getString("USER_NAME");
			}

			if (jsonData.has("COMMENT_TEXT")) {
				COMMENT_TEXT = jsonData.getString("COMMENT_TEXT");
			}

			if (jsonData.has("CREATION_DATE")) {
				CREATION_DATE = jsonData.getString("CREATION_DATE");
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

		String[] var = { "ADM_COMMENT_ID" };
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
				+ " ( SENT_REQUEST_PK_ID, USER_NAME, COMMENT_TEXT, CREATION_DATE ) Values ( :SENT_REQUEST_PK_ID, :USER_NAME, :COMMENT_TEXT, :CREATION_DATE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( ADM_COMMENT_ID, SENT_REQUEST_PK_ID, USER_NAME, COMMENT_TEXT, CREATION_DATE ) Values ( :ADM_COMMENT_ID, :SENT_REQUEST_PK_ID, :USER_NAME, :COMMENT_TEXT, :CREATION_DATE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where ADM_COMMENT_ID=:ADM_COMMENT_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ADM_COMMENT_ID=:ADM_COMMENT_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".ADM_COMMENT_ID=:ADM_COMMENT_ID," + ALIAS
				+ ".SENT_REQUEST_PK_ID= :SENT_REQUEST_PK_ID ," + ALIAS + ".USER_NAME= :USER_NAME ," + ALIAS
				+ ".COMMENT_TEXT= :COMMENT_TEXT ," + ALIAS + ".CREATION_DATE= :CREATION_DATE " + " where " + ALIAS
				+ ".ADM_COMMENT_ID=:ADM_COMMENT_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AdminCommentsHistoryBean
	 */
	public AdminCommentsHistoryBean toBean() throws RdhiDAOException {
		try {
			AdminCommentsHistoryBean obj = new AdminCommentsHistoryBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
