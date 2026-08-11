// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc005ReqAttachmentsBean {

	private long LC005_ID;
	private String LC005_ATT_FILENAME;
	private String LC005_ATT_FILEPATH;
	private long LC005_LC003_ID;

	public Lc005ReqAttachmentsBean() {
	}

	public Lc005ReqAttachmentsBean(long LC005_ID, long LC005_LC003_ID) {
		this.LC005_ID = LC005_ID;
		this.LC005_LC003_ID = LC005_LC003_ID;
	}

	public Lc005ReqAttachmentsBean(long LC005_ID, String LC005_ATT_FILENAME, String LC005_ATT_FILEPATH,
			long LC005_LC003_ID) {
		this.LC005_ID = LC005_ID;
		this.LC005_ATT_FILENAME = LC005_ATT_FILENAME;
		this.LC005_ATT_FILEPATH = LC005_ATT_FILEPATH;
		this.LC005_LC003_ID = LC005_LC003_ID;
	}

	public long getLC005_ID() {
		return LC005_ID;

	}

	public void setLC005_ID(long LC005_ID) {
		this.LC005_ID = LC005_ID;
	}

	public String getLC005_ATT_FILENAME() {
		return Utiles.esNulo(LC005_ATT_FILENAME);

	}

	public void setLC005_ATT_FILENAME(String LC005_ATT_FILENAME) {
		this.LC005_ATT_FILENAME = LC005_ATT_FILENAME;
	}

	public String getLC005_ATT_FILEPATH() {
		return Utiles.esNulo(LC005_ATT_FILEPATH);

	}

	public void setLC005_ATT_FILEPATH(String LC005_ATT_FILEPATH) {
		this.LC005_ATT_FILEPATH = LC005_ATT_FILEPATH;
	}

	public long getLC005_LC003_ID() {
		return LC005_LC003_ID;

	}

	public void setLC005_LC003_ID(long LC005_LC003_ID) {
		this.LC005_LC003_ID = LC005_LC003_ID;
	}

	public boolean compare(Lc005ReqAttachmentsBean Object) throws Exception {
		if (this.getLC005_ID() != Object.getLC005_ID()) {
			return false;
		}
		if (!this.getLC005_ATT_FILENAME().equals(Object.getLC005_ATT_FILENAME())) {
			return false;
		}
		if (!this.getLC005_ATT_FILEPATH().equals(Object.getLC005_ATT_FILEPATH())) {
			return false;
		}
		if (this.getLC005_LC003_ID() != Object.getLC005_LC003_ID()) {
			return false;
		}
		return true;
	}

}
