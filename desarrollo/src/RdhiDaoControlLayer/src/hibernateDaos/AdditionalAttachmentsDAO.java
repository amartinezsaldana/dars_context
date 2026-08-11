// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.AdditionalAttachmentsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class AdditionalAttachmentsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "ADDITIONAL_ATTACHMENTS";
	public static final String ALIAS = "additional_attachments";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int ADDITIONAL_ATTACHMENT_ID;
	private String ADDITIONAL_ATTACHMENT_PATH;
	private String ADDITIONAL_ATTACHMENT_FILENAME;

	public AdditionalAttachmentsDAO() {
	}

	public AdditionalAttachmentsDAO(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public AdditionalAttachmentsDAO(int ADDITIONAL_ATTACHMENT_ID,
			String ADDITIONAL_ATTACHMENT_PATH,
			String ADDITIONAL_ATTACHMENT_FILENAME) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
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

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ADDITIONAL_ATTACHMENT_ID = r.getInt("ADDITIONAL_ATTACHMENT_ID");
			ADDITIONAL_ATTACHMENT_PATH = r
					.getString("ADDITIONAL_ATTACHMENT_PATH");
			ADDITIONAL_ATTACHMENT_FILENAME = r
					.getString("ADDITIONAL_ATTACHMENT_FILENAME");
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
				+ " ( ADDITIONAL_ATTACHMENT_ID, ADDITIONAL_ATTACHMENT_PATH, ADDITIONAL_ATTACHMENT_FILENAME ) Values ( '"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "', '"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_PATH()) + "', '"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_FILENAME())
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

				ALIAS + ".ADDITIONAL_ATTACHMENT_PATH='"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_PATH()) + "', " +

				ALIAS + ".ADDITIONAL_ATTACHMENT_FILENAME='"
				+ escapeString(this.getADDITIONAL_ATTACHMENT_FILENAME()) + "' "
				+

				" where " + ALIAS + ".ADDITIONAL_ATTACHMENT_ID='"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ADDITIONAL_ATTACHMENT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".ADDITIONAL_ATTACHMENT_PATH like '%"
				+ filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_FILENAME like '%" + filtro + "%' ";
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
