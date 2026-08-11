// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class PrealtaDoctextTitleBean {

	private int PREALTA_TITLE_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String DOC_TEXT_TITLE;

	public PrealtaDoctextTitleBean() {
	}

	public PrealtaDoctextTitleBean(int PREALTA_TITLE_ID,
			int INPUT_FIELD_TYPE_ID, String DOC_TEXT_TITLE) {
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public int getPREALTA_TITLE_ID() {
		return PREALTA_TITLE_ID;

	}

	public void setPREALTA_TITLE_ID(int PREALTA_TITLE_ID) {
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getDOC_TEXT_TITLE() {
		return Utiles.esNulo(DOC_TEXT_TITLE);

	}

	public void setDOC_TEXT_TITLE(String DOC_TEXT_TITLE) {
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public boolean compare(PrealtaDoctextTitleBean Object) throws Exception {
		if (this.getPREALTA_TITLE_ID() != Object.getPREALTA_TITLE_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getDOC_TEXT_TITLE().equals(Object.getDOC_TEXT_TITLE())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			PREALTA_TITLE_ID = Utiles.getParameterInt(req, "PREALTA_TITLE_ID"
					+ Utiles.esNulo(sufix), 0);
			INPUT_FIELD_TYPE_ID = Utiles.getParameterInt(req,
					"INPUT_FIELD_TYPE_ID" + Utiles.esNulo(sufix), 0);
			DOC_TEXT_TITLE = Utiles.getParameter(req,
					"DOC_TEXT_TITLE" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
