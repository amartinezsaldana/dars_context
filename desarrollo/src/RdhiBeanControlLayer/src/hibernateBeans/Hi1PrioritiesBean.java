// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1PrioritiesBean {

	private int HI1_PRIORITY_ID;
	private String HI1_PRIORITY_DESC;

	public Hi1PrioritiesBean() {
	}

	public Hi1PrioritiesBean(int HI1_PRIORITY_ID) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
	}

	public Hi1PrioritiesBean(int HI1_PRIORITY_ID, String HI1_PRIORITY_DESC) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
		this.HI1_PRIORITY_DESC = HI1_PRIORITY_DESC;
	}

	public int getHI1_PRIORITY_ID() {
		return HI1_PRIORITY_ID;

	}

	public void setHI1_PRIORITY_ID(int HI1_PRIORITY_ID) {
		this.HI1_PRIORITY_ID = HI1_PRIORITY_ID;
	}

	public String getHI1_PRIORITY_DESC() {
		return Utiles.esNulo(HI1_PRIORITY_DESC);

	}

	public void setHI1_PRIORITY_DESC(String HI1_PRIORITY_DESC) {
		this.HI1_PRIORITY_DESC = HI1_PRIORITY_DESC;
	}

	public boolean compare(Hi1PrioritiesBean Object) throws Exception {
		if (this.getHI1_PRIORITY_ID() != Object.getHI1_PRIORITY_ID()) {
			return false;
		}
		if (!this.getHI1_PRIORITY_DESC().equals(Object.getHI1_PRIORITY_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_PRIORITY_ID = Utiles.getParameterInt(req, "HI1_PRIORITY_ID"
					+ Utiles.esNulo(sufix), 0);
			HI1_PRIORITY_DESC = Utiles.getParameter(req, "HI1_PRIORITY_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
