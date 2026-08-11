// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class WarrantStatesBean {

	private int WARRANT_STATE_ID;
	private String WARRANT_STATE_NAME;
	private String WARRANT_STATE_DESC;

	public WarrantStatesBean() {
	}

	public WarrantStatesBean(int WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public WarrantStatesBean(int WARRANT_STATE_ID, String WARRANT_STATE_NAME,
			String WARRANT_STATE_DESC) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
		this.WARRANT_STATE_NAME = WARRANT_STATE_NAME;
		this.WARRANT_STATE_DESC = WARRANT_STATE_DESC;
	}

	public int getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;

	}

	public void setWARRANT_STATE_ID(int WARRANT_STATE_ID) {
		this.WARRANT_STATE_ID = WARRANT_STATE_ID;
	}

	public String getWARRANT_STATE_NAME() {
		return Utiles.esNulo(WARRANT_STATE_NAME);

	}

	public void setWARRANT_STATE_NAME(String WARRANT_STATE_NAME) {
		this.WARRANT_STATE_NAME = WARRANT_STATE_NAME;
	}

	public String getWARRANT_STATE_DESC() {
		return Utiles.esNulo(WARRANT_STATE_DESC);

	}

	public void setWARRANT_STATE_DESC(String WARRANT_STATE_DESC) {
		this.WARRANT_STATE_DESC = WARRANT_STATE_DESC;
	}

	public boolean compare(WarrantStatesBean Object) throws Exception {
		if (this.getWARRANT_STATE_ID() != Object.getWARRANT_STATE_ID()) {
			return false;
		}
		if (!this.getWARRANT_STATE_NAME()
				.equals(Object.getWARRANT_STATE_NAME())) {
			return false;
		}
		if (!this.getWARRANT_STATE_DESC()
				.equals(Object.getWARRANT_STATE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			WARRANT_STATE_ID = Utiles.getParameterInt(req, "WARRANT_STATE_ID"
					+ Utiles.esNulo(sufix), 0);
			WARRANT_STATE_NAME = Utiles.getParameter(req, "WARRANT_STATE_NAME"
					+ Utiles.esNulo(sufix));
			WARRANT_STATE_DESC = Utiles.getParameter(req, "WARRANT_STATE_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
