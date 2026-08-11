package customBeans;

import hibernateBeans.DiligenciasPreviasBean;

public class CustomDiligenciasPreviasBean extends DiligenciasPreviasBean {
	private int hasChilds;
	
	public CustomDiligenciasPreviasBean() {
		super();
		//Por defecto no tiene hijos
		this.hasChilds = 0;
	}

	public CustomDiligenciasPreviasBean(int hasChilds) {
		super();
		this.hasChilds = hasChilds;
	}

	public int getHasChilds() {
		return hasChilds;
	}

	public void setHasChilds(int hasChilds) {
		this.hasChilds = hasChilds;
	}
}
