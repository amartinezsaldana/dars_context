package managers;

import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateRspWithControlDaos.WarrantsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomWarrantsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class WarrantsMgrForAD extends AbstractMgr {

	public String loadWarrants(HttpServletRequest req) throws RdhiManagerException{
		String responseMgr = null;
		Vector beans = new Vector();
		
		try {
			infoLog("Cargando mandamientos de la diligencia previa seleccionada");
			
			CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customWarrantsDAO.getTabla());
			//Vector<FiltroRDHI> filtrosHi1 = cargarFiltrosRDHI(req, customWarrantsDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			//Obtenemos el codigo de la diligencia previa a expandir
			String diligPrevId = Utiles.getParameter(req, "nodeId", "0");
			
			FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".DILIG_PREV_ID", diligPrevId, FiltroRDHI.NUMERIC, FiltroRDHI.IGUAL, WarrantsDAO.TABLA);
			filtros.add(f);

			f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);

			//Se pasa el grupo que se va a expandir
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
			String query = customWarrantsDAO.getSelectFromDiligPrevIdForAvailablesTree(filtros);
			
			Utiles.log.infoLog("getSelectFromDiligPrevIdForAvailablesTree(): "+query);
			
			beans = customWarrantsDAO.getVectorBeans(query, 0);
			
			//f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+DiligenciasPreviasDAO.ALIAS+".DILIG_PREV_NAME,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, Hi1RequestsDAO.TABLA);
			//filtrosHi1.add(f);
			
			/*query = customWarrantsDAO.getIlcSelectFromDiligPrevIdForAvailablesTree(filtrosHi1);
			Utiles.log.infoLog("getIlcSelectFromDiligPrevIdForAvailablesTree(): "+query);
			beans.addAll(customWarrantsDAO.getSetBeans(query, 0));*/
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			infoLog("Mandamientos cargados correctamente.");
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
	
	public String loadWarrantsWithPermissions(HttpServletRequest req, String userName) throws RdhiManagerException{
		String responseMgr = null;
		Vector beans = new Vector();
		
		try {
			infoLog("Cargando mandamientos de la diligencia previa seleccionada");
			
			CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customWarrantsDAO.getTabla());
			
			String filtro = Utiles.getParameter(req, "filterParam", "");
			//Obtenemos el codigo de la diligencia previa a expandir
			String diligPrevId = Utiles.getParameter(req, "nodeId", "0");
			
			FiltroRDHI f = new FiltroRDHI(WarrantsDAO.ALIAS+".DILIG_PREV_ID", diligPrevId, FiltroRDHI.NUMERIC, FiltroRDHI.IGUAL, WarrantsDAO.TABLA);
			filtros.add(f);

			f = new FiltroRDHI(WarrantsDAO.ALIAS+".WARRANT_ID_XML,"+SentRequestsDAO.ALIAS+".REQUEST_NUMBER,"+Hi1RequestsDAO.ALIAS+".LIID", filtro, FiltroRDHI.LIST1N, FiltroRDHI.LIKE, SentRequestsDAO.TABLA);
			filtros.add(f);

			//Se pasa el grupo que se va a expandir
//			UsersBean connectedUser = UserSessionMgr.getUserBean(req);
			String query = customWarrantsDAO.getSelectFromDiligPrevIdForAvailablesTreeWithPermissions(userName, filtros);
			
			Utiles.log.infoLog("getSelectFromDiligPrevIdForAvailablesTreeWithPermissions(): "+query);
			
			beans = customWarrantsDAO.getVectorBeans(query, 0);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,beans.size());
			infoLog("Mandamientos cargados correctamente.");
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
}
