package restResponses;

import managers.WarrantsMgr;
import managers.PreAlta.PreAltaMgr;
import managers.lock.HiStatesBckMgr;
import restResponses.base.GenericResponse;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import exceptions.RdhiManagerException;

/**
 * Clase encargada de la limpieza de datos de la aplicacion en caso de logOut o sesion expirada.
 * @author Fernando *
 */
public class DataCleanResponse extends GenericResponse{
	
	public void CleanDataBeforeExit(String userName) throws Exception{
		
		try{
		Utiles.log.infoLog("Iniciamos la limpieza de los datos del usuario");	
		
		this.cleanEditingUserHiA(userName);
		this.cleanEditingUserHi1(userName);
		this.cleanEditingUserWarrants(userName);
		this.cleanEditingUserPreAltas(userName);
		
		//Si no se ha producido ninguna excepcion
		Utiles.log.infoLog("Se han actualizado los datos del usuario correctamente en BBDD");
		setOKResponse("");
		}
		catch(Exception e){
			setKOResponse(e.getMessage());
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
			throw new Exception(e.getMessage());
		}
	}
	
	/**
	 * Método para limpiar el editing_user de la tabla SENT_REQUESTS
	 * @param userName
	 */
	private void cleanEditingUserHiA(String userName){
		try{
			
			HiStatesBckMgr hiStatesTmpMgr = new HiStatesBckMgr();
			
			hiStatesTmpMgr.clearDataStates(userName, AuditConstants.HIA_MODULE);
			//No es necesario, ya se hace al restaurar el estado
//			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
//			sentReqMgr.cleanEditingUserData(userName);	
			
			Utiles.log.infoLog(">>>>> Se ha realizado correctamente la limpieza del editing user del usuario: "+userName+" en la tabla SentRequests");
		}
		catch(RdhiManagerException e){			
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
		}
		catch(Exception e){
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
		}
	}
		
	/**
	 * Método para limpiar el editing_user de la tabla HI1_REQUESTS
	 * @param userName
	 */
	private void cleanEditingUserHi1(String userName){
		try{
			HiStatesBckMgr hiStatesTmpMgr = new HiStatesBckMgr();
			
			hiStatesTmpMgr.clearDataStates(userName, AuditConstants.HI1_MODULE);
			
			//No es necesario, ya se hace al restaurar el estado
//			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
//			hi1ReqMgr.cleanEditingUserData(userName);
			
			Utiles.log.infoLog(">>>>> Se ha realizado correctamente la limpieza del editing user del usuario: "+userName+" en la tabla Hi1Requests");
		}catch(Exception e){
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
		}
	}
	
	/**
	 * Método para limpiar el editing_user de la tabla WARRANTS
	 * @param userName
	 */
	private void cleanEditingUserWarrants(String userName){
		
		try{
			WarrantsMgr warrantMgr = new WarrantsMgr();
			warrantMgr.cleanEditingUserData(userName);	
			
			Utiles.log.infoLog(">>>>> Se ha realizado correctamente la limpieza del editing user del usuario: "+userName+" en la tabla Warrants");
		}catch(RdhiManagerException e){			
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
		}
		catch(Exception e){
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
		}
		
	}
	
	/**
	 * Método para limpiar el editing_user de la tabla WARRANTS
	 * @param userName
	 */
	private void cleanEditingUserPreAltas(String userName){
		
		try{
			PreAltaMgr preAltaMgr = new PreAltaMgr();
			preAltaMgr.cleanEditingUserData(userName);	
			
			Utiles.log.infoLog(">>>>> Se ha realizado correctamente la limpieza del editing user del usuario: "+userName+" en la tabla PreAltas");
		}catch(RdhiManagerException e){			
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
		}
		catch(Exception e){
			logError.errorLog(LoginResponse.class, e.getMessage(), e);
		}
		
	}
}
