// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class Lc024DiligenciaTypeBean {

	private long LC024_ID;
	private String LC024_TYPE_DESC;

	public Lc024DiligenciaTypeBean() {
	}

	public Lc024DiligenciaTypeBean(long LC024_ID) {
		this.LC024_ID = LC024_ID;
	}

	public Lc024DiligenciaTypeBean(long LC024_ID, String LC024_TYPE_DESC) {
		this.LC024_ID = LC024_ID;
		this.LC024_TYPE_DESC = LC024_TYPE_DESC;
	}

	public long getLC024_ID() {
		return LC024_ID;

	}

	public void setLC024_ID(long LC024_ID) {
		this.LC024_ID = LC024_ID;
	}

	public String getLC024_TYPE_DESC() {
		return Utiles.esNulo(LC024_TYPE_DESC);

	}

	public void setLC024_TYPE_DESC(String LC024_TYPE_DESC) {
		this.LC024_TYPE_DESC = LC024_TYPE_DESC;
	}

	public boolean compare(Lc024DiligenciaTypeBean Object) throws Exception {
		if (this.getLC024_ID() != Object.getLC024_ID()) {
			return false;
		}
		if (!this.getLC024_TYPE_DESC().equals(Object.getLC024_TYPE_DESC())) {
			return false;
		}
		return true;
	}

}
