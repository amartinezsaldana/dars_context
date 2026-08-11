package managers;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

import hibernateBeans.AdminCommentsHistoryBean;
import hibernateDaos.AdminCommentsHistoryDAO;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class AdminCommentsHistoryMgr extends AbstractMgr {

	/**
	 * Método que usaremos para insertar un registro en el histórico de comentarios al administrador.
	 * @param adminCommentHistory
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiDAOException
	 */
	public int insertHistoryRecord(AdminCommentsHistoryBean adminCommentHistory) throws RdhiManagerException, RdhiDAOException{
		int recordId = 0;
		AdminCommentsHistoryDAO commentToAdminDao = new AdminCommentsHistoryDAO();
		try{
			//Añadimos al registro la fecha actual.
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Calendar calSysDate = Calendar.getInstance();
			String sysDate = dateFormat.format(calSysDate.getTime());
			
			String sysDateFormated = Utiles.formatStringtoGeneralizedTimeRDHI(sysDate);
			adminCommentHistory.setCREATION_DATE(sysDateFormated);
			
			commentToAdminDao.beanToODB(adminCommentHistory);
			recordId = commentToAdminDao.insert(null, 0);
			
		}catch (RdhiException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
			
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		
		return recordId;
	}
}
