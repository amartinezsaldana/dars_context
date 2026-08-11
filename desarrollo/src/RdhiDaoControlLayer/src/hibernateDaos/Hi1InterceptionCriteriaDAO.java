// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1InterceptionCriteriaBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1InterceptionCriteriaDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_INTERCEPTION_CRITERIA";
	public static final String ALIAS = "hi1_interception_criteria";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INTERCEPTION_CRITERIA_ID;
	private String INTERCEPTION_CRITERIA_DESC;
	private String INPUT_FIELD_TYPE_VALUE;
	private String INPUT_FIELD_TYPE_DESC;
	private int HI1_REQUEST_TYPE_ID;

	public Hi1InterceptionCriteriaDAO() {
	}

	public Hi1InterceptionCriteriaDAO(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public Hi1InterceptionCriteriaDAO(int INTERCEPTION_CRITERIA_ID,
			String INTERCEPTION_CRITERIA_DESC, String INPUT_FIELD_TYPE_VALUE,
			String INPUT_FIELD_TYPE_DESC, int HI1_REQUEST_TYPE_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
		this.INTERCEPTION_CRITERIA_DESC = INTERCEPTION_CRITERIA_DESC;
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public String getINTERCEPTION_CRITERIA_DESC() {
		return Utiles.esNulo(INTERCEPTION_CRITERIA_DESC);
	}

	public void setINTERCEPTION_CRITERIA_DESC(String INTERCEPTION_CRITERIA_DESC) {
		this.INTERCEPTION_CRITERIA_DESC = INTERCEPTION_CRITERIA_DESC;
	}

	public String getINPUT_FIELD_TYPE_VALUE() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_VALUE);
	}

	public void setINPUT_FIELD_TYPE_VALUE(String INPUT_FIELD_TYPE_VALUE) {
		this.INPUT_FIELD_TYPE_VALUE = INPUT_FIELD_TYPE_VALUE;
	}

	public String getINPUT_FIELD_TYPE_DESC() {
		return Utiles.esNulo(INPUT_FIELD_TYPE_DESC);
	}

	public void setINPUT_FIELD_TYPE_DESC(String INPUT_FIELD_TYPE_DESC) {
		this.INPUT_FIELD_TYPE_DESC = INPUT_FIELD_TYPE_DESC;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}

	public void setHI1_REQUEST_TYPE_ID(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INTERCEPTION_CRITERIA_ID = r.getInt("INTERCEPTION_CRITERIA_ID");
			INTERCEPTION_CRITERIA_DESC = r
					.getString("INTERCEPTION_CRITERIA_DESC");
			INPUT_FIELD_TYPE_VALUE = r.getString("INPUT_FIELD_TYPE_VALUE");
			INPUT_FIELD_TYPE_DESC = r.getString("INPUT_FIELD_TYPE_DESC");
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
				+ " ( INTERCEPTION_CRITERIA_ID, INTERCEPTION_CRITERIA_DESC, INPUT_FIELD_TYPE_VALUE, INPUT_FIELD_TYPE_DESC, HI1_REQUEST_TYPE_ID ) Values ( '"
				+ this.getINTERCEPTION_CRITERIA_ID() + "', '"
				+ escapeString(this.getINTERCEPTION_CRITERIA_DESC()) + "', '"
				+ escapeString(this.getINPUT_FIELD_TYPE_VALUE()) + "', '"
				+ escapeString(this.getINPUT_FIELD_TYPE_DESC()) + "', '"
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
				+ ".INTERCEPTION_CRITERIA_ID='"
				+ this.getINTERCEPTION_CRITERIA_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INTERCEPTION_CRITERIA_ID='"
				+ this.getINTERCEPTION_CRITERIA_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INTERCEPTION_CRITERIA_ID='"
				+ this.getINTERCEPTION_CRITERIA_ID() + "'," +

				ALIAS + ".INTERCEPTION_CRITERIA_DESC='"
				+ escapeString(this.getINTERCEPTION_CRITERIA_DESC()) + "', " +

				ALIAS + ".INPUT_FIELD_TYPE_VALUE='"
				+ escapeString(this.getINPUT_FIELD_TYPE_VALUE()) + "', " +

				ALIAS + ".INPUT_FIELD_TYPE_DESC='"
				+ escapeString(this.getINPUT_FIELD_TYPE_DESC()) + "', " +

				ALIAS + ".HI1_REQUEST_TYPE_ID='"
				+ this.getHI1_REQUEST_TYPE_ID() + "'" +

				" where " + ALIAS + ".INTERCEPTION_CRITERIA_ID='"
				+ this.getINTERCEPTION_CRITERIA_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INTERCEPTION_CRITERIA_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INTERCEPTION_CRITERIA_DESC like '%"
				+ filtro + "%' or" + ALIAS + ".INPUT_FIELD_TYPE_VALUE like '%"
				+ filtro + "%' or" + ALIAS + ".INPUT_FIELD_TYPE_DESC like '%"
				+ filtro + "%' or" + ALIAS + ".HI1_REQUEST_TYPE_ID like '%"
				+ filtro + "%' ";
	}

	public Hi1InterceptionCriteriaBean toBean() throws RdhiDAOException {
		try {
			Hi1InterceptionCriteriaBean obj = new Hi1InterceptionCriteriaBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
