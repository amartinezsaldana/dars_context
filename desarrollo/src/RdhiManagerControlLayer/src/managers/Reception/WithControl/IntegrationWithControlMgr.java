package managers.Reception.WithControl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;

import managers.CountriesMgr;
import managers.CspsMgr;
import managers.DataHeadersMgr;
import managers.ErrorMessageMgr;
import managers.SentRequestsMgr;
import managers.UtilitiesMgr;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.ExcelConstants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomDataHeadersDAO;
import excelGenerators.ExcelGeneratorMgr;
import exceptions.RdhiGenerateExcelException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;
import exceptions.RdhiXmlTechnicalErrorException;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;

/**
 * Clase manager encargada de trabajar con BBDD
 * 
 * @author DARS
 *
 */
public class IntegrationWithControlMgr extends AbstractMgr {
	
	/**
	 * Metodo que genera el fichero excel a partir de una respuesta recibida y que lo devuelve como un byte array para su insercion en BBDD de respuesta.
	 * 
	 * @param excelName Nombre del xml recibido sin extension
	 * @param csp
	 * @param petitionType
	 * @param retainedDataMessage
	 * @throws RdhiGenerateExcelException
	 * @throws RdhiManagerException
	 */
	public byte[] generateExcel(String excelName, String fileName,String csp, int petitionType, RetainedDataMessage retainedDataMessage) throws RdhiGenerateExcelException, RdhiManagerException
	{
		ExcelGeneratorMgr excelGeneratorWithControlMgr = new ExcelGeneratorMgr();
		
		try
		{
			HSSFWorkbook excelGeneratedFile = excelGeneratorWithControlMgr.generateExcelfromRetainedDataMessage(retainedDataMessage, petitionType, excelName,ExcelConstants.DATO_APORTADO + new SentRequestsMgr().obtenerDatoAportadoBBDD(retainedDataMessage, fileName));
			
			if (null == excelGeneratedFile)
				//Lanzamos la excepcion para deshacer el cambio de estado y para mover el xml recibido a la carpeta de error al lanzar una RdhiManagerException
				throw new RdhiGenerateExcelException("Error al generar el fichero xls "+excelName);
			
			//Si nos viene el Excel con contenido o si nos viene vacío pero pintamos los vacíos.
			if(excelGeneratedFile.getNumberOfSheets() > 0 || Utiles.getBooleanExcelVacios()) {		        
		        //Generamos el byte array para ser utilizado en la insercion.
		        ByteArrayOutputStream bos = new ByteArrayOutputStream();
		        try {
		        	excelGeneratedFile.write(bos);
		        } finally {
		            bos.close();
		        }
		        byte[] bytes = bos.toByteArray();
		        return bytes;
			}else {
				return new byte[0];
			}
		} catch(RdhiNoPropertyFoundException e){
			errorLog("Error en el método generateExcel: "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiGenerateExcelException e) {
			errorLog("Error en el método generateExcel: "+e.getMessage(), e);
			throw e;
		} catch (RdhiManagerException e) {
			errorLog("Error en el método generateExcel: "+e.getMessage(), e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw e;
		} catch (FileNotFoundException e) {
			errorLog("Error en el método generateExcel: "+e.getMessage(), e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw new RdhiManagerException(e.getMessage());
		} catch (IOException e) {
			errorLog("Error en el método generateExcel: "+e.getMessage(), e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			errorLog("Error en el método generateExcel: "+e.getMessage(), e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog("Error en el método generateExcel: "+e.getMessage(), e);
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Metodo que comprueba si se puede realizar el cambio de estado y lo realiza si se puede
	 * 
	 * @param retainedDataHeader
	 * @param futureState
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public String modifyFlowStatePetition(RetainedDataHeader retainedDataHeader, int futureState , String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException 
	{
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		String requestNumber = retainedDataHeader.getRequestID().getRequestNumber();
		
		//Actualizar el estado en BBDD
		SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
		//Obtenemos el estado actual
		infoLog("Obtenemos el estado actual");
		int actualFlowState = UtilitiesMgr.selectFlowStatePetition(requestNumber);
		infoLog("Estado obtenido: "+actualFlowState);
		
		//Comprobamos si se puede actualizar el estado
		infoLog("Comprobamos si podemos realizar el cambio de estado");
		if (!sentRequestsMgr.isflowStateChangeCorrect(actualFlowState, futureState)){
			UtilitiesMgr.generateRdhiXmlTechnicalErrorException(IntegrationWithControlMgr.class, retainedDataHeader, ErrorMessageConstants.RDHI_ERROR_CODE_07, "Error al procesar la petición, se ha intentado hacer un cambio de estado inválido",fileName);
		}
		
		//Actualizamos el estado
		infoLog("Actualizamos el estado");
		if(!UtilitiesMgr.updateFlowStatePetition(requestNumber, futureState,fileName))
		{
			infoErrorLog("Se ha producido un error al actualizar el estado de la petición al estado "+futureState+".");
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw new RdhiManagerException("Se ha producido un error al actualizar el estado de la petición al estado "+futureState+".");
		}
		else
		{
			//Indicamos que el tratamiento del ack recibido termino ok, para que en la capa superior se mueva xml al directorio procesados
			infoLog("Se ha actualizado el estado de la petición "+requestNumber+" al estado "+futureState+".");
			validationProcess = Constants.RDHI_REQUEST_RESPONSE_OK;
		}
		
		return validationProcess;
	}
	
	public String modifyFlowStatePetition(String reqNumber, int futureState , String fileName) throws RdhiManagerException 
	{
		String validationProcess = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		//Obtenemos el estado actual
		infoLog("Obtenemos el estado actual");
		int actualFlowState = UtilitiesMgr.selectFlowStatePetition(reqNumber);
		infoLog("Estado obtenido: "+actualFlowState);

		infoLog("Actualizamos el estado");
		if(!UtilitiesMgr.updateFlowStatePetition(reqNumber, futureState,fileName))
		{
			infoErrorLog("Se ha producido un error al actualizar el estado de la petición al estado "+futureState+".");
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			throw new RdhiManagerException("Se ha producido un error al actualizar el estado de la petición al estado "+futureState+".");
		}
		else
		{
			//Indicamos que el tratamiento del ack recibido termino ok, para que en la capa superior se mueva xml al directorio procesados
			infoLog("Se ha actualizado el estado de la petición "+reqNumber+" al estado "+futureState+".");
			validationProcess = Constants.RDHI_REQUEST_RESPONSE_OK;
		}
		
		return validationProcess;
	}
	
	/**
	 * Metodo que comprueba si el CSP es valido buscandolo en BBDD
	 * 
	 * @param retainedDataHeader
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public void isValidCsp(RetainedDataHeader retainedDataHeader,String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Validando CSP");
		CspsMgr cspsMgr = new CspsMgr();
		
		//Buscamos CSPID en la base de datos
		//En BD no existe CSP con id 0
		int cspId = cspsMgr.getCspIdFromCspAlias(retainedDataHeader.getCSPID());
		if (cspId == 0)
		{
			ErrorMessageMgr errorMsgMgr = new ErrorMessageMgr();
			errorLog("El CSP recibido no se encuentra en la base de datos", new RdhiXmlTechnicalErrorException("El CSP recibido no se encuentra en la base de datos"));
			errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "<cSPID>"+retainedDataHeader.getCSPID()+"</cSPID>", ErrorMessageConstants.RDHI_ERROR_CODE_04,fileName);

			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw new RdhiXmlTechnicalErrorException("El CSP recibido no se encuentra en la base de datos");
		}
		else
		{
			infoLog("CSP válido");
		}
	}
	
	/**
	 * Metodo que comprueba si el Request Number es valido buscandolo en BBDD
	 * 
	 * @param retainedDataHeader
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public void isValidRequestNumber(RetainedDataHeader retainedDataHeader,String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Validando Request Number");
		//Comprobamos si el requestNumber existe en la BD
		DataHeadersMgr dataHeadersMgr = new DataHeadersMgr();
		String reqNum = retainedDataHeader.getRequestID().getRequestNumber();
		CustomDataHeadersDAO customDataHeadersDao = dataHeadersMgr.getDataHeaderByReqNum(reqNum);
		
		//Comprobamos si el dataHeader es nulo o el id es 0 => no existe en la BD
		if (customDataHeadersDao == null || customDataHeadersDao.getDATA_HEADER_ID() == 0)
		{
			ErrorMessageMgr errorMsgMgr = new ErrorMessageMgr();
			errorLog("El requestNumber recibido no se encuentra en la base de datos", new RdhiXmlTechnicalErrorException("El requestNumber recibido no se encuentra en la base de datos"));
			errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "<RequestNumber>"+reqNum+"</RequestNumber>", ErrorMessageConstants.RDHI_ERROR_CODE_04,fileName);

			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw new RdhiXmlTechnicalErrorException("El requestNumber recibido no se encuentra en la base de datos");
		}
		else
		{
			infoLog("Request Number válido");
		}
	}
	
	/**
	 * Metodo que comprueba si el Country Code es valido buscandolo en BBDD
	 * 
	 * @param retainedDataHeader
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public void isValidCountryCode(RetainedDataHeader retainedDataHeader,String fileName) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		infoLog("Validando Country Code");
		CountriesMgr countriesMgr = new CountriesMgr();
		String countryCode = retainedDataHeader.getRequestID().getCountryCode();
		int countryId = countriesMgr.getCountryIdFromCountryCode(countryCode);
		//Buscamos CountryCode en la base de datos
		//En BD no existe Country con id 0
		if (countryId == 0)
		{
			ErrorMessageMgr errorMsgMgr = new ErrorMessageMgr();
			errorLog("El CountryCode recibido no se encuentra en la base de datos", new RdhiXmlTechnicalErrorException("El CountryCode recibido no se encuentra en la base de datos"));
			errorMsgMgr.generateErrorMessageAfterUnmarshal(retainedDataHeader, "<countryCode>"+countryCode+"</countryCode>", ErrorMessageConstants.RDHI_ERROR_CODE_04,fileName);

			//LANZAMOS ESTA EXCEPCION PARA MOVER EL XML A LA CARPETA DE XMLS PROCESADOS AL RECOGERLA EN EL PollerReception
			throw new RdhiXmlTechnicalErrorException("El CountryCode recibido no se encuentra en la base de datos");
		}
		else
		{
			infoLog("Country Code válido");
		}
	}
}
