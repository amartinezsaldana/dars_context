// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PrealtaDoctextDescBean {

	private long PREALTA_TEXT_ID;
	private long CR_ID;
	private String DOC_TEXT;

	public PrealtaDoctextDescBean() {
	}

	public PrealtaDoctextDescBean(long PREALTA_TEXT_ID, long CR_ID, String DOC_TEXT) {
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
		this.CR_ID = CR_ID;
		this.DOC_TEXT = DOC_TEXT;
	}

	public long getPREALTA_TEXT_ID() {
		return PREALTA_TEXT_ID;

	}

	public void setPREALTA_TEXT_ID(long PREALTA_TEXT_ID) {
		this.PREALTA_TEXT_ID = PREALTA_TEXT_ID;
	}

	public long getCR_ID() {
		return CR_ID;

	}

	public void setCR_ID(long CR_ID) {
		this.CR_ID = CR_ID;
	}

	public String getDOC_TEXT() {
		return Utiles.esNulo(DOC_TEXT);

	}

	public void setDOC_TEXT(String DOC_TEXT) {
		this.DOC_TEXT = DOC_TEXT;
	}

	public boolean compare(PrealtaDoctextDescBean Object) throws Exception {
		if (this.getPREALTA_TEXT_ID() != Object.getPREALTA_TEXT_ID()) {
			return false;
		}
		if (this.getCR_ID() != Object.getCR_ID()) {
			return false;
		}
		if (!this.getDOC_TEXT().equals(Object.getDOC_TEXT())) {
			return false;
		}
		return true;
	}

}
