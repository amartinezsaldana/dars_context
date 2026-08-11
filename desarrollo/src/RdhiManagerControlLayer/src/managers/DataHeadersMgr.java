package managers;

import hibernateBeans.DataHeadersBean;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.WarrantsDAO;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import request.beans.DataHeaderBean;

import org.apache.commons.lang.StringUtils;

import utilities.FiltroRDHI;
import utilities.Log4jGenerator;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomDataHeadersDAO;
import dao.BDproxyRDHI;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;

/**
 * 
 * Manager encargado de operaciones sobre la tabla DATA_HEADERS
 *
 */
public class DataHeadersMgr extends AbstractMgr {
	
	
	/**
	 * Metodo que se encarga de insertar un nuevo registro de Data Header en la tabla DATA_HEADERS
	 * 
	 * @param String fileContentHex64, String fileName
	 * @return
	 * @throws RdhiManagerException 
	 */
	public int insertDataHeader(int cspId, int warrantId, int crId, String beforeRequestNumber) throws FileNotFoundException, IOException, URISyntaxException, RdhiManagerException, Exception {
		
		int dataHeaderId = 0;
		String requestNumber;
		String requestType;

		try 
		{  			
			CustomDataHeadersDAO customHeadDao = new CustomDataHeadersDAO();
			
			//Insertamos el Warrant en BD
			customHeadDao.setDATA_HEADER_ID(0);
			customHeadDao.setCOUNTRY_ID(1); //El pais es siempre Espana por defecto
			customHeadDao.setCSP_ID(cspId);
			customHeadDao.setWARRANT_ID(warrantId);
			customHeadDao.setTIMESTAMP(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
			
			//REQUESTNUMBER -- Codificacion de 25 caracteres con el siguiente formato: ORGANIZACION_OPE_RTTTT_IdNum_Anio
			/*
			 * ORGANIZACION	--- 5 caracteres para la Organizaci??n como maximo.
							guion bajo		--- 1 caracter
					OPE						--- 3 caracteres para la Operadora.
							guion bajo		--- 1 caracter
					R							--- 1 caracter para la R de retenci??n.
					TTTT						--- 4 caracteres para especificar el tipo de consulta. Completando con ceros a la izquierda si fuese necesario.
							guion bajo		--- 1 caracter
					IdNum					--- 6 caracteres para el identificador de la consulta. Completando con ceros a la izquierda si fuese necesario.		
							guion bajo		--- 1 caracter
					A??o						---	2 caracteres para el a??o.
			UN TOTAL DE 25 CARACTERES.
			 */
				
			//Obtenemos el objecto del Csp correspondiente al cspId que tenemos como parametro
			CspsMgr cspsMgr = new CspsMgr();
			String cspAlias = cspsMgr.getCspAliasfromCspId(cspId);
	
			CatalogueRequestsMgr catalogueRequestsMgr = new CatalogueRequestsMgr();
			
//			SemaphoreAdmin smfrAdmin = SemaphoreAdmin.getInstance();
//			smfrAdmin.useSmfr(utilities.constants.SemaphoreConstants.SMFRKEY_SENT_REQUESTS);			
			
//			smfrAdmin.releaseSmfr(utilities.constants.SemaphoreConstants.SMFRKEY_SENT_REQUESTS);
			
			//Obtenemos los 2 digitos del year actual
			SimpleDateFormat sdf = new SimpleDateFormat("yy");
			
			/* Configuramos la zona horaria para que independientemente de la hora del servidor
			 * obtengamos la hora en España */
			sdf.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));
			
			String year = sdf.format(Calendar.getInstance().getTime());
			
			//Formamos finalmente el request number concatenando todos sus componentes
			if(beforeRequestNumber != null && !beforeRequestNumber.isEmpty()){ //Si viene un requestNumber ya dado lo metemos (CANCEL_REQUEST)
				requestNumber = beforeRequestNumber;
			/**
			 * insert normal ya que no hay que generar el requestNumber.
			 * */
				customHeadDao.setREQUEST_NUMBER(requestNumber);
				infoLog(customHeadDao.getInsert());
				dataHeaderId = customHeadDao.insert(null, 0);
			}			
			else
			{
				if(crId != 0) {
					requestType = catalogueRequestsMgr.getRequestIdentifierfromCrId(crId);
				} else {
					requestType = "0000"; //Peticiones GetStatus
				}
				WarrantsDAO warrantsDAO = new WarrantsDAO();
				warrantsDAO.setWARRANT_PK_ID(warrantId);
				warrantsDAO.select(null, 0);
				
				String tokensWarrantId[] = warrantsDAO.getWARRANT_ID_XML().split("_");
				//El valor de organizacion lo obtenemos del seleccionado al crear el warrant
				String organizacion = tokensWarrantId[0];
				
				requestNumber = getLastRequestNumber(organizacion, cspAlias, requestType, year);
				
				dataHeaderId = customHeadDao.executeProcedureInsertDataHeader(0, requestNumber);
			}
		}
		catch(RdhiNoPropertyFoundException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
	   	}
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return dataHeaderId;
	}
	
	/**
	 * Metodo que se encarga de insertar un nuevo registro de Data Header en la tabla DATA_HEADERS
	 * 
	 * @param String fileContentHex64, String fileName
	 * @return
	 * @throws RdhiManagerException 
	 */
	public void updatetDataHeader(int dataHeaderId, int cspId, int warrantId, String requestNumber) throws FileNotFoundException, IOException, URISyntaxException, RdhiManagerException, Exception {
		
		try 
		{  				
			//Insertamos el Warrant en BD
			DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
			dataHeadersDAO.setDATA_HEADER_ID(dataHeaderId);
			dataHeadersDAO.setCOUNTRY_ID(1); //El pais es siempre Espana por defecto
			dataHeadersDAO.setCSP_ID(cspId);
			dataHeadersDAO.setWARRANT_ID(warrantId);
			dataHeadersDAO.setREQUEST_NUMBER(requestNumber);
			dataHeadersDAO.setTIMESTAMP(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));

			dataHeadersDAO.update(null, 0);

		}
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}

	/**
	 * Método para actualizar el data_header de una petición a través de un procedimiento almacenado.
	 * @param dataHeaderId
	 * @param cspId
	 * @param warrantId
	 * @param requestNumberToCheck
	 * @return
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws URISyntaxException
	 * @throws RdhiManagerException
	 * @throws Exception
	 */
public String updatetDataHeaderWithStoreProcedure(int dataHeaderId, int cspId, int warrantId, String requestNumberToCheck) throws FileNotFoundException, IOException, URISyntaxException, RdhiManagerException, Exception {
		
		String updatedRequestNumber;
		try 
		{  				
			//Hacemos un update del data header correspondiente.
			CustomDataHeadersDAO customdataHeadersDAO = new CustomDataHeadersDAO();
			customdataHeadersDAO.setDATA_HEADER_ID(dataHeaderId);
			customdataHeadersDAO.setCOUNTRY_ID(1); //El pais es siempre Espana por defecto
			customdataHeadersDAO.setCSP_ID(cspId);
			customdataHeadersDAO.setWARRANT_ID(warrantId);
			customdataHeadersDAO.setTIMESTAMP(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));

			updatedRequestNumber = customdataHeadersDAO.executeProcedureUpdateDataHeader(0, requestNumberToCheck);

		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return updatedRequestNumber;
	}
	
	public String loadBeforeRequestId(HttpServletRequest req) throws RdhiManagerException {
		
		int inicio;
		int limit;
		Vector beans = new Vector();
		int numReg = 0;
		String responseMgr = null;
		
		try 
		{
			inicio = Utiles.getParameterInt(req, "start", 0);
		
			limit = Utiles.getParameterInt(req, "limit", -1);
			String ordenacion = Utiles.getParameter(req, "sort");
			String tabla = Utiles.getParameter(req, "tabla");
			
			//Obtener las propiedades para ordenar
			JSONArray arrayFilters;
			arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
			JSONObject objFilter = arrayFilters.getJSONObject(0); 
	
			//ordenamos por tabla.columna y se pasa todo en el campor sort
			String sort = tabla+"."+String.valueOf(objFilter.get("property"));
			String dir = String.valueOf(objFilter.get("direction"));
	
			DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
			Vector filtros = cargarFiltrosRDHI(req, dataHeadersDAO.getTabla());
			
			//Solo cargamos las peticiones anteriores de tipo NEW_REQUEST
			filtros.add(new FiltroRDHI("WARRANT_ID","0",FiltroRDHI.NUMERIC,FiltroRDHI.DISTINTO));  //Con este filtro hacemos que solo nos aparezcan peticiones enviadas, y no cancel_requests
		
			beans = dataHeadersDAO.getBeans(0, inicio, limit-1, filtros,sort, dir);

			//Seteamos la query select a vacio y usamos una query diferente para recuperar el número de registros
			dataHeadersDAO.setSelect("");
			numReg = dataHeadersDAO.getNumRegistros(0, filtros);
			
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
	 * Método para validar que el código que pasamos se corresponde con un registro de la base de datos.
	 * 
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public int ValidateBeforeRequestId (HttpServletRequest req) throws RdhiManagerException {
		
		int existeRegistro =0;
		try 
		{

			//Obtenemos el valor del campo 
			String codigoRequestValidar = Utiles.getParameter(req, "bRequest_id");
			
			CustomDataHeadersDAO customDataHeaderDAO = new CustomDataHeadersDAO();
			
			String queryDH = customDataHeaderDAO.getSelectFromReqNumber(codigoRequestValidar);
			//Ejecutamos la query generada.
			customDataHeaderDAO.getBean(null, queryDH, 0);
			
			//Validamos si existe el registro o no y actualizams la variable usada como flag.
			if (customDataHeaderDAO != null && customDataHeaderDAO.getDATA_HEADER_ID() != 0){
				existeRegistro = 1;
			}
				
		} 
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return existeRegistro;		
	}
	
	/**
	 * Metodo para obtener el DATA_HEADER a partir del request number
	 * 
	 * @param reqNum
	 * @return
	 * @throws RdhiManagerException
	 */
	public CustomDataHeadersDAO getDataHeaderByReqNum (String reqNum) throws RdhiManagerException
	{	
		try 
		{
			CustomDataHeadersDAO dhDAO = new CustomDataHeadersDAO();
			
			String queryDH = dhDAO.getSelectFromReqNumber(reqNum);
			dhDAO.getBean(null, queryDH, 0);
			
			return dhDAO;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

	}
	
	/**
	 * Metodo para obtener el DATA_HEADER a partir del request number para las peticiones de Cancel y GetStatus
	 * Se diferencia de las solicitudes porque se pueden hacer varias solicitudes de cancel o getStatus para la misma peticion (mismo requestNumber)
	 * 
	 * @param reqNum
	 * @param timeStamp Fecha en la que se realizo la peticion
	 * @return
	 * @throws RdhiManagerException
	 */
	public CustomDataHeadersDAO getDataHeaderForOtherRequestsByReqNum (String reqNum, String timeStamp) throws RdhiManagerException
	{	
		try 
		{
			CustomDataHeadersDAO dhDAO = new CustomDataHeadersDAO();
			
			String queryDH = dhDAO.getSelectForOtherRequestsFromReqNumber(reqNum, timeStamp);
			dhDAO.getBean(null, queryDH, 0);
			
			return dhDAO;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

	}
	
	/**
	 * Metodo para obtener el DATA_HEADER a partir del request number para las peticiones de Cancel y GetStatus
	 * Se diferencia de las solicitudes porque se pueden hacer varias solicitudes de cancel o getStatus para la misma peticion (mismo requestNumber)
	 * 
	 * @param reqNum
	 * @return
	 * @throws RdhiManagerException
	 */
	public CustomDataHeadersDAO getDataHeaderForOtherRequestsByReqNum (String reqNum) throws RdhiManagerException
	{	
		try 
		{
			CustomDataHeadersDAO dhDAO = new CustomDataHeadersDAO();
			
			//Obtenemos la query ordenada por PK descendente para solo quedarnos con el primero en el metodo getBean
			String queryDH = dhDAO.getSelectForOtherRequestsFromReqNumber(reqNum);
			dhDAO.getBean(null, queryDH, 0);
			
			return dhDAO;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

	}
	
	/**
	 * Metodo que devuelve el IdNum de la ultima peticion insertada en Base de Datos
	 * @return
	 * @throws RdhiManagerException
	 */
	public int obtainNextValIdNum() throws RdhiManagerException {
		
			long lastOne = 0;
			ResultSet rs = null;
			Connection con = null;
			PreparedStatement pst = null;
	        BDproxyRDHI BDP = new BDproxyRDHI();
			try {
				con = BDP.getConnection(0);
				pst = con.prepareStatement("SELECT SENT_REQUESTS_SEQ.nextval from dual");
				synchronized( this ) {
					   rs = pst.executeQuery();
					   if(rs.next()){
					     lastOne = rs.getLong(1);
					     //Controlamos el limite de la secuencia para no superarlo
					     //Si se modifica el valor maximo de la secuencia WARRANTS_SEQ hay que modificarlo aqui tambien
					     if (lastOne > 999999)
					    	 lastOne = 1;
						}else {
							new Log4jGenerator().infoErrorLog("Excepcion en clase WarrantsMgr: No se puede recoger el valor de WARRANTS_SEQ");
							throw new RdhiManagerException("Excepcion en clase WarrantsMgr: No se puede recoger el valor de WARRANTS_SEQ");
						}	
				}
			} catch (SQLException e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
			}
			catch (Exception e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());
			}finally {
				String exMsg = "";
				
				try { if (rs != null) rs.close(); } catch (Exception e) {
					errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
					exMsg=e.getMessage();
				}
	            try { if (pst != null) pst.close(); } catch (Exception e) {
	            	errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
	            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
	            }
	            try { if (con != null) con.close(); } catch (Exception e) {
	            	errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
	            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
	            }
	            
	            if(!exMsg.isEmpty()){
	            	throw new RdhiManagerException(exMsg);
	            }
			}
			return (int)lastOne;
		}
	
	
	/**
	 * Método que usaremos para devolver el idNumCorrespondiente al ultimo grupo de RequestNumber insertado en BBDD
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getNexIdNum(String organizacion, String cspAlias, String requestType, String year) throws RdhiManagerException{
		
		Vector<DataHeadersBean> vectBeans = new Vector<DataHeadersBean>();
		String cadenaLike;
		String query;
		String nextIdNum = "";
		try {
			
			CustomDataHeadersDAO custDataHeaderDao = new CustomDataHeadersDAO();
			DataHeadersBean dataHeadBean = new DataHeadersBean();
			//Cadena que utilizaremos para formar la query que buscará los request number similares salvo en el idNum.
			cadenaLike = "'"+organizacion+"_"+cspAlias+"_"+"R"+requestType+"_%%_"+year+"'";
			
			query = custDataHeaderDao.getSelectFroReqNumberWithoutIdNum(cadenaLike);
			
			vectBeans = custDataHeaderDao.getVectorBeans(query, 0);
			
			if(null!=vectBeans && !vectBeans.isEmpty()){
				/*Cogemos el registro de la primera posición, ya que los datos existentes vienen por orden descendente 
				que será el que mayor reqNumber tenga.*/
				dataHeadBean = vectBeans.get(0);
				String[] reqNumberStr = dataHeadBean.getREQUEST_NUMBER().split("_");
				Integer idNum = Integer.parseInt(reqNumberStr[3]);				
				idNum++;
				nextIdNum = StringUtils.leftPad(idNum.toString() , 6, '0');
			}else{
				nextIdNum = "000001";
			}
			
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return nextIdNum;
	}
	
	/**
	 * Método que devolvera la cadena request_number y en lugar de idNum se usará '%%' para pasarlo como parametro al procedure encargado de
	 * generar el request number
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getLastRequestNumber(String organizacion, String cspAlias, String requestType, String year) throws RdhiManagerException{
		
		String lastRequestNumCheck = "";
		try {
			
			//Cadena que utilizaremos para formar la query que buscará los request number similares salvo en el idNum.
			lastRequestNumCheck = organizacion+"_"+cspAlias+"_"+"R"+requestType+"_%%_"+year;
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return lastRequestNumCheck;
	}
	
	
	/**
	 * Metodo que devuelve el CSP_ID de una peticion de HIA a partir de su REQUEST_PK_ID
	 * 
	 * @param requestPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getCspIdFromRequestPkId(int requestPkId) throws RdhiManagerException{
		DataHeadersBean dataHeaderBean = new DataHeadersBean();
		CustomDataHeadersDAO customDataHeaderDao = new CustomDataHeadersDAO();
		DataHeadersDAO dataHeaderDao = new DataHeadersDAO();
		int cspId = -1;
		
		try {		
			String select = customDataHeaderDao.getSelectDataHeaderFromRequestPkId(requestPkId);
			dataHeaderBean = (DataHeadersBean)dataHeaderDao.getBeanObject(select, 0);
			cspId = dataHeaderBean.getCSP_ID();
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} 
		
		return cspId;
	}
	
}