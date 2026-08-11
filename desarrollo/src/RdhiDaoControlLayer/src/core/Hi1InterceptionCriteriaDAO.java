// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.Hi1InterceptionCriteriaBean;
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

public class Hi1InterceptionCriteriaDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_INTERCEPTION_CRITERIA";
	public static final String ALIAS = "hi1_interception_criteria";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INTERCEPTION_CRITERIA_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INTERCEPTION_CRITERIA_ID;
	private String INTERCEPTION_CRITERIA_DESC;
	private String INPUT_FIELD_TYPE_VALUE;
	private String INPUT_FIELD_TYPE_DESC;
	private long HI1_REQUEST_TYPE_ID;

	public Hi1InterceptionCriteriaDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Hi1InterceptionCriteriaDAO(String dbConnection) {
		super(dbConnection);
	}

	public Hi1InterceptionCriteriaDAO(String dbConnection, long INTERCEPTION_CRITERIA_ID) {
		super(dbConnection);
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public Hi1InterceptionCriteriaDAO(String dbConnection, long INTERCEPTION_CRITERIA_ID,
			String INTERCEPTION_CRITERIA_DESC, String INPUT_FIELD_TYPE_VALUE, String INPUT_FIELD_TYPE_DESC,
			long HI1_REQUEST_TYPE_ID) {
		super(dbConnection);
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
		this.INTERCEPTION_CRITERIA_DESC = INTERCEPTION_CRITERIA_DESC;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public long getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(long INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public String getINTERCEPTION_CRITERIA_DESC() {
		return Utiles.esNulo(INTERCEPTION_CRITERIA_DESC);
	}

	public void setINTERCEPTION_CRITERIA_DESC(String INTERCEPTION_CRITERIA_DESC) {
		this.INTERCEPTION_CRITERIA_DESC = INTERCEPTION_CRITERIA_DESC;
	}

	public String getINPUT_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_VALUE);
	}

	public void setINPUT_FIELD_TYPE_VALUE(String INPUT_FIELD_TYPE_VALUE) {
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
	}

	public String getINPUT_FIELD_TYPE_DESC() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_DESC);
	}

	public void setINPUT_FIELD_TYPE_DESC(String INPUT_FIELD_TYPE_DESC) {
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
	}

	public long getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}

	public void setHI1_REQUEST_TYPE_ID(long HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTERCEPTION_CRITERIA_ID = r.getLong("INTERCEPTION_CRITERIA_ID");
			INTERCEPTION_CRITERIA_DESC = r.getString("INTERCEPTION_CRITERIA_DESC");
			INPUT_FIELD_TYPE_VALUE = r.getString("INPUT_FIELD_TYPE_VALUE");
			INPUT_FIELD_TYPE_DESC = r.getString("INPUT_FIELD_TYPE_DESC");
			HI1_REQUEST_TYPE_ID = r.getLong("HI1_REQUEST_TYPE_ID");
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
			if (jsonData.has("INTERCEPTION_CRITERIA_ID")) {
				INTERCEPTION_CRITERIA_ID = jsonData.getLong("INTERCEPTION_CRITERIA_ID");
			}

			if (jsonData.has("INTERCEPTION_CRITERIA_DESC")) {
				INTERCEPTION_CRITERIA_DESC = jsonData.getString("INTERCEPTION_CRITERIA_DESC");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_VALUE")) {
				INPUT_FIELD_TYPE_VALUE = jsonData.getString("INPUT_FIELD_TYPE_VALUE");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_DESC")) {
				INPUT_FIELD_TYPE_DESC = jsonData.getString("INPUT_FIELD_TYPE_DESC");
			}

			if (jsonData.has("HI1_REQUEST_TYPE_ID")) {
				HI1_REQUEST_TYPE_ID = jsonData.getLong("HI1_REQUEST_TYPE_ID");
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

		String[] var = { "INTERCEPTION_CRITERIA_ID" };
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
				+ " ( INTERCEPTION_CRITERIA_DESC, INPUT_FIELD_TYPE_VALUE, INPUT_FIELD_TYPE_DESC, HI1_REQUEST_TYPE_ID ) Values ( :INTERCEPTION_CRITERIA_DESC, :INPUT_FIELD_TYPE_VALUE, :INPUT_FIELD_TYPE_DESC, :HI1_REQUEST_TYPE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INTERCEPTION_CRITERIA_ID, INTERCEPTION_CRITERIA_DESC, INPUT_FIELD_TYPE_VALUE, INPUT_FIELD_TYPE_DESC, HI1_REQUEST_TYPE_ID ) Values ( :INTERCEPTION_CRITERIA_ID, :INTERCEPTION_CRITERIA_DESC, :INPUT_FIELD_TYPE_VALUE, :INPUT_FIELD_TYPE_DESC, :HI1_REQUEST_TYPE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INTERCEPTION_CRITERIA_ID=:INTERCEPTION_CRITERIA_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID=:INTERCEPTION_CRITERIA_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID=:INTERCEPTION_CRITERIA_ID," + ALIAS
				+ ".INTERCEPTION_CRITERIA_DESC= :INTERCEPTION_CRITERIA_DESC ," + ALIAS
				+ ".INPUT_FIELD_TYPE_VALUE= :INPUT_FIELD_TYPE_VALUE ," + ALIAS
				+ ".INPUT_FIELD_TYPE_DESC= :INPUT_FIELD_TYPE_DESC ," + ALIAS
				+ ".HI1_REQUEST_TYPE_ID= :HI1_REQUEST_TYPE_ID " + " where " + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID=:INTERCEPTION_CRITERIA_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Hi1InterceptionCriteriaBean
	 */
	public Hi1InterceptionCriteriaBean toBean() throws RdhiDAOException {
		try {
			Hi1InterceptionCriteriaBean obj = new Hi1InterceptionCriteriaBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
