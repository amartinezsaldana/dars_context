package managers;

import utilities.Utiles;
import customDaos.WithControl.CustomDwmsLegalEvidencesDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class DwmsLegalEvidencesMgr {
	/**
	 * Metodo para cambiar el estado de una LE.
	 * @param leDao
	 * @param state
	 * @throws RdhiManagerException 
	 * @throws RdhiDAOException
	 */
	public void changeLegalEvidenceState(CustomDwmsLegalEvidencesDAO leDao,int state) throws RdhiManagerException  {
		if(leDao != null) {
			try {
				Utiles.log.infoLog("Cambio de la peticion al estado " + state);
				leDao.setLE_STATE_ID(state);
				leDao.update(null,0);
			}catch(RdhiDAOException e) {
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			}
		}
	}
	public void updateLE_FILE_PATH(CustomDwmsLegalEvidencesDAO leDao, String path) throws RdhiManagerException {
		
		try {
			leDao.setLE_FILE_PATH(path);
			leDao.update(null,0);
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
