package servlets.delete;

import hibernateDaos.AdditionalAttachmentsDAO;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.InputFieldsMgr;
import net.sf.json.JSONObject;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import customDaos.CustomSentRequestsDAO;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.local.LocalFileUtilities;

/**
 * Servlet implementation class DeleteSentRequestsFromRollbackServlet
 * Este Servlet es llamado cuando falla la generacion de las Peticiones de Conservacion de Datos. 
 * Se debe de borrar inputfields, diligencias previas, peticiones, mandamientos , ficheros de mandamiento, ficheros adjuntos.
 */
public class DeleteSentRequestsFromRollbackServlet  extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		JSONObject json = new JSONObject();
		//int numRequest = 0;
		
		try
		{					
			Utiles.log.infoLog("Borrando peticiones que se han generado de forma erronea");
			
			String[] source = Utiles.getParameterValues(req, "jsonArray");
			int warrantPkId = Utiles.getParameterInt(req, "warrant_Id",0);
			int numTotalRequest = Utiles.getParameterInt(req, "num_total_req",0);
			
			FileUtilities fileUtilities = new FileUtilities();
			if(null != source && source.length > 0){
				
				InputFieldsMgr inputMgr = new InputFieldsMgr();
				WarrantsDAO warrantsDAO = new WarrantsDAO();
				
				//Json para almacenar los datos de los elementos eliminados para deshacer la auditoria de los mismos.
				ArrayList<String> requestNumberList = new ArrayList<String>();
				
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
						additionalAttachmentsDAO.select(null, 0);
						//Borramos los ficheros adjuntos de la ruta
						fileUtilities.deleteLocalFile(additionalAttachmentsDAO.getADDITIONAL_ATTACHMENT_PATH(), additionalAttachmentsDAO.getADDITIONAL_ATTACHMENT_FILENAME());
						additionalAttachmentsDAO.delete(null,0);
						Utiles.log.debugLog("Archivo adjunto adicional eliminado");
					}					
					
					DataHeadersDAO dataHeadersDao = new DataHeadersDAO();
					dataHeadersDao.setDATA_HEADER_ID(sentRequestsDAO.getDATA_HEADER_ID());
					dataHeadersDao.select(null,0);
					warrantsDAO.setWARRANT_PK_ID(dataHeadersDao.getWARRANT_ID());
					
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
				
				Utiles.log.infoLog("Borrado finalizado");

			}
			
			/*Una vez hemos borrado todas las peticiones, borramos el mandamiento insertado en BBDD*/
			Utiles.log.debugLog("Procedemos a borrar el mandamiento sin peticiones en el rollbackCD");
			if(warrantPkId != 0){
				WarrantsDAO warrantsDao = new WarrantsDAO();
				//Recuperamos los datos del mandamiento
				warrantsDao.setWARRANT_PK_ID(warrantPkId);
				warrantsDao.select(null,0);
				
				int totalWarrantReq = warrantsDao.getNUM_CONTAINED_REQUESTS() - numTotalRequest;
				//Si el mandamiento creado no tiene peticiones lo borraremos. (pasamos como parametro el warrantIdXml)
				if(totalWarrantReq == 0){
					warrantsDao.delete(null,0);
					Utiles.log.infoLog("Mandamiento "+warrantsDao.getWARRANT_ID_XML()+" borrado");
					/*Añadimos el warrant_id_xml del mandamiento borrado*/
					json.put("warrant_id_xml", warrantsDao.getWARRANT_ID_XML());
				}
			}
			//Devolvemos la lista de elementos a borrar de la auditoria.
			ret.setSuccess(true);
			Parametro param = new Parametro("jsonData", json.toString());
			ret.addParametro(param);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas -- "+ e.getMessage(),e);
		}
		catch(Exception e) {
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al realizar el rollback de las peticiones creadas -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}	
}