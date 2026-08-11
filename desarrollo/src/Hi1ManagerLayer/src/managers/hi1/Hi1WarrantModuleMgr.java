package managers.hi1;

import hibernateBeans.WarrantsBean;
import hibernateDaos.WarrantsDAO;

import customBeans.CustomWarrantsCountBean;
import customDaos.CustomWarrantsCountDAO;
import customDaos.CustomWarrantsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;

public class Hi1WarrantModuleMgr extends AbstractMgr {
	
	/**
	 * Método que verifica si el Mandamiento Judicial contiene peticiones por confirmar aún, 
	 * Actualizar o no el estado del Mandamiento
	 * @param warrantId
	 * @throws RdhiManagerException
	 */
	public void updateWarrantStateFromRequestsConfirmed(String warrantIdXml) throws RdhiManagerException {
		
		int count_hia = 0;
		int count_hi1 = 0;
		
		try {
			
			WarrantsDAO warrantsDao = new WarrantsDAO();
			CustomWarrantsDAO customWarrantsDAO = new CustomWarrantsDAO();
			String query00 = customWarrantsDAO.getWarrantPkIdfromWarrantIdXml(warrantIdXml);
			WarrantsBean beans = (WarrantsBean) warrantsDao.getBeanObject(query00, 0);
			
			count_hia = this.getHiASinConfirmarFromWarrants(beans.getWARRANT_PK_ID());
			count_hi1 = this.getHi1SinConfirmarFromWarrants(beans.getWARRANT_PK_ID());
			
			/*Hacmeos la comprobacion y actualizamos*/
			if (count_hia == 0){	//No hay peticiones HIA por confirmar
				if (count_hi1 == 0){
					WarrantsDAO warrDao = new WarrantsDAO();
					warrDao.setWARRANT_PK_ID(beans.getWARRANT_PK_ID());
					warrDao.select(null, 0);
					
					warrDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_TRAMITADO);
					warrDao.update(null, 0);
				} else {
					return;
				}
			} else {
				return;
			}
			
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
	}
	
	/**
	 * Método para actualizar el estadod el mandamiento al cerrar peticiones.
	 * @param warrantPkId
	 * @throws RdhiManagerException
	 */
	public void updateWarrantFromRequestClosed(int warrantPkId) throws RdhiManagerException{
		try{

			//Cargamos los datos del mandamiento
			WarrantsDAO warrantDao = new WarrantsDAO();
			warrantDao.setWARRANT_PK_ID(warrantPkId);
			warrantDao.select(null,0);
			//Llamamos al método que actualizará el mandamiento si fuese necesario.
			updateWarrantStateFromRequestsConfirmed(warrantDao.getWARRANT_ID_XML());
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que actualiza la columna WARRANT_REQUEST_TYPE_ID del Mandamiento Judicial despues de eliminar una peticion
	 * @param warrantPkId
	 * @throws RdhiManagerException
	 */
	public void updateWarrantRequestTypeId(int warrantPkId) throws RdhiManagerException {
		
		int count_hi1 = 0;
		int count_hia = 0;
		
		try {
			
			WarrantsDAO warrDao = new WarrantsDAO();
			warrDao.setWARRANT_PK_ID(warrantPkId);
			warrDao.select(null, 0);
			
			count_hia = this.getHiARequestsFromWarrants(warrantPkId);
			count_hi1 = this.getHi1RequestsFromWarrants(warrantPkId);
			
			if (warrDao.getWARRANT_REQUEST_TYPE_ID() == Constants.WARRANT_REQUEST_TYPE_CD){
				if (count_hia == 0){
					if (count_hi1 == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_NO_TIENE);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_ILC);
						warrDao.update(null, 0);
					}
				} else {
					if (count_hi1 == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD_ILC);
						warrDao.update(null, 0);
					}
				}
			} else if (warrDao.getWARRANT_REQUEST_TYPE_ID() == Constants.WARRANT_REQUEST_TYPE_CD_ILC){
				if (count_hia == 0){	//No hay peticiones HIA
					if (count_hi1 == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_NO_TIENE);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_ILC);
						warrDao.update(null, 0);
					}
				} else {		//Si hay peticiones HIA
					if (count_hi1 == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD_ILC);
						warrDao.update(null, 0);
					}
				}	
			} else if (warrDao.getWARRANT_REQUEST_TYPE_ID() == Constants.WARRANT_REQUEST_TYPE_ILC) {
				/*Si el Mandamiento Judicial ya no tiene peticiones*/
				if (count_hi1 == 0){
					if (count_hia == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_NO_TIENE);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD);
						warrDao.update(null, 0);
					}				
				} else {
					if (count_hia == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_ILC);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD_ILC);
						warrDao.update(null, 0);
					}
				}	
			} else if (warrDao.getWARRANT_REQUEST_TYPE_ID() == Constants.WARRANT_REQUEST_TYPE_NO_TIENE) {
				/*Si el Mandamiento Judicial ya no tiene peticiones*/
				if (count_hi1 == 0){
					if (count_hia == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_NO_TIENE);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD);
						warrDao.update(null, 0);
					}				
				} else {
					if (count_hia == 0){
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_ILC);
						warrDao.update(null, 0);
					} else {
						warrDao.setWARRANT_REQUEST_TYPE_ID(Constants.WARRANT_REQUEST_TYPE_CD_ILC);
						warrDao.update(null, 0);
					}
				}			
			}
		}
		catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	
	/**
	 * Método que actualiza la columna WARRANT_STATE del Mandamiento Judicial despues de eliminar una peticion
	 * @param warrantPkId
	 * @throws RdhiManagerException
	 */
	public void updateWarrantStateFromDelete(int warrantPkId) throws RdhiManagerException {
		
		int count_hi1 = 0;
		int count_hia = 0;
		
		try {
			
			WarrantsDAO warrDao = new WarrantsDAO();
			warrDao.setWARRANT_PK_ID(warrantPkId);
			warrDao.select(null, 0);
			
			count_hia  = this.getHiAPendientesFromWarrants(warrantPkId);
			count_hi1 = this.getHi1PendientesFromWarrants(warrantPkId);
			/*Obtenemos las peticiones pendientes totales*/
			int pendientes = count_hi1 + count_hia;
			
			if (warrDao.getWARRANT_STATE_ID() == Constants.WARRANT_STATE_PENDIENTE){	
				//Si no hay ninguna peticion pendiente
				if (pendientes == 0){
					warrDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_TRAMITADO);
					warrDao.update(null, 0);
				} 		
			} else if (warrDao.getWARRANT_STATE_ID() == Constants.WARRANT_STATE_PTE_POR_RECHAZO){
				int rech_hia = this.getHiARechazadasFromWarrants(warrantPkId);
				int rech_hi1 = this.getHi1RechazadasFromWarrants(warrantPkId);
				/*Obtenemos las peticiones pendientes totales*/
				int rechazadas = rech_hi1 + rech_hia;
				//Si no hay ninguna peticion rechazada mas
				if (rechazadas == 0){
					if (pendientes == 0){
						warrDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_TRAMITADO);
						warrDao.update(null, 0);
					} else if (pendientes != 0){
						warrDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_PENDIENTE);
						warrDao.update(null, 0);
					}
				}
				
			}
		}
		catch (RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	
	/**
	 * Método que devuelve las peticiones de HIA de un Mandamiento Judicial
	 **/
	public int getHiARequestsFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hia = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getRequestFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hia = bean.getCOUNT_HIA();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hia;
	}
	
	/**
	 * Método que devuelve las peticiones de HI1 de un Mandamiento Judicial
	 **/
	public int getHi1RequestsFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hi1 = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getRequestFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hi1 = bean.getCOUNT_HI1();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hi1;
	}
	
	/**
	 * Método que devuelve las peticiones de HIA de un Mandamiento Judicial
	 **/
	public int getHiAPendientesFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hia = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getPendientesFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hia = bean.getCOUNT_HIA();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hia;
	}
	
	/**
	 * Método que devuelve las peticiones de HI1 de un Mandamiento Judicial
	 **/
	public int getHi1PendientesFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hi1 = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getPendientesFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hi1 = bean.getCOUNT_HI1();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hi1;
	}
	
	/**
	 * Método que devuelve las peticiones de HIA RECHAZADAS de un Mandamiento Judicial
	 **/
	public int getHiARechazadasFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hia = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getRechazadasFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hia = bean.getCOUNT_HIA();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hia;
	}
	
	/**
	 * Método que devuelve las peticiones de HI1 RECHAZADAS de un Mandamiento Judicial
	 **/
	public int getHi1RechazadasFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hi1 = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getRechazadasFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hi1 = bean.getCOUNT_HI1();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hi1;
	}

	/**
	 * Método que devuelve las peticiones HIA que aun estan sin confirmar
	 **/
	public int getHiASinConfirmarFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hia = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getSinConfirmarFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hia = bean.getCOUNT_HIA();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hia;
	}
	
	/**
	 * Método que devuelve las peticiones de HI1 que aun estan sin confirmar
	 **/
	public int getHi1SinConfirmarFromWarrants(int warrantPkId) throws RdhiManagerException {
		
		int count_hi1 = 0;
		
		try {
			
			CustomWarrantsCountDAO customWarrCountDAO = new CustomWarrantsCountDAO();
			String query = customWarrCountDAO.getSinConfirmarFromWarrantPkId(warrantPkId);
			CustomWarrantsCountBean bean = (CustomWarrantsCountBean) customWarrCountDAO.getBeanObject(query, 0);
			
			count_hi1 = bean.getCOUNT_HI1();
		
		}
		catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return count_hi1;
	}
	
	/**
	 * Método para recuperar los datos del mandamiento.
	 * @param warrantPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public WarrantsDAO getWarrantData(int warrantPkId) throws RdhiManagerException{
		try{

			WarrantsDAO warrantDao = new WarrantsDAO();
			warrantDao.setWARRANT_PK_ID(warrantPkId);
			warrantDao.select(null, 0);
			
			return warrantDao;
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Metodo que actualiza el Mandamiento a Tramitado a partir de su pkId si todas las peticiones que contiene estan confirmadas
	 * 
	 * @param warrantPkId
	 * @throws Exception
	 */
	public void updateWarrantStateFromRequestsConfirmedByWarrantPkId(int warrantPkId) throws Exception {		
		int count_hia = 0;
		int count_hi1 = 0;
		
		try {
			
			WarrantsDAO warrantsDao = new WarrantsDAO();
			warrantsDao.setWARRANT_PK_ID(warrantPkId);
			warrantsDao.select(null, 0);
			
			count_hia = this.getHiASinConfirmarFromWarrants(warrantsDao.getWARRANT_PK_ID());
			count_hi1 = this.getHi1SinConfirmarFromWarrants(warrantsDao.getWARRANT_PK_ID());
			
			/*Hacmeos la comprobacion y actualizamos*/
			if (count_hia == 0){	//No hay peticiones HIA por confirmar
				if (count_hi1 == 0){
					WarrantsDAO warrDao = new WarrantsDAO();
					warrDao.setWARRANT_PK_ID(warrantsDao.getWARRANT_PK_ID());
					warrDao.select(null, 0);
					
					warrDao.setWARRANT_STATE_ID(Constants.WARRANT_STATE_TRAMITADO);
					warrDao.update(null, 0);
				} else {
					return;
				}
			} else {
				return;
			}
			
		}
		catch (Exception e) 
		{
			throw e;
		}	
	}
}
