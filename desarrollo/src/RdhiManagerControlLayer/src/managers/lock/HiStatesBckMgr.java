package managers.lock;

import hibernateBeans.HiStatesBckBean;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomHiStatesBckDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class HiStatesBckMgr extends AbstractMgr {
	
	/**
	 * Metodo para añadir un registro a la tabla de HI_STATES_BCK.
	 * @param pkId
	 * @param stateId
	 * @param moduleId
	 * @throws RdhiManagerException
	 */
	public void addBckState(int pkId, int stateId, int moduleId) throws RdhiManagerException{
		Utiles.log.debugLog("HiStatesTmpMgr, addBckState: Inicio");
		try{
			CustomHiStatesBckDAO customHiStateDao = new CustomHiStatesBckDAO();
			
			String filtroCount = customHiStateDao.filterCountHIStatesBckFromPkIdModuleId(pkId, moduleId);
			int numReg = customHiStateDao.getNumRegistrosFiltroQuery(filtroCount, 0);
			
			if(numReg == 0){
				customHiStateDao.setHI_STATES_BCK_TMP_ID(0);
				customHiStateDao.setHI_STATE_ID(stateId);
				customHiStateDao.setPK_ID(pkId);
				customHiStateDao.setMODULE_ID(moduleId);
				
				customHiStateDao.insert(null, 0);
			}
			

			Utiles.log.debugLog("HiStatesTmpMgr, addBckState: Fin");
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para borrar un registro de HI_STATES_BCK.
	 * @param pkId
	 * @param moduleId
	 * @throws RdhiManagerException
	 */
	public void removeBckState(int pkId, int moduleId) throws RdhiManagerException{
		Utiles.log.debugLog("HiStatesTmpMgr, removeBckState: Inicio");
		
		try{
			CustomHiStatesBckDAO customHiStateDao = new CustomHiStatesBckDAO();
			String query = customHiStateDao.removeItemHiStateTmp(pkId, moduleId);
			Utiles.log.debugLog("Ejecutar query: " + query);
			customHiStateDao.getBeanObject(query, 0);
			

			Utiles.log.debugLog("HiStatesTmpMgr, removeBckState: Fin");
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Método para restaurar todos los estados de un usuario dependiendo del moduleId
	 * @param userName
	 * @param moduleId
	 * @throws RdhiManagerException
	 */
	public void clearDataStates(String userName, final int moduleId) throws RdhiManagerException{
		Utiles.log.debugLog("HiStatesTmpMgr, clearDataStates: Inicio");
		try{
			String queryRegCount = "";
			int numRegCount = 0;
			switch (moduleId) {
			case AuditConstants.HI1_MODULE:
				
				CustomHiStatesBckDAO chi1Dao = new CustomHiStatesBckDAO();
				//comprobamos que haya estados guardados
				queryRegCount = chi1Dao.filterCountHI1StatesBckFromUser(userName);
				numRegCount = chi1Dao.getNumRegistrosFiltroQuery(queryRegCount, 0);
				
				if(numRegCount>0){
					//Actualizamos los estados de las peticiones a partir del bck de estados
					String queryUpdate = chi1Dao.updateHi1HiStateTmp(userName);
					Utiles.log.debugLog("Ejecutar query: " + queryUpdate);
					chi1Dao.getBeanObject(queryUpdate, 0);
					//Borramos la bck de estados de las peticiones pertenecientes a este usuario
					String queryDelete = chi1Dao.deleteHi1HiStateTmp(userName);
					Utiles.log.debugLog("Ejecutar query: " + queryDelete);
					chi1Dao.getBeanObject(queryDelete, 0);
				}
				
				//Actualizamos a null el editing user de este usuario
				String queryUpdateEditingUsr = chi1Dao.updateHi1EditingUser(userName);
				Utiles.log.debugLog("Ejecutar query: " + queryUpdateEditingUsr);
				chi1Dao.getBeanObject(queryUpdateEditingUsr, 0);
				
				break;
				
			case AuditConstants.HIA_MODULE:
				
				CustomHiStatesBckDAO chiaDao = new CustomHiStatesBckDAO();
				//comprobamos que haya estados guardados
				queryRegCount = chiaDao.filterCountHIAStatesBckFromUser(userName);
				numRegCount = chiaDao.getNumRegistrosFiltroQuery(queryRegCount, 0);
				
				if(numRegCount>0){
					//Actualizamos los estados de las peticiones a partir del bck de estados
					String queryUpdateHia = chiaDao.updateHiaHiStateTmp(userName);
					Utiles.log.debugLog("Ejecutar query: " + queryUpdateHia);
					chiaDao.getBeanObject(queryUpdateHia, 0);
					//Borramos la bck de estados de las peticiones pertenecientes a este usuario
					String queryDeleteHia = chiaDao.deleteHiaHiStateTmp(userName);
					Utiles.log.debugLog("Ejecutar query: " + queryDeleteHia);
					chiaDao.getBeanObject(queryDeleteHia, 0);
				}
				//Actualizamos a null el editing user de este usuario
				String queryUpdateEditingUsrHia = chiaDao.updateHiaEditingUser(userName);
				Utiles.log.debugLog("Ejecutar query: " + queryUpdateEditingUsrHia);
				chiaDao.getBeanObject(queryUpdateEditingUsrHia, 0);
				
				break;
			}
			Utiles.log.debugLog("HiStatesTmpMgr, clearDataStates: Fin");
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Método para restaurar un el estado y editing user de una petición dependiendo del moduloId y pkId
	 * @param pkId
	 * @param moduleId
	 * @throws RdhiManagerException
	 */
	public void rollbackStateUnico(int pkId, int moduleId) throws RdhiManagerException{
		Utiles.log.debugLog("HiStatesTmpMgr, rollbackStateUnico: Inicio");
		try {
			CustomHiStatesBckDAO chiDao = new CustomHiStatesBckDAO();
			String queryRollback;
			int numRegCount = 0;
			String filtroCount = chiDao.filterCountHIStatesBckFromPkIdModuleId(pkId, moduleId);
			numRegCount = chiDao.getNumRegistrosFiltroQuery(filtroCount, 0);
			if(numRegCount>0){
				switch (moduleId) {
				case AuditConstants.HI1_MODULE:
					
					//Devolvemos una petición a su estado anterior usando la bck
					queryRollback = chiDao.rollbackHi1ItemState(pkId);
					Utiles.log.debugLog("Ejecutar query: " + queryRollback);
					chiDao.getBeanObject(queryRollback, 0);
					
					break;
		
				case AuditConstants.HIA_MODULE:
					//Devolvemos una petición a su estado anterior usando la bck
					queryRollback = chiDao.rollbackHiAItemState(pkId);
					Utiles.log.debugLog("Ejecutar query: " + queryRollback);
					chiDao.getBeanObject(queryRollback, 0);
					break;
				}
			
				//borramos la bck
				String queryDeleteItem = chiDao.removeItemHiStateTmp(pkId, moduleId);
				Utiles.log.debugLog("Ejecutar query: " + queryDeleteItem);
				chiDao.getBeanObject(queryDeleteItem, 0);
			}
			Utiles.log.debugLog("HiStatesTmpMgr, rollbackStateUnico: Fin");
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
			
	}
	/**
	 * metodo para devolver el estado de la petición en la tabla de bck
	 * @param pkId
	 * @param moduleId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int recoverHiStateBck(int pkId, final int moduleId) throws RdhiManagerException{
		Utiles.log.debugLog("HiStatesTmpMgr, clearDataStates: Inicio");
		try{
		
		CustomHiStatesBckDAO chiDao = new CustomHiStatesBckDAO();
		
		String query = chiDao.recoverHiStatesBck(pkId, moduleId);
		HiStatesBckBean hiStateBean = (HiStatesBckBean) chiDao.getBeanObject(query, 0);
		int stateId = hiStateBean.getHI_STATE_ID();
		
		return stateId;
		}catch(RdhiDAOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	
}
