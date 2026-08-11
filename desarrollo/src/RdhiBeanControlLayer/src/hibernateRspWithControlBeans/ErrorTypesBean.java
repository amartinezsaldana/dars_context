// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ErrorTypesBean {

	private int ERROR_TYPE_ID;
	private String ERROR_CODE;
	private String ERROR_DESC;

	public ErrorTypesBean() {
	}

	public ErrorTypesBean(int ERROR_TYPE_ID, String ERROR_CODE,
			String ERROR_DESC) {
		this.ERROR_TYPE_ID = ERROR_TYPE_ID;
		this.ERROR_CODE = ERROR_CODE;
		this.ERROR_DESC = ERROR_DESC;
	}

	public int getERROR_TYPE_ID() {
		return ERROR_TYPE_ID;

	}

	public void setERROR_TYPE_ID(int ERROR_TYPE_ID) {
		this.ERROR_TYPE_ID = ERROR_TYPE_ID;
	}

	public String getERROR_CODE() {
		return Utiles.esNulo(ERROR_CODE);

	}

	public void setERROR_CODE(String ERROR_CODE) {
		this.ERROR_CODE = ERROR_CODE;
	}

	public String getERROR_DESC() {
		return Utiles.esNulo(ERROR_DESC);

	}

	public void setERROR_DESC(String ERROR_DESC) {
		this.ERROR_DESC = ERROR_DESC;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ERROR_TYPE_ID = Utiles.getParameterInt(req, "ERROR_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			ERROR_CODE = Utiles.getParameter(req,
					"ERROR_CODE" + Utiles.esNulo(sufix));
			ERROR_DESC = Utiles.getParameter(req,
					"ERROR_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
