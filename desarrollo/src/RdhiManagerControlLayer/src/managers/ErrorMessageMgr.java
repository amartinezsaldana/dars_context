package managers;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Date;

import managers.Reception.WithControl.GeneratedErrorsWithControlMgr;
import managers.Reception.WithControl.ResponsesWithControlMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.XmlFileConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.FurtherInformation;
import generatedClasses.RequestID;
import generatedClasses.RetainedDataHeader;

public class ErrorMessageMgr extends AbstractMgr {
	
	/**
	 * Metodo para generar un ErrorMessage a partir de un fichero sin hacer el unmarshal (porque se haya detectado un fallo previo)
	 * @param file
	 * @param errorCode
	 * @param errorDetail
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException 
	 */
	public void generateErrorMessageBeforeUnmarshal(File file, String errorCode, String errorDetail) throws RdhiManagerException{
		try
		{
			infoLog("Generando ErrorMessage sin haber hecho unmarshal del fichero recibido...");
			String informationField = "";
			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
			ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
			retainedDataHeader = errorMessageMgr.generateErrorMessageHeaderBeforeUnmarshal(file);
			
			FurtherInformation errorMessage = new FurtherInformation();
			int errorNumber = 0;
			if(ErrorMessageConstants.RDHI_ERROR_CODE_01.equals(errorCode))
			{
				errorNumber = 1;
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_01+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_02.equals(errorCode))
			{
				errorNumber = 2;
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_02+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_03.equals(errorCode))
			{		
				errorNumber = 3;
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_03+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_03+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_04.equals(errorCode)){
				errorNumber = 4;
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_04+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_04+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_07.equals(errorCode))
			{		
				errorNumber = 7;
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_07+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_07+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_09.equals(errorCode)) //El error 9 no lleva errorDetail (ver codificacionesNormalizadas_v14)
			{		
				errorNumber = 9;
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_09+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09;
			}
			
			//Como el campo information tiene que tener longitud máxima de 500, lo limitamos
			if(informationField.length() >= 500)
				informationField = informationField.substring(0,500);
			
			errorMessage.setInformation(informationField); 
			String errorContactInfo = Utiles.readConfigWithException(Constants.ERROR_CONTACT_INFO, "RdhiReceptionControlModule");
			errorMessage.setContactInformation(errorContactInfo);
			
			XmlGenerationMgr xmlGenerationMgr = new XmlGenerationMgr();
			String errorGenerated = xmlGenerationMgr.generateErrorMessageXml(retainedDataHeader, errorMessage);
			
			//Si se produce un error en la generacion del errorMsg se lanaza una managerException para mover el archivo a la carpeta de error
			if (null == errorGenerated || Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(errorGenerated))
			{
				throw new RdhiManagerException("Error al generar ErrorMessage sin hacer unmarshal");
			}

			GeneratedErrorsWithControlMgr generatedError = new GeneratedErrorsWithControlMgr();
			//Generacion del nombre de fichero que se va a generar.
			String jaxbXmlGeneratedName = retainedDataHeader.getRequestID().getRequestNumber()+"_"+retainedDataHeader.getTimeStamp().substring(0,14)+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;
			generatedError.insertErrorInDatabase(informationField, errorContactInfo, errorNumber,jaxbXmlGeneratedName , new ResponsesWithControlMgr().getResponseIdByResponseFilename(file.getName()));
		}
		catch(RdhiDAOException e) {
			errorLog("Error al insertar ErrorMessage en BBDD de Respuestas, "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error al generar ErrorMessage sin hacer unmarshal, "+e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw e;
		}
		catch (Exception e)
		{
			errorLog("Error al generar ErrorMessage sin hacer unmarshal",e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo para generar la cabecera de un ErrorMessage sin haber hecho el unmarshal (porque se haya detectado un fallo previo)
	 * @param file
	 * @return
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public RetainedDataHeader generateErrorMessageHeaderBeforeUnmarshal(File file) throws FileNotFoundException, IOException, URISyntaxException, Exception
	{
		
		infoLog("Generando cabecera de ErrorMessage sin haber hecho unmarshal del fichero recibido...");
		//Inicializamos a valores por defecto para el caso en que no consigamos hacer unmarshal del XML recibido
		String cspId = "XXX";
		String crId = "XXXXX";
		String idNum = "XXXXXX";
		String year = "XX";
		String leaId = "XXXXX";
		try
		{
			String requestNumber = leaId + "_" + cspId + "_" + crId + "_" + idNum + "_" + year;
			String fileName = file.getName();
			String[] nameElements = fileName.split("_");
			if(nameElements.length == 7){
				//El lea id es introducido cuando se genera la cadena requestNumber.
				if(nameElements[0].length() == 5)
					leaId = nameElements[0];
				
				if(nameElements[1].length() == 3)
					cspId = nameElements[1];  
				
				if(nameElements[2].length() == 5)
					crId = nameElements[2];
				
				if(nameElements[3].length() == 6)
					idNum = nameElements[3];
				
				if(nameElements[4].length() == 2)
					year = nameElements[4];
			}
			requestNumber = leaId + "_" + cspId + "_" + crId + "_" + idNum + "_" + year;
			
			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
			RequestID requestId = new RequestID();
			
			retainedDataHeader.setCSPID(cspId);
			requestId.setAuthorisedOrganisationID(leaId);
			requestId.setCountryCode("ES");  //Si no hemos podido hacer unmarshal del XML, fijamos como countryCode España por defecto
			requestId.setRequestNumber(requestNumber);
			
			retainedDataHeader.setRequestID(requestId);
			retainedDataHeader.setTimeStamp(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			return retainedDataHeader;
			
		}
		catch (Exception e)
		{
			errorLog("Error al generar la cabecera del ErrorMessage",e);
			throw new RdhiManagerException("Error al generar la cabecera del ErrorMessage");
		}
	
	} 
	
	/**
	 * Metodo para generar un ErrorMessage despues de hacer unmarshal
	 * 
	 * @param retainedDataHeader Cabecera obtenida de la peticion despues de hacer unmarshal
	 * @param errorDetail
	 * @param errorCode
	 * @throws RdhiManagerException
	 */
	public void generateErrorMessageAfterUnmarshal (RetainedDataHeader retainedDataHeader, String errorDetail, String errorCode, String fileName) throws RdhiManagerException
	{
		infoLog("Generando ErrorMessage después de hacer unmarshal del fichero recibido...");
		String informationField = "";
				
		try
		{
			//Lo unico que cambiamos de la cabecera es el TimeStamp
			retainedDataHeader.setTimeStamp(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			//Eliminamos el bloque nationalDataHeadersParameters
			retainedDataHeader.setNationalHeaderParameters(null);
			
			FurtherInformation errorMessage = new FurtherInformation();
			int errorNumber = 0;
			
			if(ErrorMessageConstants.RDHI_ERROR_CODE_05.equals(errorCode))
			{
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_05+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_05+errorDetail;
				errorNumber = 5;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_04.equals(errorCode))
			{
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_04+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_04+errorDetail;
				errorNumber = 4;
			} 
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_07.equals(errorCode))
			{		
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_07+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_07+errorDetail;
				errorNumber = 7;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_06.equals(errorCode))
			{		
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_06+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_06+errorDetail;
				errorNumber = 6;
			}
			
			//Como el campo information tiene que tener longitud máxima de 500, lo limitamos
			if(informationField.length() >= 500)
				informationField = informationField.substring(0,500);
			
			errorMessage.setInformation(informationField);
			String errorContactInfo = Utiles.readConfigWithException(Constants.ERROR_CONTACT_INFO, "RdhiReceptionControlModule");
			errorMessage.setContactInformation(errorContactInfo);
			
			XmlGenerationMgr xmlGenerationMgr = new XmlGenerationMgr();
			String errorGenerated = xmlGenerationMgr.generateErrorMessageXml(retainedDataHeader, errorMessage);
			
			//Si se produce un error en la generacion del errorMsg se lanaza una managerException para mover el archivo a la carpeta de error
			if (null == errorGenerated || Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(errorGenerated))
			{
				throw new RdhiManagerException("Error al generar ErrorMessage sin hacer unmarshal");
			}
			//Insercion en BBDD de Respuesta si es Control.
			if(retainedDataHeader.getRequestID() != null && retainedDataHeader.getRequestID().getAuthorisedOrganisationID() != null) {
				//Insercion en BBDD de Respuesta si es Control.
				GeneratedErrorsWithControlMgr generatedError = new GeneratedErrorsWithControlMgr();
				//Generacion del nombre de fichero que se va a generar.
				String jaxbXmlGeneratedName = retainedDataHeader.getRequestID().getRequestNumber()+"_"+retainedDataHeader.getTimeStamp().substring(0,14)+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;
				generatedError.insertErrorInDatabase(informationField, errorContactInfo, errorNumber, jaxbXmlGeneratedName, new ResponsesWithControlMgr().getResponseIdByResponseFilename(fileName));
			}
		}catch(RdhiDAOException e) {
			
			errorLog("Error al insertar ErrorMessage en BBDD de Respuestas, "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		}
		catch (RdhiManagerException e)
		{
			errorLog("Error al generar ErrorMessage sin hacer unmarshal, "+e.getMessage(), e);
			//Lanzamos esta excepcion, que se captura en el PollerReception, para que mueva el xml a la carpeta de "error"
			throw e;
		}
		catch (Exception e)
		{
			errorLog("Error al generar ErrorMessage después de hacer unmarshal",e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}