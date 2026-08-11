package managers;

import javax.servlet.http.HttpServletRequest;

import customBeans.CustomPreAltaRequestDataBean;
import customBeans.CustomRequestDataBean;
import customDaos.CustomRequestDataDAO;
import customDaos.WithControl.CustomPreAltaRequestDataDAO;

import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class RequestDataMgr extends AbstractMgr {
	
	public String loadRequestData(HttpServletRequest req) throws RdhiManagerException {
		
		CustomRequestDataBean bean = new CustomRequestDataBean();
		
		String responseMgr = null;

		try {	
			
			//Recogemos los parametros del grid
			String requestNumber = Utiles.getParameter(req, "requestNumber");
			
			//Obtener las peticiones
			CustomRequestDataDAO requestDataDAO = new CustomRequestDataDAO();		// Creamos objeto customDao de los datos a mostrar			
			
			String queryDataRequest = requestDataDAO.getSelectRequestDataShow(requestNumber);
			infoLog("La query sera la siguiente: " + queryDataRequest);
			
			//Cargar los valores desde la base de datos
			bean = (CustomRequestDataBean) requestDataDAO.getBeanObject(queryDataRequest, 0);
					
			responseMgr = ObjectSerializer.BeanToJSON(bean);
			
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), "Error en ParamRequest --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en RDHIException --> "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en Exception --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
		return responseMgr;
	}
	
	public String loadRequestDataFromPreAlta(HttpServletRequest req) throws RdhiManagerException {
		
		CustomPreAltaRequestDataBean bean = new CustomPreAltaRequestDataBean();
		
		String responseMgr = null;

		try {	
			
			//Recogemos los parametros del grid
			int preAltaReqId = Utiles.getParameterInt(req, "preAltaReqId");
			
			//Obtener las peticiones
			CustomPreAltaRequestDataDAO preAltaRequestDataDAO = new CustomPreAltaRequestDataDAO();		// Creamos objeto customDao de los datos a mostrar			
			
			String queryDataRequest = preAltaRequestDataDAO.getSelectPreAltaRequestData(preAltaReqId);
			infoLog("La query sera la siguiente: " + queryDataRequest);
			
			//Cargar los valores desde la base de datos
			bean = (CustomPreAltaRequestDataBean) preAltaRequestDataDAO.getBeanObject(queryDataRequest, 0);
					
			responseMgr = ObjectSerializer.BeanToJSON(bean);
			
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), "Error en ParamRequest --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en RDHIException --> "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), "Error en Exception --> " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
		return responseMgr;
	}
	

}
