// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.HistoricalFlowStateBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class HistoricalFlowStateDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HISTORICAL_FLOW_STATE";
	public static final String ALIAS = "historical_flow_state";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HISTORICAL_FLOW_STATE_ID;
	private int HI_REQUEST_ID;
	private int MODULE_ID;
	private String FILE_PATH;
	private String FILE_NAME;

	public HistoricalFlowStateDAO() {
	}

	public HistoricalFlowStateDAO(int HISTORICAL_FLOW_STATE_ID) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public HistoricalFlowStateDAO(int HISTORICAL_FLOW_STATE_ID,
			int HI_REQUEST_ID, int MODULE_ID, String FILE_PATH, String FILE_NAME) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_ID = MODULE_ID;
		this.FILE_PATH = FILE_PATH;
		this.FILE_NAME = FILE_NAME;
	}

	public int getHISTORICAL_FLOW_STATE_ID() {
		return HISTORICAL_FLOW_STATE_ID;
	}

	public void setHISTORICAL_FLOW_STATE_ID(int HISTORICAL_FLOW_STATE_ID) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public int getHI_REQUEST_ID() {
		return HI_REQUEST_ID;
	}

	public void setHI_REQUEST_ID(int HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getFILE_PATH() {
		return Utiles.esNulo(FILE_PATH);
	}

	public void setFILE_PATH(String FILE_PATH) {
		this.FILE_PATH = FILE_PATH;
	}

	public String getFILE_NAME() {
		return Utiles.esNulo(FILE_NAME);
	}

	public void setFILE_NAME(String FILE_NAME) {
		this.FILE_NAME = FILE_NAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HISTORICAL_FLOW_STATE_ID = r.getInt("HISTORICAL_FLOW_STATE_ID");
			HI_REQUEST_ID = r.getInt("HI_REQUEST_ID");
			MODULE_ID = r.getInt("MODULE_ID");
			FILE_PATH = r.getString("FILE_PATH");
			FILE_NAME = r.getString("FILE_NAME");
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
				+ " ( HISTORICAL_FLOW_STATE_ID, HI_REQUEST_ID, MODULE_ID, FILE_PATH, FILE_NAME ) Values ( '"
				+ this.getHISTORICAL_FLOW_STATE_ID() + "', '"
				+ this.getHI_REQUEST_ID() + "', '" + this.getMODULE_ID()
				+ "', '" + escapeString(this.getFILE_PATH()) + "', '"
				+ escapeString(this.getFILE_NAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HISTORICAL_FLOW_STATE_ID='"
				+ this.getHISTORICAL_FLOW_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HISTORICAL_FLOW_STATE_ID='"
				+ this.getHISTORICAL_FLOW_STATE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HISTORICAL_FLOW_STATE_ID='"
				+ this.getHISTORICAL_FLOW_STATE_ID() + "'," +

				ALIAS + ".HI_REQUEST_ID='" + this.getHI_REQUEST_ID() + "'," +

				ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'," +

				ALIAS + ".FILE_PATH='" + escapeString(this.getFILE_PATH())
				+ "', " +

				ALIAS + ".FILE_NAME='" + escapeString(this.getFILE_NAME())
				+ "' " +

				" where " + ALIAS + ".HISTORICAL_FLOW_STATE_ID='"
				+ this.getHISTORICAL_FLOW_STATE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HISTORICAL_FLOW_STATE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI_REQUEST_ID like '%" + filtro + "%' or"
				+ ALIAS + ".MODULE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".FILE_PATH like '%" + filtro + "%' or" + ALIAS
				+ ".FILE_NAME like '%" + filtro + "%' ";
	}

	public HistoricalFlowStateBean toBean() throws RdhiDAOException {
		try {
			HistoricalFlowStateBean obj = new HistoricalFlowStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
