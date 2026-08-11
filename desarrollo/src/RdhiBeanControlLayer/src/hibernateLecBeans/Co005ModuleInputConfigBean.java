// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

//import util.Utiles;
import utilities.Utiles;

public class Co005ModuleInputConfigBean {

	private Co005ModuleInputConfigBeanID id;
	private long CO005_IMPLEMENTS;

	public Co005ModuleInputConfigBean() {
	}

	public Co005ModuleInputConfigBean(Co005ModuleInputConfigBeanID id) {
		this.id = id;
	}

	public Co005ModuleInputConfigBean(Co005ModuleInputConfigBeanID id, long CO005_IMPLEMENTS) {
		this.id = id;
		this.CO005_IMPLEMENTS = CO005_IMPLEMENTS;
	}

	public Co005ModuleInputConfigBeanID getId() {
		return id;

	}

	public void setId(Co005ModuleInputConfigBeanID id) {
		this.id = id;
	}

	public long getCO005_IMPLEMENTS() {
		return CO005_IMPLEMENTS;

	}

	public void setCO005_IMPLEMENTS(long CO005_IMPLEMENTS) {
		this.CO005_IMPLEMENTS = CO005_IMPLEMENTS;
	}

	public boolean compare(Co005ModuleInputConfigBean Object) throws Exception {

		if (!this.getId().compare(Object.getId())) {
			return false;
		}

		if (this.getCO005_IMPLEMENTS() != Object.getCO005_IMPLEMENTS()) {
			return false;
		}
		return true;
	}

}
