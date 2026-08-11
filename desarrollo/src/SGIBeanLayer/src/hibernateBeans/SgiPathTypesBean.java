// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class SgiPathTypesBean {

	private int SGI_PATH_TYPE_ID;
	private String DESCRIPTION;

	public SgiPathTypesBean() {
	}

	public SgiPathTypesBean(int SGI_PATH_TYPE_ID) {
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public SgiPathTypesBean(int SGI_PATH_TYPE_ID, String DESCRIPTION) {
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
		this.DESCRIPTION = DESCRIPTION;
	}

	public int getSGI_PATH_TYPE_ID() {
		return SGI_PATH_TYPE_ID;

	}

	public void setSGI_PATH_TYPE_ID(int SGI_PATH_TYPE_ID) {
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);

	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public boolean compare(SgiPathTypesBean Object) throws Exception {
		if (this.getSGI_PATH_TYPE_ID() != Object.getSGI_PATH_TYPE_ID()) {
			return false;
		}
		if (!this.getDESCRIPTION().equals(Object.getDESCRIPTION())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			SGI_PATH_TYPE_ID = Utiles.getParameterInt(req, "SGI_PATH_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			DESCRIPTION = Utiles.getParameter(req,
					"DESCRIPTION" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
