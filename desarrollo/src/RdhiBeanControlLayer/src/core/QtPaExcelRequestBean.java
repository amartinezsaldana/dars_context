// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

import java.sql.Timestamp;

//import util.Utiles;
import utilities.Utiles;

public class QtPaExcelRequestBean {

	private byte[] MSGID;
	private String Q_NAME;
	private String CORRID;
	private long PRIORITY;
	private long STATE;
	private Timestamp DELAY;
	private long EXPIRATION;
	private Timestamp TIME_MANAGER_INFO;
	private long LOCAL_ORDER_NO;
	private long CHAIN_NO;
	private long CSCN;
	private long DSCN;
	private Timestamp ENQ_TIME;
	private String ENQ_UID;
	private String ENQ_TID;
	private Timestamp DEQ_TIME;
	private String DEQ_UID;
	private String DEQ_TID;
	private long RETRY_COUNT;
	private String EXCEPTION_QSCHEMA;
	private String EXCEPTION_QUEUE;
	private long STEP_NO;
	private long RECIPIENT_KEY;
	private byte[] DEQUEUE_MSGID;
	private String SENDER_NAME;
	private String SENDER_ADDRESS;
	private long SENDER_PROTOCOL;
	private Timestamp USER_DATA;
	private Timestamp USER_PROP;

	public QtPaExcelRequestBean() {
	}

	public QtPaExcelRequestBean(byte[] MSGID) {
		this.MSGID = MSGID;
	}

	public QtPaExcelRequestBean(byte[] MSGID, String Q_NAME, String CORRID, long PRIORITY, long STATE, Timestamp DELAY,
			long EXPIRATION, Timestamp TIME_MANAGER_INFO, long LOCAL_ORDER_NO, long CHAIN_NO, long CSCN, long DSCN,
			Timestamp ENQ_TIME, String ENQ_UID, String ENQ_TID, Timestamp DEQ_TIME, String DEQ_UID, String DEQ_TID,
			long RETRY_COUNT, String EXCEPTION_QSCHEMA, String EXCEPTION_QUEUE, long STEP_NO, long RECIPIENT_KEY,
			byte[] DEQUEUE_MSGID, String SENDER_NAME, String SENDER_ADDRESS, long SENDER_PROTOCOL, Timestamp USER_DATA,
			Timestamp USER_PROP) {
		this.MSGID = MSGID;
		this.Q_NAME = Q_NAME;
		this.CORRID = CORRID;
		this.PRIORITY = PRIORITY;
		this.STATE = STATE;
		this.DELAY = DELAY;
		this.EXPIRATION = EXPIRATION;
		this.TIME_MANAGER_INFO = TIME_MANAGER_INFO;
		this.LOCAL_ORDER_NO = LOCAL_ORDER_NO;
		this.CHAIN_NO = CHAIN_NO;
		this.CSCN = CSCN;
		this.DSCN = DSCN;
		this.ENQ_TIME = ENQ_TIME;
		this.ENQ_UID = ENQ_UID;
		this.ENQ_TID = ENQ_TID;
		this.DEQ_TIME = DEQ_TIME;
		this.DEQ_UID = DEQ_UID;
		this.DEQ_TID = DEQ_TID;
		this.RETRY_COUNT = RETRY_COUNT;
		this.EXCEPTION_QSCHEMA = EXCEPTION_QSCHEMA;
		this.EXCEPTION_QUEUE = EXCEPTION_QUEUE;
		this.STEP_NO = STEP_NO;
		this.RECIPIENT_KEY = RECIPIENT_KEY;
		this.DEQUEUE_MSGID = DEQUEUE_MSGID;
		this.SENDER_NAME = SENDER_NAME;
		this.SENDER_ADDRESS = SENDER_ADDRESS;
		this.SENDER_PROTOCOL = SENDER_PROTOCOL;
		this.USER_DATA = USER_DATA;
		this.USER_PROP = USER_PROP;
	}

	public byte[] getMSGID() {
		return MSGID;

	}

	public void setMSGID(byte[] MSGID) {
		this.MSGID = MSGID;
	}

	public String getQ_NAME() {
		return Utiles.esNulo(Q_NAME);

	}

	public void setQ_NAME(String Q_NAME) {
		this.Q_NAME = Q_NAME;
	}

	public String getCORRID() {
		return Utiles.esNulo(CORRID);

	}

	public void setCORRID(String CORRID) {
		this.CORRID = CORRID;
	}

	public long getPRIORITY() {
		return PRIORITY;

	}

	public void setPRIORITY(long PRIORITY) {
		this.PRIORITY = PRIORITY;
	}

	public long getSTATE() {
		return STATE;

	}

	public void setSTATE(long STATE) {
		this.STATE = STATE;
	}

	public Timestamp getDELAY() {
		return DELAY;

	}

	public void setDELAY(Timestamp DELAY) {
		this.DELAY = DELAY;
	}

	public long getEXPIRATION() {
		return EXPIRATION;

	}

	public void setEXPIRATION(long EXPIRATION) {
		this.EXPIRATION = EXPIRATION;
	}

	public Timestamp getTIME_MANAGER_INFO() {
		return TIME_MANAGER_INFO;

	}

	public void setTIME_MANAGER_INFO(Timestamp TIME_MANAGER_INFO) {
		this.TIME_MANAGER_INFO = TIME_MANAGER_INFO;
	}

	public long getLOCAL_ORDER_NO() {
		return LOCAL_ORDER_NO;

	}

	public void setLOCAL_ORDER_NO(long LOCAL_ORDER_NO) {
		this.LOCAL_ORDER_NO = LOCAL_ORDER_NO;
	}

	public long getCHAIN_NO() {
		return CHAIN_NO;

	}

	public void setCHAIN_NO(long CHAIN_NO) {
		this.CHAIN_NO = CHAIN_NO;
	}

	public long getCSCN() {
		return CSCN;

	}

	public void setCSCN(long CSCN) {
		this.CSCN = CSCN;
	}

	public long getDSCN() {
		return DSCN;

	}

	public void setDSCN(long DSCN) {
		this.DSCN = DSCN;
	}

	public Timestamp getENQ_TIME() {
		return ENQ_TIME;

	}

	public void setENQ_TIME(Timestamp ENQ_TIME) {
		this.ENQ_TIME = ENQ_TIME;
	}

	public String getENQ_UID() {
		return Utiles.esNulo(ENQ_UID);

	}

	public void setENQ_UID(String ENQ_UID) {
		this.ENQ_UID = ENQ_UID;
	}

	public String getENQ_TID() {
		return Utiles.esNulo(ENQ_TID);

	}

	public void setENQ_TID(String ENQ_TID) {
		this.ENQ_TID = ENQ_TID;
	}

	public Timestamp getDEQ_TIME() {
		return DEQ_TIME;

	}

	public void setDEQ_TIME(Timestamp DEQ_TIME) {
		this.DEQ_TIME = DEQ_TIME;
	}

	public String getDEQ_UID() {
		return Utiles.esNulo(DEQ_UID);

	}

	public void setDEQ_UID(String DEQ_UID) {
		this.DEQ_UID = DEQ_UID;
	}

	public String getDEQ_TID() {
		return Utiles.esNulo(DEQ_TID);

	}

	public void setDEQ_TID(String DEQ_TID) {
		this.DEQ_TID = DEQ_TID;
	}

	public long getRETRY_COUNT() {
		return RETRY_COUNT;

	}

	public void setRETRY_COUNT(long RETRY_COUNT) {
		this.RETRY_COUNT = RETRY_COUNT;
	}

	public String getEXCEPTION_QSCHEMA() {
		return Utiles.esNulo(EXCEPTION_QSCHEMA);

	}

	public void setEXCEPTION_QSCHEMA(String EXCEPTION_QSCHEMA) {
		this.EXCEPTION_QSCHEMA = EXCEPTION_QSCHEMA;
	}

	public String getEXCEPTION_QUEUE() {
		return Utiles.esNulo(EXCEPTION_QUEUE);

	}

	public void setEXCEPTION_QUEUE(String EXCEPTION_QUEUE) {
		this.EXCEPTION_QUEUE = EXCEPTION_QUEUE;
	}

	public long getSTEP_NO() {
		return STEP_NO;

	}

	public void setSTEP_NO(long STEP_NO) {
		this.STEP_NO = STEP_NO;
	}

	public long getRECIPIENT_KEY() {
		return RECIPIENT_KEY;

	}

	public void setRECIPIENT_KEY(long RECIPIENT_KEY) {
		this.RECIPIENT_KEY = RECIPIENT_KEY;
	}

	public byte[] getDEQUEUE_MSGID() {
		return DEQUEUE_MSGID;

	}

	public void setDEQUEUE_MSGID(byte[] DEQUEUE_MSGID) {
		this.DEQUEUE_MSGID = DEQUEUE_MSGID;
	}

	public String getSENDER_NAME() {
		return Utiles.esNulo(SENDER_NAME);

	}

	public void setSENDER_NAME(String SENDER_NAME) {
		this.SENDER_NAME = SENDER_NAME;
	}

	public String getSENDER_ADDRESS() {
		return Utiles.esNulo(SENDER_ADDRESS);

	}

	public void setSENDER_ADDRESS(String SENDER_ADDRESS) {
		this.SENDER_ADDRESS = SENDER_ADDRESS;
	}

	public long getSENDER_PROTOCOL() {
		return SENDER_PROTOCOL;

	}

	public void setSENDER_PROTOCOL(long SENDER_PROTOCOL) {
		this.SENDER_PROTOCOL = SENDER_PROTOCOL;
	}

	public Timestamp getUSER_DATA() {
		return USER_DATA;

	}

	public void setUSER_DATA(Timestamp USER_DATA) {
		this.USER_DATA = USER_DATA;
	}

	public Timestamp getUSER_PROP() {
		return USER_PROP;

	}

	public void setUSER_PROP(Timestamp USER_PROP) {
		this.USER_PROP = USER_PROP;
	}

	public boolean compare(QtPaExcelRequestBean Object) throws Exception {
		if (!this.getQ_NAME().equals(Object.getQ_NAME())) {
			return false;
		}
		if (!this.getCORRID().equals(Object.getCORRID())) {
			return false;
		}
		if (this.getPRIORITY() != Object.getPRIORITY()) {
			return false;
		}
		if (this.getSTATE() != Object.getSTATE()) {
			return false;
		}
		if (this.getEXPIRATION() != Object.getEXPIRATION()) {
			return false;
		}
		if (this.getLOCAL_ORDER_NO() != Object.getLOCAL_ORDER_NO()) {
			return false;
		}
		if (this.getCHAIN_NO() != Object.getCHAIN_NO()) {
			return false;
		}
		if (this.getCSCN() != Object.getCSCN()) {
			return false;
		}
		if (this.getDSCN() != Object.getDSCN()) {
			return false;
		}
		if (!this.getENQ_UID().equals(Object.getENQ_UID())) {
			return false;
		}
		if (!this.getENQ_TID().equals(Object.getENQ_TID())) {
			return false;
		}
		if (!this.getDEQ_UID().equals(Object.getDEQ_UID())) {
			return false;
		}
		if (!this.getDEQ_TID().equals(Object.getDEQ_TID())) {
			return false;
		}
		if (this.getRETRY_COUNT() != Object.getRETRY_COUNT()) {
			return false;
		}
		if (!this.getEXCEPTION_QSCHEMA().equals(Object.getEXCEPTION_QSCHEMA())) {
			return false;
		}
		if (!this.getEXCEPTION_QUEUE().equals(Object.getEXCEPTION_QUEUE())) {
			return false;
		}
		if (this.getSTEP_NO() != Object.getSTEP_NO()) {
			return false;
		}
		if (this.getRECIPIENT_KEY() != Object.getRECIPIENT_KEY()) {
			return false;
		}
		if (!this.getSENDER_NAME().equals(Object.getSENDER_NAME())) {
			return false;
		}
		if (!this.getSENDER_ADDRESS().equals(Object.getSENDER_ADDRESS())) {
			return false;
		}
		if (this.getSENDER_PROTOCOL() != Object.getSENDER_PROTOCOL()) {
			return false;
		}
		return true;
	}

}
