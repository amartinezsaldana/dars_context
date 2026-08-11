package files.zip;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import utilities.constants.Constants;
import utilities.constants.PathConstants;

public class ZipUtilities {

	/**
	 * Comprime en un zip la lista de ficheros pasados como parámetro.
	 */
	public static byte[] generateZipFromFiles(ArrayList<File> files)
			throws IOException {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		ZipOutputStream zos = new ZipOutputStream(baos);
		byte bytes[] = new byte[2048];
		// Mejor nivel de compresion posible.
		zos.setLevel(9);
		for (File file : files) {
			
			FileInputStream fis = new FileInputStream(file);
			BufferedInputStream bis = new BufferedInputStream(fis);

			zos.putNextEntry(new ZipEntry("Adjunto/"+file.getName()));

			int bytesRead;
			while ((bytesRead = bis.read(bytes)) != -1) {
				zos.write(bytes, 0, bytesRead);
			}
			zos.closeEntry();
			bis.close();
			fis.close();
		}
		zos.flush();
		baos.flush();
		zos.close();
		baos.close();

		return baos.toByteArray();
	}
	
	/**
	 * Comprime en un zip la lista de ficheros pasados como parámetro en un hashmap por cada tipo de fichero definido en constantes.
	 */
	public static byte[] generateZipFromFiles(HashMap<String,Object> files)
			throws IOException {
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		ZipOutputStream zos = new ZipOutputStream(baos);
		byte bytes[] = new byte[2048];
		// Mejor nivel de compresion posible.
		zos.setLevel(9);
		//Por cada key del hashMap recuperamos el fichero y lo comprimimos en el zip
		for (String key : files.keySet()) {
			//Recuperamos el fichero del hashMap
			File hFile = (File) files.get(key);
			
			FileInputStream fis = new FileInputStream(hFile);
			BufferedInputStream bis = new BufferedInputStream(fis);
			
			String FileName =  hFile.getName();
			//Si el fichero a comprimir es un adjunto añadimos un nivel de carpeta adicional en el zip
			if(key.equalsIgnoreCase(Constants.ZIP_FILE_ATTACH_STR)){
				//zos.putNextEntry(new ZipEntry("Adjunto/"+hFile.getName()));
				FileName = PathConstants.ATTACH_ZIP_FOLDER_NAME+File.separator+FileName;
			}
			zos.putNextEntry(new ZipEntry(FileName));
			
			int bytesRead;
			while ((bytesRead = bis.read(bytes)) != -1) {
				zos.write(bytes, 0, bytesRead);
			}
			zos.closeEntry();
			bis.close();
			fis.close();
		}
		zos.flush();
		baos.flush();
		zos.close();
		baos.close();

		return baos.toByteArray();
	}
	
}
