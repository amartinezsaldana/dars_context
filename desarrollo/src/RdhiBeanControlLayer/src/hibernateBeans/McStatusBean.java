// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class McStatusBean {

	private int MC_STATUS_ID;
	private String MC_STATUS_VALUE;
	private String MC_STATUS_SHOW;
	private String MC_STATUS_DESC;

	public McStatusBean() {
	}

	public McStatusBean(int MC_STATUS_ID, String MC_STATUS_VALUE,
			String MC_STATUS_SHOW) {
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public McStatusBean(int MC_STATUS_ID, String MC_STATUS_VALUE,
			String MC_STATUS_SHOW, String MC_STATUS_DESC) {
		this.MC_STATUS_ID = MC_STATUS_ID;
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public int getMC_STATUS_ID() {
		return MC_STATUS_ID;

	}

	public void setMC_STATUS_ID(int MC_STATUS_ID) {
		this.MC_STATUS_ID = MC_STATUS_ID;
	}

	public String getMC_STATUS_VALUE() {
		return Utiles.esNulo(MC_STATUS_VALUE);

	}

	public void setMC_STATUS_VALUE(String MC_STATUS_VALUE) {
		this.MC_STATUS_VALUE = MC_STATUS_VALUE;
	}

	public String getMC_STATUS_SHOW() {
		return Utiles.esNulo(MC_STATUS_SHOW);

	}

	public void setMC_STATUS_SHOW(String MC_STATUS_SHOW) {
		this.MC_STATUS_SHOW = MC_STATUS_SHOW;
	}

	public String getMC_STATUS_DESC() {
		return Utiles.esNulo(MC_STATUS_DESC);

	}

	public void setMC_STATUS_DESC(String MC_STATUS_DESC) {
		this.MC_STATUS_DESC = MC_STATUS_DESC;
	}

	public boolean compare(McStatusBean Object) throws Exception {
		if (this.getMC_STATUS_ID() != Object.getMC_STATUS_ID()) {
			return false;
		}
		if (!this.getMC_STATUS_VALUE().equals(Object.getMC_STATUS_VALUE())) {
			return false;
		}
		if (!this.getMC_STATUS_SHOW().equals(Object.getMC_STATUS_SHOW())) {
			return false;
		}
		if (!this.getMC_STATUS_DESC().equals(Object.getMC_STATUS_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			MC_STATUS_ID = Utiles.getParameterInt(req,
					"MC_STATUS_ID" + Utiles.esNulo(sufix), 0);
			MC_STATUS_VALUE = Utiles.getParameter(req, "MC_STATUS_VALUE"
					+ Utiles.esNulo(sufix));
			MC_STATUS_SHOW = Utiles.getParameter(req,
					"MC_STATUS_SHOW" + Utiles.esNulo(sufix));
			MC_STATUS_DESC = Utiles.getParameter(req,
					"MC_STATUS_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
