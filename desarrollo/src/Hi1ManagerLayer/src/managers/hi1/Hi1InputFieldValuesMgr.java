package managers.hi1;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateDaos.Hi1InputFieldValuesDAO;
import utilities.manager.AbstractMgr;

public class Hi1InputFieldValuesMgr extends AbstractMgr {
	
	/**
	 * Insertamos el INPUT_FIELD del cualquier tipo. Nos da igual
	 * @param hi1RequestTypeId
	 * @param inputFieldValue
	 * @return
	 */
	public int insertInputFieldValues(String inputFieldValue, int interceptionCriteriaId) throws RdhiManagerException, RdhiDAOException {
		
		int inputFieldId = 0;
		
		try {
			
			Hi1InputFieldValuesDAO hi1InputFieldValuesDAO = new Hi1InputFieldValuesDAO(0, inputFieldValue, interceptionCriteriaId);
			inputFieldId = hi1InputFieldValuesDAO.insert(null, 0);
			
		}
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiDAOException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
		return inputFieldId;
		
	}
	
}
