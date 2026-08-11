package iso;

import java.io.File;
import java.io.FileNotFoundException;

import utilities.Utiles;

import com.github.stephenc.javaisotools.iso9660.ConfigException;
import com.github.stephenc.javaisotools.iso9660.ISO9660RootDirectory;
import com.github.stephenc.javaisotools.iso9660.impl.CreateISO;
import com.github.stephenc.javaisotools.iso9660.impl.ISO9660Config;
import com.github.stephenc.javaisotools.iso9660.impl.ISOImageFileHandler;
import com.github.stephenc.javaisotools.joliet.impl.JolietConfig;
import com.github.stephenc.javaisotools.sabre.HandlerException;

public class ISOgenerator {
	
	
	/**
	 * Constructor que nos generara un fichero ISO con el contenido que esté dentro del pathOrigen
	 * @param fileName Nombre de la ISO
	 * @param pathDest Localización final de guardado de la ISO
	 * @param pathOrigen Ruta de la que se leeran los ficheros para generar la ISO
	 * @throws FileNotFoundException 
	 * @throws HandlerException 
	 * @throws ConfigException 
	 * @throws Exception
	 */
	public ISOgenerator(String fileName, String pathDest, String pathOrigen) throws Exception{
		try {
			// Output file
			File outfile = new File(pathDest+"/"+fileName+".iso");
			Utiles.log.infoLog("Generando ISO. Nombre de la imagen: " + fileName);
			Utiles.log.debugLog("Ruta origen: "+ pathOrigen+ ".Ruta destino: " + pathDest);
			
	        // Jerarquia del directorio, comenzando por la raiz.
	        ISO9660RootDirectory.MOVED_DIRECTORIES_STORE_NAME = "rr_moved";
	        ISO9660RootDirectory rootDirectory = new ISO9660RootDirectory();
	
	        // Deberiamos recibir una ruta de esa ruta escribiremos los directorios y los ficheros.
	        File input = new File(pathOrigen);
	        for(File f : input.listFiles()) {
	        	if(f.isDirectory()) {
	                rootDirectory.addRecursively(f);
	        	}else {
	        		rootDirectory.addFile(f);
	        	}
	        }
	        
	        //Soporte ISO9660
	        ISO9660Config iso9660Config = new ISO9660Config();
	        iso9660Config.allowASCII(false);
	        iso9660Config.setInterchangeLevel(1);
	        iso9660Config.restrictDirDepthTo8(true);
	        iso9660Config.setVolumeID(fileName);
	        iso9660Config.forceDotDelimiter(true);
	
	        JolietConfig jolietConfig = null;
	
	        //Soporte Joliet
	        jolietConfig = new JolietConfig();
	        jolietConfig.setVolumeID(fileName);
	        jolietConfig.forceDotDelimiter(true);
	
	        ISOImageFileHandler streamHandler = new ISOImageFileHandler(outfile);
	        CreateISO iso = new CreateISO(streamHandler, rootDirectory);
	        iso.process(iso9660Config, null, jolietConfig, null);
	        
	        Utiles.log.infoLog("ISO generada correctamente");
		} catch (HandlerException e) {
			Utiles.logError.errorLog(ISOgenerator.class,e.getMessage(), e);
			throw e;
		} catch (ConfigException e) {
			Utiles.logError.errorLog(ISOgenerator.class,e.getMessage(), e);
			throw e;
		} catch (FileNotFoundException e) {
			Utiles.logError.errorLog(ISOgenerator.class,e.getMessage(), e);
			throw e;
		}
	}
}