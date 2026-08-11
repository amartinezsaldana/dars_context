// Generated 17-jul-2018 11:12:50 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.SentRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class SentRequestsDAO extends AbstractRdhiDAO {

	public static final String TABLA = "SENT_REQUESTS";
	public static final String ALIAS = "sent_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int SENT_REQUEST_PK_ID;
	private int SENT_REQUEST_ID;
	private int CR_ID;
	private int INPUT_FIELD_ID;
	private String START_DATE;
	private String END_DATE;
	private String USER_NAME;
	private String CREATION_DATE;
	private String MODIFICATION_DATE;
	private int RDHI_STATE;
	private int FLOW_STATE_ID;
	private int DATA_HEADER_ID;
	private int PRIORITY_ID;
	private int ADDITIONAL_ATTACHMENT_ID;
	private String BEFORE_REQUEST_ID;
	private String DELIVERY_POINT_HIA;
	private String DELIVERY_POINT_HIB;
	private String RD_HEADER_ID;
	private String COMMENTS;
	private String REQUEST_NUMBER;
	private String COD_GRUPO;
	private int DILIG_PREV_ID;
	private String REJECTION_CAUSE;
	private String EDITING_USER_NAME;
	private int WARRANT_ATTACHMENT_ID;
	private String COMMENTS_TO_ADMIN;
	private String FILEPATH;
	private String FILENAME;
	private int IS_DELETED;
	private int AD_H_NODE_ID;
	private int CO001_PROCESS_ID;
	private String NIV;

	public SentRequestsDAO() {
	}

	public SentRequestsDAO(int SENT_REQUEST_PK_ID, int SENT_REQUEST_ID,
			int CR_ID, int INPUT_FIELD_ID, String CREATION_DATE,
			int DATA_HEADER_ID, int PRIORITY_ID, String RD_HEADER_ID,
			String REQUEST_NUMBER, int WARRANT_ATTACHMENT_ID, int IS_DELETED,
			int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.CR_ID = CR_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.CREATION_DATE = CREATION_DATE;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.PRIORITY_ID = PRIORITY_ID;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.REQUEST_NUMBER = REQUEST_NUMBER;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.IS_DELETED = IS_DELETED;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
		this.NIV = NIV;
	}

	public SentRequestsDAO(int SENT_REQUEST_PK_ID, int SENT_REQUEST_ID,
			int CR_ID, int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String USER_NAME, String CREATION_DATE, String MODIFICATION_DATE,
			int RDHI_STATE, int FLOW_STATE_ID, int DATA_HEADER_ID,
			int PRIORITY_ID, int ADDITIONAL_ATTACHMENT_ID,
			String BEFORE_REQUEST_ID, String DELIVERY_POINT_HIA,
			String DELIVERY_POINT_HIB, String RD_HEADER_ID, String COMMENTS,
			String REQUEST_NUMBER, String COD_GRUPO, int DILIG_PREV_ID,
			String REJECTION_CAUSE, String EDITING_USER_NAME,
			int WARRANT_ATTACHMENT_ID, String COMMENTS_TO_ADMIN,
			String FILEPATH, String FILENAME, int IS_DELETED, int AD_H_NODE_ID,
			int CO001_PROCESS_ID, String NIV) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
		this.CR_ID = CR_ID;
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
		this.START_DATE = START_DATE;
		this.END_DATE = END_DATE;
		this.USER_NAME = USER_NAME;
		this.CREATION_DATE = CREATION_DATE;
		this.MODIFICATION_DATE = MODIFICATION_DATE;
		this.RDHI_STATE = RDHI_STATE;
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.DATA_HEADER_ID = DATA_HEADER_ID;
		this.PRIORITY_ID = PRIORITY_ID;
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.BEFORE_REQUEST_ID = BEFORE_REQUEST_ID;
		this.DELIVERY_POINT_HIA = DELIVERY_POINT_HIA;
		this.DELIVERY_POINT_HIB = DELIVERY_POINT_HIB;
		this.RD_HEADER_ID = RD_HEADER_ID;
		this.COMMENTS = COMMENTS;
		this.REQUEST_NUMBER = REQUEST_NUMBER;
		this.COD_GRUPO = COD_GRUPO;
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.EDITING_USER_NAME = EDITING_USER_NAME;
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
		this.FILEPATH = FILEPATH;
		this.FILENAME = FILENAME;
		this.IS_DELETED = IS_DELETED;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
		this.NIV = NIV;
	}

	public int getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;
	}

	public void setSENT_REQUEST_PK_ID(int SENT_REQUEST_PK_ID) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	}

	public int getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;
	}

	public void setSENT_REQUEST_ID(int SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int INPUT_FIELD_ID) {
		this.INPUT_FIELD_ID = INPUT_FIELD_ID;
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

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public String getMODIFICATION_DATE() {
		return Utiles.esNulo(MODIFICATION_DATE);
	}

	public void setMODIFICATION_DATE(String MODIFICATION_DATE) {
		this.MODIFICATION_DATE = MODIFICATION_DATE;
	}

	public int getRDHI_STATE() {
		return RDHI_STATE;
	}

	public void setRDHI_STATE(int RDHI_STATE) {
		this.RDHI_STATE = RDHI_STATE;
	}

	public int getFLOW_STATE_ID() {
		return FLOW_STATE_ID;
	}

	public void setFLOW_STATE_ID(int FLOW_STATE_ID) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
	}

	public int getDATA_HEADER_ID() {
		return DATA_HEADER_ID;
	}

	public void setDATA_HEADER_ID(int DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public int getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(int PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(int ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getBEFORE_REQUEST_ID() {
		return Utiles.esNulo(BEFORE_REQUEST_ID);
	}

	public void setBEFORE_REQUEST_ID(String BEFORE_REQUEST_ID) {
		this.BEFORE_REQUEST_ID = BEFORE_REQUEST_ID;
	}

	public String getDELIVERY_POINT_HIA() {
		return Utiles.esNulo(DELIVERY_POINT_HIA);
	}

	public void setDELIVERY_POINT_HIA(String DELIVERY_POINT_HIA) {
		this.DELIVERY_POINT_HIA = DELIVERY_POINT_HIA;
	}

	public String getDELIVERY_POINT_HIB() {
		return Utiles.esNulo(DELIVERY_POINT_HIB);
	}

	public void setDELIVERY_POINT_HIB(String DELIVERY_POINT_HIB) {
		this.DELIVERY_POINT_HIB = DELIVERY_POINT_HIB;
	}

	public String getRD_HEADER_ID() {
		return Utiles.esNulo(RD_HEADER_ID);
	}

	public void setRD_HEADER_ID(String RD_HEADER_ID) {
		this.RD_HEADER_ID = RD_HEADER_ID;
	}

	public String getCOMMENTS() {
		return Utiles.esNulo(COMMENTS);
	}

	public void setCOMMENTS(String COMMENTS) {
		this.COMMENTS = COMMENTS;
	}

	public String getREQUEST_NUMBER() {
		return Utiles.esNulo(REQUEST_NUMBER);
	}

	public void setREQUEST_NUMBER(String REQUEST_NUMBER) {
		this.REQUEST_NUMBER = REQUEST_NUMBER;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public String getREJECTION_CAUSE() {
		return Utiles.esNulo(REJECTION_CAUSE);
	}

	public void setREJECTION_CAUSE(String REJECTION_CAUSE) {
		this.REJECTION_CAUSE = REJECTION_CAUSE;
	}

	public String getEDITING_USER_NAME() {
		return Utiles.esNulo(EDITING_USER_NAME);
	}

	public void setEDITING_USER_NAME(String EDITING_USER_NAME) {
		this.EDITING_USER_NAME = EDITING_USER_NAME;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return Utiles.esNulo(COMMENTS_TO_ADMIN);
	}

	public void setCOMMENTS_TO_ADMIN(String COMMENTS_TO_ADMIN) {
		this.COMMENTS_TO_ADMIN = COMMENTS_TO_ADMIN;
	}

	public String getFILEPATH() {
		return Utiles.esNulo(FILEPATH);
	}

	public void setFILEPATH(String FILEPATH) {
		this.FILEPATH = FILEPATH;
	}

	public String getFILENAME() {
		return Utiles.esNulo(FILENAME);
	}

	public void setFILENAME(String FILENAME) {
		this.FILENAME = FILENAME;
	}

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;
	}

	public void setCO001_PROCESS_ID(int CO001_PROCESS_ID) {
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public String getNIV() {
		return Utiles.esNulo(NIV);
	}

	public void setNIV(String nIV) {
		NIV = nIV;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SENT_REQUEST_PK_ID = r.getInt("SENT_REQUEST_PK_ID");
			SENT_REQUEST_ID = r.getInt("SENT_REQUEST_ID");
			CR_ID = r.getInt("CR_ID");
			INPUT_FIELD_ID = r.getInt("INPUT_FIELD_ID");
			START_DATE = r.getString("START_DATE");
			END_DATE = r.getString("END_DATE");
			USER_NAME = r.getString("USER_NAME");
			CREATION_DATE = r.getString("CREATION_DATE");
			MODIFICATION_DATE = r.getString("MODIFICATION_DATE");
			RDHI_STATE = r.getInt("RDHI_STATE");
			FLOW_STATE_ID = r.getInt("FLOW_STATE_ID");
			DATA_HEADER_ID = r.getInt("DATA_HEADER_ID");
			PRIORITY_ID = r.getInt("PRIORITY_ID");
			ADDITIONAL_ATTACHMENT_ID = r.getInt("ADDITIONAL_ATTACHMENT_ID");
			BEFORE_REQUEST_ID = r.getString("BEFORE_REQUEST_ID");
			DELIVERY_POINT_HIA = r.getString("DELIVERY_POINT_HIA");
			DELIVERY_POINT_HIB = r.getString("DELIVERY_POINT_HIB");
			RD_HEADER_ID = r.getString("RD_HEADER_ID");
			COMMENTS = r.getString("COMMENTS");
			REQUEST_NUMBER = r.getString("REQUEST_NUMBER");
			COD_GRUPO = r.getString("COD_GRUPO");
			DILIG_PREV_ID = r.getInt("DILIG_PREV_ID");
			REJECTION_CAUSE = r.getString("REJECTION_CAUSE");
			EDITING_USER_NAME = r.getString("EDITING_USER_NAME");
			WARRANT_ATTACHMENT_ID = r.getInt("WARRANT_ATTACHMENT_ID");
			COMMENTS_TO_ADMIN = r.getString("COMMENTS_TO_ADMIN");
			FILEPATH = r.getString("FILEPATH");
			FILENAME = r.getString("FILENAME");
			IS_DELETED = r.getInt("IS_DELETED");
			AD_H_NODE_ID = r.getInt("AD_H_NODE_ID");
			CO001_PROCESS_ID = r.getInt("CO001_PROCESS_ID");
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
				+ " ( SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, MODIFICATION_DATE, RDHI_STATE, FLOW_STATE_ID, DATA_HEADER_ID, PRIORITY_ID, ADDITIONAL_ATTACHMENT_ID, BEFORE_REQUEST_ID, DELIVERY_POINT_HIA, DELIVERY_POINT_HIB, RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID, REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN, FILEPATH, FILENAME, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID, NIV ) Values ( '"
				+ this.getSENT_REQUEST_PK_ID() + "', '"
				+ this.getSENT_REQUEST_ID() + "', '" + this.getCR_ID() + "', '"
				+ this.getINPUT_FIELD_ID() + "', '"
				+ escapeString(this.getSTART_DATE()) + "', '"
				+ escapeString(this.getEND_DATE()) + "', '"
				+ escapeString(this.getUSER_NAME()) + "', '"
				+ escapeString(this.getCREATION_DATE()) + "', '"
				+ escapeString(this.getMODIFICATION_DATE()) + "', '"
				+ this.getRDHI_STATE() + "', '" + this.getFLOW_STATE_ID()
				+ "', '" + this.getDATA_HEADER_ID() + "', '"
				+ this.getPRIORITY_ID() + "', '"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "', '"
				+ escapeString(this.getBEFORE_REQUEST_ID()) + "', '"
				+ escapeString(this.getDELIVERY_POINT_HIA()) + "', '"
				+ escapeString(this.getDELIVERY_POINT_HIB()) + "', '"
				+ escapeString(this.getRD_HEADER_ID()) + "', '"
				+ escapeString(this.getCOMMENTS()) + "', '"
				+ escapeString(this.getREQUEST_NUMBER()) + "', '"
				+ escapeString(this.getCOD_GRUPO()) + "', '"
				+ this.getDILIG_PREV_ID() + "', '"
				+ escapeString(this.getREJECTION_CAUSE()) + "', '"
				+ escapeString(this.getEDITING_USER_NAME()) + "', '"
				+ this.getWARRANT_ATTACHMENT_ID() + "', '"
				+ escapeString(this.getCOMMENTS_TO_ADMIN()) + "', '"
				+ escapeString(this.getFILEPATH()) + "', '"
				+ escapeString(this.getFILENAME()) + "', '"
				+ this.getIS_DELETED() + "', '" + this.getAD_H_NODE_ID()+ "', '" 
				+ this.getCO001_PROCESS_ID() + "', '"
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
				+ ".SENT_REQUEST_PK_ID='" + this.getSENT_REQUEST_PK_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SENT_REQUEST_PK_ID='"
				+ this.getSENT_REQUEST_PK_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".SENT_REQUEST_PK_ID='" + this.getSENT_REQUEST_PK_ID() + "'," +

		ALIAS + ".SENT_REQUEST_ID='" + this.getSENT_REQUEST_ID() + "'," +

		ALIAS + ".CR_ID='" + this.getCR_ID() + "'," +

		ALIAS + ".INPUT_FIELD_ID='" + this.getINPUT_FIELD_ID() + "'," +

		ALIAS + ".START_DATE='" + escapeString(this.getSTART_DATE()) + "', " +

		ALIAS + ".END_DATE='" + escapeString(this.getEND_DATE()) + "', " +

		ALIAS + ".USER_NAME='" + escapeString(this.getUSER_NAME()) + "', " +

		ALIAS + ".CREATION_DATE='" + escapeString(this.getCREATION_DATE())
				+ "', " +

				ALIAS + ".MODIFICATION_DATE='"
				+ escapeString(this.getMODIFICATION_DATE()) + "', " +

				ALIAS + ".RDHI_STATE='" + this.getRDHI_STATE() + "'," +

				ALIAS + ".FLOW_STATE_ID='" + this.getFLOW_STATE_ID() + "'," +

				ALIAS + ".DATA_HEADER_ID='" + this.getDATA_HEADER_ID() + "'," +

				ALIAS + ".PRIORITY_ID='" + this.getPRIORITY_ID() + "'," +

				ALIAS + ".ADDITIONAL_ATTACHMENT_ID='"
				+ this.getADDITIONAL_ATTACHMENT_ID() + "'," +

				ALIAS + ".BEFORE_REQUEST_ID='"
				+ escapeString(this.getBEFORE_REQUEST_ID()) + "', " +

				ALIAS + ".DELIVERY_POINT_HIA='"
				+ escapeString(this.getDELIVERY_POINT_HIA()) + "', " +

				ALIAS + ".DELIVERY_POINT_HIB='"
				+ escapeString(this.getDELIVERY_POINT_HIB()) + "', " +

				ALIAS + ".RD_HEADER_ID='"
				+ escapeString(this.getRD_HEADER_ID()) + "', " +

				ALIAS + ".COMMENTS='" + escapeString(this.getCOMMENTS())
				+ "', " +

				ALIAS + ".REQUEST_NUMBER='"
				+ escapeString(this.getREQUEST_NUMBER()) + "', " +

				ALIAS + ".COD_GRUPO='" + escapeString(this.getCOD_GRUPO())
				+ "', " +

				ALIAS + ".DILIG_PREV_ID='" + this.getDILIG_PREV_ID() + "'," +

				ALIAS + ".REJECTION_CAUSE='"
				+ escapeString(this.getREJECTION_CAUSE()) + "', " +

				ALIAS + ".EDITING_USER_NAME='"
				+ escapeString(this.getEDITING_USER_NAME()) + "', " +

				ALIAS + ".WARRANT_ATTACHMENT_ID='"
				+ this.getWARRANT_ATTACHMENT_ID() + "'," +

				ALIAS + ".COMMENTS_TO_ADMIN='"
				+ escapeString(this.getCOMMENTS_TO_ADMIN()) + "', " +

				ALIAS + ".FILEPATH='" + escapeString(this.getFILEPATH())
				+ "', " +

				ALIAS + ".FILENAME='" + escapeString(this.getFILENAME())
				+ "', " +

				ALIAS + ".IS_DELETED='" + this.getIS_DELETED() + "'," +

				ALIAS + ".AD_H_NODE_ID='" + this.getAD_H_NODE_ID() + "'," +
				
				ALIAS + ".CO001_PROCESS_ID='" + this.getCO001_PROCESS_ID() + "'," +

				ALIAS + ".NIV='" + this.getNIV()
				+ "'" +

				" where " + ALIAS + ".SENT_REQUEST_PK_ID='"
				+ this.getSENT_REQUEST_PK_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".SENT_REQUEST_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".SENT_REQUEST_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CR_ID like '%" + filtro + "%' or" + ALIAS
				+ ".INPUT_FIELD_ID like '%" + filtro + "%' or" + ALIAS
				+ ".START_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".END_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".CREATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".MODIFICATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".RDHI_STATE like '%" + filtro + "%' or" + ALIAS
				+ ".FLOW_STATE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".DATA_HEADER_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PRIORITY_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_ATTACHMENT_ID like '%" + filtro + "%' or"
				+ ALIAS + ".BEFORE_REQUEST_ID like '%" + filtro + "%' or"
				+ ALIAS + ".DELIVERY_POINT_HIA like '%" + filtro + "%' or"
				+ ALIAS + ".DELIVERY_POINT_HIB like '%" + filtro + "%' or"
				+ ALIAS + ".RD_HEADER_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COMMENTS like '%" + filtro + "%' or" + ALIAS
				+ ".REQUEST_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".DILIG_PREV_ID like '%" + filtro + "%' or" + ALIAS
				+ ".REJECTION_CAUSE like '%" + filtro + "%' or" + ALIAS
				+ ".EDITING_USER_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".WARRANT_ATTACHMENT_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COMMENTS_TO_ADMIN like '%" + filtro + "%' or" + ALIAS
				+ ".FILEPATH like '%" + filtro + "%' or" + ALIAS
				+ ".FILENAME like '%" + filtro + "%' or" + ALIAS
				+ ".IS_DELETED like '%" + filtro + "%' or" + ALIAS
				+ ".AD_H_NODE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CO001_PROCESS_ID like '%" + filtro + "%' or" + ALIAS
				+ ".NIV like '%" + filtro + "%' ";
	}

	public SentRequestsBean toBean() throws RdhiDAOException {
		try {
			SentRequestsBean obj = new SentRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
