// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AdminCommentsHistoryBean {

	private int ADM_COMMENT_ID;
	private int SENT_REQUEST_PK_ID;
	private String USER_NAME;
	private String COMMENT_TEXT;
	private String CREATION_DATE;

	public AdminCommentsHistoryBean() {
	}

	public AdminCommentsHistoryBean(int ADM_COMMENT_ID, int SENT_REQUEST_PK_ID,
			String USER_NAME, String COMMENT_TEXT, String CREATION_DATE) {
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
		this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
		this.USER_NAME = USER_NAME;
		this.COMMENT_TEXT = COMMENT_TEXT;
		this.CREATION_DATE = CREATION_DATE;
	}

	public int getADM_COMMENT_ID() {
		return ADM_COMMENT_ID;

	}

	public void setADM_COMMENT_ID(int ADM_COMMENT_ID) {
		this.ADM_COMMENT_ID = ADM_COMMENT_ID;
	}

	public int getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;

	}

	public void setSENT_REQUEST_PK_ID(int SENT_REQUEST_PK_ID) {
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

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ADM_COMMENT_ID = Utiles.getParameterInt(req, "ADM_COMMENT_ID"
					+ Utiles.esNulo(sufix), 0);
			SENT_REQUEST_PK_ID = Utiles.getParameterInt(req,
					"SENT_REQUEST_PK_ID" + Utiles.esNulo(sufix), 0);
			USER_NAME = Utiles.getParameter(req,
					"USER_NAME" + Utiles.esNulo(sufix));
			COMMENT_TEXT = Utiles.getParameter(req,
					"COMMENT_TEXT" + Utiles.esNulo(sufix));
			CREATION_DATE = Utiles.getParameter(req,
					"CREATION_DATE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
