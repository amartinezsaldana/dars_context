// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class HiStatesBean {

	private long HI_STATE_ID;
	private String HI_STATE_SHOW;
	private String HI_STATE_DESC;
	private String HI1_STATE_SHOW;

	public HiStatesBean() {
	}

	public HiStatesBean(long HI_STATE_ID, String HI_STATE_SHOW) {
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public HiStatesBean(long HI_STATE_ID, String HI_STATE_SHOW, String HI_STATE_DESC, String HI1_STATE_SHOW) {
		this.HI_STATE_ID = HI_STATE_ID;
		this.HI_STATE_SHOW = HI_STATE_SHOW;
		this.HI_STATE_DESC = HI_STATE_DESC;
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public long getHI_STATE_ID() {
		return HI_STATE_ID;

	}

	public void setHI_STATE_ID(long HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}

	public String getHI_STATE_SHOW() {
		return Utiles.esNulo(HI_STATE_SHOW);

	}

	public void setHI_STATE_SHOW(String HI_STATE_SHOW) {
		this.HI_STATE_SHOW = HI_STATE_SHOW;
	}

	public String getHI_STATE_DESC() {
		return Utiles.esNulo(HI_STATE_DESC);

	}

	public void setHI_STATE_DESC(String HI_STATE_DESC) {
		this.HI_STATE_DESC = HI_STATE_DESC;
	}

	public String getHI1_STATE_SHOW() {
		return Utiles.esNulo(HI1_STATE_SHOW);

	}

	public void setHI1_STATE_SHOW(String HI1_STATE_SHOW) {
		this.HI1_STATE_SHOW = HI1_STATE_SHOW;
	}

	public boolean compare(HiStatesBean Object) throws Exception {
		if (this.getHI_STATE_ID() != Object.getHI_STATE_ID()) {
			return false;
		}
		if (!this.getHI_STATE_SHOW().equals(Object.getHI_STATE_SHOW())) {
			return false;
		}
		if (!this.getHI_STATE_DESC().equals(Object.getHI_STATE_DESC())) {
			return false;
		}
		if (!this.getHI1_STATE_SHOW().equals(Object.getHI1_STATE_SHOW())) {
			return false;
		}
		return true;
	}

}
