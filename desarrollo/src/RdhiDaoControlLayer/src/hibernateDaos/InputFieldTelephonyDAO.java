// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldTelephonyBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldTelephonyDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_TELEPHONY";
	public static final String ALIAS = "input_field_telephony";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_TELEPHONY_ID;
	private int INPUT_FIELD_TYPE_ID;
	private int COUNTRY_ID;
	private String INPUT_FIELD_NUMBER;

	public InputFieldTelephonyDAO() {
	}

	public InputFieldTelephonyDAO(int INPUT_FIELD_TELEPHONY_ID,
			int INPUT_FIELD_TYPE_ID, int COUNTRY_ID, String INPUT_FIELD_NUMBER) {
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public int getINPUT_FIELD_TELEPHONY_ID() {
		return INPUT_FIELD_TELEPHONY_ID;
	}

	public void setINPUT_FIELD_TELEPHONY_ID(int INPUT_FIELD_TELEPHONY_ID) {
		this.INPUT_FIELD_TELEPHONY_ID = INPUT_FIELD_TELEPHONY_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_NUMBER() {
		return Utiles.esNulo(INPUT_FIELD_NUMBER);
	}

	public void setINPUT_FIELD_NUMBER(String INPUT_FIELD_NUMBER) {
		this.INPUT_FIELD_NUMBER = INPUT_FIELD_NUMBER;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_TELEPHONY_ID = r.getInt("INPUT_FIELD_TELEPHONY_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			COUNTRY_ID = r.getInt("COUNTRY_ID");
			INPUT_FIELD_NUMBER = r.getString("INPUT_FIELD_NUMBER");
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
				+ " ( INPUT_FIELD_TELEPHONY_ID, INPUT_FIELD_TYPE_ID, COUNTRY_ID, INPUT_FIELD_NUMBER ) Values ( '"
				+ this.getINPUT_FIELD_TELEPHONY_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '" + this.getCOUNTRY_ID()
				+ "', '" + escapeString(this.getINPUT_FIELD_NUMBER()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_TELEPHONY_ID='"
				+ this.getINPUT_FIELD_TELEPHONY_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_TELEPHONY_ID='"
				+ this.getINPUT_FIELD_TELEPHONY_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_TELEPHONY_ID='"
				+ this.getINPUT_FIELD_TELEPHONY_ID() + "'," +

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".COUNTRY_ID='" + this.getCOUNTRY_ID() + "'," +

				ALIAS + ".INPUT_FIELD_NUMBER='"
				+ escapeString(this.getINPUT_FIELD_NUMBER()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_TELEPHONY_ID='"
				+ this.getINPUT_FIELD_TELEPHONY_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_TELEPHONY_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".COUNTRY_ID like '%" + filtro + "%' or"
				+ ALIAS + ".INPUT_FIELD_NUMBER like '%" + filtro + "%' ";
	}

	public InputFieldTelephonyBean toBean() throws RdhiDAOException {
		try {
			InputFieldTelephonyBean obj = new InputFieldTelephonyBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
