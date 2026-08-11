// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.HiStatesBckBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class HiStatesBckDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI_STATES_BCK";
	public static final String ALIAS = "hi_states_bck";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI_STATES_BCK_TMP_ID;
	private int PK_ID;
	private int HI_STATE_ID;
	private int MODULE_ID;

	public HiStatesBckDAO() {
	}

	public HiStatesBckDAO(int HI_STATES_BCK_TMP_ID, int PK_ID, int HI_STATE_ID,
			int MODULE_ID) {
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
		this.PK_ID = PK_ID;
		this.HI_STATE_ID = HI_STATE_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public int getHI_STATES_BCK_TMP_ID() {
		return HI_STATES_BCK_TMP_ID;
	}

	public void setHI_STATES_BCK_TMP_ID(int HI_STATES_BCK_TMP_ID) {
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
	}

	public int getPK_ID() {
		return PK_ID;
	}

	public void setPK_ID(int PK_ID) {
		this.PK_ID = PK_ID;
	}

	public int getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(int HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI_STATES_BCK_TMP_ID = r.getInt("HI_STATES_BCK_TMP_ID");
			PK_ID = r.getInt("PK_ID");
			HI_STATE_ID = r.getInt("HI_STATE_ID");
			MODULE_ID = r.getInt("MODULE_ID");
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
				+ " ( HI_STATES_BCK_TMP_ID, PK_ID, HI_STATE_ID, MODULE_ID ) Values ( '"
				+ this.getHI_STATES_BCK_TMP_ID() + "', '" + this.getPK_ID()
				+ "', '" + this.getHI_STATE_ID() + "', '" + this.getMODULE_ID()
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
				+ ".HI_STATES_BCK_TMP_ID='" + this.getHI_STATES_BCK_TMP_ID()
				+ "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI_STATES_BCK_TMP_ID='"
				+ this.getHI_STATES_BCK_TMP_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI_STATES_BCK_TMP_ID='" + this.getHI_STATES_BCK_TMP_ID()
				+ "'," +

				ALIAS + ".PK_ID='" + this.getPK_ID() + "'," +

				ALIAS + ".HI_STATE_ID='" + this.getHI_STATE_ID() + "'," +

				ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'" +

				" where " + ALIAS + ".HI_STATES_BCK_TMP_ID='"
				+ this.getHI_STATES_BCK_TMP_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI_STATES_BCK_TMP_ID like '%" + filtro
				+ "%' or" + ALIAS + ".PK_ID like '%" + filtro + "%' or" + ALIAS
				+ ".HI_STATE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".MODULE_ID like '%" + filtro + "%' ";
	}

	public HiStatesBckBean toBean() throws RdhiDAOException {
		try {
			HiStatesBckBean obj = new HiStatesBckBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
