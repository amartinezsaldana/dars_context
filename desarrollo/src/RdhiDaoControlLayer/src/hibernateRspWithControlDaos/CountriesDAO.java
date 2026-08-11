// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.CountriesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CountriesDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "COUNTRIES";
	public static final String ALIAS = "countries";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int COUNTRY_ID;
	private String COUNTRY_CODE;
	private String COUNTRY_NAME;

	public CountriesDAO() {
	}

	public CountriesDAO(int COUNTRY_ID, String COUNTRY_CODE, String COUNTRY_NAME) {
		this.COUNTRY_ID = COUNTRY_ID;
		this.COUNTRY_CODE = COUNTRY_CODE;
		this.COUNTRY_NAME = COUNTRY_NAME;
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

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COUNTRY_ID = r.getInt("COUNTRY_ID");
			COUNTRY_CODE = r.getString("COUNTRY_CODE");
			COUNTRY_NAME = r.getString("COUNTRY_NAME");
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
		insert = "Insert into " + TABLA
				+ " ( COUNTRY_ID, COUNTRY_CODE, COUNTRY_NAME ) Values ( '"
				+ this.getCOUNTRY_ID() + "', '"
				+ escapeString(this.getCOUNTRY_CODE()) + "', '"
				+ escapeString(this.getCOUNTRY_NAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COUNTRY_ID='" + this.getCOUNTRY_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".COUNTRY_ID='" + this.getCOUNTRY_ID()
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

		ALIAS + ".COUNTRY_ID='" + this.getCOUNTRY_ID() + "'," +

		ALIAS + ".COUNTRY_CODE='" + escapeString(this.getCOUNTRY_CODE())
				+ "', " +

				ALIAS + ".COUNTRY_NAME='"
				+ escapeString(this.getCOUNTRY_NAME()) + "' " +

				" where " + ALIAS + ".COUNTRY_ID='" + this.getCOUNTRY_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".COUNTRY_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COUNTRY_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".COUNTRY_NAME like '%" + filtro + "%' ";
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
