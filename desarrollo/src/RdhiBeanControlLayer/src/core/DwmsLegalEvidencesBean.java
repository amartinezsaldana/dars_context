// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class DwmsLegalEvidencesBean {

	private long LE_PK_ID;
	private String LE_REFERENCE_NUMBER;
	private String LE_DATE;
	private long LE_STATE_ID;
	private String LE_USER_NAME;
	private String LE_FILE_PATH;
	private String LE_FILE_NAME;
	private String COD_GRUPO;
	private long AD_H_NODE_ID;

	public DwmsLegalEvidencesBean() {
	}

	public DwmsLegalEvidencesBean(long LE_PK_ID, String LE_REFERENCE_NUMBER, String LE_DATE, long LE_STATE_ID,
			String LE_USER_NAME) {
		this.LE_PK_ID = LE_PK_ID;
		this.LE_REFERENCE_NUMBER = LE_REFERENCE_NUMBER;
		this.LE_DATE = LE_DATE;
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_USER_NAME = LE_USER_NAME;
	}

	public DwmsLegalEvidencesBean(long LE_PK_ID, String LE_REFERENCE_NUMBER, String LE_DATE, long LE_STATE_ID,
			String LE_USER_NAME, String LE_FILE_PATH, String LE_FILE_NAME, String COD_GRUPO, long AD_H_NODE_ID) {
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

	public long getLE_PK_ID() {
		return LE_PK_ID;

	}

	public void setLE_PK_ID(long LE_PK_ID) {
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

	public long getLE_STATE_ID() {
		return LE_STATE_ID;

	}

	public void setLE_STATE_ID(long LE_STATE_ID) {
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

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;

	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public boolean compare(DwmsLegalEvidencesBean Object) throws Exception {
		if (this.getLE_PK_ID() != Object.getLE_PK_ID()) {
			return false;
		}
		if (!this.getLE_REFERENCE_NUMBER().equals(Object.getLE_REFERENCE_NUMBER())) {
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

}
