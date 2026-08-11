package restResponses.base;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;

/**
 * Clase que deberá ser implementada cuando queramos añadir </br>
 * un nuevo tipo de respuesta a nuestro servicio REST.</br>
 * </br>
 * En caso de querer añadir un nuevo tipo de respuesta </br>
 * tendremos que seguir los siguientes pasos:</br>
 * </br>
 * 1- Crear la las dentro de restResponses(tendrá que heredar de esta clase)</br>
 * 2- Implementar la nueva clase creada teniendo en cuenta que la estructura </br>
 * 	  que debería seguir la creacion de la respuesta es la siguiente:</br>
 * </br>
 * 		<p>
 * 			<code>
 * 			NuevaResponse nres = nuevaResponse();</br>
 * 			nres.MetodoDeInicializacionDeDatos([params]); //Con la informacion necesaria para rellenar el json con el contenido de la respuesta</br>
 * 			nres.getResponse(); // metodo que nos devolverá la respuesta.</br>
 * 			</code>
 * 		</p>
 * 
 * En caso de Error la estructura sera la siguiente:
 * </br>
 * 		<p>
 * 			<code>
 * 			NuevaResponse nres = nuevaResponse();</br>
 * 			nres.setKOResponse(stringConError); </br>
 * 			nres.getResponse(); </br>
 * 			</code>
 * 		</p>
 * </br>
 *  
 * @author Alvaro
 *
 */
public class GenericResponse {
	protected JSONObject jsoRes;
	
	protected static Boolean RESPONSE_OK =  true;
	protected static Boolean RESPONSE_KO =  false;
	
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	public GenericResponse (){
		jsoRes = new JSONObject();
	}
	/**
	 * Metodo al que se debera llamar para obtener el json que vamos a devolver, este json tendra la siguiente estructura:
	 * 
	 * {
	 * 	"success": true/false,
	 * 	"resMsg": string con el contenido del mensaje
	 * }
	 * 
	 * @return
	 */
	public String getResponse(){
		return jsoRes.toString()+" ";
	}
	/**
	 * Esta funcion debera recibir como parametro las constantes definidas por la clase:
	 * RESPONSE_OK : si el proceso funciono correctamente
	 * RESPONSE_KO : si el proceso dio algun tipo de error
	 * 
	 * @param status
	 * @throws JSONException 
	 */
	protected void setResponseStatus(Boolean status) throws JSONException{
		try {
			jsoRes.put("success", status);
		} catch (JSONException e) {
			throw e;
		}
	}
	
	/**
	 * Mensaje para crear una respuesta erronea con el mensaje 
	 * erroneo pasado como parametro
	 * 
	 * @param errorMsg
	 * @throws JSONException 
	 */
	public void setKOResponse(String errorMsg) throws JSONException{
			setResponseStatus(RESPONSE_KO);
			jsoRes.put("resMsg",errorMsg);
	}
	
	/**
	 * Mensaje para crear una respuesta correcta con el mensaje 
	 * pasado como parametro
	 * 
	 * @param rMsg
	 * @throws JSONException 
	 */
	protected void setOKResponse(String Msg) throws JSONException{
		
		setResponseStatus(RESPONSE_OK);
		jsoRes.put("resMsg",Msg);
	}
	
	/**
	 * Mensaje para crear una respuesta correcta con el mensaje 
	 * pasado como parametro
	 * 
	 * @param rMsg
	 * @throws JSONException 
	 */
	protected void setOKResponse(JSONObject ret) throws JSONException{
		
		setResponseStatus(RESPONSE_OK);
		jsoRes.put("resMsg",ret);

	}
	
	/**
	 * Mensaje para crear una respuesta correcta con el mensaje 
	 * pasado como parametro
	 * 
	 * @param rMsg
	 * @throws JSONException 
	 */
	protected void setOKResponse(JSONArray ret) throws JSONException{
		
		setResponseStatus(RESPONSE_OK);
		jsoRes.put("resMsg",ret);

	}
}
