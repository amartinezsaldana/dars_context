// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.CountriesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class CountriesDAO extends AbstractDAO {

	public static final String TABLA = "COUNTRIES";
	public static final String ALIAS = "countries";
	public static final String PRIMARY_KEY_COLUMN_NAME = "COUNTRY_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int COUNTRY_ID;
	private String COUNTRY_CODE;
	private String COUNTRY_NAME;
	private String PHONE_CODE;

	public CountriesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public CountriesDAO(int COUNTRY_ID, String COUNTRY_CODE, String COUNTRY_NAME) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.COUNTRY_ID = COUNTRY_ID;
		this.COUNTRY_CODE = COUNTRY_CODE;
		this.COUNTRY_NAME = COUNTRY_NAME;
	}

	public CountriesDAO(int COUNTRY_ID, String COUNTRY_CODE,
			String COUNTRY_NAME, String PHONE_CODE) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.COUNTRY_ID = COUNTRY_ID;
		this.COUNTRY_CODE = COUNTRY_CODE;
		this.COUNTRY_NAME = COUNTRY_NAME;
		this.PHONE_CODE = PHONE_CODE;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getCOUNTRY_CODE() {
		return Utiles.esNulo(COUNTRY_CODE);
	}

	public void setCOUNTRY_CODE(String COUNTRY_CODE) {
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public String getCOUNTRY_NAME() {
		return Utiles.esNulo(COUNTRY_NAME);
	}

	public void setCOUNTRY_NAME(String COUNTRY_NAME) {
		this.COUNTRY_NAME = COUNTRY_NAME;
	}

	public String getPHONE_CODE() {
		return Utiles.esNulo(PHONE_CODE);
	}

	public void setPHONE_CODE(String PHONE_CODE) {
		this.PHONE_CODE = PHONE_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COUNTRY_ID = r.getInt("COUNTRY_ID");
			COUNTRY_CODE = r.getString("COUNTRY_CODE");
			COUNTRY_NAME = r.getString("COUNTRY_NAME");
			PHONE_CODE = r.getString("PHONE_CODE");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}

	/**  
	 * Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	 */
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.containsKey(COUNTRY_ID)) {
				COUNTRY_ID = jsonData.getInt("COUNTRY_ID");
			}
			if (jsonData.containsKey(COUNTRY_CODE)) {
				COUNTRY_CODE = jsonData.getString("COUNTRY_CODE");
			}
			if (jsonData.containsKey(COUNTRY_NAME)) {
				COUNTRY_NAME = jsonData.getString("COUNTRY_NAME");
			}
			if (jsonData.containsKey(PHONE_CODE)) {
				PHONE_CODE = jsonData.getString("PHONE_CODE");
			}
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( COUNTRY_ID, COUNTRY_CODE, COUNTRY_NAME, PHONE_CODE ) Values ( :COUNTRY_ID, :COUNTRY_CODE, :COUNTRY_NAME, :PHONE_CODE )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COUNTRY_ID=:COUNTRY_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".COUNTRY_ID= :COUNTRY_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".COUNTRY_ID= :COUNTRY_ID ," + ALIAS
				+ ".COUNTRY_CODE= :COUNTRY_CODE ," + ALIAS
				+ ".COUNTRY_NAME= :COUNTRY_NAME ," + ALIAS
				+ ".PHONE_CODE= :PHONE_CODE " + " where " + ALIAS
				+ ".COUNTRY_ID= :COUNTRY_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".COUNTRY_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COUNTRY_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".COUNTRY_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".PHONE_CODE like '%" + filtro + "%' ";
	}

	public CountriesBean toBean() throws RdhiDAOException {
		try {
			CountriesBean obj = new CountriesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
