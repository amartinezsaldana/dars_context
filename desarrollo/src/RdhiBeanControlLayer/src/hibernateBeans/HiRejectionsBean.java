// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class HiRejectionsBean {

	private int REJECTION_ID;
	private String REJECTION_CAUSE;
	private int HI_REQUEST_ID;
	private String HI_USER_NAME;
	private String CREATION_DATE;
	private int MODULE_ID;

	public HiRejectionsBean() {
	}

	public HiRejectionsBean(int REJECTION_ID, String REJECTION_CAUSE,
			int HI_REQUEST_ID) {
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public HiRejectionsBean(int REJECTION_ID, String REJECTION_CAUSE,
			int HI_REQUEST_ID, String HI_USER_NAME, String CREATION_DATE,
			int MODULE_ID) {
		this.REJECTION_ID = REJECTION_ID;
		this.REJECTION_CAUSE = REJECTION_CAUSE;
		this.HI_REQUEST_ID = HI_REQUEST_ID;
		this.HI_USER_NAME = HI_USER_NAME;
		this.CREATION_DATE = CREATION_DATE;
		this.MODULE_ID = MODULE_ID;
	}

	public int getREJECTION_ID() {
		return REJECTION_ID;

	}

	public void setREJECTION_ID(int REJECTION_ID) {
		this.REJECTION_ID = REJECTION_ID;
	}

	public String getREJECTION_CAUSE() {
		return Utiles.esNulo(REJECTION_CAUSE);

	}

	public void setREJECTION_CAUSE(String REJECTION_CAUSE) {
		this.REJECTION_CAUSE = REJECTION_CAUSE;
	}

	public int getHI_REQUEST_ID() {
		return HI_REQUEST_ID;

	}

	public void setHI_REQUEST_ID(int HI_REQUEST_ID) {
		this.HI_REQUEST_ID = HI_REQUEST_ID;
	}

	public String getHI_USER_NAME() {
		return Utiles.esNulo(HI_USER_NAME);

	}

	public void setHI_USER_NAME(String HI_USER_NAME) {
		this.HI_USER_NAME = HI_USER_NAME;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);

	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public boolean compare(HiRejectionsBean Object) throws Exception {
		if (this.getREJECTION_ID() != Object.getREJECTION_ID()) {
			return false;
		}
		if (!this.getREJECTION_CAUSE().equals(Object.getREJECTION_CAUSE())) {
			return false;
		}
		if (this.getHI_REQUEST_ID() != Object.getHI_REQUEST_ID()) {
			return false;
		}
		if (!this.getHI_USER_NAME().equals(Object.getHI_USER_NAME())) {
			return false;
		}
		if (!this.getCREATION_DATE().equals(Object.getCREATION_DATE())) {
			return false;
		}
		if (this.getMODULE_ID() != Object.getMODULE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			REJECTION_ID = Utiles.getParameterInt(req,
					"REJECTION_ID" + Utiles.esNulo(sufix), 0);
			REJECTION_CAUSE = Utiles.getParameter(req, "REJECTION_CAUSE"
					+ Utiles.esNulo(sufix));
			HI_REQUEST_ID = Utiles.getParameterInt(req, "HI_REQUEST_ID"
					+ Utiles.esNulo(sufix), 0);
			HI_USER_NAME = Utiles.getParameter(req,
					"HI_USER_NAME" + Utiles.esNulo(sufix));
			CREATION_DATE = Utiles.getParameter(req,
					"CREATION_DATE" + Utiles.esNulo(sufix));
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
