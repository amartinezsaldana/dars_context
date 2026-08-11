package managers.Reception;

import hibernateBeans.LeasBean;
import hibernateRspWithControlDaos.ResponsesApiDAO;

import java.util.Date;
import java.util.Vector;

import managers.HistoricalFlowStateApiMgr;

import org.apache.commons.io.FilenameUtils;

import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.Utiles;
import utilities.constants.ResponseProcessStateConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomLeasDAO;
import customDaos.WithControl.CustomResponsesApiDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class ResponsesApiMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	
	/**
	 * Este metodo se llamara para insertar los ficheros en la tabla y evitar ficheros duplicados.
	 * @param fileName
	 * @throws Exception 
	 */
	public void insertResponseBeforeUnmarshall(String fileName, int requestPkId, String filePath, int moduleId) throws Exception{
		log.infoLog("Insertamos en la tabla RESPONSES_API el fichero recibido");
		
		try {
			ResponsesApiDAO responsesDAO = new ResponsesApiDAO();
			responsesDAO.setRESPONSE_RECEPTION_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			//Estado XML recibido.
			responsesDAO.setPROCESS_STATE_ID(ResponseProcessStateConstants.XML_API_RECIBIDO);
			
			//Obtenemos el SentRequestPkId, si es 0 es que no existe ese registro.
			responsesDAO.setHI_REQUEST_PK_ID(requestPkId);
			responsesDAO.setRESPONSE_FILENAME(fileName);
			responsesDAO.setFILEPATH(filePath);
			
			responsesDAO.setMODULE_ID(moduleId);

			responsesDAO.insert(null,0);
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
	}
	
	/**
	 * Metodo que cambia de estado una respuesta-
	 * @param fileName Registro de respuesta.
	 * @param State Estado al que le vamos a pasar.
	 * @throws Exception 
	 */
	public void updateResponseProcessState(String fileName, int State) throws Exception {
		
		try {
			
			Utiles.log.infoLog("Se va a actualizar el estado de la respuesta "+fileName);
			ResponsesApiDAO res = new CustomResponsesApiDAO().getElementByFilename(fileName);
			
			if(res.getRESPONSES_API_ID() == 0 ){
				//Si recibimos un objeto con id 0, es que no existe en BBDD. Lo indicamos en el log
				//UtilitiesMgr.generateRdhiXmlTechnicalErrorException(ResponsesWithControlMgr.class, new RetainedDataHeader(), ErrorMessageConstants.RDHI_ERROR_CODE_07, "No se pudo acceder a Base de Datos",fileName);
				Utiles.log.infoErrorLog("Se ha producido un error actualizando el estado de la respuesta "+fileName+ " al estado "+State);
				throw new RdhiManagerException("Error al recuperar el objeto de Base de Datos");
			}
			else
			{
				res.setPROCESS_STATE_ID(State);
				res.update(null,0);
				Utiles.log.infoLog("Estado actualizado correctamente");
			}
			
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
	}
	
	/**
	 * Metodo que rellena el REQUEST_ID y HI_REQUEST_PK_ID
	 * @throws Exception 
	 */
	public void updateResponseApiIds(String fileName, int hiRequestPkId, String requestId, String leaAlias, int msgSource, int moduleId) throws Exception {
		try {
			Utiles.log.infoLog("Se va a actualizar los datos de la respuesta "+fileName);
			
			ResponsesApiDAO res = new CustomResponsesApiDAO().getElementByFilename(fileName);
				
			if(res.getRESPONSES_API_ID() == 0 ){
				//Si recibimos un objeto con id 0, es que no existe en BBDD. Lo indicamos en el log
				//UtilitiesMgr.generateRdhiXmlTechnicalErrorException(ResponsesWithControlMgr.class, new RetainedDataHeader(), ErrorMessageConstants.RDHI_ERROR_CODE_07, "No se pudo acceder a Base de Datos",fileName);
				Utiles.log.infoErrorLog("Se ha producido un error actualizando los datos de la respuesta "+fileName+" para el API");
				throw new RdhiManagerException("Error al recuperar el objeto de Base de Datos");
			}
			else
			{
				res.setHI_REQUEST_PK_ID(hiRequestPkId);
				res.setREQUEST_ID(requestId);
				//Obtener leaId a partir del leaAlias
				CustomLeasDAO customLeasDao = new CustomLeasDAO(); 
				String query = customLeasDao.getSelectByLeaAlias(leaAlias);
				LeasBean leaBean = (LeasBean) customLeasDao.getBeanObject(query, 0);
				res.setLEA_ID(leaBean.getLEA_ID());
				res.setSOURCE_SYSTEM_ID(msgSource);
				res.update(null,0);
				
				//Actualizamos el historico
				new HistoricalFlowStateApiMgr().updateHistoricalStatusForApi(res.getHI_REQUEST_PK_ID(), ResponseProcessStateConstants.XML_API_RECIBIDO,"",fileName,res.getMODULE_ID());
				Utiles.log.infoLog("Respuesta actualizada correctamente");
			}
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
	}
	
	/**
	 * Metodo que actualiza la columna de la respuesta que almacenan el path.
	 * @throws RdhiManagerException 
	 */
	public void updateFilePath(String srcPath, String filePath) throws RdhiManagerException {
		try {
			//Tomamos el nombre de fichero
			String fileName = FilenameUtils.getName(srcPath);

			//Obtenemos el ResponseDAO
			CustomResponsesApiDAO resApiDAO = new CustomResponsesApiDAO();
			ResponsesApiDAO responsesDAO = resApiDAO.getElementByFilename(fileName);
			
			responsesDAO.setFILEPATH(filePath);
			
			responsesDAO.update(null,0);
			
		}catch(RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Metodo que busca el nombre de un fichero en la tabla RESPONSES.
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int responseExists(String fileName) throws RdhiManagerException {
		
		log.infoLog("Buscamos en la tabla RESPONSES_API el nombre del fichero.");
		int count = 0;
		try 
		{
			ResponsesApiDAO responsesApiDAO = new ResponsesApiDAO();
			FiltroRDHI filtroFileName = new FiltroRDHI("RESPONSE_FILENAME", fileName, FiltroRDHI.STRING, FiltroRDHI.IGUAL);
			Vector<FiltroRDHI> vectorFiltros = new Vector<FiltroRDHI>();
			vectorFiltros.add(filtroFileName);
			count = responsesApiDAO.getNumRegistros(0, vectorFiltros);
		} 
		catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return count;
	}
	
	/**
	 * Metodo que borra de la tabla RESPONSES_TEMP el fichero que no ha sido procesado correctamente.
	 * @param fileName
	 * @throws RdhiManagerException
	 */
	public void deleteFile(String fileName) throws RdhiManagerException{
		try 
		{
			if(responseExists(fileName) > 0){
				log.infoLog("Borramos de la tabla RESPONSES_API el fichero "+fileName+" ya que no ha sido procesado correctamente.");
				ResponsesApiDAO responsesApiDAO = new ResponsesApiDAO();
				responsesApiDAO.setRESPONSE_FILENAME(fileName);
				responsesApiDAO.delete(null, 0);
				log.infoLog("Eliminado de la tabla RESPONSES el fichero "+fileName+" correctamente.");
			}
		} 
		catch (Exception e) 
		{			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
