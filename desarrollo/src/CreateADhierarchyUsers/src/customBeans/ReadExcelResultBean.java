package customBeans;

import java.util.HashMap;
import java.util.Set;
import java.util.Vector;

public class ReadExcelResultBean {
	private Set<String> superGrupos;
	private HashMap<String, Set<String>> grupos;
	private HashMap<String, Vector<ADUsersBean>> listaUsuarios;
	private HashMap<String, String> grupoLea;
	
	public ReadExcelResultBean() {
		// TODO Auto-generated constructor stub
	}

	public Set<String> getSuperGrupos() {
		return superGrupos;
	}

	public void setSuperGrupos(Set<String> superGrupos) {
		this.superGrupos = superGrupos;
	}

	public HashMap<String, Set<String>> getGrupos() {
		return grupos;
	}

	public void setGrupos(HashMap<String, Set<String>> grupos) {
		this.grupos = grupos;
	}

	public HashMap<String, Vector<ADUsersBean>> getListaUsuarios() {
		return listaUsuarios;
	}

	public void setListaUsuarios(HashMap<String, Vector<ADUsersBean>> listaUsuarios) {
		this.listaUsuarios = listaUsuarios;
	}

	public HashMap<String, String> getGrupoLea() {
		return grupoLea;
	}

	public void setGrupoLea(HashMap<String, String> grupoLea) {
		this.grupoLea = grupoLea;
	}
}
