// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class AdminCommentsHistoryBean {

	private long ADM_COMMENT_ID;
	private long SENT_REQUEST_PK_ID;
	private String USER_NAME;
	private String COMMENT_TEXT;
	private String CREATION_DATE;

	public AdminCommentsHistoryBean() {
	}

	public AdminCommentsHistoryBean(long ADM_COMMENT_ID, long SENT_REQUEST_PK_ID, String USER_NAME, String COMMENT_TEXT,
			String CREATION_DATE) {
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.USER_NAME = USER_NAME;
		this.COMMENT_TEXT = COMMENT_TEXT;
		this.CREATION_DATE = CREATION_DATE;
	}

	public long getADM_COMMENT_ID() {
		return ADM_COMMENT_ID;

	}

	public void setADM_COMMENT_ID(long ADM_COMMENT_ID) {
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
	}

	public long getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;

	}

	public void setSENT_REQUEST_PK_ID(long SENT_REQUEST_PK_ID) {
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);

	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getCOMMENT_TEXT() {
		return Utiles.esNulo(COMMENT_TEXT);

	}

	public void setCOMMENT_TEXT(String COMMENT_TEXT) {
		this.COMMENT_TEXT = COMMENT_TEXT;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);

	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public boolean compare(AdminCommentsHistoryBean Object) throws Exception {
		if (this.getADM_COMMENT_ID() != Object.getADM_COMMENT_ID()) {
			return false;
		}
		if (this.getSENT_REQUEST_PK_ID() != Object.getSENT_REQUEST_PK_ID()) {
			return false;
		}
		if (!this.getUSER_NAME().equals(Object.getUSER_NAME())) {
			return false;
		}
		if (!this.getCOMMENT_TEXT().equals(Object.getCOMMENT_TEXT())) {
			return false;
		}
		if (!this.getCREATION_DATE().equals(Object.getCREATION_DATE())) {
			return false;
		}
		return true;
	}

}
