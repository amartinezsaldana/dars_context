// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncCommentTypesBean {

	private int COM_TYPE_PK_ID;
	private String COM_TYPE_DESC;
	private String COM_TYPE_SHOW;

	public IncCommentTypesBean() {
	}

	public IncCommentTypesBean(int COM_TYPE_PK_ID) {
		this.COM_TYPE_PK_ID = COM_TYPE_PK_ID;
	}

	public IncCommentTypesBean(int COM_TYPE_PK_ID, String COM_TYPE_DESC,
			String COM_TYPE_SHOW) {
		this.COM_TYPE_PK_ID = COM_TYPE_PK_ID;
		this.COM_TYPE_DESC = COM_TYPE_DESC;
		this.COM_TYPE_SHOW = COM_TYPE_SHOW;
	}

	public int getCOM_TYPE_PK_ID() {
		return COM_TYPE_PK_ID;

	}

	public void setCOM_TYPE_PK_ID(int COM_TYPE_PK_ID) {
		this.COM_TYPE_PK_ID = COM_TYPE_PK_ID;
	}

	public String getCOM_TYPE_DESC() {
		return Utiles.esNulo(COM_TYPE_DESC);

	}

	public void setCOM_TYPE_DESC(String COM_TYPE_DESC) {
		this.COM_TYPE_DESC = COM_TYPE_DESC;
	}

	public String getCOM_TYPE_SHOW() {
		return Utiles.esNulo(COM_TYPE_SHOW);

	}

	public void setCOM_TYPE_SHOW(String COM_TYPE_SHOW) {
		this.COM_TYPE_SHOW = COM_TYPE_SHOW;
	}

	public boolean compare(IncCommentTypesBean Object) throws Exception {
		if (this.getCOM_TYPE_PK_ID() != Object.getCOM_TYPE_PK_ID()) {
			return false;
		}
		if (!this.getCOM_TYPE_DESC().equals(Object.getCOM_TYPE_DESC())) {
			return false;
		}
		if (!this.getCOM_TYPE_SHOW().equals(Object.getCOM_TYPE_SHOW())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			COM_TYPE_PK_ID = Utiles.getParameterInt(req, "COM_TYPE_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			COM_TYPE_DESC = Utiles.getParameter(req,
					"COM_TYPE_DESC" + Utiles.esNulo(sufix));
			COM_TYPE_SHOW = Utiles.getParameter(req,
					"COM_TYPE_SHOW" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
