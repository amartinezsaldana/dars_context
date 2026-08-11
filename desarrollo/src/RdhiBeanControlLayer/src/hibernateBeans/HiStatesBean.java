// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class HiStatesBean {

	private int HI_STATE_ID;
	private String HI_STATE_SHOW;
	private String HI_STATE_DESC;
	private String HI1_STATE_SHOW;

	public HiStatesBean() {
	}

	public HiStatesBean(int HI_STATE_ID, String HI_STATE_SHOW) {
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public HiStatesBean(int HI_STATE_ID, String HI_STATE_SHOW,
			String HI_STATE_DESC, String HI1_STATE_SHOW) {
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
		this.HI_STATE_DESC = HI_STATE_DESC;
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public int getHI_STATE_ID() {
		return HI_STATE_ID;

	}

	public void setHI_STATE_ID(int HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public String getHI_STATE_SHOW() {
		return Utiles.esNulo(HI_STATE_SHOW);

	}

	public void setHI_STATE_SHOW(String HI_STATE_SHOW) {
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public String getHI_STATE_DESC() {
		return Utiles.esNulo(HI_STATE_DESC);

	}

	public void setHI_STATE_DESC(String HI_STATE_DESC) {
		this.HI_STATE_DESC = HI_STATE_DESC;
	}

	public String getHI1_STATE_SHOW() {
		return Utiles.esNulo(HI1_STATE_SHOW);

	}

	public void setHI1_STATE_SHOW(String HI1_STATE_SHOW) {
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public boolean compare(HiStatesBean Object) throws Exception {
		if (this.getHI_STATE_ID() != Object.getHI_STATE_ID()) {
			return false;
		}
		if (!this.getHI_STATE_SHOW().equals(Object.getHI_STATE_SHOW())) {
			return false;
		}
		if (!this.getHI_STATE_DESC().equals(Object.getHI_STATE_DESC())) {
			return false;
		}
		if (!this.getHI1_STATE_SHOW().equals(Object.getHI1_STATE_SHOW())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI_STATE_ID = Utiles.getParameterInt(req,
					"HI_STATE_ID" + Utiles.esNulo(sufix), 0);
			HI_STATE_SHOW = Utiles.getParameter(req,
					"HI_STATE_SHOW" + Utiles.esNulo(sufix));
			HI_STATE_DESC = Utiles.getParameter(req,
					"HI_STATE_DESC" + Utiles.esNulo(sufix));
			HI1_STATE_SHOW = Utiles.getParameter(req,
					"HI1_STATE_SHOW" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
