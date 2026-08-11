// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1InputFieldValuesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1InputFieldValuesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_INPUT_FIELD_VALUES";
	public static final String ALIAS = "hi1_input_field_values";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_ID;
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldValuesDAO() {
	}

	public Hi1InputFieldValuesDAO(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public Hi1InputFieldValuesDAO(int INPUT_FIELD_ID, String INPUT_FIELD_VALUE,
			int INTERCEPTION_CRITERIA_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_VALUE);
	}

	public void setINPUT_FIELD_VALUE(String INPUT_FIELD_VALUE) {
		this.INPUT_FIELD_VALUE = INPUT_FIELD_VALUE;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_ID = r.getInt("INPUT_FIELD_ID");
			INPUT_FIELD_VALUE = r.getString("INPUT_FIELD_VALUE");
			INTERCEPTION_CRITERIA_ID = r.getInt("INTERCEPTION_CRITERIA_ID");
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
				+ " ( INPUT_FIELD_ID, INPUT_FIELD_VALUE, INTERCEPTION_CRITERIA_ID ) Values ( '"
				+ this.getINPUT_FIELD_ID() + "', '"
				+ escapeString(this.getINPUT_FIELD_VALUE()) + "', '"
				+ this.getINTERCEPTION_CRITERIA_ID() + "' )";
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

		ALIAS + ".INPUT_FIELD_VALUE='"
				+ escapeString(this.getINPUT_FIELD_VALUE()) + "', " +

				ALIAS + ".INTERCEPTION_CRITERIA_ID='"
				+ this.getINTERCEPTION_CRITERIA_ID() + "'" +

				" where " + ALIAS + ".INPUT_FIELD_ID='"
				+ this.getINPUT_FIELD_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_ID like '%" + filtro + "%' or"
				+ ALIAS + ".INPUT_FIELD_VALUE like '%" + filtro + "%' or"
				+ ALIAS + ".INTERCEPTION_CRITERIA_ID like '%" + filtro + "%' ";
	}

	public Hi1InputFieldValuesBean toBean() throws RdhiDAOException {
		try {
			Hi1InputFieldValuesBean obj = new Hi1InputFieldValuesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
