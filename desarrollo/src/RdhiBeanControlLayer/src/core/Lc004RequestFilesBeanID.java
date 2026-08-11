// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Lc004RequestFilesBeanID {

	private long LC004_LC003_ID;
	private long LC004_FC002_ID;
	private String LC004_FILE_NAME;
	private String LC004_FILE_PATH;
	private long LC004_FC001_ID;
	private long LC004_CO001_ID;

	public Lc004RequestFilesBeanID() {
	}

	public Lc004RequestFilesBeanID(long LC004_LC003_ID, long LC004_FC002_ID, long LC004_FC001_ID, long LC004_CO001_ID) {
		this.LC004_LC003_ID = LC004_LC003_ID;
		this.LC004_FC002_ID = LC004_FC002_ID;
		this.LC004_FC001_ID = LC004_FC001_ID;
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public Lc004RequestFilesBeanID(long LC004_LC003_ID, long LC004_FC002_ID, String LC004_FILE_NAME,
			String LC004_FILE_PATH, long LC004_FC001_ID, long LC004_CO001_ID) {
		this.LC004_LC003_ID = LC004_LC003_ID;
		this.LC004_FC002_ID = LC004_FC002_ID;
		this.LC004_FILE_NAME = LC004_FILE_NAME;
		this.LC004_FILE_PATH = LC004_FILE_PATH;
		this.LC004_FC001_ID = LC004_FC001_ID;
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public long getLC004_LC003_ID() {
		return LC004_LC003_ID;

	}

	public void setLC004_LC003_ID(long LC004_LC003_ID) {
		this.LC004_LC003_ID = LC004_LC003_ID;
	}

	public long getLC004_FC002_ID() {
		return LC004_FC002_ID;

	}

	public void setLC004_FC002_ID(long LC004_FC002_ID) {
		this.LC004_FC002_ID = LC004_FC002_ID;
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

	public boolean compare(Lc004RequestFilesBeanID Object) throws Exception {
		if (this.getLC004_LC003_ID() != Object.getLC004_LC003_ID()) {
			return false;
		}
		if (this.getLC004_FC002_ID() != Object.getLC004_FC002_ID()) {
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
