package utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import org.json.JSONArray;

import utilities.constants.Constants;


/**
 * Clase para leer el archivo de configuracion ElementConfiguration.txt,
 * que contendra un JSON con un bloque por cada elemento
 *
 */
public class UtilesJsonFileReader {

	public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
    
    /**
     *  Los bloques de este archivo deberan tener lo siguientes atributos:
	 *  {
	 *		"browser": "Chrome", 	-- Navegador que aceptamos
	 *		"show":"Google Chrome"	-- Nombre que se mostrara en el mensaje de navegadores soportados
	 *		"interval": {	 		-- intervalo de versiones que soportamos
	 *			"begin": "40.0",	-- Versión inicial que soportamos ( -1 si no se debe tener en cuenta)
	 *			"end": "54.0"		-- Versión final que soportamos (-1 si no se debe tener en cuenta)
	 *		},
	 *		"exact": "-1",	 		-- Indicara la version exacta del navegador que admitimos ( -1 si no se debe tener en cuenta)
	 *		"exactMode": false 		-- indicador que nos indicara en que atributo debemos fijarnos: true = exact , false = interval
	 *	}
     * @return
     * @throws Exception
     */
    public static String getAllowedBrowsers() throws Exception{
		JSONArray jsaElements = null;
		try {
			String sJsonData = readFile(Constants.AllowedBrowsersFile);
			jsaElements = new JSONArray(sJsonData);
		} catch(Exception e) {
			throw new Exception("getJsaElements(): Error al cargar el archivo "+Constants.AllowedBrowsersFile+" >>> "+e.getMessage());
	    }
		return jsaElements.toString();
		
	}
	
    /**
     *  Los bloques de este archivo deberan tener lo siguientes atributos:
	 *     id: Id que con el que se formaran lo elementos relacionados
	 *     title: texto que se mostrara en el menu
	 *     autoShow: debe ser el expandido por defecto
	 *     dataUrl: url de la que se obtendran los hijos del elemento
     * @return
     * @throws Exception
     */
	public static JSONArray getJsaElements() throws Exception{
		JSONArray jsaElements = null;
		try {
			String sJsonData = readFile(Constants.ElementsConfFile);
			jsaElements = new JSONArray(sJsonData);
		} catch(Exception e) {
			throw new Exception("getJsaElements(): Error al cargar el archivo "+Constants.ElementsConfFile+" >>> "+e.getMessage());
	    }
		return jsaElements;
		
	}
	
	private static String readFile(String filename) throws Exception {
	    String result = "";
	    BufferedReader br = null;
	    try {
	    	File file = new File(Utiles.class.getResource("/").toURI());
            String filePath = file.getParentFile().getParentFile().getAbsolutePath();
            String fileCfgPath = filePath.concat(filename);
	        br = new BufferedReader(new FileReader(fileCfgPath));
	        StringBuilder sb = new StringBuilder();
	        String line = br.readLine();
	        while (line != null) {
	        	line = line.trim();
	        	if(!line.startsWith("--") && !line.isEmpty()){
	        		sb.append(line);
	        	}
	            line = br.readLine();
	        }
	        result = sb.toString();
		    return result;
	    } catch(Exception e) {
	    	throw new Exception("readFile(): Error al cargar el archivo "+filename+" >>> "+e.getMessage());
	    }finally {
	    	if(br != null) {
	    		br.close();
	    	}
	    }
	}
}