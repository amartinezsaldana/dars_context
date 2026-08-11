package managers;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import exceptions.RdhiBeanException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateBeans.AuditActionsBean;
import hibernateBeans.AuditRegisterBean;
import hibernateDaos.AuditActionsDAO;
import hibernateDaos.AuditRegisterDAO;
import utilities.CustomUsersBean;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

/**
 * 
 * Manager encargado de operaciones sobre las tablas AUDIT_*
 *
 */
public class AuditMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encarga de insertar un nuevo registro de auditoria en la tabla AUDIT_REGISTER
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public int insertAuditRegister(HttpServletRequest req) throws RdhiManagerException {
		
		int auditRegisterId = 0;
		String userName = "rdhi_admin";
		int silcUserId = 0;
	
		try 
		{
		    CustomUsersBean connectedUser = Utiles.getUsuarioConectado(req);
		    
		    if(connectedUser != null && connectedUser.getUSER_ID() != 0) //Esto implica que ha habido conexion desde SILC
		    {
		    	silcUserId = connectedUser.getUSER_ID();
		    	userName = connectedUser.getUSER_NAME();
		    }
		    	
			AuditRegisterBean auditRegisterBean = new AuditRegisterBean();
			auditRegisterBean.cargarParametros(req, null);
			auditRegisterBean.setAUDIT_DATE_TIME(new Date());
		
			//Insertamos el Audit Register en BD
			AuditRegisterDAO auditRegisterDAO = new AuditRegisterDAO();
			auditRegisterDAO.beanToODB(auditRegisterBean);
			auditRegisterDAO.setAUDIT_ID(0);
			auditRegisterDAO.setSILC_USER_ID(silcUserId);
			
			if(auditRegisterDAO.getSENT_REQUEST_ID() != 0)
				auditRegisterDAO.setAUDIT_DESC("El usuario "+userName+" ha llevado a cabo la acción "+obtainAuditActionName(auditRegisterDAO.getACTION_ID())+" relativa a la petición con ID: "+auditRegisterDAO.getSENT_REQUEST_ID());
			else if(auditRegisterDAO.getCANCEL_REQUEST_ID() != 0)
				auditRegisterDAO.setAUDIT_DESC("El usuario "+userName+" ha llevado a cabo la acción "+obtainAuditActionName(auditRegisterDAO.getACTION_ID())+" relativa a la petición de cancelación con ID: "+auditRegisterDAO.getCANCEL_REQUEST_ID());
			else if(auditRegisterDAO.getGET_STATUS_REQUEST_ID() != 0)
				auditRegisterDAO.setAUDIT_DESC("El usuario "+userName+" ha llevado a cabo la acción "+obtainAuditActionName(auditRegisterDAO.getACTION_ID())+" relativa a la petición de solicitud de estado con ID: "+auditRegisterDAO.getGET_STATUS_REQUEST_ID());
			else if(!auditRegisterDAO.getWARRANT_PROCEDURE_NUMBER().isEmpty())
				auditRegisterDAO.setAUDIT_DESC("El usuario "+userName+" ha llevado a cabo la acción "+obtainAuditActionName(auditRegisterDAO.getACTION_ID())+" relativa al mandamiento con nº de procedimiento: "+auditRegisterDAO.getWARRANT_PROCEDURE_NUMBER());
			else
				auditRegisterDAO.setAUDIT_DESC("El usuario "+userName+" ha llevado a cabo la acción "+obtainAuditActionName(auditRegisterDAO.getACTION_ID()));

			auditInfoLog(auditRegisterDAO.getInsert());
			
			auditRegisterId = auditRegisterDAO.insert(null, 0);
						
		} 
		catch (RdhiDAOException e) 
		{
			auditErrorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}
		catch (RdhiBeanException e) 
		{
			auditErrorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			auditErrorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}
		
		return auditRegisterId;
	}
	
	/**
	 * Método que obtiene el nombre de una accion dado su Id
	 * 
	 * @param actionId
	 * @return actionShow
	 */
	public static String obtainAuditActionName(int actionId) throws RdhiManagerException
	{
		AuditActionsBean auditActionsBean = new AuditActionsBean();
		AuditActionsDAO auditActionsDAO = new AuditActionsDAO();
		
		auditActionsDAO.setACTION_ID(actionId);
		String queryActionId = auditActionsDAO.getSelect();
		
		try {
			auditActionsBean = (AuditActionsBean) auditActionsDAO.getBeanObject(queryActionId, 0);
		} catch (RdhiDAOException e) {
			throw new RdhiManagerException(e.getMessage());
		}
		
		return auditActionsBean.getACTION_SHOW();
	}
	

}
