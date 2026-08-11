// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IntDestSystemsBean {

	private int INT_DEST_SYSTEM_ID;
	private String INT_MC_SYSTEM_PATH;
	private String INT_DEST_SYSTEM_DESC;

	public IntDestSystemsBean() {
	}

	public IntDestSystemsBean(int INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public IntDestSystemsBean(int INT_DEST_SYSTEM_ID,
			String INT_MC_SYSTEM_PATH, String INT_DEST_SYSTEM_DESC) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public int getINT_DEST_SYSTEM_ID() {
		return INT_DEST_SYSTEM_ID;

	}

	public void setINT_DEST_SYSTEM_ID(int INT_DEST_SYSTEM_ID) {
		this.INT_DEST_SYSTEM_ID = INT_DEST_SYSTEM_ID;
	}

	public String getINT_MC_SYSTEM_PATH() {
		return Utiles.esNulo(INT_MC_SYSTEM_PATH);

	}

	public void setINT_MC_SYSTEM_PATH(String INT_MC_SYSTEM_PATH) {
		this.INT_MC_SYSTEM_PATH = INT_MC_SYSTEM_PATH;
	}

	public String getINT_DEST_SYSTEM_DESC() {
		return Utiles.esNulo(INT_DEST_SYSTEM_DESC);

	}

	public void setINT_DEST_SYSTEM_DESC(String INT_DEST_SYSTEM_DESC) {
		this.INT_DEST_SYSTEM_DESC = INT_DEST_SYSTEM_DESC;
	}

	public boolean compare(IntDestSystemsBean Object) throws Exception {
		if (this.getINT_DEST_SYSTEM_ID() != Object.getINT_DEST_SYSTEM_ID()) {
			return false;
		}
		if (!this.getINT_MC_SYSTEM_PATH()
				.equals(Object.getINT_MC_SYSTEM_PATH())) {
			return false;
		}
		if (!this.getINT_DEST_SYSTEM_DESC().equals(
				Object.getINT_DEST_SYSTEM_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INT_DEST_SYSTEM_ID = Utiles.getParameterInt(req,
					"INT_DEST_SYSTEM_ID" + Utiles.esNulo(sufix), 0);
			INT_MC_SYSTEM_PATH = Utiles.getParameter(req, "INT_MC_SYSTEM_PATH"
					+ Utiles.esNulo(sufix));
			INT_DEST_SYSTEM_DESC = Utiles.getParameter(req,
					"INT_DEST_SYSTEM_DESC" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
