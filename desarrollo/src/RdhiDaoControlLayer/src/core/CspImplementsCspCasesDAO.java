// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.CspImplementsCspCasesBean;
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

public class CspImplementsCspCasesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "CSP_IMPLEMENTS_CSP_CASES";
	public static final String ALIAS = "csp_implements_csp_cases";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CSP_IMP_CSP_CASES_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long CSP_IMP_CSP_CASES_PK_ID;
	private long CSP_ROOT_ID;
	private long CSP_RELATED_ID;
	private long CATALOG_REQ_ID;
	private long MODULE_ID;

	public CspImplementsCspCasesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CspImplementsCspCasesDAO(String dbConnection) {
		super(dbConnection);
	}

	public CspImplementsCspCasesDAO(String dbConnection, long CSP_IMP_CSP_CASES_PK_ID) {
		super(dbConnection);
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public CspImplementsCspCasesDAO(String dbConnection, long CSP_IMP_CSP_CASES_PK_ID, long CSP_ROOT_ID,
			long CSP_RELATED_ID, long CATALOG_REQ_ID, long MODULE_ID) {
		super(dbConnection);
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
		this.CSP_ROOT_ID = CSP_ROOT_ID;
		this.CSP_RELATED_ID = CSP_RELATED_ID;
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public long getCSP_IMP_CSP_CASES_PK_ID() {
		return CSP_IMP_CSP_CASES_PK_ID;
	}

	public void setCSP_IMP_CSP_CASES_PK_ID(long CSP_IMP_CSP_CASES_PK_ID) {
		this.CSP_IMP_CSP_CASES_PK_ID = CSP_IMP_CSP_CASES_PK_ID;
	}

	public long getCSP_ROOT_ID() {
		return CSP_ROOT_ID;
	}

	public void setCSP_ROOT_ID(long CSP_ROOT_ID) {
		this.CSP_ROOT_ID = CSP_ROOT_ID;
	}

	public long getCSP_RELATED_ID() {
		return CSP_RELATED_ID;
	}

	public void setCSP_RELATED_ID(long CSP_RELATED_ID) {
		this.CSP_RELATED_ID = CSP_RELATED_ID;
	}

	public long getCATALOG_REQ_ID() {
		return CATALOG_REQ_ID;
	}

	public void setCATALOG_REQ_ID(long CATALOG_REQ_ID) {
		this.CATALOG_REQ_ID = CATALOG_REQ_ID;
	}

	public long getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(long MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_IMP_CSP_CASES_PK_ID = r.getLong("CSP_IMP_CSP_CASES_PK_ID");
			CSP_ROOT_ID = r.getLong("CSP_ROOT_ID");
			CSP_RELATED_ID = r.getLong("CSP_RELATED_ID");
			CATALOG_REQ_ID = r.getLong("CATALOG_REQ_ID");
			MODULE_ID = r.getLong("MODULE_ID");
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
			if (jsonData.has("CSP_IMP_CSP_CASES_PK_ID")) {
				CSP_IMP_CSP_CASES_PK_ID = jsonData.getLong("CSP_IMP_CSP_CASES_PK_ID");
			}

			if (jsonData.has("CSP_ROOT_ID")) {
				CSP_ROOT_ID = jsonData.getLong("CSP_ROOT_ID");
			}

			if (jsonData.has("CSP_RELATED_ID")) {
				CSP_RELATED_ID = jsonData.getLong("CSP_RELATED_ID");
			}

			if (jsonData.has("CATALOG_REQ_ID")) {
				CATALOG_REQ_ID = jsonData.getLong("CATALOG_REQ_ID");
			}

			if (jsonData.has("MODULE_ID")) {
				MODULE_ID = jsonData.getLong("MODULE_ID");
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

		String[] var = { "CSP_IMP_CSP_CASES_PK_ID" };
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
				+ " ( CSP_ROOT_ID, CSP_RELATED_ID, CATALOG_REQ_ID, MODULE_ID ) Values ( :CSP_ROOT_ID, :CSP_RELATED_ID, :CATALOG_REQ_ID, :MODULE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( CSP_IMP_CSP_CASES_PK_ID, CSP_ROOT_ID, CSP_RELATED_ID, CATALOG_REQ_ID, MODULE_ID ) Values ( :CSP_IMP_CSP_CASES_PK_ID, :CSP_ROOT_ID, :CSP_RELATED_ID, :CATALOG_REQ_ID, :MODULE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where CSP_IMP_CSP_CASES_PK_ID=:CSP_IMP_CSP_CASES_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_IMP_CSP_CASES_PK_ID=:CSP_IMP_CSP_CASES_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".CSP_IMP_CSP_CASES_PK_ID=:CSP_IMP_CSP_CASES_PK_ID," + ALIAS + ".CSP_ROOT_ID= :CSP_ROOT_ID ," + ALIAS
				+ ".CSP_RELATED_ID= :CSP_RELATED_ID ," + ALIAS + ".CATALOG_REQ_ID= :CATALOG_REQ_ID ," + ALIAS
				+ ".MODULE_ID= :MODULE_ID " + " where " + ALIAS + ".CSP_IMP_CSP_CASES_PK_ID=:CSP_IMP_CSP_CASES_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return CspImplementsCspCasesBean
	 */
	public CspImplementsCspCasesBean toBean() throws RdhiDAOException {
		try {
			CspImplementsCspCasesBean obj = new CspImplementsCspCasesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
