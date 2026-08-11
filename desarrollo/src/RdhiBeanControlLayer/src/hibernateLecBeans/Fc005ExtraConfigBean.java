// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Fc005ExtraConfigBean {

	private long FC005_ID;
	private String FC005_DESC;

	public Fc005ExtraConfigBean() {
	}

	public Fc005ExtraConfigBean(long FC005_ID) {
		this.FC005_ID = FC005_ID;
	}

	public Fc005ExtraConfigBean(long FC005_ID, String FC005_DESC) {
		this.FC005_ID = FC005_ID;
		this.FC005_DESC = FC005_DESC;
	}

	public long getFC005_ID() {
		return FC005_ID;

	}

	public void setFC005_ID(long FC005_ID) {
		this.FC005_ID = FC005_ID;
	}

	public String getFC005_DESC() {
		return Utiles.esNulo(FC005_DESC);

	}

	public void setFC005_DESC(String FC005_DESC) {
		this.FC005_DESC = FC005_DESC;
	}

	public boolean compare(Fc005ExtraConfigBean Object) throws Exception {
		if (this.getFC005_ID() != Object.getFC005_ID()) {
			return false;
		}
		if (!this.getFC005_DESC().equals(Object.getFC005_DESC())) {
			return false;
		}
		return true;
	}

}
