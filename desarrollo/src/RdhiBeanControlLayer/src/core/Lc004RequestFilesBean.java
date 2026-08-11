// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Lc004RequestFilesBean {

	private Lc004RequestFilesBeanID id;

	public Lc004RequestFilesBean() {
	}

	public Lc004RequestFilesBean(Lc004RequestFilesBeanID id) {
		this.id = id;
	}

	public Lc004RequestFilesBeanID getId() {
		return id;

	}

	public void setId(Lc004RequestFilesBeanID id) {
		this.id = id;
	}

	public boolean compare(Lc004RequestFilesBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		return true;
	}

}
