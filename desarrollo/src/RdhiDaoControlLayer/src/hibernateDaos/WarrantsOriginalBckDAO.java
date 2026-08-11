// Generated 17-jul-2018 11:12:50 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.WarrantsOriginalBckBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class WarrantsOriginalBckDAO extends AbstractRdhiDAO {

	public static final String TABLA = "WARRANTS_ORIGINAL_BCK";
	public static final String ALIAS = "warrants_original_bck";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int WARRANT_PK_ID;
	private int WARRANT_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int NUM_CONTAINED_REQUESTS;
	private String NUM_REF_INTERNA;
	private int DILIG_PREV_ID;
	private int COURT_ID;
	private String EDITING_USER_NAME;
	private int CSP_ID;
	private int WARRANT_ATTACHMENT_ID;
	private String ORIGINAL_WARRANT_DATE;
	private int WARRANT_STATE_ID;
	private int WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_DOCUMENT_DATE;
	private int IS_DELETED;
	private int LEA_ID;
	private int WARRANT_ROOT_ID;

	public WarrantsOriginalBckDAO() {
	}

	public WarrantsOriginalBckDAO(int WARRANT_PK_ID, int WARRANT_ID,
			int NUM_CONTAINED_REQUESTS, String NUM_REF_INTERNA,
			int DILIG_PREV_ID, int COURT_ID, int WARRANT_ROOT_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.COURT_ID = COURT_ID;
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public WarrantsOriginalBckDAO(int WARRANT_PK_ID, int WARRANT_ID,
			String WARRANT_ID_XML, String WARRANT_CREATION_DATE,
			int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER,
			int NUM_CONTAINED_REQUESTS, String NUM_REF_INTERNA,
			int DILIG_PREV_ID, int COURT_ID, String EDITING_USER_NAME,
			int CSP_ID, int WARRANT_ATTACHMENT_ID,
			String ORIGINAL_WARRANT_DATE, int WARRANT_STATE_ID,
			int WARRANT_REQUEST_TYPE_ID, String WARRANT_DOCUMENT_DATE,
			int IS_DELETED, int LEA_ID, int WARRANT_ROOT_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
		this.WARRANT_ID = WARRANT_ID;
		this.WARRANT_ID_XML = WARRANT_ID_XML;
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.COURT_ID = COURT_ID;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.CSP_ID = CSP_ID;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.ORIGINAL_WARRANT_DATE = ORIGINAL_WARRANT_DATE;
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
		this.WARRANT_DOCUMENT_DATE = WARRANT_DOCUMENT_DATE;
		this.IS_DELETED = IS_DELETED;
		this.LEA_ID = LEA_ID;
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}

	public void setWARRANT_PK_ID(int WARRANT_PK_ID) {
		this.WARRANT_PK_ID = WARRANT_PK_ID;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(int WARRANT_ID) {
		this.WARRANT_ID = WARRANT_ID;
	}

	public String getWARRANT_ID_XML() {
		return Utiles.esNulo(WARRANT_ID_XML);
	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return Utiles.esNulo(WARRANT_CREATION_DATE);
	}

	public void setWARRANT_CREATION_DATE(String WARRANT_CREATION_DATE) {
		this.WARRANT_CREATION_DATE = WARRANT_CREATION_DATE;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);
	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public int getNUM_CONTAINED_REQUESTS() {
		return NUM_CONTAINED_REQUESTS;
	}

	public void setNUM_CONTAINED_REQUESTS(int NUM_CONTAINED_REQUESTS) {
		this.NUM_CONTAINED_REQUESTS = NUM_CONTAINED_REQUESTS;
	}

	public String getNUM_REF_INTERNA() {
		return Utiles.esNulo(NUM_REF_INTERNA);
	}

	public void setNUM_REF_INTERNA(String NUM_REF_INTERNA) {
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public int getCOURT_ID() {
		return COURT_ID;
	}

	public void setCOURT_ID(int COURT_ID) {
		this.COURT_ID = COURT_ID;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);
	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return Utiles.esNulo(ORIGINAL_WARRANT_DATE);
	}

	public void setORIGINAL_WARRANT_DATE(String ORIGINAL_WARRANT_DATE) {
		this.ORIGINAL_WARRANT_DATE = ORIGINAL_WARRANT_DATE;
	}

	public int getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;
	}

	public void setWARRANT_STATE_ID(int WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public int getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;
	}

	public void setWARRANT_REQUEST_TYPE_ID(int WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return Utiles.esNulo(WARRANT_DOCUMENT_DATE);
	}

	public void setWARRANT_DOCUMENT_DATE(String WARRANT_DOCUMENT_DATE) {
		this.WARRANT_DOCUMENT_DATE = WARRANT_DOCUMENT_DATE;
	}

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public int getWARRANT_ROOT_ID() {
		return WARRANT_ROOT_ID;
	}

	public void setWARRANT_ROOT_ID(int WARRANT_ROOT_ID) {
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			WARRANT_PK_ID = r.getInt("WARRANT_PK_ID");
			WARRANT_ID = r.getInt("WARRANT_ID");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			WARRANT_CREATION_DATE = r.getString("WARRANT_CREATION_DATE");
			PROCEDURE_TYPE_ID = r.getInt("PROCEDURE_TYPE_ID");
			PROCEDURE_NUMBER = r.getString("PROCEDURE_NUMBER");
			NUM_CONTAINED_REQUESTS = r.getInt("NUM_CONTAINED_REQUESTS");
			NUM_REF_INTERNA = r.getString("NUM_REF_INTERNA");
			DILIG_PREV_ID = r.getInt("DILIG_PREV_ID");
			COURT_ID = r.getInt("COURT_ID");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			CSP_ID = r.getInt("CSP_ID");
			WARRANT_ATTACHMENT_ID = r.getInt("WARRANT_ATTACHMENT_ID");
			ORIGINAL_WARRANT_DATE = r.getString("ORIGINAL_WARRANT_DATE");
			WARRANT_STATE_ID = r.getInt("WARRANT_STATE_ID");
			WARRANT_REQUEST_TYPE_ID = r.getInt("WARRANT_REQUEST_TYPE_ID");
			WARRANT_DOCUMENT_DATE = r.getString("WARRANT_DOCUMENT_DATE");
			IS_DELETED = r.getInt("IS_DELETED");
			LEA_ID = r.getInt("LEA_ID");
			WARRANT_ROOT_ID = r.getInt("WARRANT_ROOT_ID");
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
				+ " ( WARRANT_PK_ID, WARRANT_ID, WARRANT_ID_XML, WARRANT_CREATION_DATE, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, NUM_CONTAINED_REQUESTS, NUM_REF_INTERNA, DILIG_PREV_ID, COURT_ID, EDITING_USER_NAME, CSP_ID, WARRANT_ATTACHMENT_ID, ORIGINAL_WARRANT_DATE, WARRANT_STATE_ID, WARRANT_REQUEST_TYPE_ID, WARRANT_DOCUMENT_DATE, IS_DELETED, LEA_ID, WARRANT_ROOT_ID ) Values ( '"
				+ this.getWARRANT_PK_ID() + "', '" + this.getWARRANT_ID()
				+ "', '" + escapeString(this.getWARRANT_ID_XML()) + "', '"
				+ escapeString(this.getWARRANT_CREATION_DATE()) + "', '"
				+ this.getPROCEDURE_TYPE_ID() + "', '"
				+ escapeString(this.getPROCEDURE_NUMBER()) + "', '"
				+ this.getNUM_CONTAINED_REQUESTS() + "', '"
				+ escapeString(this.getNUM_REF_INTERNA()) + "', '"
				+ this.getDILIG_PREV_ID() + "', '" + this.getCOURT_ID()
				+ "', '" + escapeString(this.getEDITING_USER_NAME()) + "', '"
				+ this.getCSP_ID() + "', '" + this.getWARRANT_ATTACHMENT_ID()
				+ "', '" + escapeString(this.getORIGINAL_WARRANT_DATE())
				+ "', '" + this.getWARRANT_STATE_ID() + "', '"
				+ this.getWARRANT_REQUEST_TYPE_ID() + "', '"
				+ escapeString(this.getWARRANT_DOCUMENT_DATE()) + "', '"
				+ this.getIS_DELETED() + "', '" + this.getLEA_ID() + "', '"
				+ this.getWARRANT_ROOT_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".WARRANT_PK_ID='" + this.getWARRANT_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".WARRANT_PK_ID='"
				+ this.getWARRANT_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".WARRANT_PK_ID='" + this.getWARRANT_PK_ID() + "'," +

		ALIAS + ".WARRANT_ID='" + this.getWARRANT_ID() + "'," +

		ALIAS + ".WARRANT_ID_XML='" + escapeString(this.getWARRANT_ID_XML())
				+ "', " +

				ALIAS + ".WARRANT_CREATION_DATE='"
				+ escapeString(this.getWARRANT_CREATION_DATE()) + "', " +

				ALIAS + ".PROCEDURE_TYPE_ID='" + this.getPROCEDURE_TYPE_ID()
				+ "'," +

				ALIAS + ".PROCEDURE_NUMBER='"
				+ escapeString(this.getPROCEDURE_NUMBER()) + "', " +

				ALIAS + ".NUM_CONTAINED_REQUESTS='"
				+ this.getNUM_CONTAINED_REQUESTS() + "'," +

				ALIAS + ".NUM_REF_INTERNA='"
				+ escapeString(this.getNUM_REF_INTERNA()) + "', " +

				ALIAS + ".DILIG_PREV_ID='" + this.getDILIG_PREV_ID() + "'," +

				ALIAS + ".COURT_ID='" + this.getCOURT_ID() + "'," +

				ALIAS + ".EDITING_USER_NAME='"
				+ escapeString(this.getEDITING_USER_NAME()) + "', " +

				ALIAS + ".CSP_ID='" + this.getCSP_ID() + "'," +

				ALIAS + ".WARRANT_ATTACHMENT_ID='"
				+ this.getWARRANT_ATTACHMENT_ID() + "'," +

				ALIAS + ".ORIGINAL_WARRANT_DATE='"
				+ escapeString(this.getORIGINAL_WARRANT_DATE()) + "', " +

				ALIAS + ".WARRANT_STATE_ID='" + this.getWARRANT_STATE_ID()
				+ "'," +

				ALIAS + ".WARRANT_REQUEST_TYPE_ID='"
				+ this.getWARRANT_REQUEST_TYPE_ID() + "'," +

				ALIAS + ".WARRANT_DOCUMENT_DATE='"
				+ escapeString(this.getWARRANT_DOCUMENT_DATE()) + "', " +

				ALIAS + ".IS_DELETED='" + this.getIS_DELETED() + "'," +

				ALIAS + ".LEA_ID='" + this.getLEA_ID() + "'," +

				ALIAS + ".WARRANT_ROOT_ID='" + this.getWARRANT_ROOT_ID() + "'" +

				" where " + ALIAS + ".WARRANT_PK_ID='"
				+ this.getWARRANT_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".WARRANT_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".WARRANT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_ID_XML like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_CREATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".NUM_CONTAINED_REQUESTS like '%" + filtro + "%' or" + ALIAS
				+ ".NUM_REF_INTERNA like '%" + filtro + "%' or" + ALIAS
				+ ".DILIG_PREV_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".EDITING_USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_ATTACHMENT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ORIGINAL_WARRANT_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_STATE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_REQUEST_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_DOCUMENT_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".IS_DELETED like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_ROOT_ID like '%" + filtro + "%' ";
	}

	public WarrantsOriginalBckBean toBean() throws RdhiDAOException {
		try {
			WarrantsOriginalBckBean obj = new WarrantsOriginalBckBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
