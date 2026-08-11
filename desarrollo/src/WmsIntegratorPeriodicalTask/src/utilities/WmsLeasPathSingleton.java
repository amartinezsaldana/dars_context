package utilities;

import hibernateBeans.LeasBean;
import hibernateDaos.LeasDAO;

import java.util.HashMap;
import java.util.Vector;

import utilities.Utiles;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class WmsLeasPathSingleton {
    private static HashMap<String, String> leasPathWmsIntegration = null;
    
    protected WmsLeasPathSingleton(){
    	// Solo para la instanciación por defecto
    }
    
    /**
     * Metodo que genera una instancia "unica" del HashMap para almacenar los paths definidos para los LEAs para la integración con los WMS
     * 
     * @return
     * @throws RdhiManagerException
     */
    public static HashMap<String, String> getleasPathWmsIntegration() throws RdhiManagerException{
		if (leasPathWmsIntegration == null){
//	    	Vector<?> beans = new Vector<Object>();
//			
//			LeasDAO leasDAO = new LeasDAO();
//			try {
//				beans = leasDAO.getBeans(0);
//				//Mapeamos en un HashMap los path de WMS por Leas 
//				for (int i = 0; i < beans.size(); ++i)
//				{
//					LeasBean leaBean = (LeasBean) beans.get(i);
//					if (null != leaBean.getLEA_PATH_INTEGRATION())
//						leasPathWmsIntegration.put(leaBean.getLEA_ALIAS(), leaBean.getLEA_PATH_INTEGRATION());
//					leasPathWmsIntegration.put(leaBean.getLEA_ALIAS()+"_DEFAULT", leaBean.getLEA_PATH_DEFAULT());
//				}
//			} catch (RdhiDAOException e) {
//				Utiles.logError.errorLog(WmsLeasPathSingleton.class, e.getMessage(), e);
//				throw new RdhiManagerException(e.getMessage());
//			} catch (Exception e) {
//				Utiles.logError.errorLog(WmsLeasPathSingleton.class, e.getMessage(), e);
//				throw new RdhiManagerException(e.getMessage());
//			}
		}
		
		return leasPathWmsIntegration;
    }
}
