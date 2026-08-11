package customDaos.WithControl;

import hibernateRspWithControlDaos.ReceivedErrorsDAO;

import java.util.Date;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomReceivedErrorsDAO extends ReceivedErrorsDAO{
	/**
	 * Metodo que permite la insercion en BBDD de los errores recibidos.
	 * @param RECEIVED_ERROR_CONTACT_INFO
	 * @param RECEIVED_ERROR_FILENAME
	 * @param RECEIVED_ERROR_INFORMATION
	 * @param RECEIVED_ERROR_TYPE_ID
	 * @throws RdhiManagerException
	 */
	public void insertNewResponseID(String RECEIVED_ERROR_CONTACT_INFO,String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_INFORMATION, int RECEIVED_ERROR_TYPE_ID , int responseId) throws RdhiManagerException {
		ReceivedErrorsDAO receivedErrorsDAO = new ReceivedErrorsDAO();
		receivedErrorsDAO.setRESPONSE_ID(responseId);
		receivedErrorsDAO.setRECEIVED_ERROR_CONTACT_INFO(RECEIVED_ERROR_CONTACT_INFO);
		receivedErrorsDAO.setRECEIVED_ERROR_ERROR_DATE(Utiles.formatDatetoGeneralizedTimeRDHI(new Date()));
		receivedErrorsDAO.setRECEIVED_ERROR_FILENAME(RECEIVED_ERROR_FILENAME);
		receivedErrorsDAO.setRECEIVED_ERROR_INFORMATION(RECEIVED_ERROR_INFORMATION);
		receivedErrorsDAO.setRECEIVED_ERROR_TYPE_ID(RECEIVED_ERROR_TYPE_ID);
		
		try {
			receivedErrorsDAO.insert(null,0);
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
