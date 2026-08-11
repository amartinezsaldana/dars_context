// Generated 21-oct-2019 17:21:32 by Hibernate Tools 4.0.1.Final
package hibernateBeans;

//import util.Utiles;
import utilities.Utiles;

public class Li500RequestFilesBeanID {

	private long LI500_HI1_REQUEST_PK_ID;
	private long LI500_FC002_ID;

	public Li500RequestFilesBeanID() {
	}

	public Li500RequestFilesBeanID(long LI500_HI1_REQUEST_PK_ID, long LI500_FC002_ID) {
		this.LI500_HI1_REQUEST_PK_ID = LI500_HI1_REQUEST_PK_ID;
		this.LI500_FC002_ID = LI500_FC002_ID;
	}

	public long getLI500_HI1_REQUEST_PK_ID() {
		return LI500_HI1_REQUEST_PK_ID;

	}

	public void setLI500_HI1_REQUEST_PK_ID(long LI500_HI1_REQUEST_PK_ID) {
		this.LI500_HI1_REQUEST_PK_ID = LI500_HI1_REQUEST_PK_ID;
	}

	public long getLI500_FC002_ID() {
		return LI500_FC002_ID;

	}

	public void setLI500_FC002_ID(long LI500_FC002_ID) {
		this.LI500_FC002_ID = LI500_FC002_ID;
	}

	public boolean compare(Li500RequestFilesBeanID Object) throws Exception {
		if (this.getLI500_HI1_REQUEST_PK_ID() != Object.getLI500_HI1_REQUEST_PK_ID()) {
			return false;
		}
		if (this.getLI500_FC002_ID() != Object.getLI500_FC002_ID()) {
			return false;
		}
		return true;
	}

}
