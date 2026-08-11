// Generated 13-nov-2019 17:38:28 by Hibernate Tools 4.0.1.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Lc033OficioStatesBean {

	private long LC033_ID;
	private String LC033_STATE_NAME;
	private String LC033_STATE_DESC;

	public Lc033OficioStatesBean() {
	}

	public Lc033OficioStatesBean(long LC033_ID) {
		this.LC033_ID = LC033_ID;
	}

	public Lc033OficioStatesBean(long LC033_ID, String LC033_STATE_NAME, String LC033_STATE_DESC) {
		this.LC033_ID = LC033_ID;
		this.LC033_STATE_NAME = LC033_STATE_NAME;
		this.LC033_STATE_DESC = LC033_STATE_DESC;
	}

	public long getLC033_ID() {
		return LC033_ID;

	}

	public void setLC033_ID(long LC033_ID) {
		this.LC033_ID = LC033_ID;
	}

	public String getLC033_STATE_NAME() {
		return Utiles.esNulo(LC033_STATE_NAME);

	}

	public void setLC033_STATE_NAME(String LC033_STATE_NAME) {
		this.LC033_STATE_NAME = LC033_STATE_NAME;
	}

	public String getLC033_STATE_DESC() {
		return Utiles.esNulo(LC033_STATE_DESC);

	}

	public void setLC033_STATE_DESC(String LC033_STATE_DESC) {
		this.LC033_STATE_DESC = LC033_STATE_DESC;
	}

	public boolean compare(Lc033OficioStatesBean Object) throws Exception {
		if (this.getLC033_ID() != Object.getLC033_ID()) {
			return false;
		}
		if (!this.getLC033_STATE_NAME().equals(Object.getLC033_STATE_NAME())) {
			return false;
		}
		if (!this.getLC033_STATE_DESC().equals(Object.getLC033_STATE_DESC())) {
			return false;
		}
		return true;
	}

}
