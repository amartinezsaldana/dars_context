// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.DwmsLePetitionsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class DwmsLePetitionsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "DWMS_LE_PETITIONS";
	public static final String ALIAS = "dwms_le_petitions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int LEP_ID;
	private int LEP_LE_PK_ID;
	private int LEP_SENT_REQUEST_PK_ID;

	public DwmsLePetitionsDAO() {
	}

	public DwmsLePetitionsDAO(int LEP_ID, int LEP_LE_PK_ID,
			int LEP_SENT_REQUEST_PK_ID) {
		this.LEP_ID = LEP_ID;
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public int getLEP_ID() {
		return LEP_ID;
	}

	public void setLEP_ID(int LEP_ID) {
		this.LEP_ID = LEP_ID;
	}

	public int getLEP_LE_PK_ID() {
		return LEP_LE_PK_ID;
	}

	public void setLEP_LE_PK_ID(int LEP_LE_PK_ID) {
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
	}

	public int getLEP_SENT_REQUEST_PK_ID() {
		return LEP_SENT_REQUEST_PK_ID;
	}

	public void setLEP_SENT_REQUEST_PK_ID(int LEP_SENT_REQUEST_PK_ID) {
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LEP_ID = r.getInt("LEP_ID");
			LEP_LE_PK_ID = r.getInt("LEP_LE_PK_ID");
			LEP_SENT_REQUEST_PK_ID = r.getInt("LEP_SENT_REQUEST_PK_ID");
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
				+ " ( LEP_ID, LEP_LE_PK_ID, LEP_SENT_REQUEST_PK_ID ) Values ( '"
				+ this.getLEP_ID() + "', '" + this.getLEP_LE_PK_ID() + "', '"
				+ this.getLEP_SENT_REQUEST_PK_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LEP_ID='" + this.getLEP_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".LEP_ID='" + this.getLEP_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".LEP_ID='" + this.getLEP_ID() + "'," +

		ALIAS + ".LEP_LE_PK_ID='" + this.getLEP_LE_PK_ID() + "'," +

		ALIAS + ".LEP_SENT_REQUEST_PK_ID='" + this.getLEP_SENT_REQUEST_PK_ID()
				+ "'" +

				" where " + ALIAS + ".LEP_ID='" + this.getLEP_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".LEP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LEP_LE_PK_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LEP_SENT_REQUEST_PK_ID like '%" + filtro + "%' ";
	}

	public DwmsLePetitionsBean toBean() throws RdhiDAOException {
		try {
			DwmsLePetitionsBean obj = new DwmsLePetitionsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
