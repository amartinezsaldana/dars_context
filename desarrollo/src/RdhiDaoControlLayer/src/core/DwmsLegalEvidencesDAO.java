// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.DwmsLegalEvidencesBean;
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

public class DwmsLegalEvidencesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "DWMS_LEGAL_EVIDENCES";
	public static final String ALIAS = "dwms_legal_evidences";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LE_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LE_PK_ID;
	private String LE_REFERENCE_NUMBER;
	private String LE_DATE;
	private long LE_STATE_ID;
	private String LE_USER_NAME;
	private String LE_FILE_PATH;
	private String LE_FILE_NAME;
	private String COD_GRUPO;
	private long AD_H_NODE_ID;

	public DwmsLegalEvidencesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public DwmsLegalEvidencesDAO(String dbConnection) {
		super(dbConnection);
	}

	public DwmsLegalEvidencesDAO(String dbConnection, long LE_PK_ID, String LE_REFERENCE_NUMBER, String LE_DATE,
			long LE_STATE_ID, String LE_USER_NAME) {
		super(dbConnection);
		this.LE_PK_ID = LE_PK_ID;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.LE_DATE = LE_DATE;
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_USER_NAME = LE_USER_NAME;
	}

	public DwmsLegalEvidencesDAO(String dbConnection, long LE_PK_ID, String LE_REFERENCE_NUMBER, String LE_DATE,
			long LE_STATE_ID, String LE_USER_NAME, String LE_FILE_PATH, String LE_FILE_NAME, String COD_GRUPO,
			long AD_H_NODE_ID) {
		super(dbConnection);
		this.LE_PK_ID = LE_PK_ID;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.LE_DATE = LE_DATE;
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_USER_NAME = LE_USER_NAME;
		this.LE_FILE_PATH = LE_FILE_PATH;
		this.LE_FILE_NAME = LE_FILE_NAME;
		this.COD_GRUPO = COD_GRUPO;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getLE_PK_ID() {
		return LE_PK_ID;
	}

	public void setLE_PK_ID(long LE_PK_ID) {
		this.LE_PK_ID = LE_PK_ID;
	}

	public String getLE_REFERENCE_NUMBER() {
		return Utiles.esNulo(LE_REFERENCE_NUMBER);
	}

	public void setLE_REFERENCE_NUMBER(String LE_REFERENCE_NUMBER) {
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
	}

	public String getLE_DATE() {
		return Utiles.esNulo(LE_DATE);
	}

	public void setLE_DATE(String LE_DATE) {
		this.LE_DATE = LE_DATE;
	}

	public long getLE_STATE_ID() {
		return LE_STATE_ID;
	}

	public void setLE_STATE_ID(long LE_STATE_ID) {
		this.LE_STATE_ID = LE_STATE_ID;
	}

	public String getLE_USER_NAME() {
		return Utiles.esNulo(LE_USER_NAME);
	}

	public void setLE_USER_NAME(String LE_USER_NAME) {
		this.LE_USER_NAME = LE_USER_NAME;
	}

	public String getLE_FILE_PATH() {
		return Utiles.esNulo(LE_FILE_PATH);
	}

	public void setLE_FILE_PATH(String LE_FILE_PATH) {
		this.LE_FILE_PATH = LE_FILE_PATH;
	}

	public String getLE_FILE_NAME() {
		return Utiles.esNulo(LE_FILE_NAME);
	}

	public void setLE_FILE_NAME(String LE_FILE_NAME) {
		this.LE_FILE_NAME = LE_FILE_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LE_PK_ID = r.getLong("LE_PK_ID");
			LE_REFERENCE_NUMBER = r.getString("LE_REFERENCE_NUMBER");
			LE_DATE = r.getString("LE_DATE");
			LE_STATE_ID = r.getLong("LE_STATE_ID");
			LE_USER_NAME = r.getString("LE_USER_NAME");
			LE_FILE_PATH = r.getString("LE_FILE_PATH");
			LE_FILE_NAME = r.getString("LE_FILE_NAME");
			COD_GRUPO = r.getString("COD_GRUPO");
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
			if (jsonData.has("LE_PK_ID")) {
				LE_PK_ID = jsonData.getLong("LE_PK_ID");
			}

			if (jsonData.has("LE_REFERENCE_NUMBER")) {
				LE_REFERENCE_NUMBER = jsonData.getString("LE_REFERENCE_NUMBER");
			}

			if (jsonData.has("LE_DATE")) {
				LE_DATE = jsonData.getString("LE_DATE");
			}

			if (jsonData.has("LE_STATE_ID")) {
				LE_STATE_ID = jsonData.getLong("LE_STATE_ID");
			}

			if (jsonData.has("LE_USER_NAME")) {
				LE_USER_NAME = jsonData.getString("LE_USER_NAME");
			}

			if (jsonData.has("LE_FILE_PATH")) {
				LE_FILE_PATH = jsonData.getString("LE_FILE_PATH");
			}

			if (jsonData.has("LE_FILE_NAME")) {
				LE_FILE_NAME = jsonData.getString("LE_FILE_NAME");
			}

			if (jsonData.has("COD_GRUPO")) {
				COD_GRUPO = jsonData.getString("COD_GRUPO");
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

		String[] var = { "LE_PK_ID" };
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
				+ " ( LE_REFERENCE_NUMBER, LE_DATE, LE_STATE_ID, LE_USER_NAME, LE_FILE_PATH, LE_FILE_NAME, COD_GRUPO, AD_H_NODE_ID ) Values ( :LE_REFERENCE_NUMBER, :LE_DATE, :LE_STATE_ID, :LE_USER_NAME, :LE_FILE_PATH, :LE_FILE_NAME, :COD_GRUPO, :AD_H_NODE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LE_PK_ID, LE_REFERENCE_NUMBER, LE_DATE, LE_STATE_ID, LE_USER_NAME, LE_FILE_PATH, LE_FILE_NAME, COD_GRUPO, AD_H_NODE_ID ) Values ( :LE_PK_ID, :LE_REFERENCE_NUMBER, :LE_DATE, :LE_STATE_ID, :LE_USER_NAME, :LE_FILE_PATH, :LE_FILE_NAME, :COD_GRUPO, :AD_H_NODE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LE_PK_ID=:LE_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LE_PK_ID=:LE_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LE_PK_ID=:LE_PK_ID," + ALIAS
				+ ".LE_REFERENCE_NUMBER= :LE_REFERENCE_NUMBER ," + ALIAS + ".LE_DATE= :LE_DATE ," + ALIAS
				+ ".LE_STATE_ID= :LE_STATE_ID ," + ALIAS + ".LE_USER_NAME= :LE_USER_NAME ," + ALIAS
				+ ".LE_FILE_PATH= :LE_FILE_PATH ," + ALIAS + ".LE_FILE_NAME= :LE_FILE_NAME ," + ALIAS
				+ ".COD_GRUPO= :COD_GRUPO ," + ALIAS + ".AD_H_NODE_ID= :AD_H_NODE_ID " + " where " + ALIAS
				+ ".LE_PK_ID=:LE_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return DwmsLegalEvidencesBean
	 */
	public DwmsLegalEvidencesBean toBean() throws RdhiDAOException {
		try {
			DwmsLegalEvidencesBean obj = new DwmsLegalEvidencesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
