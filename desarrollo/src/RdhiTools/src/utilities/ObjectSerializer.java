package utilities;

/**
* ObjectSerializer.java
*
* Clase de utilidad para codificar y decodificar un objeto a String empleando XML o una cadena JSON.
* Util por ejemplo para enviar el objeto a otra maquina e invocar sus metodos desde alli o para
* guardar su estado en la base de datos.
*
*
* @note Para serializar/deserializar a JSON emplea la libreria json-lib.jar.
* @note Para serializar/deserializar a XML emplea las clases de Sun XMLEncoder y XMLDecoder.
*
* TODO: soporte para otros metodos (XStream, Castor, XMLBeans, etc…)
*/

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;


public class ObjectSerializer
{

/**
 * Codifica un objeto a un String en formato XML
 *
 * @param o
 *            objeto para codificar.
 * @return un string con el objeto codificado.
 * @throws Exception
 *             Excepcion levantada en caso de error.
 */
	public static synchronized String BeanToXML(Object o) throws Exception{
		ByteArrayOutputStream bout = null;
		// serializar a xml
		bout = new ByteArrayOutputStream();
		XMLEncoder e = new XMLEncoder(bout);
		e.writeObject(o);
		e.close();
		String s = bout.toString();
		return s;
	}
	
	/**
	 * Metodo que convierte un bean en Json
	 * Se indica que no se tenga en cuenta la columna SYSTEM_USERS pq es de tipo blob
	 * Las columnas de tipo blob producen una excepcion
	 */
	public static synchronized String BeanToJSONExceptSystemUsers(Object o) throws Exception{
		JsonConfig cfg = new JsonConfig();
		//cfg.setExcludes(new String[]{"handler","hibernateLazyInitializer"});
		//Anadimos la columna SYSTEM_USERS como excepcion para que no se procese al convertirla en JSON
		cfg.setExcludes(new String[]{"SYSTEM_USERS"});
		
		//serializar a cadena json (javascript object notation)
		JSONObject jsonObject = JSONObject.fromObject(o, cfg);
		return jsonObject.toString();
	}

	public static synchronized String BeanToJSON(Object o) throws Exception{
		//serializar a cadena json (javascript object notation)
		JSONObject jsonObject = JSONObject.fromObject( o );
		return jsonObject.toString();
	}

/**
 * Crea un objeto en funcion a un XML
 *
 * @param o
 *            objeto para codificar.
 * @return un string con el objeto codificado.
 * @throws IOException 
 * @throws Exception
 *             Excepcion levantada en caso de error.
 */
	public static synchronized Object XMLToBean(String s) throws Exception {

		ByteArrayInputStream bin = null;
		XMLDecoder d = null;
		try {
			// deserializar a xml
			bin = new ByteArrayInputStream(s.getBytes());
			d = new XMLDecoder(bin);
			Object result = d.readObject();
			return result;
		}catch(Exception e) {
			throw e;
		}finally {
			if(d != null) {
				d.close();
			}
			if(bin != null) {
				bin.close();
			}
		}

	}

	public static synchronized Object JSONToBean(String json) throws Exception{
		// serializar a cadena json (javascript object notation)
		JSONObject jsonObject = JSONObject.fromObject( json );
		Object bean = JSONSerializer.toJava( jsonObject );
		return bean;
	}
	
	public static synchronized String getJsonStoreExceptSystemUser(String root, Vector beans, int numReg) throws Exception{
		String result = new String("{");
		if(numReg>=0)
			result+="\"totalCount\":\""+numReg+"\", ";
		result+="\""+root+"\":[";
		for(int i=0; i<beans.size(); i++){
			if(i>0) result+=", ";
		    	Object obj=beans.get(i);
		    	result+=ObjectSerializer.BeanToJSONExceptSystemUsers(obj);
		}
		result+="]}";
		return result;
	}

	public static synchronized String getJsonStore(String root, Vector beans) throws Exception{
		return getJsonStore(root, beans, -1);
	}

//	public static synchronized String getJsonStore(String root, Vector beans, int numReg) throws Exception{
//		String result = new String("{");
//		if(numReg>=0)
//			result+="\"totalCount\":\""+numReg+"\", ";
//		result+="\""+root+"\":[";
//		for(int i=0; i<beans.size(); i++){
//			if(i>0) result+=", ";
//		    	Object obj=beans.get(i);
//		    	result+=ObjectSerializer.BeanToJSON(obj);
//		}
//		result+="]}";
//		return result;
//	}
	public static synchronized String getJsonStore(String root, Vector beans, int numReg) throws Exception{
		JSONArray arrayObj=new JSONArray();
		for(Object obj : beans){
			JSONObject itemObj = JSONObject.fromObject(obj);
			arrayObj.add(itemObj);
		}

		JSONObject resultObj = new JSONObject();
		resultObj.put(root, arrayObj);
		resultObj.put("totalCount", numReg);

		return resultObj.toString();
	}
	
	
	/**
	 * Método para transformar un arrayList de beans en un jsonStore para usar en frontEnd
	 * @param root
	 * @param beans
	 * @param numReg
	 * @return
	 * @throws Exception
	 */
	public static synchronized String getJsonStore(String root, ArrayList<?> beans, int numReg) throws Exception{
		JSONArray arrayObj=new JSONArray();
		for(Object obj : beans){
			JSONObject itemObj = JSONObject.fromObject(obj);
			arrayObj.add(itemObj);
		}

		JSONObject resultObj = new JSONObject();
		resultObj.put(root, arrayObj);
		resultObj.put("totalCount", numReg);

		return resultObj.toString();
	}
	
	public static synchronized String getJsonBeanStore(String root, Object bean) throws Exception{
		String result = new String("{");
		int numReg = 1;
		result+="\"totalCount\":\""+numReg+"\", ";
		result+="\""+root+"\":[";
		result+=ObjectSerializer.BeanToJSON(bean);
		result+="]}";
		return result;
	}
	
	
	/**
	 * Nuevo metodo para convertir a JSON la informacion extraida de BD. Necesaria para las fechas en formato Timestamp
	 * 
	 * @param root
	 * @param beans
	 * @param numReg
	 * @return
	 * @throws Exception
	 */
	public static synchronized String getGsonStore(String root, ArrayList<?> beans, int numReg) throws Exception{
		JsonArray arrayObj = new JsonArray();
		for (Object obj : beans) {
			GsonBuilder gbuild = new GsonBuilder();
			gbuild.serializeSpecialFloatingPointValues();
			Gson gson = gbuild.create();
			JsonParser parser = new JsonParser();
			JsonElement element = parser.parse(gson.toJson(obj));
			arrayObj.add(element);
		}

		JsonObject resultObj = new JsonObject();
		resultObj.add(root, arrayObj);
		resultObj.addProperty("totalCount", numReg);

		return resultObj.toString();
	}
}