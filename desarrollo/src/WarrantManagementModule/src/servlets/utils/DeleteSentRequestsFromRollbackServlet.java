package servlets.utils;

import java.util.ArrayList;

import hibernateDaos.AdditionalAttachmentsDAO;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONObject;

import managers.InputFieldsMgr;
import customDaos.CustomSentRequestsDAO;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.local.LocalFileUtilities;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DeleteSentRequestsFromRollbackServlet
 */
public class DeleteSentRequestsFromRollbackServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		int warrantPkId = 0;
		try
		{					
			Utiles.log.infoLog("Borrando peticiones que se han generado de forma erronea");
			
			String[] source = Utiles.getParameterValues(req, "jsonArray");
			int numTotalRequest = Utiles.getParameterInt(req, "num_total_req",0);
			FileUtilities fileUtilities = new FileUtilities();
			
			//Json para almacenar los datos de los elementos eliminados para deshacer la auditoria de los mismos.
			JSONObject json = new JSONObject();
			ArrayList<String> requestNumberList = new ArrayList<String>();
			
			if(null != source && source.length > 0){
				
				InputFieldsMgr inputMgr = new InputFieldsMgr();
				WarrantsDAO warrantsDAO = new WarrantsDAO();
				
				for(String sentRequestPkId : source) {
					
					Utiles.log.debugLog("SENT_REQUEST_PK_ID de la peticion a borrar: " + sentRequestPkId);
					
					CustomSentRequestsDAO customSentRequestDAO = new CustomSentRequestsDAO();
					SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
					sentRequestsDAO.getBean(null, customSentRequestDAO.getSelectFromSentRequestPkId(Integer.parseInt(sentRequestPkId)), 0);

					//Borrado de los Input Field Type
					String tipoPeticion = sentRequestsDAO.getREQUEST_NUMBER().split("_")[2].replace("R", "");
					int inputFieldType = Utiles.obtainOutputTypefromCrID(tipoPeticion);
					Utiles.log.infoLog("Borrando inputFieldData");
					inputMgr.deleteInputFieldData(sentRequestPkId, inputFieldType);
					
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
					if((sentRequestsDAO.getFILEPATH()!=null || !sentRequestsDAO.getFILEPATH().isEmpty())  && (sentRequestsDAO.getFILENAME()!=null || !sentRequestsDAO.getFILENAME().isEmpty())){
						LocalFileUtilities.deleteLocalFileByPathAndName(sentRequestsDAO.getFILEPATH(), sentRequestsDAO.getFILENAME());
					}	
					
					sentRequestsDAO.delete(null,0);					
					Utiles.log.debugLog("Sent Request borrado");
					
					//Borrado del Data Header
					dataHeadersDao.delete(null,0);				
					Utiles.log.debugLog("Data Header borrado");	
					
					/*Añadimos la petición de la que hemos realizado el borrado a la lista 
					para utilizarla luego a la hora de hacer el rollback de la accion auditrada*/
					requestNumberList.add(sentRequestsDAO.getREQUEST_NUMBER());
				}				
				//Lista de requestnumber a registrar que se han eliminado en la auditoria
				json.put("request_number_list", requestNumberList);

				
				/****************************************************/
				WarrantsDAO warrantsDao = new WarrantsDAO();
				//Recuperamos los datos del mandamiento
				warrantsDao.setWARRANT_PK_ID(warrantPkId);
				warrantsDao.select(null,0);
				
				//Tras borrar las peticiones actualizamos el numcontainedRequest del mandamiento en BBDD:
				Utiles.log.infoLog("Restauramos el numero de peticiones del mandamiento al realizar rollback desde la creacion de peticiones HIA del modulo de mandamientos");
				int  newContainedReq = warrantsDao.getNUM_CONTAINED_REQUESTS() - numTotalRequest;
				warrantsDao.setNUM_CONTAINED_REQUESTS(newContainedReq);
				warrantsDao.update(null,0);

				//Devolvemos la lista de elementos a borrar de la auditoria.
				ret.setSuccess(true);
				Parametro param = new Parametro("jsonData", json.toString());
				ret.addParametro(param);
			}
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas desde el modulo de mandamientos-- "+ e.getMessage(),e);
		}
		catch(Exception e) {
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas desde el modulo de mandamientos-- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
		
	}

   

}
