// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class WarrantAttachmentsBean {

	private long WARRANT_ATTACHMENT_ID;
	private String WARRANT_ATTACHMENT_PATH;
	private String WARRANT_FILENAME;

	public WarrantAttachmentsBean() {
	}

	public WarrantAttachmentsBean(long WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public WarrantAttachmentsBean(long WARRANT_ATTACHMENT_ID, String WARRANT_ATTACHMENT_PATH, String WARRANT_FILENAME) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public long getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;

	}

	public void setWARRANT_ATTACHMENT_ID(long WARRANT_ATTACHMENT_ID) {
		this.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENT_ID;
	}

	public String getWARRANT_ATTACHMENT_PATH() {
		return Utiles.esNulo(WARRANT_ATTACHMENT_PATH);

	}

	public void setWARRANT_ATTACHMENT_PATH(String WARRANT_ATTACHMENT_PATH) {
		this.WARRANT_ATTACHMENT_PATH = WARRANT_ATTACHMENT_PATH;
	}

	public String getWARRANT_FILENAME() {
		return Utiles.esNulo(WARRANT_FILENAME);

	}

	public void setWARRANT_FILENAME(String WARRANT_FILENAME) {
		this.WARRANT_FILENAME = WARRANT_FILENAME;
	}

	public boolean compare(WarrantAttachmentsBean Object) throws Exception {
		if (this.getWARRANT_ATTACHMENT_ID() != Object.getWARRANT_ATTACHMENT_ID()) {
			return false;
		}
		if (!this.getWARRANT_ATTACHMENT_PATH().equals(Object.getWARRANT_ATTACHMENT_PATH())) {
			return false;
		}
		if (!this.getWARRANT_FILENAME().equals(Object.getWARRANT_FILENAME())) {
			return false;
		}
		return true;
	}

}
