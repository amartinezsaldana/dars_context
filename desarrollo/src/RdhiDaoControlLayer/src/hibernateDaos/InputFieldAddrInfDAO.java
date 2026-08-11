// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldAddrInfBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldAddrInfDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_ADDR_INF";
	public static final String ALIAS = "input_field_addr_inf";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_ADD_INF_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String FLAT_NUMBER;
	private String BUILDING_NAME;
	private String BUILDING_NUMBER;
	private String STREET_NAME;
	private String PO_BOX;
	private String POSTAL_CODE;
	private String PROVINCE_CODE;
	private String TOWN_CODE;
	private String COUNTRY_CODE;

	public InputFieldAddrInfDAO() {
	}

	public InputFieldAddrInfDAO(int INPUT_FIELD_ADD_INF_ID,
			int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldAddrInfDAO(int INPUT_FIELD_ADD_INF_ID,
			int INPUT_FIELD_TYPE_ID, String FLAT_NUMBER, String BUILDING_NAME,
			String BUILDING_NUMBER, String STREET_NAME, String PO_BOX,
			String POSTAL_CODE, String PROVINCE_CODE, String TOWN_CODE,
			String COUNTRY_CODE) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.FLAT_NUMBER = FLAT_NUMBER;
		this.BUILDING_NAME = BUILDING_NAME;
		this.BUILDING_NUMBER = BUILDING_NUMBER;
		this.STREET_NAME = STREET_NAME;
		this.PO_BOX = PO_BOX;
		this.POSTAL_CODE = POSTAL_CODE;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public int getINPUT_FIELD_ADD_INF_ID() {
		return INPUT_FIELD_ADD_INF_ID;
	}

	public void setINPUT_FIELD_ADD_INF_ID(int INPUT_FIELD_ADD_INF_ID) {
		this.INPUT_FIELD_ADD_INF_ID = INPUT_FIELD_ADD_INF_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getFLAT_NUMBER() {
		return Utiles.esNulo(FLAT_NUMBER);
	}

	public void setFLAT_NUMBER(String FLAT_NUMBER) {
		this.FLAT_NUMBER = FLAT_NUMBER;
	}

	public String getBUILDING_NAME() {
		return Utiles.esNulo(BUILDING_NAME);
	}

	public void setBUILDING_NAME(String BUILDING_NAME) {
		this.BUILDING_NAME = BUILDING_NAME;
	}

	public String getBUILDING_NUMBER() {
		return Utiles.esNulo(BUILDING_NUMBER);
	}

	public void setBUILDING_NUMBER(String BUILDING_NUMBER) {
		this.BUILDING_NUMBER = BUILDING_NUMBER;
	}

	public String getSTREET_NAME() {
		return Utiles.esNulo(STREET_NAME);
	}

	public void setSTREET_NAME(String STREET_NAME) {
		this.STREET_NAME = STREET_NAME;
	}

	public String getPO_BOX() {
		return Utiles.esNulo(PO_BOX);
	}

	public void setPO_BOX(String PO_BOX) {
		this.PO_BOX = PO_BOX;
	}

	public String getPOSTAL_CODE() {
		return Utiles.esNulo(POSTAL_CODE);
	}

	public void setPOSTAL_CODE(String POSTAL_CODE) {
		this.POSTAL_CODE = POSTAL_CODE;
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

	public String getCOUNTRY_CODE() {
		return Utiles.esNulo(COUNTRY_CODE);
	}

	public void setCOUNTRY_CODE(String COUNTRY_CODE) {
		this.COUNTRY_CODE = COUNTRY_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_ADD_INF_ID = r.getInt("INPUT_FIELD_ADD_INF_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			FLAT_NUMBER = r.getString("FLAT_NUMBER");
			BUILDING_NAME = r.getString("BUILDING_NAME");
			BUILDING_NUMBER = r.getString("BUILDING_NUMBER");
			STREET_NAME = r.getString("STREET_NAME");
			PO_BOX = r.getString("PO_BOX");
			POSTAL_CODE = r.getString("POSTAL_CODE");
			PROVINCE_CODE = r.getString("PROVINCE_CODE");
			TOWN_CODE = r.getString("TOWN_CODE");
			COUNTRY_CODE = r.getString("COUNTRY_CODE");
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
				+ " ( INPUT_FIELD_ADD_INF_ID, INPUT_FIELD_TYPE_ID, FLAT_NUMBER, BUILDING_NAME, BUILDING_NUMBER, STREET_NAME, PO_BOX, POSTAL_CODE, PROVINCE_CODE, TOWN_CODE, COUNTRY_CODE ) Values ( '"
				+ this.getINPUT_FIELD_ADD_INF_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getFLAT_NUMBER()) + "', '"
				+ escapeString(this.getBUILDING_NAME()) + "', '"
				+ escapeString(this.getBUILDING_NUMBER()) + "', '"
				+ escapeString(this.getSTREET_NAME()) + "', '"
				+ escapeString(this.getPO_BOX()) + "', '"
				+ escapeString(this.getPOSTAL_CODE()) + "', '"
				+ escapeString(this.getPROVINCE_CODE()) + "', '"
				+ escapeString(this.getTOWN_CODE()) + "', '"
				+ escapeString(this.getCOUNTRY_CODE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_ADD_INF_ID='"
				+ this.getINPUT_FIELD_ADD_INF_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_ADD_INF_ID='"
				+ this.getINPUT_FIELD_ADD_INF_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_ADD_INF_ID='" + this.getINPUT_FIELD_ADD_INF_ID()
				+ "'," +

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".FLAT_NUMBER='" + escapeString(this.getFLAT_NUMBER())
				+ "', " +

				ALIAS + ".BUILDING_NAME='"
				+ escapeString(this.getBUILDING_NAME()) + "', " +

				ALIAS + ".BUILDING_NUMBER='"
				+ escapeString(this.getBUILDING_NUMBER()) + "', " +

				ALIAS + ".STREET_NAME='" + escapeString(this.getSTREET_NAME())
				+ "', " +

				ALIAS + ".PO_BOX='" + escapeString(this.getPO_BOX()) + "', " +

				ALIAS + ".POSTAL_CODE='" + escapeString(this.getPOSTAL_CODE())
				+ "', " +

				ALIAS + ".PROVINCE_CODE='"
				+ escapeString(this.getPROVINCE_CODE()) + "', " +

				ALIAS + ".TOWN_CODE='" + escapeString(this.getTOWN_CODE())
				+ "', " +

				ALIAS + ".COUNTRY_CODE='"
				+ escapeString(this.getCOUNTRY_CODE()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_ADD_INF_ID='"
				+ this.getINPUT_FIELD_ADD_INF_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_ADD_INF_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".FLAT_NUMBER like '%" + filtro + "%' or"
				+ ALIAS + ".BUILDING_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".BUILDING_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".STREET_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".PO_BOX like '%" + filtro + "%' or" + ALIAS
				+ ".POSTAL_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCE_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".COUNTRY_CODE like '%" + filtro + "%' ";
	}

	public InputFieldAddrInfBean toBean() throws RdhiDAOException {
		try {
			InputFieldAddrInfBean obj = new InputFieldAddrInfBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
