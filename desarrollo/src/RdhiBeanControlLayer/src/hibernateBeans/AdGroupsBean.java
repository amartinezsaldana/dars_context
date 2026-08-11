// Generated 31-ene-2018 15:39:02 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AdGroupsBean {

	private int AD_GROUP_PK_ID;
	private String AD_OU_STR;
	private String COD_GRUPO_STR;

	public AdGroupsBean() {
	}

	public AdGroupsBean(int AD_GROUP_PK_ID, String AD_OU_STR,
			String COD_GRUPO_STR) {
		this.AD_GROUP_PK_ID = AD_GROUP_PK_ID;
		this.AD_OU_STR = AD_OU_STR;
		this.COD_GRUPO_STR = COD_GRUPO_STR;
	}

	public int getAD_GROUP_PK_ID() {
		return AD_GROUP_PK_ID;

	}

	public void setAD_GROUP_PK_ID(int AD_GROUP_PK_ID) {
		this.AD_GROUP_PK_ID = AD_GROUP_PK_ID;
	}

	public String getAD_OU_STR() {
		return Utiles.esNulo(AD_OU_STR);

	}

	public void setAD_OU_STR(String AD_OU_STR) {
		this.AD_OU_STR = AD_OU_STR;
	}

	public String getCOD_GRUPO_STR() {
		return Utiles.esNulo(COD_GRUPO_STR);

	}

	public void setCOD_GRUPO_STR(String COD_GRUPO_STR) {
		this.COD_GRUPO_STR = COD_GRUPO_STR;
	}

	public boolean compare(AdGroupsBean Object) throws Exception {
		if (this.getAD_GROUP_PK_ID() != Object.getAD_GROUP_PK_ID()) {
			return false;
		}
		if (!this.getAD_OU_STR().equals(Object.getAD_OU_STR())) {
			return false;
		}
		if (!this.getCOD_GRUPO_STR().equals(Object.getCOD_GRUPO_STR())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AD_GROUP_PK_ID = Utiles.getParameterInt(req, "AD_GROUP_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			AD_OU_STR = Utiles.getParameter(req,
					"AD_OU_STR" + Utiles.esNulo(sufix));
			COD_GRUPO_STR = Utiles.getParameter(req,
					"COD_GRUPO_STR" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
