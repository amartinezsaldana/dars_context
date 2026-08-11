// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1NetworkTypesBean {

	private int NETWORK_ID;
	private String NETWORK_DESC;
	private String NETWORK_SHOW;

	public Hi1NetworkTypesBean() {
	}

	public Hi1NetworkTypesBean(int NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public Hi1NetworkTypesBean(int NETWORK_ID, String NETWORK_DESC,
			String NETWORK_SHOW) {
		this.NETWORK_ID = NETWORK_ID;
		this.NETWORK_DESC = NETWORK_DESC;
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;

	}

	public void setNETWORK_ID(int NETWORK_ID) {
		this.NETWORK_ID = NETWORK_ID;
	}

	public String getNETWORK_DESC() {
		return Utiles.esNulo(NETWORK_DESC);

	}

	public void setNETWORK_DESC(String NETWORK_DESC) {
		this.NETWORK_DESC = NETWORK_DESC;
	}

	public String getNETWORK_SHOW() {
		return Utiles.esNulo(NETWORK_SHOW);

	}

	public void setNETWORK_SHOW(String NETWORK_SHOW) {
		this.NETWORK_SHOW = NETWORK_SHOW;
	}

	public boolean compare(Hi1NetworkTypesBean Object) throws Exception {
		if (this.getNETWORK_ID() != Object.getNETWORK_ID()) {
			return false;
		}
		if (!this.getNETWORK_DESC().equals(Object.getNETWORK_DESC())) {
			return false;
		}
		if (!this.getNETWORK_SHOW().equals(Object.getNETWORK_SHOW())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			NETWORK_ID = Utiles.getParameterInt(req,
					"NETWORK_ID" + Utiles.esNulo(sufix), 0);
			NETWORK_DESC = Utiles.getParameter(req,
					"NETWORK_DESC" + Utiles.esNulo(sufix));
			NETWORK_SHOW = Utiles.getParameter(req,
					"NETWORK_SHOW" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
