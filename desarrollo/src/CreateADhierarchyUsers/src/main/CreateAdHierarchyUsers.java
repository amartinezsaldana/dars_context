/**
 * 
 */
package main;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import managers.ConfigADMgr;
import managers.ConfigADMgrGC;
import managers.ExcelReaderMgr;
import tools.UtilesConfigAD;
import utilities.Utiles;
import customBeans.ADUsersBean;
import customBeans.ADUsersBeanGC;
import customBeans.ReadExcelResultBean;
import customBeans.ReadExcelResultBeanGC;

/**
 * @author DARS
 *
 */
public class CreateAdHierarchyUsers {
	/**
	 * @param MAIN PARA CNP. Descomentar esta parte para sacar jar para ellos
	 */
	public static void main(String[] args) {
		try{
			//Recuperamos los datos de conexion para el AD
			Utiles.log.infoLog("Cargamos la configuracion de conexiones del AD");
			String[] ldapServer = UtilesConfigAD.obtenerArrayProperty("ldap_server_ip");
			String ldapUserName = UtilesConfigAD.readConfig("ldap_user");
			String ldapUserPwd = UtilesConfigAD.readConfig("ldap_pwd");
			String ldapSearchBase = UtilesConfigAD.readConfig("ldap_search_base");
			
			Utiles.log.infoLog("Cargamos la localizacion del excel");
			String excelFile = UtilesConfigAD.readConfig("excel_path");
			Utiles.log.infoLog("Cargamos la columna de grupo");
			int numColGrupo = Integer.parseInt(UtilesConfigAD.readConfig("num_col_grupo"));
			Utiles.log.infoLog("Inicio lectura excel");
			ReadExcelResultBean readExcelResultBean = ExcelReaderMgr.readExcelCNP(excelFile, numColGrupo);

			Utiles.log.infoLog("Nos conectamos a AD");
			ConfigADMgr configAdMgr = new ConfigADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
			
			//Crear root
			Utiles.log.infoLog("Creamos OU Root");
			String leaId = null;
			//Añadimos la OU root
			String dnOUroot = configAdMgr.addOU(UtilesConfigAD.readConfig("ou_root_name"), ldapSearchBase, 1, leaId);
			String dnOu = "";
			String userDNadded = "";
			String groupDnAdded = "";
			Vector<ADUsersBean> listADUsersBean = new Vector<ADUsersBean>();
			
			Utiles.log.infoLog("Obtenemos los supergrupos");
			Set<String> sg = readExcelResultBean.getSuperGrupos();
			Utiles.log.infoLog("Supergrupos: " +sg.toString());
			Utiles.log.infoLog("Obtenemos los grupos");
			HashMap<String, Set<String>> grupos = readExcelResultBean.getGrupos();
			Utiles.log.infoLog("Grupos: " +grupos.toString());
			Set<String> listFromSG;
			Iterator<String> itr = sg.iterator();
			Iterator<String> itrGrupos;
			String superGroupName = "", groupName = "";
			HashMap<String, String> grupoLea = readExcelResultBean.getGrupoLea();
			HashMap<String, Vector<ADUsersBean>> usersGroup = readExcelResultBean.getListaUsuarios();
			
			Utiles.log.infoLog("Creando jerarquía...");
			while(itr.hasNext()){
				superGroupName = itr.next(); 
				//Crear supergrupo
				Utiles.log.debugLog("Procedemos a comprobar el supergrupo a insertar");
				if(superGroupName!= null && !superGroupName.isEmpty()){
					Utiles.log.debugLog("Insertando el supergrupo: "+superGroupName);
					dnOu = configAdMgr.addOU(superGroupName, dnOUroot, 2, leaId);
					listFromSG = grupos.get(superGroupName);
					itrGrupos = listFromSG.iterator();
					//Crear grupos por supergrupo
		            while (itrGrupos.hasNext()){
		            	Utiles.log.debugLog("Procedemos a comprobar el grupo a insertar");
		            	groupName = itrGrupos.next().toString();
		            	//if(groupName!= null && !groupName.isEmpty()){
			            	Utiles.log.debugLog("Insertando el grupo: "+groupName);
			            	groupDnAdded = configAdMgr.addOU(groupName, dnOu, 3, grupoLea.get(groupName));
							//Crear Usuarios por grupo
			            	listADUsersBean = usersGroup.get(groupName);
			            	for (int i = 0; listADUsersBean != null && i < listADUsersBean.size(); ++i){
			            		userDNadded = configAdMgr.addUser(listADUsersBean.get(i).getUSER_NAME(), groupDnAdded, listADUsersBean.get(i).getPASS());
			            		//Asignamos un rol al usuario
								configAdMgr.addUserToArole(userDNadded, listADUsersBean.get(i).getUSER_ROLE_NAME());
			            	}
		            	//}
		            }
				}
	        }
			
			Utiles.log.infoLog("Jerarquía creada correctamente");
			//Cerramos la conexion con el AD
			configAdMgr.close();
		}
		catch(Exception e){
			Utiles.log.infoLog("Error al crear la jerarquía");
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al crear la jerarquía en el directorio activo. "+e.getMessage(), e);
		}
	}
	/**
	 * @param MAIN PARA GC. Descomentar esta parte para sacar jar para ellos
	 */
//	public static void main(String[] args) {
//		//Recuperamos los datos de conexion para el AD
//		try {
//			Utiles.log.infoLog("Leyendo properties de conexión al directorio activo");
//			String[] ldapServer = UtilesConfigAD.obtenerArrayProperty("ldap_server_ip");
//			String ldapUserName = UtilesConfigAD.readConfig("ldap_user");
//			String ldapUserPwd = UtilesConfigAD.readConfig("ldap_pwd");
//			String ldapSearchBase = UtilesConfigAD.readConfig("ldap_search_base");
//			
//			Utiles.log.infoLog("Inicio lectura excel");
//			String excelFile = UtilesConfigAD.readConfig("excel_path");
//			int numColGrupo = Integer.parseInt(UtilesConfigAD.readConfig("num_col_grupo"));
//			ReadExcelResultBeanGC readExcelResultBeanGC = ExcelReaderMgr.readExcelGC(excelFile, numColGrupo);
//
//			HashMap<String, Vector<ADUsersBeanGC>> hashMapUsuarios = readExcelResultBeanGC.getUsuarios();
//			
//			Utiles.log.infoLog("Insertamos la jerarquía en AD");
//			ConfigADMgrGC configAdMgr = new ConfigADMgrGC(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
//			String dnOUroot = configAdMgr.addOU(UtilesConfigAD.readConfig("ou_root_name"), ldapSearchBase, 1, null);
//			
//			for (Map.Entry<String, Vector<ADUsersBeanGC>> entry : hashMapUsuarios.entrySet()) {
//			    String key = entry.getKey();
//			    Vector<ADUsersBeanGC> userList = entry.getValue();
//
//			    //Crear ous de key
//			    String ouBase = dnOUroot;//configAdMgr.getOuDN(UtilesConfigAD.readConfig("ou_root_name"), ldapSearchBase);
//			    configAdMgr.createOus(key, ouBase);
//			    //Crear usuarios de userList
//			    String codGrupo = "";
//			    for (int i = 0; i < userList.size(); ++i){
//			    	codGrupo = UtilesConfigAD.getCodGrupoFromString(userList.get(i).getCOD_GRUPO(), ouBase);
//			    	configAdMgr.addUser(userList.get(i).getUSER_NAME(), codGrupo, userList.get(i).getPASS(), userList.get(i).getDN(), userList.get(i).getUSER_ROLE_NAME());
//			    }
//			}
//			
//			Utiles.log.infoLog("Jerarquía creada correctamente");
//			//Cerramos la conexion con el AD
//			configAdMgr.close();
//		} catch (FileNotFoundException e) {
//			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al crear la jerarquía en el directorio activo. "+e.getMessage(), e);
//		} catch (IOException e) {
//			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al crear la jerarquía en el directorio activo. "+e.getMessage(), e);
//		} catch (Exception e) {
//			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al crear la jerarquía en el directorio activo. "+e.getMessage(), e);
//		}
//	}
}
