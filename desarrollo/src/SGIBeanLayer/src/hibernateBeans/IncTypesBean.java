// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncTypesBean {

	private int INC_TYPE_PK_ID;
	private String INC_TYPE_DESC;
	private String INC_TYPE_SHOW;
	private String INC_TYPE_ALIAS;
	private int INC_TYPE_VISIBLE;

	public IncTypesBean() {
	}

	public IncTypesBean(int INC_TYPE_PK_ID, String INC_TYPE_DESC,
			String INC_TYPE_SHOW, int INC_TYPE_VISIBLE) {
		this.INC_TYPE_PK_ID = INC_TYPE_PK_ID;
		this.INC_TYPE_DESC = INC_TYPE_DESC;
		this.INC_TYPE_SHOW = INC_TYPE_SHOW;
		this.INC_TYPE_VISIBLE = INC_TYPE_VISIBLE;
	}

	public IncTypesBean(int INC_TYPE_PK_ID, String INC_TYPE_DESC,
			String INC_TYPE_SHOW, String INC_TYPE_ALIAS, int INC_TYPE_VISIBLE) {
		this.INC_TYPE_PK_ID = INC_TYPE_PK_ID;
		this.INC_TYPE_DESC = INC_TYPE_DESC;
		this.INC_TYPE_SHOW = INC_TYPE_SHOW;
		this.INC_TYPE_ALIAS = INC_TYPE_ALIAS;
		this.INC_TYPE_VISIBLE = INC_TYPE_VISIBLE;
	}

	public int getINC_TYPE_PK_ID() {
		return INC_TYPE_PK_ID;

	}

	public void setINC_TYPE_PK_ID(int INC_TYPE_PK_ID) {
		this.INC_TYPE_PK_ID = INC_TYPE_PK_ID;
	}

	public String getINC_TYPE_DESC() {
		return Utiles.esNulo(INC_TYPE_DESC);

	}

	public void setINC_TYPE_DESC(String INC_TYPE_DESC) {
		this.INC_TYPE_DESC = INC_TYPE_DESC;
	}

	public String getINC_TYPE_SHOW() {
		return Utiles.esNulo(INC_TYPE_SHOW);

	}

	public void setINC_TYPE_SHOW(String INC_TYPE_SHOW) {
		this.INC_TYPE_SHOW = INC_TYPE_SHOW;
	}

	public String getINC_TYPE_ALIAS() {
		return Utiles.esNulo(INC_TYPE_ALIAS);

	}

	public void setINC_TYPE_ALIAS(String INC_TYPE_ALIAS) {
		this.INC_TYPE_ALIAS = INC_TYPE_ALIAS;
	}

	public int getINC_TYPE_VISIBLE() {
		return INC_TYPE_VISIBLE;

	}

	public void setINC_TYPE_VISIBLE(int INC_TYPE_VISIBLE) {
		this.INC_TYPE_VISIBLE = INC_TYPE_VISIBLE;
	}

	public boolean compare(IncTypesBean Object) throws Exception {
		if (this.getINC_TYPE_PK_ID() != Object.getINC_TYPE_PK_ID()) {
			return false;
		}
		if (!this.getINC_TYPE_DESC().equals(Object.getINC_TYPE_DESC())) {
			return false;
		}
		if (!this.getINC_TYPE_SHOW().equals(Object.getINC_TYPE_SHOW())) {
			return false;
		}
		if (!this.getINC_TYPE_ALIAS().equals(Object.getINC_TYPE_ALIAS())) {
			return false;
		}
		if (this.getINC_TYPE_VISIBLE() != Object.getINC_TYPE_VISIBLE()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INC_TYPE_PK_ID = Utiles.getParameterInt(req, "INC_TYPE_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			INC_TYPE_DESC = Utiles.getParameter(req,
					"INC_TYPE_DESC" + Utiles.esNulo(sufix));
			INC_TYPE_SHOW = Utiles.getParameter(req,
					"INC_TYPE_SHOW" + Utiles.esNulo(sufix));
			INC_TYPE_ALIAS = Utiles.getParameter(req,
					"INC_TYPE_ALIAS" + Utiles.esNulo(sufix));
			INC_TYPE_VISIBLE = Utiles.getParameterInt(req, "INC_TYPE_VISIBLE"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
