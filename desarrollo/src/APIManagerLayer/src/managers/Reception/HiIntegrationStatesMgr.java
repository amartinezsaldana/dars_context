package managers.Reception;

import hibernateDaos.HiIntegrationStatesDAO;

import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import customDaos.CustomHiIntegrationStatesDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class HiIntegrationStatesMgr extends AbstractMgr {
	/**
	 * Metodo que actualiza la columna de la respuesta que almacenan el path.
	 * @throws RdhiManagerException 
	 */
	public void updateFilePath(String srcPath, String filePath) throws RdhiManagerException {
		try {
			//Tomamos el nombre de fichero
			String fileName = FilenameUtils.getName(srcPath);

			//Obtenemos el ResponseDAO
			CustomHiIntegrationStatesDAO customHiIntegrationStatesDAO = new CustomHiIntegrationStatesDAO();
			HiIntegrationStatesDAO hiIntegrationStatesDAO = customHiIntegrationStatesDAO.getElementByFilename(fileName);
			
			hiIntegrationStatesDAO.setINTEGRATION_FILE_PATH(filePath);
			
			hiIntegrationStatesDAO.update(null,0);
			
		}catch(RdhiManagerException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw e;
		} catch (RdhiDAOException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
