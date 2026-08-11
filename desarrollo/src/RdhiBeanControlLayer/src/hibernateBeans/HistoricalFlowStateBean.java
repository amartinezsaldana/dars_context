// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class HistoricalFlowStateBean {

	private int HISTORICAL_FLOW_STATE_ID;
	private int HI_REQUEST_ID;
	private int MODULE_ID;
	private String FILE_PATH;
	private String FILE_NAME;

	public HistoricalFlowStateBean() {
	}

	public HistoricalFlowStateBean(int HISTORICAL_FLOW_STATE_ID) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public HistoricalFlowStateBean(int HISTORICAL_FLOW_STATE_ID,
			int HI_REQUEST_ID, int MODULE_ID, String FILE_PATH, String FILE_NAME) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.MODULE_ID = MODULE_ID;
		this.FILE_PATH = FILE_PATH;
		this.FILE_NAME = FILE_NAME;
	}

	public int getHISTORICAL_FLOW_STATE_ID() {
		return HISTORICAL_FLOW_STATE_ID;

	}

	public void setHISTORICAL_FLOW_STATE_ID(int HISTORICAL_FLOW_STATE_ID) {
		this.HISTORICAL_FLOW_STATE_ID = HISTORICAL_FLOW_STATE_ID;
	}

	public int getHI_REQUEST_ID() {
		return HI_REQUEST_ID;

	}

	public void setHI_REQUEST_ID(int HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public String getFILE_PATH() {
		return Utiles.esNulo(FILE_PATH);

	}

	public void setFILE_PATH(String FILE_PATH) {
		this.FILE_PATH = FILE_PATH;
	}

	public String getFILE_NAME() {
		return Utiles.esNulo(FILE_NAME);

	}

	public void setFILE_NAME(String FILE_NAME) {
		this.FILE_NAME = FILE_NAME;
	}

	public boolean compare(HistoricalFlowStateBean Object) throws Exception {
		if (this.getHISTORICAL_FLOW_STATE_ID() != Object
				.getHISTORICAL_FLOW_STATE_ID()) {
			return false;
		}
		if (this.getHI_REQUEST_ID() != Object.getHI_REQUEST_ID()) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		if (!this.getFILE_PATH().equals(Object.getFILE_PATH())) {
			return false;
		}
		if (!this.getFILE_NAME().equals(Object.getFILE_NAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HISTORICAL_FLOW_STATE_ID = Utiles.getParameterInt(req,
					"HISTORICAL_FLOW_STATE_ID" + Utiles.esNulo(sufix), 0);
			HI_REQUEST_ID = Utiles.getParameterInt(req, "HI_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
			FILE_PATH = Utiles.getParameter(req,
					"FILE_PATH" + Utiles.esNulo(sufix));
			FILE_NAME = Utiles.getParameter(req,
					"FILE_NAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
