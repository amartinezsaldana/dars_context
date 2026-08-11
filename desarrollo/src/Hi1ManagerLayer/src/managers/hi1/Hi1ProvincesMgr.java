package managers.hi1;

import hibernateBeans.ProvincesBean;
import hibernateDaos.ProvincesDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import utilities.FiltroHI1;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;

public class Hi1ProvincesMgr extends AbstractMgr {
	
	/**
	 * Metodo que se encargar de realizar la busqueda para cargar 
	 * el combo correspondiente
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String loadProvinces(HttpServletRequest req) throws RdhiManagerException {
		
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
			
			int loadNoIdentificado = Utiles.getParameterInt(req, "loadNoIdentificado", 0);
	
			ProvincesDAO provincesDAO = new ProvincesDAO();
			Vector filtros = cargarFiltrosHI1(req, provincesDAO.getTabla());
			
			//Si no queremos cargar el valor de provincia NO IDENTIFICADO, anadimos el filtro para no cargar ese valor
			if (loadNoIdentificado == 0)
			{
				FiltroHI1 f = new FiltroHI1("PROVINCE_ID", Constants.PROVINCE_CODE_NO_IDENTIF, FiltroHI1.NUMERIC, FiltroHI1.DISTINTO, provincesDAO.getTabla());
				filtros.add(f);
			}
		
			beans = provincesDAO.getBeansHI1(0, inicio, limit, filtros,sort, dir);

			numReg = provincesDAO.getNumRegistros(0);
			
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
	
	
	/**
	 * Método para recuperar los datos de una provincia a partir de su id.
	 * @param provinceId
	 * @return
	 * @throws RdhiManagerException 
	 */
	 
	public ProvincesBean loadProvinceById(int provinceId) throws RdhiManagerException{
		
		Vector<?> beans = new Vector<Object>();
		ProvincesDAO provinceDAO = new ProvincesDAO();
		ProvincesBean provinceBean = new ProvincesBean();
		try 
		{
			provinceDAO.setPROVINCE_ID(provinceId);
			provinceDAO.getSelect();		
			
			beans = provinceDAO.getBeans(0);
			//Recuperamos el único registro con el beans.get(0), ya que no debe venir vacio.
			provinceBean = (ProvincesBean) beans.get(0);
				
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return provinceBean;
		
	}

}
