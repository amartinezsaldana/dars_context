package customDaos;

import hibernateDaos.HiIntegrationStatesDAO;
import utilities.Utiles;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomHiIntegrationStatesDAO extends HiIntegrationStatesDAO {
	public static final String TABLA = "HI_INTEGRATION_STATES";
	public static final String ALIAS = "hi_integration_states";
	
	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelectFileName() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INTEGRATION_STATE_FILENAME='" + this.getINTEGRATION_STATE_FILENAME()
				+ "'";
		return select;
	}
	
	/**
	 * Obtiene un ResponseDAO a partir de su Filename.
	 */
	public HiIntegrationStatesDAO getElementByFilename(String filename) throws RdhiManagerException {
		try 
		{
			HiIntegrationStatesDAO hiIntegrationStatesDAO = new HiIntegrationStatesDAO();
			//responsesApiDAO.setRESPONSE_FILENAME(filename);
			this.setINTEGRATION_STATE_FILENAME(filename);
			//Obtenemos la query ordenada por PK descendente para solo quedarnos con el primero en el metodo getBean
			String query = this.getSelectFileName();
			
			hiIntegrationStatesDAO.getBean(null, query, 0);
			
			return hiIntegrationStatesDAO;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
