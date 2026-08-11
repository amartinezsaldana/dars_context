package managers;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import customBeans.CustomRequestViewDataBean;
import customDaos.CustomRequestViewDataDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;

/**
 * Manager para gestionar la comprobación búsqueda y visualiación de posibles peticiones duplicadas en el sistema.
 * @author DARS
 *
 */
public class RequestDuplicateMgr extends AbstractMgr {

	/**
	 * Método para comprobar si para la petición a comprobar existe alguna con los mismos datos en la BBDD.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean CheckIfRequestDataExist(HttpServletRequest req)throws RdhiManagerException{
		
		boolean isDuplicated = false;
		int numReg = 0;
		
		try{
		CustomRequestViewDataDAO custRequestViewDao = new CustomRequestViewDataDAO();
		String reqNumber = Utiles.getParameter(req, "req_number");
		
		if(reqNumber != null && !reqNumber.isEmpty()){
			//Obtenemos los datos de la peticion a confirmar.
			custRequestViewDao.setREQUEST_NUMBER(reqNumber);
			custRequestViewDao = (CustomRequestViewDataDAO) custRequestViewDao.SelectData(custRequestViewDao);
			
			//Calculamos las fechas sobre el mismo objeto DAO pasado como parametro
			mapDateToDao(custRequestViewDao);
			
			//comprobamos si hay alguna petición existinte duplicada
			String query = custRequestViewDao.getQueryCountDuplicates();
			numReg = custRequestViewDao.executeSelectCount(query);	
			if(numReg > 0){
				isDuplicated = true;
			}
		}
		}catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
		return isDuplicated;
	}
	
	
	/**
	 * Método para cargar todas las peticiones duplicadas existentes para una petición dada de BBDD.
	 * A partir de la lista de ids recibidas como parámetro.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String LoadGridDuplicateRequests(HttpServletRequest req) throws RdhiManagerException{

		String response="";
		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		try{
			CustomRequestViewDataDAO custRequestViewDao = new CustomRequestViewDataDAO();
			CustomRequestViewDataBean custRequestViewBean = new CustomRequestViewDataBean();
			//Precargamos los filtros
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			String reqNumber = Utiles.getParameter(req,"req_number");
			
			if(reqNumber != null && !reqNumber.isEmpty()){
				//Cargamos los datos necesarios para la comprobacion
				//Cargamos los datos de la request en el DAO.
				custRequestViewDao.setREQUEST_NUMBER(reqNumber);
				custRequestViewDao = (CustomRequestViewDataDAO) custRequestViewDao.SelectData(custRequestViewDao);

				//Calculamos las fechas sobre el mismo objeto DAO pasado como parametro
				mapDateToDao(custRequestViewDao);
						
				//Obtenemos la cadena a comparar con los datos de la BBDD.
				custRequestViewDao.initHashMapValues();
				//Cargamos la query con los filtros
				String query = custRequestViewDao.getFilterQueryString(custRequestViewDao.getQueryLoadDuplicateGrid(), listaFiltros, ordenation, pagination, null);
				beans = custRequestViewDao.selectItemsFromDDBB(query, custRequestViewBean, custRequestViewDao.getHashMap());

				infoLog("getQueryLoadDuplicateGrid: "+query);
				//Recuperamos el numero de registros
				String queryNumReg = custRequestViewDao.getFilterQueryString(custRequestViewDao.getQueryCountLoadDuplicateGrid(), listaFiltros, ordenation, null, null);
				numReg = custRequestViewDao.executeSelectCount(queryNumReg, custRequestViewDao.getHashMap());

				response = ObjectSerializer.getJsonStore("registros", beans,numReg);

			}
			return response;

		}catch(RdhiDAOException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para recuperar una fecha a partir de otra dada, calculando el tiempo entre ambas y con una operación en concreta. 
	 * @return
	 */
	public String getCalculatedDate(String initialDate, int daysToOperate)throws Exception{

		String calculatedDate = null;
		try{
			Calendar calendar = Calendar.getInstance();
			//SimpleDateFormat dateformat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat dateformat = new SimpleDateFormat("dd/MM/yyyy");
			String dwmsDate = Utiles.formatGeneralizedTimeRDHItoString(initialDate);
			Date parsedDate = dateformat.parse(dwmsDate);
			calendar.setTime(parsedDate);
			
			calendar.add(Calendar.DAY_OF_YEAR,  daysToOperate);
			
			calculatedDate = Utiles.formatDatetoGeneralizedTimeRDHI(calendar.getTime());
		}catch(Exception e){
			infoErrorLog("Se ha producido un error al en el método getCalculatedDate() de la clase" + this.getManagerName());
		}
		return calculatedDate;
	}
	
	/**
	 * Método para mapear las fechas en el dao de peticiones duplicadas
	 */
	public void mapDateToDao(CustomRequestViewDataDAO custRequestViewDao) throws Exception{
		try{
		String initialDate = custRequestViewDao.getCREATION_DATE();	
		String activeDaysConfig = Utiles.readConfig(Constants.ACTIVE_REQ_DAYS_TO_CHECK, "DWMSconfig");
		String closeDaysConfig = Utiles.readConfig(Constants.CLOSE_REQ_DAYS_TO_CHECK, "DWMSconfig");
		
		if( (activeDaysConfig!= null && !activeDaysConfig.isEmpty() ) && ( closeDaysConfig!= null && !closeDaysConfig.isEmpty()) ){
			int openDays = - Integer.parseInt(activeDaysConfig);
			int closeDays = - Integer.parseInt(closeDaysConfig);
			String openReqDate = getCalculatedDate(initialDate, openDays);
			String closeReqDate =  getCalculatedDate(initialDate, closeDays);
			
			custRequestViewDao.setOPEN_COMPARE_DATE(openReqDate);
			custRequestViewDao.setCLOSE_COMPARE_DATE(closeReqDate);
		}else{
			throw new Exception("-- No se han configurado correctamente los dias a calcular en el Configuration.properties de DWMSConfig");
		}
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}
	}
}
