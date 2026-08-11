// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldPaymentsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldPaymentsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_PAYMENTS";
	public static final String ALIAS = "input_field_payments";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_PAYMENT_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_PAYMENT_METHOD_NUM;
	private String INPUT_FIELD_PAYMENT_AMOUNT;
	private String INPUT_FIELD_PAYMENT_DATE;

	public InputFieldPaymentsDAO() {
	}

	public InputFieldPaymentsDAO(int INPUT_FIELD_PAYMENT_ID,
			int INPUT_FIELD_TYPE_ID, String INPUT_FIELD_PAYMENT_METHOD_NUM,
			String INPUT_FIELD_PAYMENT_AMOUNT, String INPUT_FIELD_PAYMENT_DATE) {
		this.INPUT_FIELD_PAYMENT_ID = INPUT_FIELD_PAYMENT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_PAYMENT_METHOD_NUM = INPUT_FIELD_PAYMENT_METHOD_NUM;
		this.INPUT_FIELD_PAYMENT_AMOUNT = INPUT_FIELD_PAYMENT_AMOUNT;
		this.INPUT_FIELD_PAYMENT_DATE = INPUT_FIELD_PAYMENT_DATE;
	}

	public int getINPUT_FIELD_PAYMENT_ID() {
		return INPUT_FIELD_PAYMENT_ID;
	}

	public void setINPUT_FIELD_PAYMENT_ID(int INPUT_FIELD_PAYMENT_ID) {
		this.INPUT_FIELD_PAYMENT_ID = INPUT_FIELD_PAYMENT_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_PAYMENT_METHOD_NUM() {
		return Utiles.esNulo(INPUT_FIELD_PAYMENT_METHOD_NUM);
	}

	public void setINPUT_FIELD_PAYMENT_METHOD_NUM(
			String INPUT_FIELD_PAYMENT_METHOD_NUM) {
		this.INPUT_FIELD_PAYMENT_METHOD_NUM = INPUT_FIELD_PAYMENT_METHOD_NUM;
	}

	public String getINPUT_FIELD_PAYMENT_AMOUNT() {
		return Utiles.esNulo(INPUT_FIELD_PAYMENT_AMOUNT);
	}

	public void setINPUT_FIELD_PAYMENT_AMOUNT(String INPUT_FIELD_PAYMENT_AMOUNT) {
		this.INPUT_FIELD_PAYMENT_AMOUNT = INPUT_FIELD_PAYMENT_AMOUNT;
	}

	public String getINPUT_FIELD_PAYMENT_DATE() {
		return Utiles.esNulo(INPUT_FIELD_PAYMENT_DATE);
	}

	public void setINPUT_FIELD_PAYMENT_DATE(String INPUT_FIELD_PAYMENT_DATE) {
		this.INPUT_FIELD_PAYMENT_DATE = INPUT_FIELD_PAYMENT_DATE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_PAYMENT_ID = r.getInt("INPUT_FIELD_PAYMENT_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			INPUT_FIELD_PAYMENT_METHOD_NUM = r
					.getString("INPUT_FIELD_PAYMENT_METHOD_NUM");
			INPUT_FIELD_PAYMENT_AMOUNT = r
					.getString("INPUT_FIELD_PAYMENT_AMOUNT");
			INPUT_FIELD_PAYMENT_DATE = r.getString("INPUT_FIELD_PAYMENT_DATE");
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
				+ " ( INPUT_FIELD_PAYMENT_ID, INPUT_FIELD_TYPE_ID, INPUT_FIELD_PAYMENT_METHOD_NUM, INPUT_FIELD_PAYMENT_AMOUNT, INPUT_FIELD_PAYMENT_DATE ) Values ( '"
				+ this.getINPUT_FIELD_PAYMENT_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getINPUT_FIELD_PAYMENT_METHOD_NUM())
				+ "', '" + escapeString(this.getINPUT_FIELD_PAYMENT_AMOUNT())
				+ "', '" + escapeString(this.getINPUT_FIELD_PAYMENT_DATE())
				+ "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_PAYMENT_ID='"
				+ this.getINPUT_FIELD_PAYMENT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_PAYMENT_ID='"
				+ this.getINPUT_FIELD_PAYMENT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_PAYMENT_ID='" + this.getINPUT_FIELD_PAYMENT_ID()
				+ "'," +

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".INPUT_FIELD_PAYMENT_METHOD_NUM='"
				+ escapeString(this.getINPUT_FIELD_PAYMENT_METHOD_NUM())
				+ "', " +

				ALIAS + ".INPUT_FIELD_PAYMENT_AMOUNT='"
				+ escapeString(this.getINPUT_FIELD_PAYMENT_AMOUNT()) + "', " +

				ALIAS + ".INPUT_FIELD_PAYMENT_DATE='"
				+ escapeString(this.getINPUT_FIELD_PAYMENT_DATE()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_PAYMENT_ID='"
				+ this.getINPUT_FIELD_PAYMENT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_PAYMENT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_PAYMENT_METHOD_NUM like '%"
				+ filtro + "%' or" + ALIAS
				+ ".INPUT_FIELD_PAYMENT_AMOUNT like '%" + filtro + "%' or"
				+ ALIAS + ".INPUT_FIELD_PAYMENT_DATE like '%" + filtro + "%' ";
	}

	public InputFieldPaymentsBean toBean() throws RdhiDAOException {
		try {
			InputFieldPaymentsBean obj = new InputFieldPaymentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
