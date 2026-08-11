package managers;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.filters.FilterObject;
import utilities.filters.FilterUtilities;
import utilities.filters.OrderFilter;
import utilities.filters.PaginationFilter;
import utilities.manager.AbstractMgr;
import customBeans.CustomHI1DuplicatesBean;
import customDaos.CustomHI1DuplicatesDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/**
 * Manager para gestionar la comprobación búsqueda y visualiación de posibles peticiones duplicadas en el sistema.
 * @author DARS
 *
 */
public class Hi1RequestDuplicateMgr extends AbstractMgr {

	/**
	 * Método para comprobar si para la petición a comprobar existe alguna con los mismos datos en la BBDD.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean CheckIfHi1RequestDataExist(HttpServletRequest req)throws RdhiManagerException{

		boolean isDuplicated = false;
		int numReg = 0;

		try{
			CustomHI1DuplicatesDAO customHI1DuplDao = new CustomHI1DuplicatesDAO();
			int hi1PkId = Utiles.getParameterInt(req, "hi1_pk_id");

			customHI1DuplDao.setHI1_REQUEST_PK_ID(hi1PkId);
			customHI1DuplDao = (CustomHI1DuplicatesDAO) customHI1DuplDao.SelectData(customHI1DuplDao);

			//Calculamos las fechas sobre el mismo objeto DAO pasado como parametro
			mapDateToDao(customHI1DuplDao);

			//comprobamos si hay alguna petición existinte duplicada
			String query = customHI1DuplDao.getCountQuery();
			numReg = customHI1DuplDao.executeSelectCount(query);	
			if(numReg > 0){
				isDuplicated = true;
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
	public String LoadHi1GridDuplicateRequests(HttpServletRequest req) throws RdhiManagerException{

		String response="";
		ArrayList<?> beans = new ArrayList<Object>();
		int numReg = 0;
		try{
			CustomHI1DuplicatesDAO customHI1DuplDao = new CustomHI1DuplicatesDAO();
			CustomHI1DuplicatesBean custhi1DuplBean = new CustomHI1DuplicatesBean();
			//Precargamos los filtros
			ArrayList <FilterObject> listaFiltros = FilterUtilities.loadFilterFromGrid(req);
			PaginationFilter pagination = FilterUtilities.loadPaginFilter(req);
			OrderFilter ordenation = FilterUtilities.loadOrderFilter(req);

			int hi1PkId = Utiles.getParameterInt(req,"hi1_pk_id", 0);

			//Cargamos los datos necesarios para la comprobacion
			//Cargamos los datos de la request en el DAO.
			customHI1DuplDao.setHI1_REQUEST_PK_ID(hi1PkId);
			customHI1DuplDao = (CustomHI1DuplicatesDAO) customHI1DuplDao.SelectData(customHI1DuplDao);

			//Calculamos las fechas sobre el mismo objeto DAO pasado como parametro
			mapDateToDao(customHI1DuplDao);

			//Obtenemos la cadena a comparar con los datos de la BBDD.
			customHI1DuplDao.initHashMapValues();
			//Cargamos la query con los filtros
			String query = customHI1DuplDao.getFilterQueryString(customHI1DuplDao.getQueryloadHi1GridDuplicates(), listaFiltros, ordenation, pagination, null);
			beans = customHI1DuplDao.selectItemsFromDDBB(query, custhi1DuplBean, customHI1DuplDao.getHashMap());

			infoLog("getQueryLoadDuplicateHi1Grid: "+query);
			//Recuperamos el numero de registros
			String queryNumReg = customHI1DuplDao.getFilterQueryString(customHI1DuplDao.getCountQuery(), listaFiltros, null, null, null);			
			numReg = customHI1DuplDao.executeSelectCount(queryNumReg, customHI1DuplDao.getHashMap());

			response = ObjectSerializer.getJsonStore("registros", beans,numReg);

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
	public void mapDateToDao(CustomHI1DuplicatesDAO custhi1DuplDao) throws Exception{
		try{
			String initialDate = custhi1DuplDao.getCREATION_DATE();	
			String activeDaysConfig = Utiles.readConfig(Constants.ACTIVE_REQ_DAYS_TO_CHECK_HI1, "DWMSconfig");
			String closeDaysConfig = Utiles.readConfig(Constants.CLOSE_REQ_DAYS_TO_CHECK_HI1, "DWMSconfig");

			if( (activeDaysConfig!= null && !activeDaysConfig.isEmpty() ) && ( closeDaysConfig!= null && !closeDaysConfig.isEmpty()) ){
				int openDays = - Integer.parseInt(activeDaysConfig);
				int closeDays = - Integer.parseInt(closeDaysConfig);
				String openReqDate = getCalculatedDate(initialDate, openDays);
				String closeReqDate =  getCalculatedDate(initialDate, closeDays);

				custhi1DuplDao.setOPEN_COMPARE_DATE(openReqDate);
				custhi1DuplDao.setCLOSE_COMPARE_DATE(closeReqDate);
			}else{
				throw new Exception("-- No se han configurado correctamente los dias a calcular en el Configuration.properties de DWMSConfig");
			}
		}catch(Exception e){
			throw new Exception(e.getMessage());
		}
	}
}
