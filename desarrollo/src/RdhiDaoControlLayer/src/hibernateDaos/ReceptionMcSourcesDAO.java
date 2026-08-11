// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.ReceptionMcSourcesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ReceptionMcSourcesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "RECEPTION_MC_SOURCES";
	public static final String ALIAS = "reception_mc_sources";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int RECEPTION_MC_SOURCE_ID;
	private int INT_DEST_SYSTEM_ID;
	private int INT_DEST_SYSTEM_PATH_CD;
	private int INT_DEST_SYSTEM_PATH_ILC;

	public ReceptionMcSourcesDAO() {
	}

	public ReceptionMcSourcesDAO(int RECEPTION_MC_SOURCE_ID) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public ReceptionMcSourcesDAO(int RECEPTION_MC_SOURCE_ID,
			int INT_DEST_SYSTEM_ID, int INT_DEST_SYSTEM_PATH_CD,
			int INT_DEST_SYSTEM_PATH_ILC) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public int getRECEPTION_MC_SOURCE_ID() {
		return RECEPTION_MC_SOURCE_ID;
	}

	public void setRECEPTION_MC_SOURCE_ID(int RECEPTION_MC_SOURCE_ID) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public int getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;
	}

	public void setINT_DEST_SYSTEM_ID(int INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public int getINT_DEST_SYSTEM_PATH_CD() {
		return INT_DEST_SYSTEM_PATH_CD;
	}

	public void setINT_DEST_SYSTEM_PATH_CD(int INT_DEST_SYSTEM_PATH_CD) {
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
	}

	public int getINT_DEST_SYSTEM_PATH_ILC() {
		return INT_DEST_SYSTEM_PATH_ILC;
	}

	public void setINT_DEST_SYSTEM_PATH_ILC(int INT_DEST_SYSTEM_PATH_ILC) {
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RECEPTION_MC_SOURCE_ID = r.getInt("RECEPTION_MC_SOURCE_ID");
			INT_DEST_SYSTEM_ID = r.getInt("INT_DEST_SYSTEM_ID");
			INT_DEST_SYSTEM_PATH_CD = r.getInt("INT_DEST_SYSTEM_PATH_CD");
			INT_DEST_SYSTEM_PATH_ILC = r.getInt("INT_DEST_SYSTEM_PATH_ILC");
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
				+ " ( RECEPTION_MC_SOURCE_ID, INT_DEST_SYSTEM_ID, INT_DEST_SYSTEM_PATH_CD, INT_DEST_SYSTEM_PATH_ILC ) Values ( '"
				+ this.getRECEPTION_MC_SOURCE_ID() + "', '"
				+ this.getINT_DEST_SYSTEM_ID() + "', '"
				+ this.getINT_DEST_SYSTEM_PATH_CD() + "', '"
				+ this.getINT_DEST_SYSTEM_PATH_ILC() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".RECEPTION_MC_SOURCE_ID='"
				+ this.getRECEPTION_MC_SOURCE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RECEPTION_MC_SOURCE_ID='"
				+ this.getRECEPTION_MC_SOURCE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".RECEPTION_MC_SOURCE_ID='" + this.getRECEPTION_MC_SOURCE_ID()
				+ "'," +

				ALIAS + ".INT_DEST_SYSTEM_ID='" + this.getINT_DEST_SYSTEM_ID()
				+ "'," +

				ALIAS + ".INT_DEST_SYSTEM_PATH_CD='"
				+ this.getINT_DEST_SYSTEM_PATH_CD() + "'," +

				ALIAS + ".INT_DEST_SYSTEM_PATH_ILC='"
				+ this.getINT_DEST_SYSTEM_PATH_ILC() + "'" +

				" where " + ALIAS + ".RECEPTION_MC_SOURCE_ID='"
				+ this.getRECEPTION_MC_SOURCE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".RECEPTION_MC_SOURCE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INT_DEST_SYSTEM_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INT_DEST_SYSTEM_PATH_CD like '%" + filtro
				+ "%' or" + ALIAS + ".INT_DEST_SYSTEM_PATH_ILC like '%"
				+ filtro + "%' ";
	}

	public ReceptionMcSourcesBean toBean() throws RdhiDAOException {
		try {
			ReceptionMcSourcesBean obj = new ReceptionMcSourcesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
