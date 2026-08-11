// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.FilesWithAckBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class FilesWithAckDAO extends AbstractRdhiDAO {

	public static final String TABLA = "FILES_WITH_ACK";
	public static final String ALIAS = "files_with_ack";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int FILENAME_ID;
	private String FILENAME;

	public FilesWithAckDAO() {
	}

	public FilesWithAckDAO(int FILENAME_ID, String FILENAME) {
		this.FILENAME_ID = FILENAME_ID;
		this.FILENAME = FILENAME;
	}

	public int getFILENAME_ID() {
		return FILENAME_ID;
	}

	public void setFILENAME_ID(int FILENAME_ID) {
		this.FILENAME_ID = FILENAME_ID;
	}

	public String getFILENAME() {
		return Utiles.esNulo(FILENAME);
	}

	public void setFILENAME(String FILENAME) {
		this.FILENAME = FILENAME;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FILENAME_ID = r.getInt("FILENAME_ID");
			FILENAME = r.getString("FILENAME");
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
		insert = "Insert into " + TABLA
				+ " ( FILENAME_ID, FILENAME ) Values ( '"
				+ this.getFILENAME_ID() + "', '"
				+ escapeString(this.getFILENAME()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".FILENAME_ID='" + this.getFILENAME_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".FILENAME_ID='" + this.getFILENAME_ID()
				+ "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".FILENAME_ID='" + this.getFILENAME_ID() + "'," +

		ALIAS + ".FILENAME='" + escapeString(this.getFILENAME()) + "' " +

		" where " + ALIAS + ".FILENAME_ID='" + this.getFILENAME_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".FILENAME_ID like '%" + filtro + "%' or"
				+ ALIAS + ".FILENAME like '%" + filtro + "%' ";
	}

	public FilesWithAckBean toBean() throws RdhiDAOException {
		try {
			FilesWithAckBean obj = new FilesWithAckBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
