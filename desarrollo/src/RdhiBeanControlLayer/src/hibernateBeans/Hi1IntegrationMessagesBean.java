// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1IntegrationMessagesBean {

	private int HI1_INTEGRATION_MESSAGES_PK_ID;
	private int REQUEST_INTEGRATION_ID;
	private String CSP_MESSAGE;
	private String WMS_MESSAGE;
	private String MC_MESSAGE;

	public Hi1IntegrationMessagesBean() {
	}

	public Hi1IntegrationMessagesBean(int HI1_INTEGRATION_MESSAGES_PK_ID,
			int REQUEST_INTEGRATION_ID) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public Hi1IntegrationMessagesBean(int HI1_INTEGRATION_MESSAGES_PK_ID,
			int REQUEST_INTEGRATION_ID, String CSP_MESSAGE, String WMS_MESSAGE,
			String MC_MESSAGE) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.WMS_MESSAGE = WMS_MESSAGE;
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public int getHI1_INTEGRATION_MESSAGES_PK_ID() {
		return HI1_INTEGRATION_MESSAGES_PK_ID;

	}

	public void setHI1_INTEGRATION_MESSAGES_PK_ID(
			int HI1_INTEGRATION_MESSAGES_PK_ID) {
		this.HI1_INTEGRATION_MESSAGES_PK_ID = HI1_INTEGRATION_MESSAGES_PK_ID;
	}

	public int getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;

	}

	public void setREQUEST_INTEGRATION_ID(int REQUEST_INTEGRATION_ID) {
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);

	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public String getWMS_MESSAGE() {
		return Utiles.esNulo(WMS_MESSAGE);

	}

	public void setWMS_MESSAGE(String WMS_MESSAGE) {
		this.WMS_MESSAGE = WMS_MESSAGE;
	}

	public String getMC_MESSAGE() {
		return Utiles.esNulo(MC_MESSAGE);

	}

	public void setMC_MESSAGE(String MC_MESSAGE) {
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public boolean compare(Hi1IntegrationMessagesBean Object) throws Exception {
		if (this.getHI1_INTEGRATION_MESSAGES_PK_ID() != Object
				.getHI1_INTEGRATION_MESSAGES_PK_ID()) {
			return false;
		}
		if (this.getREQUEST_INTEGRATION_ID() != Object
				.getREQUEST_INTEGRATION_ID()) {
			return false;
		}
		if (!this.getCSP_MESSAGE().equals(Object.getCSP_MESSAGE())) {
			return false;
		}
		if (!this.getWMS_MESSAGE().equals(Object.getWMS_MESSAGE())) {
			return false;
		}
		if (!this.getMC_MESSAGE().equals(Object.getMC_MESSAGE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_INTEGRATION_MESSAGES_PK_ID = Utiles.getParameterInt(req,
					"HI1_INTEGRATION_MESSAGES_PK_ID" + Utiles.esNulo(sufix), 0);
			REQUEST_INTEGRATION_ID = Utiles.getParameterInt(req,
					"REQUEST_INTEGRATION_ID" + Utiles.esNulo(sufix), 0);
			CSP_MESSAGE = Utiles.getParameter(req,
					"CSP_MESSAGE" + Utiles.esNulo(sufix));
			WMS_MESSAGE = Utiles.getParameter(req,
					"WMS_MESSAGE" + Utiles.esNulo(sufix));
			MC_MESSAGE = Utiles.getParameter(req,
					"MC_MESSAGE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
