// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class PrealtaDoctextTitleBean {

	private long PREALTA_TITLE_ID;
	private long INPUT_FIELD_TYPE_ID;
	private String DOC_TEXT_TITLE;

	public PrealtaDoctextTitleBean() {
	}

	public PrealtaDoctextTitleBean(long PREALTA_TITLE_ID, long INPUT_FIELD_TYPE_ID, String DOC_TEXT_TITLE) {
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public long getPREALTA_TITLE_ID() {
		return PREALTA_TITLE_ID;

	}

	public void setPREALTA_TITLE_ID(long PREALTA_TITLE_ID) {
		this.PREALTA_TITLE_ID = PREALTA_TITLE_ID;
	}

	public long getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;

	}

	public void setINPUT_FIELD_TYPE_ID(long INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getDOC_TEXT_TITLE() {
		return Utiles.esNulo(DOC_TEXT_TITLE);

	}

	public void setDOC_TEXT_TITLE(String DOC_TEXT_TITLE) {
		this.DOC_TEXT_TITLE = DOC_TEXT_TITLE;
	}

	public boolean compare(PrealtaDoctextTitleBean Object) throws Exception {
		if (this.getPREALTA_TITLE_ID() != Object.getPREALTA_TITLE_ID()) {
			return false;
		}
		if (this.getINPUT_FIELD_TYPE_ID() != Object.getINPUT_FIELD_TYPE_ID()) {
			return false;
		}
		if (!this.getDOC_TEXT_TITLE().equals(Object.getDOC_TEXT_TITLE())) {
			return false;
		}
		return true;
	}

}
