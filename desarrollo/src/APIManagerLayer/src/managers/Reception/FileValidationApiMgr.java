package managers.Reception;

import org.apache.commons.io.FilenameUtils;

import utilities.constants.ApiConstants;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;

public class FileValidationApiMgr extends AbstractMgr {
	/**
	 * Metodo para comprobar que la extension del fichero es XML
	 * @param filePath
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkFileExtension(String filePath) throws RdhiManagerException
	{	
		infoLog("Comprobando extension del fichero...");
		Boolean isXml = false;
		
		try
		{	
			String extension = FilenameUtils.getExtension(filePath);
			
			if(Constants.XML_EXTENSION.equals(extension))
			{
				isXml = true;
				infoLog("La extensión del fichero es correcta");
			}
		}
		catch (Exception e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}

		return isXml;
	}
	
	public boolean isILCXml(String fileName){
		infoLog("Comprobando si el fichero es de ILC...");
		Boolean isILC = false;
		
		if (fileName.startsWith(ApiConstants.ILC) || fileName.startsWith(ApiConstants.ILC_RSP)){
			isILC = true;
		}
		
		return isILC;
	}
	
	/**
	 * Metodo que valida si el nombre del fichero XML recibido cumple la nomenclatura correcta
	 * @param filePath
	 * @throws RdhiXmlTechnicalErrorException 
	 * @throws RdhiManagerException
	 */
	public boolean checkFileName(String fileName) throws RdhiXmlTechnicalErrorException {
		infoLog("Validando que el nombre del fichero cumple con la nomenclatura correcta...");
		boolean validFileName = true;
		
		//Validamos el nombre del fichero, comprobando que contenga . y _
		if(!fileName.contains("_") || !fileName.contains(".")){
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw new RdhiXmlTechnicalErrorException(fileName + " " + "El nombre del fichero no cumple los requeistos, no contiene _");
		}
		
		if (!fileName.startsWith(ApiConstants.ILC) && !fileName.startsWith(ApiConstants.ILC_RSP) 
				&& !fileName.startsWith(ApiConstants.CD) && !fileName.startsWith(ApiConstants.CD_RSP)){
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw new RdhiXmlTechnicalErrorException(fileName + " " + "El nombre no empieza por HI1, HI1R, HIA o HIAR");
		}
		
		//Obtenemos todas las partes que componen el nombre del fichero
		String[] nameElements = fileName.split("_");
		//Verificamos que el nombre del fichero contiene el numero de bloques entre "_" correcto
		infoLog("Verificando los bloques del nombre del fichero");
		if(nameElements.length != 9 && nameElements.length != 6){
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw new RdhiXmlTechnicalErrorException(fileName + " " + "El número de elementos del nombre no es correcto");
		}
		
		infoLog("El nombre del fichero es correcto");
		return validFileName;
	}
}
