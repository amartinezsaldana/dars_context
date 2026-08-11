// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.ResponsesApiBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class ResponsesApiDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "RESPONSES_API";
	public static final String ALIAS = "responses_api";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int RESPONSES_API_ID;
	private int HI_REQUEST_PK_ID;
	private String RESPONSE_RECEPTION_DATE;
	private String RESPONSE_FILENAME;
	private String REQUEST_ID;
	private String FILEPATH;
	private int PROCESS_STATE_ID;
	private int MODULE_ID;
	private int LEA_ID;
	private int SOURCE_SYSTEM_ID;

	public ResponsesApiDAO() {
	}

	public ResponsesApiDAO(int RESPONSES_API_ID) {
		this.RESPONSES_API_ID = RESPONSES_API_ID;
	}

	public ResponsesApiDAO(int RESPONSES_API_ID, int HI_REQUEST_PK_ID,
			String RESPONSE_RECEPTION_DATE, String RESPONSE_FILENAME,
			String REQUEST_ID, String FILEPATH, int PROCESS_STATE_ID,
			int MODULE_ID, int LEA_ID, int SOURCE_SYSTEM_ID) {
		this.RESPONSES_API_ID = RESPONSES_API_ID;
		this.HI_REQUEST_PK_ID = HI_REQUEST_PK_ID;
		this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
		this.RESPONSE_FILENAME = RESPONSE_FILENAME;
		this.REQUEST_ID = REQUEST_ID;
		this.FILEPATH = FILEPATH;
		this.PROCESS_STATE_ID = PROCESS_STATE_ID;
		this.MODULE_ID = MODULE_ID;
		this.LEA_ID = LEA_ID;
		this.SOURCE_SYSTEM_ID = SOURCE_SYSTEM_ID;
	}

	public int getRESPONSES_API_ID() {
		return RESPONSES_API_ID;
	}

	public void setRESPONSES_API_ID(int RESPONSES_API_ID) {
		this.RESPONSES_API_ID = RESPONSES_API_ID;
	}

	public int getHI_REQUEST_PK_ID() {
		return HI_REQUEST_PK_ID;
	}

	public void setHI_REQUEST_PK_ID(int HI_REQUEST_PK_ID) {
		this.HI_REQUEST_PK_ID = HI_REQUEST_PK_ID;
	}

	public String getRESPONSE_RECEPTION_DATE() {
		return Utiles.esNulo(RESPONSE_RECEPTION_DATE);
	}

	public void setRESPONSE_RECEPTION_DATE(String RESPONSE_RECEPTION_DATE) {
		this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
	}

	public String getRESPONSE_FILENAME() {
		return Utiles.esNulo(RESPONSE_FILENAME);
	}

	public void setRESPONSE_FILENAME(String RESPONSE_FILENAME) {
		this.RESPONSE_FILENAME = RESPONSE_FILENAME;
	}

	public String getREQUEST_ID() {
		return Utiles.esNulo(REQUEST_ID);
	}

	public void setREQUEST_ID(String REQUEST_ID) {
		this.REQUEST_ID = REQUEST_ID;
	}

	public String getFILEPATH() {
		return Utiles.esNulo(FILEPATH);
	}

	public void setFILEPATH(String FILEPATH) {
		this.FILEPATH = FILEPATH;
	}

	public int getPROCESS_STATE_ID() {
		return PROCESS_STATE_ID;
	}

	public void setPROCESS_STATE_ID(int PROCESS_STATE_ID) {
		this.PROCESS_STATE_ID = PROCESS_STATE_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public int getSOURCE_SYSTEM_ID() {
		return SOURCE_SYSTEM_ID;
	}

	public void setSOURCE_SYSTEM_ID(int SOURCE_SYSTEM_ID) {
		this.SOURCE_SYSTEM_ID = SOURCE_SYSTEM_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			RESPONSES_API_ID = r.getInt("RESPONSES_API_ID");
			HI_REQUEST_PK_ID = r.getInt("HI_REQUEST_PK_ID");
			RESPONSE_RECEPTION_DATE = r.getString("RESPONSE_RECEPTION_DATE");
			RESPONSE_FILENAME = r.getString("RESPONSE_FILENAME");
			REQUEST_ID = r.getString("REQUEST_ID");
			FILEPATH = r.getString("FILEPATH");
			PROCESS_STATE_ID = r.getInt("PROCESS_STATE_ID");
			MODULE_ID = r.getInt("MODULE_ID");
			LEA_ID = r.getInt("LEA_ID");
			SOURCE_SYSTEM_ID = r.getInt("SOURCE_SYSTEM_ID");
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
				+ " ( RESPONSES_API_ID, HI_REQUEST_PK_ID, RESPONSE_RECEPTION_DATE, RESPONSE_FILENAME, REQUEST_ID, FILEPATH, PROCESS_STATE_ID, MODULE_ID, LEA_ID, SOURCE_SYSTEM_ID ) Values ( '"
				+ this.getRESPONSES_API_ID() + "', '"
				+ this.getHI_REQUEST_PK_ID() + "', '"
				+ escapeString(this.getRESPONSE_RECEPTION_DATE()) + "', '"
				+ escapeString(this.getRESPONSE_FILENAME()) + "', '"
				+ escapeString(this.getREQUEST_ID()) + "', '"
				+ escapeString(this.getFILEPATH()) + "', '"
				+ this.getPROCESS_STATE_ID() + "', '" + this.getMODULE_ID()
				+ "', '" + this.getLEA_ID() + "', '"
				+ this.getSOURCE_SYSTEM_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".RESPONSES_API_ID='" + this.getRESPONSES_API_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSES_API_ID='"
				+ this.getRESPONSES_API_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".RESPONSES_API_ID='" + this.getRESPONSES_API_ID() + "'," +

		ALIAS + ".HI_REQUEST_PK_ID='" + this.getHI_REQUEST_PK_ID() + "'," +

		ALIAS + ".RESPONSE_RECEPTION_DATE='"
				+ escapeString(this.getRESPONSE_RECEPTION_DATE()) + "', " +

				ALIAS + ".RESPONSE_FILENAME='"
				+ escapeString(this.getRESPONSE_FILENAME()) + "', " +

				ALIAS + ".REQUEST_ID='" + escapeString(this.getREQUEST_ID())
				+ "', " +

				ALIAS + ".FILEPATH='" + escapeString(this.getFILEPATH())
				+ "', " +

				ALIAS + ".PROCESS_STATE_ID='" + this.getPROCESS_STATE_ID()
				+ "'," +

				ALIAS + ".MODULE_ID='" + this.getMODULE_ID() + "'," +

				ALIAS + ".LEA_ID='" + this.getLEA_ID() + "'," +

				ALIAS + ".SOURCE_SYSTEM_ID='" + this.getSOURCE_SYSTEM_ID()
				+ "'" +

				" where " + ALIAS + ".RESPONSES_API_ID='"
				+ this.getRESPONSES_API_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".RESPONSES_API_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI_REQUEST_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".RESPONSE_RECEPTION_DATE like '%" + filtro
				+ "%' or" + ALIAS + ".RESPONSE_FILENAME like '%" + filtro
				+ "%' or" + ALIAS + ".REQUEST_ID like '%" + filtro + "%' or"
				+ ALIAS + ".FILEPATH like '%" + filtro + "%' or" + ALIAS
				+ ".PROCESS_STATE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".MODULE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".SOURCE_SYSTEM_ID like '%" + filtro + "%' ";
	}

	public ResponsesApiBean toBean() throws RdhiDAOException {
		try {
			ResponsesApiBean obj = new ResponsesApiBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
