// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.HiIntegrationStatesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class HiIntegrationStatesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI_INTEGRATION_STATES";
	public static final String ALIAS = "hi_integration_states";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INTEGRATION_REQUESTS_STATE_ID;
	private String REQUEST_STATE_RECEPTION_DATE;
	private int REQUEST_INTEGRATION_ID;
	private int CSP_STATUS_ID;
	private String CSP_MESSAGE;
	private int WMS_STATUS_ID;
	private String WMS_MESSAGE;
	private int MC_STATUS_ID;
	private String MC_MESSAGE;
	private String INTEGRATION_STATE_FILENAME;
	private String INTEGRATION_FILE_PATH;

	public HiIntegrationStatesDAO() {
	}

	public HiIntegrationStatesDAO(int INTEGRATION_REQUESTS_STATE_ID,
			String REQUEST_STATE_RECEPTION_DATE) {
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
	}

	public HiIntegrationStatesDAO(int INTEGRATION_REQUESTS_STATE_ID,
			String REQUEST_STATE_RECEPTION_DATE, int REQUEST_INTEGRATION_ID,
			int CSP_STATUS_ID, String CSP_MESSAGE, int WMS_STATUS_ID,
			String WMS_MESSAGE, int MC_STATUS_ID, String MC_MESSAGE,
			String INTEGRATION_STATE_FILENAME, String INTEGRATION_FILE_PATH) {
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_MESSAGE = WMS_MESSAGE;
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_MESSAGE = MC_MESSAGE;
		this.INTEGRATION_STATE_FILENAME = INTEGRATION_STATE_FILENAME;
		this.INTEGRATION_FILE_PATH = INTEGRATION_FILE_PATH;
	}

	public int getINTEGRATION_REQUESTS_STATE_ID() {
		return INTEGRATION_REQUESTS_STATE_ID;
	}

	public void setINTEGRATION_REQUESTS_STATE_ID(
			int INTEGRATION_REQUESTS_STATE_ID) {
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
	}

	public String getREQUEST_STATE_RECEPTION_DATE() {
		return Utiles.esNulo(REQUEST_STATE_RECEPTION_DATE);
	}

	public void setREQUEST_STATE_RECEPTION_DATE(
			String REQUEST_STATE_RECEPTION_DATE) {
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
	}

	public int getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;
	}

	public void setREQUEST_INTEGRATION_ID(int REQUEST_INTEGRATION_ID) {
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public int getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(int CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);
	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public int getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(int WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getWMS_MESSAGE() {
		return Utiles.esNulo(WMS_MESSAGE);
	}

	public void setWMS_MESSAGE(String WMS_MESSAGE) {
		this.WMS_MESSAGE = WMS_MESSAGE;
	}

	public int getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(int MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public String getMC_MESSAGE() {
		return Utiles.esNulo(MC_MESSAGE);
	}

	public void setMC_MESSAGE(String MC_MESSAGE) {
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public String getINTEGRATION_STATE_FILENAME() {
		return Utiles.esNulo(INTEGRATION_STATE_FILENAME);
	}

	public void setINTEGRATION_STATE_FILENAME(String INTEGRATION_STATE_FILENAME) {
		this.INTEGRATION_STATE_FILENAME = INTEGRATION_STATE_FILENAME;
	}

	public String getINTEGRATION_FILE_PATH() {
		return Utiles.esNulo(INTEGRATION_FILE_PATH);
	}

	public void setINTEGRATION_FILE_PATH(String INTEGRATION_FILE_PATH) {
		this.INTEGRATION_FILE_PATH = INTEGRATION_FILE_PATH;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTEGRATION_REQUESTS_STATE_ID = r
					.getInt("INTEGRATION_REQUESTS_STATE_ID");
			REQUEST_STATE_RECEPTION_DATE = r
					.getString("REQUEST_STATE_RECEPTION_DATE");
			REQUEST_INTEGRATION_ID = r.getInt("REQUEST_INTEGRATION_ID");
			CSP_STATUS_ID = r.getInt("CSP_STATUS_ID");
			CSP_MESSAGE = r.getString("CSP_MESSAGE");
			WMS_STATUS_ID = r.getInt("WMS_STATUS_ID");
			WMS_MESSAGE = r.getString("WMS_MESSAGE");
			MC_STATUS_ID = r.getInt("MC_STATUS_ID");
			MC_MESSAGE = r.getString("MC_MESSAGE");
			INTEGRATION_STATE_FILENAME = r
					.getString("INTEGRATION_STATE_FILENAME");
			INTEGRATION_FILE_PATH = r.getString("INTEGRATION_FILE_PATH");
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
				+ " ( INTEGRATION_REQUESTS_STATE_ID, REQUEST_STATE_RECEPTION_DATE, REQUEST_INTEGRATION_ID, CSP_STATUS_ID, CSP_MESSAGE, WMS_STATUS_ID, WMS_MESSAGE, MC_STATUS_ID, MC_MESSAGE, INTEGRATION_STATE_FILENAME, INTEGRATION_FILE_PATH ) Values ( '"
				+ this.getINTEGRATION_REQUESTS_STATE_ID() + "', '"
				+ escapeString(this.getREQUEST_STATE_RECEPTION_DATE()) + "', '"
				+ this.getREQUEST_INTEGRATION_ID() + "', '"
				+ this.getCSP_STATUS_ID() + "', '"
				+ escapeString(this.getCSP_MESSAGE()) + "', '"
				+ this.getWMS_STATUS_ID() + "', '"
				+ escapeString(this.getWMS_MESSAGE()) + "', '"
				+ this.getMC_STATUS_ID() + "', '"
				+ escapeString(this.getMC_MESSAGE()) + "', '"
				+ escapeString(this.getINTEGRATION_STATE_FILENAME()) + "', '"
				+ escapeString(this.getINTEGRATION_FILE_PATH()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INTEGRATION_REQUESTS_STATE_ID='"
				+ this.getINTEGRATION_REQUESTS_STATE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INTEGRATION_REQUESTS_STATE_ID='"
				+ this.getINTEGRATION_REQUESTS_STATE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INTEGRATION_REQUESTS_STATE_ID='"
				+ this.getINTEGRATION_REQUESTS_STATE_ID() + "'," +

				ALIAS + ".REQUEST_STATE_RECEPTION_DATE='"
				+ escapeString(this.getREQUEST_STATE_RECEPTION_DATE()) + "', " +

				ALIAS + ".REQUEST_INTEGRATION_ID='"
				+ this.getREQUEST_INTEGRATION_ID() + "'," +

				ALIAS + ".CSP_STATUS_ID='" + this.getCSP_STATUS_ID() + "'," +

				ALIAS + ".CSP_MESSAGE='" + escapeString(this.getCSP_MESSAGE())
				+ "', " +

				ALIAS + ".WMS_STATUS_ID='" + this.getWMS_STATUS_ID() + "'," +

				ALIAS + ".WMS_MESSAGE='" + escapeString(this.getWMS_MESSAGE())
				+ "', " +

				ALIAS + ".MC_STATUS_ID='" + this.getMC_STATUS_ID() + "'," +

				ALIAS + ".MC_MESSAGE='" + escapeString(this.getMC_MESSAGE())
				+ "', " +

				ALIAS + ".INTEGRATION_STATE_FILENAME='"
				+ escapeString(this.getINTEGRATION_STATE_FILENAME()) + "', " +

				ALIAS + ".INTEGRATION_FILE_PATH='"
				+ escapeString(this.getINTEGRATION_FILE_PATH()) + "' " +

				" where " + ALIAS + ".INTEGRATION_REQUESTS_STATE_ID='"
				+ this.getINTEGRATION_REQUESTS_STATE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INTEGRATION_REQUESTS_STATE_ID like '%"
				+ filtro + "%' or" + ALIAS
				+ ".REQUEST_STATE_RECEPTION_DATE like '%" + filtro + "%' or"
				+ ALIAS + ".REQUEST_INTEGRATION_ID like '%" + filtro + "%' or"
				+ ALIAS + ".CSP_STATUS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_MESSAGE like '%" + filtro + "%' or" + ALIAS
				+ ".WMS_STATUS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WMS_MESSAGE like '%" + filtro + "%' or" + ALIAS
				+ ".MC_STATUS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".MC_MESSAGE like '%" + filtro + "%' or" + ALIAS
				+ ".INTEGRATION_STATE_FILENAME like '%" + filtro + "%' or"
				+ ALIAS + ".INTEGRATION_FILE_PATH like '%" + filtro + "%' ";
	}

	public HiIntegrationStatesBean toBean() throws RdhiDAOException {
		try {
			HiIntegrationStatesBean obj = new HiIntegrationStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
