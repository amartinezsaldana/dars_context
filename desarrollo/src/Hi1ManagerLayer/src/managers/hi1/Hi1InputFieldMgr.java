package managers.hi1;

import hibernateDaos.Hi1CatalogueRequestsDAO;
import hibernateDaos.Hi1InputFieldTelephonyDAO;
import hibernateDaos.Hi1InputFieldValuesDAO;
import hibernateDaos.Hi1RequestsDAO;
import exceptions.RdhiManagerException;
import utilities.constants.Hi1Constants;
import utilities.manager.AbstractMgr;

public class Hi1InputFieldMgr extends AbstractMgr {
	
	/**
	 * Metodo que actualiza o inserta un nuevo inputFieldId en BBDD cuando se edita una peticion de HI1
	 * 
	 * @param hi1ReqTypeId
	 * @param intCriteriaId
	 * @param countryId
	 * @param inputFieldValue
	 * @param oldHi1ReqTypeId
	 * @param hi1CatReqDao
	 * @param hi1ReqDao
	 * @return
	 * @throws RdhiManagerException
	 */
	public int updateInputFieldId(int hi1ReqTypeId, int intCriteriaId, int countryId, String inputFieldValue, int oldHi1ReqTypeId, Hi1CatalogueRequestsDAO hi1CatReqDao, Hi1RequestsDAO hi1ReqDao) throws RdhiManagerException {
		
		int inputFieldId = 0;
		
		try {
			/* Se comparan el INPUT_FIELD_TYPE_ID antiguo y el HI1_REQUEST_TYPE_ID nuevo
			 * En caso de que sean iguales se actualizara la tabla correspondiente con el valor de inputFieldValue
			 * En caso contrario se insertara en la tabla correspondiente un nuevo registro con el valor de inputFieldValue  
			*/			
			if(hi1ReqTypeId == oldHi1ReqTypeId) {
				if (intCriteriaId == Hi1Constants.INT_CRITERIA_FIJO || intCriteriaId == Hi1Constants.INT_CRITERIA_MOVIL) {
					Hi1InputFieldTelephonyDAO hi1TelephonyDao = new Hi1InputFieldTelephonyDAO();
					hi1TelephonyDao.setHI1_INPUT_FIELD_TELEPHONY_ID(hi1ReqDao.getINPUT_FIELD_ID());
					hi1TelephonyDao.select(null, 0);
					
					hi1TelephonyDao.setCOUNTRY_ID(countryId);
					hi1TelephonyDao.setINPUT_FIELD_TELEPHONY_VALUE(inputFieldValue);
					hi1TelephonyDao.update(null, 0);
				}else {
					Hi1InputFieldValuesDAO hi1InpFieldValuesDao = new Hi1InputFieldValuesDAO();
					hi1InpFieldValuesDao.setINPUT_FIELD_ID(hi1ReqDao.getINPUT_FIELD_ID());
					hi1InpFieldValuesDao.select(null, 0);
					
					hi1InpFieldValuesDao.setINPUT_FIELD_VALUE(inputFieldValue);
					hi1InpFieldValuesDao.update(null, 0);
				}
			}else {
				if (intCriteriaId == Hi1Constants.INT_CRITERIA_FIJO || intCriteriaId == Hi1Constants.INT_CRITERIA_MOVIL) {
					Hi1InputFieldTelephonyMgr hi1InpFieldTelephonyMgr = new Hi1InputFieldTelephonyMgr();
					inputFieldId = hi1InpFieldTelephonyMgr.insertInputFieldTelephony(countryId, inputFieldValue, intCriteriaId);
				}else {
					Hi1InputFieldValuesMgr hi1InputFieldValuesMgr = new Hi1InputFieldValuesMgr();
					inputFieldId = hi1InputFieldValuesMgr.insertInputFieldValues(inputFieldValue, intCriteriaId);
				}
			}
			
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return inputFieldId;
	}

}
