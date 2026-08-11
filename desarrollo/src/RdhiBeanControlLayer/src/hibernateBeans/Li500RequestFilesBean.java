// Generated 21-oct-2019 17:21:32 by Hibernate Tools 4.0.1.Final
package hibernateBeans;

//import util.Utiles;
import utilities.Utiles;

public class Li500RequestFilesBean {

	private Li500RequestFilesBeanID id;
	private String LI500_FILE_NAME;
	private String LI500_FILE_PATH;
	private long LI500_FC001_ID;
	private long LI500_CO001_ID;

	public Li500RequestFilesBean() {
	}

	public Li500RequestFilesBean(Li500RequestFilesBeanID id, long LI500_FC001_ID, long LI500_CO001_ID) {
		this.id = id;
		this.LI500_FC001_ID = LI500_FC001_ID;
		this.LI500_CO001_ID = LI500_CO001_ID;
	}

	public Li500RequestFilesBean(Li500RequestFilesBeanID id, String LI500_FILE_NAME, String LI500_FILE_PATH,
			long LI500_FC001_ID, long LI500_CO001_ID) {
		this.id = id;
		this.LI500_FILE_NAME = LI500_FILE_NAME;
		this.LI500_FILE_PATH = LI500_FILE_PATH;
		this.LI500_FC001_ID = LI500_FC001_ID;
		this.LI500_CO001_ID = LI500_CO001_ID;
	}

	public Li500RequestFilesBeanID getId() {
		return id;

	}

	public void setId(Li500RequestFilesBeanID id) {
		this.id = id;
	}

	public String getLI500_FILE_NAME() {
		return Utiles.esNulo(LI500_FILE_NAME);

	}

	public void setLI500_FILE_NAME(String LI500_FILE_NAME) {
		this.LI500_FILE_NAME = LI500_FILE_NAME;
	}

	public String getLI500_FILE_PATH() {
		return Utiles.esNulo(LI500_FILE_PATH);

	}

	public void setLI500_FILE_PATH(String LI500_FILE_PATH) {
		this.LI500_FILE_PATH = LI500_FILE_PATH;
	}

	public long getLI500_FC001_ID() {
		return LI500_FC001_ID;

	}

	public void setLI500_FC001_ID(long LI500_FC001_ID) {
		this.LI500_FC001_ID = LI500_FC001_ID;
	}

	public long getLI500_CO001_ID() {
		return LI500_CO001_ID;

	}

	public void setLI500_CO001_ID(long LI500_CO001_ID) {
		this.LI500_CO001_ID = LI500_CO001_ID;
	}

	public boolean compare(Li500RequestFilesBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		if (!this.getLI500_FILE_NAME().equals(Object.getLI500_FILE_NAME())) {
			return false;
		}
		if (!this.getLI500_FILE_PATH().equals(Object.getLI500_FILE_PATH())) {
			return false;
		}
		if (this.getLI500_FC001_ID() != Object.getLI500_FC001_ID()) {
			return false;
		}
		if (this.getLI500_CO001_ID() != Object.getLI500_CO001_ID()) {
			return false;
		}
		return true;
	}

}
