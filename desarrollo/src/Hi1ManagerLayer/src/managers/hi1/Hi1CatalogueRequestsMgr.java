package managers.hi1;

import hibernateBeans.Hi1CatalogueRequestsBean;
import hibernateDaos.Hi1CatalogueRequestsDAO;
import hibernateDaos.Hi1InputFieldTelephonyDAO;
import hibernateDaos.Hi1InputFieldValuesDAO;
import hibernateDaos.Hi1RequestsDAO;
import customDaos.CustomHi1CatalogueRequestsDAO;
import exceptions.RdhiManagerException;
import utilities.constants.Hi1Constants;
import utilities.manager.AbstractMgr;

public class Hi1CatalogueRequestsMgr extends AbstractMgr {
	
	/**
	 * Método con el que se obtiene el CR_ID pasandole los parametros correspondientes para determinarlo
	 * @param hi1FileTypeId
	 * @param inputFieldTypeId
	 * @param intCritId
	 * @return
	 * @throws Exception
	 */
	public int getCrId(int hi1FileTypeId, int inputFieldTypeId, int intCritId) throws Exception {
		
		int crId = 0;
		
		try {
			
			CustomHi1CatalogueRequestsDAO customHi1CatReqDao = new CustomHi1CatalogueRequestsDAO();
			String query = customHi1CatReqDao.getCrId(hi1FileTypeId, inputFieldTypeId, intCritId);
			Hi1CatalogueRequestsBean bean = (Hi1CatalogueRequestsBean) customHi1CatReqDao.getBeanObject(query, 0);
			
			crId = bean.getHI1_CATALOGUE_REQUEST_ID();
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
		return crId;

	}
	
	/**
	 * Método que elimina un determinado inputField perteneciente a un HI1RequestPkId
	 * @throws Exception
	 */
	public void deleteHi1InputField(int hi1ReqPkId) throws Exception {
	
		try {
			
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
			hi1ReqDao.select(null, 0);
			
			Hi1CatalogueRequestsDAO hi1CatReqDao = new Hi1CatalogueRequestsDAO();
			hi1CatReqDao.setHI1_CATALOGUE_REQUEST_ID(hi1ReqDao.getCR_ID());
			hi1CatReqDao.select(null, 0);
			
			if (hi1CatReqDao.getINTERCEPTION_CRITERIA_ID() == Hi1Constants.INT_CRITERIA_FIJO 
					|| hi1CatReqDao.getINTERCEPTION_CRITERIA_ID() == Hi1Constants.INT_CRITERIA_MOVIL) {
				//El inputField lo borramos de la tabla de HI1_INPUT_FIELD_TELEPHONY
				Hi1InputFieldTelephonyDAO hi1InpFieldTelephonyDao = new Hi1InputFieldTelephonyDAO();
				hi1InpFieldTelephonyDao.setHI1_INPUT_FIELD_TELEPHONY_ID(hi1ReqDao.getINPUT_FIELD_ID());
				hi1InpFieldTelephonyDao.delete(null, 0);
				
			} else {
				//EL inputField lo borramos de la tabla HI1_INPUT_FIELD_VALUES
				Hi1InputFieldValuesDAO hi1InpFieldValuesDao = new Hi1InputFieldValuesDAO();
				hi1InpFieldValuesDao.setINPUT_FIELD_ID(hi1ReqDao.getINPUT_FIELD_ID());
				hi1InpFieldValuesDao.delete(null, 0);
			}
			
			
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		
	}

}
