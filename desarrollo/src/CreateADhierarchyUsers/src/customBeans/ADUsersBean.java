package customBeans;

import utilities.Utiles;

public class ADUsersBean {
	private String USER_NAME;
	private String COD_GRUPO;
	private String USER_ROLE_NAME;
	private String DN;
	private String PASS;
	
	public ADUsersBean() {
	}
	
	public ADUsersBean(String uSER_NAME, String cOD_GRUPO,
			String uSER_ROLE_NAME, String dN, String pASS) {
		super();
		USER_NAME = uSER_NAME;
		COD_GRUPO = cOD_GRUPO;
		USER_ROLE_NAME = uSER_ROLE_NAME;
		DN = dN;
		PASS = pASS;
	}

	public String getDN() {
		return DN;
	}

	public void setDN(String dN) {
		DN = dN;
	}

	public String getUSER_ROLE_NAME() {
		return Utiles.esNulo(USER_ROLE_NAME);

	}

	public void setUSER_ROLE_NAME(String USER_ROLE_NAME) {
		this.USER_ROLE_NAME = USER_ROLE_NAME;
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}

	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public String getPASS() {
		return PASS;
	}

	public void setPASS(String pASS) {
		PASS = pASS;
	}
}

