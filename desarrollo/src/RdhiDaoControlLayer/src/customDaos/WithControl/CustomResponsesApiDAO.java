package customDaos.WithControl;

import hibernateRspWithControlDaos.ResponsesApiDAO;
import utilities.Utiles;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomResponsesApiDAO extends ResponsesApiDAO {
	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelectFileName() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_FILENAME='" + this.getRESPONSE_FILENAME()
				+ "'";
		return select;
	}
	
	/**
	 * Obtiene un ResponseDAO a partir de su Filename.
	 */
	public ResponsesApiDAO getElementByFilename(String filename) throws RdhiManagerException {
		try 
		{
			ResponsesApiDAO responsesApiDAO = new ResponsesApiDAO();
			//responsesApiDAO.setRESPONSE_FILENAME(filename);
			this.setRESPONSE_FILENAME(filename);
			//Obtenemos la query ordenada por PK descendente para solo quedarnos con el primero en el metodo getBean
			String query = this.getSelectFileName();
			
			responsesApiDAO.getBean(null, query, 0);
			
			return responsesApiDAO;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
