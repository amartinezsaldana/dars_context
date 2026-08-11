// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class ServiceBlocksBean {

	private long SB_ID;
	private String SERVICE_BLOCK_ID;
	private String SERVICE_BLOCK_VALUE;
	private String SERVICE_BLOCK_SHOW;
	private String SERVICE_BLOCK_DESC;
	private long SERVICE_ID;

	public ServiceBlocksBean() {
	}

	public ServiceBlocksBean(long SB_ID, String SERVICE_BLOCK_ID, String SERVICE_BLOCK_VALUE,
			String SERVICE_BLOCK_SHOW) {
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public ServiceBlocksBean(long SB_ID, String SERVICE_BLOCK_ID, String SERVICE_BLOCK_VALUE, String SERVICE_BLOCK_SHOW,
			String SERVICE_BLOCK_DESC, long SERVICE_ID) {
		this.SB_ID = SB_ID;
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
		this.SERVICE_ID = SERVICE_ID;
	}

	public long getSB_ID() {
		return SB_ID;

	}

	public void setSB_ID(long SB_ID) {
		this.SB_ID = SB_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);

	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public String getSERVICE_BLOCK_VALUE() {
		return Utiles.esNulo(SERVICE_BLOCK_VALUE);

	}

	public void setSERVICE_BLOCK_VALUE(String SERVICE_BLOCK_VALUE) {
		this.SERVICE_BLOCK_VALUE = SERVICE_BLOCK_VALUE;
	}

	public String getSERVICE_BLOCK_SHOW() {
		return Utiles.esNulo(SERVICE_BLOCK_SHOW);

	}

	public void setSERVICE_BLOCK_SHOW(String SERVICE_BLOCK_SHOW) {
		this.SERVICE_BLOCK_SHOW = SERVICE_BLOCK_SHOW;
	}

	public String getSERVICE_BLOCK_DESC() {
		return Utiles.esNulo(SERVICE_BLOCK_DESC);

	}

	public void setSERVICE_BLOCK_DESC(String SERVICE_BLOCK_DESC) {
		this.SERVICE_BLOCK_DESC = SERVICE_BLOCK_DESC;
	}

	public long getSERVICE_ID() {
		return SERVICE_ID;

	}

	public void setSERVICE_ID(long SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public boolean compare(ServiceBlocksBean Object) throws Exception {
		if (this.getSB_ID() != Object.getSB_ID()) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_ID().equals(Object.getSERVICE_BLOCK_ID())) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_VALUE().equals(Object.getSERVICE_BLOCK_VALUE())) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_SHOW().equals(Object.getSERVICE_BLOCK_SHOW())) {
			return false;
		}
		if (!this.getSERVICE_BLOCK_DESC().equals(Object.getSERVICE_BLOCK_DESC())) {
			return false;
		}
		if (this.getSERVICE_ID() != Object.getSERVICE_ID()) {
			return false;
		}
		return true;
	}

}
