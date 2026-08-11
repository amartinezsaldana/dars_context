package managers;

import files.FileUtilities;
import files.local.LocalFileUtilities;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import hibernateBeans.Hi1RequestsBean;
import hibernateBeans.InputFieldAddrInfBean;
import hibernateBeans.InputFieldAuthInfBean;
import hibernateBeans.InputFieldCoordinatesBean;
import hibernateBeans.InputFieldIpPortBean;
import hibernateBeans.InputFieldNamesBean;
import hibernateBeans.InputFieldNumSerieBean;
import hibernateBeans.InputFieldPaymentsBean;
import hibernateBeans.InputFieldTelephonyBean;
import hibernateBeans.InputFieldsBean;
import hibernateBeans.SentRequestsBean;
import hibernateDaos.AdditionalAttachmentsDAO;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.HiRejectionsDAO;
import hibernateDaos.InputFieldTypesDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import org.apache.commons.lang.StringUtils;

import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.ErrorMessageConstants;
import utilities.constants.InputFieldsConstants;
import utilities.constants.OmvConstants;
import utilities.manager.AbstractMgr;
import customBeans.CustomWarrantsBean;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantsDAO;
import customDaos.WithControl.CustomPrealtaRequestDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;

public class SentRequestsMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.SENT_REQUESTS
 *
 */

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 */
	public String loadSentRequests(HttpServletRequest req) throws RdhiManagerException{
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");

		int inicio;
		int limit;
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
//			int serviceId = Utiles.getParameterInt(req, "service_id",-1);
	
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			Vector filtros = cargarFiltrosRDHI(req, sentRequestsDAO.getTabla());
			
			beans = sentRequestsDAO.getBeans(0, inicio, limit, filtros,sort, dir);

			numReg = beans.size();
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return responseMgr;
	}

	/**
	 * Metodo que inserta en la tabla SENT_REQUESTS la peticion del catalogo correspondiente al sentRequestsBean
	 * @param sentRequestsBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertSentRequest(SentRequestsBean sentRequestsBean) throws RdhiManagerException {
		
		int sentRequestId = 0;
	
		try 
		{
	
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			sentRequestsDAO.beanToODB(sentRequestsBean);
		
			infoLog(sentRequestsDAO.getInsert());
			
			sentRequestId = sentRequestsDAO.insert(null, 0);
						
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return sentRequestId;
	}
	
	/**
	 * Metodo que devuelve el mayor SENT_REQUEST_ID de la BBDD (Usamos esto para generar el IDNUM del REQUESTNUMBER)
	 * @return
	 * @throws RdhiManagerException
	 */
	public int obtainMaxSentRequestId() throws RdhiManagerException {
		
		int maxSentRequestId = 0;
	
		try 
		{
	
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			sentRequestsDAO.getUltimoRegistro(null, 0, "SENT_REQUEST_ID");
			
			maxSentRequestId = sentRequestsDAO.getSENT_REQUEST_ID();
						
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return maxSentRequestId;
	}
	
	/**
	 * Metodo para actualizar el FlowState de una SentRequests
	 * @param sentRequestId
	 * @param newFlowStateId
	 * @throws RdhiManagerException
	 */
	public void updateFlowState(int sentRequestId, int newFlowStateId) throws RdhiManagerException
	{	
		try 
		{	
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			
			sentRequestsDAO.setSENT_REQUEST_PK_ID(sentRequestId);
			//Nos permite rellenar el DAO.
			sentRequestsDAO.select(null,0);
			
			sentRequestsDAO.setFLOW_STATE_ID(newFlowStateId);
			sentRequestsDAO.update(null,0);
			
			infoLog(sentRequestsDAO.getUpdate());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo para actualizar el RdhiState de una SentRequests
	 * @param sentRequestId
	 * @param newRdhiState
	 * @param editingUserId
	 * @throws RdhiManagerException
	 */
	public void updateRdhiState(int sentRequestId, int newRdhiState, String editingUserName) throws RdhiManagerException
	{	
		try 
		{	
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			
			sentRequestsDAO.setSENT_REQUEST_PK_ID(sentRequestId);

			sentRequestsDAO.select(null,0);

			//Si la peticion pasa ha estado edicion, modificaremos el editing_user_id por el usuario que estara editando dicha peticion.
//			if(newRdhiState == Constants.EDITING){
//				sentRequestsDAO.setEDITING_USER_NAME(editingUserName);
//			}else{
//				sentRequestsDAO.setEDITING_USER_NAME("");
//			}
			sentRequestsDAO.setRDHI_STATE(newRdhiState);
			
			sentRequestsDAO.update(null,0);
			infoLog(sentRequestsDAO.getUpdate());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo que modifica la columna Rdhi State de la tabla SENT_REQUESTS.
	 * @param retainedDataHeader
	 * @param status Estado al que cambiar.
	 * @return
	 * @throws RdhiManagerException
	 */
	public String modifyRdhiState(RetainedDataHeader retainedDataHeader,int status) throws RdhiManagerException{
		if (!UtilitiesMgr.updateRdhiStatePetition(retainedDataHeader.getRequestID().getRequestNumber(),status ))
		{
			infoErrorLog("Se ha producido un error al actualizar el estado de la petición");
			
			//Generamos una excepcion. En la capa superior se copiara el xml a la carpeta "Error"
			
			throw new RdhiManagerException("Se ha producido un error al actualizar el estado de la petición");
		}
		else
		{
			//Indicamos que el tratamiento del ack recibido termino ok, para que en la capa superior se mueva xml al directorio procesados
			infoLog("Se ha actualizado el estado de la petición "+retainedDataHeader.getRequestID().getRequestNumber());
			return Constants.RDHI_REQUEST_RESPONSE_OK;
		}
	}
	/**
	 * Metodo para obtener una peticion 
	 * 
	 * @param dataHeaderId
	 * @return
	 * @throws RdhiManagerException
	 */
	public SentRequestsDAO getFromDataHeaderId(int dataHeaderId) throws RdhiManagerException
	{	
		//Objeto para obtener la query para cargar la peticion con el dataHeaderId
		CustomSentRequestsDAO sentRequestsDAO = new CustomSentRequestsDAO();
		//Objeto que va a contener la informacion de la peticion
		SentRequestsDAO srDAO = new SentRequestsDAO();
		try 
		{	
			sentRequestsDAO.setDATA_HEADER_ID(dataHeaderId);
			
			String querySentRequest = sentRequestsDAO.getSelectFromDataHeaderId(dataHeaderId);
			srDAO.getBean(null, querySentRequest, 0);
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return srDAO;
	}
	
	/**
	 * Metodo para obtener FLOW_STATE_ID de la peticion 
	 * 
	 * @param sentRequestId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getFlowState(int sentRequestId) throws RdhiManagerException
	{	
		int flowStateId = -1;
		try 
		{	
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			sentRequestsDAO.setSENT_REQUEST_PK_ID(sentRequestId);
			String querySentRequest = sentRequestsDAO.getSelect();
			sentRequestsDAO.getBean(null, querySentRequest, 0);
			flowStateId = sentRequestsDAO.getFLOW_STATE_ID();
		}
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return flowStateId;
	}
	
	/**
	 * Metodo para obtener RDHI_STATE de la peticion 
	 * 
	 * @param sentRequestId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getRdhiState(int sentRequestId) throws RdhiManagerException
	{	
		int rdhiState = -1;
		try 
		{	
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			sentRequestsDAO.setSENT_REQUEST_PK_ID(sentRequestId);
			String querySentRequest = sentRequestsDAO.getSelect();
			sentRequestsDAO.getBean(null, querySentRequest, 0);
			rdhiState = sentRequestsDAO.getRDHI_STATE();
		}
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return rdhiState;
	}
	/**
	 * Metodo que valida que desde un FLOW_STATE de la tabla SENT_REQUESTS se pueda pasar a otro estado ( future_state).
	 * @param current_state Estado que la peticion tiene actualmente
	 * @param future_state Estado que se le quiere asignar a la peticion.
	 * @return
	 */
	public boolean isflowStateChangeCorrect(int current_state, int future_state){
		switch(current_state){
			case Constants.DRAFT_STATE:
				if(future_state == Constants.SENT_STATE){
					return true;
				}
				break;
			case Constants.SENT_STATE:
				if(future_state == Constants.ACTIVE_STATE || future_state == Constants.CLOSED_ERROR_STATE){
					return true;
				}
				break;
			case Constants.ACTIVE_STATE:
				if(future_state == Constants.INCOMPLETE_RESPONSE_STATE || future_state == Constants.COMPLETE_RESPONSE_STATE || future_state == Constants.CANCEL_SENT_STATE || future_state == Constants.CLOSED_REJECTED){
					return true;
				}
				break;
			case Constants.INCOMPLETE_RESPONSE_STATE:
				if(future_state ==  Constants.INCOMPLETE_RESPONSE_STATE || future_state == Constants.COMPLETE_RESPONSE_STATE || future_state == Constants.CANCEL_SENT_STATE || future_state == Constants.CLOSED_ERROR_STATE ){
					return true;
				}
				break;
			case Constants.COMPLETE_RESPONSE_STATE:
				if(future_state ==  Constants.CLOSED_STATE ||  future_state ==  Constants.CLOSED_ERROR_STATE ){
					return true;
				}
				break;
			case Constants.CANCEL_SENT_STATE:
				if(future_state ==  Constants.CLOSED_CANCELED_STATE ||  future_state ==  Constants.CLOSED_ERROR_STATE ){
					return true;
				}
				break;
			default:
				return false;
		}
		return false;
	}

	/**
	 * Metodo con el que obtenemos el Request_number de una peticion a partir de su SENT_REQUEST_PK_ID.
	 * @param sentRequestPk
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getRequestNumberBySentRequestIdPk(int sentRequestPk) throws RdhiManagerException {
		//Objeto para obtener la query para cargar la peticion con el sentRequestPk.
		CustomSentRequestsDAO sentRequestsDAO = new CustomSentRequestsDAO();
		//Objeto que va a contener la informacion de la peticion
		SentRequestsDAO srDAO = new SentRequestsDAO();
		try 
		{	
			sentRequestsDAO.setSENT_REQUEST_PK_ID(sentRequestPk);
			String querySentRequest = sentRequestsDAO.getSelectFromSentRequestPkId(sentRequestPk);
			srDAO.getBean(null, querySentRequest, 0);
			return srDAO.getREQUEST_NUMBER();
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo con el que obtenemos el SENT_REQUEST_PK_ID de una peticion a partir de su Request_number.
	 * @param regularPath
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiXmlTechnicalErrorException
	 */
	public int getSentRequestIdPKByRequestNumber(String regularPath, String requestNumber) throws RdhiManagerException, RdhiXmlTechnicalErrorException {
		
		//Objeto para obtener la query para cargar la peticion con el sentRequestPk.
		CustomSentRequestsDAO sentRequestsDAO = new CustomSentRequestsDAO();
		//Objeto que va a contener la informacion de la peticion
		SentRequestsDAO srDAO = new SentRequestsDAO();
		try 
		{	
			sentRequestsDAO.setREQUEST_NUMBER(requestNumber);
			String querySentRequest = sentRequestsDAO.getSelectFromRequestNumber(requestNumber);
			srDAO.getBean(null, querySentRequest, 0);
			
			if(srDAO.getSENT_REQUEST_PK_ID() == 0) {
				//Error 4 .
	    		Utiles.logError.errorLog(SentRequestsMgr.class, "Error al procesar un fichero XML recibido "+requestNumber+". ",new RdhiXmlTechnicalErrorException(" El fichero recibido no hace referencia a ninguna petición de la base de datos."));
				
	    		ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				//Si ocurre una excepcion en el marshal, generamos un ErrorMessage con el error tipo 4
	    		errorMessageMgr.generateErrorMessageBeforeUnmarshal(new File(regularPath), ErrorMessageConstants.RDHI_ERROR_CODE_04,  "<RequestNumber>"+requestNumber+"</RequestNumber>" );
	    		
				//Technical.
	    		throw new RdhiXmlTechnicalErrorException("El fichero recibido no hace referencia a ninguna petición de la base de datos.");
			}
			
			return srDAO.getSENT_REQUEST_PK_ID();
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
			
		}catch (RdhiXmlTechnicalErrorException e) {
			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	/**
	 * Metodo que se encarga de obtener a partir de un RequestNumber de una respuesta recibida, el dato aportado que ya almacenamos en BBDD y darle un formato específico.
	 * @param retainedDataMessage
	 * @param fileName
	 * @return
	 * @throws Exception
	 */
	public String obtenerDatoAportadoBBDD(RetainedDataMessage retainedDataMessage, String fileName) throws Exception {
		
		RetainedDataHeader retainedDataHeader = retainedDataMessage.getRetainedDataHeader();
		String requestNumber = retainedDataHeader.getRequestID().getRequestNumber();
		
		int inputFieldId;
		String datoAportado = "";
		//Consulta a la tabla SENT_REQUESTS para obtener el INPUT_FIELD_ID
		CustomSentRequestsDAO sentRequestsDAO = new CustomSentRequestsDAO();
		SentRequestsDAO srDAO = new SentRequestsDAO();
		try 
		{	
			sentRequestsDAO.setREQUEST_NUMBER(requestNumber);
			String querySentRequest = sentRequestsDAO.getSelectFromRequestNumber(requestNumber);
			srDAO.getBean(null, querySentRequest, 0);
			
			if(srDAO.getSENT_REQUEST_PK_ID() == 0 || srDAO.getINPUT_FIELD_ID() == 0 ) {
	    		//En este caso se ha producido un error tecnico, se debe mover el xml al directorio de Procesados
	    		Utiles.logError.errorLog(SentRequestsMgr.class, "Error al procesar un fichero XML recibido "+requestNumber+". ",new RdhiManagerException(" El fichero recibido no hace referencia a ninguna petición."));
								
	    		throw new RdhiManagerException("El fichero recibido no hace referencia a ninguna petición.");
			}else {
				//Como hemos encontrado un registro , tomaremos su INPUT_FIELD_ID.
				inputFieldId = srDAO.getINPUT_FIELD_ID();
			}
			
			/******* COMO NO SABEMOS QUE TIPO DE INPUT_FIELD ES, TENDREMOS QUE CONSULTAR TODAS LAS TABLAS *******/	
			
			//Consulta a la tabla INPUT_FIELD_TELEPHONY.
			InputFieldTelephonyMgr inputFieldTelephonyMgr = new InputFieldTelephonyMgr();
			InputFieldTelephonyBean inputFieldTelephonyBean = inputFieldTelephonyMgr.obtainInputField(inputFieldId);
			if(inputFieldTelephonyBean != null) {
				return inputFieldTelephonyBean.getINPUT_FIELD_NUMBER();
			}
			
			//Consulta a la tabla INPUT_FIELDS.
			InputFieldsMgr inputFieldsMgr = new InputFieldsMgr();
			InputFieldsBean inputFieldsBean = inputFieldsMgr.obtainInputField(inputFieldId);
			if(inputFieldsBean != null) {
				return inputFieldsBean.getINPUT_FIELD_VALUE();
			}
			
			//Consulta a la tabla INPUT_FIELD_ADDR_INF.
			InputFieldAddrInfMgr inputFieldAddrInfMgr = new InputFieldAddrInfMgr();
			InputFieldAddrInfBean inputFieldAddrInfBean = inputFieldAddrInfMgr.obtainInputField(inputFieldId);
			if(inputFieldAddrInfBean != null) {
				return inputFieldAddrInfBean.getSTREET_NAME()+","+inputFieldAddrInfBean.getTOWN_CODE();
			}
			
			//Consulta a la tabla INPUT_FIELD_AUTH_INF.
			InputFieldAuthInfMgr inputFieldAuthInfMgr = new InputFieldAuthInfMgr();
			InputFieldAuthInfBean inputFieldAuthInfBean = inputFieldAuthInfMgr.obtainInputField(inputFieldId);
			if(inputFieldAuthInfBean != null) {
				return inputFieldAuthInfBean.getINPUT_FIELD_AUTH_INF_TYPE() + "-" + inputFieldAuthInfBean.getINPUT_FIELD_AUTH_INF_DOCUMENT();
	
			}
			//Consulta a la tabla INPUT_FIELD_COORDINATES.
			InputFieldCoordinatesMgr inputFieldCoordinatesMgr = new InputFieldCoordinatesMgr();
			InputFieldCoordinatesBean inputFieldCoordinatesBean = inputFieldCoordinatesMgr.obtainInputField(inputFieldId);
			if(inputFieldCoordinatesBean != null) {
				return inputFieldCoordinatesBean.getLONGITUDE()+","+inputFieldCoordinatesBean.getLATITUDE()+"/" +inputFieldCoordinatesBean.getMAP_DATUM() + "/" + inputFieldCoordinatesBean.getAZIMUTH();
			}
			
			//Consulta a la tabla INPUT_FIELD_IP_PORT.
			InputFieldIpPortMgr inputFieldIpPortMgr = new InputFieldIpPortMgr();
			InputFieldIpPortBean inputFieldIpPortBean = inputFieldIpPortMgr.obtainInputField(inputFieldId);
			if(inputFieldIpPortBean != null) {
				if(!"".equals(inputFieldIpPortBean.getIP_V4_BINARY_ADD())) {
					return inputFieldIpPortBean.getIP_V4_BINARY_ADD() + ":" + inputFieldIpPortBean.getPORT_NUMBER();
				}
				if(!"".equals(inputFieldIpPortBean.getIP_V6_BINARY_ADD())) {
					return inputFieldIpPortBean.getIP_V6_BINARY_ADD() + ":" + inputFieldIpPortBean.getPORT_NUMBER();
				}
				if(!"".equals(inputFieldIpPortBean.getIP_TEXT_ADD())) {
					return inputFieldIpPortBean.getIP_TEXT_ADD() + ":" + inputFieldIpPortBean.getPORT_NUMBER();
				}
			}
			
			//Consulta a la tabla INPUT_FIELD_NAMES.
			InputFieldNamesMgr inputFieldNamesMgr = new InputFieldNamesMgr();
			InputFieldNamesBean inputFieldNameBean = inputFieldNamesMgr.obtainInputField(inputFieldId);
			if(inputFieldNameBean != null) {
				return inputFieldNameBean.getFIRSTNAME() + " " + inputFieldNameBean.getSURNAME();
			}
			
			//Consulta a la tabla INPUT_FIELD_NUM_SERIE.
			InputFieldNumSerieMgr inputFieldNumSerieMgr = new InputFieldNumSerieMgr();
			InputFieldNumSerieBean inputfieldnumBean = inputFieldNumSerieMgr.obtainInputField(inputFieldId);
			if(inputfieldnumBean != null) {
				return inputfieldnumBean.getDEVICE_ID_TYPE() + ":" + inputfieldnumBean.getTELEPHONY_DEVICE_ID();
	
			}
			
			//Consulta a la tabla INPUT_FIELD_PAYMENTS.
			InputFieldPaymentInfMgr inputFieldPaymentInfMgr = new InputFieldPaymentInfMgr();
			InputFieldPaymentsBean inputFieldPaymentsBean = inputFieldPaymentInfMgr.obtainInputField(inputFieldId);
			if(inputFieldPaymentsBean != null) {
				return inputFieldPaymentsBean.getINPUT_FIELD_PAYMENT_METHOD_NUM() + "-" + inputFieldPaymentsBean.getINPUT_FIELD_PAYMENT_AMOUNT() + "-" + inputFieldPaymentsBean.getINPUT_FIELD_PAYMENT_DATE();
			}
		}catch(RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiManagerException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
		return datoAportado;
	}
	
	
	/**
	 * Método para recuperar el SentRequestPKid de una petición según su requestNumber
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getSentRequestIdPKByRequestNumber(String requestNumber) throws RdhiManagerException {
		//Objeto para obtener la query para cargar la peticion con el sentRequestPk.
		CustomSentRequestsDAO sentRequestsDAO = new CustomSentRequestsDAO();
		//Objeto que va a contener la informacion de la peticion
		SentRequestsDAO srDAO = new SentRequestsDAO();
		try 
		{	
			sentRequestsDAO.setREQUEST_NUMBER(requestNumber);
			String querySentRequest = sentRequestsDAO.getSelectFromRequestNumber(requestNumber);
			srDAO.getBean(null, querySentRequest, 0);
			
			return srDAO.getSENT_REQUEST_PK_ID();
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
			
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	
	
	public ArrayList<Object> getSentRequestsByWarrantId(HttpServletRequest req) throws RdhiManagerException{
		
		CustomSentRequestsDAO customSentRequestsDao = new CustomSentRequestsDAO();
		SentRequestsDAO sentRequestDao = new SentRequestsDAO();
		Vector<?> beansSentRequest = new Vector<Object>();
		ArrayList<Object> SentRequestList = new ArrayList<Object>();
		//Condición que añadimos a la query para recuperar las peticiones que hayan sido generadas.
		String stateFilterQuery = " AND SENT_REQUESTS.RDHI_STATE IN("+ Constants.CONFIRMED +","+ Constants.SENT_TO_CSP + ")";
		try 
		{	
			int warrantPkId = Utiles.getParameterInt(req, "WARRANT_PK_ID", 0);

			String query = customSentRequestsDao.getSelectFromWarrantPkId(warrantPkId);
			query = query + stateFilterQuery;
			
			beansSentRequest = sentRequestDao.getVectorBeans(query, 0);
		
			SentRequestList = new ArrayList<Object>(Arrays.asList(beansSentRequest.toArray()));
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
			
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
		return SentRequestList;
		
	}
	
	/**
	 * Método que se encarga de rechazar una petición e insertar el rechazo en el historico
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void rejectSentRequest(HttpServletRequest req) throws RdhiManagerException{
		
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		HiRejectionsDAO hiRejectDao = new HiRejectionsDAO();
		try{
		
			String requestNumber = Utiles.getParameter(req, "requestNumber");
			String rejectCause = Utiles.getParameter(req, "rejectCause");
			int sentRequestPkId = this.getSentRequestIdPKByRequestNumber(requestNumber);
			sentReqDao.setSENT_REQUEST_PK_ID(sentRequestPkId);
			//Eliminamos los espacios sobrantes y sustituimos los espacios entre palabras por un único espacio.
			rejectCause = rejectCause.trim().replaceAll("\\s+", " ");
			//Recuperamos todos los datos de la petición antes de realizar el update
			sentReqDao.select(null, 0);
			sentReqDao.setREJECTION_CAUSE(rejectCause);
			sentReqDao.setRDHI_STATE(Constants.REJECTED);
			sentReqDao.setEDITING_USER_NAME("");
			sentReqDao.update(null, 0);
			
			//Si no hay problemas al hacer el update, insertamos el comentario en el historico de rechazos.
			hiRejectDao.setCREATION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			hiRejectDao.setHI_REQUEST_ID(sentRequestPkId);
			hiRejectDao.setHI_USER_NAME(UserSessionMgr.getUserName(req));
			hiRejectDao.setREJECTION_CAUSE(rejectCause);
			//Actualmente solo insertamos los rechazos de las peticiones del modulo RDHI
			hiRejectDao.setMODULE_ID(AuditConstants.HIA_MODULE);
			//insertamos el comentario en el historico de rechazos.
			hiRejectDao.insert(null, 0);
			
			new HistoricalFlowStateMgr().updateHistoricalStatusByHiState(sentRequestPkId, Constants.REJECTED, UserSessionMgr.getUserName(req), "", AuditConstants.HIA_MODULE);
			
		}catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que comprueba si ha cambiado la diligencia previa y actualiza el id de la diligencia previa de 
	 * las peticiones correspondientes.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void updateRequestsDiligPrev(int diligPrevId, int warrantId) throws RdhiManagerException{
		
		CustomSentRequestsDAO custDao = new CustomSentRequestsDAO();
		WarrantsDAO warrantDao = new WarrantsDAO();
		String query;
		
		try {
			
			warrantDao.setWARRANT_PK_ID(warrantId);
			warrantDao.select(null, 0);
			
			//Se comprueba si ha cambiado la diligencia previa.
			if(diligPrevId!= warrantDao.getDILIG_PREV_ID()){
				query = custDao.getQueryUpdateRequestsDiligPrev(warrantDao.getDILIG_PREV_ID(), warrantId); 
				
				SentRequestsDAO requ = new SentRequestsDAO();
				//Ejecutamos la query para actualizar todos los registros.
				requ.getBeanObject(query, 0);				
			}
			
			
		}catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que comprueba si ha cambiado la diligencia previa y actualiza el id de la diligencia previa de 
	 * las peticiones correspondientes.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void updateRequestsCodGrupo(String codGrupo, int warrantId, int ADHNodeId) throws RdhiManagerException{
		
		CustomSentRequestsDAO custDao = new CustomSentRequestsDAO();
		WarrantsDAO warrantDao = new WarrantsDAO();
		String query;
		
		try {
			
			warrantDao.setWARRANT_PK_ID(warrantId);
			warrantDao.select(null, 0);
			
			//Se comprueba si ha cambiado la diligencia previa.
			//query = custDao.getQueryUpdateRequestsCodGrupo(codGrupo, warrantId); 
			query = custDao.getQueryUpdateRequestsCodGrupo(codGrupo, warrantId, ADHNodeId);
			
			SentRequestsDAO requ = new SentRequestsDAO();
			//Ejecutamos la query para actualizar todos los registros.
			requ.getBeanObject(query, 0);				
			
			
		}catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que actualizara el estado de las peticiones de un mandamiento que no hayan sido enviadas y esten en estado confirmado.
	 * 
	 * @param warrantId
	 */
	public void updateSendRequestRDHIStatus(String warrantIdXml)  throws RdhiManagerException{
		
		CustomWarrantsBean cwb = new CustomWarrantsBean();
		try 
		{		
			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();			
			String queryRequest = warrantsDAO.getSelectFromIdXml(warrantIdXml);
			//Recuperamos el warrant a partir del idXml para usar su PK_ID al filtrar las peticiones.
			cwb = (CustomWarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
			
			String updateQuery= custSentReqDao.getUpdateRDHIStateSendRequests(cwb.getWARRANT_PK_ID());
			custSentReqDao.getBeanObject(updateQuery, 0);
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de monitorizacion de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Método que actualizara el estado de monitorizacion y de flujo de una peticion además de añadirle la ruta del backup
	 * 
	 * @param warrantId
	 */
	public void updateSendRequestAfterSend(String request_Number,String filePath)  throws RdhiManagerException{
		
		
		try 
		{		
			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
	
			String updateQuery= custSentReqDao.getUpdateAfterSendSendRequests(request_Number,filePath);
			custSentReqDao.getBeanObject(updateQuery, 0);
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Método que actualizara el estado de moniterizacion y de flujo de una peticion además de añadirle la ruta del backup
	 * 
	 * @param warrantId
	 */
	public static void updateSendRequesPathByRequestNumber(String request_Number,String filePath, String fileName)  throws RdhiManagerException{
		
		
		try 
		{		
			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
	
			String updateQuery= custSentReqDao.getUpdatePathByRequestNumber(request_Number,filePath,fileName);
			custSentReqDao.getBeanObject(updateQuery, 0);
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(SentRequestsMgr.class, e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(SentRequestsMgr.class, "Error al actualizar la ruta de la peticion.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(SentRequestsMgr.class, e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Funcion que devolvera el request number de un fichero HIA tipo request message
	 * @param fileName
	 * @return
	 */
	public static String getRequestNumberByFileName(String fileName){
		String[] fnParts = fileName.split("_");
		if(fnParts.length != 7) {
			return "XXXXX_XXX_XXXXX_XXXXXX_XX";
		}
		return fnParts[0] + "_" + /*LEA*/
				fnParts[1] + "_" +/*CSP*/
				fnParts[2] + "_" +/*Peticion*/
				fnParts[3] + "_" +/*Sequencia*/
				fnParts[4];		  /*aNo*/
		
	}
	
//	/**
//	 * Funcion que devolvera todos los nombres de ficheros de las peticiones en estado confirmado asociados a un warrantIdXml
//	 * 
//	 * @param warrantIdXml
//	 * @return
//	 * @throws RdhiManagerException
//	 */
//	public Vector<File> getSentRequestFilesNamesByWarrantIdXml(String warrantIdXml) throws RdhiManagerException{
//		OmvsMgr omvMgr = new OmvsMgr();
//		CustomWarrantsBean cwb = new CustomWarrantsBean();
//		Vector<File> vfRelatedFiles = new Vector<File>();
//		try 
//		{		
//			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
//			SentRequestsDAO sentReqDao = new SentRequestsDAO();
//			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();			
//			String queryRequest = warrantsDAO.getSelectFromIdXml(warrantIdXml);
//			//Recuperamos el warrant a partir del idXml para usar su PK_ID al filtrar las peticiones.
//			cwb = (CustomWarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
//			String stateFilterQuery = " AND SENT_REQUESTS.FLOW_STATE_ID="+ Constants.DRAFT_STATE +" AND SENT_REQUESTS.RDHI_STATE="+ Constants.CONFIRMED;
//			
//			String sQuery= custSentReqDao.getSelectFromWarrantPkId(cwb.getWARRANT_PK_ID());
//			sQuery += stateFilterQuery;
//			Utiles.log.infoLog("getSentRequestFileNamesByWarrantIdXml: "+sQuery);
//			Vector<SentRequestsBean> beansSentRequest = sentReqDao.getVectorBeans(sQuery, 0);
//			for (SentRequestsBean srb : beansSentRequest)
//			{
//				/*Para cada petición del mandamiento comprobamos si es una operadora virtual de FTE y si es de tráfico para en caso
//				 * afirmativo añadir el pdf a la lista de ficheros a procesar.*/
//				if(omvMgr.checkCatalogReqIsTraficoByReqNumber(srb.getREQUEST_NUMBER()) && omvMgr.checkCspIsOmvFTE(srb.getREQUEST_NUMBER())){
//					vfRelatedFiles.add(new File(srb.getFILEPATH().concat(srb.getREQUEST_NUMBER()+OmvConstants.PDF_EXTENSION)));
//				}
//				vfRelatedFiles.add(new File(srb.getFILEPATH().concat(srb.getFILENAME())));
//			}
//			return vfRelatedFiles;
//		} 
//		catch (RdhiDAOException e) {
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		catch(NullPointerException e){
//			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de monitorizacion de las peticiones.", e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//		catch (Exception e) 
//		{
//			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
//			throw new RdhiManagerException(e.getMessage());
//		}
//	}
	//Prueba
	
	public Vector<File> getSentRequestFilesNamesByWarrantIdXml(String warrantIdXml) throws RdhiManagerException{
		OmvsMgr omvMgr = new OmvsMgr();
		CustomWarrantsBean cwb = new CustomWarrantsBean();
		Vector<File> vfRelatedFiles = new Vector<File>();
		try 
		{		
			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			CustomWarrantsDAO warrantsDAO = new CustomWarrantsDAO();			
			String queryRequest = warrantsDAO.getSelectFromIdXml(warrantIdXml);
			//Recuperamos el warrant a partir del idXml para usar su PK_ID al filtrar las peticiones.
			cwb = (CustomWarrantsBean) warrantsDAO.getBeanObject(queryRequest, 0);
			String stateFilterQuery = " AND SENT_REQUESTS.FLOW_STATE_ID="+ Constants.DRAFT_STATE +" AND SENT_REQUESTS.RDHI_STATE="+ Constants.CONFIRMED+ 
									  " AND SENT_REQUESTS.CO001_PROCESS_ID = "+ Constants.CO001_PENDING_SEND;
			
			String sQuery= custSentReqDao.getSelectFromWarrantPkId(cwb.getWARRANT_PK_ID());
			sQuery += stateFilterQuery;
			Utiles.log.infoLog("getSentRequestFileNamesByWarrantIdXml: "+sQuery);
			Vector<SentRequestsBean> beansSentRequest = sentReqDao.getVectorBeans(sQuery, 0);
			for (SentRequestsBean srb : beansSentRequest)
			{
				/*Para cada petición del mandamiento comprobamos si es una operadora virtual de FTE y si es de tráfico para en caso
				 * afirmativo añadir el pdf a la lista de ficheros a procesar.*/
				if(omvMgr.checkCatalogReqIsTraficoByReqNumber(srb.getREQUEST_NUMBER()) && omvMgr.checkCspIsOmvFTE(srb.getREQUEST_NUMBER())){
					vfRelatedFiles.add(new File(srb.getFILEPATH().concat(srb.getREQUEST_NUMBER()+OmvConstants.PDF_EXTENSION)));
				}
				vfRelatedFiles.add(new File(srb.getFILEPATH().concat(srb.getFILENAME())));
			}
			return vfRelatedFiles;
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de monitorizacion de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	//prueba
	
	/**
	 * Funcion que devolvera todos los nombres de ficheros de las peticiones en estado confirmado asociados a un warrantIdXml
	 * 
	 * @param warrantIdXml
	 * @return
	 * @throws RdhiManagerException
	 */
	public File getSentRequestFileNamesByRequestNumber(String requestNumber) throws RdhiManagerException{
		try 
		{		
			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			
			String sQuery= custSentReqDao.getSelectFromRequestNumber(requestNumber);
			Utiles.log.infoLog("getSentRequestFileNamesByWarrantIdXml: "+sQuery);
			SentRequestsBean beansSentRequest = (SentRequestsBean) sentReqDao.getBeanObject(sQuery, 0);
			
			return new File(beansSentRequest.getFILEPATH().concat(beansSentRequest.getFILENAME()));
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Método que comprueba si se han generado todos los ficheros de una petición en caso de que se trate de una petición especial de ORANGE
	 * en caso contrario entendemos que solo se generará un fichero por tanto devolveremos true.
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkAllRequestFilesGenerated(String requestNumber) throws RdhiManagerException{
		
		boolean complete = false;
		try 
		{		
			OmvsMgr omvMgr = new OmvsMgr();
			
			if(omvMgr.useFteOmvConf(requestNumber)){

				CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
				SentRequestsDAO sentReqDao = new SentRequestsDAO();
				
				String sQuery= custSentReqDao.getSelectFromRequestNumber(requestNumber);
				Utiles.log.infoLog("checkRequestFilesGenerated: "+sQuery);
				SentRequestsBean beansSentRequest = (SentRequestsBean) sentReqDao.getBeanObject(sQuery, 0);
				
				if(!beansSentRequest.getFILENAME().equalsIgnoreCase((beansSentRequest.getREQUEST_NUMBER()+OmvConstants.PDF_EXTENSION)) ){
					if(LocalFileUtilities.checkFileExists(beansSentRequest.getFILEPATH(), beansSentRequest.getFILENAME())
							&& LocalFileUtilities.checkFileExists(beansSentRequest.getFILEPATH(), beansSentRequest.getREQUEST_NUMBER()+OmvConstants.PDF_EXTENSION)){
		
					complete = true;
					}	
				}
				
			}else{
				/*La petición no es un caso especial ORANGE por lo que solo se generará un único fichero pdf o xml*/
				complete = true;
			}
			
			
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		}catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return complete;
	}
	
	/**
	 * Método que generará mapeara los datos de los inputs fields y los insertará en BBDD.
	 * 
	 * @return inputFieldId
	 * @throws RdhiManagerException
	 */
	public  int generateInputField (JSONObject rowData, int inputFieldTypeId) throws RdhiManagerException {
		int inputFieldId=0;
		
		InputFieldPaymentInfMgr payMgr = new InputFieldPaymentInfMgr();
		InputFieldPaymentsBean payBean = new InputFieldPaymentsBean();

		InputFieldAddrInfBean inputFieldAddrInfBean = new InputFieldAddrInfBean();
		InputFieldAddrInfMgr inputFieldAddrInfMgr = new InputFieldAddrInfMgr();
		
		InputFieldAuthInfBean infBean = new InputFieldAuthInfBean();
		
		InputFieldNamesBean inputFieldNamesBean = new InputFieldNamesBean();
		InputFieldNamesMgr inputFieldNamesMgr = new InputFieldNamesMgr();
		InputFieldTelephonyMgr inputFieldTelephonyMgr;
		InputFieldPaymentInfMgr inputFieldPaymentMgr = new InputFieldPaymentInfMgr();
		InputFieldAuthInfMgr inputFieldAuthInfMgr = new InputFieldAuthInfMgr();
		InputFieldsMgr inputFieldsMgr = new InputFieldsMgr();
		
		try{
			
			InputFieldTypesDAO inputFieldTypesDAO = new InputFieldTypesDAO();
			inputFieldTypesDAO.setIN_FIELD_TYPE_ID(inputFieldTypeId);
			inputFieldTypesDAO.select(null, 0);
			String inputFieldTypeShow = inputFieldTypesDAO.getIN_FIELD_TYPE_SHOW();
				
			switch(inputFieldTypeId){
			
			/** Los datos que obtenemos del rowData, son aquellos que estan definidos en el store local del grid y en la funcion setModelData() de rdhi.functions.multiRequestWAD.js **/
			/*INPUT TELEPHONY*/
			/*INPUT PHONENUMBER*/
			case 1:		
				inputFieldTelephonyMgr = new InputFieldTelephonyMgr();
				inputFieldId = inputFieldTelephonyMgr.insertInputField(inputFieldTypeId,rowData.getInt("phoneCode"),rowData.getString("phoneNumber"));
				break;
				
			/*INPUT MSISDN*/
			case 2:		
				inputFieldTelephonyMgr = new InputFieldTelephonyMgr();
				
				String inputFieldMsisdn = rowData.getString("MSISDN");
				inputFieldMsisdn = inputFieldMsisdn.replace("+", ""); //Quitamos los "+" si los hubiera
				inputFieldMsisdn = StringUtils.stripStart(inputFieldMsisdn, "0"); //Quitamos los ceros que hubiera al inicio	
				
				inputFieldId = inputFieldTelephonyMgr.insertInputField(inputFieldTypeId,rowData.getInt("phoneCode"),inputFieldMsisdn);
				
				break;
			
			/*INPUTS SIMPLES*/	
			/*INPUT IMSI*/
			case 3:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("IMSI"), inputFieldTypeShow);
				break;
				
			/*INPUT IMEI*/
			case 4:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("IMEI"), inputFieldTypeShow);
				break;
				
			/*INPUT ICC*/
			case 5:	
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("ICC"), inputFieldTypeShow);
				break;
				
			/*INPUT SOPORTE CABINA*/
			case 12:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("cabinSup"), inputFieldTypeShow);
				break;
				
			/*INPUT CELL ID */
			case 14:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("cellId"), inputFieldTypeShow);
				break;
				
			/*INPUT IP*/
			case 17:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("IP"), inputFieldTypeShow);
				break;
				
			/*INPUT MAC*/
			case 19:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("MAC"), inputFieldTypeShow);
				break;
				
			/*INPUT EMAIL*/
			case 20:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, rowData.getString("email"), inputFieldTypeShow);
				break;
				
			case 99:
				inputFieldId = inputFieldsMgr.insertInputField(inputFieldTypeId, !"".equals(rowData.getString("noStructText")) ? rowData.getString("noStructText") : " " , inputFieldTypeShow);
				break;
			
			/*INPUT AUTH*/	
			case 6:
				infBean.setINPUT_FIELD_AUTH_INF_TYPE(rowData.getString("CountryCodeDNI")+InputFieldsConstants.RDHI_TYPEID_DNI);
				infBean.setINPUT_FIELD_AUTH_INF_DOCUMENT(rowData.getString("DNI"));
				
				inputFieldId = inputFieldAuthInfMgr.insertInputFieldAuthInf(infBean);			
				break;
			case 7:
				infBean.setINPUT_FIELD_AUTH_INF_TYPE(rowData.getString("CountryCodeCIF")+InputFieldsConstants.RDHI_TYPEID_CIF);
				infBean.setINPUT_FIELD_AUTH_INF_DOCUMENT(rowData.getString("CIF"));
				
				inputFieldId = inputFieldAuthInfMgr.insertInputFieldAuthInf(infBean);
				break;
			case 8:
				infBean.setINPUT_FIELD_AUTH_INF_TYPE(rowData.getString("CountryCodePassport")+InputFieldsConstants.RDHI_TYPEID_PASSPORT);
				infBean.setINPUT_FIELD_AUTH_INF_DOCUMENT(rowData.getString("Passport"));
				
				inputFieldId = inputFieldAuthInfMgr.insertInputFieldAuthInf(infBean);
				break;
			case 9:
				infBean.setINPUT_FIELD_AUTH_INF_TYPE(rowData.getString("CountryCodeNIE")+InputFieldsConstants.RDHI_TYPEID_NIE);
				infBean.setINPUT_FIELD_AUTH_INF_DOCUMENT(rowData.getString("NIE"));
				
				inputFieldId = inputFieldAuthInfMgr.insertInputFieldAuthInf(infBean);
				break;
			
				/*INPUT FIELD NAMES*/
			case 10:
				inputFieldNamesBean = inputFieldNamesMgr.obtainInputFieldNamesBean(rowData);
				inputFieldId = inputFieldNamesMgr.insertInputFieldNames(inputFieldNamesBean);
						
				break;
				
			/*INPUT FIELD ADDRESS INFO*/
			case 11:			
			case 13:
				inputFieldAddrInfBean = inputFieldAddrInfMgr.obtainInputFieldAddrInfBean(rowData, inputFieldTypeId);
				inputFieldId = inputFieldAddrInfMgr.insertInputFieldAddrInf(inputFieldAddrInfBean);
				break;
			
			/*INPUT FIELD COORDINATES*/
			case 15:
				InputFieldCoordinatesBean inputFieldCoordinatesBean = new InputFieldCoordinatesBean();
				InputFieldCoordinatesMgr inputFieldCoordinatesMgr = new InputFieldCoordinatesMgr();
				
				inputFieldCoordinatesBean = inputFieldCoordinatesMgr.obtainInputFieldCoordinatesBean(rowData);
				inputFieldId = inputFieldCoordinatesMgr.insertInputFieldCoordinates(inputFieldCoordinatesBean);
				break;
			
			/*INPUT FIELD NUM_SERIE*/
			case 16:
				InputFieldNumSerieBean inputFieldNumSerieBean = new InputFieldNumSerieBean();
				InputFieldNumSerieMgr inputFieldNumSerieMgr = new InputFieldNumSerieMgr();
				
				inputFieldNumSerieBean = inputFieldNumSerieMgr.obtainInputFieldNumSerieBean(rowData);
				inputFieldId = inputFieldNumSerieMgr.insertInputFieldNumSerie(inputFieldNumSerieBean);		
				break;
				
			/*INPUT FIELD IP_PORT*/
			case 18:
				
				InputFieldIpPortBean inputFieldIpPortBean = new InputFieldIpPortBean();
				InputFieldIpPortMgr inputFieldIpPortMgr = new InputFieldIpPortMgr();
				
				inputFieldIpPortBean = inputFieldIpPortMgr.obtainInputFieldIpPortBean(rowData);
				inputFieldId =  inputFieldIpPortMgr.insertInputFieldIpPort(inputFieldIpPortBean);		
				break;
				
			/*INPUT FIELD PAYMENTS*/
			case 21:
				payBean = payMgr.obtainInputFieldCardPaymentsBean(rowData);
				payBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
				//Insertamos el inputField en la base de datos.
				inputFieldId = inputFieldPaymentMgr.insertInputFieldPaymentInf(payBean);
				break;
			case 22:
				payBean = payMgr.obtainInputFieldAccountPaymentsBean(rowData);
				payBean.setINPUT_FIELD_TYPE_ID(inputFieldTypeId);
				//Insertamos el input en la base de datos.
				inputFieldId = inputFieldPaymentMgr.insertInputFieldPaymentInf(payBean);	
				break;				
			}
			
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return inputFieldId;
	}
	/**
	 * Metodo que hace rollback de una prealta
	 * ticket : 	0003185: rollback de preAlta no funciona correctamente
	 * @param req
	 * @throws RdhiDAOException
	 */
	public void rollbackFromPrealtaAndWarrantId(HttpServletRequest req) throws RdhiDAOException {
		
		Vector<SentRequestsBean> beans = new Vector<SentRequestsBean>();
		int warrantPkId = 0;
		try {
			int warrantId = Utiles.getParameterInt(req, "warrantId");
			int preAltaId = Utiles.getParameterInt(req, "preAltaId");
			
			SentRequestsDAO sentReqDAO = new SentRequestsDAO();
			CustomSentRequestsDAO customSentReqDAO = new CustomSentRequestsDAO();
			String query = customSentReqDAO.getSelectFromWarrantPkId(warrantId);
			FileUtilities fileUtilities = new FileUtilities();
			
			beans = sentReqDAO.getVectorBeans(query, 0);
			if (beans.size() != 0){
				for (int i=0;i<beans.size();i++){
					InputFieldsMgr inputMgr = new InputFieldsMgr();
					WarrantsDAO warrantsDAO = new WarrantsDAO();

					int sentRequestPkId = beans.get(i).getSENT_REQUEST_PK_ID();
					Utiles.log.debugLog("SENT_REQUEST_PK_ID de la peticion a borrar: " + sentRequestPkId);
					
					CustomSentRequestsDAO customSentRequestDAO = new CustomSentRequestsDAO();
					SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
					sentRequestsDAO.getBean(null, customSentRequestDAO.getSelectFromSentRequestPkId(sentRequestPkId), 0);

					//Borrado de los Input Field Type
					String tipoPeticion = sentRequestsDAO.getREQUEST_NUMBER().split("_")[2].replace("R", "");
					int inputFieldType = Utiles.obtainOutputTypefromCrID(tipoPeticion);
					Utiles.log.infoLog("Borrando inputFieldData");
					inputMgr.deleteInputFieldData(sentRequestPkId+"", inputFieldType);
					
					int additionalAttachmentId = sentRequestsDAO.getADDITIONAL_ATTACHMENT_ID();

					//Borrado del Adjunto adicional
					if(additionalAttachmentId!=0){
						AdditionalAttachmentsDAO additionalAttachmentsDAO = new AdditionalAttachmentsDAO();
						additionalAttachmentsDAO.setADDITIONAL_ATTACHMENT_ID(additionalAttachmentId);
						//TODO Revisar si al crear peticiones se esta generando un adjunto por cada una de ellas.
						additionalAttachmentsDAO.select(null, 0);
						//Borramos los ficheros adjuntos de la ruta
						fileUtilities.deleteLocalFile(additionalAttachmentsDAO.getADDITIONAL_ATTACHMENT_PATH(), additionalAttachmentsDAO.getADDITIONAL_ATTACHMENT_FILENAME());
						additionalAttachmentsDAO.delete(null,0);
						Utiles.log.debugLog("Archivo adjunto adicional eliminado");
					}					
					
					DataHeadersDAO dataHeadersDao = new DataHeadersDAO();
					dataHeadersDao.setDATA_HEADER_ID(sentRequestsDAO.getDATA_HEADER_ID());
					dataHeadersDao.select(null,0);
					warrantPkId = dataHeadersDao.getWARRANT_ID();
					warrantsDAO.setWARRANT_PK_ID(warrantPkId);
					
					Utiles.log.debugLog("Borramos el fichero XML de la peticion generada si existe");
					if((sentRequestsDAO.getFILEPATH()!=null && !sentRequestsDAO.getFILEPATH().isEmpty()) || (sentRequestsDAO.getFILENAME()!=null && !sentRequestsDAO.getFILENAME().isEmpty())){
						LocalFileUtilities.deleteLocalFileByPathAndName(sentRequestsDAO.getFILEPATH(), sentRequestsDAO.getFILENAME());
					}	
					
					sentRequestsDAO.delete(null,0);					
					Utiles.log.debugLog("Sent Request borrado");
					
					//Borrado del Data Header
					dataHeadersDao.delete(null,0);
					Utiles.log.debugLog("Data Header borrado");
				}
			}
			CustomPrealtaRequestDAO preAltaReqDao = new CustomPrealtaRequestDAO();
			String queryRollbackState = preAltaReqDao.getRollbackPrealtaRequestsFromPrealtaId(preAltaId);
			preAltaReqDao.executeParamQuery(0, queryRollbackState);
			Utiles.log.debugLog("Estado de preAlta Requests Restaurado");
			
			CustomHi1RequestsDAO hi1Dao = new CustomHi1RequestsDAO();
			Vector<Hi1RequestsBean> beansHi1 = new Vector<Hi1RequestsBean>();
			String queryHi1 = hi1Dao.getSelectByWarrantPkId(warrantId);
			beansHi1 = hi1Dao.getVectorBeans(queryHi1, 0);
			beans = sentReqDAO.getVectorBeans(query, 0);
			//borramos el mandamiento si no tiene peticiones de hia ni hi1
			if (beans.size() == 0 && beansHi1.size() == 0 ){
				WarrantsDAO warrantDao = new WarrantsDAO();
				warrantDao.setWARRANT_PK_ID(warrantId);
				warrantDao.delete(null, 0);
				Utiles.log.debugLog("warrant borrado");
			}
			
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		
	}
	
	/**
	 * Método para borrar de forma logica un registro. De esta forma los datos permanecen en BBDD pero el usuario no los visualizara.
	 * 0002397: Borrado lógico
	 * @param request_Number
	 * @return
	 */
	public int updateSendRequestAfterDeletion(String request_Number)  throws RdhiManagerException{
		
		try 
		{		
			Utiles.log.debugLog("Borrando de forma logica la petición con request number: " + request_Number);
			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
	
			String updateQuery= custSentReqDao.getUpdateAfterPetitionIsDeleted(request_Number);
			custSentReqDao.getBeanObject(updateQuery, 0);
			return custSentReqDao.getSENT_REQUEST_PK_ID();
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	/**
	 * Metodo que nos indica si una peticion está referenciada como Peticion Anterior Relacionada (BeforeRequestId).
	 * @param request_Number
	 * @return
	 * @throws RdhiManagerException
	 */
	public int numberOfReferencesByOtherSentRequests(String request_Number)  throws RdhiManagerException{
		try 
		{		
			CustomSentRequestsDAO custSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			
			String updateQuery= custSentReqDao.getCountBeforeRequestIdsByRequestNumber(request_Number);
			
			return sentReqDao.getVectorBeans(updateQuery, 0).size();
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Método que actualizará en BBDD el EDITING_USER_NAME las peticiones que haya editado el usuario conectado
	 * para restaurarlas a vacio.
	 * @param userName
	 * @throws RdhiManagerException
	 */
	public void cleanEditingUserData(String userName)throws RdhiManagerException{
		
		try{
			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			String query = customSentReqDao.updateEditUserOnExitQuery(userName);
			customSentReqDao.executeParamQuery(0, query);
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	
	/**
	 * Metodo que devuelve los datos de una peticion a partir de su REQUEST_PK_ID
	 * 
	 * @param requestPkId
	 * @return
	 */
	public SentRequestsBean getRequestDataByPkId(int requestPkId) throws Exception{
		SentRequestsBean requestData = new SentRequestsBean();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		
		try {
			sentReqDao.setSENT_REQUEST_PK_ID(requestPkId);
			sentReqDao.select(null, 0);
			requestData = sentReqDao.toBean();
		}
		catch(Exception e) {
			infoErrorLog("Error al recuperar los datos de la peticion con id: "+requestPkId);
			throw e;
		}
		
		return requestData;
	}
		
	
	/**
	 * Metodo que realizara el rollback de una lista de peticiones
	 * 
	 * @param requestPkIdArray
	 * @throws Exception
	 */
	public void rollbackRequests(ArrayList<String> requestPkIdArray) throws Exception{
		FileUtilities fu = new FileUtilities();
		CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		
		try {
			for(String requestPkId : requestPkIdArray) {
				infoLog("Comienza el proceso de rollback para la peticion con id: "+requestPkId);
				
				//Primero recuperamos el filepath de BBDD y borramos los ficheros generados (si existen)
				SentRequestsBean requestData = getRequestDataByPkId(Integer.parseInt(requestPkId));
				String fileName = requestData.getFILENAME();
				String filePath = requestData.getFILEPATH();
				
				File reqFile = new File(filePath.concat(fileName));
				if(reqFile.exists()) {
					infoLog("Procedemos a borrar el fichero "+filePath.concat(fileName));				
					try {
						fu.deleteLocalFile(filePath, fileName);
						infoLog("Fichero borrado correctamente");	
					}catch(Exception e) {
						infoErrorLog("-- Error al borrar el fichero --");
						throw e;
					}
				}else {
					infoLog("No existe fichero para esta peticion");
				}
				
				//Por ultimo actualizamos la peticion en BBDD. Eliminamos el filepath, cambiamos su estado a "Enviado al Administrador" 
				//y su id de proceso a "ESTADO INCICIAL"
				infoLog("Actualizamos la peticion en BBDD y la devolvemos a su estado incial");
				
				try {
					String update = customSentReqDao.getRollbackRequestFromPkId(Integer.parseInt(requestPkId));
					sentReqDao.getBeanObject(update, 0);
					infoLog("Peticion actualizada en BBDD correctamente");
				}catch(Exception e) {
					infoErrorLog("-- Error al actualizar la peticion --");
					throw e;
				}			
			}
		}
		catch (Exception e) {
			infoErrorLog("Se ha producido un error al realizar el rollback de la lista de peticiones");
			throw e;
		}
	}
}