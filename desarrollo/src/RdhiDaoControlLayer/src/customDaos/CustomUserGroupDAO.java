package customDaos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.StringUtils;

public class CustomUserGroupDAO{
	private int id;
	private String userGroupShort;
	private String userGroupLong;
	
	public CustomUserGroupDAO(int id, String userGroupShort, String userGroupLong) {
		this.id = id;
		this.userGroupShort = userGroupShort;
		this.userGroupLong = userGroupLong;
		
	}
	public String getUserGroupShort() {
		return userGroupShort;
	}
	public void setUserGroupShort(String userGroupShort) {
		this.userGroupShort = userGroupShort;
	}
	public String getUserGroupLong() {
		return userGroupLong;
	}
	public void setUserGroupLong(String userGroupLong) {
		this.userGroupLong = userGroupLong;
	}
	/**
	 * Metodo que nos devuelve la lista de codigos de grupo divididos de 500 en 500.
	 * @param groupList
	 * @return
	 */
	public static List<List<String>> returnSplitterCodGrupoList(String groupList){
		List<List<String>> codGrupoSplitted = new ArrayList<List<String>>();
		int i = 0, j = 0;
		
		String tokens[] = groupList.split("\',\'");
		while(j != tokens.length) {
			j = j + 500;
			if(j > tokens.length) {
				j = tokens.length;
			}
			codGrupoSplitted.add(Arrays.asList(tokens).subList(i, j));
			i = i + 500;
		}
		return codGrupoSplitted;
	}
	/**
	 * Metodo que nos construye una query sobre los COD_GRUPO de una tabla de 500 en 500.
	 */
	public static String userGroupsQueryBuilder(String groupList,String table) {
		List<List<String>> codGrupoSplitted = returnSplitterCodGrupoList(groupList);
		String codGrupoQuery = "";
		if(codGrupoSplitted.size() > 1) {
			codGrupoQuery = codGrupoQuery.concat(table + ".COD_GRUPO IN ( " + StringUtils.join(codGrupoSplitted.get(0).toArray(),"\',\'") + "\') OR ");
			for(int i = 1 ; i < codGrupoSplitted.size() - 1; i++) {
				codGrupoQuery = codGrupoQuery.concat(table +".COD_GRUPO IN ( \'" + StringUtils.join(codGrupoSplitted.get(i).toArray(),"\',\'") + "\') OR ");
			}
			codGrupoQuery = codGrupoQuery.concat(table +".COD_GRUPO IN ( \'" + StringUtils.join(codGrupoSplitted.get(codGrupoSplitted.size()-1).toArray(),"\',\'") + ")");
		}else {
			codGrupoQuery = codGrupoQuery.concat(table +".COD_GRUPO IN ( " + StringUtils.join(codGrupoSplitted.get(0).toArray(),"\',\'") + ")");
		}
		return codGrupoQuery;
	}
	
	//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//	/****************Metodos para la gestion de grupos usuario 2.0****************/
//	/**
//	 * Metodo que nos construye una query sobre los COD_GRUPO de una tabla de 500 en 500.
//	 */
//	public static String userGroupsQueryBuilderFromTest(String groupList) {
//		List<List<String>> codGrupoSplitted = returnSplitterCodGrupoList(groupList);
//		String codGrupoQuery = "";
//		if(codGrupoSplitted.size() > 1) {
//			codGrupoQuery = codGrupoQuery.concat(" AD_OU_STR IN ( " + StringUtils.join(codGrupoSplitted.get(0).toArray(),"\',\'") + "\') OR ");
//			for(int i = 1 ; i < codGrupoSplitted.size() - 1; i++) {
//				codGrupoQuery = codGrupoQuery.concat(" AD_OU_STR IN ( \'" + StringUtils.join(codGrupoSplitted.get(i).toArray(),"\',\'") + "\') OR ");
//			}
//			codGrupoQuery = codGrupoQuery.concat(" AD_OU_STR IN ( \'" + StringUtils.join(codGrupoSplitted.get(codGrupoSplitted.size()-1).toArray(),"\',\'") + ")");
//		}else {
//			codGrupoQuery = codGrupoQuery.concat(" AD_OU_STR IN ( " + StringUtils.join(codGrupoSplitted.get(0).toArray(),"\',\'") + ")");
//		}
//		return codGrupoQuery;
//	}
	
	
}
