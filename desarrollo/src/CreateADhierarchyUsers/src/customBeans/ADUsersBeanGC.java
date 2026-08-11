package customBeans;

import java.util.Vector;

public class ADUsersBeanGC {
	private String USER_NAME;
	private String COD_GRUPO;
	private Vector<String> USER_ROLE_NAME;
	private String DN;
	private String PASS;
	
	/*  
	 *  Vector<ADUsersBeanGC>> : Vector de beans de usuario, donde:
      	private String USER_NAME => COLUMNA "USER" DEL EXCEL
		private String COD_GRUPO => concatenación de las 4 OUs. Clave + OUs DEFAULT hasta llegar al GRUPO
			Ej: "DG|MADRID|PJ|GRUPODEFAULT"
		private Vector<String> USER_ROLE_NAME => vector con el nombre de los roles del usuario
		private String DN => distinguised name del usuario
			Ej: "CN=nombreUsuario,OU=PJ,OU=MADRID,OU=DG,OU=RootGC,DC=dars,DC=es"
		private String PASS => password del usuario
     */
	
	public ADUsersBeanGC() {
	}
	
	public ADUsersBeanGC(String uSER_NAME, String cOD_GRUPO,
			Vector<String> uSER_ROLE_NAME, String dN, String pASS) {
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

	public Vector<String> getUSER_ROLE_NAME() {
		return USER_ROLE_NAME;

	}

	public void setUSER_ROLE_NAME(Vector<String> USER_ROLE_NAME) {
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

