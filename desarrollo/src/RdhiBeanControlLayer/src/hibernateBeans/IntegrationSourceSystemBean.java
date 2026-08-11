// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IntegrationSourceSystemBean {

	private int INTEGRATION_SOURCE_SYSTEM_ID;
	private String SOURCE_SYSTEM_SHOW;
	private String SOURCE_SYSTEM_DESC;
	private int LEA_MC_SYSTEM_ID;

	public IntegrationSourceSystemBean() {
	}

	public IntegrationSourceSystemBean(int INTEGRATION_SOURCE_SYSTEM_ID,
			String SOURCE_SYSTEM_SHOW) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public IntegrationSourceSystemBean(int INTEGRATION_SOURCE_SYSTEM_ID,
			String SOURCE_SYSTEM_SHOW, String SOURCE_SYSTEM_DESC,
			int LEA_MC_SYSTEM_ID) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public int getINTEGRATION_SOURCE_SYSTEM_ID() {
		return INTEGRATION_SOURCE_SYSTEM_ID;

	}

	public void setINTEGRATION_SOURCE_SYSTEM_ID(int INTEGRATION_SOURCE_SYSTEM_ID) {
		this.INTEGRATION_SOURCE_SYSTEM_ID = INTEGRATION_SOURCE_SYSTEM_ID;
	}

	public String getSOURCE_SYSTEM_SHOW() {
		return Utiles.esNulo(SOURCE_SYSTEM_SHOW);

	}

	public void setSOURCE_SYSTEM_SHOW(String SOURCE_SYSTEM_SHOW) {
		this.SOURCE_SYSTEM_SHOW = SOURCE_SYSTEM_SHOW;
	}

	public String getSOURCE_SYSTEM_DESC() {
		return Utiles.esNulo(SOURCE_SYSTEM_DESC);

	}

	public void setSOURCE_SYSTEM_DESC(String SOURCE_SYSTEM_DESC) {
		this.SOURCE_SYSTEM_DESC = SOURCE_SYSTEM_DESC;
	}

	public int getLEA_MC_SYSTEM_ID() {
		return LEA_MC_SYSTEM_ID;

	}

	public void setLEA_MC_SYSTEM_ID(int LEA_MC_SYSTEM_ID) {
		this.LEA_MC_SYSTEM_ID = LEA_MC_SYSTEM_ID;
	}

	public boolean compare(IntegrationSourceSystemBean Object) throws Exception {
		if (this.getINTEGRATION_SOURCE_SYSTEM_ID() != Object
				.getINTEGRATION_SOURCE_SYSTEM_ID()) {
			return false;
		}
		if (!this.getSOURCE_SYSTEM_SHOW()
				.equals(Object.getSOURCE_SYSTEM_SHOW())) {
			return false;
		}
		if (!this.getSOURCE_SYSTEM_DESC()
				.equals(Object.getSOURCE_SYSTEM_DESC())) {
			return false;
		}
		if (this.getLEA_MC_SYSTEM_ID() != Object.getLEA_MC_SYSTEM_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INTEGRATION_SOURCE_SYSTEM_ID = Utiles.getParameterInt(req,
					"INTEGRATION_SOURCE_SYSTEM_ID" + Utiles.esNulo(sufix), 0);
			SOURCE_SYSTEM_SHOW = Utiles.getParameter(req, "SOURCE_SYSTEM_SHOW"
					+ Utiles.esNulo(sufix));
			SOURCE_SYSTEM_DESC = Utiles.getParameter(req, "SOURCE_SYSTEM_DESC"
					+ Utiles.esNulo(sufix));
			LEA_MC_SYSTEM_ID = Utiles.getParameterInt(req, "LEA_MC_SYSTEM_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
