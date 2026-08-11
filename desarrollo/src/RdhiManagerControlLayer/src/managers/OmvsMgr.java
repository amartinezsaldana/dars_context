package managers;

import hibernateBeans.CspsBean;
import utilities.constants.CatalogueRequestsConstants;
import utilities.constants.OmvConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;

/**
 * Manager que contiene funciones relacionadas con la las operadoras virtuales (Omv)
 * @author DARS
 *
 */
public class OmvsMgr extends AbstractMgr {


	/**
	 * Método que comprueba si la operadora pasada como parametro es una operadora virtual de orange (FTE) y en caso de serlo 
	 * devuelve el cspAlias del host.
	 * @param cspAlias
	 * @return
	 * @throws RdhiManagerException
	 */
	public String replaceOmvAlias(String cspAlias) throws RdhiManagerException{
		String csp = cspAlias;
		try{
			CspsMgr cspMgr = new CspsMgr();
			CspsBean cspBean = cspMgr.getCspBeanFromAlias(cspAlias);
			if(cspBean.getCSP_STANDARD() == 0){
				if(cspBean.getCSP_HOST_ALIAS().equalsIgnoreCase(OmvConstants.CSP_ORANGE)){
					csp = cspBean.getCSP_HOST_ALIAS();
				}
			}
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return csp;
	}
	
	/**
	 * Método para comprobar si la petición del catalogo pertenece al bloque de trafico de red a partir del sent_request_pk_id
	 * @param sentReqPkId
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCatalogReqIsTraficoByPkId(int sentReqPkId) throws RdhiManagerException{
		
		boolean isTrafico = false;
		String reqNumber;
		try{
			SentRequestsMgr reqMgr = new SentRequestsMgr();
			
			reqNumber = reqMgr.getRequestNumberBySentRequestIdPk(sentReqPkId);
			String[] fnParts = reqNumber.split("_");
			String bloque = fnParts[2].substring(1, 3);
			isTrafico = CatalogueRequestsConstants.listaBloquesTrafico.contains(bloque);
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isTrafico;		
	}
	
	/**
	 * Método para comprobar si la petición del catalogo pertenece al bloque de trafico de red a partir del request_number
	 * @param reqNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCatalogReqIsTraficoByReqNumber(String reqNumber) throws RdhiManagerException{
		
		boolean isTrafico = false;
		try{
			
			String[] fnParts = reqNumber.split("_");
			String bloque = fnParts[2].substring(1, 3);
			isTrafico = CatalogueRequestsConstants.listaBloquesTrafico.contains(bloque);
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isTrafico;		
	}
	
	/**
	 * Método para comprobar si una petición ha sido realizada por una operadora virtual de Orange a partir del req_number
	 * @param reqNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCspIsOmvFTE(String reqNumber) throws RdhiManagerException{
		
		boolean isFteOmv = false;
		try{
			
			String[] fnParts = reqNumber.split("_");
			String cspAlias = fnParts[1];
			
			CspsMgr cspMgr = new CspsMgr();
			CspsBean cspBean = cspMgr.getCspBeanFromAlias(cspAlias);
			if(cspBean != null && cspBean.getCSP_STANDARD() == 0){
				if(cspBean != null && cspBean.getCSP_HOST_ALIAS().equalsIgnoreCase(OmvConstants.CSP_ORANGE)
						&& !cspBean.getCSP_ALIAS().equalsIgnoreCase(OmvConstants.CSP_ORANGE)){
					isFteOmv = true;
				}
			}
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isFteOmv;		
	}
	
	
	/**
	 * Metodo para comprobar si una petición ha sido realizada por una operadora virtual de Orange a partir del CSP_ID
	 * 
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCspIsOmvFTEFromCspId(int cspId) throws RdhiManagerException{
		boolean isFteOmv = false;
		CspsMgr cspMgr = new CspsMgr();
		
		try{
			CspsBean cspBean = cspMgr.getCspBeanFromId(cspId);
			
			if(cspBean != null && cspBean.getCSP_STANDARD() == 0){
				if(cspBean != null && cspBean.getCSP_HOST_ALIAS().equalsIgnoreCase(OmvConstants.CSP_ORANGE)
						&& !cspBean.getCSP_ALIAS().equalsIgnoreCase(OmvConstants.CSP_ORANGE)){
					isFteOmv = true;
				}
			}
			
		}catch(Exception e){
			infoLog("Error al comprobar si la operadora es una OMV de FTE. "+e.getMessage());
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isFteOmv;		
	}
	
	/**
	 * Método que nos devolverá true en caso de que tengamos que usar la funcionalidad especial para ORANGE
	 * @param reqNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean useFteOmvConf(String reqNumber) throws RdhiManagerException{
		
		boolean FteOmvConf = false;
		try{
			if(checkCatalogReqIsTraficoByReqNumber(reqNumber) && checkCspIsOmvFTE(reqNumber) ){
				FteOmvConf = true;
			}
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return FteOmvConf;		
	}
	
	/**
	 * Método para comprobar si una petición ha sido realizada por una operadora virtual
	 * @param cspAlias
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCspIsOmv(String cspAlias) throws RdhiManagerException{
		
		boolean isOmv = false;
		try{
			
			CspsMgr cspMgr = new CspsMgr();
			CspsBean cspBean = cspMgr.getCspBeanFromAlias(cspAlias);
			if(cspBean != null && cspBean.getCSP_STANDARD()==0){
				isOmv = true;
			}
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isOmv;		
	}
	
	/**
	 * Método para comprobar si una petición ha sido realizada por una operadora virtual a partir del CSP_ID de la peticion
	 * 
	 * @param cspId
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCspIsOmvFromCspId(int cspId) throws RdhiManagerException{
		
		boolean isOmv = false;
		try{
			
			CspsMgr cspMgr = new CspsMgr();
			CspsBean cspBean = cspMgr.getCspBeanFromId(cspId);
			if(cspBean != null && cspBean.getCSP_STANDARD()==0){
				isOmv = true;
			}
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isOmv;		
	}
	
	/**
	 * Método para comprobar si una petición ha sido realizada por una operadora host
	 * @param cspAlias
	 * @return
	 * @throws RdhiManagerException
	 */
	public boolean checkCspIsHost(String cspAlias) throws RdhiManagerException{
		
		boolean isHost = false;
		try{
			
			CspsMgr cspMgr = new CspsMgr();
			CspsBean cspBean = cspMgr.getCspBeanFromAlias(cspAlias);
			if(cspBean != null && cspBean.getCSP_STANDARD()==1){
				isHost = true;
			}
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return isHost;		
	}
	
}
