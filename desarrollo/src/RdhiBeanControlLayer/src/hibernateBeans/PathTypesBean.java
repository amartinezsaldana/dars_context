// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class PathTypesBean {

	private int PATH_TYPE_ID;
	private String DESCRIPTION;

	public PathTypesBean() {
	}

	public PathTypesBean(int PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public PathTypesBean(int PATH_TYPE_ID, String DESCRIPTION) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
		this.DESCRIPTION = DESCRIPTION;
	}

	public int getPATH_TYPE_ID() {
		return PATH_TYPE_ID;

	}

	public void setPATH_TYPE_ID(int PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);

	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public boolean compare(PathTypesBean Object) throws Exception {
		if (this.getPATH_TYPE_ID() != Object.getPATH_TYPE_ID()) {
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
			PATH_TYPE_ID = Utiles.getParameterInt(req,
					"PATH_TYPE_ID" + Utiles.esNulo(sufix), 0);
			DESCRIPTION = Utiles.getParameter(req,
					"DESCRIPTION" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
