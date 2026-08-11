// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldNamesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldNamesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_NAMES";
	public static final String ALIAS = "input_field_names";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_NAME_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String SALUTATION;
	private String SURNAME;
	private String SURNAME_PREFIX;
	private String SURNAME_SUFIX;
	private String MIDDLE_NAMES;
	private String FIRSTNAME;
	private String SECOND_SURNAME;
	private String SECOND_SURNAME_PREFIX;
	private String SECOND_SURNAME_SUFFIX;

	public InputFieldNamesDAO() {
	}

	public InputFieldNamesDAO(int INPUT_FIELD_NAME_ID, int INPUT_FIELD_TYPE_ID,
			String SURNAME, String FIRSTNAME) {
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.SURNAME = SURNAME;
		this.FIRSTNAME = FIRSTNAME;
	}

	public InputFieldNamesDAO(int INPUT_FIELD_NAME_ID, int INPUT_FIELD_TYPE_ID,
			String SALUTATION, String SURNAME, String SURNAME_PREFIX,
			String SURNAME_SUFIX, String MIDDLE_NAMES, String FIRSTNAME,
			String SECOND_SURNAME, String SECOND_SURNAME_PREFIX,
			String SECOND_SURNAME_SUFFIX) {
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.SALUTATION = SALUTATION;
		this.SURNAME = SURNAME;
		this.SURNAME_PREFIX = SURNAME_PREFIX;
		this.SURNAME_SUFIX = SURNAME_SUFIX;
		this.MIDDLE_NAMES = MIDDLE_NAMES;
		this.FIRSTNAME = FIRSTNAME;
		this.SECOND_SURNAME = SECOND_SURNAME;
		this.SECOND_SURNAME_PREFIX = SECOND_SURNAME_PREFIX;
		this.SECOND_SURNAME_SUFFIX = SECOND_SURNAME_SUFFIX;
	}

	public int getINPUT_FIELD_NAME_ID() {
		return INPUT_FIELD_NAME_ID;
	}

	public void setINPUT_FIELD_NAME_ID(int INPUT_FIELD_NAME_ID) {
		this.INPUT_FIELD_NAME_ID = INPUT_FIELD_NAME_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getSALUTATION() {
		return Utiles.esNulo(SALUTATION);
	}

	public void setSALUTATION(String SALUTATION) {
		this.SALUTATION = SALUTATION;
	}

	public String getSURNAME() {
		return Utiles.esNulo(SURNAME);
	}

	public void setSURNAME(String SURNAME) {
		this.SURNAME = SURNAME;
	}

	public String getSURNAME_PREFIX() {
		return Utiles.esNulo(SURNAME_PREFIX);
	}

	public void setSURNAME_PREFIX(String SURNAME_PREFIX) {
		this.SURNAME_PREFIX = SURNAME_PREFIX;
	}

	public String getSURNAME_SUFIX() {
		return Utiles.esNulo(SURNAME_SUFIX);
	}

	public void setSURNAME_SUFIX(String SURNAME_SUFIX) {
		this.SURNAME_SUFIX = SURNAME_SUFIX;
	}

	public String getMIDDLE_NAMES() {
		return Utiles.esNulo(MIDDLE_NAMES);
	}

	public void setMIDDLE_NAMES(String MIDDLE_NAMES) {
		this.MIDDLE_NAMES = MIDDLE_NAMES;
	}

	public String getFIRSTNAME() {
		return Utiles.esNulo(FIRSTNAME);
	}

	public void setFIRSTNAME(String FIRSTNAME) {
		this.FIRSTNAME = FIRSTNAME;
	}

	public String getSECOND_SURNAME() {
		return Utiles.esNulo(SECOND_SURNAME);
	}

	public void setSECOND_SURNAME(String SECOND_SURNAME) {
		this.SECOND_SURNAME = SECOND_SURNAME;
	}

	public String getSECOND_SURNAME_PREFIX() {
		return Utiles.esNulo(SECOND_SURNAME_PREFIX);
	}

	public void setSECOND_SURNAME_PREFIX(String SECOND_SURNAME_PREFIX) {
		this.SECOND_SURNAME_PREFIX = SECOND_SURNAME_PREFIX;
	}

	public String getSECOND_SURNAME_SUFFIX() {
		return Utiles.esNulo(SECOND_SURNAME_SUFFIX);
	}

	public void setSECOND_SURNAME_SUFFIX(String SECOND_SURNAME_SUFFIX) {
		this.SECOND_SURNAME_SUFFIX = SECOND_SURNAME_SUFFIX;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_NAME_ID = r.getInt("INPUT_FIELD_NAME_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			SALUTATION = r.getString("SALUTATION");
			SURNAME = r.getString("SURNAME");
			SURNAME_PREFIX = r.getString("SURNAME_PREFIX");
			SURNAME_SUFIX = r.getString("SURNAME_SUFIX");
			MIDDLE_NAMES = r.getString("MIDDLE_NAMES");
			FIRSTNAME = r.getString("FIRSTNAME");
			SECOND_SURNAME = r.getString("SECOND_SURNAME");
			SECOND_SURNAME_PREFIX = r.getString("SECOND_SURNAME_PREFIX");
			SECOND_SURNAME_SUFFIX = r.getString("SECOND_SURNAME_SUFFIX");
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
				+ " ( INPUT_FIELD_NAME_ID, INPUT_FIELD_TYPE_ID, SALUTATION, SURNAME, SURNAME_PREFIX, SURNAME_SUFIX, MIDDLE_NAMES, FIRSTNAME, SECOND_SURNAME, SECOND_SURNAME_PREFIX, SECOND_SURNAME_SUFFIX ) Values ( '"
				+ this.getINPUT_FIELD_NAME_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getSALUTATION()) + "', '"
				+ escapeString(this.getSURNAME()) + "', '"
				+ escapeString(this.getSURNAME_PREFIX()) + "', '"
				+ escapeString(this.getSURNAME_SUFIX()) + "', '"
				+ escapeString(this.getMIDDLE_NAMES()) + "', '"
				+ escapeString(this.getFIRSTNAME()) + "', '"
				+ escapeString(this.getSECOND_SURNAME()) + "', '"
				+ escapeString(this.getSECOND_SURNAME_PREFIX()) + "', '"
				+ escapeString(this.getSECOND_SURNAME_SUFFIX()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_NAME_ID='" + this.getINPUT_FIELD_NAME_ID()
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
				+ " where " + ALIAS + ".INPUT_FIELD_NAME_ID='"
				+ this.getINPUT_FIELD_NAME_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_NAME_ID='" + this.getINPUT_FIELD_NAME_ID() + "',"
				+

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".SALUTATION='" + escapeString(this.getSALUTATION())
				+ "', " +

				ALIAS + ".SURNAME='" + escapeString(this.getSURNAME()) + "', " +

				ALIAS + ".SURNAME_PREFIX='"
				+ escapeString(this.getSURNAME_PREFIX()) + "', " +

				ALIAS + ".SURNAME_SUFIX='"
				+ escapeString(this.getSURNAME_SUFIX()) + "', " +

				ALIAS + ".MIDDLE_NAMES='"
				+ escapeString(this.getMIDDLE_NAMES()) + "', " +

				ALIAS + ".FIRSTNAME='" + escapeString(this.getFIRSTNAME())
				+ "', " +

				ALIAS + ".SECOND_SURNAME='"
				+ escapeString(this.getSECOND_SURNAME()) + "', " +

				ALIAS + ".SECOND_SURNAME_PREFIX='"
				+ escapeString(this.getSECOND_SURNAME_PREFIX()) + "', " +

				ALIAS + ".SECOND_SURNAME_SUFFIX='"
				+ escapeString(this.getSECOND_SURNAME_SUFFIX()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_NAME_ID='"
				+ this.getINPUT_FIELD_NAME_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_NAME_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".SALUTATION like '%" + filtro + "%' or"
				+ ALIAS + ".SURNAME like '%" + filtro + "%' or" + ALIAS
				+ ".SURNAME_PREFIX like '%" + filtro + "%' or" + ALIAS
				+ ".SURNAME_SUFIX like '%" + filtro + "%' or" + ALIAS
				+ ".MIDDLE_NAMES like '%" + filtro + "%' or" + ALIAS
				+ ".FIRSTNAME like '%" + filtro + "%' or" + ALIAS
				+ ".SECOND_SURNAME like '%" + filtro + "%' or" + ALIAS
				+ ".SECOND_SURNAME_PREFIX like '%" + filtro + "%' or" + ALIAS
				+ ".SECOND_SURNAME_SUFFIX like '%" + filtro + "%' ";
	}

	public InputFieldNamesBean toBean() throws RdhiDAOException {
		try {
			InputFieldNamesBean obj = new InputFieldNamesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
