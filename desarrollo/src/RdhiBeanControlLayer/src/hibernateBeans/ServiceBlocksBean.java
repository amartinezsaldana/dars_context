// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ServiceBlocksBean {

	private int SB_ID;
	private String SERVICE_BLOCK_ID;
	private String SERVICE_BLOCK_VALUE;
	private String SERVICE_BLOCK_SHOW;
	private String SERVICE_BLOCK_DESC;
	private int SERVICE_ID;

	public ServiceBlocksBean() {
	}

	public ServiceBlocksBean(int SB_ID, String SERVICE_BLOCK_ID,
			String SERVICE_BLOCK_VALUE, String SERVICE_BLOCK_SHOW) {
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public ServiceBlocksBean(int SB_ID, String SERVICE_BLOCK_ID,
			String SERVICE_BLOCK_VALUE, String SERVICE_BLOCK_SHOW,
			String SERVICE_BLOCK_DESC, int SERVICE_ID) {
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
		this.SERVICE_ID = SERVICE_ID;
	}

	public int getSB_ID() {
		return SB_ID;

	}

	public void setSB_ID(int SB_ID) {
		this.SB_ID = SB_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);

	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public String getSERVICE_BLOCK_VALUE() {
		return Utiles.esNulo(SERVICE_BLOCK_VALUE);

	}

	public void setSERVICE_BLOCK_VALUE(String SERVICE_BLOCK_VALUE) {
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
	}

	public String getSERVICE_BLOCK_SHOW() {
		return Utiles.esNulo(SERVICE_BLOCK_SHOW);

	}

	public void setSERVICE_BLOCK_SHOW(String SERVICE_BLOCK_SHOW) {
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public String getSERVICE_BLOCK_DESC() {
		return Utiles.esNulo(SERVICE_BLOCK_DESC);

	}

	public void setSERVICE_BLOCK_DESC(String SERVICE_BLOCK_DESC) {
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;

	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public boolean compare(ServiceBlocksBean Object) throws Exception {
		if (this.getSB_ID() != Object.getSB_ID()) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_ID().equals(Object.getSERVICE_BLOCK_ID())) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_VALUE().equals(
				Object.getSERVICE_BLOCK_VALUE())) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_SHOW()
				.equals(Object.getSERVICE_BLOCK_SHOW())) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_DESC()
				.equals(Object.getSERVICE_BLOCK_DESC())) {
			return false;
		}
		if (this.getSERVICE_ID() != Object.getSERVICE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			SB_ID = Utiles.getParameterInt(req, "SB_ID" + Utiles.esNulo(sufix),
					0);
			SERVICE_BLOCK_ID = Utiles.getParameter(req, "SERVICE_BLOCK_ID"
					+ Utiles.esNulo(sufix));
			SERVICE_BLOCK_VALUE = Utiles.getParameter(req,
					"SERVICE_BLOCK_VALUE" + Utiles.esNulo(sufix));
			SERVICE_BLOCK_SHOW = Utiles.getParameter(req, "SERVICE_BLOCK_SHOW"
					+ Utiles.esNulo(sufix));
			SERVICE_BLOCK_DESC = Utiles.getParameter(req, "SERVICE_BLOCK_DESC"
					+ Utiles.esNulo(sufix));
			SERVICE_ID = Utiles.getParameterInt(req,
					"SERVICE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
