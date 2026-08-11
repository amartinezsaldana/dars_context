// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class ReceptionMcSourcesBean {

	private int RECEPTION_MC_SOURCE_ID;
	private int INT_DEST_SYSTEM_ID;
	private int INT_DEST_SYSTEM_PATH_CD;
	private int INT_DEST_SYSTEM_PATH_ILC;

	public ReceptionMcSourcesBean() {
	}

	public ReceptionMcSourcesBean(int RECEPTION_MC_SOURCE_ID) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public ReceptionMcSourcesBean(int RECEPTION_MC_SOURCE_ID,
			int INT_DEST_SYSTEM_ID, int INT_DEST_SYSTEM_PATH_CD,
			int INT_DEST_SYSTEM_PATH_ILC) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public int getRECEPTION_MC_SOURCE_ID() {
		return RECEPTION_MC_SOURCE_ID;

	}

	public void setRECEPTION_MC_SOURCE_ID(int RECEPTION_MC_SOURCE_ID) {
		this.RECEPTION_MC_SOURCE_ID = RECEPTION_MC_SOURCE_ID;
	}

	public int getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;

	}

	public void setINT_DEST_SYSTEM_ID(int INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public int getINT_DEST_SYSTEM_PATH_CD() {
		return INT_DEST_SYSTEM_PATH_CD;

	}

	public void setINT_DEST_SYSTEM_PATH_CD(int INT_DEST_SYSTEM_PATH_CD) {
		this.INT_DEST_SYSTEM_PATH_CD = INT_DEST_SYSTEM_PATH_CD;
	}

	public int getINT_DEST_SYSTEM_PATH_ILC() {
		return INT_DEST_SYSTEM_PATH_ILC;

	}

	public void setINT_DEST_SYSTEM_PATH_ILC(int INT_DEST_SYSTEM_PATH_ILC) {
		this.INT_DEST_SYSTEM_PATH_ILC = INT_DEST_SYSTEM_PATH_ILC;
	}

	public boolean compare(ReceptionMcSourcesBean Object) throws Exception {
		if (this.getRECEPTION_MC_SOURCE_ID() != Object
				.getRECEPTION_MC_SOURCE_ID()) {
			return false;
		}
		if (this.getINT_DEST_SYSTEM_ID() != Object.getINT_DEST_SYSTEM_ID()) {
			return false;
		}
		if (this.getINT_DEST_SYSTEM_PATH_CD() != Object
				.getINT_DEST_SYSTEM_PATH_CD()) {
			return false;
		}
		if (this.getINT_DEST_SYSTEM_PATH_ILC() != Object
				.getINT_DEST_SYSTEM_PATH_ILC()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			RECEPTION_MC_SOURCE_ID = Utiles.getParameterInt(req,
					"RECEPTION_MC_SOURCE_ID" + Utiles.esNulo(sufix), 0);
			INT_DEST_SYSTEM_ID = Utiles.getParameterInt(req,
					"INT_DEST_SYSTEM_ID" + Utiles.esNulo(sufix), 0);
			INT_DEST_SYSTEM_PATH_CD = Utiles.getParameterInt(req,
					"INT_DEST_SYSTEM_PATH_CD" + Utiles.esNulo(sufix), 0);
			INT_DEST_SYSTEM_PATH_ILC = Utiles.getParameterInt(req,
					"INT_DEST_SYSTEM_PATH_ILC" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
