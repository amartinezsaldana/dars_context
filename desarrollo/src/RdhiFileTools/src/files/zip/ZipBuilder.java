package files.zip;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.io.FilenameUtils;

import utilities.constants.Constants;

public class ZipBuilder {

	private ZipOutputStream zipOutputStream;
	/**
	 * Constructor que inicializa zipOutputStream
	 * @param outputStream
	 */
	public ZipBuilder(OutputStream outputStream){
		this.zipOutputStream = new ZipOutputStream(outputStream);
	}
	/**
	 * 
	 * @param outputStream
	 * @param charset
	 */
	public ZipBuilder(OutputStream outputStream, Charset charset){
		this.zipOutputStream = new ZipOutputStream(outputStream, charset);
	}
	/**
	 * Metodo que cierra el zipOutputStream
	 * @throws IOException
	 */
	public void close() throws IOException{
		this.zipOutputStream.flush();
		this.zipOutputStream.close();
	}
	/**
	 * Metodo que recibe un fichero o directorio y lo copia en un zip creando dentro el sistema de ficheros en la ruta
	 * este metodo copia tambien los subdirectorios
	 * 
	 * @param file fichero o carpeta a copiar
	 * @param zipPath ruta que se crea en el zip
	 * @throws IOException
	 */
	public void copyToZip( File file, String zipPath ) throws IOException{
		
		//comprobamos los permisos
    	if(file.canRead() && file.canExecute() && file.canWrite()){
    		if(FilenameUtils.getExtension(file.getName()).equalsIgnoreCase(Constants.MIMETYPES_NO_EXTENSION)){
    			if( file.listFiles() != null || file.listFiles().length > 0 ){
    				for (File f : file.listFiles()) {
    					//si es una carpeta la pasamos a este metodo de nuevo para que la recorra
        				copyToZip( f, zipPath + file.getName() + File.separator );
    				}
    			}
    			
    		}else{
    			zipOutputStream.putNextEntry(new ZipEntry( zipPath + file.getName()) );
    			Files.copy( file.toPath(), zipOutputStream );
    		}
    		
    	}
		
	}
}
