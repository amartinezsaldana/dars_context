// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.WarrantAttachmentsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class WarrantAttachmentsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "WARRANT_ATTACHMENTS";
	public static final String ALIAS = "warrant_attachments";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int WARRANT_ATTACHMENT_ID;
	private String WARRANT_ATTACHMENT_PATH;
	private String WARRANT_FILENAME;

	public WarrantAttachmentsDAO() {
	}

	public WarrantAttachmentsDAO(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public WarrantAttachmentsDAO(int WARRANT_ATTACHMENT_ID,
			String WARRANT_ATTACHMENT_PATH, String WARRANT_FILENAME) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getWARRANT_ATTACHMENT_PATH() {
		return Utiles.esNulo(WARRANT_ATTACHMENT_PATH);
	}

	public void setWARRANT_ATTACHMENT_PATH(String WARRANT_ATTACHMENT_PATH) {
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
	}

	public String getWARRANT_FILENAME() {
		return Utiles.esNulo(WARRANT_FILENAME);
	}

	public void setWARRANT_FILENAME(String WARRANT_FILENAME) {
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_ATTACHMENT_ID = r.getInt("WARRANT_ATTACHMENT_ID");
			WARRANT_ATTACHMENT_PATH = r.getString("WARRANT_ATTACHMENT_PATH");
			WARRANT_FILENAME = r.getString("WARRANT_FILENAME");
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
				+ " ( WARRANT_ATTACHMENT_ID, WARRANT_ATTACHMENT_PATH, WARRANT_FILENAME ) Values ( '"
				+ this.getWARRANT_ATTACHMENT_ID() + "', '"
				+ escapeString(this.getWARRANT_ATTACHMENT_PATH()) + "', '"
				+ escapeString(this.getWARRANT_FILENAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_ATTACHMENT_ID='" + this.getWARRANT_ATTACHMENT_ID()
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
				+ " where " + ALIAS + ".WARRANT_ATTACHMENT_ID='"
				+ this.getWARRANT_ATTACHMENT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".WARRANT_ATTACHMENT_ID='" + this.getWARRANT_ATTACHMENT_ID()
				+ "'," +

				ALIAS + ".WARRANT_ATTACHMENT_PATH='"
				+ escapeString(this.getWARRANT_ATTACHMENT_PATH()) + "', " +

				ALIAS + ".WARRANT_FILENAME='"
				+ escapeString(this.getWARRANT_FILENAME()) + "' " +

				" where " + ALIAS + ".WARRANT_ATTACHMENT_ID='"
				+ this.getWARRANT_ATTACHMENT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".WARRANT_ATTACHMENT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".WARRANT_ATTACHMENT_PATH like '%" + filtro
				+ "%' or" + ALIAS + ".WARRANT_FILENAME like '%" + filtro
				+ "%' ";
	}

	public WarrantAttachmentsBean toBean() throws RdhiDAOException {
		try {
			WarrantAttachmentsBean obj = new WarrantAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
