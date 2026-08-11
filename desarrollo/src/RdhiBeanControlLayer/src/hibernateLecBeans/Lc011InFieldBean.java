// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc011InFieldBean {

	private long LC011_LC019_ID;
	private String LC011_VALUE;

	public Lc011InFieldBean() {
	}

	public Lc011InFieldBean(long LC011_LC019_ID) {
		this.LC011_LC019_ID = LC011_LC019_ID;
	}

	public Lc011InFieldBean(long LC011_LC019_ID, String LC011_VALUE) {
		this.LC011_LC019_ID = LC011_LC019_ID;
		this.LC011_VALUE = LC011_VALUE;
	}

	public long getLC011_LC019_ID() {
		return LC011_LC019_ID;

	}

	public void setLC011_LC019_ID(long LC011_LC019_ID) {
		this.LC011_LC019_ID = LC011_LC019_ID;
	}

	public String getLC011_VALUE() {
		return Utiles.esNulo(LC011_VALUE);

	}

	public void setLC011_VALUE(String LC011_VALUE) {
		this.LC011_VALUE = LC011_VALUE;
	}

	public boolean compare(Lc011InFieldBean Object) throws Exception {
		if (this.getLC011_LC019_ID() != Object.getLC011_LC019_ID()) {
			return false;
		}
		if (!this.getLC011_VALUE().equals(Object.getLC011_VALUE())) {
			return false;
		}
		return true;
	}

}
