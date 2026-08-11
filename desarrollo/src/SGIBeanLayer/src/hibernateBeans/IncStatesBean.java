// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncStatesBean {

	private int STATE_PK_ID;
	private String STATE_DESC;
	private String STATE_SHOW;

	public IncStatesBean() {
	}

	public IncStatesBean(int STATE_PK_ID, String STATE_DESC, String STATE_SHOW) {
		this.STATE_PK_ID = STATE_PK_ID;
		this.STATE_DESC = STATE_DESC;
		this.STATE_SHOW = STATE_SHOW;
	}

	public int getSTATE_PK_ID() {
		return STATE_PK_ID;

	}

	public void setSTATE_PK_ID(int STATE_PK_ID) {
		this.STATE_PK_ID = STATE_PK_ID;
	}

	public String getSTATE_DESC() {
		return Utiles.esNulo(STATE_DESC);

	}

	public void setSTATE_DESC(String STATE_DESC) {
		this.STATE_DESC = STATE_DESC;
	}

	public String getSTATE_SHOW() {
		return Utiles.esNulo(STATE_SHOW);

	}

	public void setSTATE_SHOW(String STATE_SHOW) {
		this.STATE_SHOW = STATE_SHOW;
	}

	public boolean compare(IncStatesBean Object) throws Exception {
		if (this.getSTATE_PK_ID() != Object.getSTATE_PK_ID()) {
			return false;
		}
		if (!this.getSTATE_DESC().equals(Object.getSTATE_DESC())) {
			return false;
		}
		if (!this.getSTATE_SHOW().equals(Object.getSTATE_SHOW())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			STATE_PK_ID = Utiles.getParameterInt(req,
					"STATE_PK_ID" + Utiles.esNulo(sufix), 0);
			STATE_DESC = Utiles.getParameter(req,
					"STATE_DESC" + Utiles.esNulo(sufix));
			STATE_SHOW = Utiles.getParameter(req,
					"STATE_SHOW" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
