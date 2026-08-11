// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncAttachmentTypesBean {

	private int ATTACH_TYPE_PK_ID;
	private String ATTACH_TYPE_DESC;
	private String ATTACH_TYPE_SHOW;

	public IncAttachmentTypesBean() {
	}

	public IncAttachmentTypesBean(int ATTACH_TYPE_PK_ID) {
		this.ATTACH_TYPE_PK_ID = ATTACH_TYPE_PK_ID;
	}

	public IncAttachmentTypesBean(int ATTACH_TYPE_PK_ID,
			String ATTACH_TYPE_DESC, String ATTACH_TYPE_SHOW) {
		this.ATTACH_TYPE_PK_ID = ATTACH_TYPE_PK_ID;
		this.ATTACH_TYPE_DESC = ATTACH_TYPE_DESC;
		this.ATTACH_TYPE_SHOW = ATTACH_TYPE_SHOW;
	}

	public int getATTACH_TYPE_PK_ID() {
		return ATTACH_TYPE_PK_ID;

	}

	public void setATTACH_TYPE_PK_ID(int ATTACH_TYPE_PK_ID) {
		this.ATTACH_TYPE_PK_ID = ATTACH_TYPE_PK_ID;
	}

	public String getATTACH_TYPE_DESC() {
		return Utiles.esNulo(ATTACH_TYPE_DESC);

	}

	public void setATTACH_TYPE_DESC(String ATTACH_TYPE_DESC) {
		this.ATTACH_TYPE_DESC = ATTACH_TYPE_DESC;
	}

	public String getATTACH_TYPE_SHOW() {
		return Utiles.esNulo(ATTACH_TYPE_SHOW);

	}

	public void setATTACH_TYPE_SHOW(String ATTACH_TYPE_SHOW) {
		this.ATTACH_TYPE_SHOW = ATTACH_TYPE_SHOW;
	}

	public boolean compare(IncAttachmentTypesBean Object) throws Exception {
		if (this.getATTACH_TYPE_PK_ID() != Object.getATTACH_TYPE_PK_ID()) {
			return false;
		}
		if (!this.getATTACH_TYPE_DESC().equals(Object.getATTACH_TYPE_DESC())) {
			return false;
		}
		if (!this.getATTACH_TYPE_SHOW().equals(Object.getATTACH_TYPE_SHOW())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			ATTACH_TYPE_PK_ID = Utiles.getParameterInt(req, "ATTACH_TYPE_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			ATTACH_TYPE_DESC = Utiles.getParameter(req, "ATTACH_TYPE_DESC"
					+ Utiles.esNulo(sufix));
			ATTACH_TYPE_SHOW = Utiles.getParameter(req, "ATTACH_TYPE_SHOW"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
