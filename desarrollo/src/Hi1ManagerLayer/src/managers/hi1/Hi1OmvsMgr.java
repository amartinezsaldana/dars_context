package managers.hi1;

import hibernateBeans.CspsBean;
import exceptions.RdhiManagerException;
import utilities.manager.AbstractMgr;

public class Hi1OmvsMgr extends AbstractMgr {

	/**
	 * Método para comprobar si una petición ha sido realizada por una operadora virtual
	 * @param cspAlias
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCspIsOmvHi1(int cspId) throws RdhiManagerException{
		
		boolean isOmv = false;
		try{
			
			Hi1CspsMgr cspMgr = new Hi1CspsMgr();
			CspsBean cspBean = cspMgr.searchCspById(cspId);
			//Modificar para el ticket 0003006
			if(cspBean != null && cspBean.getCSP_STANDARD_HI1()==0){
				isOmv = true;
			}
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isOmv;
	}
}
