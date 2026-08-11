// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.McStatusBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class McStatusDAO extends AbstractRdhiDAO {

	public static final String TABLA = "MC_STATUS";
	public static final String ALIAS = "mc_status";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int MC_STATUS_ID;
	private String MC_STATUS_VALUE;
	private String MC_STATUS_SHOW;
	private String MC_STATUS_DESC;

	public McStatusDAO() {
	}

	public McStatusDAO(int MC_STATUS_ID, String MC_STATUS_VALUE,
			String MC_STATUS_SHOW) {
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public McStatusDAO(int MC_STATUS_ID, String MC_STATUS_VALUE,
			String MC_STATUS_SHOW, String MC_STATUS_DESC) {
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public int getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(int MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public String getMC_STATUS_VALUE() {
		return Utiles.esNulo(MC_STATUS_VALUE);
	}

	public void setMC_STATUS_VALUE(String MC_STATUS_VALUE) {
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
	}

	public String getMC_STATUS_SHOW() {
		return Utiles.esNulo(MC_STATUS_SHOW);
	}

	public void setMC_STATUS_SHOW(String MC_STATUS_SHOW) {
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public String getMC_STATUS_DESC() {
		return Utiles.esNulo(MC_STATUS_DESC);
	}

	public void setMC_STATUS_DESC(String MC_STATUS_DESC) {
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			MC_STATUS_ID = r.getInt("MC_STATUS_ID");
			MC_STATUS_VALUE = r.getString("MC_STATUS_VALUE");
			MC_STATUS_SHOW = r.getString("MC_STATUS_SHOW");
			MC_STATUS_DESC = r.getString("MC_STATUS_DESC");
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
				+ " ( MC_STATUS_ID, MC_STATUS_VALUE, MC_STATUS_SHOW, MC_STATUS_DESC ) Values ( '"
				+ this.getMC_STATUS_ID() + "', '"
				+ escapeString(this.getMC_STATUS_VALUE()) + "', '"
				+ escapeString(this.getMC_STATUS_SHOW()) + "', '"
				+ escapeString(this.getMC_STATUS_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".MC_STATUS_ID='" + this.getMC_STATUS_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".MC_STATUS_ID='"
				+ this.getMC_STATUS_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".MC_STATUS_ID='" + this.getMC_STATUS_ID() + "'," +

		ALIAS + ".MC_STATUS_VALUE='" + escapeString(this.getMC_STATUS_VALUE())
				+ "', " +

				ALIAS + ".MC_STATUS_SHOW='"
				+ escapeString(this.getMC_STATUS_SHOW()) + "', " +

				ALIAS + ".MC_STATUS_DESC='"
				+ escapeString(this.getMC_STATUS_DESC()) + "' " +

				" where " + ALIAS + ".MC_STATUS_ID='" + this.getMC_STATUS_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".MC_STATUS_ID like '%" + filtro + "%' or"
				+ ALIAS + ".MC_STATUS_VALUE like '%" + filtro + "%' or" + ALIAS
				+ ".MC_STATUS_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".MC_STATUS_DESC like '%" + filtro + "%' ";
	}

	public McStatusBean toBean() throws RdhiDAOException {
		try {
			McStatusBean obj = new McStatusBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
