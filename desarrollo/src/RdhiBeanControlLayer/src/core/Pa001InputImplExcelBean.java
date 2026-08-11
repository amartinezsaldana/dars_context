// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Pa001InputImplExcelBean {

	private long PA001_INPUT_TYPE_ID;
	private long PA001_IMPLEMENTS;
	private long PA001_RS001_ID;

	public Pa001InputImplExcelBean() {
	}

	public Pa001InputImplExcelBean(long PA001_INPUT_TYPE_ID, long PA001_RS001_ID) {
		this.PA001_INPUT_TYPE_ID = PA001_INPUT_TYPE_ID;
		this.PA001_RS001_ID = PA001_RS001_ID;
	}

	public Pa001InputImplExcelBean(long PA001_INPUT_TYPE_ID, long PA001_IMPLEMENTS, long PA001_RS001_ID) {
		this.PA001_INPUT_TYPE_ID = PA001_INPUT_TYPE_ID;
		this.PA001_IMPLEMENTS = PA001_IMPLEMENTS;
		this.PA001_RS001_ID = PA001_RS001_ID;
	}

	public long getPA001_INPUT_TYPE_ID() {
		return PA001_INPUT_TYPE_ID;

	}

	public void setPA001_INPUT_TYPE_ID(long PA001_INPUT_TYPE_ID) {
		this.PA001_INPUT_TYPE_ID = PA001_INPUT_TYPE_ID;
	}

	public long getPA001_IMPLEMENTS() {
		return PA001_IMPLEMENTS;

	}

	public void setPA001_IMPLEMENTS(long PA001_IMPLEMENTS) {
		this.PA001_IMPLEMENTS = PA001_IMPLEMENTS;
	}

	public long getPA001_RS001_ID() {
		return PA001_RS001_ID;

	}

	public void setPA001_RS001_ID(long PA001_RS001_ID) {
		this.PA001_RS001_ID = PA001_RS001_ID;
	}

	public boolean compare(Pa001InputImplExcelBean Object) throws Exception {
		if (this.getPA001_INPUT_TYPE_ID() != Object.getPA001_INPUT_TYPE_ID()) {
			return false;
		}
		if (this.getPA001_IMPLEMENTS() != Object.getPA001_IMPLEMENTS()) {
			return false;
		}
		if (this.getPA001_RS001_ID() != Object.getPA001_RS001_ID()) {
			return false;
		}
		return true;
	}

}
