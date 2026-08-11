package customDaos.WithControl;

import exceptions.RdhiManagerException;
import hibernateDaos.InputFieldTypesDAO;


public class CustomInputFieldTypesDAO extends InputFieldTypesDAO {
	
	public CustomInputFieldTypesDAO() {
		
	}

	
	/**
	 * Método que devuelve IN_FIELD_TYPE_SHOW de la tabla INPUT_FIELD_TYPES filtrados por SERVICE_ID
	 * 
	 * @param alias
	 * @return
	 */
	
	public String getInputFieldTypesByServices(int service_id) throws RdhiManagerException {

		select = "SELECT DISTINCT INPUT_FIELD_TYPES.* FROM INPUT_FIELD_TYPES JOIN CATALOGUE_REQUESTS "
				+ "ON INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID "
				+ "WHERE CATALOGUE_REQUESTS.SERVICE_ID = " + service_id;
		return select;
	}
	
	
}
