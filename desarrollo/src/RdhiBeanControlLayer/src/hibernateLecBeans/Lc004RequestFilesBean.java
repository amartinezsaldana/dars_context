// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc004RequestFilesBean {

	private Lc004RequestFilesBeanID id;
	private String LC004_FILE_NAME;
	private String LC004_FILE_PATH;
	private long LC004_FC001_ID;
	private long LC004_CO001_ID;

	public Lc004RequestFilesBean() {
	}

	public Lc004RequestFilesBean(Lc004RequestFilesBeanID id, long LC004_FC001_ID, long LC004_CO001_ID) {
		this.id = id;
		this.LC004_FC001_ID = LC004_FC001_ID;
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public Lc004RequestFilesBean(Lc004RequestFilesBeanID id, String LC004_FILE_NAME, String LC004_FILE_PATH,
			long LC004_FC001_ID, long LC004_CO001_ID) {
		this.id = id;
		this.LC004_FILE_NAME = LC004_FILE_NAME;
		this.LC004_FILE_PATH = LC004_FILE_PATH;
		this.LC004_FC001_ID = LC004_FC001_ID;
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public Lc004RequestFilesBeanID getId() {
		return id;

	}

	public void setId(Lc004RequestFilesBeanID id) {
		this.id = id;
	}

	public String getLC004_FILE_NAME() {
		return Utiles.esNulo(LC004_FILE_NAME);

	}

	public void setLC004_FILE_NAME(String LC004_FILE_NAME) {
		this.LC004_FILE_NAME = LC004_FILE_NAME;
	}

	public String getLC004_FILE_PATH() {
		return Utiles.esNulo(LC004_FILE_PATH);

	}

	public void setLC004_FILE_PATH(String LC004_FILE_PATH) {
		this.LC004_FILE_PATH = LC004_FILE_PATH;
	}

	public long getLC004_FC001_ID() {
		return LC004_FC001_ID;

	}

	public void setLC004_FC001_ID(long LC004_FC001_ID) {
		this.LC004_FC001_ID = LC004_FC001_ID;
	}

	public long getLC004_CO001_ID() {
		return LC004_CO001_ID;

	}

	public void setLC004_CO001_ID(long LC004_CO001_ID) {
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public boolean compare(Lc004RequestFilesBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		if (!this.getLC004_FILE_NAME().equals(Object.getLC004_FILE_NAME())) {
			return false;
		}
		if (!this.getLC004_FILE_PATH().equals(Object.getLC004_FILE_PATH())) {
			return false;
		}
		if (this.getLC004_FC001_ID() != Object.getLC004_FC001_ID()) {
			return false;
		}
		if (this.getLC004_CO001_ID() != Object.getLC004_CO001_ID()) {
			return false;
		}
		return true;
	}

}
