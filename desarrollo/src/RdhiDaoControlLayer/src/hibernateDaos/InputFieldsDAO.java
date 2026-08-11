// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELDS";
	public static final String ALIAS = "input_fields";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_VALUE;
	private String FIELD_TYPE_DESC;

	public InputFieldsDAO() {
	}

	public InputFieldsDAO(int INPUT_FIELD_ID, int INPUT_FIELD_TYPE_ID,
			String INPUT_FIELD_VALUE, String FIELD_TYPE_DESC) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.FIELD_TYPE_DESC = FIELD_TYPE_DESC;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_VALUE);
	}

	public void setINPUT_FIELD_VALUE(String INPUT_FIELD_VALUE) {
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
	}

	public String getFIELD_TYPE_DESC() {
		return Utiles.esNulo(FIELD_TYPE_DESC);
	}

	public void setFIELD_TYPE_DESC(String FIELD_TYPE_DESC) {
		this.FIELD_TYPE_DESC = FIELD_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_ID = r.getInt("INPUT_FIELD_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			INPUT_FIELD_VALUE = r.getString("INPUT_FIELD_VALUE");
			FIELD_TYPE_DESC = r.getString("FIELD_TYPE_DESC");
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
				+ " ( INPUT_FIELD_ID, INPUT_FIELD_TYPE_ID, INPUT_FIELD_VALUE, FIELD_TYPE_DESC ) Values ( '"
				+ this.getINPUT_FIELD_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getINPUT_FIELD_VALUE()) + "', '"
				+ escapeString(this.getFIELD_TYPE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_ID='" + this.getINPUT_FIELD_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_ID='"
				+ this.getINPUT_FIELD_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_ID='" + this.getINPUT_FIELD_ID() + "'," +

		ALIAS + ".INPUT_FIELD_TYPE_ID='" + this.getINPUT_FIELD_TYPE_ID() + "',"
				+

				ALIAS + ".INPUT_FIELD_VALUE='"
				+ escapeString(this.getINPUT_FIELD_VALUE()) + "', " +

				ALIAS + ".FIELD_TYPE_DESC='"
				+ escapeString(this.getFIELD_TYPE_DESC()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_ID='"
				+ this.getINPUT_FIELD_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_ID like '%" + filtro + "%' or"
				+ ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".INPUT_FIELD_VALUE like '%" + filtro + "%' or"
				+ ALIAS + ".FIELD_TYPE_DESC like '%" + filtro + "%' ";
	}

	public InputFieldsBean toBean() throws RdhiDAOException {
		try {
			InputFieldsBean obj = new InputFieldsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
