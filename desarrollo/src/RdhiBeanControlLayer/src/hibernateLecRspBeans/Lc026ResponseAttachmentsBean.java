// Generated 29-may-2019 9:01:35 by Hibernate Tools 3.5.0.Final
package hibernateLecRspBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc026ResponseAttachmentsBean {

	private long LC026_ID;
	private long LC026_LC025_ID;
	private String LC026_ATTACHMENT_PATH;
	private String LC026_ATTACHMENT_FILE_NAME;

	public Lc026ResponseAttachmentsBean() {
	}

	public Lc026ResponseAttachmentsBean(long LC026_ID, long LC026_LC025_ID) {
		this.LC026_ID = LC026_ID;
		this.LC026_LC025_ID = LC026_LC025_ID;
	}

	public Lc026ResponseAttachmentsBean(long LC026_ID, long LC026_LC025_ID, String LC026_ATTACHMENT_PATH,
			String LC026_ATTACHMENT_FILE_NAME) {
		this.LC026_ID = LC026_ID;
		this.LC026_LC025_ID = LC026_LC025_ID;
		this.LC026_ATTACHMENT_PATH = LC026_ATTACHMENT_PATH;
		this.LC026_ATTACHMENT_FILE_NAME = LC026_ATTACHMENT_FILE_NAME;
	}

	public long getLC026_ID() {
		return LC026_ID;

	}

	public void setLC026_ID(long LC026_ID) {
		this.LC026_ID = LC026_ID;
	}

	public long getLC026_LC025_ID() {
		return LC026_LC025_ID;

	}

	public void setLC026_LC025_ID(long LC026_LC025_ID) {
		this.LC026_LC025_ID = LC026_LC025_ID;
	}

	public String getLC026_ATTACHMENT_PATH() {
		return Utiles.esNulo(LC026_ATTACHMENT_PATH);

	}

	public void setLC026_ATTACHMENT_PATH(String LC026_ATTACHMENT_PATH) {
		this.LC026_ATTACHMENT_PATH = LC026_ATTACHMENT_PATH;
	}

	public String getLC026_ATTACHMENT_FILE_NAME() {
		return Utiles.esNulo(LC026_ATTACHMENT_FILE_NAME);

	}

	public void setLC026_ATTACHMENT_FILE_NAME(String LC026_ATTACHMENT_FILE_NAME) {
		this.LC026_ATTACHMENT_FILE_NAME = LC026_ATTACHMENT_FILE_NAME;
	}

	public boolean compare(Lc026ResponseAttachmentsBean Object) throws Exception {
		if (this.getLC026_ID() != Object.getLC026_ID()) {
			return false;
		}
		if (this.getLC026_LC025_ID() != Object.getLC026_LC025_ID()) {
			return false;
		}
		if (!this.getLC026_ATTACHMENT_PATH().equals(Object.getLC026_ATTACHMENT_PATH())) {
			return false;
		}
		if (!this.getLC026_ATTACHMENT_FILE_NAME().equals(Object.getLC026_ATTACHMENT_FILE_NAME())) {
			return false;
		}
		return true;
	}

}
