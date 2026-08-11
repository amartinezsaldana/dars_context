// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_TYPES";
	public static final String ALIAS = "input_field_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int IN_FIELD_TYPE_ID;
	private String IN_FIELD_TYPE_VALUE;
	private String IN_FIELD_TYPE_SHOW;
	private String IN_FIELD_TYPE_DESC;
	private String IN_FIELD_TYPE_PREALTA;

	public InputFieldTypesDAO() {
	}

	public InputFieldTypesDAO(int IN_FIELD_TYPE_ID, String IN_FIELD_TYPE_VALUE) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public InputFieldTypesDAO(int IN_FIELD_TYPE_ID, String IN_FIELD_TYPE_VALUE,
			String IN_FIELD_TYPE_SHOW, String IN_FIELD_TYPE_DESC,
			String IN_FIELD_TYPE_PREALTA) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
		this.IN_FIELD_TYPE_SHOW = IN_FIELD_TYPE_SHOW;
		this.IN_FIELD_TYPE_DESC = IN_FIELD_TYPE_DESC;
		this.IN_FIELD_TYPE_PREALTA = IN_FIELD_TYPE_PREALTA;
	}

	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(int IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getIN_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(IN_FIELD_TYPE_VALUE);
	}

	public void setIN_FIELD_TYPE_VALUE(String IN_FIELD_TYPE_VALUE) {
		this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	}

	public String getIN_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(IN_FIELD_TYPE_SHOW);
	}

	public void setIN_FIELD_TYPE_SHOW(String IN_FIELD_TYPE_SHOW) {
		this.IN_FIELD_TYPE_SHOW = IN_FIELD_TYPE_SHOW;
	}

	public String getIN_FIELD_TYPE_DESC() {
		return Utiles.esNulo(IN_FIELD_TYPE_DESC);
	}

	public void setIN_FIELD_TYPE_DESC(String IN_FIELD_TYPE_DESC) {
		this.IN_FIELD_TYPE_DESC = IN_FIELD_TYPE_DESC;
	}

	public String getIN_FIELD_TYPE_PREALTA() {
		return Utiles.esNulo(IN_FIELD_TYPE_PREALTA);
	}

	public void setIN_FIELD_TYPE_PREALTA(String IN_FIELD_TYPE_PREALTA) {
		this.IN_FIELD_TYPE_PREALTA = IN_FIELD_TYPE_PREALTA;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			IN_FIELD_TYPE_ID = r.getInt("IN_FIELD_TYPE_ID");
			IN_FIELD_TYPE_VALUE = r.getString("IN_FIELD_TYPE_VALUE");
			IN_FIELD_TYPE_SHOW = r.getString("IN_FIELD_TYPE_SHOW");
			IN_FIELD_TYPE_DESC = r.getString("IN_FIELD_TYPE_DESC");
			IN_FIELD_TYPE_PREALTA = r.getString("IN_FIELD_TYPE_PREALTA");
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
				+ " ( IN_FIELD_TYPE_ID, IN_FIELD_TYPE_VALUE, IN_FIELD_TYPE_SHOW, IN_FIELD_TYPE_DESC, IN_FIELD_TYPE_PREALTA ) Values ( '"
				+ this.getIN_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getIN_FIELD_TYPE_VALUE()) + "', '"
				+ escapeString(this.getIN_FIELD_TYPE_SHOW()) + "', '"
				+ escapeString(this.getIN_FIELD_TYPE_DESC()) + "', '"
				+ escapeString(this.getIN_FIELD_TYPE_PREALTA()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".IN_FIELD_TYPE_ID='" + this.getIN_FIELD_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".IN_FIELD_TYPE_ID='"
				+ this.getIN_FIELD_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".IN_FIELD_TYPE_ID='" + this.getIN_FIELD_TYPE_ID() + "'," +

		ALIAS + ".IN_FIELD_TYPE_VALUE='"
				+ escapeString(this.getIN_FIELD_TYPE_VALUE()) + "', " +

				ALIAS + ".IN_FIELD_TYPE_SHOW='"
				+ escapeString(this.getIN_FIELD_TYPE_SHOW()) + "', " +

				ALIAS + ".IN_FIELD_TYPE_DESC='"
				+ escapeString(this.getIN_FIELD_TYPE_DESC()) + "', " +

				ALIAS + ".IN_FIELD_TYPE_PREALTA='"
				+ escapeString(this.getIN_FIELD_TYPE_PREALTA()) + "' " +

				" where " + ALIAS + ".IN_FIELD_TYPE_ID='"
				+ this.getIN_FIELD_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".IN_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".IN_FIELD_TYPE_VALUE like '%" + filtro
				+ "%' or" + ALIAS + ".IN_FIELD_TYPE_SHOW like '%" + filtro
				+ "%' or" + ALIAS + ".IN_FIELD_TYPE_DESC like '%" + filtro
				+ "%' or" + ALIAS + ".IN_FIELD_TYPE_PREALTA like '%" + filtro
				+ "%' ";
	}

	public InputFieldTypesBean toBean() throws RdhiDAOException {
		try {
			InputFieldTypesBean obj = new InputFieldTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
