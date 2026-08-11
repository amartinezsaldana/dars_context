package managers.xml;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Date;

import customs.mappers.LecrimRequestNumberMapper;
import es.dars.lecrim.managers.LecRequestMgr;
import generatedClasses.FurtherInformation;
import generatedClasses.RequestID;
import generatedClasses.RetainedDataHeader;
import sigma.core.mgr.LecIntegrationMgr;
import utilities.Utiles;
import utilities.constants.ErrorMessageConstants;
import utilities.manager.AbstractMgr;

public class LecErrorMsgMgr extends AbstractMgr {


	/**
	 * Método para generar un error message cuando se ha realizado el unmarshall del fichero XML de respuesta
	 * @param retDataHeader
	 * @param errorDetail
	 * @param errorCode
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public String generateErrorMessageAfterUnmarshal(RetainedDataHeader retDataHeader, String errorDetail, String errorCode, String fileName) throws Exception{
		LecRequestMgr lecRqMgr = new LecRequestMgr();
		
		try {
			infoLog("Generamos un error message cuando se ha realizado el unmarshall del fichero XML de respuesta.");
			LecXmlGenerationMgr lecMgr = new LecXmlGenerationMgr();
			FurtherInformation errorInfo = new FurtherInformation();
			errorInfo = mapFutherInformation(errorDetail, errorCode);

			//TODO FIXME consultar de donde obtener la ruta de generación del errorMessage
			//String errorFilePath = Utiles.readConfig("xml_generate_error_path");
			String errorFilePath = lecRqMgr.getFilePathByLecNumber(retDataHeader.getRequestID().getRequestNumber());
			String generatedErrorFileName = lecMgr.generateErrorMessageXml(retDataHeader, errorInfo, fileName, errorFilePath);

			return generatedErrorFileName;
		}catch(Exception e) {
			infoErrorLog("Error al generar el ErrorMessage cuando se ha realizado el unmarshall del fichero XML de respuesta :" + e.getMessage());
			throw e;
		}
	}

	/**
	 * Método para generar un error message cuando aún NO se ha realizado el unmarshall del fichero XML de respuesta
	 * @return
	 * @throws Exception
	 */
	public String generateErrorMessageBeforeUnmarshal(File originFile, String errorDetail, String errorCode) throws Exception{

		try {
			infoLog("Generamos un error message cuando aún NO se ha realizado el unmarshall del fichero XML de respuesta.");
			LecXmlGenerationMgr lecMgr = new LecXmlGenerationMgr();
			FurtherInformation errorInfo = new FurtherInformation();
			errorInfo = mapFutherInformation(errorDetail, errorCode);

			RetainedDataHeader retDataHeader = mapErrorMessageHeaderBeforeUnmarshal(originFile);
			
			//TODO FIXME consultar de donde obtener la ruta de generación del errorMessage
			String errorFilePath = Utiles.readConfig("xml_generate_error_path");
			String generatedErrorFileName = lecMgr.generateErrorMessageXml(retDataHeader, errorInfo, originFile.getName(), errorFilePath);

			return generatedErrorFileName;
		}catch(Exception e) {
			infoErrorLog("Error al generar el ErrorMessage cuando aún NO se ha realizado el unmarshall del fichero XML de respuesta: " + e.getMessage());
			throw e;
		}

	}


	/**
	 * Método para mapear la información del errorMsg en el campo FurtherInformation
	 * @param file
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws Exception
	 */
	public FurtherInformation mapFutherInformation( String errorDetail, String errorCode) throws FileNotFoundException, IOException, Exception
	{
		infoLog("Mapeamos el FurtherInformation antes de hacer unmarshal del fichero recibido.");
		String informationField = "";
		try
		{
			FurtherInformation errorMessage = new FurtherInformation();
			//int errorNumber = 0;

			if(ErrorMessageConstants.RDHI_ERROR_CODE_01.equals(errorCode))
			{
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_01+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_01+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_02.equals(errorCode))
			{
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_02+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_02+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_03.equals(errorCode))
			{		
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_03+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_03+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_04.equals(errorCode)){
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_04+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_04+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_07.equals(errorCode))
			{		
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_07+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_07+errorDetail;
			}
			else if(ErrorMessageConstants.RDHI_ERROR_CODE_09.equals(errorCode)) 
			{		
				informationField = ErrorMessageConstants.RDHI_ERROR_CODE_09+ErrorMessageConstants.RDHI_ERROR_DESCRIPTION_09;
			}

			//Como el campo information tiene que tener longitud máxima de 500, lo limitamos
			if(informationField.length() >= 500) {
				informationField = informationField.substring(0,500);
			}

			errorMessage.setInformation(informationField);
			String errorContactInfo = "DARS S.L.";
			errorMessage.setContactInformation(errorContactInfo);

			//////////////TODO///////////////////
			//		XmlGenerationMgr xmlGenerationMgr = new XmlGenerationMgr();
			//		String errorGenerated = xmlGenerationMgr.generateErrorMessageXml(retainedDataHeader, errorMessage);
			//		
			//		//Si se produce un error en la generacion del errorMsg se lanaza una managerException para mover el archivo a la carpeta de error
			//		if (null == errorGenerated || Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(errorGenerated))
			//		{
			//			throw new RdhiManagerException("Error al generar ErrorMessage sin hacer unmarshal");
			//		}
			//		//Insercion en BBDD de Respuesta si es Control.
			//		if(retainedDataHeader.getRequestID() != null && retainedDataHeader.getRequestID().getAuthorisedOrganisationID() != null) {
			//			//Insercion en BBDD de Respuesta si es Control.
			//			GeneratedErrorsWithControlMgr generatedError = new GeneratedErrorsWithControlMgr();
			//			//Generacion del nombre de fichero que se va a generar.
			//			String jaxbXmlGeneratedName = retainedDataHeader.getRequestID().getRequestNumber()+"_"+retainedDataHeader.getTimeStamp().substring(0,14)+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;
			//			generatedError.insertErrorInDatabase(informationField, errorContactInfo, errorNumber, jaxbXmlGeneratedName, new ResponsesWithControlMgr().getResponseIdByResponseFilename(fileName));
			//		}		
			return errorMessage;
		}
		catch (Exception e)	{
			infoErrorLog("Error al generar la cabecera del ErrorMessage pre-unmarshal: " + e.getMessage());
			throw (e);
		}
	} 



	/*******************ERROR MESSAGE*************************/

	/**
	 * Metodo para generar la cabecera de un ErrorMessage sin haber realizado unmarshal del fichero debido a error en algún punto previo del procesamiento.
	 * @param file
	 * @return
	 * @throws Exception 
	 * @throws URISyntaxException 
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 */
	public RetainedDataHeader mapErrorMessageHeaderBeforeUnmarshal(File file) throws FileNotFoundException, IOException, Exception
	{
		infoLog("Generando cabecera de ErrorMessage sin haber hecho unmarshal del fichero recibido.");
		try
		{
			String fileName = file.getName();
			//Clase para mapear el requestNumer de LECRIM y desglosar cada una de las partes que lo componen
			LecrimRequestNumberMapper lecReqNumber = new LecrimRequestNumberMapper(fileName);

			RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
			RequestID requestId = new RequestID();

			retainedDataHeader.setCSPID(lecReqNumber.getCspAlias());
			requestId.setAuthorisedOrganisationID(lecReqNumber.getLeaAlias());
			requestId.setCountryCode("ES");  //Si no hemos podido hacer unmarshal del XML, fijamos como countryCode España por defecto
			requestId.setRequestNumber(lecReqNumber.getLecNumber());

			retainedDataHeader.setRequestID(requestId);
			retainedDataHeader.setTimeStamp(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));

			return retainedDataHeader;

		}
		catch (Exception e)	{
			infoErrorLog("Error al generar la cabecera del ErrorMessage pre-unmarshal: "+ e.getMessage());
			throw (e);
		}
	} 

}
