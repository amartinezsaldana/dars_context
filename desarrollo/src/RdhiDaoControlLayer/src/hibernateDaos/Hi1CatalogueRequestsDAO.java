// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1CatalogueRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1CatalogueRequestsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_CATALOGUE_REQUESTS";
	public static final String ALIAS = "hi1_catalogue_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_CATALOGUE_REQUEST_ID;
	private String CR_VALUE;
	private String CR_SHOW;
	private int HI1_FILE_TYPE_ID;
	private int INPUT_FIELD_TYPE_ID;
	private int INTERCEPTION_CRITERIA_ID;

	public Hi1CatalogueRequestsDAO() {
	}

	public Hi1CatalogueRequestsDAO(int HI1_CATALOGUE_REQUEST_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
	}

	public Hi1CatalogueRequestsDAO(int HI1_CATALOGUE_REQUEST_ID,
			String CR_VALUE, String CR_SHOW, int HI1_FILE_TYPE_ID,
			int INPUT_FIELD_TYPE_ID, int INTERCEPTION_CRITERIA_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
		this.CR_VALUE = CR_VALUE;
		this.CR_SHOW = CR_SHOW;
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public int getHI1_CATALOGUE_REQUEST_ID() {
		return HI1_CATALOGUE_REQUEST_ID;
	}

	public void setHI1_CATALOGUE_REQUEST_ID(int HI1_CATALOGUE_REQUEST_ID) {
		this.HI1_CATALOGUE_REQUEST_ID = HI1_CATALOGUE_REQUEST_ID;
	}

	public String getCR_VALUE() {
		return Utiles.esNulo(CR_VALUE);
	}

	public void setCR_VALUE(String CR_VALUE) {
		this.CR_VALUE = CR_VALUE;
	}

	public String getCR_SHOW() {
		return Utiles.esNulo(CR_SHOW);
	}

	public void setCR_SHOW(String CR_SHOW) {
		this.CR_SHOW = CR_SHOW;
	}

	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}

	public void setHI1_FILE_TYPE_ID(int HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int INTERCEPTION_CRITERIA_ID) {
		this.INTERCEPTION_CRITERIA_ID = INTERCEPTION_CRITERIA_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_CATALOGUE_REQUEST_ID = r.getInt("HI1_CATALOGUE_REQUEST_ID");
			CR_VALUE = r.getString("CR_VALUE");
			CR_SHOW = r.getString("CR_SHOW");
			HI1_FILE_TYPE_ID = r.getInt("HI1_FILE_TYPE_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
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
				+ " ( HI1_CATALOGUE_REQUEST_ID, CR_VALUE, CR_SHOW, HI1_FILE_TYPE_ID, INPUT_FIELD_TYPE_ID, INTERCEPTION_CRITERIA_ID ) Values ( '"
				+ this.getHI1_CATALOGUE_REQUEST_ID() + "', '"
				+ escapeString(this.getCR_VALUE()) + "', '"
				+ escapeString(this.getCR_SHOW()) + "', '"
				+ this.getHI1_FILE_TYPE_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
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
				+ ".HI1_CATALOGUE_REQUEST_ID='"
				+ this.getHI1_CATALOGUE_REQUEST_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_CATALOGUE_REQUEST_ID='"
				+ this.getHI1_CATALOGUE_REQUEST_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_CATALOGUE_REQUEST_ID='"
				+ this.getHI1_CATALOGUE_REQUEST_ID() + "'," +

				ALIAS + ".CR_VALUE='" + escapeString(this.getCR_VALUE())
				+ "', " +

				ALIAS + ".CR_SHOW='" + escapeString(this.getCR_SHOW()) + "', " +

				ALIAS + ".HI1_FILE_TYPE_ID='" + this.getHI1_FILE_TYPE_ID()
				+ "'," +

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".INTERCEPTION_CRITERIA_ID='"
				+ this.getINTERCEPTION_CRITERIA_ID() + "'" +

				" where " + ALIAS + ".HI1_CATALOGUE_REQUEST_ID='"
				+ this.getHI1_CATALOGUE_REQUEST_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_CATALOGUE_REQUEST_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CR_VALUE like '%" + filtro + "%' or"
				+ ALIAS + ".CR_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".HI1_FILE_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".INPUT_FIELD_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".INTERCEPTION_CRITERIA_ID like '%" + filtro + "%' ";
	}

	public Hi1CatalogueRequestsBean toBean() throws RdhiDAOException {
		try {
			Hi1CatalogueRequestsBean obj = new Hi1CatalogueRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
