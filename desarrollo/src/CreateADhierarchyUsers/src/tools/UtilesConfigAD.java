package tools;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URISyntaxException;
import java.util.Properties;

import managers.ExcelReaderMgr;

import utilities.Utiles;

public class UtilesConfigAD {
	public static String [] obtenerArrayProperty(String property) throws FileNotFoundException, IOException, Exception
    {
        String propertyValues = readConfig(property);
        return propertyValues.split("\\-");
    }
	
	public static String readConfig(String atribute) throws FileNotFoundException, IOException, URISyntaxException, Exception
    {
    	InputStream input = null;
    	String value = "";

    	try {
    		Utiles.log.debugLog("atributo: " + atribute);
    		String filename = "Configuration.properties";
    		input = UtilesConfigAD.class.getClassLoader().getResourceAsStream(filename);
    		if(input==null){
    	        Utiles.log.infoErrorLog("No se ha encontrado el fichero " + filename);
    		    return "";
    		}
    		
    		Properties fileProps = new Properties();
            fileProps.load(input);
            Utiles.log.debugLog("procedemos a cargar el valor...");
            value = fileProps.getProperty(atribute);
            Utiles.log.debugLog("el valor cargado es: "+value);
            //Ticket: 0002544
            value = value.trim();
    	} catch (IOException e) {
    		Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
        } catch (Exception e) {
    		Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
    		throw(e);
        } finally{
        	if(input!=null){
        		try {
					input.close();
				} catch (IOException e) {
					Utiles.logError.errorLog(Utiles.class, e.getMessage(), e);
		    		//throw(e);
				}
        	}
        	return value;
        }

    }
	
	public static void executePowershell(String fileName, String args) throws Exception{
		try {
			//Dar permisos para ejecutar scripts
			String command = "powershell.exe  Set-ExecutionPolicy Unrestricted";
			// Executing the command
			Process powerShellProcess = Runtime.getRuntime().exec(command);
			
			command = "powershell.exe  \""+fileName+"\" "+args;
			Utiles.log.infoLog("Comando "+command);
			// Executing the command
			powerShellProcess = Runtime.getRuntime().exec(command);
		
			// Getting the results
			powerShellProcess.getOutputStream().close();
//			String line;
//			Utiles.log.infoLog("Standard Output:");
//			BufferedReader stdout = new BufferedReader(new InputStreamReader(
//					powerShellProcess.getInputStream()));
//		  
//			while ((line = stdout.readLine()) != null) {
//				Utiles.log.infoLog(line);
//			}
//			stdout.close();
//		  
//			Utiles.log.infoLog("Standard Error:");
//			BufferedReader stderr = new BufferedReader(new InputStreamReader(
//					powerShellProcess.getErrorStream()));
//		  
//			while ((line = stderr.readLine()) != null) {
//				Utiles.log.infoLog(line);
//			}
//			stderr.close();
		} catch (IOException e) {
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al ejecutar el script powershell. "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al ejecutar el script powershell. "+e.getMessage(), e);
			throw e;
		}
	}
	
	public static void writeCommandInFile(String fileName, String line) throws Exception{
		try {
			File file = new File(fileName);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile(), true);
			BufferedWriter bw = new BufferedWriter(fw);
			line += "\n";
			bw.write(line);
			bw.close();
		} catch (IOException e) {
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al añadir linea de comandos. "+e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			Utiles.logError.errorLog(ExcelReaderMgr.class, "Error al añadir linea de comandos. "+e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Método que nos forma el distinguishedName del usuario que vamos a insertar
	 * 
	 * @param aUsername
	 * @param parentDN
	 * 
	 * @return
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public static String getUserDNfromOUs(String usuario, String grupo, String especialidad, String unidad, String organizacion, String ou_root, String domainBase) throws FileNotFoundException, IOException, URISyntaxException, Exception {
		Utiles.log.infoLog("Formamos el distinguisedName para el usuario: "+usuario);
		String distinguishedName = "CN=" + usuario;
		if(!UtilesConfigAD.readConfig("ou_level_3").equals(grupo))
			distinguishedName += ",OU="+grupo;
		if(!UtilesConfigAD.readConfig("ou_level_2").equals(especialidad))
			distinguishedName += ",OU="+especialidad;
		if(!UtilesConfigAD.readConfig("ou_level_1").equals(unidad))
			distinguishedName += ",OU="+unidad;
		
		distinguishedName += ",OU="+organizacion+",OU="+ou_root+","+domainBase;
		
		Utiles.log.infoLog("distinguisedName de usuario: "+usuario+" --> "+distinguishedName);
        return distinguishedName;
    }
	
	/**
	 * Método que nos forma la key para el hashMap del usuario que vamos a insertar
	 * 
	 * @param aUsername
	 * @param parentDN
	 * 
	 * @return
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public static String getGCHashMapKey(String usuario, String grupo, String especialidad, String unidad, String organizacion) throws FileNotFoundException, IOException, URISyntaxException, Exception {
		Utiles.log.infoLog("Formamos la key del hashmap para el usuario: "+usuario);
		String key = organizacion;
		
		if(!UtilesConfigAD.readConfig("ou_level_1").equals(unidad))
			key += "|"+unidad;
		if(!UtilesConfigAD.readConfig("ou_level_2").equals(especialidad))
			key += "|"+especialidad;
		if(!UtilesConfigAD.readConfig("ou_level_3").equals(grupo))
			key += "|"+grupo;
		
		Utiles.log.infoLog("hashMap key para usuario: "+usuario+" --> "+key);
        return key;
    }
	
	/**
	 * Metodo que forma la cadena del codigo de grupo en el formato del AD
	 * 
	 * @param unformatCodGrupo concatenación de las 4 OUs. Clave + OUs DEFAULT hasta llegar al GRUPO
						Ej: "DG|MADRID|PJ|GRUPODEFAULT"
	 * @return
	 */
	public static String getCodGrupoFromString(String unformatCodGrupo, String searchBase){
		String codGrupo = searchBase;
		String[] parts = unformatCodGrupo.split("\\|");
		
		for (int i = 0; i < parts.length; ++i){
			codGrupo = "OU="+parts[i]+","+codGrupo;
		}
		
		return codGrupo;
	}
}
