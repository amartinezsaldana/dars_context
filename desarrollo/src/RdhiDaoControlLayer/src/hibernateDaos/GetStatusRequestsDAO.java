// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.GetStatusRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class GetStatusRequestsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "GET_STATUS_REQUESTS";
	public static final String ALIAS = "get_status_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int GET_STATUS_REQUEST_ID;
	private String RD_HEADER_ID;
	private int DATA_HEADER_ID;
	private int SENT_REQUEST_ID;
	private int REQUEST_STATUS_ID;

	public GetStatusRequestsDAO() {
	}

	public GetStatusRequestsDAO(int GET_STATUS_REQUEST_ID, String RD_HEADER_ID,
			int DATA_HEADER_ID, int SENT_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public GetStatusRequestsDAO(int GET_STATUS_REQUEST_ID, String RD_HEADER_ID,
			int DATA_HEADER_ID, int SENT_REQUEST_ID, int REQUEST_STATUS_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public int getGET_STATUS_REQUEST_ID() {
		return GET_STATUS_REQUEST_ID;
	}

	public void setGET_STATUS_REQUEST_ID(int GET_STATUS_REQUEST_ID) {
		this.GET_STATUS_REQUEST_ID = GET_STATUS_REQUEST_ID;
	}

	public String getRD_HEADER_ID() {
		return Utiles.esNulo(RD_HEADER_ID);
	}

	public void setRD_HEADER_ID(String RD_HEADER_ID) {
		this.RD_HEADER_ID = RD_HEADER_ID;
	}

	public int getDATA_HEADER_ID() {
		return DATA_HEADER_ID;
	}

	public void setDATA_HEADER_ID(int DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public int getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;
	}

	public void setSENT_REQUEST_ID(int SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public int getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;
	}

	public void setREQUEST_STATUS_ID(int REQUEST_STATUS_ID) {
		this.REQUEST_STATUS_ID = REQUEST_STATUS_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			GET_STATUS_REQUEST_ID = r.getInt("GET_STATUS_REQUEST_ID");
			RD_HEADER_ID = r.getString("RD_HEADER_ID");
			DATA_HEADER_ID = r.getInt("DATA_HEADER_ID");
			SENT_REQUEST_ID = r.getInt("SENT_REQUEST_ID");
			REQUEST_STATUS_ID = r.getInt("REQUEST_STATUS_ID");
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
				+ " ( GET_STATUS_REQUEST_ID, RD_HEADER_ID, DATA_HEADER_ID, SENT_REQUEST_ID, REQUEST_STATUS_ID ) Values ( '"
				+ this.getGET_STATUS_REQUEST_ID() + "', '"
				+ escapeString(this.getRD_HEADER_ID()) + "', '"
				+ this.getDATA_HEADER_ID() + "', '" + this.getSENT_REQUEST_ID()
				+ "', '" + this.getREQUEST_STATUS_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".GET_STATUS_REQUEST_ID='" + this.getGET_STATUS_REQUEST_ID()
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
				+ " where " + ALIAS + ".GET_STATUS_REQUEST_ID='"
				+ this.getGET_STATUS_REQUEST_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".GET_STATUS_REQUEST_ID='" + this.getGET_STATUS_REQUEST_ID()
				+ "'," +

				ALIAS + ".RD_HEADER_ID='"
				+ escapeString(this.getRD_HEADER_ID()) + "', " +

				ALIAS + ".DATA_HEADER_ID='" + this.getDATA_HEADER_ID() + "'," +

				ALIAS + ".SENT_REQUEST_ID='" + this.getSENT_REQUEST_ID() + "',"
				+

				ALIAS + ".REQUEST_STATUS_ID='" + this.getREQUEST_STATUS_ID()
				+ "'" +

				" where " + ALIAS + ".GET_STATUS_REQUEST_ID='"
				+ this.getGET_STATUS_REQUEST_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".GET_STATUS_REQUEST_ID like '%" + filtro
				+ "%' or" + ALIAS + ".RD_HEADER_ID like '%" + filtro + "%' or"
				+ ALIAS + ".DATA_HEADER_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SENT_REQUEST_ID like '%" + filtro + "%' or" + ALIAS
				+ ".REQUEST_STATUS_ID like '%" + filtro + "%' ";
	}

	public GetStatusRequestsBean toBean() throws RdhiDAOException {
		try {
			GetStatusRequestsBean obj = new GetStatusRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
