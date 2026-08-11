// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.CspStatusBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CspStatusDAO extends AbstractRdhiDAO {

	public static final String TABLA = "CSP_STATUS";
	public static final String ALIAS = "csp_status";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int CSP_STATUS_ID;
	private String CSP_STATUS_VALUE;
	private String CSP_STATUS_SHOW;
	private String CSP_STATUS_DESC;

	public CspStatusDAO() {
	}

	public CspStatusDAO(int CSP_STATUS_ID, String CSP_STATUS_VALUE,
			String CSP_STATUS_SHOW) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public CspStatusDAO(int CSP_STATUS_ID, String CSP_STATUS_VALUE,
			String CSP_STATUS_SHOW, String CSP_STATUS_DESC) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public int getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(int CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public String getCSP_STATUS_VALUE() {
		return Utiles.esNulo(CSP_STATUS_VALUE);
	}

	public void setCSP_STATUS_VALUE(String CSP_STATUS_VALUE) {
		this.CSP_STATUS_VALUE = CSP_STATUS_VALUE;
	}

	public String getCSP_STATUS_SHOW() {
		return Utiles.esNulo(CSP_STATUS_SHOW);
	}

	public void setCSP_STATUS_SHOW(String CSP_STATUS_SHOW) {
		this.CSP_STATUS_SHOW = CSP_STATUS_SHOW;
	}

	public String getCSP_STATUS_DESC() {
		return Utiles.esNulo(CSP_STATUS_DESC);
	}

	public void setCSP_STATUS_DESC(String CSP_STATUS_DESC) {
		this.CSP_STATUS_DESC = CSP_STATUS_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_STATUS_ID = r.getInt("CSP_STATUS_ID");
			CSP_STATUS_VALUE = r.getString("CSP_STATUS_VALUE");
			CSP_STATUS_SHOW = r.getString("CSP_STATUS_SHOW");
			CSP_STATUS_DESC = r.getString("CSP_STATUS_DESC");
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
				+ " ( CSP_STATUS_ID, CSP_STATUS_VALUE, CSP_STATUS_SHOW, CSP_STATUS_DESC ) Values ( '"
				+ this.getCSP_STATUS_ID() + "', '"
				+ escapeString(this.getCSP_STATUS_VALUE()) + "', '"
				+ escapeString(this.getCSP_STATUS_SHOW()) + "', '"
				+ escapeString(this.getCSP_STATUS_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_STATUS_ID='" + this.getCSP_STATUS_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".CSP_STATUS_ID='"
				+ this.getCSP_STATUS_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CSP_STATUS_ID='" + this.getCSP_STATUS_ID() + "'," +

		ALIAS + ".CSP_STATUS_VALUE='"
				+ escapeString(this.getCSP_STATUS_VALUE()) + "', " +

				ALIAS + ".CSP_STATUS_SHOW='"
				+ escapeString(this.getCSP_STATUS_SHOW()) + "', " +

				ALIAS + ".CSP_STATUS_DESC='"
				+ escapeString(this.getCSP_STATUS_DESC()) + "' " +

				" where " + ALIAS + ".CSP_STATUS_ID='"
				+ this.getCSP_STATUS_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CSP_STATUS_ID like '%" + filtro + "%' or"
				+ ALIAS + ".CSP_STATUS_VALUE like '%" + filtro + "%' or"
				+ ALIAS + ".CSP_STATUS_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_STATUS_DESC like '%" + filtro + "%' ";
	}

	public CspStatusBean toBean() throws RdhiDAOException {
		try {
			CspStatusBean obj = new CspStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
