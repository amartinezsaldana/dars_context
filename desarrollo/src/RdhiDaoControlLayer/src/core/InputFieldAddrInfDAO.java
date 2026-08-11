// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.InputFieldAddrInfBean;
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

public class InputFieldAddrInfDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "INPUT_FIELD_ADDR_INF";
	public static final String ALIAS = "input_field_addr_inf";

	public static final String PRIMARY_KEY_COLUMN_NAME = "INPUT_FIELD_ADD_INF_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long INPUT_FIELD_ADD_INF_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String FLAT_NUMBER;
	private String BUILDING_NAME;
	private String BUILDING_NUMBER;
	private String STREET_NAME;
	private String PO_BOX;
	private String POSTAL_CODE;
	private String PROVINCE_CODE;
	private String TOWN_CODE;
	private String COUNTRY_CODE;

	public InputFieldAddrInfDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public InputFieldAddrInfDAO(String dbConnection) {
		super(dbConnection);
	}

	public InputFieldAddrInfDAO(String dbConnection, long INPUT_FIELD_ADD_INF_ID, long INPUT_FIELD_TYPE_ID) {
		super(dbConnection);
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldAddrInfDAO(String dbConnection, long INPUT_FIELD_ADD_INF_ID, long INPUT_FIELD_TYPE_ID,
			String FLAT_NUMBER, String BUILDING_NAME, String BUILDING_NUMBER, String STREET_NAME, String PO_BOX,
			String POSTAL_CODE, String PROVINCE_CODE, String TOWN_CODE, String COUNTRY_CODE) {
		super(dbConnection);
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.FLAT_NUMBER = FLAT_NUMBER;
		this.BUILDING_NAME = BUILDING_NAME;
		this.BUILDING_NUMBER = BUILDING_NUMBER;
		this.STREET_NAME = STREET_NAME;
		this.PO_BOX = PO_BOX;
		this.POSTAL_CODE = POSTAL_CODE;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public long getINPUT_FIELD_ADD_INF_ID() {
		return INPUT_FIELD_ADD_INF_ID;
	}

	public void setINPUT_FIELD_ADD_INF_ID(long INPUT_FIELD_ADD_INF_ID) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getFLAT_NUMBER() {
		return Utiles.esNulo(FLAT_NUMBER);
	}

	public void setFLAT_NUMBER(String FLAT_NUMBER) {
		this.FLAT_NUMBER = FLAT_NUMBER;
	}

	public String getBUILDING_NAME() {
		return Utiles.esNulo(BUILDING_NAME);
	}

	public void setBUILDING_NAME(String BUILDING_NAME) {
		this.BUILDING_NAME = BUILDING_NAME;
	}

	public String getBUILDING_NUMBER() {
		return Utiles.esNulo(BUILDING_NUMBER);
	}

	public void setBUILDING_NUMBER(String BUILDING_NUMBER) {
		this.BUILDING_NUMBER = BUILDING_NUMBER;
	}

	public String getSTREET_NAME() {
		return Utiles.esNulo(STREET_NAME);
	}

	public void setSTREET_NAME(String STREET_NAME) {
		this.STREET_NAME = STREET_NAME;
	}

	public String getPO_BOX() {
		return Utiles.esNulo(PO_BOX);
	}

	public void setPO_BOX(String PO_BOX) {
		this.PO_BOX = PO_BOX;
	}

	public String getPOSTAL_CODE() {
		return Utiles.esNulo(POSTAL_CODE);
	}

	public void setPOSTAL_CODE(String POSTAL_CODE) {
		this.POSTAL_CODE = POSTAL_CODE;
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

	public String getCOUNTRY_CODE() {
		return Utiles.esNulo(COUNTRY_CODE);
	}

	public void setCOUNTRY_CODE(String COUNTRY_CODE) {
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_ADD_INF_ID = r.getLong("INPUT_FIELD_ADD_INF_ID");
			INPUT_FIELD_TYPE_ID = r.getLong("INPUT_FIELD_TYPE_ID");
			FLAT_NUMBER = r.getString("FLAT_NUMBER");
			BUILDING_NAME = r.getString("BUILDING_NAME");
			BUILDING_NUMBER = r.getString("BUILDING_NUMBER");
			STREET_NAME = r.getString("STREET_NAME");
			PO_BOX = r.getString("PO_BOX");
			POSTAL_CODE = r.getString("POSTAL_CODE");
			PROVINCE_CODE = r.getString("PROVINCE_CODE");
			TOWN_CODE = r.getString("TOWN_CODE");
			COUNTRY_CODE = r.getString("COUNTRY_CODE");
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
			if (jsonData.has("INPUT_FIELD_ADD_INF_ID")) {
				INPUT_FIELD_ADD_INF_ID = jsonData.getLong("INPUT_FIELD_ADD_INF_ID");
			}

			if (jsonData.has("INPUT_FIELD_TYPE_ID")) {
				INPUT_FIELD_TYPE_ID = jsonData.getLong("INPUT_FIELD_TYPE_ID");
			}

			if (jsonData.has("FLAT_NUMBER")) {
				FLAT_NUMBER = jsonData.getString("FLAT_NUMBER");
			}

			if (jsonData.has("BUILDING_NAME")) {
				BUILDING_NAME = jsonData.getString("BUILDING_NAME");
			}

			if (jsonData.has("BUILDING_NUMBER")) {
				BUILDING_NUMBER = jsonData.getString("BUILDING_NUMBER");
			}

			if (jsonData.has("STREET_NAME")) {
				STREET_NAME = jsonData.getString("STREET_NAME");
			}

			if (jsonData.has("PO_BOX")) {
				PO_BOX = jsonData.getString("PO_BOX");
			}

			if (jsonData.has("POSTAL_CODE")) {
				POSTAL_CODE = jsonData.getString("POSTAL_CODE");
			}

			if (jsonData.has("PROVINCE_CODE")) {
				PROVINCE_CODE = jsonData.getString("PROVINCE_CODE");
			}

			if (jsonData.has("TOWN_CODE")) {
				TOWN_CODE = jsonData.getString("TOWN_CODE");
			}

			if (jsonData.has("COUNTRY_CODE")) {
				COUNTRY_CODE = jsonData.getString("COUNTRY_CODE");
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

		String[] var = { "INPUT_FIELD_ADD_INF_ID" };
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
				+ " ( INPUT_FIELD_TYPE_ID, FLAT_NUMBER, BUILDING_NAME, BUILDING_NUMBER, STREET_NAME, PO_BOX, POSTAL_CODE, PROVINCE_CODE, TOWN_CODE, COUNTRY_CODE ) Values ( :INPUT_FIELD_TYPE_ID, :FLAT_NUMBER, :BUILDING_NAME, :BUILDING_NUMBER, :STREET_NAME, :PO_BOX, :POSTAL_CODE, :PROVINCE_CODE, :TOWN_CODE, :COUNTRY_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( INPUT_FIELD_ADD_INF_ID, INPUT_FIELD_TYPE_ID, FLAT_NUMBER, BUILDING_NAME, BUILDING_NUMBER, STREET_NAME, PO_BOX, POSTAL_CODE, PROVINCE_CODE, TOWN_CODE, COUNTRY_CODE ) Values ( :INPUT_FIELD_ADD_INF_ID, :INPUT_FIELD_TYPE_ID, :FLAT_NUMBER, :BUILDING_NAME, :BUILDING_NUMBER, :STREET_NAME, :PO_BOX, :POSTAL_CODE, :PROVINCE_CODE, :TOWN_CODE, :COUNTRY_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where INPUT_FIELD_ADD_INF_ID=:INPUT_FIELD_ADD_INF_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_ADD_INF_ID=:INPUT_FIELD_ADD_INF_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".INPUT_FIELD_ADD_INF_ID=:INPUT_FIELD_ADD_INF_ID,"
				+ ALIAS + ".INPUT_FIELD_TYPE_ID= :INPUT_FIELD_TYPE_ID ," + ALIAS + ".FLAT_NUMBER= :FLAT_NUMBER ,"
				+ ALIAS + ".BUILDING_NAME= :BUILDING_NAME ," + ALIAS + ".BUILDING_NUMBER= :BUILDING_NUMBER ," + ALIAS
				+ ".STREET_NAME= :STREET_NAME ," + ALIAS + ".PO_BOX= :PO_BOX ," + ALIAS + ".POSTAL_CODE= :POSTAL_CODE ,"
				+ ALIAS + ".PROVINCE_CODE= :PROVINCE_CODE ," + ALIAS + ".TOWN_CODE= :TOWN_CODE ," + ALIAS
				+ ".COUNTRY_CODE= :COUNTRY_CODE " + " where " + ALIAS
				+ ".INPUT_FIELD_ADD_INF_ID=:INPUT_FIELD_ADD_INF_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return InputFieldAddrInfBean
	 */
	public InputFieldAddrInfBean toBean() throws RdhiDAOException {
		try {
			InputFieldAddrInfBean obj = new InputFieldAddrInfBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
