// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.CspsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CspsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "CSPS";
	public static final String ALIAS = "csps";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int CSP_ID;
	private String CSP_DESC;
	private String CSP_SHOW;
	private String CSP_ALIAS;
	private String CSP_HOST_ALIAS;
	private int CSP_HIDDEN;

	public CspsDAO() {
	}

	public CspsDAO(int CSP_ID, String CSP_DESC, int CSP_HIDDEN) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public CspsDAO(int CSP_ID, String CSP_DESC, String CSP_SHOW,
			String CSP_ALIAS, String CSP_HOST_ALIAS, int CSP_HIDDEN) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_SHOW = CSP_SHOW;
		this.CSP_ALIAS = CSP_ALIAS;
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCSP_DESC() {
		return Utiles.esNulo(CSP_DESC);
	}

	public void setCSP_DESC(String CSP_DESC) {
		this.CSP_DESC = CSP_DESC;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);
	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getCSP_ALIAS() {
		return Utiles.esNulo(CSP_ALIAS);
	}

	public void setCSP_ALIAS(String CSP_ALIAS) {
		this.CSP_ALIAS = CSP_ALIAS;
	}

	public String getCSP_HOST_ALIAS() {
		return Utiles.esNulo(CSP_HOST_ALIAS);
	}

	public void setCSP_HOST_ALIAS(String CSP_HOST_ALIAS) {
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
	}

	public int getCSP_HIDDEN() {
		return CSP_HIDDEN;
	}

	public void setCSP_HIDDEN(int CSP_HIDDEN) {
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_ID = r.getInt("CSP_ID");
			CSP_DESC = r.getString("CSP_DESC");
			CSP_SHOW = r.getString("CSP_SHOW");
			CSP_ALIAS = r.getString("CSP_ALIAS");
			CSP_HOST_ALIAS = r.getString("CSP_HOST_ALIAS");
			CSP_HIDDEN = r.getInt("CSP_HIDDEN");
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
				+ " ( CSP_ID, CSP_DESC, CSP_SHOW, CSP_ALIAS, CSP_HOST_ALIAS, CSP_HIDDEN ) Values ( '"
				+ this.getCSP_ID() + "', '" + escapeString(this.getCSP_DESC())
				+ "', '" + escapeString(this.getCSP_SHOW()) + "', '"
				+ escapeString(this.getCSP_ALIAS()) + "', '"
				+ escapeString(this.getCSP_HOST_ALIAS()) + "', '"
				+ this.getCSP_HIDDEN() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_ID='" + this.getCSP_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'," +

		ALIAS + ".CSP_DESC='" + escapeString(this.getCSP_DESC()) + "', " +

		ALIAS + ".CSP_SHOW='" + escapeString(this.getCSP_SHOW()) + "', " +

		ALIAS + ".CSP_ALIAS='" + escapeString(this.getCSP_ALIAS()) + "', " +

		ALIAS + ".CSP_HOST_ALIAS='" + escapeString(this.getCSP_HOST_ALIAS())
				+ "', " +

				ALIAS + ".CSP_HIDDEN='" + this.getCSP_HIDDEN() + "'" +

				" where " + ALIAS + ".CSP_ID='" + this.getCSP_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CSP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_ALIAS like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_HOST_ALIAS like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_HIDDEN like '%" + filtro + "%' ";
	}

	public CspsBean toBean() throws RdhiDAOException {
		try {
			CspsBean obj = new CspsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
