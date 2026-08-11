// Generated 11-jun-2018 10:36:12 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Il001ApiReceptionStateBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Il001ApiReceptionStateDAO extends AbstractRdhiDAO {

	public static final String TABLA = "IL001_API_RECEPTION_STATE";
	public static final String ALIAS = "il001_api_reception_state";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int IL001_ID;
	private String IL001_STATE_DESC;

	public Il001ApiReceptionStateDAO() {
	}

	public Il001ApiReceptionStateDAO(int IL001_ID, String IL001_STATE_DESC) {
		this.IL001_ID = IL001_ID;
		this.IL001_STATE_DESC = IL001_STATE_DESC;
	}

	public int getIL001_ID() {
		return IL001_ID;
	}

	public void setIL001_ID(int IL001_ID) {
		this.IL001_ID = IL001_ID;
	}

	public String getIL001_STATE_DESC() {
		return Utiles.esNulo(IL001_STATE_DESC);
	}

	public void setIL001_STATE_DESC(String IL001_STATE_DESC) {
		this.IL001_STATE_DESC = IL001_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			IL001_ID = r.getInt("IL001_ID");
			IL001_STATE_DESC = r.getString("IL001_STATE_DESC");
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
				+ " ( IL001_ID, IL001_STATE_DESC ) Values ( '"
				+ this.getIL001_ID() + "', '"
				+ escapeString(this.getIL001_STATE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".IL001_ID='" + this.getIL001_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".IL001_ID='" + this.getIL001_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".IL001_ID='" + this.getIL001_ID() + "'," +

		ALIAS + ".IL001_STATE_DESC='"
				+ escapeString(this.getIL001_STATE_DESC()) + "' " +

				" where " + ALIAS + ".IL001_ID='" + this.getIL001_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".IL001_ID like '%" + filtro + "%' or"
				+ ALIAS + ".IL001_STATE_DESC like '%" + filtro + "%' ";
	}

	public Il001ApiReceptionStateBean toBean() throws RdhiDAOException {
		try {
			Il001ApiReceptionStateBean obj = new Il001ApiReceptionStateBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
