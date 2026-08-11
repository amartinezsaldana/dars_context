// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc019InFieldCoreBean {

	private long LC019_LC003_ID;
	private String LC019_IN_FIELD_VALUE;
	private String LC019_IN_FIELD_SHOW;
	private long LC019_IF_TYPE_PK_ID;

	public Lc019InFieldCoreBean() {
	}

	public Lc019InFieldCoreBean(long LC019_LC003_ID, long LC019_IF_TYPE_PK_ID) {
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC019_IF_TYPE_PK_ID = LC019_IF_TYPE_PK_ID;
	}

	public Lc019InFieldCoreBean(long LC019_LC003_ID, String LC019_IN_FIELD_VALUE, String LC019_IN_FIELD_SHOW,
			long LC019_IF_TYPE_PK_ID) {
		this.LC019_LC003_ID = LC019_LC003_ID;
		this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
		this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
		this.LC019_IF_TYPE_PK_ID = LC019_IF_TYPE_PK_ID;
	}

	public long getLC019_LC003_ID() {
		return LC019_LC003_ID;

	}

	public void setLC019_LC003_ID(long LC019_LC003_ID) {
		this.LC019_LC003_ID = LC019_LC003_ID;
	}

	public String getLC019_IN_FIELD_VALUE() {
		return Utiles.esNulo(LC019_IN_FIELD_VALUE);

	}

	public void setLC019_IN_FIELD_VALUE(String LC019_IN_FIELD_VALUE) {
		this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
	}

	public String getLC019_IN_FIELD_SHOW() {
		return Utiles.esNulo(LC019_IN_FIELD_SHOW);

	}

	public void setLC019_IN_FIELD_SHOW(String LC019_IN_FIELD_SHOW) {
		this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
	}

	public long getLC019_IF_TYPE_PK_ID() {
		return LC019_IF_TYPE_PK_ID;

	}

	public void setLC019_IF_TYPE_PK_ID(long LC019_IF_TYPE_PK_ID) {
		this.LC019_IF_TYPE_PK_ID = LC019_IF_TYPE_PK_ID;
	}

	public boolean compare(Lc019InFieldCoreBean Object) throws Exception {
		if (this.getLC019_LC003_ID() != Object.getLC019_LC003_ID()) {
			return false;
		}
		if (!this.getLC019_IN_FIELD_VALUE().equals(Object.getLC019_IN_FIELD_VALUE())) {
			return false;
		}
		if (!this.getLC019_IN_FIELD_SHOW().equals(Object.getLC019_IN_FIELD_SHOW())) {
			return false;
		}
		if (this.getLC019_IF_TYPE_PK_ID() != Object.getLC019_IF_TYPE_PK_ID()) {
			return false;
		}
		return true;
	}

}
