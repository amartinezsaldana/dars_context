package utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

import org.json.JSONArray;


/**
 * Clase para leer el archivo de configuracion cspsConfiguration.txt,
 * que contendra un JSON con un bloque por cada elemento.
 * Estos bloques deberan tener lo siguientes atributos:
 *     ftpProtocol: ftp/sftp, indicara el protocolo a usar
 *     url: url/ip al ftp
 *     port: puerto para el ftp
 *     user: usuario para conectarnos
 *     pass: contraseNa o ruta de la clave privada de nuestra maquina
 *     isKey: true/false, indicara si la autenticacion funciona por clave o no
 *     knownHosts: ruta al archivo de hosts conocidos para conectarnos por sftp
 *     path: ruta donde dejaremos el archivo
 *     csp: siglas de la operadora, se utilizara para comprobar a que operadora pertenecen los archivos comparandolos con la ruta
 *
 */
public class UtilesConfigurationReader {

	public static Log4jGenerator log = new Log4jGenerator();
    public static Log4jGeneratorError logError = new Log4jGeneratorError();
	private static String srcPath = "/propertyFiles/";
	private static String srcFilaName = "";
	
	public static JSONArray getJsaCspConfiguration() throws Exception{
		JSONArray jsaElements = null;
		String srcFile = "";
		try {
			srcFilaName = Utiles.readConfig("configurationFileName");
			srcFile = srcPath+srcFilaName;
			String sJsonData = readFile(srcFile);
			jsaElements = new JSONArray(sJsonData);
		} catch(Exception e) {
			throw new Exception("getJsaElements(): Error al cargar el archivo "+srcFile+" >>> "+e.getMessage());
	    }
		return jsaElements;
		
	}
	
	private static String readFile(String filename) throws Exception {
	    String result = "";
	    try {
	    	File file = new File(Utiles.class.getResource("/").toURI());
            String filePath = file.getParentFile().getParentFile().getAbsolutePath();
            String fileCfgPath = filePath.concat(filename);
	        BufferedReader br = new BufferedReader(new FileReader(fileCfgPath));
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
	    }

	}
}
