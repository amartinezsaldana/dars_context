// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class DwmsLegalEvidenceStateBean {

	private int LE_STATE_ID;
	private String LE_STATE_DESCRIPTION;

	public DwmsLegalEvidenceStateBean() {
	}

	public DwmsLegalEvidenceStateBean(int LE_STATE_ID,
			String LE_STATE_DESCRIPTION) {
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_STATE_DESCRIPTION = LE_STATE_DESCRIPTION;
	}

	public int getLE_STATE_ID() {
		return LE_STATE_ID;

	}

	public void setLE_STATE_ID(int LE_STATE_ID) {
		this.LE_STATE_ID = LE_STATE_ID;
	}

	public String getLE_STATE_DESCRIPTION() {
		return Utiles.esNulo(LE_STATE_DESCRIPTION);

	}

	public void setLE_STATE_DESCRIPTION(String LE_STATE_DESCRIPTION) {
		this.LE_STATE_DESCRIPTION = LE_STATE_DESCRIPTION;
	}

	public boolean compare(DwmsLegalEvidenceStateBean Object) throws Exception {
		if (this.getLE_STATE_ID() != Object.getLE_STATE_ID()) {
			return false;
		}
		if (!this.getLE_STATE_DESCRIPTION().equals(
				Object.getLE_STATE_DESCRIPTION())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			LE_STATE_ID = Utiles.getParameterInt(req,
					"LE_STATE_ID" + Utiles.esNulo(sufix), 0);
			LE_STATE_DESCRIPTION = Utiles.getParameter(req,
					"LE_STATE_DESCRIPTION" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
