package managers;

import hibernateDaos.AccessLogDAO;

import java.util.Date;

import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class AccessLogMgr extends AbstractMgr {
	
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
