package managers.lock;

import java.util.ArrayList;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomEditingUserControlDAO;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateBeans.WarrantsBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.PrealtasDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;
import managers.PreAlta.PreAltaMgr;
import managers.warrantModule.WarrantsModuleMgr;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.manager.AbstractMgr;

public class LockItemControlMgr extends AbstractMgr {

	/**
	 * Método que en funcion del module_id gestiona el editing user de la tabla correspondiente.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 * @throws Exception
	 */
	public String LockItemEditUser(HttpServletRequest req) throws RdhiManagerException, Exception{

		String editingUserName="";
		try{
			int moduleId = Utiles.getParameterInt(req, "module_id", 0);
			switch(moduleId){
			case AuditConstants.PREALTA_MODULE:
				editingUserName = this.LockPreAltaEditUser(req);
				break;
				
			case AuditConstants.HIA_MODULE:
				editingUserName = this.LockDataRetReqEditUser(req);
				break;
				
			case AuditConstants.HI1_MODULE:
				editingUserName = this.LockDataIntReqEditUser(req);
				break;
				
			case AuditConstants.WARRANT_MODULE:
				editingUserName = this.LockWarrantEditUser(req);
				break;
				
			default:
				throw new RdhiManagerException("El id de modulo recibido no existe o es incorrecto.");
			}
			
		}catch(RdhiManagerException mgrEx){
			errorLog(mgrEx.getMessage(), mgrEx);
			throw new RdhiManagerException(mgrEx.getMessage());
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return editingUserName;
		
	}
	
	/**
	 * Método que en funcion del module_id gestiona el editing user de la tabla correspondiente, poniendolo como null/vacio.
	 * @param req
	 * @throws RdhiManagerException
	 * @throws Exception
	 */
	public void ReleseLockEditUser(HttpServletRequest req) throws RdhiManagerException, Exception{

		try{
			int moduleId = Utiles.getParameterInt(req, "module_id", 0);
			switch(moduleId){
				case AuditConstants.PREALTA_MODULE:
					this.ReleaseLockPreAltaEditUser(req);
					break;
					
				case AuditConstants.HIA_MODULE:
					this.ReleaseLockDataRetReqEditUser(req);
					break;
					
				case AuditConstants.HI1_MODULE:
					this.ReleaseLockDataIntReqEditUser(req);
					break;
					
				case AuditConstants.WARRANT_MODULE:
					this.ReleaseLockWarrantEditUser(req);
					break;
					
				default:
					throw new RdhiManagerException("El id de modulo recibido no existe o es incorrecto.");
			}
		}catch(RdhiManagerException mgrEx){
			Utiles.logError.errorLog(this.getClass(), mgrEx.getMessage(), mgrEx);
			throw new RdhiManagerException(mgrEx.getMessage());
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para gestionar el lock de las preAltas, devolviendo el usuario editando o vacio en caso de que nadie tenga esa petición.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String LockPreAltaEditUser(HttpServletRequest req) throws RdhiManagerException{
		
		String editingUserName="";
		String userCode = "";
		String itemId = "";
		
		try{
			itemId = Utiles.getParameter(req, "pre_alta_id");
			userCode = Utiles.getParameter(req, "connected_user");
			
			CustomEditingUserControlDAO customEditUserDao = new CustomEditingUserControlDAO();
			editingUserName = customEditUserDao.editingUserControl(PrealtasDAO.TABLA, "EDITING_USER_NAME", "PREALTA_ID", itemId, userCode);

		}catch(RdhiDAOException daoEx){
			Utiles.logError.errorLog(this.getClass(), daoEx.getMessage(), daoEx);
			throw new RdhiManagerException();
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException();
		}
		return editingUserName;
		
	}
	
	/**
	 * Metodo para borrar el lock de una preAlta realizado por un usuario.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void ReleaseLockPreAltaEditUser(HttpServletRequest req) throws RdhiManagerException{
				
		String itemIdent = "";
		
		try{
			itemIdent = Utiles.getParameter(req, "pkId");
			String userName = Utiles.getParameter(req, "connected_user", "");
			PreAltaMgr preAltMgr = new PreAltaMgr();
			preAltMgr.releaseEditingUser(itemIdent, userName);
			
		}catch(RdhiManagerException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		}
	}
	
	
	/**
	 * TODO REVISAR TODOS LOS BLOQUES INFERIORES para la gestion de locks de los items
	 * */
	public String LockWarrantEditUser(HttpServletRequest req) throws RdhiManagerException{
		
		String editingUserName="";
		String userCode;
		int itemId = 0;		
		
		try{
			
		//TODO revisar los bloques catch para capturas las excepciones correspontientes
		}catch(Exception e){
			
		}
		return editingUserName;
	}
	
	public void ReleaseLockWarrantEditUser(HttpServletRequest req) throws RdhiManagerException{
				
		String userCode;
		int itemId = 0;
		
		try{
			
		//TODO revisar los bloques catch para capturas las excepciones correspontientes
		}catch(Exception e){
			
		}
	}
	/**
	 * Método para gestionar el lock de una peticion de CD, devolviendo el usuario editando o vacio en caso de que nadie tenga esa petición.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String LockDataRetReqEditUser(HttpServletRequest req) throws RdhiManagerException, Exception{
				
		String editingUserName="";
		String userCode;
		String itemId = "";
		int moduleId;
		try{
			itemId = Utiles.getParameter(req, "sentRequestPkId", "");
			userCode = Utiles.getParameter(req, "connected_user", "");
			moduleId = Utiles.getParameterInt(req, "module_id", 0);
			
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			sentReqDao.setSENT_REQUEST_PK_ID(Integer.parseInt(itemId));
			sentReqDao.select(null, 0);
			int stateId = sentReqDao.getRDHI_STATE();
			
			
			CustomEditingUserControlDAO customEditUserDao = new CustomEditingUserControlDAO();
			editingUserName = customEditUserDao.editingUserControl(SentRequestsDAO.TABLA, "EDITING_USER_NAME", "SENT_REQUEST_PK_ID", itemId, userCode);
			
			if(editingUserName==null || editingUserName.isEmpty()){
				HiStatesBckMgr hiStatesTmpMgr = new HiStatesBckMgr();
				hiStatesTmpMgr.addBckState(Integer.parseInt(itemId), stateId, moduleId);
			}
			
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		}
		return editingUserName;	
	}
	/**
	 * Metodo para borrar el lock de una peticion de CD realizado por un usuario.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void ReleaseLockDataRetReqEditUser(HttpServletRequest req) throws RdhiManagerException{
				
		String userCode;
		int itemId = 0;
		int moduleId = 0;
		
		try{
			itemId = Utiles.getParameterInt(req, "pkId");
			userCode = Utiles.getParameter(req, "connected_user", "");
			moduleId = Utiles.getParameterInt(req, "module_id", 0);
			CustomSentRequestsDAO sentReqDao = new CustomSentRequestsDAO();
			sentReqDao.setSENT_REQUEST_PK_ID(itemId);
			String query = sentReqDao.getUpdateReleaseEditingUserQuery(userCode);
			sentReqDao.executeParamQuery(0, query);
			
			HiStatesBckMgr hiStatesTmpMgr = new HiStatesBckMgr();
			hiStatesTmpMgr.removeBckState(itemId, moduleId);
		//TODO revisar los bloques catch para capturas las excepciones correspontientes
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		}
	}
	/**
	 * Método para gestionar el lock de una peticion de ILC, devolviendo el usuario editando o vacio en caso de que nadie tenga esa petición.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String LockDataIntReqEditUser(HttpServletRequest req) throws RdhiManagerException{
				
		String editingUserName="";
		String userCode = "";
		String itemId = "";
		int moduleId;
		try{
			
		//TODO revisar los bloques catch para capturas las excepciones correspontientes
			
			itemId = Utiles.getParameter(req, "hi1RequestPkId");
			userCode = Utiles.getParameter(req, "connected_user", "");
			moduleId = Utiles.getParameterInt(req, "module_id", 0);
			
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(Integer.parseInt(itemId));
			hi1Dao.select(null, 0);
			int stateId = hi1Dao.getHI_STATE_ID();
			
			
			CustomEditingUserControlDAO customEditUserDao = new CustomEditingUserControlDAO();
			editingUserName = customEditUserDao.editingUserControl(Hi1RequestsDAO.TABLA, "EDITING_USER_NAME", "HI1_REQUEST_PK_ID", itemId, userCode);
			
			if(editingUserName==null || editingUserName.isEmpty()){
				HiStatesBckMgr hiStatesTmpMgr = new HiStatesBckMgr();
				hiStatesTmpMgr.addBckState(Integer.parseInt(itemId), stateId, moduleId);
			}
			
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		}
		return editingUserName;
		
	}
	/**
	 * Metodo para borrar el lock de una peticion de ILC realizado por un usuario.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void ReleaseLockDataIntReqEditUser(HttpServletRequest req) throws RdhiManagerException{
				
		String userCode;
		int itemId = 0;
		int moduleId = 0;
		try{
			itemId = Utiles.getParameterInt(req, "pkId");
			userCode = Utiles.getParameter(req, "connected_user", "");
			moduleId = Utiles.getParameterInt(req, "module_id", 0);
			CustomHi1RequestsDAO hi1Dao = new CustomHi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(itemId);
			String query = hi1Dao.getUpdateReleaseEditingUserQuery(userCode);
			
			hi1Dao.executeParamQuery(0, query);
			HiStatesBckMgr hiStatesTmpMgr = new HiStatesBckMgr();
			hiStatesTmpMgr.removeBckState(itemId, moduleId);
		//TODO revisar los bloques catch para capturas las excepciones correspontientes
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());	
		}
	}
	
	
	/**
	 * Metodo que bloqueara los mandamientos incluidos en la lista pasada como parametro
	 * 
	 * @param warrantPkIdList
	 * @param currentUser
	 * @return
	 * @throws Exception
	 */
	public ArrayList<String> LockWarrants(String warrantPkIdList, String currentUser) throws Exception{
		WarrantsModuleMgr warrantModuleMgr = new WarrantsModuleMgr();
		Vector<WarrantsBean> warrantsData = new Vector<WarrantsBean>();
		ArrayList<String> lockedWarrants = new ArrayList<String>();
		
		try {			
			warrantsData = warrantModuleMgr.getWarrantsData(warrantPkIdList);
						
			for(int i = 0; i < warrantsData.size(); i++) {
				String editingUser = warrantsData.get(i).getEDITING_USER_NAME();
				
				if(editingUser != null) {
					if(!editingUser.isEmpty() && !editingUser.equals(currentUser)) {
						lockedWarrants.add(warrantsData.get(i).getWARRANT_ID_XML());
					}
				}
			}
			
			if(lockedWarrants.isEmpty()) {
				warrantModuleMgr.updateWarrantsEditingUser(warrantPkIdList, currentUser);
			}
		}
		catch(Exception e) {
			infoErrorLog("Error al bloquear los Mandamientos de la lista para el usuario: "+currentUser+". "+e.getMessage());
			throw e;
		}
		
		return lockedWarrants;
	}
	
	
	/**
	 * Metodo que desbloqueara las peticiones del mandamiento que el usuario actual tenga bloqueadas
	 * 
	 * @param warrantPkIdList
	 * @param userName
	 * @throws Exception
	 */
	public void UnlockWarrants(String warrantPkIdList, String userName) throws Exception{
		CustomWarrantsDAO customWarrantsDao = new CustomWarrantsDAO();
		WarrantsDAO warrantDao = new WarrantsDAO();
		
		try {
			String select = customWarrantsDao.getUnlockWarrantsByUser(warrantPkIdList, userName);
			warrantDao.getBeanObject(select, 0);			
		}
		catch(Exception e) {
			infoErrorLog("Error al desbloquear los Mandamientos de la lista para el usuario: "+userName+". "+e.getMessage());
			throw e;
		}
	}
}
