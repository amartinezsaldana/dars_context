package managers;

import hibernateBeans.CatalogueRequestsBean;
import hibernateBeans.InputFieldTypesBean;
import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.InputFieldTypesDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomInputFieldTypesDAO;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.CatalogueRequestsConstants;
import utilities.constants.InputFieldsConstants;
import utilities.manager.AbstractMgr;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.INPUT_FIELDS
 *
 */
public class InputFieldTypesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadInputFieldTypes(HttpServletRequest req) throws RdhiManagerException {
		
		String sort = Utiles.getParameter(req, "sort", null);
		String dir = Utiles.getParameter(req, "dir");
		int inicio;
		int limit;
		Vector<?> beans = new Vector<Object>();
		String response = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
			limit = Utiles.getParameterInt(req, "limit", -1);
	
			InputFieldTypesDAO inputFieldTypesDAO = new InputFieldTypesDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, inputFieldTypesDAO.getTabla());
		
			beans = inputFieldTypesDAO.getBeans(0, inicio, limit, filtros,sort, dir);
			response = ObjectSerializer.getJsonStore("registros", beans,beans.size());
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
		
		return response;
	}
	
/**
 * Metodo que devuelve el input field correspondiente a una determinada peticion del catalogo
 * @param catalogueRequestId
 * @return string inputfield
 * @throws RdhiManagerException 
 */
public InputFieldTypesBean searchInputFieldType(int crId) throws RdhiManagerException {
	
		int inputFieldTypeId = 0;
		InputFieldTypesBean inputFieldTypeBean = null;
		
		try 
		{
			/* Obtenemos el INPUT_FIELD_ID de la solicitud del catálogo,
			 * que hemos seleccionado */
		    CatalogueRequestsDAO catalogueRequestsDAO = new CatalogueRequestsDAO();
		    catalogueRequestsDAO.setCR_ID(crId);
		    
		    String queryInputField = catalogueRequestsDAO.getSelect();
		    CatalogueRequestsBean catReqBean = (CatalogueRequestsBean) catalogueRequestsDAO.getBeanObject(queryInputField, 0);
		    
		    inputFieldTypeId = catReqBean.getIN_FIELD_TYPE_ID();
		    
		    /* Obtenemos el objeto INPUT_FIELD, cuyo ID es "inputFieldId" */
		    InputFieldTypesDAO inputFieldTypesDAO = new InputFieldTypesDAO();
		    inputFieldTypesDAO.setIN_FIELD_TYPE_ID(inputFieldTypeId);
		    
		    inputFieldTypesDAO.getByPk(0);
		    
//		    String queryInputFieldName = inputFieldsDAO.getSelect();
//		    inputFieldsDAO.getQueryGetBeans();
//		    inputFieldSelected = inputFieldsDAO.getVectorBeans(queryInputFieldName, 0);
		  	
		    inputFieldTypeBean = inputFieldTypesDAO.toBean();
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldTypeBean;
	}


/**
 * Metodo que devuelve el tipo de inputFieldBean correspondiente a una peticion del catalogo
 * @param catalogueRequestCode
 * @return
 * @throws RdhiManagerException
 */
public int obtainInputFieldBeanType(String catalogueRequestCode) throws RdhiManagerException {
	
	int inputFieldBeanType = 0;
	
	try 
	{
		if (catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A18) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A42) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A48) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B13))
		{
			inputFieldBeanType = InputFieldsConstants.NAME_BEAN;
		}
		else if (catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A19) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A43) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A49) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B14) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1C09) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1D08) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1E09) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1H09) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1I09) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1J09))
		{
			inputFieldBeanType = InputFieldsConstants.ADDRESS_BEAN;
		}
		else if (catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1G02))
		{
			inputFieldBeanType = InputFieldsConstants.COORDINATES_BEAN;
		}
		else if (catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_2A02))
		{
			inputFieldBeanType = InputFieldsConstants.IP_PORT_BEAN;
		}
		else if (catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1K03))
		{
			inputFieldBeanType = InputFieldsConstants.SERIAL_NUMBER_BEAN;
		}
		else if (catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A07) || catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A08)){
			inputFieldBeanType = InputFieldsConstants.PAYMENT_BEAN;
		}
		else if( catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A14)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A15)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A16)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A17)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A23)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A24)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A25)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A26)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A29)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A30)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A31)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A32)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A38)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A39)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A40)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A41)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A44)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A45)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A46)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1A47)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B03)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B04)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B06)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B09)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B10)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B11)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1B12)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1C05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1C06)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1C07)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1C13)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1C14)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1C15)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1D05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1D06)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1D07)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1D12)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1D13)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1D14)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1E05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1E06)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1E07)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1E13)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1E14)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1E15)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1F03)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1F04)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1F05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1F09)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1F10)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1F11)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1H05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1H06)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1H07)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1H13)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1H14)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1H15)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1I05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1I06)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1I07)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1I13)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1I14)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1I15)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1J05)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1J06)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1J07)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1J13)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1J14)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_1J15)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_2B01)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_2B02)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_2B03)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_3A02)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_3A03)
				|| catalogueRequestCode.equals(CatalogueRequestsConstants.REQ_3A04)
		){
			inputFieldBeanType = InputFieldsConstants.AUTHENTICATION_BEAN;
		}
		else 
		{
			inputFieldBeanType = InputFieldsConstants.GENERIC_BEAN;
		}
	} 
	catch (Exception e) 
	{
		Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		throw new RdhiManagerException(e.getMessage());
	}

	return inputFieldBeanType;
}

/**
 * Método encargado de filtrar el combo 'Dato Aportado' en funcion del servicio. 
 * seleccionado.
 * 
 * @param req
 * @return
 * @throws RdhiManagerException 
 */
public String loadInputFieldTypesByServiceId(HttpServletRequest req) throws RdhiManagerException {
	
	Vector<?> beans = new Vector<Object>();
	String response = null;
	
	try 
	{

		CustomInputFieldTypesDAO customInputFieldTypesDAO = new CustomInputFieldTypesDAO();
		int serviceId = Utiles.getParameterInt(req, "service_id",0);
		Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customInputFieldTypesDAO.getTabla());
		String query = customInputFieldTypesDAO.getSelectInputFieldTypeByServiceId(serviceId, filtros);
		beans = customInputFieldTypesDAO.getVectorBeans(query, 0);
		response = ObjectSerializer.getJsonStore("registros", beans,beans.size());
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
	
	return response;
}
}
