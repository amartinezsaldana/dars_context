// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ProvincesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ProvincesDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "PROVINCES";
	public static final String ALIAS = "provinces";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PROVINCE_ID;
	private String PROVINCE_NAME;
	private int COUNTRY_ID;
	private String PROVINCE_CODE;

	public ProvincesDAO() {
	}

	public ProvincesDAO(int PROVINCE_ID, String PROVINCE_NAME, int COUNTRY_ID,
			String PROVINCE_CODE) {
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
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( PROVINCE_ID, PROVINCE_NAME, COUNTRY_ID, PROVINCE_CODE ) Values ( '"
				+ this.getPROVINCE_ID() + "', '"
				+ escapeString(this.getPROVINCE_NAME()) + "', '"
				+ this.getCOUNTRY_ID() + "', '"
				+ escapeString(this.getPROVINCE_CODE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PROVINCE_ID='" + this.getPROVINCE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PROVINCE_ID='" + this.getPROVINCE_ID()
				+ "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PROVINCE_ID='" + this.getPROVINCE_ID() + "'," +

		ALIAS + ".PROVINCE_NAME='" + escapeString(this.getPROVINCE_NAME())
				+ "', " +

				ALIAS + ".COUNTRY_ID='" + this.getCOUNTRY_ID() + "'," +

				ALIAS + ".PROVINCE_CODE='"
				+ escapeString(this.getPROVINCE_CODE()) + "' " +

				" where " + ALIAS + ".PROVINCE_ID='" + this.getPROVINCE_ID()
				+ "' ";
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
