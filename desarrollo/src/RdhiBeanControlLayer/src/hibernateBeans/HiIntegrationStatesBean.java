// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class HiIntegrationStatesBean {

	private int INTEGRATION_REQUESTS_STATE_ID;
	private String REQUEST_STATE_RECEPTION_DATE;
	private int REQUEST_INTEGRATION_ID;
	private int CSP_STATUS_ID;
	private String CSP_MESSAGE;
	private int WMS_STATUS_ID;
	private String WMS_MESSAGE;
	private int MC_STATUS_ID;
	private String MC_MESSAGE;
	private String INTEGRATION_STATE_FILENAME;
	private String INTEGRATION_FILE_PATH;

	public HiIntegrationStatesBean() {
	}

	public HiIntegrationStatesBean(int INTEGRATION_REQUESTS_STATE_ID,
			String REQUEST_STATE_RECEPTION_DATE) {
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
	}

	public HiIntegrationStatesBean(int INTEGRATION_REQUESTS_STATE_ID,
			String REQUEST_STATE_RECEPTION_DATE, int REQUEST_INTEGRATION_ID,
			int CSP_STATUS_ID, String CSP_MESSAGE, int WMS_STATUS_ID,
			String WMS_MESSAGE, int MC_STATUS_ID, String MC_MESSAGE,
			String INTEGRATION_STATE_FILENAME, String INTEGRATION_FILE_PATH) {
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
		this.CSP_STATUS_ID = CSP_STATUS_ID;
		this.CSP_MESSAGE = CSP_MESSAGE;
		this.WMS_STATUS_ID = WMS_STATUS_ID;
		this.WMS_MESSAGE = WMS_MESSAGE;
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_MESSAGE = MC_MESSAGE;
		this.INTEGRATION_STATE_FILENAME = INTEGRATION_STATE_FILENAME;
		this.INTEGRATION_FILE_PATH = INTEGRATION_FILE_PATH;
	}

	public int getINTEGRATION_REQUESTS_STATE_ID() {
		return INTEGRATION_REQUESTS_STATE_ID;

	}

	public void setINTEGRATION_REQUESTS_STATE_ID(
			int INTEGRATION_REQUESTS_STATE_ID) {
		this.INTEGRATION_REQUESTS_STATE_ID = INTEGRATION_REQUESTS_STATE_ID;
	}

	public String getREQUEST_STATE_RECEPTION_DATE() {
		return Utiles.esNulo(REQUEST_STATE_RECEPTION_DATE);

	}

	public void setREQUEST_STATE_RECEPTION_DATE(
			String REQUEST_STATE_RECEPTION_DATE) {
		this.REQUEST_STATE_RECEPTION_DATE = REQUEST_STATE_RECEPTION_DATE;
	}

	public int getREQUEST_INTEGRATION_ID() {
		return REQUEST_INTEGRATION_ID;

	}

	public void setREQUEST_INTEGRATION_ID(int REQUEST_INTEGRATION_ID) {
		this.REQUEST_INTEGRATION_ID = REQUEST_INTEGRATION_ID;
	}

	public int getCSP_STATUS_ID() {
		return CSP_STATUS_ID;

	}

	public void setCSP_STATUS_ID(int CSP_STATUS_ID) {
		this.CSP_STATUS_ID = CSP_STATUS_ID;
	}

	public String getCSP_MESSAGE() {
		return Utiles.esNulo(CSP_MESSAGE);

	}

	public void setCSP_MESSAGE(String CSP_MESSAGE) {
		this.CSP_MESSAGE = CSP_MESSAGE;
	}

	public int getWMS_STATUS_ID() {
		return WMS_STATUS_ID;

	}

	public void setWMS_STATUS_ID(int WMS_STATUS_ID) {
		this.WMS_STATUS_ID = WMS_STATUS_ID;
	}

	public String getWMS_MESSAGE() {
		return Utiles.esNulo(WMS_MESSAGE);

	}

	public void setWMS_MESSAGE(String WMS_MESSAGE) {
		this.WMS_MESSAGE = WMS_MESSAGE;
	}

	public int getMC_STATUS_ID() {
		return MC_STATUS_ID;

	}

	public void setMC_STATUS_ID(int MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public String getMC_MESSAGE() {
		return Utiles.esNulo(MC_MESSAGE);

	}

	public void setMC_MESSAGE(String MC_MESSAGE) {
		this.MC_MESSAGE = MC_MESSAGE;
	}

	public String getINTEGRATION_STATE_FILENAME() {
		return Utiles.esNulo(INTEGRATION_STATE_FILENAME);

	}

	public void setINTEGRATION_STATE_FILENAME(String INTEGRATION_STATE_FILENAME) {
		this.INTEGRATION_STATE_FILENAME = INTEGRATION_STATE_FILENAME;
	}

	public String getINTEGRATION_FILE_PATH() {
		return Utiles.esNulo(INTEGRATION_FILE_PATH);

	}

	public void setINTEGRATION_FILE_PATH(String INTEGRATION_FILE_PATH) {
		this.INTEGRATION_FILE_PATH = INTEGRATION_FILE_PATH;
	}

	public boolean compare(HiIntegrationStatesBean Object) throws Exception {
		if (this.getINTEGRATION_REQUESTS_STATE_ID() != Object
				.getINTEGRATION_REQUESTS_STATE_ID()) {
			return false;
		}
		if (!this.getREQUEST_STATE_RECEPTION_DATE().equals(
				Object.getREQUEST_STATE_RECEPTION_DATE())) {
			return false;
		}
		if (this.getREQUEST_INTEGRATION_ID() != Object
				.getREQUEST_INTEGRATION_ID()) {
			return false;
		}
		if (this.getCSP_STATUS_ID() != Object.getCSP_STATUS_ID()) {
			return false;
		}
		if (!this.getCSP_MESSAGE().equals(Object.getCSP_MESSAGE())) {
			return false;
		}
		if (this.getWMS_STATUS_ID() != Object.getWMS_STATUS_ID()) {
			return false;
		}
		if (!this.getWMS_MESSAGE().equals(Object.getWMS_MESSAGE())) {
			return false;
		}
		if (this.getMC_STATUS_ID() != Object.getMC_STATUS_ID()) {
			return false;
		}
		if (!this.getMC_MESSAGE().equals(Object.getMC_MESSAGE())) {
			return false;
		}
		if (!this.getINTEGRATION_STATE_FILENAME().equals(
				Object.getINTEGRATION_STATE_FILENAME())) {
			return false;
		}
		if (!this.getINTEGRATION_FILE_PATH().equals(
				Object.getINTEGRATION_FILE_PATH())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INTEGRATION_REQUESTS_STATE_ID = Utiles.getParameterInt(req,
					"INTEGRATION_REQUESTS_STATE_ID" + Utiles.esNulo(sufix), 0);
			REQUEST_STATE_RECEPTION_DATE = Utiles.getParameter(req,
					"REQUEST_STATE_RECEPTION_DATE" + Utiles.esNulo(sufix));
			REQUEST_INTEGRATION_ID = Utiles.getParameterInt(req,
					"REQUEST_INTEGRATION_ID" + Utiles.esNulo(sufix), 0);
			CSP_STATUS_ID = Utiles.getParameterInt(req, "CSP_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
			CSP_MESSAGE = Utiles.getParameter(req,
					"CSP_MESSAGE" + Utiles.esNulo(sufix));
			WMS_STATUS_ID = Utiles.getParameterInt(req, "WMS_STATUS_ID"
					+ Utiles.esNulo(sufix), 0);
			WMS_MESSAGE = Utiles.getParameter(req,
					"WMS_MESSAGE" + Utiles.esNulo(sufix));
			MC_STATUS_ID = Utiles.getParameterInt(req,
					"MC_STATUS_ID" + Utiles.esNulo(sufix), 0);
			MC_MESSAGE = Utiles.getParameter(req,
					"MC_MESSAGE" + Utiles.esNulo(sufix));
			INTEGRATION_STATE_FILENAME = Utiles.getParameter(req,
					"INTEGRATION_STATE_FILENAME" + Utiles.esNulo(sufix));
			INTEGRATION_FILE_PATH = Utiles.getParameter(req,
					"INTEGRATION_FILE_PATH" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
