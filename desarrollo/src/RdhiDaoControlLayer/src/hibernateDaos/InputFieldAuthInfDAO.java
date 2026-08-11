// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldAuthInfBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldAuthInfDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_AUTH_INF";
	public static final String ALIAS = "input_field_auth_inf";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_AUTH_INF_ID;
	private String INPUT_FIELD_AUTH_INF_DOCUMENT;
	private String INPUT_FIELD_AUTH_INF_TYPE;

	public InputFieldAuthInfDAO() {
	}

	public InputFieldAuthInfDAO(int INPUT_FIELD_AUTH_INF_ID,
			String INPUT_FIELD_AUTH_INF_DOCUMENT,
			String INPUT_FIELD_AUTH_INF_TYPE) {
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public int getINPUT_FIELD_AUTH_INF_ID() {
		return INPUT_FIELD_AUTH_INF_ID;
	}

	public void setINPUT_FIELD_AUTH_INF_ID(int INPUT_FIELD_AUTH_INF_ID) {
		this.INPUT_FIELD_AUTH_INF_ID = INPUT_FIELD_AUTH_INF_ID;
	}

	public String getINPUT_FIELD_AUTH_INF_DOCUMENT() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_DOCUMENT);
	}

	public void setINPUT_FIELD_AUTH_INF_DOCUMENT(
			String INPUT_FIELD_AUTH_INF_DOCUMENT) {
		this.INPUT_FIELD_AUTH_INF_DOCUMENT = INPUT_FIELD_AUTH_INF_DOCUMENT;
	}

	public String getINPUT_FIELD_AUTH_INF_TYPE() {
		return Utiles.esNulo(INPUT_FIELD_AUTH_INF_TYPE);
	}

	public void setINPUT_FIELD_AUTH_INF_TYPE(String INPUT_FIELD_AUTH_INF_TYPE) {
		this.INPUT_FIELD_AUTH_INF_TYPE = INPUT_FIELD_AUTH_INF_TYPE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_AUTH_INF_ID = r.getInt("INPUT_FIELD_AUTH_INF_ID");
			INPUT_FIELD_AUTH_INF_DOCUMENT = r
					.getString("INPUT_FIELD_AUTH_INF_DOCUMENT");
			INPUT_FIELD_AUTH_INF_TYPE = r
					.getString("INPUT_FIELD_AUTH_INF_TYPE");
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
				+ " ( INPUT_FIELD_AUTH_INF_ID, INPUT_FIELD_AUTH_INF_DOCUMENT, INPUT_FIELD_AUTH_INF_TYPE ) Values ( '"
				+ this.getINPUT_FIELD_AUTH_INF_ID() + "', '"
				+ escapeString(this.getINPUT_FIELD_AUTH_INF_DOCUMENT())
				+ "', '" + escapeString(this.getINPUT_FIELD_AUTH_INF_TYPE())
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
				+ ".INPUT_FIELD_AUTH_INF_ID='"
				+ this.getINPUT_FIELD_AUTH_INF_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_AUTH_INF_ID='"
				+ this.getINPUT_FIELD_AUTH_INF_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_AUTH_INF_ID='"
				+ this.getINPUT_FIELD_AUTH_INF_ID() + "'," +

				ALIAS + ".INPUT_FIELD_AUTH_INF_DOCUMENT='"
				+ escapeString(this.getINPUT_FIELD_AUTH_INF_DOCUMENT()) + "', "
				+

				ALIAS + ".INPUT_FIELD_AUTH_INF_TYPE='"
				+ escapeString(this.getINPUT_FIELD_AUTH_INF_TYPE()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_AUTH_INF_ID='"
				+ this.getINPUT_FIELD_AUTH_INF_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_AUTH_INF_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_AUTH_INF_DOCUMENT like '%"
				+ filtro + "%' or" + ALIAS
				+ ".INPUT_FIELD_AUTH_INF_TYPE like '%" + filtro + "%' ";
	}

	public InputFieldAuthInfBean toBean() throws RdhiDAOException {
		try {
			InputFieldAuthInfBean obj = new InputFieldAuthInfBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
