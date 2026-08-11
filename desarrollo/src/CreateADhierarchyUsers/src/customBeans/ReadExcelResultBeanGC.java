package customBeans;

import java.util.HashMap;
import java.util.Vector;

public class ReadExcelResultBeanGC {
	private HashMap<String, Vector<ADUsersBeanGC>> usuarios;
	
	public ReadExcelResultBeanGC() {
	}

	public HashMap<String, Vector<ADUsersBeanGC>> getUsuarios() {
		return usuarios;
	}

	public void setUsuarios(HashMap<String, Vector<ADUsersBeanGC>> usuarios) {
		this.usuarios = usuarios;
	}
}
