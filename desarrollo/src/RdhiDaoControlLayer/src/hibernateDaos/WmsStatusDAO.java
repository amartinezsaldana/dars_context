// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.WmsStatusBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class WmsStatusDAO extends AbstractRdhiDAO {

	public static final String TABLA = "WMS_STATUS";
	public static final String ALIAS = "wms_status";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int WMS_STATUS_ID;
	private String WMS_STATUS_VALUE;
	private String WMS_STATUS_SHOW;
	private String WMS_STATUS_DESC;

	public WmsStatusDAO() {
	}

	public WmsStatusDAO(int WMS_STATUS_ID, String WMS_STATUS_VALUE,
			String WMS_STATUS_SHOW) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public WmsStatusDAO(int WMS_STATUS_ID, String WMS_STATUS_VALUE,
			String WMS_STATUS_SHOW, String WMS_STATUS_DESC) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public int getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(int WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getWMS_STATUS_VALUE() {
		return Utiles.esNulo(WMS_STATUS_VALUE);
	}

	public void setWMS_STATUS_VALUE(String WMS_STATUS_VALUE) {
		this.WMS_STATUS_VALUE = WMS_STATUS_VALUE;
	}

	public String getWMS_STATUS_SHOW() {
		return Utiles.esNulo(WMS_STATUS_SHOW);
	}

	public void setWMS_STATUS_SHOW(String WMS_STATUS_SHOW) {
		this.WMS_STATUS_SHOW = WMS_STATUS_SHOW;
	}

	public String getWMS_STATUS_DESC() {
		return Utiles.esNulo(WMS_STATUS_DESC);
	}

	public void setWMS_STATUS_DESC(String WMS_STATUS_DESC) {
		this.WMS_STATUS_DESC = WMS_STATUS_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WMS_STATUS_ID = r.getInt("WMS_STATUS_ID");
			WMS_STATUS_VALUE = r.getString("WMS_STATUS_VALUE");
			WMS_STATUS_SHOW = r.getString("WMS_STATUS_SHOW");
			WMS_STATUS_DESC = r.getString("WMS_STATUS_DESC");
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
				+ " ( WMS_STATUS_ID, WMS_STATUS_VALUE, WMS_STATUS_SHOW, WMS_STATUS_DESC ) Values ( '"
				+ this.getWMS_STATUS_ID() + "', '"
				+ escapeString(this.getWMS_STATUS_VALUE()) + "', '"
				+ escapeString(this.getWMS_STATUS_SHOW()) + "', '"
				+ escapeString(this.getWMS_STATUS_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WMS_STATUS_ID='" + this.getWMS_STATUS_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".WMS_STATUS_ID='"
				+ this.getWMS_STATUS_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".WMS_STATUS_ID='" + this.getWMS_STATUS_ID() + "'," +

		ALIAS + ".WMS_STATUS_VALUE='"
				+ escapeString(this.getWMS_STATUS_VALUE()) + "', " +

				ALIAS + ".WMS_STATUS_SHOW='"
				+ escapeString(this.getWMS_STATUS_SHOW()) + "', " +

				ALIAS + ".WMS_STATUS_DESC='"
				+ escapeString(this.getWMS_STATUS_DESC()) + "' " +

				" where " + ALIAS + ".WMS_STATUS_ID='"
				+ this.getWMS_STATUS_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".WMS_STATUS_ID like '%" + filtro + "%' or"
				+ ALIAS + ".WMS_STATUS_VALUE like '%" + filtro + "%' or"
				+ ALIAS + ".WMS_STATUS_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".WMS_STATUS_DESC like '%" + filtro + "%' ";
	}

	public WmsStatusBean toBean() throws RdhiDAOException {
		try {
			WmsStatusBean obj = new WmsStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
