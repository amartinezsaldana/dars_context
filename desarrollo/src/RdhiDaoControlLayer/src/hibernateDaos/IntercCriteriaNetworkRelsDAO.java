// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.IntercCriteriaNetworkRelsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class IntercCriteriaNetworkRelsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INTERC_CRITERIA_NETWORK_RELS";
	public static final String ALIAS = "interc_criteria_network_rels";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INTERC_CRIT_NET_RELS_ID;
	private int NETWORK_ID;
	private int INTERC_CRIT_ID;

	public IntercCriteriaNetworkRelsDAO() {
	}

	public IntercCriteriaNetworkRelsDAO(int INTERC_CRIT_NET_RELS_ID,
			int NETWORK_ID, int INTERC_CRIT_ID) {
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
		this.NETWORK_ID = NETWORK_ID;
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public int getINTERC_CRIT_NET_RELS_ID() {
		return INTERC_CRIT_NET_RELS_ID;
	}

	public void setINTERC_CRIT_NET_RELS_ID(int INTERC_CRIT_NET_RELS_ID) {
		this.INTERC_CRIT_NET_RELS_ID = INTERC_CRIT_NET_RELS_ID;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(int NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public int getINTERC_CRIT_ID() {
		return INTERC_CRIT_ID;
	}

	public void setINTERC_CRIT_ID(int INTERC_CRIT_ID) {
		this.INTERC_CRIT_ID = INTERC_CRIT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTERC_CRIT_NET_RELS_ID = r.getInt("INTERC_CRIT_NET_RELS_ID");
			NETWORK_ID = r.getInt("NETWORK_ID");
			INTERC_CRIT_ID = r.getInt("INTERC_CRIT_ID");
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
				+ " ( INTERC_CRIT_NET_RELS_ID, NETWORK_ID, INTERC_CRIT_ID ) Values ( '"
				+ this.getINTERC_CRIT_NET_RELS_ID() + "', '"
				+ this.getNETWORK_ID() + "', '" + this.getINTERC_CRIT_ID()
				+ "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTERC_CRIT_NET_RELS_ID='"
				+ this.getINTERC_CRIT_NET_RELS_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INTERC_CRIT_NET_RELS_ID='"
				+ this.getINTERC_CRIT_NET_RELS_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INTERC_CRIT_NET_RELS_ID='"
				+ this.getINTERC_CRIT_NET_RELS_ID() + "'," +

				ALIAS + ".NETWORK_ID='" + this.getNETWORK_ID() + "'," +

				ALIAS + ".INTERC_CRIT_ID='" + this.getINTERC_CRIT_ID() + "'" +

				" where " + ALIAS + ".INTERC_CRIT_NET_RELS_ID='"
				+ this.getINTERC_CRIT_NET_RELS_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INTERC_CRIT_NET_RELS_ID like '%" + filtro
				+ "%' or" + ALIAS + ".NETWORK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".INTERC_CRIT_ID like '%" + filtro + "%' ";
	}

	public IntercCriteriaNetworkRelsBean toBean() throws RdhiDAOException {
		try {
			IntercCriteriaNetworkRelsBean obj = new IntercCriteriaNetworkRelsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
