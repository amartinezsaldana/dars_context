package managers;

import java.util.ArrayList;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomHi1InputFields;
import customDaos.CustomHi1RequestAbstractDAO;
import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomWarrantsAbstractDAO;
import customDaos.CustomWarrantsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateBeans.Hi1RequestsBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.WarrantsDAO;
import net.sf.json.JSONObject;
import utilities.Log4jGenerator;
import utilities.Log4jGeneratorError;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class RollbackMgr extends AbstractMgr {
	public static Log4jGenerator log = new Log4jGenerator();
	public static Log4jGeneratorError logError = new Log4jGeneratorError();
	
	/**
	 * Metodo para eliminar una peticion identificada por el Hi1_REQUEST_PK_ID de la base de datos
	 * 
	 * @param Hi1_REQUEST_PK_ID
	 */
	public void deleteHi1RequestFromWarrantPkId(int warrantPkId) throws RdhiManagerException
	{
		
		try 
		{		
			CustomHi1RequestsDAO custHi1RequestsDAO = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			String updateQuery = custHi1RequestsDAO.getDeleteByWarrantPkId(warrantPkId);
			hi1RequestsDAO.getBeanObject(updateQuery, 0);
			
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Metodo para eliminar una peticion identificada por el Hi1_REQUEST_PK_ID de la base de datos
	 * 
	 * @param Hi1_REQUEST_PK_ID
	 */
	public void deleteHi1RequestFromWarrantPkIdAPI(int warrantPkId) throws RdhiManagerException
	{
		
		try 
		{		
			CustomHi1RequestsDAO custHi1RequestsDAO = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			String updateQuery = custHi1RequestsDAO.getDeleteRootIdByWarrantPkId(warrantPkId);
			hi1RequestsDAO.getBeanObject(updateQuery, 0);
			
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Mï¿½todo que devuelve los LIID de las peticiones que van a borrarse por warrantPkId
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	@SuppressWarnings("unchecked")
	public String getHi1FromDeletedWarrantPkId(int warrantPkId) throws RdhiManagerException
	{
		
		try 
		{		
			CustomHi1RequestsDAO custHi1RequestsDAO = new CustomHi1RequestsDAO();
			Vector<Hi1RequestsBean> vectBeans = new Vector<Hi1RequestsBean>();
			Hi1RequestsDAO hi1RequestsDAO = new Hi1RequestsDAO();
			String query = custHi1RequestsDAO.getSelectByWarrantPkId(warrantPkId);
			vectBeans = hi1RequestsDAO.getVectorBeans(query, 0);
			
			JSONObject json = new JSONObject();
			ArrayList<String> requestLIIDList = new ArrayList<String>();
			for(Hi1RequestsBean hi1Bean : vectBeans ){
				requestLIIDList.add(hi1Bean.getLIID());
			}
			json.put("LIID_list", requestLIIDList);
			
			return json.toString();
		} 
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(NullPointerException e){
			Utiles.logError.errorLog(this.getClass(), "Error al actualizar el estado de las peticiones.", e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}
	
	/**
	 * Mï¿½todo para borrar el Mandamiento (rollback)
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deleteWarrantFromRollback (HttpServletRequest req) throws RdhiManagerException{
		
		try {
			
			int warrantId = Utiles.getParameterInt(req, "warrantId");
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.delete(null, 0);
				
			
		} catch(Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		
		}
	}
	/**
	 * Mï¿½todo para borrar el Mandamiento (rollback)
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deleteWarrantFromRollbackAPI (HttpServletRequest req) throws RdhiManagerException{
		
		try {
			
			int warrantId = Utiles.getParameterInt(req, "warrantId");
			
			CustomWarrantsDAO customWarrantDao = new CustomWarrantsDAO();
			
			String queryDelete = customWarrantDao.getRollbackWarrantRootIdQuery(warrantId);
			customWarrantDao.getBeanObject(queryDelete, 0);
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.delete(null, 0);
				
			
		} catch(Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		
		}
	}
	/**
	 * Metodo para borrar los datos aportados de las peticiones de un mandamiento
	 * @param warrantPkId
	 * @throws RdhiManagerException
	 */
	public void deleteHi1InputFields(int warrantPkId) throws RdhiManagerException{
		try {

			CustomHi1InputFields chif = new CustomHi1InputFields();
			chif.setWarrantPkId(warrantPkId);
			String queryTelephony = chif.getDeleteTelephonyByWarrantPkId();
			String queryInputValues = chif.getDeleteValuesByWarrantPkId();


			chif.executeDeleteDDBB(queryTelephony);
			chif.executeDeleteDDBB(queryInputValues);

		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * MÃ©todo para borrar una lista de peticiones de la BBDD
	 * @param hi1ReqList
	 * @throws RdhiManagerException
	 */
	public void deleteHi1RequestList(String[] hi1ReqList) throws RdhiManagerException{
		
		try {
			CustomHi1RequestAbstractDAO hi1CustomDao = new CustomHi1RequestAbstractDAO();
			//formateamos la lista para pasarla como cadena
			String pkIdList = formatListToInSQLString(hi1ReqList);
			String deleteQuery = hi1CustomDao.getDeleteHi1ReqList(pkIdList);
			
			hi1CustomDao.executeDeleteDDBB(deleteQuery);
				
			} catch (RdhiDAOException e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			} catch (Exception e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			}
	}
	
	/**
	 * Funcion para borrar las peticiones hijas de una peticion y dejar su estado como pendiente de confirmar
	 * @param hi1ReqList
	 * @throws RdhiManagerException
	 */
	public void deleteHi1RequestChilds(String[] hi1ReqList) throws RdhiManagerException{
		
		try {
			
			CustomHi1RequestAbstractDAO hi1CustomDao = new CustomHi1RequestAbstractDAO();
			//formateamos la lista para pasarla como cadena
			String pkIdList = formatListToInSQLString(hi1ReqList);
			String deleteQuery = hi1CustomDao.getDeleteChildsHi1ReqList(pkIdList);
			
			hi1CustomDao.executeDeleteDDBB(deleteQuery);
			
			} catch (RdhiDAOException e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			} catch (Exception e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			}
	}
	
	/**
	 * Método para realizar el borrado de peticiones hijas y mandamientos hijos tras un error, de aquellas peticiones que no se hayan procesado.
	 * @param hi1ReqList
	 * @throws RdhiManagerException
	 */
	public void rollbackChilds(String[] hi1ReqList) throws RdhiManagerException{
		
		try {
			
			CustomWarrantsAbstractDAO abWarrantDao = new CustomWarrantsAbstractDAO();
			String pkIdList = formatListToInSQLString(hi1ReqList);
			String warrantDeleteChildQuery = abWarrantDao.getDeleteWarrantChildsRollback(pkIdList);

			//Borramos los mandamientos hijos
			abWarrantDao.executeDeleteDDBB(warrantDeleteChildQuery);
			//Borramos las peticiones hijas
			deleteHi1RequestChilds(hi1ReqList);			
			//Actualizamos las peticiones para dejarlas como pendientes de confirmar y con process state = 0
			restoreAPIRootRequest(hi1ReqList);
			
			} catch (RdhiDAOException e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			} catch (Exception e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			}
	}
	
	/**
	 * Método para restaurar los valores por defecto de una lista de peticiones tras producirse un error al generar sus hijas.
	 */
	public void restoreAPIRootRequest(String[] hi1ReqList) throws RdhiManagerException{
	try {
			
			CustomHi1RequestAbstractDAO hi1CustomDao = new CustomHi1RequestAbstractDAO();
			//formateamos la lista para pasarla como cadena
			String pkIdList = formatListToInSQLString(hi1ReqList);
			String updateQ = hi1CustomDao.updateQuery(pkIdList);
			
			hi1CustomDao.executeUpdateDDBB(updateQ);
			
			} catch (RdhiDAOException e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			} catch (Exception e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			}
	}
	
	/**
	 * Devolvemos una cadena formateada para usar dentro de un sql in
	 * @param arrlist
	 * @return
	 */
	private String formatListToInSQLString(String[] arrlist) {
		StringBuilder builder = new StringBuilder();
		for(String s : arrlist) {
		    builder.append(s);
		}
		String str = builder.toString();
		
		return str;
	}
}
