package managers.Reception.WithControl;

import customDaos.WithControl.CustomGeneratedErrorsDAO;
import exceptions.RdhiDAOException;
import utilities.manager.AbstractMgr;

public class GeneratedErrorsWithControlMgr extends AbstractMgr{
	/**
	 * Metodo encargado de insertar en Base de Datos el error que hemos generado.
	 * @param info
	 * @param contactInfo
	 * @param errorTypeId
	 * @param fileName
	 * @param responseId
	 * @throws Exception 
	 */
	public void insertErrorInDatabase(String info , String contactInfo, int errorTypeId, String fileName, int responseId) throws Exception {
		try {
			CustomGeneratedErrorsDAO customGeneratedErrorsDAO = new CustomGeneratedErrorsDAO();
			//Si la informacion es superior a 255 lo recortamos.
			if(info != null && info.length() > 255) {
				info = info.substring(0, 254);
			}
			customGeneratedErrorsDAO.insertGeneratedError(info, contactInfo, errorTypeId, fileName, responseId);
		} catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
}