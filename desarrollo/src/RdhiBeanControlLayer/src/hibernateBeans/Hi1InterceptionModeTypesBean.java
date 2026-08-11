// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1InterceptionModeTypesBean {

	private int INTERCEPTION_MODE_ID;
	private String INTERCEPTION_MODE_DESC;

	public Hi1InterceptionModeTypesBean() {
	}

	public Hi1InterceptionModeTypesBean(int INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public Hi1InterceptionModeTypesBean(int INTERCEPTION_MODE_ID,
			String INTERCEPTION_MODE_DESC) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public int getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;

	}

	public void setINTERCEPTION_MODE_ID(int INTERCEPTION_MODE_ID) {
		this.INTERCEPTION_MODE_ID = INTERCEPTION_MODE_ID;
	}

	public String getINTERCEPTION_MODE_DESC() {
		return Utiles.esNulo(INTERCEPTION_MODE_DESC);

	}

	public void setINTERCEPTION_MODE_DESC(String INTERCEPTION_MODE_DESC) {
		this.INTERCEPTION_MODE_DESC = INTERCEPTION_MODE_DESC;
	}

	public boolean compare(Hi1InterceptionModeTypesBean Object)
			throws Exception {
		if (this.getINTERCEPTION_MODE_ID() != Object.getINTERCEPTION_MODE_ID()) {
			return false;
		}
		if (!this.getINTERCEPTION_MODE_DESC().equals(
				Object.getINTERCEPTION_MODE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INTERCEPTION_MODE_ID = Utiles.getParameterInt(req,
					"INTERCEPTION_MODE_ID" + Utiles.esNulo(sufix), 0);
			INTERCEPTION_MODE_DESC = Utiles.getParameter(req,
					"INTERCEPTION_MODE_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
