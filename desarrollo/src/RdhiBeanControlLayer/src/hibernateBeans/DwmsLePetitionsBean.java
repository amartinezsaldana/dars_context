// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class DwmsLePetitionsBean {

	private int LEP_ID;
	private int LEP_LE_PK_ID;
	private int LEP_SENT_REQUEST_PK_ID;

	public DwmsLePetitionsBean() {
	}

	public DwmsLePetitionsBean(int LEP_ID, int LEP_LE_PK_ID,
			int LEP_SENT_REQUEST_PK_ID) {
		this.LEP_ID = LEP_ID;
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public int getLEP_ID() {
		return LEP_ID;

	}

	public void setLEP_ID(int LEP_ID) {
		this.LEP_ID = LEP_ID;
	}

	public int getLEP_LE_PK_ID() {
		return LEP_LE_PK_ID;

	}

	public void setLEP_LE_PK_ID(int LEP_LE_PK_ID) {
		this.LEP_LE_PK_ID = LEP_LE_PK_ID;
	}

	public int getLEP_SENT_REQUEST_PK_ID() {
		return LEP_SENT_REQUEST_PK_ID;

	}

	public void setLEP_SENT_REQUEST_PK_ID(int LEP_SENT_REQUEST_PK_ID) {
		this.LEP_SENT_REQUEST_PK_ID = LEP_SENT_REQUEST_PK_ID;
	}

	public boolean compare(DwmsLePetitionsBean Object) throws Exception {
		if (this.getLEP_ID() != Object.getLEP_ID()) {
			return false;
		}
		if (this.getLEP_LE_PK_ID() != Object.getLEP_LE_PK_ID()) {
			return false;
		}
		if (this.getLEP_SENT_REQUEST_PK_ID() != Object
				.getLEP_SENT_REQUEST_PK_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			LEP_ID = Utiles.getParameterInt(req,
					"LEP_ID" + Utiles.esNulo(sufix), 0);
			LEP_LE_PK_ID = Utiles.getParameterInt(req,
					"LEP_LE_PK_ID" + Utiles.esNulo(sufix), 0);
			LEP_SENT_REQUEST_PK_ID = Utiles.getParameterInt(req,
					"LEP_SENT_REQUEST_PK_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
