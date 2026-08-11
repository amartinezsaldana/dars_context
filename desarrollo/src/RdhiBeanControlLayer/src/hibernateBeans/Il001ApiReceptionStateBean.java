// Generated 11-jun-2018 10:35:26 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Il001ApiReceptionStateBean {

	private int IL001_ID;
	private String IL001_STATE_DESC;

	public Il001ApiReceptionStateBean() {
	}

	public Il001ApiReceptionStateBean(int IL001_ID, String IL001_STATE_DESC) {
		this.IL001_ID = IL001_ID;
		this.IL001_STATE_DESC = IL001_STATE_DESC;
	}

	public int getIL001_ID() {
		return IL001_ID;

	}

	public void setIL001_ID(int IL001_ID) {
		this.IL001_ID = IL001_ID;
	}

	public String getIL001_STATE_DESC() {
		return Utiles.esNulo(IL001_STATE_DESC);

	}

	public void setIL001_STATE_DESC(String IL001_STATE_DESC) {
		this.IL001_STATE_DESC = IL001_STATE_DESC;
	}

	public boolean compare(Il001ApiReceptionStateBean Object) throws Exception {
		if (this.getIL001_ID() != Object.getIL001_ID()) {
			return false;
		}
		if (!this.getIL001_STATE_DESC().equals(Object.getIL001_STATE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			IL001_ID = Utiles.getParameterInt(req,
					"IL001_ID" + Utiles.esNulo(sufix), 0);
			IL001_STATE_DESC = Utiles.getParameter(req, "IL001_STATE_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
