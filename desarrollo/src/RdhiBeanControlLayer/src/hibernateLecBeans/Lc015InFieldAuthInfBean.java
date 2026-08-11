// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc015InFieldAuthInfBean {

	private long LC015_LC019_ID;
	private String LC015_AUTH_INF_DOCUMENT;
	private String LC015_AUTH_INF_TYPE;

	public Lc015InFieldAuthInfBean() {
	}

	public Lc015InFieldAuthInfBean(long LC015_LC019_ID, String LC015_AUTH_INF_DOCUMENT, String LC015_AUTH_INF_TYPE) {
		this.LC015_LC019_ID = LC015_LC019_ID;
		this.LC015_AUTH_INF_DOCUMENT = LC015_AUTH_INF_DOCUMENT;
		this.LC015_AUTH_INF_TYPE = LC015_AUTH_INF_TYPE;
	}

	public long getLC015_LC019_ID() {
		return LC015_LC019_ID;

	}

	public void setLC015_LC019_ID(long LC015_LC019_ID) {
		this.LC015_LC019_ID = LC015_LC019_ID;
	}

	public String getLC015_AUTH_INF_DOCUMENT() {
		return Utiles.esNulo(LC015_AUTH_INF_DOCUMENT);

	}

	public void setLC015_AUTH_INF_DOCUMENT(String LC015_AUTH_INF_DOCUMENT) {
		this.LC015_AUTH_INF_DOCUMENT = LC015_AUTH_INF_DOCUMENT;
	}

	public String getLC015_AUTH_INF_TYPE() {
		return Utiles.esNulo(LC015_AUTH_INF_TYPE);

	}

	public void setLC015_AUTH_INF_TYPE(String LC015_AUTH_INF_TYPE) {
		this.LC015_AUTH_INF_TYPE = LC015_AUTH_INF_TYPE;
	}

	public boolean compare(Lc015InFieldAuthInfBean Object) throws Exception {
		if (this.getLC015_LC019_ID() != Object.getLC015_LC019_ID()) {
			return false;
		}
		if (!this.getLC015_AUTH_INF_DOCUMENT().equals(Object.getLC015_AUTH_INF_DOCUMENT())) {
			return false;
		}
		if (!this.getLC015_AUTH_INF_TYPE().equals(Object.getLC015_AUTH_INF_TYPE())) {
			return false;
		}
		return true;
	}

}
