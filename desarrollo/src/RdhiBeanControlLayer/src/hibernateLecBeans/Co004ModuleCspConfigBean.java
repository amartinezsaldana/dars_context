// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Co004ModuleCspConfigBean {

	private Co004ModuleCspConfigBeanID id;
	private long CO004_HIDDEN;
	private long CO004_CSP_HOST_ID;
	private long CO004_STANDARD;

	public Co004ModuleCspConfigBean() {
	}

	public Co004ModuleCspConfigBean(Co004ModuleCspConfigBeanID id, long CO004_HIDDEN, long CO004_STANDARD) {
		this.id = id;
		this.CO004_HIDDEN = CO004_HIDDEN;
		this.CO004_STANDARD = CO004_STANDARD;
	}

	public Co004ModuleCspConfigBean(Co004ModuleCspConfigBeanID id, long CO004_HIDDEN, long CO004_CSP_HOST_ID,
			long CO004_STANDARD) {
		this.id = id;
		this.CO004_HIDDEN = CO004_HIDDEN;
		this.CO004_CSP_HOST_ID = CO004_CSP_HOST_ID;
		this.CO004_STANDARD = CO004_STANDARD;
	}

	public Co004ModuleCspConfigBeanID getId() {
		return id;

	}

	public void setId(Co004ModuleCspConfigBeanID id) {
		this.id = id;
	}

	public long getCO004_HIDDEN() {
		return CO004_HIDDEN;

	}

	public void setCO004_HIDDEN(long CO004_HIDDEN) {
		this.CO004_HIDDEN = CO004_HIDDEN;
	}

	public long getCO004_CSP_HOST_ID() {
		return CO004_CSP_HOST_ID;

	}

	public void setCO004_CSP_HOST_ID(long CO004_CSP_HOST_ID) {
		this.CO004_CSP_HOST_ID = CO004_CSP_HOST_ID;
	}

	public long getCO004_STANDARD() {
		return CO004_STANDARD;

	}

	public void setCO004_STANDARD(long CO004_STANDARD) {
		this.CO004_STANDARD = CO004_STANDARD;
	}

	public boolean compare(Co004ModuleCspConfigBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		if (this.getCO004_HIDDEN() != Object.getCO004_HIDDEN()) {
			return false;
		}
		if (this.getCO004_CSP_HOST_ID() != Object.getCO004_CSP_HOST_ID()) {
			return false;
		}
		if (this.getCO004_STANDARD() != Object.getCO004_STANDARD()) {
			return false;
		}
		return true;
	}

}
