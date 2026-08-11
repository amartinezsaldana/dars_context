// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.LeasBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class LeasDAO extends AbstractRdhiDAO {

	public static final String TABLA = "LEAS";
	public static final String ALIAS = "leas";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int LEA_ID;
	private String LEA_DESC;
	private String LEA_SHOW;
	private String LEA_ALIAS;
	private int LEA_HI1_ID_PATH_DEFAULT;
	private int LEA_HI1_ID_PATH_INTEGRATION;
	private int LEA_HIA_ID_PATH_DEFAULT;
	private int LEA_HIA_ID_PATH_INTEGRATION;
	private int MODULE_ID;
	private int ROOT_ID;
	private int LEA_HIB_ID_PATH_INTEGRATION;
	private int LEA_HI1_OMV_ID_PATH_INT;
	private int LEA_MC_SYSTEM_ID;
	private int LEA_DEPARTMENT_ID;

	public LeasDAO() {
	}

	public LeasDAO(int LEA_ID, String LEA_ALIAS) {
		this.LEA_ID = LEA_ID;
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public LeasDAO(int LEA_ID, String LEA_DESC, String LEA_SHOW,
			String LEA_ALIAS, int LEA_HI1_ID_PATH_DEFAULT,
			int LEA_HI1_ID_PATH_INTEGRATION, int LEA_HIA_ID_PATH_DEFAULT,
			int LEA_HIA_ID_PATH_INTEGRATION, int MODULE_ID, int ROOT_ID,
			int LEA_HIB_ID_PATH_INTEGRATION, int LEA_HI1_OMV_ID_PATH_INT,
			int LEA_MC_SYSTEM_ID, int LEA_DEPARTMENT_ID) {
		this.LEA_ID = LEA_ID;
		this.LEA_DESC = LEA_DESC;
		this.LEA_SHOW = LEA_SHOW;
		this.LEA_ALIAS = LEA_ALIAS;
		this.LEA_HI1_ID_PATH_DEFAULT = LEA_HI1_ID_PATH_DEFAULT;
		this.LEA_HI1_ID_PATH_INTEGRATION = LEA_HI1_ID_PATH_INTEGRATION;
		this.LEA_HIA_ID_PATH_DEFAULT = LEA_HIA_ID_PATH_DEFAULT;
		this.LEA_HIA_ID_PATH_INTEGRATION = LEA_HIA_ID_PATH_INTEGRATION;
		this.MODULE_ID = MODULE_ID;
		this.ROOT_ID = ROOT_ID;
		this.LEA_HIB_ID_PATH_INTEGRATION = LEA_HIB_ID_PATH_INTEGRATION;
		this.LEA_HI1_OMV_ID_PATH_INT = LEA_HI1_OMV_ID_PATH_INT;
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public String getLEA_DESC() {
		return Utiles.esNulo(LEA_DESC);
	}

	public void setLEA_DESC(String LEA_DESC) {
		this.LEA_DESC = LEA_DESC;
	}

	public String getLEA_SHOW() {
		return Utiles.esNulo(LEA_SHOW);
	}

	public void setLEA_SHOW(String LEA_SHOW) {
		this.LEA_SHOW = LEA_SHOW;
	}

	public String getLEA_ALIAS() {
		return Utiles.esNulo(LEA_ALIAS);
	}

	public void setLEA_ALIAS(String LEA_ALIAS) {
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public int getLEA_HI1_ID_PATH_DEFAULT() {
		return LEA_HI1_ID_PATH_DEFAULT;
	}

	public void setLEA_HI1_ID_PATH_DEFAULT(int LEA_HI1_ID_PATH_DEFAULT) {
		this.LEA_HI1_ID_PATH_DEFAULT = LEA_HI1_ID_PATH_DEFAULT;
	}

	public int getLEA_HI1_ID_PATH_INTEGRATION() {
		return LEA_HI1_ID_PATH_INTEGRATION;
	}

	public void setLEA_HI1_ID_PATH_INTEGRATION(int LEA_HI1_ID_PATH_INTEGRATION) {
		this.LEA_HI1_ID_PATH_INTEGRATION = LEA_HI1_ID_PATH_INTEGRATION;
	}

	public int getLEA_HIA_ID_PATH_DEFAULT() {
		return LEA_HIA_ID_PATH_DEFAULT;
	}

	public void setLEA_HIA_ID_PATH_DEFAULT(int LEA_HIA_ID_PATH_DEFAULT) {
		this.LEA_HIA_ID_PATH_DEFAULT = LEA_HIA_ID_PATH_DEFAULT;
	}

	public int getLEA_HIA_ID_PATH_INTEGRATION() {
		return LEA_HIA_ID_PATH_INTEGRATION;
	}

	public void setLEA_HIA_ID_PATH_INTEGRATION(int LEA_HIA_ID_PATH_INTEGRATION) {
		this.LEA_HIA_ID_PATH_INTEGRATION = LEA_HIA_ID_PATH_INTEGRATION;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public int getROOT_ID() {
		return ROOT_ID;
	}

	public void setROOT_ID(int ROOT_ID) {
		this.ROOT_ID = ROOT_ID;
	}

	public int getLEA_HIB_ID_PATH_INTEGRATION() {
		return LEA_HIB_ID_PATH_INTEGRATION;
	}

	public void setLEA_HIB_ID_PATH_INTEGRATION(int LEA_HIB_ID_PATH_INTEGRATION) {
		this.LEA_HIB_ID_PATH_INTEGRATION = LEA_HIB_ID_PATH_INTEGRATION;
	}

	public int getLEA_HI1_OMV_ID_PATH_INT() {
		return LEA_HI1_OMV_ID_PATH_INT;
	}

	public void setLEA_HI1_OMV_ID_PATH_INT(int LEA_HI1_OMV_ID_PATH_INT) {
		this.LEA_HI1_OMV_ID_PATH_INT = LEA_HI1_OMV_ID_PATH_INT;
	}

	public int getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;
	}

	public void setLEA_MC_SYSTEM_ID(int LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public int getLEA_DEPARTMENT_ID() {
		return LEA_DEPARTMENT_ID;
	}

	public void setLEA_DEPARTMENT_ID(int LEA_DEPARTMENT_ID) {
		this.LEA_DEPARTMENT_ID = LEA_DEPARTMENT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LEA_ID = r.getInt("LEA_ID");
			LEA_DESC = r.getString("LEA_DESC");
			LEA_SHOW = r.getString("LEA_SHOW");
			LEA_ALIAS = r.getString("LEA_ALIAS");
			LEA_HI1_ID_PATH_DEFAULT = r.getInt("LEA_HI1_ID_PATH_DEFAULT");
			LEA_HI1_ID_PATH_INTEGRATION = r
					.getInt("LEA_HI1_ID_PATH_INTEGRATION");
			LEA_HIA_ID_PATH_DEFAULT = r.getInt("LEA_HIA_ID_PATH_DEFAULT");
			LEA_HIA_ID_PATH_INTEGRATION = r
					.getInt("LEA_HIA_ID_PATH_INTEGRATION");
			MODULE_ID = r.getInt("MODULE_ID");
			ROOT_ID = r.getInt("ROOT_ID");
			LEA_HIB_ID_PATH_INTEGRATION = r
					.getInt("LEA_HIB_ID_PATH_INTEGRATION");
			LEA_HI1_OMV_ID_PATH_INT = r.getInt("LEA_HI1_OMV_ID_PATH_INT");
			LEA_MC_SYSTEM_ID = r.getInt("LEA_MC_SYSTEM_ID");
			LEA_DEPARTMENT_ID = r.getInt("LEA_DEPARTMENT_ID");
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
				+ " ( LEA_ID, LEA_DESC, LEA_SHOW, LEA_ALIAS, LEA_HI1_ID_PATH_DEFAULT, LEA_HI1_ID_PATH_INTEGRATION, LEA_HIA_ID_PATH_DEFAULT, LEA_HIA_ID_PATH_INTEGRATION, MODULE_ID, ROOT_ID, LEA_HIB_ID_PATH_INTEGRATION, LEA_HI1_OMV_ID_PATH_INT, LEA_MC_SYSTEM_ID, LEA_DEPARTMENT_ID ) Values ( '"
				+ this.getLEA_ID() + "', '" + escapeString(this.getLEA_DESC())
				+ "', '" + escapeString(this.getLEA_SHOW()) + "', '"
				+ escapeString(this.getLEA_ALIAS()) + "', '"
				+ this.getLEA_HI1_ID_PATH_DEFAULT() + "', '"
				+ this.getLEA_HI1_ID_PATH_INTEGRATION() + "', '"
				+ this.getLEA_HIA_ID_PATH_DEFAULT() + "', '"
				+ this.getLEA_HIA_ID_PATH_INTEGRATION() + "', '"
				+ this.getMODULE_ID() + "', '" + this.getROOT_ID() + "', '"
				+ this.getLEA_HIB_ID_PATH_INTEGRATION() + "', '"
				+ this.getLEA_HI1_OMV_ID_PATH_INT() + "', '"
				+ this.getLEA_MC_SYSTEM_ID() + "', '"
				+ this.getLEA_DEPARTMENT_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LEA_ID='" + this.getLEA_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".LEA_ID='" + this.getLEA_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".LEA_ID='" + this.getLEA_ID() + "'," +

		ALIAS + ".LEA_DESC='" + escapeString(this.getLEA_DESC()) + "', " +

		ALIAS + ".LEA_SHOW='" + escapeString(this.getLEA_SHOW()) + "', " +

		ALIAS + ".LEA_ALIAS='" + escapeString(this.getLEA_ALIAS()) + "', " +

		ALIAS + ".LEA_HI1_ID_PATH_DEFAULT='"
				+ this.getLEA_HI1_ID_PATH_DEFAULT() + "'," +

				ALIAS + ".LEA_HI1_ID_PATH_INTEGRATION='"
				+ this.getLEA_HI1_ID_PATH_INTEGRATION() + "'," +

				ALIAS + ".LEA_HIA_ID_PATH_DEFAULT='"
				+ this.getLEA_HIA_ID_PATH_DEFAULT() + "'," +

				ALIAS + ".LEA_HIA_ID_PATH_INTEGRATION='"
				+ this.getLEA_HIA_ID_PATH_INTEGRATION() + "'," +

				ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'," +

				ALIAS + ".ROOT_ID='" + this.getROOT_ID() + "'," +

				ALIAS + ".LEA_HIB_ID_PATH_INTEGRATION='"
				+ this.getLEA_HIB_ID_PATH_INTEGRATION() + "'," +

				ALIAS + ".LEA_HI1_OMV_ID_PATH_INT='"
				+ this.getLEA_HI1_OMV_ID_PATH_INT() + "'," +

				ALIAS + ".LEA_MC_SYSTEM_ID='" + this.getLEA_MC_SYSTEM_ID()
				+ "'," +

				ALIAS + ".LEA_DEPARTMENT_ID='" + this.getLEA_DEPARTMENT_ID()
				+ "'" +

				" where " + ALIAS + ".LEA_ID='" + this.getLEA_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".LEA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_ALIAS like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_HI1_ID_PATH_DEFAULT like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_HI1_ID_PATH_INTEGRATION like '%" + filtro + "%' or"
				+ ALIAS + ".LEA_HIA_ID_PATH_DEFAULT like '%" + filtro + "%' or"
				+ ALIAS + ".LEA_HIA_ID_PATH_INTEGRATION like '%" + filtro
				+ "%' or" + ALIAS + ".MODULE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".ROOT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_HIB_ID_PATH_INTEGRATION like '%" + filtro + "%' or"
				+ ALIAS + ".LEA_HI1_OMV_ID_PATH_INT like '%" + filtro + "%' or"
				+ ALIAS + ".LEA_MC_SYSTEM_ID like '%" + filtro + "%' or"
				+ ALIAS + ".LEA_DEPARTMENT_ID like '%" + filtro + "%' ";
	}

	public LeasBean toBean() throws RdhiDAOException {
		try {
			LeasBean obj = new LeasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
