// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.RequestFieldTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class RequestFieldTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "REQUEST_FIELD_TYPES";
	public static final String ALIAS = "request_field_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int REQ_FIELD_TYPE_ID;
	private String REQ_FIELD_TYPE_VALUE;
	private String REQ_FIELD_TYPE_SHOW;
	private String REQ_FIELD_TYPE_DESC;

	public RequestFieldTypesDAO() {
	}

	public RequestFieldTypesDAO(int REQ_FIELD_TYPE_ID,
			String REQ_FIELD_TYPE_VALUE) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
	}

	public RequestFieldTypesDAO(int REQ_FIELD_TYPE_ID,
			String REQ_FIELD_TYPE_VALUE, String REQ_FIELD_TYPE_SHOW,
			String REQ_FIELD_TYPE_DESC) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
		this.REQ_FIELD_TYPE_SHOW = REQ_FIELD_TYPE_SHOW;
		this.REQ_FIELD_TYPE_DESC = REQ_FIELD_TYPE_DESC;
	}

	public int getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;
	}

	public void setREQ_FIELD_TYPE_ID(int REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
	}

	public String getREQ_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(REQ_FIELD_TYPE_VALUE);
	}

	public void setREQ_FIELD_TYPE_VALUE(String REQ_FIELD_TYPE_VALUE) {
		this.REQ_FIELD_TYPE_VALUE = REQ_FIELD_TYPE_VALUE;
	}

	public String getREQ_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(REQ_FIELD_TYPE_SHOW);
	}

	public void setREQ_FIELD_TYPE_SHOW(String REQ_FIELD_TYPE_SHOW) {
		this.REQ_FIELD_TYPE_SHOW = REQ_FIELD_TYPE_SHOW;
	}

	public String getREQ_FIELD_TYPE_DESC() {
		return Utiles.esNulo(REQ_FIELD_TYPE_DESC);
	}

	public void setREQ_FIELD_TYPE_DESC(String REQ_FIELD_TYPE_DESC) {
		this.REQ_FIELD_TYPE_DESC = REQ_FIELD_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			REQ_FIELD_TYPE_ID = r.getInt("REQ_FIELD_TYPE_ID");
			REQ_FIELD_TYPE_VALUE = r.getString("REQ_FIELD_TYPE_VALUE");
			REQ_FIELD_TYPE_SHOW = r.getString("REQ_FIELD_TYPE_SHOW");
			REQ_FIELD_TYPE_DESC = r.getString("REQ_FIELD_TYPE_DESC");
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
				+ " ( REQ_FIELD_TYPE_ID, REQ_FIELD_TYPE_VALUE, REQ_FIELD_TYPE_SHOW, REQ_FIELD_TYPE_DESC ) Values ( '"
				+ this.getREQ_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getREQ_FIELD_TYPE_VALUE()) + "', '"
				+ escapeString(this.getREQ_FIELD_TYPE_SHOW()) + "', '"
				+ escapeString(this.getREQ_FIELD_TYPE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".REQ_FIELD_TYPE_ID='" + this.getREQ_FIELD_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".REQ_FIELD_TYPE_ID='"
				+ this.getREQ_FIELD_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".REQ_FIELD_TYPE_ID='" + this.getREQ_FIELD_TYPE_ID() + "'," +

		ALIAS + ".REQ_FIELD_TYPE_VALUE='"
				+ escapeString(this.getREQ_FIELD_TYPE_VALUE()) + "', " +

				ALIAS + ".REQ_FIELD_TYPE_SHOW='"
				+ escapeString(this.getREQ_FIELD_TYPE_SHOW()) + "', " +

				ALIAS + ".REQ_FIELD_TYPE_DESC='"
				+ escapeString(this.getREQ_FIELD_TYPE_DESC()) + "' " +

				" where " + ALIAS + ".REQ_FIELD_TYPE_ID='"
				+ this.getREQ_FIELD_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".REQ_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".REQ_FIELD_TYPE_VALUE like '%" + filtro
				+ "%' or" + ALIAS + ".REQ_FIELD_TYPE_SHOW like '%" + filtro
				+ "%' or" + ALIAS + ".REQ_FIELD_TYPE_DESC like '%" + filtro
				+ "%' ";
	}

	public RequestFieldTypesBean toBean() throws RdhiDAOException {
		try {
			RequestFieldTypesBean obj = new RequestFieldTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
