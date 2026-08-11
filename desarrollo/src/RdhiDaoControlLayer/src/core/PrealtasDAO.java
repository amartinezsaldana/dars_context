// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.PrealtasBean;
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

public class PrealtasDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PREALTAS";
	public static final String ALIAS = "prealtas";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PREALTA_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PREALTA_PK_ID;
	private String PREALTA_ID;
	private String CREATION_DATE;
	private long CSP_ID;
	private String COD_GRUPO;
	private String PREALTA_STATE_NAME;
	private String EDITING_USER_NAME;
	private long AD_H_NODE_ID;

	public PrealtasDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public PrealtasDAO(String dbConnection) {
		super(dbConnection);
	}

	public PrealtasDAO(String dbConnection, long PREALTA_PK_ID, String PREALTA_ID, String CREATION_DATE) {
		super(dbConnection);
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
	}

	public PrealtasDAO(String dbConnection, long PREALTA_PK_ID, String PREALTA_ID, String CREATION_DATE, long CSP_ID,
			String COD_GRUPO, String PREALTA_STATE_NAME, String EDITING_USER_NAME, long AD_H_NODE_ID) {
		super(dbConnection);
		this.PREALTA_PK_ID = PREALTA_PK_ID;
		this.PREALTA_ID = PREALTA_ID;
		this.CREATION_DATE = CREATION_DATE;
		this.CSP_ID = CSP_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getPREALTA_PK_ID() {
		return PREALTA_PK_ID;
	}

	public void setPREALTA_PK_ID(long PREALTA_PK_ID) {
		this.PREALTA_PK_ID = PREALTA_PK_ID;
	}

	public String getPREALTA_ID() {
		return Utiles.esNulo(PREALTA_ID);
	}

	public void setPREALTA_ID(String PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public long getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(long CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public String getPREALTA_STATE_NAME() {
		return Utiles.esNulo(PREALTA_STATE_NAME);
	}

	public void setPREALTA_STATE_NAME(String PREALTA_STATE_NAME) {
		this.PREALTA_STATE_NAME = PREALTA_STATE_NAME;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);
	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_PK_ID = r.getLong("PREALTA_PK_ID");
			PREALTA_ID = r.getString("PREALTA_ID");
			CREATION_DATE = r.getString("CREATION_DATE");
			CSP_ID = r.getLong("CSP_ID");
			COD_GRUPO = r.getString("COD_GRUPO");
			PREALTA_STATE_NAME = r.getString("PREALTA_STATE_NAME");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			AD_H_NODE_ID = r.getLong("AD_H_NODE_ID");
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
			if (jsonData.has("PREALTA_PK_ID")) {
				PREALTA_PK_ID = jsonData.getLong("PREALTA_PK_ID");
			}

			if (jsonData.has("PREALTA_ID")) {
				PREALTA_ID = jsonData.getString("PREALTA_ID");
			}

			if (jsonData.has("CREATION_DATE")) {
				CREATION_DATE = jsonData.getString("CREATION_DATE");
			}

			if (jsonData.has("CSP_ID")) {
				CSP_ID = jsonData.getLong("CSP_ID");
			}

			if (jsonData.has("COD_GRUPO")) {
				COD_GRUPO = jsonData.getString("COD_GRUPO");
			}

			if (jsonData.has("PREALTA_STATE_NAME")) {
				PREALTA_STATE_NAME = jsonData.getString("PREALTA_STATE_NAME");
			}

			if (jsonData.has("EDITING_USER_NAME")) {
				EDITING_USER_NAME = jsonData.getString("EDITING_USER_NAME");
			}

			if (jsonData.has("AD_H_NODE_ID")) {
				AD_H_NODE_ID = jsonData.getLong("AD_H_NODE_ID");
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

		String[] var = { "PREALTA_PK_ID" };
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
				+ " ( PREALTA_ID, CREATION_DATE, CSP_ID, COD_GRUPO, PREALTA_STATE_NAME, EDITING_USER_NAME, AD_H_NODE_ID ) Values ( :PREALTA_ID, :CREATION_DATE, :CSP_ID, :COD_GRUPO, :PREALTA_STATE_NAME, :EDITING_USER_NAME, :AD_H_NODE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PREALTA_PK_ID, PREALTA_ID, CREATION_DATE, CSP_ID, COD_GRUPO, PREALTA_STATE_NAME, EDITING_USER_NAME, AD_H_NODE_ID ) Values ( :PREALTA_PK_ID, :PREALTA_ID, :CREATION_DATE, :CSP_ID, :COD_GRUPO, :PREALTA_STATE_NAME, :EDITING_USER_NAME, :AD_H_NODE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PREALTA_PK_ID=:PREALTA_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_PK_ID=:PREALTA_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PREALTA_PK_ID=:PREALTA_PK_ID," + ALIAS
				+ ".PREALTA_ID= :PREALTA_ID ," + ALIAS + ".CREATION_DATE= :CREATION_DATE ," + ALIAS
				+ ".CSP_ID= :CSP_ID ," + ALIAS + ".COD_GRUPO= :COD_GRUPO ," + ALIAS
				+ ".PREALTA_STATE_NAME= :PREALTA_STATE_NAME ," + ALIAS + ".EDITING_USER_NAME= :EDITING_USER_NAME ,"
				+ ALIAS + ".AD_H_NODE_ID= :AD_H_NODE_ID " + " where " + ALIAS + ".PREALTA_PK_ID=:PREALTA_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return PrealtasBean
	 */
	public PrealtasBean toBean() throws RdhiDAOException {
		try {
			PrealtasBean obj = new PrealtasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
