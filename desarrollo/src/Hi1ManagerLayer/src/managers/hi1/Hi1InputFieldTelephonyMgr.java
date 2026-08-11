package managers.hi1;

import hibernateDaos.Hi1InputFieldTelephonyDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.manager.AbstractMgr;

public class Hi1InputFieldTelephonyMgr extends AbstractMgr {
	
	/**
	 * Insertamos el INPUT_FIELD de tipo telefonia. Puede ser FIJO o MOVIL
	 * @param hi1RequestTypeId
	 * @param inputFieldValue
	 * @return
	 */
	public int insertInputFieldTelephony(int countryId, String inputFieldValue, int interceptionCriteriaId) throws RdhiManagerException, RdhiDAOException {
		
		int inputFieldId = 0;
		
		try {
			
			Hi1InputFieldTelephonyDAO hi1InpFieldTelephony = new Hi1InputFieldTelephonyDAO(0, countryId, inputFieldValue, interceptionCriteriaId);
			inputFieldId = hi1InpFieldTelephony.insert(null, 0);
			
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
