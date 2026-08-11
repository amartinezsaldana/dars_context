// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1InputFieldTelephonyBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1InputFieldTelephonyDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_INPUT_FIELD_TELEPHONY";
	public static final String ALIAS = "hi1_input_field_telephony";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_INPUT_FIELD_TELEPHONY_ID;
	private int COUNTRY_ID;
	private String INPUT_FIELD_TELEPHONY_VALUE;
	private int INTERCEPTION_CRITERIA_ID;

	public Hi1InputFieldTelephonyDAO() {
	}

	public Hi1InputFieldTelephonyDAO(int HI1_INPUT_FIELD_TELEPHONY_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public Hi1InputFieldTelephonyDAO(int HI1_INPUT_FIELD_TELEPHONY_ID,
			int COUNTRY_ID, String INPUT_FIELD_TELEPHONY_VALUE,
			int INTERCEPTION_CRITERIA_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
		this.COUNTRY_ID = COUNTRY_ID;
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public int getHI1_INPUT_FIELD_TELEPHONY_ID() {
		return HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public void setHI1_INPUT_FIELD_TELEPHONY_ID(int HI1_INPUT_FIELD_TELEPHONY_ID) {
		this.HI1_INPUT_FIELD_TELEPHONY_ID = HI1_INPUT_FIELD_TELEPHONY_ID;
	}

	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(int COUNTRY_ID) {
		this.COUNTRY_ID = COUNTRY_ID;
	}

	public String getINPUT_FIELD_TELEPHONY_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TELEPHONY_VALUE);
	}

	public void setINPUT_FIELD_TELEPHONY_VALUE(
			String INPUT_FIELD_TELEPHONY_VALUE) {
		this.INPUT_FIELD_TELEPHONY_VALUE = INPUT_FIELD_TELEPHONY_VALUE;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_INPUT_FIELD_TELEPHONY_ID = r
					.getInt("HI1_INPUT_FIELD_TELEPHONY_ID");
			COUNTRY_ID = r.getInt("COUNTRY_ID");
			INPUT_FIELD_TELEPHONY_VALUE = r
					.getString("INPUT_FIELD_TELEPHONY_VALUE");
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
				+ " ( HI1_INPUT_FIELD_TELEPHONY_ID, COUNTRY_ID, INPUT_FIELD_TELEPHONY_VALUE, INTERCEPTION_CRITERIA_ID ) Values ( '"
				+ this.getHI1_INPUT_FIELD_TELEPHONY_ID() + "', '"
				+ this.getCOUNTRY_ID() + "', '"
				+ escapeString(this.getINPUT_FIELD_TELEPHONY_VALUE()) + "', '"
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
				+ ".HI1_INPUT_FIELD_TELEPHONY_ID='"
				+ this.getHI1_INPUT_FIELD_TELEPHONY_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_INPUT_FIELD_TELEPHONY_ID='"
				+ this.getHI1_INPUT_FIELD_TELEPHONY_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_INPUT_FIELD_TELEPHONY_ID='"
				+ this.getHI1_INPUT_FIELD_TELEPHONY_ID() + "'," +

				ALIAS + ".COUNTRY_ID='" + this.getCOUNTRY_ID() + "'," +

				ALIAS + ".INPUT_FIELD_TELEPHONY_VALUE='"
				+ escapeString(this.getINPUT_FIELD_TELEPHONY_VALUE()) + "', " +

				ALIAS + ".INTERCEPTION_CRITERIA_ID='"
				+ this.getINTERCEPTION_CRITERIA_ID() + "'" +

				" where " + ALIAS + ".HI1_INPUT_FIELD_TELEPHONY_ID='"
				+ this.getHI1_INPUT_FIELD_TELEPHONY_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_INPUT_FIELD_TELEPHONY_ID like '%"
				+ filtro + "%' or" + ALIAS + ".COUNTRY_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TELEPHONY_VALUE like '%"
				+ filtro + "%' or" + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID like '%" + filtro + "%' ";
	}

	public Hi1InputFieldTelephonyBean toBean() throws RdhiDAOException {
		try {
			Hi1InputFieldTelephonyBean obj = new Hi1InputFieldTelephonyBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
