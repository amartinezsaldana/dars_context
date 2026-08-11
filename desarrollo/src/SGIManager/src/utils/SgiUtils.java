package utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang.StringUtils;

public class SgiUtils {
	/**
	 * Metodo que nos devuelve la lista de codigos de grupo divididos de 500 en 500.
	 * @param groupList
	 * @return
	 */
	public static String returnSplitterCodGrupoList(String groupList){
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
		String codGrupoQuery = "";
		String table = "INCIDENCES";
		if(codGrupoSplitted.size() > 1) {
			codGrupoQuery = codGrupoQuery.concat(table + ".CREATION_COD_GRUPO IN ( " + StringUtils.join(codGrupoSplitted.get(0).toArray(),"\',\'") + "\') OR ");
			for(int k = 1 ; k < codGrupoSplitted.size() - 1; k++) {
				codGrupoQuery = codGrupoQuery.concat(table +".CREATION_COD_GRUPO IN ( \'" + StringUtils.join(codGrupoSplitted.get(k).toArray(),"\',\'") + "\') OR ");
			}
			codGrupoQuery = codGrupoQuery.concat(table +".CREATION_COD_GRUPO IN ( \'" + StringUtils.join(codGrupoSplitted.get(codGrupoSplitted.size()-1).toArray(),"\',\'") + ")");
		}else {
			codGrupoQuery = codGrupoQuery.concat(table +".CREATION_COD_GRUPO IN ( " + StringUtils.join(codGrupoSplitted.get(0).toArray(),"\',\'") + ")");
		}
		return codGrupoQuery;
	}
}