// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Hi1InterceptionModeTypesBean {

	private long INTERCEPTION_MODE_ID;
	private String INTERCEPTION_MODE_DESC;

	public Hi1InterceptionModeTypesBean() {
	}

	public Hi1InterceptionModeTypesBean(long INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public Hi1InterceptionModeTypesBean(long INTERCEPTION_MODE_ID, String INTERCEPTION_MODE_DESC) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public long getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;

	}

	public void setINTERCEPTION_MODE_ID(long INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public String getINTERCEPTION_MODE_DESC() {
		return Utiles.esNulo(INTERCEPTION_MODE_DESC);

	}

	public void setINTERCEPTION_MODE_DESC(String INTERCEPTION_MODE_DESC) {
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public boolean compare(Hi1InterceptionModeTypesBean Object) throws Exception {
		if (this.getINTERCEPTION_MODE_ID() != Object.getINTERCEPTION_MODE_ID()) {
			return false;
		}
		if (!this.getINTERCEPTION_MODE_DESC().equals(Object.getINTERCEPTION_MODE_DESC())) {
			return false;
		}
		return true;
	}

}
