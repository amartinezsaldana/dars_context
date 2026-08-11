// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1RequestTypeBean {

	private int HI1_REQUEST_TYPE_ID;
	private String HI1_REQUEST_TYPE_NAME;
	private int HI1_REQUEST_TYPE_ENABLE;

	public Hi1RequestTypeBean() {
	}

	public Hi1RequestTypeBean(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public Hi1RequestTypeBean(int HI1_REQUEST_TYPE_ID,
			String HI1_REQUEST_TYPE_NAME, int HI1_REQUEST_TYPE_ENABLE) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
		this.HI1_REQUEST_TYPE_NAME = HI1_REQUEST_TYPE_NAME;
		this.HI1_REQUEST_TYPE_ENABLE = HI1_REQUEST_TYPE_ENABLE;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;

	}

	public void setHI1_REQUEST_TYPE_ID(int HI1_REQUEST_TYPE_ID) {
		this.HI1_REQUEST_TYPE_ID = HI1_REQUEST_TYPE_ID;
	}

	public String getHI1_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(HI1_REQUEST_TYPE_NAME);

	}

	public void setHI1_REQUEST_TYPE_NAME(String HI1_REQUEST_TYPE_NAME) {
		this.HI1_REQUEST_TYPE_NAME = HI1_REQUEST_TYPE_NAME;
	}

	public int getHI1_REQUEST_TYPE_ENABLE() {
		return HI1_REQUEST_TYPE_ENABLE;

	}

	public void setHI1_REQUEST_TYPE_ENABLE(int HI1_REQUEST_TYPE_ENABLE) {
		this.HI1_REQUEST_TYPE_ENABLE = HI1_REQUEST_TYPE_ENABLE;
	}

	public boolean compare(Hi1RequestTypeBean Object) throws Exception {
		if (this.getHI1_REQUEST_TYPE_ID() != Object.getHI1_REQUEST_TYPE_ID()) {
			return false;
		}
		if (!this.getHI1_REQUEST_TYPE_NAME().equals(
				Object.getHI1_REQUEST_TYPE_NAME())) {
			return false;
		}
		if (this.getHI1_REQUEST_TYPE_ENABLE() != Object
				.getHI1_REQUEST_TYPE_ENABLE()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_REQUEST_TYPE_ID = Utiles.getParameterInt(req,
					"HI1_REQUEST_TYPE_ID" + Utiles.esNulo(sufix), 0);
			HI1_REQUEST_TYPE_NAME = Utiles.getParameter(req,
					"HI1_REQUEST_TYPE_NAME" + Utiles.esNulo(sufix));
			HI1_REQUEST_TYPE_ENABLE = Utiles.getParameterInt(req,
					"HI1_REQUEST_TYPE_ENABLE" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
