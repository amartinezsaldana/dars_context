// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.CourtsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class CourtsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "COURTS";
	public static final String ALIAS = "courts";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int COURT_ID;
	private String COURT_CODE;
	private String COURT_DESC;
	private String COURT_SHOW;
	private String COURT_NUMBER;
	private int COURT_TYPE_ID;
	private int TOWN_ID;
	private int PROVINCE_ID;
	private String FUNCTIONAL_UNIT_CODE;

	public CourtsDAO() {
	}

	public CourtsDAO(int COURT_ID, String COURT_DESC, int COURT_TYPE_ID,
			int TOWN_ID, int PROVINCE_ID) {
		this.COURT_ID = COURT_ID;
		this.COURT_DESC = COURT_DESC;
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.TOWN_ID = TOWN_ID;
		this.PROVINCE_ID = PROVINCE_ID;
	}

	public CourtsDAO(int COURT_ID, String COURT_CODE, String COURT_DESC,
			String COURT_SHOW, String COURT_NUMBER, int COURT_TYPE_ID,
			int TOWN_ID, int PROVINCE_ID, String FUNCTIONAL_UNIT_CODE) {
		this.COURT_ID = COURT_ID;
		this.COURT_CODE = COURT_CODE;
		this.COURT_DESC = COURT_DESC;
		this.COURT_SHOW = COURT_SHOW;
		this.COURT_NUMBER = COURT_NUMBER;
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.TOWN_ID = TOWN_ID;
		this.PROVINCE_ID = PROVINCE_ID;
		this.FUNCTIONAL_UNIT_CODE = FUNCTIONAL_UNIT_CODE;
	}

	public int getCOURT_ID() {
		return COURT_ID;
	}

	public void setCOURT_ID(int COURT_ID) {
		this.COURT_ID = COURT_ID;
	}

	public String getCOURT_CODE() {
		return Utiles.esNulo(COURT_CODE);
	}

	public void setCOURT_CODE(String COURT_CODE) {
		this.COURT_CODE = COURT_CODE;
	}

	public String getCOURT_DESC() {
		return Utiles.esNulo(COURT_DESC);
	}

	public void setCOURT_DESC(String COURT_DESC) {
		this.COURT_DESC = COURT_DESC;
	}

	public String getCOURT_SHOW() {
		return Utiles.esNulo(COURT_SHOW);
	}

	public void setCOURT_SHOW(String COURT_SHOW) {
		this.COURT_SHOW = COURT_SHOW;
	}

	public String getCOURT_NUMBER() {
		return Utiles.esNulo(COURT_NUMBER);
	}

	public void setCOURT_NUMBER(String COURT_NUMBER) {
		this.COURT_NUMBER = COURT_NUMBER;
	}

	public int getCOURT_TYPE_ID() {
		return COURT_TYPE_ID;
	}

	public void setCOURT_TYPE_ID(int COURT_TYPE_ID) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
	}

	public int getTOWN_ID() {
		return TOWN_ID;
	}

	public void setTOWN_ID(int TOWN_ID) {
		this.TOWN_ID = TOWN_ID;
	}

	public int getPROVINCE_ID() {
		return PROVINCE_ID;
	}

	public void setPROVINCE_ID(int PROVINCE_ID) {
		this.PROVINCE_ID = PROVINCE_ID;
	}

	public String getFUNCTIONAL_UNIT_CODE() {
		return Utiles.esNulo(FUNCTIONAL_UNIT_CODE);
	}

	public void setFUNCTIONAL_UNIT_CODE(String FUNCTIONAL_UNIT_CODE) {
		this.FUNCTIONAL_UNIT_CODE = FUNCTIONAL_UNIT_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COURT_ID = r.getInt("COURT_ID");
			COURT_CODE = r.getString("COURT_CODE");
			COURT_DESC = r.getString("COURT_DESC");
			COURT_SHOW = r.getString("COURT_SHOW");
			COURT_NUMBER = r.getString("COURT_NUMBER");
			COURT_TYPE_ID = r.getInt("COURT_TYPE_ID");
			TOWN_ID = r.getInt("TOWN_ID");
			PROVINCE_ID = r.getInt("PROVINCE_ID");
			FUNCTIONAL_UNIT_CODE = r.getString("FUNCTIONAL_UNIT_CODE");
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
				+ " ( COURT_ID, COURT_CODE, COURT_DESC, COURT_SHOW, COURT_NUMBER, COURT_TYPE_ID, TOWN_ID, PROVINCE_ID, FUNCTIONAL_UNIT_CODE ) Values ( '"
				+ this.getCOURT_ID() + "', '"
				+ escapeString(this.getCOURT_CODE()) + "', '"
				+ escapeString(this.getCOURT_DESC()) + "', '"
				+ escapeString(this.getCOURT_SHOW()) + "', '"
				+ escapeString(this.getCOURT_NUMBER()) + "', '"
				+ this.getCOURT_TYPE_ID() + "', '" + this.getTOWN_ID() + "', '"
				+ this.getPROVINCE_ID() + "', '"
				+ escapeString(this.getFUNCTIONAL_UNIT_CODE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COURT_ID='" + this.getCOURT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".COURT_ID='" + this.getCOURT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".COURT_ID='" + this.getCOURT_ID() + "'," +

		ALIAS + ".COURT_CODE='" + escapeString(this.getCOURT_CODE()) + "', " +

		ALIAS + ".COURT_DESC='" + escapeString(this.getCOURT_DESC()) + "', " +

		ALIAS + ".COURT_SHOW='" + escapeString(this.getCOURT_SHOW()) + "', " +

		ALIAS + ".COURT_NUMBER='" + escapeString(this.getCOURT_NUMBER())
				+ "', " +

				ALIAS + ".COURT_TYPE_ID='" + this.getCOURT_TYPE_ID() + "'," +

				ALIAS + ".TOWN_ID='" + this.getTOWN_ID() + "'," +

				ALIAS + ".PROVINCE_ID='" + this.getPROVINCE_ID() + "'," +

				ALIAS + ".FUNCTIONAL_UNIT_CODE='"
				+ escapeString(this.getFUNCTIONAL_UNIT_CODE()) + "' " +

				" where " + ALIAS + ".COURT_ID='" + this.getCOURT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".COURT_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COURT_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".FUNCTIONAL_UNIT_CODE like '%" + filtro + "%' ";
	}

	public CourtsBean toBean() throws RdhiDAOException {
		try {
			CourtsBean obj = new CourtsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
