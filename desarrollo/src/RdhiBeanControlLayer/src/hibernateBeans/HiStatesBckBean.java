// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class HiStatesBckBean {

	private int HI_STATES_BCK_TMP_ID;
	private int PK_ID;
	private int HI_STATE_ID;
	private int MODULE_ID;

	public HiStatesBckBean() {
	}

	public HiStatesBckBean(int HI_STATES_BCK_TMP_ID, int PK_ID,
			int HI_STATE_ID, int MODULE_ID) {
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
		this.PK_ID = PK_ID;
		this.HI_STATE_ID = HI_STATE_ID;
		this.MODULE_ID = MODULE_ID;
	}

	public int getHI_STATES_BCK_TMP_ID() {
		return HI_STATES_BCK_TMP_ID;

	}

	public void setHI_STATES_BCK_TMP_ID(int HI_STATES_BCK_TMP_ID) {
		this.HI_STATES_BCK_TMP_ID = HI_STATES_BCK_TMP_ID;
	}

	public int getPK_ID() {
		return PK_ID;

	}

	public void setPK_ID(int PK_ID) {
		this.PK_ID = PK_ID;
	}

	public int getHI_STATE_ID() {
		return HI_STATE_ID;

	}

	public void setHI_STATE_ID(int HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public int getMODULE_ID() {
		return MODULE_ID;

	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public boolean compare(HiStatesBckBean Object) throws Exception {
		if (this.getHI_STATES_BCK_TMP_ID() != Object.getHI_STATES_BCK_TMP_ID()) {
			return false;
		}
		if (this.getPK_ID() != Object.getPK_ID()) {
			return false;
		}
		if (this.getHI_STATE_ID() != Object.getHI_STATE_ID()) {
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
			HI_STATES_BCK_TMP_ID = Utiles.getParameterInt(req,
					"HI_STATES_BCK_TMP_ID" + Utiles.esNulo(sufix), 0);
			PK_ID = Utiles.getParameterInt(req, "PK_ID" + Utiles.esNulo(sufix),
					0);
			HI_STATE_ID = Utiles.getParameterInt(req,
					"HI_STATE_ID" + Utiles.esNulo(sufix), 0);
			MODULE_ID = Utiles.getParameterInt(req,
					"MODULE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
