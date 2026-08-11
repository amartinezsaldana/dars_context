package managers.hi1;

import java.math.BigInteger;

import customDaos.CustomHi1InputFieldValuesDAO;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

import generatedAPIClasses.TargetKey;
import hibernateBeans.Hi1InputFieldValuesBean;
import utilities.manager.AbstractMgr;

public class TargetKeyMgr extends AbstractMgr {
	
	/**
	 * Método done se obtiene el TargetKey para formar el archivo XML de HI1
	 * @param inputFieldId
	 * @param networkId
	 * @param isStereo
	 * @param hi1RequestNumber
	 * @return TargetKey Object
	 * @throws RdhiManagerException
	 */
	public TargetKey getTargetKey(int inputFieldId, int networkId, int isStereo, String liid) throws RdhiManagerException {
		
		TargetKey targetKey = new TargetKey();
		String inputFieldValue = null;
		int intCriteriaId = 0;
		
		try {
			
			infoLog("--- Vamos a definir la parte del dato aportado en el TARGET KEY");
			
			CustomHi1InputFieldValuesDAO customHi1InFieldValDao = new CustomHi1InputFieldValuesDAO();
			String query = customHi1InFieldValDao.getInputFieldValue(inputFieldId);
			Hi1InputFieldValuesBean bean = (Hi1InputFieldValuesBean) customHi1InFieldValDao.getBeanObject(query, 0);
			
			inputFieldValue = bean.getINPUT_FIELD_VALUE();
			intCriteriaId = bean.getINTERCEPTION_CRITERIA_ID();	
			
			targetKey.setName(inputFieldValue);
			targetKey.setLIID(liid);
			
			BigInteger bigNetId = BigInteger.valueOf(networkId);
			targetKey.setNetworkId(bigNetId);
			
			BigInteger bigIntCritId = BigInteger.valueOf(intCriteriaId);
			targetKey.setInterceptionCriteria(bigIntCritId);
			
			targetKey.setInterceptionId(inputFieldValue);
			BigInteger bigIsStereo = BigInteger.valueOf(isStereo);
			targetKey.setIsStereo(bigIsStereo);
			
		}
		catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return targetKey;
	}

}
