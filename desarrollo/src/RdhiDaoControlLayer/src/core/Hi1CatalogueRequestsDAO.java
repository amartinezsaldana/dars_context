// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1CatalogueRequestsBean;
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

public class Hi1CatalogueRequestsDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_CATALOGUE_REQUESTS";
	public static final String ALIAS = "hi1_catalogue_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "HI1_CATALOGUE_REQUEST_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long HI1_CATALOGUE_REQUEST_ID;
	private String CR_VALUE;
	private String CR_SHOW;
	private long HI1_FILE_TYPE_ID;
	private long INPUT_FIELD_TYPE_ID;
	private long INTERCEPTION_CRITERIA_ID;

	public Hi1CatalogueRequestsDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1CatalogueRequestsDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1CatalogueRequestsDAO(String dbConnection, long HI1_CATALOGUE_REQUEST_ID) {
		super(dbConnection);
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
	}

	public Hi1CatalogueRequestsDAO(String dbConnection, long HI1_CATALOGUE_REQUEST_ID, String CR_VALUE, String CR_SHOW,
			long HI1_FILE_TYPE_ID, long INPUT_FIELD_TYPE_ID, long INTERCEPTION_CRITERIA_ID) {
		super(dbConnection);
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
		this.CR_VALUE = CR_VALUE;
		this.CR_SHOW = CR_SHOW;
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public long getHI1_CATALOGUE_REQUEST_ID() {
		return HI1_CATALOGUE_REQUEST_ID;
	}

	public void setHI1_CATALOGUE_REQUEST_ID(long HI1_CATALOGUE_REQUEST_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
	}

	public String getCR_VALUE() {
		return Utiles.esNulo(CR_VALUE);
	}

	public void setCR_VALUE(String CR_VALUE) {
		this.CR_VALUE = CR_VALUE;
	}

	public String getCR_SHOW() {
		return Utiles.esNulo(CR_SHOW);
	}

	public void setCR_SHOW(String CR_SHOW) {
		this.CR_SHOW = CR_SHOW;
	}

	public long getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}

	public void setHI1_FILE_TYPE_ID(long HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_CATALOGUE_REQUEST_ID = r.getLong("HI1_CATALOGUE_REQUEST_ID");
			CR_VALUE = r.getString("CR_VALUE");
			CR_SHOW = r.getString("CR_SHOW");
			HI1_FILE_TYPE_ID = r.getLong("HI1_FILE_TYPE_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			INTERCEPTION_CRITERIA_ID = r.getLong("INTERCEPTION_CRITERIA_ID");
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
			if (jsonData.has("HI1_CATALOGUE_REQUEST_ID")) {
				HI1_CATALOGUE_REQUEST_ID = jsonData.getLong("HI1_CATALOGUE_REQUEST_ID");
			}

			if (jsonData.has("CR_VALUE")) {
				CR_VALUE = jsonData.getString("CR_VALUE");
			}

			if (jsonData.has("CR_SHOW")) {
				CR_SHOW = jsonData.getString("CR_SHOW");
			}

			if (jsonData.has("HI1_FILE_TYPE_ID")) {
				HI1_FILE_TYPE_ID = jsonData.getLong("HI1_FILE_TYPE_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("INTERCEPTION_CRITERIA_ID")) {
				INTERCEPTION_CRITERIA_ID = jsonData.getLong("INTERCEPTION_CRITERIA_ID");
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

		String[] var = { "HI1_CATALOGUE_REQUEST_ID" };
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
				+ " ( CR_VALUE, CR_SHOW, HI1_FILE_TYPE_ID, INPUT_FIELD_TYPE_ID, INTERCEPTION_CRITERIA_ID ) Values ( :CR_VALUE, :CR_SHOW, :HI1_FILE_TYPE_ID, :INPUT_FIELD_TYPE_ID, :INTERCEPTION_CRITERIA_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( HI1_CATALOGUE_REQUEST_ID, CR_VALUE, CR_SHOW, HI1_FILE_TYPE_ID, INPUT_FIELD_TYPE_ID, INTERCEPTION_CRITERIA_ID ) Values ( :HI1_CATALOGUE_REQUEST_ID, :CR_VALUE, :CR_SHOW, :HI1_FILE_TYPE_ID, :INPUT_FIELD_TYPE_ID, :INTERCEPTION_CRITERIA_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where HI1_CATALOGUE_REQUEST_ID=:HI1_CATALOGUE_REQUEST_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_CATALOGUE_REQUEST_ID=:HI1_CATALOGUE_REQUEST_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".HI1_CATALOGUE_REQUEST_ID=:HI1_CATALOGUE_REQUEST_ID," + ALIAS + ".CR_VALUE= :CR_VALUE ," + ALIAS
				+ ".CR_SHOW= :CR_SHOW ," + ALIAS + ".HI1_FILE_TYPE_ID= :HI1_FILE_TYPE_ID ," + ALIAS
				+ ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID= :INTERCEPTION_CRITERIA_ID " + " where " + ALIAS
				+ ".HI1_CATALOGUE_REQUEST_ID=:HI1_CATALOGUE_REQUEST_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1CatalogueRequestsBean
	 */
	public Hi1CatalogueRequestsBean toBean() throws RdhiDAOException {
		try {
			Hi1CatalogueRequestsBean obj = new Hi1CatalogueRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
