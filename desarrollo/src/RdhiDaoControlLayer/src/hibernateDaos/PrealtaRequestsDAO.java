// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.PrealtaRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class PrealtaRequestsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "PREALTA_REQUESTS";
	public static final String ALIAS = "prealta_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int PREALTA_REQUEST_ID;
	private int INPUT_FIELD_ID;
	private int INPUT_FIELD_TYPE_ID;
	private int CSP_ID;
	private int IS_HIA;
	private String START_DATE;
	private String END_DATE;
	private int PREALTA_ID;
	private int CR_ID;
	private int PREALTA_REQUEST_STATE_ID;
	private String COMMENTS_TO_CSP;
	private String COMMENTS_TO_ADMIN;
	private int ADDITIONAL_ATTACHMENT_ID;
	private String NIV;

	public PrealtaRequestsDAO() {
	}

	public PrealtaRequestsDAO(int PREALTA_REQUEST_ID, int INPUT_FIELD_ID,
			int INPUT_FIELD_TYPE_ID, int CSP_ID, int IS_HIA, int PREALTA_ID,
			int CR_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.CSP_ID = CSP_ID;
		this.IS_HIA = IS_HIA;
		this.PREALTA_ID = PREALTA_ID;
		this.CR_ID = CR_ID;
	}

	public PrealtaRequestsDAO(int PREALTA_REQUEST_ID, int INPUT_FIELD_ID,
			int INPUT_FIELD_TYPE_ID, int CSP_ID, int IS_HIA, String START_DATE,
			String END_DATE, int PREALTA_ID, int CR_ID,
			int PREALTA_REQUEST_STATE_ID, String COMMENTS_TO_CSP,
			String COMMENTS_TO_ADMIN, int ADDITIONAL_ATTACHMENT_ID, String NIV) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.CSP_ID = CSP_ID;
		this.IS_HIA = IS_HIA;
		this.START_DATE = START_DATE;
		this.END_DATE = END_DATE;
		this.PREALTA_ID = PREALTA_ID;
		this.CR_ID = CR_ID;
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
		this.COMMENTS_TO_CSP = COMMENTS_TO_CSP;
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.NIV = NIV;
	}

	public int getPREALTA_REQUEST_ID() {
		return PREALTA_REQUEST_ID;
	}

	public void setPREALTA_REQUEST_ID(int PREALTA_REQUEST_ID) {
		this.PREALTA_REQUEST_ID = PREALTA_REQUEST_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getIS_HIA() {
		return IS_HIA;
	}

	public void setIS_HIA(int IS_HIA) {
		this.IS_HIA = IS_HIA;
	}

	public String getSTART_DATE() {
		return Utiles.esNulo(START_DATE);
	}

	public void setSTART_DATE(String START_DATE) {
		this.START_DATE = START_DATE;
	}

	public String getEND_DATE() {
		return Utiles.esNulo(END_DATE);
	}

	public void setEND_DATE(String END_DATE) {
		this.END_DATE = END_DATE;
	}

	public int getPREALTA_ID() {
		return PREALTA_ID;
	}

	public void setPREALTA_ID(int PREALTA_ID) {
		this.PREALTA_ID = PREALTA_ID;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getPREALTA_REQUEST_STATE_ID() {
		return PREALTA_REQUEST_STATE_ID;
	}

	public void setPREALTA_REQUEST_STATE_ID(int PREALTA_REQUEST_STATE_ID) {
		this.PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATE_ID;
	}

	public String getCOMMENTS_TO_CSP() {
		return Utiles.esNulo(COMMENTS_TO_CSP);
	}

	public void setCOMMENTS_TO_CSP(String COMMENTS_TO_CSP) {
		this.COMMENTS_TO_CSP = COMMENTS_TO_CSP;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return Utiles.esNulo(COMMENTS_TO_ADMIN);
	}

	public void setCOMMENTS_TO_ADMIN(String COMMENTS_TO_ADMIN) {
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
	}

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getNIV() {
		return NIV;
	}

	public void setNIV(String nIV) {
		NIV = nIV;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PREALTA_REQUEST_ID = r.getInt("PREALTA_REQUEST_ID");
			INPUT_FIELD_ID = r.getInt("INPUT_FIELD_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			CSP_ID = r.getInt("CSP_ID");
			IS_HIA = r.getInt("IS_HIA");
			START_DATE = r.getString("START_DATE");
			END_DATE = r.getString("END_DATE");
			PREALTA_ID = r.getInt("PREALTA_ID");
			CR_ID = r.getInt("CR_ID");
			PREALTA_REQUEST_STATE_ID = r.getInt("PREALTA_REQUEST_STATE_ID");
			COMMENTS_TO_CSP = r.getString("COMMENTS_TO_CSP");
			COMMENTS_TO_ADMIN = r.getString("COMMENTS_TO_ADMIN");
			ADDITIONAL_ATTACHMENT_ID = r.getInt("ADDITIONAL_ATTACHMENT_ID");
			NIV = r.getString("NIV");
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
				+ " ( PREALTA_REQUEST_ID, INPUT_FIELD_ID, INPUT_FIELD_TYPE_ID, CSP_ID, IS_HIA, START_DATE, END_DATE, PREALTA_ID, CR_ID, PREALTA_REQUEST_STATE_ID, COMMENTS_TO_CSP, COMMENTS_TO_ADMIN, ADDITIONAL_ATTACHMENT_ID, NIV ) Values ( '"
				+ this.getPREALTA_REQUEST_ID() + "', '"
				+ this.getINPUT_FIELD_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '" + this.getCSP_ID()
				+ "', '" + this.getIS_HIA() + "', '"
				+ escapeString(this.getSTART_DATE()) + "', '"
				+ escapeString(this.getEND_DATE()) + "', '"
				+ this.getPREALTA_ID() + "', '" + this.getCR_ID() + "', '"
				+ this.getPREALTA_REQUEST_STATE_ID() + "', '"
				+ escapeString(this.getCOMMENTS_TO_CSP()) + "', '"
				+ escapeString(this.getCOMMENTS_TO_ADMIN()) + "', '"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "', '"
				+ escapeString(this.getNIV()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PREALTA_REQUEST_ID='" + this.getPREALTA_REQUEST_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PREALTA_REQUEST_ID='"
				+ this.getPREALTA_REQUEST_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".PREALTA_REQUEST_ID='" + this.getPREALTA_REQUEST_ID() + "'," +

		ALIAS + ".INPUT_FIELD_ID='" + this.getINPUT_FIELD_ID() + "'," +

		ALIAS + ".INPUT_FIELD_TYPE_ID='" + this.getINPUT_FIELD_TYPE_ID() + "',"
				+

				ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'," +

				ALIAS + ".IS_HIA='" + this.getIS_HIA() + "'," +

				ALIAS + ".START_DATE='" + escapeString(this.getSTART_DATE())
				+ "', " +

				ALIAS + ".END_DATE='" + escapeString(this.getEND_DATE())
				+ "', " +

				ALIAS + ".PREALTA_ID='" + this.getPREALTA_ID() + "'," +

				ALIAS + ".CR_ID='" + this.getCR_ID() + "'," +

				ALIAS + ".PREALTA_REQUEST_STATE_ID='"
				+ this.getPREALTA_REQUEST_STATE_ID() + "'," +

				ALIAS + ".COMMENTS_TO_CSP='"
				+ escapeString(this.getCOMMENTS_TO_CSP()) + "', " +

				ALIAS + ".COMMENTS_TO_ADMIN='"
				+ escapeString(this.getCOMMENTS_TO_ADMIN()) + "', " +

				ALIAS + ".ADDITIONAL_ATTACHMENT_ID='"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "', " +

				ALIAS + ".NIV='"
				+ escapeString(this.getNIV()) + "'"  +
				
				" where " + ALIAS + ".PREALTA_REQUEST_ID='"
				+ this.getPREALTA_REQUEST_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".PREALTA_REQUEST_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CSP_ID like '%" + filtro + "%' or"
				+ ALIAS + ".IS_HIA like '%" + filtro + "%' or" + ALIAS
				+ ".START_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".END_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".PREALTA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CR_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PREALTA_REQUEST_STATE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COMMENTS_TO_CSP like '%" + filtro + "%' or" + ALIAS
				+ ".COMMENTS_TO_ADMIN like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".NIV like '%" + filtro + "%' ";
	}

	public PrealtaRequestsBean toBean() throws RdhiDAOException {
		try {
			PrealtaRequestsBean obj = new PrealtaRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
