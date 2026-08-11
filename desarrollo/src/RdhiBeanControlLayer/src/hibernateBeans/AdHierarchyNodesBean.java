// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class AdHierarchyNodesBean {

	private int AD_H_NODE_PK_ID;
	private String AD_H_NODE_STR;
	private String COD_H_NODE_STR;

	public AdHierarchyNodesBean() {
	}

	public AdHierarchyNodesBean(int AD_H_NODE_PK_ID, String AD_H_NODE_STR,
			String COD_H_NODE_STR) {
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
		this.AD_H_NODE_STR = AD_H_NODE_STR;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public int getAD_H_NODE_PK_ID() {
		return AD_H_NODE_PK_ID;

	}

	public void setAD_H_NODE_PK_ID(int AD_H_NODE_PK_ID) {
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
	}

	public String getAD_H_NODE_STR() {
		return Utiles.esNulo(AD_H_NODE_STR);

	}

	public void setAD_H_NODE_STR(String AD_H_NODE_STR) {
		this.AD_H_NODE_STR = AD_H_NODE_STR;
	}

	public String getCOD_H_NODE_STR() {
		return Utiles.esNulo(COD_H_NODE_STR);

	}

	public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public boolean compare(AdHierarchyNodesBean Object) throws Exception {
		if (this.getAD_H_NODE_PK_ID() != Object.getAD_H_NODE_PK_ID()) {
			return false;
		}
		if (!this.getAD_H_NODE_STR().equals(Object.getAD_H_NODE_STR())) {
			return false;
		}
		if (!this.getCOD_H_NODE_STR().equals(Object.getCOD_H_NODE_STR())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			AD_H_NODE_PK_ID = Utiles.getParameterInt(req, "AD_H_NODE_PK_ID"
					+ Utiles.esNulo(sufix), 0);
			AD_H_NODE_STR = Utiles.getParameter(req,
					"AD_H_NODE_STR" + Utiles.esNulo(sufix));
			COD_H_NODE_STR = Utiles.getParameter(req,
					"COD_H_NODE_STR" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
