// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class DwmsLegalEvidenceStateBean {

	private long LE_STATE_ID;
	private String LE_STATE_DESCRIPTION;

	public DwmsLegalEvidenceStateBean() {
	}

	public DwmsLegalEvidenceStateBean(long LE_STATE_ID, String LE_STATE_DESCRIPTION) {
		this.LE_STATE_ID = LE_STATE_ID;
		this.LE_STATE_DESCRIPTION = LE_STATE_DESCRIPTION;
	}

	public long getLE_STATE_ID() {
		return LE_STATE_ID;

	}

	public void setLE_STATE_ID(long LE_STATE_ID) {
		this.LE_STATE_ID = LE_STATE_ID;
	}

	public String getLE_STATE_DESCRIPTION() {
		return Utiles.esNulo(LE_STATE_DESCRIPTION);

	}

	public void setLE_STATE_DESCRIPTION(String LE_STATE_DESCRIPTION) {
		this.LE_STATE_DESCRIPTION = LE_STATE_DESCRIPTION;
	}

	public boolean compare(DwmsLegalEvidenceStateBean Object) throws Exception {
		if (this.getLE_STATE_ID() != Object.getLE_STATE_ID()) {
			return false;
		}
		if (!this.getLE_STATE_DESCRIPTION().equals(Object.getLE_STATE_DESCRIPTION())) {
			return false;
		}
		return true;
	}

}
