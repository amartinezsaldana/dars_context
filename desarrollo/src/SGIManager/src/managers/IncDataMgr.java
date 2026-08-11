package managers;

import hibernateBeans.AdUsersBean;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import adBeans.ADUsersBean;

import customBeans.CustomIncBean;
import customBeans.CustomSgiDataBean;
import customDAOs.CustomIncDAO;
import customDAOs.CustomSgiDataDAO;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.DBConstants;
import utilities.constants.SgiConstants;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;
import utils.SgiUtils;

/**
 * Clase utilizada para gestionar los datos de la incidencia en funcion del tipo de incidencia a procesar.
 * @author DARS
 *
 */
public class IncDataMgr extends AbstractMgr {

	public String loadOriginDataFromIncType(HttpServletRequest req) throws RdhiManagerException{

		String beanJson="";

		try{
			int incTypeId = Utiles.getParameterInt(req, "inc_type_id",0);
			int itemId = Utiles.getParameterInt(req, "item_id", 0);
			String query = null;

			CustomSgiDataBean customBean = new CustomSgiDataBean();
			CustomSgiDataDAO customDao = null;

			switch(incTypeId){

			case SgiConstants.INC_TYPE_ILC:
				customDao = new CustomSgiDataDAO( DBConstants.DB_CONNECTION_RDHI);
				query = customDao.getQueryHi1RequestData(itemId);
				break;

			case SgiConstants.INC_TYPE_CD:
				customDao = new CustomSgiDataDAO(DBConstants.DB_CONNECTION_RDHI);
				query = customDao.getQueryHiaRequestData(itemId);

				break;

			case SgiConstants.INC_TYPE_HW:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_SW:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_DARS:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_RET_ILC:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_RET_CD:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_BBR:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_OTHER:
				//TODO Implementación futura
				break;
			default:
				throw new RdhiManagerException("El id: "+ incTypeId+" no se corresponde con ningún tipo de incidencia");
			}

			/*recuperaramos la informacion necesaria de la BBDD*/;
			//customBean = (CustomSgiDataBean) customDao.selectObjectFromDDBB(query, customBean);
			customDao.setHashMapValue("ITEM_ID", itemId);
			//customBean = (CustomSgiDataBean) customDao.selectObjectFromDDBB(query, customBean, customDao.getHashMap());
			customBean = (CustomSgiDataBean) customDao.selectObjectWithHash(query, customBean);
			customBean.setINC_TYPE(incTypeId);
			beanJson = ObjectSerializer.BeanToJSON(customBean);

			return beanJson;
		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			errorLog("Se ha producido un error al cargar los datos para crear la nueva incidencia "+ e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Método para recuperar y cargar los datos de las incidencias en el grid de visualización.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadGridIncData(HttpServletRequest req)throws RdhiManagerException{
		String response=null;
		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		try{
			CustomIncDAO custIncDao = new CustomIncDAO();
			CustomIncBean custIncBean = new CustomIncBean();
			//Precargamos los filtros
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);
			
			int incTypeId = Utiles.getParameterInt(req, "incTypeId", 0);
			String userName = Utiles.getParameter(req, "userName");
			
			//Visualizara las incidencias de los grupos a los que pertenece el usuario. 
			//ADUsersBean userBean = UserSessionMgr.getUserBean(req);
			//Anadimos el filtro por lista de codigos de grupo
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userName);
			custIncDao.setHashMapValue("P_USER_ID", dbUserBean.getAD_USER_PK_ID());
			
			//Cargamos la query con lso filtros
			String query = custIncDao.getFilterQueryString(custIncDao.getQueryLoadIncGrid(incTypeId), listaFiltros, ordenation, pagination, null);
			beans = custIncDao.selectItemsFromDDBB(query, custIncBean, custIncDao.getHashMap());
			infoLog("getIncGridDataQuery: "+query+ " -- Valores "+custIncDao.getHashMap().toString());
			
			//Recuperamos el numero de registros
			String queryNumReg = custIncDao.getFilterQueryString(custIncDao.getQueryCountIncGrid(), listaFiltros, ordenation, null, null);
			numReg = custIncDao.executeSelectCount(queryNumReg, custIncDao.getHashMap());

			response = ObjectSerializer.getJsonStore("registros", beans,numReg);
			
			return response;

		}catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}		
	}

}
