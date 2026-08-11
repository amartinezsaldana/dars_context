// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class FlowStatesBean {

	private int FLOW_STATE_ID;
	private String FLOW_STATE_SHOW;
	private String FLOW_STATE_DESC;

	public FlowStatesBean() {
	}

	public FlowStatesBean(int FLOW_STATE_ID, String FLOW_STATE_SHOW) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public FlowStatesBean(int FLOW_STATE_ID, String FLOW_STATE_SHOW,
			String FLOW_STATE_DESC) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
		this.FLOW_STATE_DESC = FLOW_STATE_DESC;
	}

	public int getFLOW_STATE_ID() {
		return FLOW_STATE_ID;

	}

	public void setFLOW_STATE_ID(int FLOW_STATE_ID) {
		this.FLOW_STATE_ID = FLOW_STATE_ID;
	}

	public String getFLOW_STATE_SHOW() {
		return Utiles.esNulo(FLOW_STATE_SHOW);

	}

	public void setFLOW_STATE_SHOW(String FLOW_STATE_SHOW) {
		this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
	}

	public String getFLOW_STATE_DESC() {
		return Utiles.esNulo(FLOW_STATE_DESC);

	}

	public void setFLOW_STATE_DESC(String FLOW_STATE_DESC) {
		this.FLOW_STATE_DESC = FLOW_STATE_DESC;
	}

	public boolean compare(FlowStatesBean Object) throws Exception {
		if (this.getFLOW_STATE_ID() != Object.getFLOW_STATE_ID()) {
			return false;
		}
		if (!this.getFLOW_STATE_SHOW().equals(Object.getFLOW_STATE_SHOW())) {
			return false;
		}
		if (!this.getFLOW_STATE_DESC().equals(Object.getFLOW_STATE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			FLOW_STATE_ID = Utiles.getParameterInt(req, "FLOW_STATE_ID"
					+ Utiles.esNulo(sufix), 0);
			FLOW_STATE_SHOW = Utiles.getParameter(req, "FLOW_STATE_SHOW"
					+ Utiles.esNulo(sufix));
			FLOW_STATE_DESC = Utiles.getParameter(req, "FLOW_STATE_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
