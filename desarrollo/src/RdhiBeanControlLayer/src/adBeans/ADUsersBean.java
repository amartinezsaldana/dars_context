package adBeans;

import utilities.Utiles;

public class ADUsersBean {
	private String USER_NAME;
	private String COD_GRUPO;
	private String USER_ROLE_NAME;
	private String DN;
	private String COD_GRUPO_LIST;
	
	private int H_NODE_ID;
	private String H_NODE_CODE;
	
	public ADUsersBean() {
	}
	
	public ADUsersBean(String uSER_NAME, String cOD_GRUPO,
			String uSER_ROLE_NAME, String dN, String cod_Grupo_List) {
		super();
		USER_NAME = uSER_NAME;
		COD_GRUPO = cOD_GRUPO;
		USER_ROLE_NAME = uSER_ROLE_NAME;
		DN = dN;
		COD_GRUPO_LIST = cod_Grupo_List;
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
	
	public String getCOD_GRUPO_LIST() {
		return COD_GRUPO_LIST;
	}

	public void setCOD_GRUPO_LIST(String cOD_GRUPO_LIST) {
		COD_GRUPO_LIST = cOD_GRUPO_LIST;
	}
	
	public int getH_NODE_ID() {
		return H_NODE_ID;
	}

	public void setH_NODE_ID(int h_NODE_ID) {
		H_NODE_ID = h_NODE_ID;
	}

	public String getH_NODE_CODE() {
		return H_NODE_CODE;
	}

	public void setH_NODE_CODE(String h_NODE_CODE) {
		H_NODE_CODE = h_NODE_CODE;
	}

}