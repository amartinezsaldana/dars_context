// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.ProvincesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class ProvincesDAO extends AbstractDAO {

	public static final String TABLA = "PROVINCES";
	public static final String ALIAS = "provinces";
	public static final String PRIMARY_KEY_COLUMN_NAME = "PROVINCE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int PROVINCE_ID;
	private String PROVINCE_NAME;
	private int COUNTRY_ID;
	private String PROVINCE_CODE;

	public ProvincesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public ProvincesDAO(int PROVINCE_ID, String PROVINCE_NAME, int COUNTRY_ID,
			String PROVINCE_CODE) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.PROVINCE_ID = PROVINCE_ID;
		this.PROVINCE_NAME = PROVINCE_NAME;
		this.COUNTRY_ID = COUNTRY_ID;
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public int getPROVINCE_ID() {
		return PROVINCE_ID;
	}

	public void setPROVINCE_ID(int PROVINCE_ID) {
		this.PROVINCE_ID = PROVINCE_ID;
	}

	public String getPROVINCE_NAME() {
		return Utiles.esNulo(PROVINCE_NAME);
	}

	public void setPROVINCE_NAME(String PROVINCE_NAME) {
		this.PROVINCE_NAME = PROVINCE_NAME;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);
	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PROVINCE_ID = r.getInt("PROVINCE_ID");
			PROVINCE_NAME = r.getString("PROVINCE_NAME");
			COUNTRY_ID = r.getInt("COUNTRY_ID");
			PROVINCE_CODE = r.getString("PROVINCE_CODE");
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
			if (jsonData.containsKey(PROVINCE_ID)) {
				PROVINCE_ID = jsonData.getInt("PROVINCE_ID");
			}
			if (jsonData.containsKey(PROVINCE_NAME)) {
				PROVINCE_NAME = jsonData.getString("PROVINCE_NAME");
			}
			if (jsonData.containsKey(COUNTRY_ID)) {
				COUNTRY_ID = jsonData.getInt("COUNTRY_ID");
			}
			if (jsonData.containsKey(PROVINCE_CODE)) {
				PROVINCE_CODE = jsonData.getString("PROVINCE_CODE");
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
				+ " ( PROVINCE_ID, PROVINCE_NAME, COUNTRY_ID, PROVINCE_CODE ) Values ( :PROVINCE_ID, :PROVINCE_NAME, :COUNTRY_ID, :PROVINCE_CODE )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PROVINCE_ID=:PROVINCE_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PROVINCE_ID= :PROVINCE_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PROVINCE_ID= :PROVINCE_ID ," + ALIAS
				+ ".PROVINCE_NAME= :PROVINCE_NAME ," + ALIAS
				+ ".COUNTRY_ID= :COUNTRY_ID ," + ALIAS
				+ ".PROVINCE_CODE= :PROVINCE_CODE " + " where " + ALIAS
				+ ".PROVINCE_ID= :PROVINCE_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PROVINCE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".PROVINCE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".COUNTRY_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCE_CODE like '%" + filtro + "%' ";
	}

	public ProvincesBean toBean() throws RdhiDAOException {
		try {
			ProvincesBean obj = new ProvincesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
