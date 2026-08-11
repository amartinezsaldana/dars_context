package managers;

import hibernateDaos.CatalogueRequestsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomCatalogueRequestsDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.CATALOGUE_REQUESTS
 *
 */
public class CatalogueRequestsMgr extends AbstractMgr {

/**
 * Metodo que se encargar de realizar la busqueda para cargar 
 * el combo correspondiente
 * 
 * @param req
 * @return
 * @throws RdhiManagerException 
 */
public String loadCatalogueRequests(HttpServletRequest req) throws RdhiManagerException {
		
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
			int serviceId = Utiles.getParameterInt(req, "service_id",-1);
			int inputFieldTypesId = Utiles.getParameterInt(req, "input_field_type_id",-1);
			int requestRspDataTypeId = Utiles.getParameterInt(req, "request_rsp_data_type_id",-1);
			int cspId = Utiles.getParameterInt(req, "csp_id",-1);
			String serviceBlockId = Utiles.getParameter(req, "service_block_id",null);
	
			CustomCatalogueRequestsDAO customCatalogueRequestsDAO = new CustomCatalogueRequestsDAO();
			Vector filtros = cargarFiltrosRDHI(req, customCatalogueRequestsDAO.getTabla());
			
			if (serviceId != -1)
		    	filtros.add(new FiltroRDHI("SERVICE_ID",serviceId));
			
			//Anadimos el filtro por dato aportado
			if (inputFieldTypesId != -1)
		    	filtros.add(new FiltroRDHI("IN_FIELD_TYPE_ID",inputFieldTypesId));
			
			//Anadimos el filtro por respuesta solicitada
			if (requestRspDataTypeId != -1)
		    	filtros.add(new FiltroRDHI("REQ_RSP_DATA_TYPE_ID",requestRspDataTypeId));
			
			if (serviceBlockId != null)
		    	filtros.add(new FiltroRDHI("SERVICE_BLOCK_ID",serviceBlockId));
			
			if (cspId != -1)
			{
				//Obtener query con los filtros, ordenado y haciendo un join con la tabla CSP_IMPLEMENTS_CR
				//Se pasa el valor del cspId fuera del vector de filtros para simplificar la forma de generar la query
				String queryCatalogueRequest = customCatalogueRequestsDAO.getSelectFilterByCspImplementsCR(inicio, inicio+limit, sort, dir, filtros, cspId);
				//Cargar los valores desde la base de datos
				beans = customCatalogueRequestsDAO.getVectorBeans(queryCatalogueRequest, 0);	
			}
			else
			{
				//No tenemos csp para filtrar, no es necesario realizar un join con la tabla CSP_IMPLEMENTS_CR
				beans = customCatalogueRequestsDAO.getBeans(0, inicio, limit, filtros,sort, dir);				
			}
			
			numReg = beans.size();
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
				
		} 
		catch (ParamRequestException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (RdhiDAOException e)
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}

	/**
	 * Metodo que devuelve el identificador de una consulta del catalogo con 4 caracteres (rellenando con ceros si es necesario)
	 * @param crId
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getRequestIdentifierfromCrId(int crId) throws RdhiManagerException {
		
		String crNumber = null;
		
		try 
		{
			CatalogueRequestsDAO catalogueRequestsDAO = new CatalogueRequestsDAO();
			catalogueRequestsDAO.setCR_ID(crId);
		    catalogueRequestsDAO.select(null,0);
		    
		    crNumber = catalogueRequestsDAO.getSERVICE_ID()+catalogueRequestsDAO.getSERVICE_BLOCK_ID()+StringUtils.leftPad(Integer.toString(catalogueRequestsDAO.getCATALOGUE_REQUEST_ID()),2,'0');
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	
		return crNumber;
	}
	
	/**
	 * Metodo que indica si el identificador de la peticion existe
	 * 
	 * @param requestIdentifier Identificador a consultar
	 * @return true si existe, false en otro caso
	 * @throws RdhiManagerException 
	 */
	public boolean existRequestIdentifier(String requestIdentifier) throws RdhiManagerException
	{
		boolean reqIdExist = false;
		CustomCatalogueRequestsDAO customCatalogueRequestsDAO = new CustomCatalogueRequestsDAO();
		
		try {
			String query = customCatalogueRequestsDAO.getSelectFromRequestIdentifier(requestIdentifier);
			customCatalogueRequestsDAO.getBean(null, query, 0);
			if (customCatalogueRequestsDAO.getCATALOGUE_REQUEST_ID() != 0)
			{
				reqIdExist = true;
			}
		}
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return reqIdExist;
	}
}
