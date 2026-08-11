// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CourtTypesBean {

	private int COURT_TYPE_ID;
	private String COURT_TYPE_NAME;
	private String COURT_TYPE_CODE;

	public CourtTypesBean() {
	}

	public CourtTypesBean(int COURT_TYPE_ID, String COURT_TYPE_NAME) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public CourtTypesBean(int COURT_TYPE_ID, String COURT_TYPE_NAME,
			String COURT_TYPE_CODE) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
	}

	public int getCOURT_TYPE_ID() {
		return COURT_TYPE_ID;

	}

	public void setCOURT_TYPE_ID(int COURT_TYPE_ID) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
	}

	public String getCOURT_TYPE_NAME() {
		return Utiles.esNulo(COURT_TYPE_NAME);

	}

	public void setCOURT_TYPE_NAME(String COURT_TYPE_NAME) {
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public String getCOURT_TYPE_CODE() {
		return Utiles.esNulo(COURT_TYPE_CODE);

	}

	public void setCOURT_TYPE_CODE(String COURT_TYPE_CODE) {
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			COURT_TYPE_ID = Utiles.getParameterInt(req, "COURT_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			COURT_TYPE_NAME = Utiles.getParameter(req, "COURT_TYPE_NAME"
					+ Utiles.esNulo(sufix));
			COURT_TYPE_CODE = Utiles.getParameter(req, "COURT_TYPE_CODE"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
