package managers.Reception.WithControl;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

import managers.CatalogueRequestsMgr;
import managers.ErrorMessageMgr;
import managers.LeasMgr;
import managers.UtilitiesMgr;

import org.apache.commons.io.FilenameUtils;
import org.apache.poi.util.IOUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.RegExpConstants;
import utilities.constants.XmlFileConstants;
import utilities.manager.AbstractMgr;
import ws.SignatureWebServiceGenericImpl;
import ws.SignatureWebServiceGenericImplProxy;
import ws.VerifyResponse;
import exceptions.RdhiManagerException;
import exceptions.RdhiSignatureWebServiceException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.RetainedDataHeader;

public class ReceivedFileValidationWithControlMgr extends AbstractMgr {
	private String fileName;

	/**
	 * Metodo para verificar si el fichero recibido ya fue recibido en una fecha anterior (Error 02)
	 * @param filePath
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkDuplicatedFile(String filePath) throws RdhiXmlTechnicalErrorException, RdhiManagerException
	{	
		infoLog("Comprobando si existe previamente un fichero con el mismo nombre en otra fecha...");
		boolean isValid = false;
		
		try {
			//Nombre del fichero, sin la ruta
            fileName = new File(filePath).getName();
            
			ResponsesWithControlMgr responsesWithControlMgr = new ResponsesWithControlMgr();
			//Comprobacion de que exista. Si no existe valdra 0.
			if(responsesWithControlMgr.responseExists(fileName) == 0){
				//Insercion del nombre del fichero en la tabla.
				responsesWithControlMgr.insertResponseBeforeUnmarshall(fileName,0,FilenameUtils.getPath(filePath));
				isValid = true;
			}else{
				//Obtener fecha de recepcion
				String receptionDate = responsesWithControlMgr.getFirstReceptionDate(fileName);
				
				ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(new File(filePath), ErrorMessageConstants.RDHI_ERROR_CODE_02, receptionDate);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02);
			}
		} catch (RdhiXmlTechnicalErrorException e) {
			errorLog(e.getMessage(), e);
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw e;
		} catch (RdhiManagerException e) {
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return isValid;
	}
	
	/**
	 * Método para comprobar si se ha recibido una respuesta con el mismo request number en el sistema
	 * con anterioridad.
	 * @param filePath
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkResponseExists(String reqNumber) throws RdhiManagerException
	{	
		infoLog("Comprobando si existe previamente un fichero con el mismo nombre...");
		boolean exist = true;
		
		try {            
			ResponsesWithControlMgr responsesWithControlMgr = new ResponsesWithControlMgr();
			//Comprobacion de que exista. Si no existe valdra 0.
			if(responsesWithControlMgr.responseReqNumberExists(reqNumber) == 0){
				exist = false;
			}else{
				infoLog("El fichero " +reqNumber+ " ya existe en BBDD");
			}
		} catch (RdhiManagerException e) {
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return exist;
	}
	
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
			String extension = FilenameUtils.getExtension(filePath).toLowerCase();
			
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
	
	/**
	 * Metodo para comprobar que la extension del fichero es una de las soportadas en ReceptionFileFormats del DwmsConfig 
	 * @param filePath
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkOmvFileExtension(String filePath) throws RdhiManagerException
	{	
		infoLog("Comprobando si la extension del fichero es valida para una OMV.");
		Boolean isValidFormat = false;
		
		try
		{	
			String extension = FilenameUtils.getExtension(filePath).toLowerCase();
			String supportedFormats = Utiles.readConfigWithException("ReceptionFileFormats","DwmsConfig");
			
			if(supportedFormats == null) {
				infoErrorLog("La property ReceptionFileFormats no está definida");
				return false;
			}
			
			String[] formats = supportedFormats.split(",");
			if(Arrays.asList(formats).contains(extension))
			{
				isValidFormat = true;
				infoLog("La extensión del fichero es " +extension);
			}
		}
		catch (Exception e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}

		return isValidFormat;
	}
	
	/**
	 * Metodo para comprobar que la extension del fichero es la de la firma
	 * @param filePath
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkSignFileExtension(String filePath) throws RdhiManagerException
	{	
		infoLog("Comprobando si la extension del fichero es valida para la firma.");
		Boolean isValidFormat = false;
		
		try
		{	
			
			String supportFormat = Utiles.readConfigWithException("signFileExtension","DwmsConfig");
		
			
			if(filePath.endsWith(supportFormat))
			{
				isValidFormat = true;
				infoLog("La extensión del fichero es correcta");
			}
			
		}
		catch (Exception e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}

		return isValidFormat;
	}
	
	/**
	 * Metodo para comprobar si el tamaño del fichero recibido cumple la especificacion (128 MBs)
	 * @param filePath
	 * @throws RdhiXmlTechnicalErrorException 
	 * @throws RdhiManagerException
	 */
	public boolean checkFileSize(String filePath) throws RdhiXmlTechnicalErrorException, RdhiManagerException
	{	
		infoLog("Comprobando tamaño del fichero recibido...");
		Boolean isValid = false;
		
		try
		{
			ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
			File file = new File(filePath);
			long length = file.length();
			
			if(length > ErrorMessageConstants.RDHI_MAX_FILE_SIZE)
			{
				//Generamos el errorMsg
				errorLog(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09, new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_09, null);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09);
			}
			else	
			{
				isValid = true;
				infoLog("Tamaño del fichero correcto");
			}
		}
		catch (RdhiXmlTechnicalErrorException e)
		{
			errorLog(e.getMessage(), e);
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw e;
		}
		catch (Exception e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}
	
		return isValid;
		
	}
	
	/**
	 * Metodo que valida si el nombre del fichero XML recibido cumple la nomenclatura correcta
	 * @param filePath
	 * @throws RdhiManagerException
	 */
	public boolean checkFileName(String filePath) throws RdhiXmlTechnicalErrorException, RdhiManagerException
	{	
		infoLog("Validando que el nombre del fichero cumple con la nomenclatura correcta...");
		Boolean isValid = false;
		
		try
		{
			File file = new File(filePath);
			String fileName = file.getName();
			ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
			
			//Validamos el nombre del fichero, comprobando que contenga . y _
			if(!fileName.contains("_") || !fileName.contains("."))
			{
				errorLog(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);
				
				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
				
			//Obtenemos el sufijo del xml
			String xmlType = fileName.substring(fileName.lastIndexOf("_"),fileName.lastIndexOf("."))+"."+Constants.XML_EXTENSION;

			//Listado de sufijos de ficheros XMLs que podemos recibir por parte de las operadoras
			List<String> allowedXmlTypes = Arrays.asList(XmlFileConstants.RDHI_SUFFIX_REQUEST_ACKNOWLEDGEMENT_FILE,XmlFileConstants.RDHI_SUFFIX_RESPONSE_MESSAGE_FILE,XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE,XmlFileConstants.RDHI_SUFFIX_CANCEL_ACKNOWLEDGEMENT_FILE,XmlFileConstants.RDHI_SUFFIX_STATUS_MESSAGE_FILE);
		
			//Obtenemos todas las partes que componen el nombre del fichero
			String[] nameElements = fileName.split("_");
			
			LeasMgr leasMgr = new LeasMgr();
			
			//Verificamos que el nombre del fichero contiene el numero de bloques entre "_" correcto
			infoLog("Verificando los bloques del nombre del fichero");
			if(nameElements.length != 7)
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);
				
				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			
			//Validamos que el LeaId tiene 5 caracteres
			else if(nameElements[0].length() != 5)
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);
				
				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			
			//Validamos que que el valor de Lea del nombre exista en BBDD
			else if (!leasMgr.existLea(nameElements[0]))
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);
				
				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			
			//Validamos que el cspId tiene 3 caracteres
			else if(nameElements[1].length() != 3)
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			
			//Validamos que el numero de peticion(crID) tiene 5 caracteres
			else if(nameElements[2].length() != 5)
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
				
			//Validamos que el IdNum tenga 6 caracteres
			else if(nameElements[3].length() != 6)
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			
			//Validamos que el Year tenga 2 caracteres
			else if(nameElements[4].length() != 2)
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			
			//Validamos que el timeStamp tenga 14 caracteres
			else if(nameElements[5].length() != 14)
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}

			//Si la extension del fichero no es valida, generamos un errorMessage de tipo 01
			else if(!allowedXmlTypes.contains(xmlType))
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			
			CatalogueRequestsMgr catalogueRequestsMgr = new CatalogueRequestsMgr();
			//Eliminamos la R que viene en el nombre del fichero
			String crId = nameElements[2].substring(1);
			if (!catalogueRequestsMgr.existRequestIdentifier(crId))
			{
				errorLog(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01, new RdhiXmlTechnicalErrorException(fileName + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01));
				errorMessageMgr.generateErrorMessageBeforeUnmarshal(file, ErrorMessageConstants.RDHI_ERROR_CODE_01, fileName);
				
				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException(filePath + " " + ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01);
			}
			else
			{
				infoLog("CRID válido");
				isValid = true;
			}
		}
		catch (RdhiXmlTechnicalErrorException e)
		{
			errorLog(e.getMessage(), e);
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw e;
		}
		catch (RdhiManagerException e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw e;
		}
		catch (Exception e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isValid;
	}
	
	/**
	 * Metodo que valida si el nombre del fichero XML recibido cumple la nomenclatura correcta
	 * @param filePath
	 * @throws RdhiManagerException
	 */
	public boolean checkZipFileName(String fileNameNoDate) throws RdhiManagerException
	{	
		infoLog("Validando que el nombre del fichero cumple con la nomenclatura correcta...");
		boolean isValid = true;
		
		try
		{
			//Obtenemos todas las partes que componen el nombre del fichero
			String[] zipName = fileNameNoDate.split("\\.");
			String[] nameElements = zipName[0].split("_");
			
			LeasMgr leasMgr = new LeasMgr();
			
			//Verificamos que el nombre del fichero contiene el numero de bloques entre "_" correcto
			infoLog("Verificando los bloques del nombre del fichero zip");
			if(nameElements.length != 5)
			{
				isValid = false;
				infoLog("El nombre del fichero no es correcto.");
			}
			
			//Validamos que el LeaId tiene 5 caracteres
			else if(nameElements[0].length() != 5)
			{
				isValid = false;
				infoLog("El LeaId del fichero recibido no tiene la longitud correcta.");
			}
			
			//Validamos que que el valor de Lea del nombre exista en BBDD
			else if (!leasMgr.existLea(nameElements[0]))
			{
				isValid = false;
				infoLog("El LEA del fichero recibido no existe.");
			}
			
			//Validamos que el cspId tiene 3 caracteres
			else if(nameElements[1].length() != 3)
			{
				isValid = false;
				infoLog("El CspId del fichero recibido no tiene la longitud correcta.");
			}
			
			//Validamos que el numero de peticion(crID) tiene 5 caracteres
			else if(nameElements[2].length() != 5)
			{
				isValid = false;
				infoLog("El crId del fichero recibido no tiene la longitud correcta.");
			}
				
			//Validamos que el IdNum tenga 6 caracteres
			else if(nameElements[3].length() != 6)
			{
				isValid = false;
				infoLog("El idNum del fichero recibido no tiene la longitud correcta.");
			}
			
			//Validamos que el Year tenga 2 caracteres
			else if(nameElements[4].length() != 2)
			{
				isValid = false;
				infoLog("El año del fichero recibido no tiene la longitud correcta.");
			}
			
			CatalogueRequestsMgr catalogueRequestsMgr = new CatalogueRequestsMgr();
			//Eliminamos la R que viene en el nombre del fichero
			String crId = nameElements[2].substring(1);
			if (!catalogueRequestsMgr.existRequestIdentifier(crId))
			{
				isValid = false;
				infoLog("El CRID del fichero recibido no es válido");
			}			
			if(isValid)
			{
				infoLog("CRID del fichero zip recibido es válido");
			}
		}
		catch (RdhiManagerException e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw e;
		}
		catch (Exception e)
		{
			errorLog(e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isValid;
	}	
	
	/**
	 * Metodo que valida la cabecera para el modulo de recepcion
	 * 
	 * @param filePath Nombre del fichero necesario para el caso en el que haya que eliminarlo de la lista de xml procesados en el WS
	 * @param rdHeaderId
	 * @param retainedDataHeader
	 * @return
	 * @throws RdhiManagerException 
	 * @throws RdhiXmlTechnicalErrorException 
	 */
	public void checkXmlHeader(String filePath, String rdHeaderId, RetainedDataHeader retainedDataHeader) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Validando la cabecera del xml recibido...");
		ErrorMessageMgr errorMsgMgr = new ErrorMessageMgr();
		IntegrationWithControlMgr integrationWithControlMgr = new IntegrationWithControlMgr();
		fileName = FilenameUtils.removeExtension(fileName);
		try
		{
			infoLog("Validamos que existan todos los elementos obligatorios");
			
			//Validamos que exitan todos los datos de la cabecera que se indica en el documento Campos necesarios de entrada_v150204
			if (null == retainedDataHeader.getRequestID().getRequestNumber() || retainedDataHeader.getRequestID().getRequestNumber().isEmpty())
			{
				errorLog("La etiqueta RequestNumber no existe o esta vacía", new RdhiXmlTechnicalErrorException("La etiqueta RequestNumber no existe o esta vacía"));
				errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "requestNumber", ErrorMessageConstants.RDHI_ERROR_CODE_05,fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException("La etiqueta RequestNumber no existe o esta vacía");
			}

			//Validamos el formato de los datos
			infoLog("Todas las etiquetas obligatorias existen. Validamos el contenido");
			
			infoLog("Validamos el formato de la fecha y que sea anterior a hoy");
			//Validando formato de la fecha y que sea una fecha anterior a la del sistema
			Date sentDate = Utiles.getDateFromGneralizedTimeRDHI(retainedDataHeader.getTimeStamp(), "yyyyMMddHHmmssZZZZ");
			//obtenemos la fecha actual desde Utiles para asegurarnos que sea la hora con respecto a Madrid
			Date currentDate = Utiles.getDateGneralizedTimeRDHIFormat(); 
			if (!Pattern.matches(RegExpConstants.RDHI_REGEX_GENERALIZEDTIME, retainedDataHeader.getTimeStamp()) || sentDate.after(currentDate))
			{
				errorLog("El valor de la etiqueta timStamp no es válida", new RdhiXmlTechnicalErrorException("El valor de la etiqueta timeStamp no es válida"));
				errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "<timeStamp>"+retainedDataHeader.getTimeStamp()+"</timeStamp>", ErrorMessageConstants.RDHI_ERROR_CODE_04,fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException("El valor de la etiqueta timeStamp no es válida");
			}
			
			//Validamos que el LEA exista en BBDD
			infoLog("Validamos el valor de LeaId");
			LeasMgr leasMgr = new LeasMgr();
			if (!leasMgr.existLea(retainedDataHeader.getRequestID().getAuthorisedOrganisationID()))
			{
				errorLog("El valor de LeaId no coincide con el que esta en el fichero properties", new RdhiXmlTechnicalErrorException("El valor de LeaId no coincide con el que esta en el fichero properties"));
				errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "<authorisedOrganisationID>"+retainedDataHeader.getRequestID().getAuthorisedOrganisationID()+"</authorisedOrganisationID>", ErrorMessageConstants.RDHI_ERROR_CODE_04,fileName);

				//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
				throw new RdhiXmlTechnicalErrorException("El valor de LeaId no coincide con el que esta en el fichero properties");
			}
			
			//Comprobamos con la BD
			//Comprobamos si es valido el CSP recibido
			infoLog("Comprobamos si es valido el CSP recibido "+retainedDataHeader.getCSPID());
			integrationWithControlMgr.isValidCsp(retainedDataHeader, fileName);
			
			//Comprobacion del requestnumber
			infoLog("Comprobamos si es valido el requestNumber recibido "+retainedDataHeader.getRequestID().getRequestNumber());
			integrationWithControlMgr.isValidRequestNumber(retainedDataHeader, fileName);
			
			//Comprobacion del codigo de pais
			infoLog("Comprobamos si es valido el CountryCode recibido "+retainedDataHeader.getRequestID().getCountryCode());
			integrationWithControlMgr.isValidCountryCode(retainedDataHeader, fileName);
		}
		catch (RdhiXmlTechnicalErrorException e)
		{
			errorLog(e.getMessage(), e);
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw e;
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error al validar la cabecera, " + e.getMessage(), e);
			throw e;
		}
		catch (Exception e)
		{
			errorLog("Error al validar la cabecera, " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo que que comprueba que la peticion no esta cerrada
	 * 
	 * @param filePath
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public boolean checkPetitionState(String requestNumber, String filePath) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		boolean validState = true;
		
		//Validacion de que si el fichero esta en un estado cerrado, si es asi finalizara el procesamiento del fichero.
		int actualFlowState = UtilitiesMgr.selectFlowStatePetition(requestNumber);
		if(actualFlowState == Constants.CLOSED_STATE || actualFlowState == Constants.CLOSED_CANCELED_STATE || actualFlowState == Constants.CLOSED_ERROR_STATE){
			validState = false;
			RdhiXmlTechnicalErrorException technicalErrorException = new RdhiXmlTechnicalErrorException("Error al procesar XML, el estado de la petición es cerrada");
			Utiles.logError.errorLog(ReceivedFileValidationWithControlMgr.class, "Error al procesar XML, el estado de la petición es cerrada", technicalErrorException);
			new ErrorMessageMgr().generateErrorMessageBeforeUnmarshal(new File(filePath), ErrorMessageConstants.RDHI_ERROR_CODE_07,"Error al procesar XML, el estado de la petición es cerrada");
			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw technicalErrorException;
		}
		
		return validState;
	}
	
	public boolean checkPetitionStateZip(String requestNumber) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		boolean validState = true;
		
		//Validacion de que si el fichero esta en un estado cerrado, si es asi finalizara el procesamiento del fichero.
		int actualFlowState = UtilitiesMgr.selectFlowStatePetition(requestNumber);
		if(actualFlowState == Constants.CLOSED_STATE || actualFlowState == Constants.CLOSED_CANCELED_STATE || actualFlowState == Constants.CLOSED_ERROR_STATE){
			validState = false;
			Utiles.log.infoLog("El cambio de estado que intenta realizarse de la petición no es válido");
		}
		
		return validState;
	}
	/**
	 * Comprobamos la firma que recibimos en el fichero de firma
	 * @param createdFile
	 * @return
	 * @throws RdhiManagerException 
	 * @throws IOException 
	 * @throws Exception
	 */
	public VerifyResponse checkSignature(File createdFile) throws RdhiSignatureWebServiceException, RdhiManagerException, IOException{
		
		byte[] inputFileBytes;
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(createdFile);
			inputFileBytes = IOUtils.toByteArray(fis);
		} catch (IOException e) {
			errorLog("Error al leer el fichero "+createdFile.getName()+ " de entrada, " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		try {
			Utiles.log.infoLog("Procedemos a la validación de la firma del fichero: "+createdFile.getName());
			SignatureWebServiceGenericImpl trusted = new SignatureWebServiceGenericImplProxy(Utiles.readConfigWithException(Constants.URL_WEB_SERVICE_VALIDATE, "DwmsConfig"));
			VerifyResponse res = trusted.verify(inputFileBytes, Utiles.readConfigWithException(Constants.SIGNATURE_TYPE_ON_VALIDATION, "DwmsConfig"));
			
			if(res == null || (res.getErrorMessage() != null && Constants.NOT_SUPPORTED_SIGNATURE_TYPE.equals(res.getErrorMessage()))) {
				throw new RdhiSignatureWebServiceException(Constants.NOT_SUPPORTED_SIGNATURE_TYPE);
			}
			
			return res;
		}catch(Exception e) {
			errorLog("Error al validar la firma del fichero "+createdFile.getName() +": "+e.getMessage(), e);
			throw new RdhiSignatureWebServiceException(e.getMessage());
		}finally{
			if(fis!=null){
				fis.close();
			}
		}
	}
}