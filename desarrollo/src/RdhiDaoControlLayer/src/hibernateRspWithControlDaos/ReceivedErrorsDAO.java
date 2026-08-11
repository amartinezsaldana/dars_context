// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ReceivedErrorsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ReceivedErrorsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "RECEIVED_ERRORS";
	public static final String ALIAS = "received_errors";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int RECEIVED_ERROR_ID;
	private String RECEIVED_ERROR_FILENAME;
	private String RECEIVED_ERROR_ERROR_DATE;
	private String RECEIVED_ERROR_INFORMATION;
	private String RECEIVED_ERROR_CONTACT_INFO;
	private int RECEIVED_ERROR_TYPE_ID;
	private int RESPONSE_ID;

	public ReceivedErrorsDAO() {
	}

	public ReceivedErrorsDAO(int RECEIVED_ERROR_ID,
			String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_ERROR_DATE,
			String RECEIVED_ERROR_INFORMATION, int RECEIVED_ERROR_TYPE_ID,
			int RESPONSE_ID) {
		this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
		this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
		this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
		this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
		this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public ReceivedErrorsDAO(int RECEIVED_ERROR_ID,
			String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_ERROR_DATE,
			String RECEIVED_ERROR_INFORMATION,
			String RECEIVED_ERROR_CONTACT_INFO, int RECEIVED_ERROR_TYPE_ID,
			int RESPONSE_ID) {
		this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
		this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
		this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
		this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
		this.RECEIVED_ERROR_CONTACT_INFO = RECEIVED_ERROR_CONTACT_INFO;
		this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getRECEIVED_ERROR_ID() {
		return RECEIVED_ERROR_ID;
	}

	public void setRECEIVED_ERROR_ID(int RECEIVED_ERROR_ID) {
		this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
	}

	public String getRECEIVED_ERROR_FILENAME() {
		return Utiles.esNulo(RECEIVED_ERROR_FILENAME);
	}

	public void setRECEIVED_ERROR_FILENAME(String RECEIVED_ERROR_FILENAME) {
		this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
	}

	public String getRECEIVED_ERROR_ERROR_DATE() {
		return Utiles.esNulo(RECEIVED_ERROR_ERROR_DATE);
	}

	public void setRECEIVED_ERROR_ERROR_DATE(String RECEIVED_ERROR_ERROR_DATE) {
		this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
	}

	public String getRECEIVED_ERROR_INFORMATION() {
		return Utiles.esNulo(RECEIVED_ERROR_INFORMATION);
	}

	public void setRECEIVED_ERROR_INFORMATION(String RECEIVED_ERROR_INFORMATION) {
		this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
	}

	public String getRECEIVED_ERROR_CONTACT_INFO() {
		return Utiles.esNulo(RECEIVED_ERROR_CONTACT_INFO);
	}

	public void setRECEIVED_ERROR_CONTACT_INFO(
			String RECEIVED_ERROR_CONTACT_INFO) {
		this.RECEIVED_ERROR_CONTACT_INFO = RECEIVED_ERROR_CONTACT_INFO;
	}

	public int getRECEIVED_ERROR_TYPE_ID() {
		return RECEIVED_ERROR_TYPE_ID;
	}

	public void setRECEIVED_ERROR_TYPE_ID(int RECEIVED_ERROR_TYPE_ID) {
		this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;
	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RECEIVED_ERROR_ID = r.getInt("RECEIVED_ERROR_ID");
			RECEIVED_ERROR_FILENAME = r.getString("RECEIVED_ERROR_FILENAME");
			RECEIVED_ERROR_ERROR_DATE = r
					.getString("RECEIVED_ERROR_ERROR_DATE");
			RECEIVED_ERROR_INFORMATION = r
					.getString("RECEIVED_ERROR_INFORMATION");
			RECEIVED_ERROR_CONTACT_INFO = r
					.getString("RECEIVED_ERROR_CONTACT_INFO");
			RECEIVED_ERROR_TYPE_ID = r.getInt("RECEIVED_ERROR_TYPE_ID");
			RESPONSE_ID = r.getInt("RESPONSE_ID");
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
				+ " ( RECEIVED_ERROR_ID, RECEIVED_ERROR_FILENAME, RECEIVED_ERROR_ERROR_DATE, RECEIVED_ERROR_INFORMATION, RECEIVED_ERROR_CONTACT_INFO, RECEIVED_ERROR_TYPE_ID, RESPONSE_ID ) Values ( '"
				+ this.getRECEIVED_ERROR_ID() + "', '"
				+ escapeString(this.getRECEIVED_ERROR_FILENAME()) + "', '"
				+ escapeString(this.getRECEIVED_ERROR_ERROR_DATE()) + "', '"
				+ escapeString(this.getRECEIVED_ERROR_INFORMATION()) + "', '"
				+ escapeString(this.getRECEIVED_ERROR_CONTACT_INFO()) + "', '"
				+ this.getRECEIVED_ERROR_TYPE_ID() + "', '"
				+ this.getRESPONSE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".RECEIVED_ERROR_ID='" + this.getRECEIVED_ERROR_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RECEIVED_ERROR_ID='"
				+ this.getRECEIVED_ERROR_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".RECEIVED_ERROR_ID='" + this.getRECEIVED_ERROR_ID() + "'," +

		ALIAS + ".RECEIVED_ERROR_FILENAME='"
				+ escapeString(this.getRECEIVED_ERROR_FILENAME()) + "', " +

				ALIAS + ".RECEIVED_ERROR_ERROR_DATE='"
				+ escapeString(this.getRECEIVED_ERROR_ERROR_DATE()) + "', " +

				ALIAS + ".RECEIVED_ERROR_INFORMATION='"
				+ escapeString(this.getRECEIVED_ERROR_INFORMATION()) + "', " +

				ALIAS + ".RECEIVED_ERROR_CONTACT_INFO='"
				+ escapeString(this.getRECEIVED_ERROR_CONTACT_INFO()) + "', " +

				ALIAS + ".RECEIVED_ERROR_TYPE_ID='"
				+ this.getRECEIVED_ERROR_TYPE_ID() + "'," +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".RECEIVED_ERROR_ID='"
				+ this.getRECEIVED_ERROR_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".RECEIVED_ERROR_ID like '%" + filtro
				+ "%' or" + ALIAS + ".RECEIVED_ERROR_FILENAME like '%" + filtro
				+ "%' or" + ALIAS + ".RECEIVED_ERROR_ERROR_DATE like '%"
				+ filtro + "%' or" + ALIAS
				+ ".RECEIVED_ERROR_INFORMATION like '%" + filtro + "%' or"
				+ ALIAS + ".RECEIVED_ERROR_CONTACT_INFO like '%" + filtro
				+ "%' or" + ALIAS + ".RECEIVED_ERROR_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public ReceivedErrorsBean toBean() throws RdhiDAOException {
		try {
			ReceivedErrorsBean obj = new ReceivedErrorsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
