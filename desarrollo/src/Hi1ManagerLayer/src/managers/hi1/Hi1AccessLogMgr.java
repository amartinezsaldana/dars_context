package managers.hi1;

import hibernateDaos.AccessLogDAO;

import java.util.Date;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;

public class Hi1AccessLogMgr extends AbstractMgr {

	/**
	 * Método en el que se inserta en la base de datos la nueva conexión de usuario
	 * @param silcUserId
	 * @param remoteHost
	 * @throws RdhiManagerException
	 */
	
	public void insertAccessLog(int silcUserId, String remoteHost) throws RdhiManagerException
	{
		try
		{
			//Insertamos nuevo registro en la tabla access_log
			AccessLogDAO al = new AccessLogDAO(0,silcUserId, remoteHost,new Date());
			Constants.ACCESS_ID = al.insert(null,0);
		}
		catch(RdhiDAOException e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

}
