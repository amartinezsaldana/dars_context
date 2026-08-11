// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class WarrantRequestTypesBean {

	private int WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_REQUEST_TYPE_NAME;
	private String WARRANT_REQUEST_TYPE_DESC;

	public WarrantRequestTypesBean() {
	}

	public WarrantRequestTypesBean(int WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public WarrantRequestTypesBean(int WARRANT_REQUEST_TYPE_ID,
			String WARRANT_REQUEST_TYPE_NAME, String WARRANT_REQUEST_TYPE_DESC) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public int getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;

	}

	public void setWARRANT_REQUEST_TYPE_ID(int WARRANT_REQUEST_TYPE_ID) {
		this.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_NAME);

	}

	public void setWARRANT_REQUEST_TYPE_NAME(String WARRANT_REQUEST_TYPE_NAME) {
		this.WARRANT_REQUEST_TYPE_NAME = WARRANT_REQUEST_TYPE_NAME;
	}

	public String getWARRANT_REQUEST_TYPE_DESC() {
		return Utiles.esNulo(WARRANT_REQUEST_TYPE_DESC);

	}

	public void setWARRANT_REQUEST_TYPE_DESC(String WARRANT_REQUEST_TYPE_DESC) {
		this.WARRANT_REQUEST_TYPE_DESC = WARRANT_REQUEST_TYPE_DESC;
	}

	public boolean compare(WarrantRequestTypesBean Object) throws Exception {
		if (this.getWARRANT_REQUEST_TYPE_ID() != Object
				.getWARRANT_REQUEST_TYPE_ID()) {
			return false;
		}
		if (!this.getWARRANT_REQUEST_TYPE_NAME().equals(
				Object.getWARRANT_REQUEST_TYPE_NAME())) {
			return false;
		}
		if (!this.getWARRANT_REQUEST_TYPE_DESC().equals(
				Object.getWARRANT_REQUEST_TYPE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			WARRANT_REQUEST_TYPE_ID = Utiles.getParameterInt(req,
					"WARRANT_REQUEST_TYPE_ID" + Utiles.esNulo(sufix), 0);
			WARRANT_REQUEST_TYPE_NAME = Utiles.getParameter(req,
					"WARRANT_REQUEST_TYPE_NAME" + Utiles.esNulo(sufix));
			WARRANT_REQUEST_TYPE_DESC = Utiles.getParameter(req,
					"WARRANT_REQUEST_TYPE_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
