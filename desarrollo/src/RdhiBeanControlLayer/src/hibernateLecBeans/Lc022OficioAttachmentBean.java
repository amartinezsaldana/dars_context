// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc022OficioAttachmentBean {

	private long LC022_ID;
	private String LC022_ATT_FILENAME;
	private String LC022_ATT_FILEPATH;
	private long LC022_LC002_ID;

	public Lc022OficioAttachmentBean() {
	}

	public Lc022OficioAttachmentBean(long LC022_ID, long LC022_LC002_ID) {
		this.LC022_ID = LC022_ID;
		this.LC022_LC002_ID = LC022_LC002_ID;
	}

	public Lc022OficioAttachmentBean(long LC022_ID, String LC022_ATT_FILENAME, String LC022_ATT_FILEPATH,
			long LC022_LC002_ID) {
		this.LC022_ID = LC022_ID;
		this.LC022_ATT_FILENAME = LC022_ATT_FILENAME;
		this.LC022_ATT_FILEPATH = LC022_ATT_FILEPATH;
		this.LC022_LC002_ID = LC022_LC002_ID;
	}

	public long getLC022_ID() {
		return LC022_ID;

	}

	public void setLC022_ID(long LC022_ID) {
		this.LC022_ID = LC022_ID;
	}

	public String getLC022_ATT_FILENAME() {
		return Utiles.esNulo(LC022_ATT_FILENAME);

	}

	public void setLC022_ATT_FILENAME(String LC022_ATT_FILENAME) {
		this.LC022_ATT_FILENAME = LC022_ATT_FILENAME;
	}

	public String getLC022_ATT_FILEPATH() {
		return Utiles.esNulo(LC022_ATT_FILEPATH);

	}

	public void setLC022_ATT_FILEPATH(String LC022_ATT_FILEPATH) {
		this.LC022_ATT_FILEPATH = LC022_ATT_FILEPATH;
	}

	public long getLC022_LC002_ID() {
		return LC022_LC002_ID;

	}

	public void setLC022_LC002_ID(long LC022_LC002_ID) {
		this.LC022_LC002_ID = LC022_LC002_ID;
	}

	public boolean compare(Lc022OficioAttachmentBean Object) throws Exception {
		if (this.getLC022_ID() != Object.getLC022_ID()) {
			return false;
		}
		if (!this.getLC022_ATT_FILENAME().equals(Object.getLC022_ATT_FILENAME())) {
			return false;
		}
		if (!this.getLC022_ATT_FILEPATH().equals(Object.getLC022_ATT_FILEPATH())) {
			return false;
		}
		if (this.getLC022_LC002_ID() != Object.getLC022_LC002_ID()) {
			return false;
		}
		return true;
	}

}
