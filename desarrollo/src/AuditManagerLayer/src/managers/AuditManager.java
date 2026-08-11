package managers;

import hibernateDAOs.AuditDrDAO;
import hibernateDAOs.AuditLeDAO;
import hibernateDAOs.AuditLiDAO;
import hibernateDAOs.AuditPrealtaDAO;
import hibernateDAOs.AuditSgiDAO;
import hibernateDAOs.AuditSystemDAO;
import hibernateDAOs.AuditUsersManagementDAO;
import hibernateDAOs.AuditUsersPermissionsDAO;
import hibernateDAOs.AuditWarrantDAO;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import customDAOs.CustomAuditDAO;
import dao.AbstractAuditDAO;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.manager.AbstractMgr;

public class AuditManager extends AbstractMgr {
	
	/**
	 * Método que en función del id del modulo del que vaya a insertarse el registro, mapeara las datos de en un jsonArray pasado 
	 * como parametro de la request.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void insertAuditData(HttpServletRequest req)throws RdhiManagerException{
		
		try{
			JSONArray auxJsonArray = new JSONArray();
			auxJsonArray.add(Utiles.getParameter(req, "audit_data"));
			JSONObject jsonAuditData = auxJsonArray.getJSONObject(0);
			MapAuditDataManager mapDataMgr = new MapAuditDataManager();
			int moduleId = jsonAuditData.getInt("module_id");
			
			switch(moduleId)
			{
			case AuditConstants.SYSTEM_MODULE:
				AuditSystemDAO auditSysDao = new AuditSystemDAO();
				auditSysDao = mapDataMgr.mapAuditSystemParams(jsonAuditData);
				insertSystemAudit(auditSysDao);
				break;		

			case AuditConstants.PREALTA_MODULE:
				AuditPrealtaDAO auditPreAltaDao = new AuditPrealtaDAO();
				auditPreAltaDao = mapDataMgr.mapAuditPreAltaParams(jsonAuditData);
				insertSystemAudit(auditPreAltaDao);
				break;

			case AuditConstants.HIA_MODULE:
				AuditDrDAO auditDrDao = new AuditDrDAO();
				auditDrDao = mapDataMgr.mapAuditDataRetParams(jsonAuditData);
				insertSystemAudit(auditDrDao);
				break;

			case AuditConstants.HI1_MODULE:
				AuditLiDAO auditLiDao = new AuditLiDAO();
				auditLiDao = mapDataMgr.mapAuditLIntervParams(jsonAuditData);
				insertSystemAudit(auditLiDao);
				break;

			case AuditConstants.WARRANT_MODULE:
				AuditWarrantDAO auditWarrantDao = new AuditWarrantDAO();
				auditWarrantDao = mapDataMgr.mapAuditWarrantsParams(jsonAuditData);
				insertSystemAudit(auditWarrantDao);
				break;

			case AuditConstants.LE_MODULE:
				AuditLeDAO auditLEDao = new AuditLeDAO();
				auditLEDao = mapDataMgr.mapAuditLegalEvidenceParams(jsonAuditData);
				insertSystemAudit(auditLEDao);
				break;

			case AuditConstants.USERS_PERM_MODULE:
				AuditUsersPermissionsDAO auditUserPermissionDao = new AuditUsersPermissionsDAO();
				auditUserPermissionDao = mapDataMgr.mapAuditUserPermissionParams(jsonAuditData);
				insertSystemAudit(auditUserPermissionDao);
				break;

			case AuditConstants.TICKET_SYSTEM:
				AuditSgiDAO auditSGIDao = new AuditSgiDAO();
				auditSGIDao = mapDataMgr.mapAuditSGIParams(jsonAuditData);
				insertSystemAudit(auditSGIDao);
				break;
				
			case AuditConstants.USERS_MGMT_MODULE:
				AuditUsersManagementDAO auditUsersMgmtDAO = new AuditUsersManagementDAO();
				auditUsersMgmtDAO = mapDataMgr.mapAuditUserManagementParams(jsonAuditData);
				insertSystemAudit(auditUsersMgmtDAO);
				break;	

			default:
				throw new RdhiManagerException("El id de modulo recibido no existe o es incorrecto.");		
			}
			
		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}	
	
	
	/**
	 * Metodo que insertara un nuevo registro en la tabla de auditoria a partir de un objeto Json
	 * 
	 * @param jsonAuditData
	 * @throws RdhiManagerException
	 */
	public void insertAuditData(JSONObject jsonAuditData)throws RdhiManagerException{

		try{
			MapAuditDataManager mapDataMgr = new MapAuditDataManager();
			AuditManager auditMgr = new AuditManager();
			int moduleId = jsonAuditData.getInt("module_id");

			switch(moduleId)
			{
			case AuditConstants.SYSTEM_MODULE:
				AuditSystemDAO auditSysDao = new AuditSystemDAO();
				auditSysDao = mapDataMgr.mapAuditSystemParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditSysDao);
				break;		

			case AuditConstants.PREALTA_MODULE:
				AuditPrealtaDAO auditPreAltaDao = new AuditPrealtaDAO();
				auditPreAltaDao = mapDataMgr.mapAuditPreAltaParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditPreAltaDao);
				break;

			case AuditConstants.HIA_MODULE:
				AuditDrDAO auditDrDao = new AuditDrDAO();
				auditDrDao = mapDataMgr.mapAuditDataRetParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditDrDao);
				break;

			case AuditConstants.HI1_MODULE:
				AuditLiDAO auditLiDao = new AuditLiDAO();
				auditLiDao = mapDataMgr.mapAuditLIntervParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditLiDao);
				break;

			case AuditConstants.WARRANT_MODULE:
				AuditWarrantDAO auditWarrantDao = new AuditWarrantDAO();
				auditWarrantDao = mapDataMgr.mapAuditWarrantsParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditWarrantDao);
				break;

			case AuditConstants.LE_MODULE:
				AuditLeDAO auditLEDao = new AuditLeDAO();
				auditLEDao = mapDataMgr.mapAuditLegalEvidenceParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditLEDao);
				break;

			case AuditConstants.USERS_PERM_MODULE:
				AuditUsersPermissionsDAO auditUserPermissionDao = new AuditUsersPermissionsDAO();
				auditUserPermissionDao = mapDataMgr.mapAuditUserPermissionParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditUserPermissionDao);
				break;

			case AuditConstants.TICKET_SYSTEM:
				AuditSgiDAO auditSGIDao = new AuditSgiDAO();
				auditSGIDao = mapDataMgr.mapAuditSGIParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditSGIDao);
				break;

			case AuditConstants.USERS_MGMT_MODULE:
				AuditUsersManagementDAO auditUsersMgmtDAO = new AuditUsersManagementDAO();
				auditUsersMgmtDAO = mapDataMgr.mapAuditUserManagementParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditUsersMgmtDAO);
				break;	

			default:
				throw new RdhiManagerException("El id de modulo recibido no existe o es incorrecto.");		
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}	
	
	/**
	 * Método para insertar en la BBDD el registro de auditoria en la tabla que corresponda según el DAO pasado
	 * como parámetro.
	 * @param auditDAO
	 * @throws RdhiManagerException
	 */
	public void insertSystemAudit(AbstractAuditDAO auditDAO)throws RdhiManagerException{
		
		try{
			infoLog("Procedemos a realizar el insert de la auditoria en la tabla "+ auditDAO.getTabla());
			String insertQuery = auditDAO.getInsert();
			auditDAO.executeParamQuery(0, insertQuery);
			
		}catch(RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	
	
	/**
	 * Método para eliminar los datos de un registro insertado en la tabla correspondiente al módulo recibido como parámetro.
	 * Esta funcionalidad será usada principalmente en aquellos casos en los que haya que realizar un rollback de una acción.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deleteAuditData(HttpServletRequest req)throws RdhiManagerException{
		
		try{
			CustomAuditDAO customAuDao = new CustomAuditDAO();
			int moduleId = Utiles.getParameterInt(req, "module_id",0);
			int auditAction = Utiles.getParameterInt(req, "action_id", 0);
			String deleteQuery = "";
			
			switch(moduleId)
			{
			case AuditConstants.SYSTEM_MODULE:
				//AuditSystemDAO auditSysDao = new AuditSystemDAO();
				//TODO Añadir la eliminacion de los registros de auditoria para llamar a estas funciones en caso de rollback
				//deleteSystemAudit(auditSysDao, deleteQuery);
				break;		

			case AuditConstants.PREALTA_MODULE:
				//AuditPrealtaDAO auditPreAltaDao = new AuditPrealtaDAO();
				//TODO Añadir la eliminacion de los registros de auditoria para llamar a estas funciones en caso de rollback
				//deleteSystemAudit(auditPreAltaDao, deleteQuery);
				break;

			case AuditConstants.HIA_MODULE:
				AuditDrDAO auditDrDao = new AuditDrDAO();
				String[] lista = Utiles.getParameterValues(req, "data_audit");
				String requestList = StringUtils.join(lista, "','");
				deleteQuery = customAuDao.getAuditDeleteListQuery(auditDrDao.getTabla(), "DR_REQUEST_ID", requestList, auditAction);
				deleteSystemAudit(auditDrDao, deleteQuery);
				break;

			case AuditConstants.HI1_MODULE:
				AuditLiDAO auditLiDao = new AuditLiDAO();
				String[] listaHi1 = Utiles.getParameterValues(req, "data_audit");
				String hi1RequestList = StringUtils.join(listaHi1, "','");
				deleteQuery = customAuDao.getAuditDeleteListQuery(auditLiDao.getTabla(), "LI_REQUEST_ID", hi1RequestList, auditAction);
				deleteSystemAudit(auditLiDao, deleteQuery);
				break;

			case AuditConstants.WARRANT_MODULE:
				AuditWarrantDAO auditWarrantDao = new AuditWarrantDAO();
				String warrantIdXml = Utiles.getParameter(req, "data_audit");
				deleteQuery = customAuDao.getAuditDeleteQuery(auditWarrantDao.getTabla(), "WARRANT_ID_XML", warrantIdXml, auditAction);
				deleteSystemAudit(auditWarrantDao, deleteQuery);
				break;

			case AuditConstants.LE_MODULE:
				//AuditLeDAO auditLEDao = new AuditLeDAO();
				//TODO Añadir la eliminacion de los registros de auditoria para llamar a estas funciones en caso de rollback
				//deleteSystemAudit(auditLEDao, deleteQuery);
				break;

			case AuditConstants.USERS_PERM_MODULE:
				//AuditUsersPermissionsDAO auditUserPermissionDao = new AuditUsersPermissionsDAO();
				//TODO Añadir la eliminacion de los registros de auditoria para llamar a estas funciones en caso de rollback
				//deleteSystemAudit(auditUserPermissionDao, deleteQuery);
				break;

			case AuditConstants.TICKET_SYSTEM:
				//AuditSgiDAO auditSGIDao = new AuditSgiDAO();
				//TODO Añadir la eliminacion de los registros de auditoria para llamar a estas funciones en caso de rollback
				//deleteSystemAudit(auditSGIDao, deleteQuery);
				break;

			default:
				throw new RdhiManagerException("El id de modulo recibido no existe o es incorrecto.");		
			}
			
		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Método para eliminar de BBDD el registro de auditoria en la tabla que corresponda según el DAO pasado
	 * como parámetro.
	 * @param auditDAO
	 * @throws RdhiManagerException
	 */
	public void deleteSystemAudit(AbstractAuditDAO auditDAO, String deleteQuery)throws RdhiManagerException{
		
		try{
			infoLog("Procedemos a realizar el borrado de los registros de la tabla "+ auditDAO.getTabla());
			auditDAO.executeParamQuery(0, deleteQuery);
			
		}catch(RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
}
