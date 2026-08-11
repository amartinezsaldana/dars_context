package restResponses;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import restResponses.base.GenericResponse;

/**
 * Tipo de respuesta del servicio rest para los elementos del menu
 * 
 * {
 * 	"success": true/false,
 * 	"resMsg": [
 * 		{
 * 			"tipo_elemento"	: tipo de elemento a mostrar, se utilizara para parsear el css,
 * 			"nombre"       	: nombre a mostrar,
 * 			"URL_Submenu"	: url que habrá que consultar si el elemento tiene submenus,
 * 			"URL_Iframe"	: url que habrá que abrir al hacer clic,
 * 			"MSG_Iframe"	: mensaje que se enviará al iframe. esto implicará una integracion con la regleta por parte del iframe,
 * 			"Contraer"		: boolean que indicara si se debe contraer el menu al abrir el iframe o no
 * 		}
 * 	]
 * }	
 * 
 * @author Alvaro
 *
 */
public class MenuElementResponse extends GenericResponse {
	private JSONArray jsaElementos;
	
	public MenuElementResponse(){
		super();
		jsaElementos = new JSONArray();
	}
	
	public void addElement(String tipo_elemento, String nombre, String url_submenu, String url_iframe, String msg_iframe, boolean contraer) throws JSONException{
		JSONObject jsoEl = new JSONObject();
		jsoEl.put("tipo_elemento", tipo_elemento);
		jsoEl.put("nombre", nombre);
		jsoEl.put("URL_Submenu", url_submenu);
		jsoEl.put("URL_Iframe", url_iframe);
		jsoEl.put("MSG_Iframe", msg_iframe);
		jsoEl.put("Contraer", contraer);
		
		jsaElementos.put(jsoEl);
	}
	
	public String getElementsResponse() throws JSONException{
		setOKResponse(jsaElementos);
		return getResponse();
	}
	
}
