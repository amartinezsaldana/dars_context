// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Hi1FileTypesBean {

	private int HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;

	public Hi1FileTypesBean() {
	}

	public Hi1FileTypesBean(int HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public Hi1FileTypesBean(int HI1_FILE_TYPE_ID, String HI1_FILE_TYPE_DESC) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
		this.HI1_FILE_TYPE_DESC = HI1_FILE_TYPE_DESC;
	}

	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;

	}

	public void setHI1_FILE_TYPE_ID(int HI1_FILE_TYPE_ID) {
		this.HI1_FILE_TYPE_ID = HI1_FILE_TYPE_ID;
	}

	public String getHI1_FILE_TYPE_DESC() {
		return Utiles.esNulo(HI1_FILE_TYPE_DESC);

	}

	public void setHI1_FILE_TYPE_DESC(String HI1_FILE_TYPE_DESC) {
		this.HI1_FILE_TYPE_DESC = HI1_FILE_TYPE_DESC;
	}

	public boolean compare(Hi1FileTypesBean Object) throws Exception {
		if (this.getHI1_FILE_TYPE_ID() != Object.getHI1_FILE_TYPE_ID()) {
			return false;
		}
		if (!this.getHI1_FILE_TYPE_DESC()
				.equals(Object.getHI1_FILE_TYPE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			HI1_FILE_TYPE_ID = Utiles.getParameterInt(req, "HI1_FILE_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			HI1_FILE_TYPE_DESC = Utiles.getParameter(req, "HI1_FILE_TYPE_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
