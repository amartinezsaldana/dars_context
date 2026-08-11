// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.ServicesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ServicesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "SERVICES";
	public static final String ALIAS = "services";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int SERVICE_ID;
	private String SERVICE_VALUE;
	private String SERVICE_SHOW;
	private String SERVICE_DESC;

	public ServicesDAO() {
	}

	public ServicesDAO(int SERVICE_ID, String SERVICE_VALUE) {
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public ServicesDAO(int SERVICE_ID, String SERVICE_VALUE,
			String SERVICE_SHOW, String SERVICE_DESC) {
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
		this.SERVICE_SHOW = SERVICE_SHOW;
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_VALUE() {
		return Utiles.esNulo(SERVICE_VALUE);
	}

	public void setSERVICE_VALUE(String SERVICE_VALUE) {
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public String getSERVICE_SHOW() {
		return Utiles.esNulo(SERVICE_SHOW);
	}

	public void setSERVICE_SHOW(String SERVICE_SHOW) {
		this.SERVICE_SHOW = SERVICE_SHOW;
	}

	public String getSERVICE_DESC() {
		return Utiles.esNulo(SERVICE_DESC);
	}

	public void setSERVICE_DESC(String SERVICE_DESC) {
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SERVICE_ID = r.getInt("SERVICE_ID");
			SERVICE_VALUE = r.getString("SERVICE_VALUE");
			SERVICE_SHOW = r.getString("SERVICE_SHOW");
			SERVICE_DESC = r.getString("SERVICE_DESC");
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
				+ " ( SERVICE_ID, SERVICE_VALUE, SERVICE_SHOW, SERVICE_DESC ) Values ( '"
				+ this.getSERVICE_ID() + "', '"
				+ escapeString(this.getSERVICE_VALUE()) + "', '"
				+ escapeString(this.getSERVICE_SHOW()) + "', '"
				+ escapeString(this.getSERVICE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".SERVICE_ID='" + this.getSERVICE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SERVICE_ID='" + this.getSERVICE_ID()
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

		ALIAS + ".SERVICE_ID='" + this.getSERVICE_ID() + "'," +

		ALIAS + ".SERVICE_VALUE='" + escapeString(this.getSERVICE_VALUE())
				+ "', " +

				ALIAS + ".SERVICE_SHOW='"
				+ escapeString(this.getSERVICE_SHOW()) + "', " +

				ALIAS + ".SERVICE_DESC='"
				+ escapeString(this.getSERVICE_DESC()) + "' " +

				" where " + ALIAS + ".SERVICE_ID='" + this.getSERVICE_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".SERVICE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".SERVICE_VALUE like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".SERVICE_DESC like '%" + filtro + "%' ";
	}

	public ServicesBean toBean() throws RdhiDAOException {
		try {
			ServicesBean obj = new ServicesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
