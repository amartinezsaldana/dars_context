package managers.lock;

import hibernateDAOs.IncidencesDAO;

import javax.servlet.http.HttpServletRequest;

import customDAOs.CustomIncDAO;

import exceptions.RdhiManagerException;
import utilities.Utiles;
import utilities.constants.SgiConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase utilizada para la gestion del manejo de bloqueos de incidencias.
 * @author DARS
 *
 */
public class SgiLockControlMgr extends AbstractMgr {
	/**
	 * Método que en funcion del module_id gestiona el editing user de la tabla correspondiente.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 * @throws Exception
	 */
	public String LockIncEditUser(HttpServletRequest req) throws RdhiManagerException, Exception{

		String editingUserName="";
		String userCode;
		int incPkId=0;
		try{
			incPkId = Utiles.getParameterInt(req, "inc_pk_id", 0);
			userCode = Utiles.getParameter(req, "connected_user", "");
			IncidencesDAO incDao = new IncidencesDAO();			

			incDao.setINC_PK_ID(incPkId);
			incDao.setEDITING_USER_CODE(userCode);
			
			editingUserName = (String) incDao.executeProcedure(SgiConstants.PROCEDURE_CHECK_EDIT_USER, editingUserName);

			return editingUserName;

		}catch(RdhiManagerException mgrEx){
			errorLog(mgrEx.getMessage(), mgrEx);
			throw new RdhiManagerException(mgrEx.getMessage());
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Metodo para desbloquear una incidencia bloqueada por un usuario.
	 * @param req
	 * @throws RdhiManagerException
	 * @throws Exception
	 */
	public void ReleaseIncLockEditUser(HttpServletRequest req) throws RdhiManagerException, Exception{
		String userCode;
		int incPkId=0;
		try{
			incPkId = Utiles.getParameterInt(req, "inc_pk_id", 0);
			userCode = Utiles.getParameter(req, "connected_user", "");

			if(incPkId !=0){
				CustomIncDAO custmIncDao = new CustomIncDAO();
				custmIncDao.setINC_PK_ID(incPkId);
				custmIncDao.setEDITING_USER_CODE(userCode);

				String updateQuery = custmIncDao.getReleaseEditUserQuery();
				custmIncDao.executeUpdateDDBB(updateQuery);
			}
		}catch(RdhiManagerException mgrEx){
			errorLog(mgrEx.getMessage(), mgrEx);
			throw new RdhiManagerException(mgrEx.getMessage());
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
