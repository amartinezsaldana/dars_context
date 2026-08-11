package managers;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

import org.apache.commons.io.FileUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiException;
import exceptions.RdhiNoPropertyFoundException;

public class CopyUtilitiesMgr extends AbstractMgr {
	
	public CopyUtilitiesMgr(){}
	
	/**
	 * Metodo que copia los XML de la carpeta origen a las carpetas destino, segun el CSP de cada peticion.
	 * Se crean los directorios destino (uno por CSP) si no existen.
	 * 
	 * @param srcPath Ruta temporal hasta la carpeta del numero de mandamiento
	 * @param destPath Ruta en la que se dejaran los XML
	 * @return
	 * @throws RdhiException
	 */
	public boolean copyRequestsXMLFiles(String srcPath, String destPath) throws RdhiException
	{
		boolean copyProcess = true;
		infoLog("Copiando peticiones "+srcPath+" a "+destPath);
		
		try 
		{
			File xmlGeneratedTempFile = new File(srcPath);
			if (xmlGeneratedTempFile.exists())
			{
				//obtenemos la lista de ficheros del directorio
				infoLog("-- Obtenemos la lista de CSPs del directorio "+srcPath);
				File[] listOfFiles = xmlGeneratedTempFile.listFiles();
				//Copiamos cada fichero
				for (int i = 0; i < listOfFiles.length; i++) 
				{
					if (listOfFiles[i].isDirectory())
					{
						//Para cada CSP copiamos su contenido en la carpeta destino
						if(!copyDirectoryContent((srcPath+listOfFiles[i].getName()), (destPath+listOfFiles[i].getName())))
						{
							copyProcess = false;
							return copyProcess;
						}
					}
				}
			}
			else
			{
				copyProcess = false;
				infoErrorLog("El directorio "+srcPath+" no existe");
			}
		}
		catch (Exception e) 
		{
			copyProcess = false;
			errorLog(e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}

		return copyProcess;
	}
	
	/**
	 * Metodo que copia todos los ficheros de la carpeta origen a la carpeta destino.
	 * Se hace una copia del directorio en una ruta temporal, concatenando _ddmmYYYYhhmmss a la ruta del directorio original
	 * Se crea el directorio destino si no existe.
	 * Se eliminan los directorios de los CSPs dentro del directorio del mandamiento
	 * 
	 * @param srcPath
	 * @param destPath
	 * @return
	 * @throws RdhiException
	 */
	public boolean copyDirectoryContent(String srcPath, String destPath) throws RdhiException
	{
		boolean copyFilesProcess = true;
		infoLog("Copiando directorio "+srcPath+" a "+destPath);
		
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");
		
		/* Configuramos la zona horaria para que independientemente de la hora del servidor
		 * obtengamos la hora en España */
        sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
		
		//Cremos el nombre del directorio con el sufijo _ddmmYYYYhhmmss para dejar los ficheros despues de copiarlos al ftp
		String timeStamp = sdf.format(Calendar.getInstance().getTime());
		
		//Obtenemos el indice de la ultima aparicion del caracter barra o se anade al final de la cadena el sufijo
		int indice = srcPath.length();
		if (srcPath.contains("/"))
			indice = srcPath.lastIndexOf("/");
		//concatenamos el sufijo para la ruta del mandamiento con la ruta del csp
		String path = srcPath.substring(0, indice) + "_" + timeStamp + srcPath.substring(indice);
		File backupDir = new File(path);
		
		//Comprobamos que exista el directorio destino
		File xmlGeneratedDirectory = new File(destPath);
		if (!xmlGeneratedDirectory.isDirectory()){
			infoLog("-- El directorio "+destPath+" no existe asi que vamos a crearlo");
			if (xmlGeneratedDirectory.mkdirs())
				infoLog("-- Carpeta creada correctamente");
			else
			{
				infoErrorLog("No se ha podido crear el directorio: "+destPath); 	
				copyFilesProcess = false;
				return copyFilesProcess;
			}
		}
		
		//Copiamos archivo
		File xmlGeneratedTempFile = new File(srcPath);
		try 
		{
			//obtenemos la lista de ficheros del directorio
			infoLog("-- Obtenemos la lista de archivos del directorio "+srcPath);
			File[] listOfFiles = xmlGeneratedTempFile.listFiles();
			//Copiamos cada fichero
			for (int i = 0; i < listOfFiles.length; i++) 
			{
				if (listOfFiles[i].isFile())
				{
					infoLog("-- Copiando " + listOfFiles[i].getName());
					//Copiamos desde el temporal (xmlGeneratedTempFile) a xmlGeneratedFile
					File xmlGeneratedFile = new File(destPath.concat("/"+listOfFiles[i].getName()));
					try{
						FileUtils.copyFile(listOfFiles[i], xmlGeneratedFile);
						if(xmlGeneratedFile.exists())
						{
							infoLog("-- Archivo copiado correctamente");
							//Se prepara el Request Number, quitándole la fecha. En principio no debería fallar, pero si así fuera entraría en el Exception e.
							String[] reqNumberParts = listOfFiles[i].getName().split("_");
							String reqNumWithoutDate = reqNumberParts[0]+"_"+reqNumberParts[1]+"_"+reqNumberParts[2]+"_"+reqNumberParts[3]+"_"+reqNumberParts[4];
							//Se consigue actualizar 
							boolean obtainedRequestNumber = UtilitiesMgr.updateFlowStatePetition(reqNumWithoutDate,Constants.SENT_STATE,xmlGeneratedFile.getName());
							if(!obtainedRequestNumber)
							{
								infoErrorLog("Error al obtener el requestNumber. No se ha podido modificar el estado de la peticion");
								copyFilesProcess = false;
								return copyFilesProcess;
							}
							
							infoLog("-- Se guardara una copia en "+backupDir.getPath());
							try{
								FileUtils.moveFileToDirectory(listOfFiles[i], backupDir, true);
								if(!(new File(backupDir+"/"+listOfFiles[i].getName()).exists()))
								{
									//Continuamos copiando peticiones aunque no se pueda dejar la peticion en el direcorio de backup (dir_ddmmyyyy) 
									infoErrorLog("Error al guardar la copia del fichero temporal: "+listOfFiles[i].getName()+" en el directorio: "+backupDir.getPath());
								}
								else
									copyFilesProcess = true;
							}catch(IOException e){
								errorLog("No se ha podido copiar el fichero: "+listOfFiles[i].getName()+" al directorio "+backupDir.getPath()+". "+e.getMessage(), e);
							}
						}else{
							//Posible codigo muerto??
							//Al no poder acceder, por algun motivo que no lance excepcion, se escribirá en el directorio de error.
							errorLog("Error al copiar el fichero al directorio FTP: "+xmlGeneratedTempFile.getPath(), new RdhiException("Error al copiar el fichero al directorio FTP: "+xmlGeneratedTempFile.getPath()));
							String errorDir = Utiles.readConfigWithException("generated_xml_path_error", "RdhiControlModule");
							UtilitiesMgr.moveFile(listOfFiles[i].getAbsolutePath(), errorDir);
							copyFilesProcess = false;
							return copyFilesProcess;
						}
					} catch(RdhiNoPropertyFoundException e){
						errorLog("Error al copiar el fichero al directorio de errores generados: "+e.getMessage(), e);
						copyFilesProcess = false;
						return copyFilesProcess;
				   	} catch(IOException e){
						//Si no se ha copiado al directorio FTP lo copiaremos en el directorio de los ficheros de error.
						errorLog("Error al copiar el fichero al directorio FTP: "+xmlGeneratedTempFile.getPath()+". "+e.getMessage(), e);
						try{
							String errorDir = Utiles.readConfigWithException("generated_xml_path_error", "RdhiControlModule");
							UtilitiesMgr.moveFile(listOfFiles[i].getAbsolutePath(), errorDir);
						}catch(RdhiNoPropertyFoundException e2){
							errorLog("Error al copiar el fichero al directorio de errores generados: "+e2.getMessage(), e2);
						}
						copyFilesProcess = false;
						return copyFilesProcess;
					} catch(Exception e){
						errorLog("Error al copiar el fichero al directorio FTP: "+xmlGeneratedTempFile.getPath()+". "+e.getMessage(), e);
						copyFilesProcess = false;
						return copyFilesProcess;
					}
				}
			}
			
			//Si el proceso de copia es correcto, eliminamos el directorio
			if(copyFilesProcess)
			{
				infoLog("-- Se han enviado todas las peticiones del directorio: "+xmlGeneratedTempFile.getPath()+", se eliminara este directorio");
				if(xmlGeneratedTempFile.delete())
				{
					infoLog("-- Directorio eliminado correctamente");
				}
				else
				{
					infoErrorLog("Error al eliminar el directorio: "+xmlGeneratedTempFile.getPath());
				}
			}
		}
		catch (Exception e) 
		{
			copyFilesProcess = false;
			errorLog(e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
		finally
		{
			return copyFilesProcess;
		}
	}
	
	/**
	 * Metodo que copia el fichero de la carpeta origen a la carpeta destino. Solo se copiara el fichero indicado en fileName 
	 * Se crea el directorio destino si no existe.
	 * 
	 * @param srcPath
	 * @param destPath
	 * @param fileName
	 * @return
	 * @throws RdhiException
	 */
	public boolean copyFile(String srcPath, String destPath, String fileName) throws RdhiException
	{
		boolean copyFilesProcess = false;
		infoLog("Copiando "+srcPath+"/"+fileName+" a "+destPath);
		
		//Comprobamos que exista el directorio destino
		File xmlGeneratedDirectory = new File(destPath);
		if (!xmlGeneratedDirectory.isDirectory()){
			infoLog("-- El directorio "+destPath+" no existe asi que vamos a crearlo");
			if (xmlGeneratedDirectory.mkdirs())
				infoLog("-- Carpeta creada correctamente");
			else
			{
				infoErrorLog("No se ha podido crear el directorio: "+destPath);
				return copyFilesProcess;
			}
		}
		
		//Copiamos archivo
		try 
		{
			File xmlGeneratedTempFile = new File(srcPath.concat("/"+fileName));
			File xmlGeneratedFile = new File(destPath.concat("/"+fileName));
			FileUtils.copyFile(xmlGeneratedTempFile, xmlGeneratedFile);
			if(xmlGeneratedFile.exists())
			{
				infoLog("Archivo copiado correctamente");
				copyFilesProcess = true;
			}
			else
			{
				infoErrorLog("No se ha podido copiar el archivo: "+fileName);
			}
		}
		catch (Exception e) 
		{
			copyFilesProcess = false;
			errorLog(e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
		finally
		{
			return copyFilesProcess;
		}
	}
	
	/**
	 * Metodo que copia el archivo xml de una peticion de cancelacion o de getStatus en el directorio destino.
	 * Se hace una copia del directorio en una ruta temporal, concatenando _ddmmYYYYhhmmss a la ruta del directorio original
	 * Se crea el directorio destino si no existe.
	 * No se eliminan los directorios de los CSPs dentro del directorio del mandamiento, por si hubiera otras peticiones que no se han enviado
	 * 
	 * @param srcPath
	 * @param destPath
	 * @param fileName
	 * @return
	 * @throws RdhiException
	 */
	public boolean copyOthersRequestsXMLFiles(String srcPath, String destPath, String fileName) throws RdhiException
	{
		boolean copyFilesProcess = false;		
		infoLog("Copiando "+srcPath+"/"+fileName+" a "+destPath);
		
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");
		
		/* Configuramos la zona horaria para que independientemente de la hora del servidor
		 * obtengamos la hora en España */
        sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
        
		//Cremos el nombre del directorio con el sufijo _ddmmYYYYhhmmss para dejar los ficheros despues de copiarlos al ftp
		String timeStamp = sdf.format(Calendar.getInstance().getTime());
		
		//Eliminamos la ultima barra para concatenar el timeStamp en la parte de la ruta del rdhWarrantId
		if (srcPath.endsWith("/"))
			srcPath = srcPath.substring(0, srcPath.length()-1);
			
		//Obtenemos el indice de la ultima aparicion del caracter barra o se anade al final de la cadena el sufijo
		int indice = srcPath.length();
		if (srcPath.contains("/"))
			indice = srcPath.lastIndexOf("/");
		
		//concatenamos el sufijo para la ruta del mandamiento con la ruta del csp
		String path = srcPath.substring(0, indice) + "_" + timeStamp + srcPath.substring(indice);
		File backupDir = new File(path);
		
		//Comprobamos que exista el directorio destino
		File xmlGeneratedDirectory = new File(destPath);
		if (!xmlGeneratedDirectory.isDirectory()){
			infoLog("-- El directorio "+destPath+" no existe asi que vamos a crearlo");
			if (xmlGeneratedDirectory.mkdirs())
				infoLog("-- Carpeta creada correctamente");
			else
			{
				infoErrorLog("No se ha podido crear el directorio: "+destPath);
				return copyFilesProcess;
			}
		}
		
		//Copiamos archivo y hacemos la copia en el directorio de backup
		try 
		{
			File xmlGeneratedTempFile = new File(srcPath.concat("/"+fileName));
			File xmlGeneratedFile = new File(destPath.concat("/"+fileName));
			FileUtils.copyFile(xmlGeneratedTempFile, xmlGeneratedFile);
			if(xmlGeneratedFile.exists())
			{
				infoLog("-- Archivo copiado correctamente. Se guardara una copia en: "+backupDir.getPath());
				FileUtils.moveFileToDirectory(xmlGeneratedTempFile, backupDir, true);
				if(!(new File(backupDir+"/"+xmlGeneratedFile.getName()).exists()))
				{
					infoErrorLog("Error al guardar la copia del fichero temporal: "+xmlGeneratedFile.getName()+" en el directorio: "+backupDir.getPath());
					copyFilesProcess = false;
					return copyFilesProcess;
				}
				else
					copyFilesProcess = true;
			}
			else
			{
				infoErrorLog("No se ha podido copiar el archivo: "+fileName);
				copyFilesProcess = false;
				return copyFilesProcess;
			}
		}
		catch (Exception e) 
		{
			copyFilesProcess = false;
			errorLog(e.getMessage(), e);
			throw new RdhiException(e.getMessage());
		}
		finally
		{
			return copyFilesProcess;
		}
	}
}
