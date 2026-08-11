package utilities;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Clase que creara las conexiones al servicio rest
 * Ej.:
 * 		UtilesRestConexion urc = new UtilesRestConexion(<url>);
 *      urc.aniadeParametro(<nombreParametro>,<valorParametro>)
 *		JSONArray jsaRestResponse = (JSONArray) urc.execute(UtilesRestConexion.MGET, UtilesRestConexion.RJSONA); 
 * 
 * Este ejemplo preguntara a la <url> mediante el metodo GET, utiliando el parametro <nombreParametro> con el valor <valorParametro>, esperando que le devuelva un JSONArray
 * @author DARS
 *
 */
public class UtilesRestConexion {
	
	public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	/******** Constantes para execute **********/
	/**
	 * Constantes para el metodo de descargas
	 */
	public static final int MGET =1;
	public static final int MPOST=2;
	
	/**
	 * Constantes para el tipo de respuesta que esperas
	 */
	public static final int RJSONA=3;//jsonarray
	public static final int RSTRING=7;//string
	public static final int RJSONO=8;//jsnobject
	
	/**************************************/
	
	private String url;
	private int    n_parametros=0;
	private String parametros="?";
	private JSONObject parameters_post;
	private HttpGet httpget=null;
	private HttpPost httppost=null;
	private HttpResponse response;
	private Object	respuesta;
	
	
	/**
	 * Constructor de la clase
	 * @param url donde se va  ejecutar la conexion.
	 */
	public UtilesRestConexion(String url){
		parameters_post = new JSONObject();
        this.url=url;
	}
	
	/**
	 * funcion para añadir parametros a la conexion
	 * @param key 	nombre del parametro	
	 * @param value	valor
	 */
	public void aniadeParametro(String key, String value){
		if(n_parametros==0){
			parametros+=key+"="+value;
			
			
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}  
			
			n_parametros++;
		}else{
			parametros+="&"+key+"="+value;
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}
			n_parametros++;
		}
	}
	
	/**
	 * funcion para añadir parametros a la conexion
	 * @param key 	nombre del parametro	
	 * @param value	valor
	 */
	public void aniadeParametro(String key, Boolean value){
		if(n_parametros==0){
			parametros+=key+"="+value;
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}  
			
			n_parametros++;
		}else{
			parametros+="&"+key+"="+value;
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}
			n_parametros++;
		}
			
	}
	
	
	/**
	 * funcion para añadir parametros a la conexion
	 * @param key 	nombre del parametro	
	 * @param value	valor
	 */
	public void aniadeParametro(String key, double value){
		
		if(n_parametros==0){
			parametros+=key+"="+value;
			
			
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}  
			
			n_parametros++;
		}else{
			parametros+="&"+key+"="+value;
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}
			n_parametros++;
		}
			
	}

	/**
	 * funcion para añadir parametros a la conexion
	 * @param key 	nombre del parametro	
	 * @param value	valor
	 */
	public void aniadeParametro(String key, int value){
	
		if(n_parametros==0){
			parametros+=key+"="+value;
			
			
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}  
			
			n_parametros++;
		}else{
			parametros+="&"+key+"="+value;
			try {
				parameters_post.put(key, value);
			} catch (JSONException e) {
				logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
			}
			n_parametros++;
		}
			
	}
	
	/**
	 * Funcion para ejecutar la conexion con los parametros introducidos en aniadeParametro()
	 * 
	 * @see aniadeParametro()
	 * 
	 * @param method 	<pre>Constante que indica el metodo de ejecucion de la conexion: 
	 * 
	 * 	Constante	Descripción
	 * 
	 * 	MPOST		Metodo POST
	 * 	MGET		Metodo GET</pre>
	 * @param ret 		<pre>Constante que indica el tipo de retorno de la conexion: 
	 * 
	 * 	Constante	Descripción
	 * 
	 * 	RSTRING		String
	 * 	RJSONA		JSONArray
	 * 	RJSONO		JSONObject </pre>
	 * @return	Objeto con el dato en el formato pedido en el parametro ret
	 * @throws IOException 
	 */
	public Object execute(int method, int ret) throws IOException{
		InputStream is = null;
		InputStreamReader isr = null;
		BufferedReader reader = null;
		CloseableHttpClient httpclient = null;
		try{
			httpclient = HttpClients.createDefault();
			if(method==MPOST){
				httppost=new HttpPost(url);
				ByteArrayEntity sendentity = new ByteArrayEntity(parameters_post.toString().getBytes("UTF8"));
				httppost.setEntity(sendentity);   
				httppost.setHeader( "Content-Type", "application/json" );
				response = httpclient.execute(httppost);
			}else if(method==MGET){
				httpget=new HttpGet(url+parametros);
				response = httpclient.execute(httpget);
				//System.out.println(url+parametros);
			}else{
				logError.errorLog(UtilesRestConexion.class, "ERROR: metodo de petición de datos desconocido",new Exception());
	       		return null;
			}
	        
 			HttpEntity entity=response.getEntity();
	        is=entity.getContent();
	        isr = new InputStreamReader(is,"iso-8859-1");
	        reader=new BufferedReader(isr,8);
	        StringBuilder sbBusqueda = new StringBuilder();
	       	char[] line = new char[1000];
	
	       	int max;
	       	max=reader.read(line);
	       	
	       	while (max>=0){
	       		
	       		sbBusqueda.append(String.valueOf(line, 0, max));
	       		//System.out.println("n="+j+";lenght="+max+"; "+String.valueOf(line, 0, max));j++;
	       		max=reader.read(line);
	       	}
	       	String result=sbBusqueda.toString();
	       	//System.out.println(result);
	        switch(ret){
	        case RSTRING:
	        		respuesta=result;
	        	break;
	        case RJSONA:
	        		respuesta=new JSONArray(result);
	        	break;
	        case RJSONO:
	        		respuesta=new JSONObject(result);
	        	break;
	        default :
	        	respuesta=null;
	        	break;
	        }
	       	return respuesta;
       	
       }catch(Exception e){
    	   logError.errorLog(UtilesRestConexion.class, e.getMessage(), e);
       		return null;
       }finally {
    	   if(reader != null) {
    		   reader.close();
    	   }
    	   if(isr != null){
    		   isr.close();
    	   }
    	   if(is != null) {
    		  	is.close();
    	   }
    	   if(httpclient != null){
    		   httpclient.close();
    	   }
       }
	}
}
