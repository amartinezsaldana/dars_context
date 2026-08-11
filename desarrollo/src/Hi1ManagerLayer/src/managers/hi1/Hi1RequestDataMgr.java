package managers.hi1;

import javax.servlet.http.HttpServletRequest;

import customBeans.CustomHi1RequestAbstractBean;
import customBeans.CustomHi1RequestDataBean;
import customBeans.CustomLoaderHi1Bean;
import customDaos.CustomHi1RequestAbstractDAO;
import customDaos.CustomHi1RequestDataDAO;
import customDaos.CustomLoaderHi1DAO;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.DBConstants;
import utilities.manager.AbstractMgr;

public class Hi1RequestDataMgr extends AbstractMgr {
	
public String loadHi1RequestData(HttpServletRequest req) throws RdhiManagerException {
		
		CustomHi1RequestDataBean bean = new CustomHi1RequestDataBean();
		
		String responseMgr = null;

		try {	
			
			//Recogemos los parametros del grid
			int hi1RequestPkId = Utiles.getParameterInt(req, "hi1RequestPkId");
			
			//Obtener las peticiones
			CustomHi1RequestDataDAO hi1RequestDataDAO = new CustomHi1RequestDataDAO();		// Creamos objeto customDao de los datos a mostrar			
			
			String queryDataRequest = hi1RequestDataDAO.getSelectHi1RequestDataShow(hi1RequestPkId);		// Esta sera la query que devuelva todos los datos de la peticion
			infoLog("La query sera la siguiente: " + queryDataRequest);
			
			//Cargar los valores desde la base de datos
			bean = (CustomHi1RequestDataBean) hi1RequestDataDAO.getBeanObject(queryDataRequest, 0);
					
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




/**
 * Método para cargar los datos de una peticion de hi1 y devolverlos en un objeto bean
 * @param hi1ReqPkId
 * @return
 * @throws RdhiManagerException
 */
public CustomHi1RequestAbstractBean loadHi1RequestData(int hi1ReqPkId) throws RdhiManagerException {
	

	try {
		//Obtener las peticiones
		CustomHi1RequestAbstractDAO customHi1Dao = new CustomHi1RequestAbstractDAO();	
		CustomHi1RequestAbstractBean customReqHi1Bean = new CustomHi1RequestAbstractBean();
		customHi1Dao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
		String selectQuery =  customHi1Dao.getSelectByPkId();
		customReqHi1Bean = (CustomHi1RequestAbstractBean) customHi1Dao.selectObjectFromDAO(selectQuery, customReqHi1Bean);

		return customReqHi1Bean;
	} 	
	catch (Exception e) 
	{
		Utiles.logError.errorLog(this.getClass(), "Error en la clase --> " + e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}
	
}


/**
 * metodos nuevos para conseguir la carga de Datos de la Peticion
 * @param req
 * @return
 * @throws RdhiManagerException
 */
public String loadHi1RequestDataNew(HttpServletRequest req) throws RdhiManagerException {
	
	CustomLoaderHi1Bean bean = new CustomLoaderHi1Bean();
	
	String responseMgr = null;

	try {	
		
		//Recogemos los parametros del grid
		int hi1RequestPkId = Utiles.getParameterInt(req, "hi1RequestPkId");
		
		//Obtener las peticiones
		CustomLoaderHi1DAO customLoaderDAO = new CustomLoaderHi1DAO(DBConstants.DB_CONNECTION_RDHI);		// Creamos objeto customDao de los datos a mostrar			
		
		String queryDataRequest = customLoaderDAO.getSelectHi1Request(hi1RequestPkId);		// Esta sera la query que devuelva todos los datos de la peticion
		infoLog("La query sera la siguiente: " + queryDataRequest);
		
		//Cargar los valores desde la base de datos
		bean = (CustomLoaderHi1Bean) customLoaderDAO.selectObjectFromDAO(queryDataRequest, bean);
				
		if(bean.getLIID()!=null){
			responseMgr = ObjectSerializer.BeanToJSON(bean);
		}
		
		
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
