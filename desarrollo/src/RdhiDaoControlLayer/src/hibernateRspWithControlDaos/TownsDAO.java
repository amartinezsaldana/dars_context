// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.TownsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class TownsDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TOWNS";
	public static final String ALIAS = "towns";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int TOWN_ID;
	private String TOWN_NAME;
	private int HAS_COURT;
	private String TOWN_SHOW;
	private String PROVINCE_CODE;
	private String TOWN_CODE;
	private String TOWN_CODE_XML;

	public TownsDAO() {
	}

	public TownsDAO(int TOWN_ID, String TOWN_NAME, int HAS_COURT,
			String TOWN_SHOW, String PROVINCE_CODE, String TOWN_CODE) {
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
	}

	public TownsDAO(int TOWN_ID, String TOWN_NAME, int HAS_COURT,
			String TOWN_SHOW, String PROVINCE_CODE, String TOWN_CODE,
			String TOWN_CODE_XML) {
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public int getTOWN_ID() {
		return TOWN_ID;
	}

	public void setTOWN_ID(int TOWN_ID) {
		this.TOWN_ID = TOWN_ID;
	}

	public String getTOWN_NAME() {
		return Utiles.esNulo(TOWN_NAME);
	}

	public void setTOWN_NAME(String TOWN_NAME) {
		this.TOWN_NAME = TOWN_NAME;
	}

	public int getHAS_COURT() {
		return HAS_COURT;
	}

	public void setHAS_COURT(int HAS_COURT) {
		this.HAS_COURT = HAS_COURT;
	}

	public String getTOWN_SHOW() {
		return Utiles.esNulo(TOWN_SHOW);
	}

	public void setTOWN_SHOW(String TOWN_SHOW) {
		this.TOWN_SHOW = TOWN_SHOW;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);
	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public String getTOWN_CODE() {
		return Utiles.esNulo(TOWN_CODE);
	}

	public void setTOWN_CODE(String TOWN_CODE) {
		this.TOWN_CODE = TOWN_CODE;
	}

	public String getTOWN_CODE_XML() {
		return Utiles.esNulo(TOWN_CODE_XML);
	}

	public void setTOWN_CODE_XML(String TOWN_CODE_XML) {
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			TOWN_ID = r.getInt("TOWN_ID");
			TOWN_NAME = r.getString("TOWN_NAME");
			HAS_COURT = r.getInt("HAS_COURT");
			TOWN_SHOW = r.getString("TOWN_SHOW");
			PROVINCE_CODE = r.getString("PROVINCE_CODE");
			TOWN_CODE = r.getString("TOWN_CODE");
			TOWN_CODE_XML = r.getString("TOWN_CODE_XML");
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
				+ " ( TOWN_ID, TOWN_NAME, HAS_COURT, TOWN_SHOW, PROVINCE_CODE, TOWN_CODE, TOWN_CODE_XML ) Values ( '"
				+ this.getTOWN_ID() + "', '"
				+ escapeString(this.getTOWN_NAME()) + "', '"
				+ this.getHAS_COURT() + "', '"
				+ escapeString(this.getTOWN_SHOW()) + "', '"
				+ escapeString(this.getPROVINCE_CODE()) + "', '"
				+ escapeString(this.getTOWN_CODE()) + "', '"
				+ escapeString(this.getTOWN_CODE_XML()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".TOWN_ID='" + this.getTOWN_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TOWN_ID='" + this.getTOWN_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".TOWN_ID='" + this.getTOWN_ID() + "'," +

		ALIAS + ".TOWN_NAME='" + escapeString(this.getTOWN_NAME()) + "', " +

		ALIAS + ".HAS_COURT='" + this.getHAS_COURT() + "'," +

		ALIAS + ".TOWN_SHOW='" + escapeString(this.getTOWN_SHOW()) + "', " +

		ALIAS + ".PROVINCE_CODE='" + escapeString(this.getPROVINCE_CODE())
				+ "', " +

				ALIAS + ".TOWN_CODE='" + escapeString(this.getTOWN_CODE())
				+ "', " +

				ALIAS + ".TOWN_CODE_XML='"
				+ escapeString(this.getTOWN_CODE_XML()) + "' " +

				" where " + ALIAS + ".TOWN_ID='" + this.getTOWN_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TOWN_ID like '%" + filtro + "%' or"
				+ ALIAS + ".TOWN_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".HAS_COURT like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCE_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_CODE_XML like '%" + filtro + "%' ";
	}

	public TownsBean toBean() throws RdhiDAOException {
		try {
			TownsBean obj = new TownsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
