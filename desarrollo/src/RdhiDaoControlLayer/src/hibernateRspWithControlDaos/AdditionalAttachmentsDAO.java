// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.AdditionalAttachmentsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AdditionalAttachmentsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "ADDITIONAL_ATTACHMENTS";
	public static final String ALIAS = "additional_attachments";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int ADDITIONAL_ATTACHMENT_ID;
	private String ADDITIONAL_ATTACHMENT_SIZE;
	private int RESPONSE_ID;
	private String ADDITIONAL_ATTACHMENT_PATH;
	private String ADDITIONAL_ATTACHMENT_FILENAME;
	private int SIGNATURE_ID;

	public AdditionalAttachmentsDAO() {
	}

	public AdditionalAttachmentsDAO(int ADDITIONAL_ATTACHMENT_ID,
			int RESPONSE_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public AdditionalAttachmentsDAO(int ADDITIONAL_ATTACHMENT_ID,
			String ADDITIONAL_ATTACHMENT_SIZE, int RESPONSE_ID,
			String ADDITIONAL_ATTACHMENT_PATH,
			String ADDITIONAL_ATTACHMENT_FILENAME, int SIGNATURE_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.ADDITIONAL_ATTACHMENT_SIZE = ADDITIONAL_ATTACHMENT_SIZE;
		this.RESPONSE_ID = RESPONSE_ID;
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
		this.SIGNATURE_ID = SIGNATURE_ID;
	}

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getADDITIONAL_ATTACHMENT_SIZE() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_SIZE);
	}

	public void setADDITIONAL_ATTACHMENT_SIZE(String ADDITIONAL_ATTACHMENT_SIZE) {
		this.ADDITIONAL_ATTACHMENT_SIZE = ADDITIONAL_ATTACHMENT_SIZE;
	}

	public int getRESPONSE_ID() {
		return RESPONSE_ID;
	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public String getADDITIONAL_ATTACHMENT_PATH() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_PATH);
	}

	public void setADDITIONAL_ATTACHMENT_PATH(String ADDITIONAL_ATTACHMENT_PATH) {
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
	}

	public String getADDITIONAL_ATTACHMENT_FILENAME() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_FILENAME);
	}

	public void setADDITIONAL_ATTACHMENT_FILENAME(
			String ADDITIONAL_ATTACHMENT_FILENAME) {
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public int getSIGNATURE_ID() {
		return SIGNATURE_ID;
	}

	public void setSIGNATURE_ID(int SIGNATURE_ID) {
		this.SIGNATURE_ID = SIGNATURE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ADDITIONAL_ATTACHMENT_ID = r.getInt("ADDITIONAL_ATTACHMENT_ID");
			ADDITIONAL_ATTACHMENT_SIZE = r
					.getString("ADDITIONAL_ATTACHMENT_SIZE");
			RESPONSE_ID = r.getInt("RESPONSE_ID");
			ADDITIONAL_ATTACHMENT_PATH = r
					.getString("ADDITIONAL_ATTACHMENT_PATH");
			ADDITIONAL_ATTACHMENT_FILENAME = r
					.getString("ADDITIONAL_ATTACHMENT_FILENAME");
			SIGNATURE_ID = r.getInt("SIGNATURE_ID");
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
				+ " ( ADDITIONAL_ATTACHMENT_ID, ADDITIONAL_ATTACHMENT_SIZE, RESPONSE_ID, ADDITIONAL_ATTACHMENT_PATH, ADDITIONAL_ATTACHMENT_FILENAME, SIGNATURE_ID ) Values ( '"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "', '"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_SIZE()) + "', '"
				+ this.getRESPONSE_ID() + "', '"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_PATH()) + "', '"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_FILENAME())
				+ "', '" + this.getSIGNATURE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID='"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ADDITIONAL_ATTACHMENT_ID='"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ADDITIONAL_ATTACHMENT_ID='"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "'," +

				ALIAS + ".ADDITIONAL_ATTACHMENT_SIZE='"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_SIZE()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'," +

				ALIAS + ".ADDITIONAL_ATTACHMENT_PATH='"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_PATH()) + "', " +

				ALIAS + ".ADDITIONAL_ATTACHMENT_FILENAME='"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_FILENAME())
				+ "', " +

				ALIAS + ".SIGNATURE_ID='" + this.getSIGNATURE_ID() + "'" +

				" where " + ALIAS + ".ADDITIONAL_ATTACHMENT_ID='"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ADDITIONAL_ATTACHMENT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".ADDITIONAL_ATTACHMENT_SIZE like '%"
				+ filtro + "%' or" + ALIAS + ".RESPONSE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".ADDITIONAL_ATTACHMENT_PATH like '%"
				+ filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_FILENAME like '%" + filtro + "%' or"
				+ ALIAS + ".SIGNATURE_ID like '%" + filtro + "%' ";
	}

	public AdditionalAttachmentsBean toBean() throws RdhiDAOException {
		try {
			AdditionalAttachmentsBean obj = new AdditionalAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
