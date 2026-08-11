package managers.hi1;

import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;

/*
 * Pendiente de borrado
 * 
 * */
public class Hi1XmlGenerationMgr extends AbstractMgr{
	
	/**
	 * Metodo que recibe una peticion con el sentRequestId y genera el objeto Hi1RequestsDAO
	 * para luego pasarselo al metodo generateCessationXml() de la clase Hi1XmlRequestMgr
	 * @param req
	 * @return nombre del fichero generado si todo va bien o 'KO' si hay algun fallo
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException 
	 */
	public String generateXml(int hi1RequestPkId, String editingUserId) throws RdhiManagerException, RdhiCopyFileException{
		
		String response =  Constants.RDHI_REQUEST_RESPONSE_FAIL;
		try
		{
			//Creamos el bloque Request
			Hi1XmlRequestMgr hi1RequestMgr = new Hi1XmlRequestMgr();		
			response = hi1RequestMgr.generateNewRequest(hi1RequestPkId);
			
		}
		catch (RdhiManagerException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return response;
		
	}

}
