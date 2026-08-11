// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class IncidencesBean {

	private int INC_PK_ID;
	private String REFERENCE_NUMBER;
	private String CREATION_DATE;
	private String LAST_UPDATED_DATE;
	private String CLOSE_DATE;
	private String WORKING_DATE;
	private int INC_TYPE_ID;
	private int INC_FIEL_DATA_ID;
	private String CREATION_USER_CODE;
	private String EDITING_USER_CODE;
	private String CREATION_COD_GRUPO;
	private int STATE_ID;
	private String PHONE_NUMBER;
	private String EMAIL;
	private String WORKING_USER_CODE;
	private String CLOSE_USER_CODE;
	private String WORKING_COD_GRUPO;
	private String CLOSE_COD_GRUPO;
	private String SHORT_DESC;
	private String REJECT_DATE;
	private int AD_H_NODE_ID;

	public IncidencesBean() {
	}

	public IncidencesBean(int INC_PK_ID, String REFERENCE_NUMBER,
			String CREATION_DATE, int INC_TYPE_ID, int INC_FIEL_DATA_ID,
			String CREATION_USER_CODE, String CREATION_COD_GRUPO, int STATE_ID,
			String PHONE_NUMBER, String EMAIL, String SHORT_DESC) {
		this.INC_PK_ID = INC_PK_ID;
		this.REFERENCE_NUMBER = REFERENCE_NUMBER;
		this.CREATION_DATE = CREATION_DATE;
		this.INC_TYPE_ID = INC_TYPE_ID;
		this.INC_FIEL_DATA_ID = INC_FIEL_DATA_ID;
		this.CREATION_USER_CODE = CREATION_USER_CODE;
		this.CREATION_COD_GRUPO = CREATION_COD_GRUPO;
		this.STATE_ID = STATE_ID;
		this.PHONE_NUMBER = PHONE_NUMBER;
		this.EMAIL = EMAIL;
		this.SHORT_DESC = SHORT_DESC;
	}

	public IncidencesBean(int INC_PK_ID, String REFERENCE_NUMBER,
			String CREATION_DATE, String LAST_UPDATED_DATE, String CLOSE_DATE,
			String WORKING_DATE, int INC_TYPE_ID, int INC_FIEL_DATA_ID,
			String CREATION_USER_CODE, String EDITING_USER_CODE,
			String CREATION_COD_GRUPO, int STATE_ID, String PHONE_NUMBER,
			String EMAIL, String WORKING_USER_CODE, String CLOSE_USER_CODE,
			String WORKING_COD_GRUPO, String CLOSE_COD_GRUPO,
			String SHORT_DESC, String REJECT_DATE, int AD_H_NODE_ID) {
		this.INC_PK_ID = INC_PK_ID;
		this.REFERENCE_NUMBER = REFERENCE_NUMBER;
		this.CREATION_DATE = CREATION_DATE;
		this.LAST_UPDATED_DATE = LAST_UPDATED_DATE;
		this.CLOSE_DATE = CLOSE_DATE;
		this.WORKING_DATE = WORKING_DATE;
		this.INC_TYPE_ID = INC_TYPE_ID;
		this.INC_FIEL_DATA_ID = INC_FIEL_DATA_ID;
		this.CREATION_USER_CODE = CREATION_USER_CODE;
		this.EDITING_USER_CODE = EDITING_USER_CODE;
		this.CREATION_COD_GRUPO = CREATION_COD_GRUPO;
		this.STATE_ID = STATE_ID;
		this.PHONE_NUMBER = PHONE_NUMBER;
		this.EMAIL = EMAIL;
		this.WORKING_USER_CODE = WORKING_USER_CODE;
		this.CLOSE_USER_CODE = CLOSE_USER_CODE;
		this.WORKING_COD_GRUPO = WORKING_COD_GRUPO;
		this.CLOSE_COD_GRUPO = CLOSE_COD_GRUPO;
		this.SHORT_DESC = SHORT_DESC;
		this.REJECT_DATE = REJECT_DATE;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getINC_PK_ID() {
		return INC_PK_ID;

	}

	public void setINC_PK_ID(int INC_PK_ID) {
		this.INC_PK_ID = INC_PK_ID;
	}

	public String getREFERENCE_NUMBER() {
		return Utiles.esNulo(REFERENCE_NUMBER);

	}

	public void setREFERENCE_NUMBER(String REFERENCE_NUMBER) {
		this.REFERENCE_NUMBER = REFERENCE_NUMBER;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);

	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public String getLAST_UPDATED_DATE() {
		return Utiles.esNulo(LAST_UPDATED_DATE);

	}

	public void setLAST_UPDATED_DATE(String LAST_UPDATED_DATE) {
		this.LAST_UPDATED_DATE = LAST_UPDATED_DATE;
	}

	public String getCLOSE_DATE() {
		return Utiles.esNulo(CLOSE_DATE);

	}

	public void setCLOSE_DATE(String CLOSE_DATE) {
		this.CLOSE_DATE = CLOSE_DATE;
	}

	public String getWORKING_DATE() {
		return Utiles.esNulo(WORKING_DATE);

	}

	public void setWORKING_DATE(String WORKING_DATE) {
		this.WORKING_DATE = WORKING_DATE;
	}

	public int getINC_TYPE_ID() {
		return INC_TYPE_ID;

	}

	public void setINC_TYPE_ID(int INC_TYPE_ID) {
		this.INC_TYPE_ID = INC_TYPE_ID;
	}

	public int getINC_FIEL_DATA_ID() {
		return INC_FIEL_DATA_ID;

	}

	public void setINC_FIEL_DATA_ID(int INC_FIEL_DATA_ID) {
		this.INC_FIEL_DATA_ID = INC_FIEL_DATA_ID;
	}

	public String getCREATION_USER_CODE() {
		return Utiles.esNulo(CREATION_USER_CODE);

	}

	public void setCREATION_USER_CODE(String CREATION_USER_CODE) {
		this.CREATION_USER_CODE = CREATION_USER_CODE;
	}

	public String getEDITING_USER_CODE() {
		return Utiles.esNulo(EDITING_USER_CODE);

	}

	public void setEDITING_USER_CODE(String EDITING_USER_CODE) {
		this.EDITING_USER_CODE = EDITING_USER_CODE;
	}

	public String getCREATION_COD_GRUPO() {
		return Utiles.esNulo(CREATION_COD_GRUPO);

	}

	public void setCREATION_COD_GRUPO(String CREATION_COD_GRUPO) {
		this.CREATION_COD_GRUPO = CREATION_COD_GRUPO;
	}

	public int getSTATE_ID() {
		return STATE_ID;

	}

	public void setSTATE_ID(int STATE_ID) {
		this.STATE_ID = STATE_ID;
	}

	public String getPHONE_NUMBER() {
		return Utiles.esNulo(PHONE_NUMBER);

	}

	public void setPHONE_NUMBER(String PHONE_NUMBER) {
		this.PHONE_NUMBER = PHONE_NUMBER;
	}

	public String getEMAIL() {
		return Utiles.esNulo(EMAIL);

	}

	public void setEMAIL(String EMAIL) {
		this.EMAIL = EMAIL;
	}

	public String getWORKING_USER_CODE() {
		return Utiles.esNulo(WORKING_USER_CODE);

	}

	public void setWORKING_USER_CODE(String WORKING_USER_CODE) {
		this.WORKING_USER_CODE = WORKING_USER_CODE;
	}

	public String getCLOSE_USER_CODE() {
		return Utiles.esNulo(CLOSE_USER_CODE);

	}

	public void setCLOSE_USER_CODE(String CLOSE_USER_CODE) {
		this.CLOSE_USER_CODE = CLOSE_USER_CODE;
	}

	public String getWORKING_COD_GRUPO() {
		return Utiles.esNulo(WORKING_COD_GRUPO);

	}

	public void setWORKING_COD_GRUPO(String WORKING_COD_GRUPO) {
		this.WORKING_COD_GRUPO = WORKING_COD_GRUPO;
	}

	public String getCLOSE_COD_GRUPO() {
		return Utiles.esNulo(CLOSE_COD_GRUPO);

	}

	public void setCLOSE_COD_GRUPO(String CLOSE_COD_GRUPO) {
		this.CLOSE_COD_GRUPO = CLOSE_COD_GRUPO;
	}

	public String getSHORT_DESC() {
		return Utiles.esNulo(SHORT_DESC);

	}

	public void setSHORT_DESC(String SHORT_DESC) {
		this.SHORT_DESC = SHORT_DESC;
	}

	public String getREJECT_DATE() {
		return Utiles.esNulo(REJECT_DATE);

	}

	public void setREJECT_DATE(String REJECT_DATE) {
		this.REJECT_DATE = REJECT_DATE;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public boolean compare(IncidencesBean Object) throws Exception {
		if (this.getINC_PK_ID() != Object.getINC_PK_ID()) {
			return false;
		}
		if (!this.getREFERENCE_NUMBER().equals(Object.getREFERENCE_NUMBER())) {
			return false;
		}
		if (!this.getCREATION_DATE().equals(Object.getCREATION_DATE())) {
			return false;
		}
		if (!this.getLAST_UPDATED_DATE().equals(Object.getLAST_UPDATED_DATE())) {
			return false;
		}
		if (!this.getCLOSE_DATE().equals(Object.getCLOSE_DATE())) {
			return false;
		}
		if (!this.getWORKING_DATE().equals(Object.getWORKING_DATE())) {
			return false;
		}
		if (this.getINC_TYPE_ID() != Object.getINC_TYPE_ID()) {
			return false;
		}
		if (this.getINC_FIEL_DATA_ID() != Object.getINC_FIEL_DATA_ID()) {
			return false;
		}
		if (!this.getCREATION_USER_CODE()
				.equals(Object.getCREATION_USER_CODE())) {
			return false;
		}
		if (!this.getEDITING_USER_CODE().equals(Object.getEDITING_USER_CODE())) {
			return false;
		}
		if (!this.getCREATION_COD_GRUPO()
				.equals(Object.getCREATION_COD_GRUPO())) {
			return false;
		}
		if (this.getSTATE_ID() != Object.getSTATE_ID()) {
			return false;
		}
		if (!this.getPHONE_NUMBER().equals(Object.getPHONE_NUMBER())) {
			return false;
		}
		if (!this.getEMAIL().equals(Object.getEMAIL())) {
			return false;
		}
		if (!this.getWORKING_USER_CODE().equals(Object.getWORKING_USER_CODE())) {
			return false;
		}
		if (!this.getCLOSE_USER_CODE().equals(Object.getCLOSE_USER_CODE())) {
			return false;
		}
		if (!this.getWORKING_COD_GRUPO().equals(Object.getWORKING_COD_GRUPO())) {
			return false;
		}
		if (!this.getCLOSE_COD_GRUPO().equals(Object.getCLOSE_COD_GRUPO())) {
			return false;
		}
		if (!this.getSHORT_DESC().equals(Object.getSHORT_DESC())) {
			return false;
		}
		if (!this.getREJECT_DATE().equals(Object.getREJECT_DATE())) {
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
			INC_PK_ID = Utiles.getParameterInt(req,
					"INC_PK_ID" + Utiles.esNulo(sufix), 0);
			REFERENCE_NUMBER = Utiles.getParameter(req, "REFERENCE_NUMBER"
					+ Utiles.esNulo(sufix));
			CREATION_DATE = Utiles.getParameter(req,
					"CREATION_DATE" + Utiles.esNulo(sufix));
			LAST_UPDATED_DATE = Utiles.getParameter(req, "LAST_UPDATED_DATE"
					+ Utiles.esNulo(sufix));
			CLOSE_DATE = Utiles.getParameter(req,
					"CLOSE_DATE" + Utiles.esNulo(sufix));
			WORKING_DATE = Utiles.getParameter(req,
					"WORKING_DATE" + Utiles.esNulo(sufix));
			INC_TYPE_ID = Utiles.getParameterInt(req,
					"INC_TYPE_ID" + Utiles.esNulo(sufix), 0);
			INC_FIEL_DATA_ID = Utiles.getParameterInt(req, "INC_FIEL_DATA_ID"
					+ Utiles.esNulo(sufix), 0);
			CREATION_USER_CODE = Utiles.getParameter(req, "CREATION_USER_CODE"
					+ Utiles.esNulo(sufix));
			EDITING_USER_CODE = Utiles.getParameter(req, "EDITING_USER_CODE"
					+ Utiles.esNulo(sufix));
			CREATION_COD_GRUPO = Utiles.getParameter(req, "CREATION_COD_GRUPO"
					+ Utiles.esNulo(sufix));
			STATE_ID = Utiles.getParameterInt(req,
					"STATE_ID" + Utiles.esNulo(sufix), 0);
			PHONE_NUMBER = Utiles.getParameter(req,
					"PHONE_NUMBER" + Utiles.esNulo(sufix));
			EMAIL = Utiles.getParameter(req, "EMAIL" + Utiles.esNulo(sufix));
			WORKING_USER_CODE = Utiles.getParameter(req, "WORKING_USER_CODE"
					+ Utiles.esNulo(sufix));
			CLOSE_USER_CODE = Utiles.getParameter(req, "CLOSE_USER_CODE"
					+ Utiles.esNulo(sufix));
			WORKING_COD_GRUPO = Utiles.getParameter(req, "WORKING_COD_GRUPO"
					+ Utiles.esNulo(sufix));
			CLOSE_COD_GRUPO = Utiles.getParameter(req, "CLOSE_COD_GRUPO"
					+ Utiles.esNulo(sufix));
			SHORT_DESC = Utiles.getParameter(req,
					"SHORT_DESC" + Utiles.esNulo(sufix));
			REJECT_DATE = Utiles.getParameter(req,
					"REJECT_DATE" + Utiles.esNulo(sufix));
			AD_H_NODE_ID = Utiles.getParameterInt(req,
					"AD_H_NODE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
