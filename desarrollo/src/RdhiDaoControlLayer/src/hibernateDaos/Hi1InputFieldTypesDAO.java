// Generated 05-dic-2016 16:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1InputFieldTypesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1InputFieldTypesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_INPUT_FIELD_TYPES";
	public static final String ALIAS = "hi1_input_field_types";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_TYPE_VALUE;
	private String INPUT_FIELD_TYPE_SHOW;
	private String INPUT_FIELD_TYPE_DESC;
	private int INTERCEPTION_CRITERIA;
	private int HI1_REQUEST_TYPE_ID;

	public Hi1InputFieldTypesDAO() {
	}

	public Hi1InputFieldTypesDAO(int INPUT_FIELD_TYPE_ID,
			String INPUT_FIELD_TYPE_VALUE) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
	}

	public Hi1InputFieldTypesDAO(int INPUT_FIELD_TYPE_ID,
			String INPUT_FIELD_TYPE_VALUE, String INPUT_FIELD_TYPE_SHOW,
			String INPUT_FIELD_TYPE_DESC, int INTERCEPTION_CRITERIA,
			int HI1_REQUEST_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
		this.INPUT_FIELD_TYPE_SHOW = INPUT_FIELD_TYPE_SHOW;
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
		this.INTERCEPTION_CRITERIA = INTERCEPTION_CRITERIA;
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_VALUE);
	}

	public void setINPUT_FIELD_TYPE_VALUE(String INPUT_FIELD_TYPE_VALUE) {
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
	}

	public String getINPUT_FIELD_TYPE_SHOW() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_SHOW);
	}

	public void setINPUT_FIELD_TYPE_SHOW(String INPUT_FIELD_TYPE_SHOW) {
		this.INPUT_FIELD_TYPE_SHOW = INPUT_FIELD_TYPE_SHOW;
	}

	public String getINPUT_FIELD_TYPE_DESC() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_DESC);
	}

	public void setINPUT_FIELD_TYPE_DESC(String INPUT_FIELD_TYPE_DESC) {
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
	}

	public int getINTERCEPTION_CRITERIA() {
		return INTERCEPTION_CRITERIA;
	}

	public void setINTERCEPTION_CRITERIA(int INTERCEPTION_CRITERIA) {
		this.INTERCEPTION_CRITERIA = INTERCEPTION_CRITERIA;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}

	public void setHI1_REQUEST_TYPE_ID(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			INPUT_FIELD_TYPE_VALUE = r.getString("INPUT_FIELD_TYPE_VALUE");
			INPUT_FIELD_TYPE_SHOW = r.getString("INPUT_FIELD_TYPE_SHOW");
			INPUT_FIELD_TYPE_DESC = r.getString("INPUT_FIELD_TYPE_DESC");
			INTERCEPTION_CRITERIA = r.getInt("INTERCEPTION_CRITERIA");
			HI1_REQUEST_TYPE_ID = r.getInt("HI1_REQUEST_TYPE_ID");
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
				+ " ( INPUT_FIELD_TYPE_ID, INPUT_FIELD_TYPE_VALUE, INPUT_FIELD_TYPE_SHOW, INPUT_FIELD_TYPE_DESC, INTERCEPTION_CRITERIA, HI1_REQUEST_TYPE_ID ) Values ( '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getINPUT_FIELD_TYPE_VALUE()) + "', '"
				+ escapeString(this.getINPUT_FIELD_TYPE_SHOW()) + "', '"
				+ escapeString(this.getINPUT_FIELD_TYPE_DESC()) + "', '"
				+ this.getINTERCEPTION_CRITERIA() + "', '"
				+ this.getHI1_REQUEST_TYPE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_TYPE_ID='" + this.getINPUT_FIELD_TYPE_ID()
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
				+ " where " + ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_TYPE_ID='" + this.getINPUT_FIELD_TYPE_ID() + "',"
				+

				ALIAS + ".INPUT_FIELD_TYPE_VALUE='"
				+ escapeString(this.getINPUT_FIELD_TYPE_VALUE()) + "', " +

				ALIAS + ".INPUT_FIELD_TYPE_SHOW='"
				+ escapeString(this.getINPUT_FIELD_TYPE_SHOW()) + "', " +

				ALIAS + ".INPUT_FIELD_TYPE_DESC='"
				+ escapeString(this.getINPUT_FIELD_TYPE_DESC()) + "', " +

				ALIAS + ".INTERCEPTION_CRITERIA='"
				+ this.getINTERCEPTION_CRITERIA() + "'," +

				ALIAS + ".HI1_REQUEST_TYPE_ID='"
				+ this.getHI1_REQUEST_TYPE_ID() + "'" +

				" where " + ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_VALUE like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_SHOW like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_DESC like '%" + filtro
				+ "%' or" + ALIAS + ".INTERCEPTION_CRITERIA like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_REQUEST_TYPE_ID like '%" + filtro
				+ "%' ";
	}

	public Hi1InputFieldTypesBean toBean() throws RdhiDAOException {
		try {
			Hi1InputFieldTypesBean obj = new Hi1InputFieldTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
