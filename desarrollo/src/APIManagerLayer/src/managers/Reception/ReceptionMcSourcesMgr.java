package managers.Reception;

import hibernateBeans.ReceptionMcSourcesBean;
import hibernateDaos.ReceptionMcSourcesDAO;

import java.util.Vector;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class ReceptionMcSourcesMgr extends AbstractMgr {

	public Vector<ReceptionMcSourcesBean> loadReceptionMcSources() throws RdhiManagerException{
		Vector<ReceptionMcSourcesBean> recMcList = new Vector<ReceptionMcSourcesBean>();
		
		ReceptionMcSourcesDAO receptionMcSourcesDAO = new ReceptionMcSourcesDAO();
	
		try {
			recMcList = receptionMcSourcesDAO.getBeans(0);
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return recMcList;
	}
}
