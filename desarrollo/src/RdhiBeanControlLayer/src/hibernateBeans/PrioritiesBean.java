// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class PrioritiesBean {

	private int PRIORITY_ID;
	private String PRIORITY_DESC;
	private String PRIORITY_CODE_XML;

	public PrioritiesBean() {
	}

	public PrioritiesBean(int PRIORITY_ID, String PRIORITY_DESC,
			String PRIORITY_CODE_XML) {
		this.PRIORITY_ID = PRIORITY_ID;
		this.PRIORITY_DESC = PRIORITY_DESC;
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public int getPRIORITY_ID() {
		return PRIORITY_ID;

	}

	public void setPRIORITY_ID(int PRIORITY_ID) {
		this.PRIORITY_ID = PRIORITY_ID;
	}

	public String getPRIORITY_DESC() {
		return Utiles.esNulo(PRIORITY_DESC);

	}

	public void setPRIORITY_DESC(String PRIORITY_DESC) {
		this.PRIORITY_DESC = PRIORITY_DESC;
	}

	public String getPRIORITY_CODE_XML() {
		return Utiles.esNulo(PRIORITY_CODE_XML);

	}

	public void setPRIORITY_CODE_XML(String PRIORITY_CODE_XML) {
		this.PRIORITY_CODE_XML = PRIORITY_CODE_XML;
	}

	public boolean compare(PrioritiesBean Object) throws Exception {
		if (this.getPRIORITY_ID() != Object.getPRIORITY_ID()) {
			return false;
		}
		if (!this.getPRIORITY_DESC().equals(Object.getPRIORITY_DESC())) {
			return false;
		}
		if (!this.getPRIORITY_CODE_XML().equals(Object.getPRIORITY_CODE_XML())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PRIORITY_ID = Utiles.getParameterInt(req,
					"PRIORITY_ID" + Utiles.esNulo(sufix), 0);
			PRIORITY_DESC = Utiles.getParameter(req,
					"PRIORITY_DESC" + Utiles.esNulo(sufix));
			PRIORITY_CODE_XML = Utiles.getParameter(req, "PRIORITY_CODE_XML"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
