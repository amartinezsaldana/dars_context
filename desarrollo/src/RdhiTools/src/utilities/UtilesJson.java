package utilities;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;

import net.sf.json.JSONArray;
import net.sf.json.JSONException;
import net.sf.json.JSONObject;

public class UtilesJson {
	public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
    
    public static synchronized JSONArray beanToJsonArrayForUsersHierarchy(String bean, String usersBean, int level) throws Exception {
		JSONObject jsonObject = null, jsonUserObject = null;
		JSONArray jArray = null, jUserArray = null;
		JSONObject jsoElement = null;
		JSONArray jArrayRes = null;
		
		log.infoLog("Convirtiendo beans en un arrayJson");
		
		try {
			//Pasamos el string a un objeto Json
			jsonObject = JSONObject.fromObject(bean);
			//obtenemos el array de json cuyo nodo raiz es registros
			jArray = jsonObject.getJSONArray("registros");
			
			jsonUserObject = JSONObject.fromObject(usersBean);
			//obtenemos el array de json cuyo nodo raiz es registros
			jUserArray = jsonUserObject.getJSONArray("registros");
			
			jArrayRes = new JSONArray();
			
			int userLevel = Integer.parseInt(Utiles.readConfig("LevelUser", "DwmsConfig"));
		
			//Comprobamos si no recibimos nada de bd para no cargar informacion en el json
			JSONObject obj = new JSONObject();
			if (jArray.size() > 0){
				obj = (JSONObject) jArray.get(0);
				
				if (!obj.isNullObject()){
					// Recorremos todos los casos y los añadimos al jsonarray
					log.infoLog("Creando Json para el nodo hijo a expandir");
				    for (int i=0; i < jArray.size();i++)
				    {
				    	//cargamos los hijso del nodo a expandir
				    	jsoElement = getJsonOUTreeChild(jArray.getJSONObject(i), level);
				    	jArrayRes.add(jsoElement);
				    }
				}
			}
			
			if (jUserArray.size() > 0){
				obj = (JSONObject) jUserArray.get(0);
				if (!obj.isNullObject()){
				    log.infoLog("Creando Json con los usuarios para el nodo");
				    for (int i=0; i < jUserArray.size();i++)
				    {
				    	//Pasamos el nivel usuario para esa ou
				    	jsoElement = getJsonUserChild(jUserArray.getJSONObject(i), userLevel);
				    	jArrayRes.add(jsoElement);
				    }
				}
			}
			
			log.infoLog("Array creado correctamente");
		} catch (NumberFormatException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw e;
		}
		
	    return jArrayRes;
	}
	
	public static synchronized JSONArray beanToJsonArrayForRequests(String bean, int level) throws Exception {
		JSONObject jsonObject = null;
		JSONArray jArray = null;
		JSONObject jsoElement = null;
		JSONArray jArrayRes = null;
		
		log.infoLog("Convirtiendo beans en un arrayJson");
		
		try {
			//Pasamos el string a un objeto Json
			jsonObject = JSONObject.fromObject(bean);
			//obtenemos el array de json cuyo nodo raiz es registros
			jArray = jsonObject.getJSONArray("registros");
			jArrayRes = new JSONArray();
			
			//Comprobamos si no recibimos nada de bd para no cargar informacion en el json
			JSONObject obj = new JSONObject();
			if (jArray.size() > 0){
				obj = (JSONObject) jArray.get(0);
				
				if (!obj.isNullObject()){
					if (level >= Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig"))){
						//Carga de diligencias previas
					    // Recorremos todos los casos y los añadimos al jsonarray
						log.infoLog("Creando Json para el nodo root");
					    for (int i=0; i < jArray.size();i++)
					    {
					    	jsoElement = getJsonTreeChildForRequests(jArray.getJSONObject(i), level);
					    	jArrayRes.add(jsoElement);
					    }
					}
					else{
						// Recorremos todos los casos y los añadimos al jsonarray
						log.infoLog("Creando Json para el nodo hijo a expandir");
					    for (int i=0; i < jArray.size();i++)
					    {
					    	//cargamos los hijso del nodo a expandir
					    	jsoElement = getJsonOUTreeChild(jArray.getJSONObject(i), level);
					    	jArrayRes.add(jsoElement);
					    }
					}
				}
			}
			
			log.infoLog("Array creado correctamente");
		} catch (NumberFormatException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw e;
		}
		
	    return jArrayRes;
	}
	
	public static JSONObject getJsonUserChild(JSONObject jsoElement, int level) throws JSONException{
		JSONObject jsoMenuElement = new JSONObject();

		Utiles.log.debugLog("Creando nodo con al información del usuario");
		jsoMenuElement = setJsonNode((String)jsoElement.get("USER_NAME"), "Rol: "+(String)jsoElement.get("USER_ROLE_NAME"), String.valueOf(jsoElement.get("USER_NAME")), getUserIconCss((String)jsoElement.get("USER_ROLE_NAME")), 0, level);
				
		return jsoMenuElement;
	}
	
	public static JSONObject getJsonOUTreeChild(JSONObject jsoElement, int level) throws JSONException{
		JSONObject jsoMenuElement = new JSONObject();

		//FIXME Psar parametros correctos
		Utiles.log.debugLog("Creando nodo con la información de la OU");
		boolean hasChilds = (Boolean)jsoElement.get("OU_HAS_CHILDS");
		jsoMenuElement = setJsonNode((String)jsoElement.get("OU_NAME"), (String)jsoElement.get("OU_NAME"), String.valueOf(jsoElement.get("DN_NAME")), "iconCls", hasChilds, (Integer)jsoElement.get("OU_LEVEL"));
				
		return jsoMenuElement;
	}
	
	public static JSONObject getJsonTreeChildForRequests(JSONObject jsoElement, int level) throws JSONException{
		JSONObject jsoMenuElement = new JSONObject();
		try {
			if (level == Integer.parseInt(Utiles.readConfig("LevelGrupo", "DwmsConfig"))){
				//cargamos las diligencias previas
				jsoMenuElement = setJsonNode((String)jsoElement.get("DILIG_PREV_NAME"), (String)jsoElement.get("DILIG_PREV_NAME"), String.valueOf(jsoElement.get("DILIG_PREV_ID")), String.valueOf(jsoElement.get("ICON_CLS_NODE")), (Integer)jsoElement.get("hasChilds"), Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig")));
			}
			else if(level == Integer.parseInt(Utiles.readConfig("LevelDiligPrev", "DwmsConfig"))){
				//cargamos los mandamientos
				jsoMenuElement = setJsonNode((String)jsoElement.get("WARRANT_ID_XML"), (String)jsoElement.get("WARRANT_ID_XML"), String.valueOf(jsoElement.get("WARRANT_PK_ID")), String.valueOf(jsoElement.get("ICON_CLS_NODE")), (Integer)jsoElement.get("hasChilds"), Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")));
			}
			else if(level == Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig"))){
				//cargamos el nodo ficticio
				int nodeLevel = Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig"));
				if (((String)jsoElement.get("TEXT_NODE")).equals("ILC")){
					nodeLevel = Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig"));
				}
				jsoMenuElement = setJsonNode((String)jsoElement.get("TEXT_NODE"), (String)jsoElement.get("QTIP_NODE"), String.valueOf(jsoElement.get("ID_NODE")), String.valueOf(jsoElement.get("ICON_CLS_NODE")), (Integer)jsoElement.get("HAS_CHILDS"), nodeLevel);
			}
			else if(level == Integer.parseInt(Utiles.readConfig("LevelCDFolder", "DwmsConfig"))){
				//cargamos las peticiones
				jsoMenuElement = setJsonNode((String)jsoElement.get("REQUEST_NUMBER"), (String)jsoElement.get("REQUEST_NUMBER"), String.valueOf(jsoElement.get("SENT_REQUEST_PK_ID")), "requestIcon", 0, Integer.parseInt(Utiles.readConfig("LevelCDReq", "DwmsConfig")));
			}
			else if(level == Integer.parseInt(Utiles.readConfig("LevelIlcFolder", "DwmsConfig"))){
				//cargamos las peticiones
				jsoMenuElement = setJsonNode((String)jsoElement.get("LIID"), (String)jsoElement.get("LIID"), String.valueOf(jsoElement.get("HI1_REQUEST_PK_ID")), "requestIcon", 0, Integer.parseInt(Utiles.readConfig("LevelIlcReq", "DwmsConfig")));
			}
		} catch (NumberFormatException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		}
		
		return jsoMenuElement;
	}
	
	/**
	 * Metodo que crea el nodo con los parametros recibidos
	 * 
	 * @param text Valor que se muestra en el nodo
	 * @param qtip 
	 * @param nodeId Id del nodo
	 * @param iconCls
	 * @param hasChilds
	 * @param level
	 * @return
	 */
	//TODO Unificar los dos metodos en uno
	private static JSONObject setJsonNode(String text, String qtip, String nodeId, String iconCls, int hasChilds, int level) {
		JSONObject jsonNode = new JSONObject();
		
		try {
			//Creamos un nodo con la informacion que recibimos 
			jsonNode.put("text", text);
			jsonNode.put("qtip", qtip);
			jsonNode.put("nodeId", nodeId);
			jsonNode.put("iconCls",iconCls);
			//si el nodo tiene hijos, permitiremos expandirlo
			if (hasChilds > 0) {
				jsonNode.put("leaf",false);
				jsonNode.put("expanded",false);
				jsonNode.put("children","[]");
				jsonNode.put("last_node",false);
			}
			else {
				jsonNode.put("leaf",true);
				jsonNode.put("expanded",true);
				jsonNode.put("children",null);
				jsonNode.put("last_node",true);
			}
	
			jsonNode.put("Level",level);
			
			//En los nodos de peticiones aniadimos el check
			if (level == Integer.parseInt(Utiles.readConfig("LevelCDReq", "DwmsConfig"))
					|| level == Integer.parseInt(Utiles.readConfig("LevelIlcReq", "DwmsConfig"))
					|| hasChilds > 0 && level >= Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")))
				jsonNode.put("checked",false);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		}
		
		return jsonNode;
	}
	
	/**
	 * Metodo que crea el nodo con los parametros recibidos
	 * 
	 * @param text Valor que se muestra en el nodo
	 * @param qtip 
	 * @param nodeId Id del nodo
	 * @param iconCls
	 * @param hasChilds
	 * @param level
	 * @return
	 */
	private static JSONObject setJsonNode(String text, String qtip, String nodeId, String iconCls, boolean hasChilds, int level) {
		JSONObject jsonNode = new JSONObject();
		
		try{
			//Creamos un nodo con la informacion que recibimos 
			jsonNode.put("text", text);
			jsonNode.put("qtip", qtip);
			jsonNode.put("nodeId", nodeId);
			jsonNode.put("iconCls",iconCls);
			//si el nodo tiene hijos, permitiremos expandirlo
			if (hasChilds) {
				jsonNode.put("leaf",false);
				jsonNode.put("expanded",false);
				jsonNode.put("children","[]");
				jsonNode.put("last_node",false);
			}
			else {
				jsonNode.put("leaf",true);
				jsonNode.put("expanded",true);
				jsonNode.put("children",null);
				jsonNode.put("last_node",true);
			}
	
			jsonNode.put("Level",level);
			
			String org = Utiles.readConfig("organization", "DwmsConfig");
			
			//En los nodos de peticiones aniadimos el check
			if (level == Integer.parseInt(Utiles.readConfig("LevelCDReq", "DwmsConfig"))
					|| hasChilds && level == Integer.parseInt(Utiles.readConfig("LevelWarrants", "DwmsConfig")))
				jsonNode.put("checked",false);
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (IOException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
			throw new JSONException(e.getMessage());
		}
		
		return jsonNode;
	}
	
	/**
	 * Método para obtener el icono para el nodo usuario dependiendo del rol
	 * 
	 * @param roleId
	 * @return
	 */
	private static String getUserIconCss (String roleName){
		String css = "operadorIcon";
		try {
			String role = Utiles.readConfig("RolSuperAdmin", "DwmsConfig");
			if(roleName.equalsIgnoreCase(role)){
				css = "superAdministradorIcon";
			}
			
			role = Utiles.readConfig("RolAdmin", "DwmsConfig");
			if(roleName.equalsIgnoreCase(role)){
				css = "administradorIcon";
			}
			
			role = Utiles.readConfig("RolGestorUsuarios", "DwmsConfig");
			if(roleName.equalsIgnoreCase(role)){
				css = "supervisorIcon";
			}
			
			role = Utiles.readConfig("RolOperador", "DwmsConfig");
			if(roleName.equalsIgnoreCase(role)){
				css = "operadorIcon";
			}
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
		} catch (IOException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
		} catch (Exception e) {
			Utiles.logError.errorLog(UtilesJson.class, e.getMessage(), e);
		}
		finally{
			//Por defecto devolvemos el icono para el usuario basico
			return css;
		}
	}
	
	/**
	 * Método para obtener la lista de valores de la key contenidas en un jsonArray
	 * @param roleId
	 * @return
	 */
	public static ArrayList<String> getKeyValueListFromJson(JSONArray jsArray, String key) throws Exception{
		
		ArrayList<String> lista = new ArrayList<String>();
		
		for(Object jsonObjAux: jsArray){
			JSONObject jsonObj  = (JSONObject) jsonObjAux;
			lista.add(jsonObj.getString(key));
	    }		
		return lista;
	}
}
