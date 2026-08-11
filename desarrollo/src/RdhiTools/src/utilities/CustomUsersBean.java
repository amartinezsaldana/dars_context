package utilities;


public class CustomUsersBean {

	private int USER_ID;
	private String USER_NAME;
	private String USER_PASS;
	private int ROLE_ID;
	private String COD_GRUPO;
	private int SUPERGRUPO_ID;

	public CustomUsersBean() {
	}

	public CustomUsersBean(int USER_ID, String USER_NAME) {
		this.USER_ID = USER_ID;
		this.USER_NAME = USER_NAME;
	}

	public CustomUsersBean(int USER_ID, String USER_NAME, String USER_PASS, int ROLE_ID, String COD_GRUPO, int SUPERGRUPO_ID) {
		this.USER_ID = USER_ID;
		this.USER_NAME = USER_NAME;
		this.USER_PASS = USER_PASS;
		this.ROLE_ID = ROLE_ID;
		this.COD_GRUPO = COD_GRUPO;
		this.SUPERGRUPO_ID = SUPERGRUPO_ID;
	}

	public int getUSER_ID() {
		return USER_ID;

	}

	public void setUSER_ID(int USER_ID) {
		this.USER_ID = USER_ID;
	}

	public String getUSER_NAME() {
		return Utiles.esNulo(USER_NAME);

	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}

	public String getUSER_PASS() {
		return Utiles.esNulo(USER_PASS);

	}

	public void setUSER_PASS(String USER_PASS) {
		this.USER_PASS = USER_PASS;
	}
	
	public int getROLE_ID() {
		return ROLE_ID;
	}

	public void setROLE_ID(int rOLE_ID) {
		ROLE_ID = rOLE_ID;
	}

	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getSUPERGRUPO_ID() {
		return SUPERGRUPO_ID;
	}

	public void setSUPERGRUPO_ID(int sUPERGRUPO_ID) {
		SUPERGRUPO_ID = sUPERGRUPO_ID;
	}
	
}
