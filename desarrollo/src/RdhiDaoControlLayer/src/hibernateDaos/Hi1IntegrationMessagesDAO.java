// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1IntegrationMessagesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1IntegrationMessagesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_INTEGRATION_MESSAGES";
	public static final String ALIAS = "hi1_integration_messages";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_INTEGRATION_MESSAGES_PK_ID;
	private int REQUEST_INTEGRATION_ID;
	private String CSP_MESSAGE;
	private String WMS_MESSAGE;
	private String MC_MESSAGE;

	public Hi1IntegrationMessagesDAO() {
	}

	public Hi1IntegrationMessagesDAO(int HI1_INTEGRATION_MESSAGES_PK_ID,
			int REQUEST_INTEGRATION_ID) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public Hi1IntegrationMessagesDAO(int HI1_INTEGRATION_MESSAGES_PK_ID,
			int REQUEST_INTEGRATION_ID, String CSP_MESSAGE, String WMS_MESSAGE,
			String MC_MESSAGE) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.WMS_MESSAGE = WMS_MESSAGE;
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public int getHI1_INTEGRATION_MESSAGES_PK_ID() {
		return HI1_INTEGRATION_MESSAGES_PK_ID;
	}

	public void setHI1_INTEGRATION_MESSAGES_PK_ID(
			int HI1_INTEGRATION_MESSAGES_PK_ID) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
	}

	public int getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;
	}

	public void setREQUEST_INTEGRATION_ID(int REQUEST_INTEGRATION_ID) {
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);
	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public String getWMS_MESSAGE() {
		return Utiles.esNulo(WMS_MESSAGE);
	}

	public void setWMS_MESSAGE(String WMS_MESSAGE) {
		this.WMS_MESSAGE = WMS_MESSAGE;
	}

	public String getMC_MESSAGE() {
		return Utiles.esNulo(MC_MESSAGE);
	}

	public void setMC_MESSAGE(String MC_MESSAGE) {
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_INTEGRATION_MESSAGES_PK_ID = r
					.getInt("HI1_INTEGRATION_MESSAGES_PK_ID");
			REQUEST_INTEGRATION_ID = r.getInt("REQUEST_INTEGRATION_ID");
			CSP_MESSAGE = r.getString("CSP_MESSAGE");
			WMS_MESSAGE = r.getString("WMS_MESSAGE");
			MC_MESSAGE = r.getString("MC_MESSAGE");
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
				+ " ( HI1_INTEGRATION_MESSAGES_PK_ID, REQUEST_INTEGRATION_ID, CSP_MESSAGE, WMS_MESSAGE, MC_MESSAGE ) Values ( '"
				+ this.getHI1_INTEGRATION_MESSAGES_PK_ID() + "', '"
				+ this.getREQUEST_INTEGRATION_ID() + "', '"
				+ escapeString(this.getCSP_MESSAGE()) + "', '"
				+ escapeString(this.getWMS_MESSAGE()) + "', '"
				+ escapeString(this.getMC_MESSAGE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_INTEGRATION_MESSAGES_PK_ID='"
				+ this.getHI1_INTEGRATION_MESSAGES_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_INTEGRATION_MESSAGES_PK_ID='"
				+ this.getHI1_INTEGRATION_MESSAGES_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_INTEGRATION_MESSAGES_PK_ID='"
				+ this.getHI1_INTEGRATION_MESSAGES_PK_ID() + "'," +

				ALIAS + ".REQUEST_INTEGRATION_ID='"
				+ this.getREQUEST_INTEGRATION_ID() + "'," +

				ALIAS + ".CSP_MESSAGE='" + escapeString(this.getCSP_MESSAGE())
				+ "', " +

				ALIAS + ".WMS_MESSAGE='" + escapeString(this.getWMS_MESSAGE())
				+ "', " +

				ALIAS + ".MC_MESSAGE='" + escapeString(this.getMC_MESSAGE())
				+ "' " +

				" where " + ALIAS + ".HI1_INTEGRATION_MESSAGES_PK_ID='"
				+ this.getHI1_INTEGRATION_MESSAGES_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_INTEGRATION_MESSAGES_PK_ID like '%"
				+ filtro + "%' or" + ALIAS + ".REQUEST_INTEGRATION_ID like '%"
				+ filtro + "%' or" + ALIAS + ".CSP_MESSAGE like '%" + filtro
				+ "%' or" + ALIAS + ".WMS_MESSAGE like '%" + filtro + "%' or"
				+ ALIAS + ".MC_MESSAGE like '%" + filtro + "%' ";
	}

	public Hi1IntegrationMessagesBean toBean() throws RdhiDAOException {
		try {
			Hi1IntegrationMessagesBean obj = new Hi1IntegrationMessagesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
