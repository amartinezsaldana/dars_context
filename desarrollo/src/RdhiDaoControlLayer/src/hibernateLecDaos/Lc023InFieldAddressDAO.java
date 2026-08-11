// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc023InFieldAddressBean;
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

public class Lc023InFieldAddressDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC023_IN_FIELD_ADDRESS";
	public static final String ALIAS = "lc023_in_field_address";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC023_LC019_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC023_LC019_ID;
	private String LC023_FLAT_NUMBER;
	private String LC023_BUILDING_NAME;
	private String LC023_BUILDING_NUMBER;
	private String LC023_STREET_NAME;
	private String LC023_PO_BOX;
	private String LC023_POSTAL_CODE;
	private String LC023_PROVINCE_CODE;
	private String LC023_TOWN_CODE;
	private String LC023_COUNTRY_CODE;

	public Lc023InFieldAddressDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc023InFieldAddressDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc023InFieldAddressDAO(String dbConnection, long LC023_LC019_ID) {
		super(dbConnection);
		this.LC023_LC019_ID = LC023_LC019_ID;
	}

	public Lc023InFieldAddressDAO(String dbConnection, long LC023_LC019_ID, String LC023_FLAT_NUMBER,
			String LC023_BUILDING_NAME, String LC023_BUILDING_NUMBER, String LC023_STREET_NAME, String LC023_PO_BOX,
			String LC023_POSTAL_CODE, String LC023_PROVINCE_CODE, String LC023_TOWN_CODE, String LC023_COUNTRY_CODE) {
		super(dbConnection);
		this.LC023_LC019_ID = LC023_LC019_ID;
		this.LC023_FLAT_NUMBER = LC023_FLAT_NUMBER;
		this.LC023_BUILDING_NAME = LC023_BUILDING_NAME;
		this.LC023_BUILDING_NUMBER = LC023_BUILDING_NUMBER;
		this.LC023_STREET_NAME = LC023_STREET_NAME;
		this.LC023_PO_BOX = LC023_PO_BOX;
		this.LC023_POSTAL_CODE = LC023_POSTAL_CODE;
		this.LC023_PROVINCE_CODE = LC023_PROVINCE_CODE;
		this.LC023_TOWN_CODE = LC023_TOWN_CODE;
		this.LC023_COUNTRY_CODE = LC023_COUNTRY_CODE;
	}

	public long getLC023_LC019_ID() {
		return LC023_LC019_ID;
	}

	public void setLC023_LC019_ID(long LC023_LC019_ID) {
		this.LC023_LC019_ID = LC023_LC019_ID;
	}

	public String getLC023_FLAT_NUMBER() {
		return Utiles.esNulo(LC023_FLAT_NUMBER);
	}

	public void setLC023_FLAT_NUMBER(String LC023_FLAT_NUMBER) {
		this.LC023_FLAT_NUMBER = LC023_FLAT_NUMBER;
	}

	public String getLC023_BUILDING_NAME() {
		return Utiles.esNulo(LC023_BUILDING_NAME);
	}

	public void setLC023_BUILDING_NAME(String LC023_BUILDING_NAME) {
		this.LC023_BUILDING_NAME = LC023_BUILDING_NAME;
	}

	public String getLC023_BUILDING_NUMBER() {
		return Utiles.esNulo(LC023_BUILDING_NUMBER);
	}

	public void setLC023_BUILDING_NUMBER(String LC023_BUILDING_NUMBER) {
		this.LC023_BUILDING_NUMBER = LC023_BUILDING_NUMBER;
	}

	public String getLC023_STREET_NAME() {
		return Utiles.esNulo(LC023_STREET_NAME);
	}

	public void setLC023_STREET_NAME(String LC023_STREET_NAME) {
		this.LC023_STREET_NAME = LC023_STREET_NAME;
	}

	public String getLC023_PO_BOX() {
		return Utiles.esNulo(LC023_PO_BOX);
	}

	public void setLC023_PO_BOX(String LC023_PO_BOX) {
		this.LC023_PO_BOX = LC023_PO_BOX;
	}

	public String getLC023_POSTAL_CODE() {
		return Utiles.esNulo(LC023_POSTAL_CODE);
	}

	public void setLC023_POSTAL_CODE(String LC023_POSTAL_CODE) {
		this.LC023_POSTAL_CODE = LC023_POSTAL_CODE;
	}

	public String getLC023_PROVINCE_CODE() {
		return Utiles.esNulo(LC023_PROVINCE_CODE);
	}

	public void setLC023_PROVINCE_CODE(String LC023_PROVINCE_CODE) {
		this.LC023_PROVINCE_CODE = LC023_PROVINCE_CODE;
	}

	public String getLC023_TOWN_CODE() {
		return Utiles.esNulo(LC023_TOWN_CODE);
	}

	public void setLC023_TOWN_CODE(String LC023_TOWN_CODE) {
		this.LC023_TOWN_CODE = LC023_TOWN_CODE;
	}

	public String getLC023_COUNTRY_CODE() {
		return Utiles.esNulo(LC023_COUNTRY_CODE);
	}

	public void setLC023_COUNTRY_CODE(String LC023_COUNTRY_CODE) {
		this.LC023_COUNTRY_CODE = LC023_COUNTRY_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC023_LC019_ID = r.getLong("LC023_LC019_ID");
			LC023_FLAT_NUMBER = r.getString("LC023_FLAT_NUMBER");
			LC023_BUILDING_NAME = r.getString("LC023_BUILDING_NAME");
			LC023_BUILDING_NUMBER = r.getString("LC023_BUILDING_NUMBER");
			LC023_STREET_NAME = r.getString("LC023_STREET_NAME");
			LC023_PO_BOX = r.getString("LC023_PO_BOX");
			LC023_POSTAL_CODE = r.getString("LC023_POSTAL_CODE");
			LC023_PROVINCE_CODE = r.getString("LC023_PROVINCE_CODE");
			LC023_TOWN_CODE = r.getString("LC023_TOWN_CODE");
			LC023_COUNTRY_CODE = r.getString("LC023_COUNTRY_CODE");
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
			if (jsonData.has("LC023_LC019_ID")) {
				LC023_LC019_ID = jsonData.getLong("LC023_LC019_ID");
			}

			if (jsonData.has("LC023_FLAT_NUMBER")) {
				LC023_FLAT_NUMBER = jsonData.getString("LC023_FLAT_NUMBER");
			}

			if (jsonData.has("LC023_BUILDING_NAME")) {
				LC023_BUILDING_NAME = jsonData.getString("LC023_BUILDING_NAME");
			}

			if (jsonData.has("LC023_BUILDING_NUMBER")) {
				LC023_BUILDING_NUMBER = jsonData.getString("LC023_BUILDING_NUMBER");
			}

			if (jsonData.has("LC023_STREET_NAME")) {
				LC023_STREET_NAME = jsonData.getString("LC023_STREET_NAME");
			}

			if (jsonData.has("LC023_PO_BOX")) {
				LC023_PO_BOX = jsonData.getString("LC023_PO_BOX");
			}

			if (jsonData.has("LC023_POSTAL_CODE")) {
				LC023_POSTAL_CODE = jsonData.getString("LC023_POSTAL_CODE");
			}

			if (jsonData.has("LC023_PROVINCE_CODE")) {
				LC023_PROVINCE_CODE = jsonData.getString("LC023_PROVINCE_CODE");
			}

			if (jsonData.has("LC023_TOWN_CODE")) {
				LC023_TOWN_CODE = jsonData.getString("LC023_TOWN_CODE");
			}

			if (jsonData.has("LC023_COUNTRY_CODE")) {
				LC023_COUNTRY_CODE = jsonData.getString("LC023_COUNTRY_CODE");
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

		String[] var = { "LC023_LC019_ID" };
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
				+ " ( LC023_FLAT_NUMBER, LC023_BUILDING_NAME, LC023_BUILDING_NUMBER, LC023_STREET_NAME, LC023_PO_BOX, LC023_POSTAL_CODE, LC023_PROVINCE_CODE, LC023_TOWN_CODE, LC023_COUNTRY_CODE ) Values ( :LC023_FLAT_NUMBER, :LC023_BUILDING_NAME, :LC023_BUILDING_NUMBER, :LC023_STREET_NAME, :LC023_PO_BOX, :LC023_POSTAL_CODE, :LC023_PROVINCE_CODE, :LC023_TOWN_CODE, :LC023_COUNTRY_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC023_LC019_ID, LC023_FLAT_NUMBER, LC023_BUILDING_NAME, LC023_BUILDING_NUMBER, LC023_STREET_NAME, LC023_PO_BOX, LC023_POSTAL_CODE, LC023_PROVINCE_CODE, LC023_TOWN_CODE, LC023_COUNTRY_CODE ) Values ( :LC023_LC019_ID, :LC023_FLAT_NUMBER, :LC023_BUILDING_NAME, :LC023_BUILDING_NUMBER, :LC023_STREET_NAME, :LC023_PO_BOX, :LC023_POSTAL_CODE, :LC023_PROVINCE_CODE, :LC023_TOWN_CODE, :LC023_COUNTRY_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC023_LC019_ID=:LC023_LC019_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC023_LC019_ID=:LC023_LC019_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC023_LC019_ID=:LC023_LC019_ID," + ALIAS
				+ ".LC023_FLAT_NUMBER= :LC023_FLAT_NUMBER ," + ALIAS + ".LC023_BUILDING_NAME= :LC023_BUILDING_NAME ,"
				+ ALIAS + ".LC023_BUILDING_NUMBER= :LC023_BUILDING_NUMBER ," + ALIAS
				+ ".LC023_STREET_NAME= :LC023_STREET_NAME ," + ALIAS + ".LC023_PO_BOX= :LC023_PO_BOX ," + ALIAS
				+ ".LC023_POSTAL_CODE= :LC023_POSTAL_CODE ," + ALIAS + ".LC023_PROVINCE_CODE= :LC023_PROVINCE_CODE ,"
				+ ALIAS + ".LC023_TOWN_CODE= :LC023_TOWN_CODE ," + ALIAS + ".LC023_COUNTRY_CODE= :LC023_COUNTRY_CODE "
				+ " where " + ALIAS + ".LC023_LC019_ID=:LC023_LC019_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc023InFieldAddressBean
	 */
	public Lc023InFieldAddressBean toBean() throws RdhiDAOException {
		try {
			Lc023InFieldAddressBean obj = new Lc023InFieldAddressBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
