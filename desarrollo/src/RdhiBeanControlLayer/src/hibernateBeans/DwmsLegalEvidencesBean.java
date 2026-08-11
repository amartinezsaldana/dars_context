// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class DwmsLegalEvidencesBean {

	private int LE_PK_ID;
	private String LE_REFERENCE_NUMBER;
	private String LE_DATE;
	private int LE_STATE_ID;
	private String LE_USER_NAME;
	private String LE_FILE_PATH;
	private String LE_FILE_NAME;
	private String COD_GRUPO;
	private int AD_H_NODE_ID;

	public DwmsLegalEvidencesBean() {
	}

	public DwmsLegalEvidencesBean(int LE_PK_ID, String LE_REFERENCE_NUMBER,
			String LE_DATE, int LE_STATE_ID, String LE_USER_NAME) {
		this.LE_PK_ID = LE_PK_ID;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.LE_DATE = LE_DATE;
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_USER_NAME = LE_USER_NAME;
	}

	public DwmsLegalEvidencesBean(int LE_PK_ID, String LE_REFERENCE_NUMBER,
			String LE_DATE, int LE_STATE_ID, String LE_USER_NAME,
			String LE_FILE_PATH, String LE_FILE_NAME, String COD_GRUPO,
			int AD_H_NODE_ID) {
		this.LE_PK_ID = LE_PK_ID;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.LE_DATE = LE_DATE;
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_USER_NAME = LE_USER_NAME;
		this.LE_FILE_PATH = LE_FILE_PATH;
		this.LE_FILE_NAME = LE_FILE_NAME;
		this.COD_GRUPO = COD_GRUPO;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getLE_PK_ID() {
		return LE_PK_ID;

	}

	public void setLE_PK_ID(int LE_PK_ID) {
		this.LE_PK_ID = LE_PK_ID;
	}

	public String getLE_REFERENCE_NUMBER() {
		return Utiles.esNulo(LE_REFERENCE_NUMBER);

	}

	public void setLE_REFERENCE_NUMBER(String LE_REFERENCE_NUMBER) {
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
	}

	public String getLE_DATE() {
		return Utiles.esNulo(LE_DATE);

	}

	public void setLE_DATE(String LE_DATE) {
		this.LE_DATE = LE_DATE;
	}

	public int getLE_STATE_ID() {
		return LE_STATE_ID;

	}

	public void setLE_STATE_ID(int LE_STATE_ID) {
		this.LE_STATE_ID = LE_STATE_ID;
	}

	public String getLE_USER_NAME() {
		return Utiles.esNulo(LE_USER_NAME);

	}

	public void setLE_USER_NAME(String LE_USER_NAME) {
		this.LE_USER_NAME = LE_USER_NAME;
	}

	public String getLE_FILE_PATH() {
		return Utiles.esNulo(LE_FILE_PATH);

	}

	public void setLE_FILE_PATH(String LE_FILE_PATH) {
		this.LE_FILE_PATH = LE_FILE_PATH;
	}

	public String getLE_FILE_NAME() {
		return Utiles.esNulo(LE_FILE_NAME);

	}

	public void setLE_FILE_NAME(String LE_FILE_NAME) {
		this.LE_FILE_NAME = LE_FILE_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);

	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public boolean compare(DwmsLegalEvidencesBean Object) throws Exception {
		if (this.getLE_PK_ID() != Object.getLE_PK_ID()) {
			return false;
		}
		if (!this.getLE_REFERENCE_NUMBER().equals(
				Object.getLE_REFERENCE_NUMBER())) {
			return false;
		}
		if (!this.getLE_DATE().equals(Object.getLE_DATE())) {
			return false;
		}
		if (this.getLE_STATE_ID() != Object.getLE_STATE_ID()) {
			return false;
		}
		if (!this.getLE_USER_NAME().equals(Object.getLE_USER_NAME())) {
			return false;
		}
		if (!this.getLE_FILE_PATH().equals(Object.getLE_FILE_PATH())) {
			return false;
		}
		if (!this.getLE_FILE_NAME().equals(Object.getLE_FILE_NAME())) {
			return false;
		}
		if (!this.getCOD_GRUPO().equals(Object.getCOD_GRUPO())) {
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
			LE_PK_ID = Utiles.getParameterInt(req,
					"LE_PK_ID" + Utiles.esNulo(sufix), 0);
			LE_REFERENCE_NUMBER = Utiles.getParameter(req,
					"LE_REFERENCE_NUMBER" + Utiles.esNulo(sufix));
			LE_DATE = Utiles
					.getParameter(req, "LE_DATE" + Utiles.esNulo(sufix));
			LE_STATE_ID = Utiles.getParameterInt(req,
					"LE_STATE_ID" + Utiles.esNulo(sufix), 0);
			LE_USER_NAME = Utiles.getParameter(req,
					"LE_USER_NAME" + Utiles.esNulo(sufix));
			LE_FILE_PATH = Utiles.getParameter(req,
					"LE_FILE_PATH" + Utiles.esNulo(sufix));
			LE_FILE_NAME = Utiles.getParameter(req,
					"LE_FILE_NAME" + Utiles.esNulo(sufix));
			COD_GRUPO = Utiles.getParameter(req,
					"COD_GRUPO" + Utiles.esNulo(sufix));
			AD_H_NODE_ID = Utiles.getParameterInt(req,
					"AD_H_NODE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
