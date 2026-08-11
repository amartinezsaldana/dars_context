// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Fc003DestinatariosBean {

	private long FC003_ID;
	private long FC003_CSP_ID;
	private long FC003_MC_ID;
	private long FC003_FC001_ID;
	private long FC003_INFO_PATH_ID;
	private long FC003_FC002_ID;

	public Fc003DestinatariosBean() {
	}

	public Fc003DestinatariosBean(long FC003_ID, long FC003_FC001_ID, long FC003_INFO_PATH_ID, long FC003_FC002_ID) {
		this.FC003_ID = FC003_ID;
		this.FC003_FC001_ID = FC003_FC001_ID;
		this.FC003_INFO_PATH_ID = FC003_INFO_PATH_ID;
		this.FC003_FC002_ID = FC003_FC002_ID;
	}

	public Fc003DestinatariosBean(long FC003_ID, long FC003_CSP_ID, long FC003_MC_ID, long FC003_FC001_ID,
			long FC003_INFO_PATH_ID, long FC003_FC002_ID) {
		this.FC003_ID = FC003_ID;
		this.FC003_CSP_ID = FC003_CSP_ID;
		this.FC003_MC_ID = FC003_MC_ID;
		this.FC003_FC001_ID = FC003_FC001_ID;
		this.FC003_INFO_PATH_ID = FC003_INFO_PATH_ID;
		this.FC003_FC002_ID = FC003_FC002_ID;
	}

	public long getFC003_ID() {
		return FC003_ID;

	}

	public void setFC003_ID(long FC003_ID) {
		this.FC003_ID = FC003_ID;
	}

	public long getFC003_CSP_ID() {
		return FC003_CSP_ID;

	}

	public void setFC003_CSP_ID(long FC003_CSP_ID) {
		this.FC003_CSP_ID = FC003_CSP_ID;
	}

	public long getFC003_MC_ID() {
		return FC003_MC_ID;

	}

	public void setFC003_MC_ID(long FC003_MC_ID) {
		this.FC003_MC_ID = FC003_MC_ID;
	}

	public long getFC003_FC001_ID() {
		return FC003_FC001_ID;

	}

	public void setFC003_FC001_ID(long FC003_FC001_ID) {
		this.FC003_FC001_ID = FC003_FC001_ID;
	}

	public long getFC003_INFO_PATH_ID() {
		return FC003_INFO_PATH_ID;

	}

	public void setFC003_INFO_PATH_ID(long FC003_INFO_PATH_ID) {
		this.FC003_INFO_PATH_ID = FC003_INFO_PATH_ID;
	}

	public long getFC003_FC002_ID() {
		return FC003_FC002_ID;

	}

	public void setFC003_FC002_ID(long FC003_FC002_ID) {
		this.FC003_FC002_ID = FC003_FC002_ID;
	}

	public boolean compare(Fc003DestinatariosBean Object) throws Exception {
		if (this.getFC003_ID() != Object.getFC003_ID()) {
			return false;
		}
		if (this.getFC003_CSP_ID() != Object.getFC003_CSP_ID()) {
			return false;
		}
		if (this.getFC003_MC_ID() != Object.getFC003_MC_ID()) {
			return false;
		}
		if (this.getFC003_FC001_ID() != Object.getFC003_FC001_ID()) {
			return false;
		}
		if (this.getFC003_INFO_PATH_ID() != Object.getFC003_INFO_PATH_ID()) {
			return false;
		}
		if (this.getFC003_FC002_ID() != Object.getFC003_FC002_ID()) {
			return false;
		}
		return true;
	}

}
