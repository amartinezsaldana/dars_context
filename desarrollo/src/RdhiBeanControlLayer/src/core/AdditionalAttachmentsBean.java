// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class AdditionalAttachmentsBean {

	private long ADDITIONAL_ATTACHMENT_ID;
	private String ADDITIONAL_ATTACHMENT_PATH;
	private String ADDITIONAL_ATTACHMENT_FILENAME;

	public AdditionalAttachmentsBean() {
	}

	public AdditionalAttachmentsBean(long ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public AdditionalAttachmentsBean(long ADDITIONAL_ATTACHMENT_ID, String ADDITIONAL_ATTACHMENT_PATH,
			String ADDITIONAL_ATTACHMENT_FILENAME) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public long getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;

	}

	public void setADDITIONAL_ATTACHMENT_ID(long ADDITIONAL_ATTACHMENT_ID) {
		this.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENT_ID;
	}

	public String getADDITIONAL_ATTACHMENT_PATH() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_PATH);

	}

	public void setADDITIONAL_ATTACHMENT_PATH(String ADDITIONAL_ATTACHMENT_PATH) {
		this.ADDITIONAL_ATTACHMENT_PATH = ADDITIONAL_ATTACHMENT_PATH;
	}

	public String getADDITIONAL_ATTACHMENT_FILENAME() {
		return Utiles.esNulo(ADDITIONAL_ATTACHMENT_FILENAME);

	}

	public void setADDITIONAL_ATTACHMENT_FILENAME(String ADDITIONAL_ATTACHMENT_FILENAME) {
		this.ADDITIONAL_ATTACHMENT_FILENAME = ADDITIONAL_ATTACHMENT_FILENAME;
	}

	public boolean compare(AdditionalAttachmentsBean Object) throws Exception {
		if (this.getADDITIONAL_ATTACHMENT_ID() != Object.getADDITIONAL_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getADDITIONAL_ATTACHMENT_PATH().equals(Object.getADDITIONAL_ATTACHMENT_PATH())) {
			return false;
		}
		if (!this.getADDITIONAL_ATTACHMENT_FILENAME().equals(Object.getADDITIONAL_ATTACHMENT_FILENAME())) {
			return false;
		}
		return true;
	}

}
