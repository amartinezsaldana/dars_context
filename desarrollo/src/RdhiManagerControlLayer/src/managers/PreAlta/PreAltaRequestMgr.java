package managers.PreAlta;

import hibernateDaos.PrealtaRequestsDAO;

import java.util.ArrayList;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.WithControl.CustomPrealtaRequestDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.CSPS
 *
 */
public class PreAltaRequestMgr extends AbstractMgr {

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar el combo
	 * correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */

	public String loadPreAltaRequest(HttpServletRequest req) throws RdhiManagerException {
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try {
		
			int inicio = Utiles.getParameterInt(req, "start");
			int limit = Utiles.getParameterInt(req, "limit");
			String ordenacion = Utiles.getParameter(req, "sort");
			String tabla = Utiles.getParameter(req, "tabla");
			int prealtaPkId = Utiles.getParameterInt(req, "prealta_pk_id", 0);
			
			if (prealtaPkId != 0){
				//Obtener las propiedades para ordenar
				JSONArray arrayFilters;
				arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
				JSONObject objFilter = arrayFilters.getJSONObject(0); 
				
				//ordenamos por tabla.columna y se pasa todo en el campor sort
				String sort = tabla+"."+String.valueOf(objFilter.get("property"));
				String dir = String.valueOf(objFilter.get("direction"));
				
				CustomPrealtaRequestDAO customPrealtaRequestDAO = new CustomPrealtaRequestDAO();
				
				//Cargar filtros del grid
				Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customPrealtaRequestDAO.getTabla());
				//Obtener query con los filtros, ordenado y para paginar
				String queryPreAltaReqs = customPrealtaRequestDAO.getSelectPreAltaRequestsForGrid(inicio, inicio+limit, sort, dir, filtros, prealtaPkId);
				Utiles.log.infoLog("getSelectPreAltaRequestsForGrid(): "+queryPreAltaReqs);
				//Cargar los valores desde la base de datos
				beans = customPrealtaRequestDAO.getVectorBeans(queryPreAltaReqs, 0);	
				
//				//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
//				customPrealtaRequestDAO.selectAll(inicio, inicio+limit, sort, dir, filtros, prealtaPkId);
//				numReg = customPrealtaRequestDAO.getNumRegistros(0);
			}
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
		} catch (ParamRequestException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}

	public void updatePreAltaRequestState(int preAltaRequestId, int newStateId) throws RdhiManagerException
	{	
		try 
		{	
			PrealtaRequestsDAO prealtaRequestsDAO = new PrealtaRequestsDAO();
			
			prealtaRequestsDAO.setPREALTA_REQUEST_ID(preAltaRequestId);
			//Nos permite rellenar el DAO.
			prealtaRequestsDAO.select(null,0);
			
			prealtaRequestsDAO.setPREALTA_REQUEST_STATE_ID(newStateId);
			prealtaRequestsDAO.update(null,0);
			
			infoLog(" updatePreAltaRequestState(): " +prealtaRequestsDAO.getUpdate());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 *  Método que devuelve un json con los datos de la peticion de preAlta para en caso de 
		producirse algún error, eliminar todas las insertadas en BBDD.
	 * @param prealtaRequestId
	 * @return
	 * @throws RdhiManagerException
	 */
	public JSONObject getJsonPreAltaReqData(int prealtaRequestId) throws RdhiManagerException{
		
		JSONObject json = new JSONObject();
		try{		
		json.put("preAltaRequestId", prealtaRequestId);
		
		PrealtaRequestsDAO preAltaDao = new PrealtaRequestsDAO();
		preAltaDao.setPREALTA_REQUEST_ID(prealtaRequestId);
		preAltaDao.select(null, 0);
		json.put("preAltaInputField", preAltaDao.getINPUT_FIELD_ID());
		json.put("preAltaInputFieldTypeId", preAltaDao.getINPUT_FIELD_TYPE_ID());
		
		}catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return json;		
	}
	
	public void deletePreAltaRequestsFromList(ArrayList<String> listaIds) throws RdhiManagerException{

		try{

			CustomPrealtaRequestDAO customPreAltaReqDao = new CustomPrealtaRequestDAO();
			String query = customPreAltaReqDao.getDeleteQueryFromPreAltaReq(listaIds);
			customPreAltaReqDao.executeParamQuery(0, query);
			
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public void rejectPreAltaRequest(HttpServletRequest req, int preAltaRequestId) throws RdhiManagerException {
		
		try {
			
			PrealtaRequestsDAO prealtaRequestDAO = new PrealtaRequestsDAO();
			prealtaRequestDAO.setPREALTA_REQUEST_ID(preAltaRequestId);
			prealtaRequestDAO.select(null, 0);
			
			prealtaRequestDAO.setPREALTA_REQUEST_STATE_ID(3);
			prealtaRequestDAO.update(null, 0);
			
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
	}

	public void insertAdditionalInfo(int prealtaRequestId, String commentsToCsp, String commentsToAdmin, int additionalAttachmentId) throws RdhiManagerException {
		// TODO Auto-generated method stub
		
		try {
			
			PrealtaRequestsDAO prealtaRequestDAO = new PrealtaRequestsDAO();
			prealtaRequestDAO.setPREALTA_REQUEST_ID(prealtaRequestId);
			prealtaRequestDAO.select(null, 0);
			
			prealtaRequestDAO.setADDITIONAL_ATTACHMENT_ID(additionalAttachmentId);
			prealtaRequestDAO.setCOMMENTS_TO_ADMIN(commentsToAdmin);
			prealtaRequestDAO.setCOMMENTS_TO_CSP(commentsToCsp);
			prealtaRequestDAO.update(null, 0);
			
		} catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}

}