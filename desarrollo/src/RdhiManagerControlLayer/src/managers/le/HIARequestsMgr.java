package managers.le;

import hibernateBeans.AdUsersBean;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import adBeans.ADUsersBean;

import managers.ADDBMgr;
import managers.UserSessionMgr;
import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomSentRequestsForLeDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

public class HIARequestsMgr extends AbstractMgr {

	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadHIARequests(HttpServletRequest req) throws RdhiManagerException {
		
		
		int inicio;
		int limit;
		FiltroRDHI filtro;
		Vector<?> beans = new Vector<Object>();
		String responseMgr = null;
		
		try 
		{
			Utiles.log.debugLog("Inicio loadHIARequests..");
			
			Utiles.log.debugLog("Comenzamos la lectura de parametros..");
			
			String sort = Utiles.getParameter(req, "sort", null);
			Utiles.log.debugLog("--Sort: " + sort);
			
			String dir = Utiles.getParameter(req, "dir");
			Utiles.log.debugLog("--Dir: " + dir);
			
			inicio = Utiles.getParameterInt(req, "start", 0);
			Utiles.log.debugLog("--Start: " + inicio);
			
			limit = Utiles.getParameterInt(req, "limit", -1);
			Utiles.log.debugLog("--Limit: " + limit);
			
			String warrant_code = Utiles.getParameter(req, "warrant_code");
			Utiles.log.debugLog("--warrant_code: " + warrant_code);
			
			String procedure_number = Utiles.getParameter(req, "procedure_number");
			Utiles.log.debugLog("--procedure_number: " + procedure_number);
			
			String dil_prev = Utiles.getParameter(req, "dil_prev");
			Utiles.log.debugLog("--dil_prev: " + dil_prev);
			
			String req_num = Utiles.getParameter(req, "req_num");
			Utiles.log.debugLog("--req_num: " + req_num);
			
			String from_date = Utiles.getParameter(req, "from_date");
			Utiles.log.debugLog("--from_date: " + from_date);
			
			String to_date = Utiles.getParameter(req, "to_date");
			Utiles.log.debugLog("--to_date: " + to_date);
	
			CustomSentRequestsForLeDAO csrLEDao = new CustomSentRequestsForLeDAO();
			
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		    Date date = simpleDateFormat.parse(from_date);
		    from_date = Utiles.formatDatetoGeneralizedTimeRDHI(date);
				
		    date = simpleDateFormat.parse(to_date);
		    to_date = Utiles.formatDatetoGeneralizedTimeRDHI(date);
			
		    //Anadimos el filtro por lista de codigos de grupo
			ADUsersBean user = UserSessionMgr.getUserBean(req);
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(user.getUSER_NAME());
		    
		    csrLEDao.getSelectSentRequestsForFilteredGrid(inicio,limit,sort,dir, user,warrant_code,procedure_number,dil_prev,req_num,from_date,to_date, dbUserBean.getAD_USER_PK_ID());
		    
			beans = csrLEDao.getBeans(0);

			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			
			Utiles.log.debugLog("Fin loadHIARequests");
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (RdhiException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
	
}
