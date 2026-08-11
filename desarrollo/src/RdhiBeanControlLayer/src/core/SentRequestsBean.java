// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class SentRequestsBean {

	private long SENT_REQUEST_PK_ID;
	private long SENT_REQUEST_ID;
	private long CR_ID;
	private long INPUT_FIELD_ID;
	private String START_DATE;
	private String END_DATE;
	private String USER_NAME;
	private String CREATION_DATE;
	private String MODIFICATION_DATE;
	private long RDHI_STATE;
	private long FLOW_STATE_ID;
	private long DATA_HEADER_ID;
	private long PRIORITY_ID;
	private long ADDITIONAL_ATTACHMENT_ID;
	private String BEFORE_REQUEST_ID;
	private String DELIVERY_POINT_HIA;
	private String DELIVERY_POINT_HIB;
	private String RD_HEADER_ID;
	private String COMMENTS;
	private String REQUEST_NUMBER;
	private String COD_GRUPO;
	private long DILIG_PREV_ID;
	private String REJECTION_CAUSE;
	private String EDITING_USER_NAME;
	private long WARRANT_ATTACHMENT_ID;
	private String COMMENTS_TO_ADMIN;
	private String FILEPATH;
	private String FILENAME;
	private long IS_DELETED;
	private long AD_H_NODE_ID;
	private long CO001_PROCESS_ID;

	public SentRequestsBean() {
	}

	public SentRequestsBean(long SENT_REQUEST_PK_ID, long SENT_REQUEST_ID, long CR_ID, long INPUT_FIELD_ID,
			String CREATION_DATE, long DATA_HEADER_ID, long PRIORITY_ID, String RD_HEADER_ID, String REQUEST_NUMBER,
			long WARRANT_ATTACHMENT_ID, long IS_DELETED, long AD_H_NODE_ID, long CO001_PROCESS_ID) {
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
	}

	public SentRequestsBean(long SENT_REQUEST_PK_ID, long SENT_REQUEST_ID, long CR_ID, long INPUT_FIELD_ID,
			String START_DATE, String END_DATE, String USER_NAME, String CREATION_DATE, String MODIFICATION_DATE,
			long RDHI_STATE, long FLOW_STATE_ID, long DATA_HEADER_ID, long PRIORITY_ID, long ADDITIONAL_ATTACHMENT_ID,
			String BEFORE_REQUEST_ID, String DELIVERY_POINT_HIA, String DELIVERY_POINT_HIB, String RD_HEADER_ID,
			String COMMENTS, String REQUEST_NUMBER, String COD_GRUPO, long DILIG_PREV_ID, String REJECTION_CAUSE,
			String EDITING_USER_NAME, long WARRANT_ATTACHMENT_ID, String COMMENTS_TO_ADMIN, String FILEPATH,
			String FILENAME, long IS_DELETED, long AD_H_NODE_ID, long CO001_PROCESS_ID) {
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
	}

	public long getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;

	}

	public void setSENT_REQUEST_PK_ID(long SENT_REQUEST_PK_ID) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	}

	public long getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;

	}

	public void setSENT_REQUEST_ID(long SENT_REQUEST_ID) {
		this.SENT_REQUEST_ID = SENT_REQUEST_ID;
	}

	public long getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public long getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;

	}

	public void setINPUT_FIELD_ID(long INPUT_FIELD_ID) {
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

	public long getRDHI_STATE() {
		return RDHI_STATE;

	}

	public void setRDHI_STATE(long RDHI_STATE) {
		this.RDHI_STATE = RDHI_STATE;
	}

	public long getFLOW_STATE_ID() {
		return FLOW_STATE_ID;

	}

	public void setFLOW_STATE_ID(long FLOW_STATE_ID) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
	}

	public long getDATA_HEADER_ID() {
		return DATA_HEADER_ID;

	}

	public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
		this.DATA_HEADER_ID = DATA_HEADER_ID;
	}

	public long getPRIORITY_ID() {
		return PRIORITY_ID;

	}

	public void setPRIORITY_ID(long PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public long getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;

	}

	public void setADDITIONAL_ATTACHMENT_ID(long ADDITIONAL_ATTACHMENT_ID) {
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

	public long getDILIG_PREV_ID() {
		return DILIG_PREV_ID;

	}

	public void setDILIG_PREV_ID(long DILIG_PREV_ID) {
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

	public long getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;

	}

	public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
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

	public long getIS_DELETED() {
		return IS_DELETED;

	}

	public void setIS_DELETED(long IS_DELETED) {
		this.IS_DELETED = IS_DELETED;
	}

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;

	}

	public void setCO001_PROCESS_ID(long CO001_PROCESS_ID) {
		this.CO001_PROCESS_ID = CO001_PROCESS_ID;
	}

	public boolean compare(SentRequestsBean Object) throws Exception {
		if (this.getSENT_REQUEST_PK_ID() != Object.getSENT_REQUEST_PK_ID()) {
			return false;
		}
		if (this.getSENT_REQUEST_ID() != Object.getSENT_REQUEST_ID()) {
			return false;
		}
		if (this.getCR_ID() != Object.getCR_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_ID() != Object.getINPUT_FIELD_ID()) {
			return false;
		}
		if (!this.getSTART_DATE().equals(Object.getSTART_DATE())) {
			return false;
		}
		if (!this.getEND_DATE().equals(Object.getEND_DATE())) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getCREATION_DATE().equals(Object.getCREATION_DATE())) {
			return false;
		}
		if (!this.getMODIFICATION_DATE().equals(Object.getMODIFICATION_DATE())) {
			return false;
		}
		if (this.getRDHI_STATE() != Object.getRDHI_STATE()) {
			return false;
		}
		if (this.getFLOW_STATE_ID() != Object.getFLOW_STATE_ID()) {
			return false;
		}
		if (this.getDATA_HEADER_ID() != Object.getDATA_HEADER_ID()) {
			return false;
		}
		if (this.getPRIORITY_ID() != Object.getPRIORITY_ID()) {
			return false;
		}
		if (this.getADDITIONAL_ATTACHMENT_ID() != Object.getADDITIONAL_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getBEFORE_REQUEST_ID().equals(Object.getBEFORE_REQUEST_ID())) {
			return false;
		}
		if (!this.getDELIVERY_POINT_HIA().equals(Object.getDELIVERY_POINT_HIA())) {
			return false;
		}
		if (!this.getDELIVERY_POINT_HIB().equals(Object.getDELIVERY_POINT_HIB())) {
			return false;
		}
		if (!this.getRD_HEADER_ID().equals(Object.getRD_HEADER_ID())) {
			return false;
		}
		if (!this.getCOMMENTS().equals(Object.getCOMMENTS())) {
			return false;
		}
		if (!this.getREQUEST_NUMBER().equals(Object.getREQUEST_NUMBER())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		if (this.getDILIG_PREV_ID() != Object.getDILIG_PREV_ID()) {
			return false;
		}
		if (!this.getREJECTION_CAUSE().equals(Object.getREJECTION_CAUSE())) {
			return false;
		}
		if (!this.getEDITING_USER_NAME().equals(Object.getEDITING_USER_NAME())) {
			return false;
		}
		if (this.getWARRANT_ATTACHMENT_ID() != Object.getWARRANT_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getCOMMENTS_TO_ADMIN().equals(Object.getCOMMENTS_TO_ADMIN())) {
			return false;
		}
		if (!this.getFILEPATH().equals(Object.getFILEPATH())) {
			return false;
		}
		if (!this.getFILENAME().equals(Object.getFILENAME())) {
			return false;
		}
		if (this.getIS_DELETED() != Object.getIS_DELETED()) {
			return false;
		}
		if (this.getAD_H_NODE_ID() != Object.getAD_H_NODE_ID()) {
			return false;
		}
		if (this.getCO001_PROCESS_ID() != Object.getCO001_PROCESS_ID()) {
			return false;
		}
		return true;
	}

}
