package managers;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomServicesDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.SERVICES
 *
 */
public class ServicesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadServices(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");

		int inicio;
		int limit;
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
			int inputFieldTypesId = Utiles.getParameterInt(req, "input_field_type_id",-1);
			int requestRspDataTypeId = Utiles.getParameterInt(req, "request_rsp_data_type_id",-1);
			int cspId = Utiles.getParameterInt(req, "csp_id",-1);
	
			CustomServicesDAO CustomServicesDAO = new CustomServicesDAO();
			Vector filtros = cargarFiltrosRDHI(req, CustomServicesDAO.getTabla());
		
			//Obtener query con los filtros, ordenado y haciendo un join con la tabla CSP_IMPLEMENTS_CR
			//Se pasa el valor del cspId fuera del vector de filtros para simplificar la forma de generar la query
			String queryServicesRequest = CustomServicesDAO.getSelectFilterByCsp(inicio, inicio+limit, sort, dir, filtros, cspId, inputFieldTypesId, requestRspDataTypeId);
			//Cargar los valores desde la base de datos
			beans = CustomServicesDAO.getVectorBeans(queryServicesRequest, 0);	

			numReg = beans.size();
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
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
