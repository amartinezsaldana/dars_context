package utilities;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Clase que creara los elementos JSON necesarios para la carga de los arboles
 */
public class UtilesJSONParser {

	public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
    /**
     * Metodo que devolvera los hijos de un elemento del menu
     * @param url
     * @return
     * @throws JSONException 
     */
	public String getMenuChildrens(String url) throws Exception{

		log.infoLog(">>>>> Procedemos comenzar la carga del nodo, url " + url);
		
		UtilesRestConexion urc = new UtilesRestConexion(url);
		
		JSONObject jsoRestResponse = (JSONObject) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONO);

		if(jsoRestResponse.getBoolean("success")){
			JSONArray jsaRestResponse = jsoRestResponse.getJSONArray("resMsg");
			return (generateJsaForMenuChilds(jsaRestResponse)).toString();
		}else{
			throw new Exception(jsoRestResponse.getString("resMsg"));
		}
		
		
	}
	
	/**
	 * Metodo que creara todos los jsonobject que formaran los hijos de un elemento y los aNadira a un jsonarray 
	 * 
	 * @param jsaResponse
	 * @return
	 * @throws Exception 
	 */
	private JSONArray generateJsaForMenuChilds(JSONArray jsaResponse) throws Exception{
		JSONArray jsaMenu = new JSONArray();
		try{
			
			JSONObject jsoElement;
		    
		    // Recorremos todos los casos y los añadimos al jsonarray
		    for (int i=0; i < jsaResponse.length();i++)
		    {
		    	
		    	jsoElement = getJsonMenuChild(jsaResponse.getJSONObject(i));
		    	jsaMenu.put(jsoElement);
		    }
			
			return jsaMenu;
		
		}catch (Exception e) {
			throw new Exception("generateJsonCasos() >>> " + e.getMessage());
		}
	}
	
	/**
	 * Metodo que creara el jsonobjet de un hijo de un elemento
	 * @param jsoElement
	 * @return
	 * @throws JSONException
	 */
	private JSONObject getJsonMenuChild(JSONObject jsoElement) throws Exception{
		try{
			JSONObject jsoMenuElement = new JSONObject();
			
	
			
			jsoMenuElement.put("id",("m_el_"+jsoElement.get("nombre")+"_"+jsoElement.get("tipo_elemento")).replace(" ","_"));
			jsoMenuElement.put("text",jsoElement.get("nombre"));
			jsoMenuElement.put("qtip",jsoElement.get("nombre"));
			jsoMenuElement.put("iconCls",getElementTypeCss(jsoElement.getString("tipo_elemento")));
	
			jsoMenuElement.put("tipo_elemento",jsoElement.get("tipo_elemento"));
			jsoMenuElement.put("nombre",jsoElement.get("nombre"));
			jsoMenuElement.put("URL_Submenu",jsoElement.get("URL_Submenu"));
			jsoMenuElement.put("URL_Iframe",jsoElement.get("URL_Iframe"));
			jsoMenuElement.put("MSG_Iframe",jsoElement.get("MSG_Iframe"));
			jsoMenuElement.put("Contraer",jsoElement.get("Contraer"));
			
			if(jsoElement.get("URL_Submenu").equals("")){
				jsoMenuElement.put("leaf",true);
				jsoMenuElement.put("expanded",true);
				jsoMenuElement.put("children",false);
				
				
			}else{
				jsoMenuElement.put("leaf",false);
				jsoMenuElement.put("expanded",false);
			}
			
			return jsoMenuElement;
		}catch (Exception e) {
			throw new Exception("getJsonMenuChild() >>> " + e.getMessage());
		}
	}
	
	/**
	 * Metodo que inidcara que css debera tener un hijo de un elemento a partir de su tipo_elemento
	 * @param eType
	 * @return
	 * @throws Exception 
	 */
	private String getElementTypeCss(String eType) throws Exception{
		try {
			return Utiles.readConfig(eType);
		}catch (Exception e) {
			throw new Exception("getElementTypeCss() tipo: "+ eType +">>> " + e.getMessage());
		}
	}
	
	/**
	 * Metodo que devolvera los elementos del menu
	 * @return
	 * @throws Exception 
	 */
	public String getMenuElements() throws Exception{
		return getJsonMenuElemens().toString();
	}
	
	/**
	 * Metodo que obtendra el json de los elementos a partir de un archivo de configuracion
	 * @return
	 * @throws Exception 
	 */
	private JSONArray getJsonMenuElemens() throws Exception{
		return UtilesJsonFileReader.getJsaElements();
	} 
	

}
