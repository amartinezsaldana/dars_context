package utilities;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;

import org.apache.commons.lang.StringUtils;

import utilities.constants.Constants;

public class ADUtiles {
	
	private static final String OU_STR_REMOVE = "OU=";
	
	public static String getHierarchyNodeFromDN(String dsName){		
		
		String[] OUsList = dsName.split(",");
		//Eliminamos la cadena 'CN= usuario,' de la cadena obtenida del split  (OU=organizacion) -> (organizacion)
		String hNodeCode = StringUtils.remove(dsName, OUsList[0]+",");
		return hNodeCode;
	}
	
	public static String getCodGrupo(String dn){
		String codGrupo = StringUtils.substringBetween(dn, "OU=", ",");
		return codGrupo;
	}

	public static String getDnPath(String dn){
		String path = "";

		String[]partes = StringUtils.splitByWholeSeparator(dn.replace(",", " "), "OU=");
		//No tenemos en cuenta el root
		for (int i = partes.length-2; i>=0; --i){
			path+=partes[i].trim()+"/";
		}

		return path;
	}

	/**
	 * Método para recuperar el nombre de la organizacion a partir de la cadena del dsName del GRUPO
	 * @param dsName
	 * @return
	 */
	public static String getOrganizacion(String dsName){
		String organizacion = "";
		String[] OUsList = dsName.split(",");
		//organizacion = OUsList[3];
		//Eliminamos la cadena 'OU=' de la cadena obtenida del split  (OU=organizacion) -> (organizacion)
		organizacion = StringUtils.remove(OUsList[3], OU_STR_REMOVE);
		return organizacion;
	}

	/**
	 * Método para recuperar el nombre de la Unidad a partir de la cadena del dsName del GRUPO
	 * @param dsName
	 * @return
	 */
	public static String getUnidad(String dsName){
		String unidad = "";
		String[] OUsList = dsName.split(",");
		//unidad = OUsList[2];
		//Eliminamos la cadena 'OU=' de la cadena obtenida del split  (OU=unidad) -> (unidad)
		unidad = StringUtils.remove(OUsList[2], OU_STR_REMOVE);
		return unidad;
	}

	/**
	 * Método para recuperar el nombre de la especialidad a partir de la cadena del dsName del GRUPO
	 * @param dsName
	 * @return
	 */
	public static String getEspecialidad(String dsName){
		String especialidad = "";
		String[] OUsList = dsName.split(",");
		//especialidad = OUsList[1];
		//Eliminamos la cadena 'OU=' de la cadena obtenida del split  (OU=especialidad) -> (especialidad)
		especialidad = StringUtils.remove(OUsList[1], OU_STR_REMOVE);
		return especialidad;
	}

	/**
	 * Método para recuperar el nombre del grupo a partir de la cadena del dsName del GRUPO
	 * @param dsName
	 * @return
	 */
	public static String getGrupo(String dsName){

		String codGrupo = "";
		String[] OUsList = dsName.split(",");
		//codGrupo = OUsList[0];
		//Eliminamos la cadena 'OU=' de la cadena obtenida del split  (OU=codGrupo) -> (codGrupo)
		codGrupo = StringUtils.remove(OUsList[0], OU_STR_REMOVE);
		return codGrupo;
	}

	/**
	 * Método para recuperar el nombre del supergrupo a partir de la cadena del dsName
	 * @param dsName
	 * @return
	 */
	public static String getSuperGrupo(String dsName){
		String superGrupo = "";
		String[] OUsList = dsName.split(",");
		//superGrupo = OUsList[1];
		//Eliminamos la cadena 'OU=' de la cadena obtenida del split  (OU=superGrupo) -> (superGrupo)
		superGrupo = StringUtils.remove(OUsList[1], OU_STR_REMOVE);
		return superGrupo;
	}

	/**
	 * Método para recuperar el padre que contiene al grupo del directorio activo.
	 * @param dsName
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws URISyntaxException
	 * @throws Exception
	 */
	public static String getParentNodeFromGrupo(String dsName) throws FileNotFoundException, IOException, URISyntaxException, Exception{

		String padre = "";
		//Para CNP el nodo padre del grupo es la especialidad
		if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
			padre = getEspecialidad(dsName);
		}
		//Para CNP y PFN el nodo padre del grupo es el supergrupo
		else{
			padre = getSuperGrupo(dsName);
		}
		return padre;
	}
	
	//
	/**
	 * Método para recuperar el nombre de la organizacion a partir de la cadena del dsName del USUARIO
	 * @param dsName
	 * @return
	 */
	public static String getOrganizacionFromUserDN(String userDsName){
		String organizacion = "";
		String[] OUsList = userDsName.split(",");
		//Eliminamos la cadena 'OU=' de la cadena obtenida del split  (OU=organizacion) -> (organizacion)
		//Comprobamos si la lista tiene más de 2 elementos
		int length = OUsList.length;
		//cantidad de nodos DC que contiene la cadena del dsName del usuario, puede variar en funcion del cliente
		int countDC = StringUtils.countMatches(userDsName, "DC=");
		int countOU = StringUtils.countMatches(userDsName, "OU=");
		/*EJEMPLO 
		 * cadena original: CN=nombreUsuario,OU=PJ,OU=MADRID,OU=DG,OU=RootGC,DC=dars,DC=es
		 * count = 2 al buscar las ocurrencias en el String -> DC=dars,DC=es
		 * count += 2 , incrementamos en 2, para tener luego operar OU=DG,OU=RootGC*/
		//Sumamos 2 al numero de ocurrencias, de forma que siempre recuperaremos la posicion de la segunda ocurrencia empezando por la izquierda de la cadena de las OU=
		countDC += 2;
		if(countOU>=2){
			organizacion = StringUtils.remove(OUsList[length-countDC], OU_STR_REMOVE);
		}
		return organizacion;
	}
}
