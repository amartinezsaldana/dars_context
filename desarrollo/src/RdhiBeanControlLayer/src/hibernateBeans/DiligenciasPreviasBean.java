// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class DiligenciasPreviasBean {

	private int DILIG_PREV_ID;
	private String DILIG_PREV_NAME;
	private String COD_GRUPO;
	private int YEAR;
	private int AD_H_NODE_ID;

	public DiligenciasPreviasBean() {
	}

	public DiligenciasPreviasBean(int DILIG_PREV_ID, String DILIG_PREV_NAME) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public DiligenciasPreviasBean(int DILIG_PREV_ID, String DILIG_PREV_NAME,
			String COD_GRUPO, int YEAR, int AD_H_NODE_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
		this.COD_GRUPO = COD_GRUPO;
		this.YEAR = YEAR;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;

	}

	public void setDILIG_PREV_ID(int DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public String getDILIG_PREV_NAME() {
		return Utiles.esNulo(DILIG_PREV_NAME);

	}

	public void setDILIG_PREV_NAME(String DILIG_PREV_NAME) {
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public int getYEAR() {
		return YEAR;

	}

	public void setYEAR(int YEAR) {
		this.YEAR = YEAR;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public boolean compare(DiligenciasPreviasBean Object) throws Exception {
		if (this.getDILIG_PREV_ID() != Object.getDILIG_PREV_ID()) {
			return false;
		}
		if (!this.getDILIG_PREV_NAME().equals(Object.getDILIG_PREV_NAME())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
			return false;
		}
		if (this.getYEAR() != Object.getYEAR()) {
			return false;
		}
		if (this.getAD_H_NODE_ID() != Object.getAD_H_NODE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			DILIG_PREV_ID = Utiles.getParameterInt(req, "DILIG_PREV_ID"
					+ Utiles.esNulo(sufix), 0);
			DILIG_PREV_NAME = Utiles.getParameter(req, "DILIG_PREV_NAME"
					+ Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
			YEAR = Utiles
					.getParameterInt(req, "YEAR" + Utiles.esNulo(sufix), 0);
			AD_H_NODE_ID = Utiles.getParameterInt(req,
					"AD_H_NODE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
