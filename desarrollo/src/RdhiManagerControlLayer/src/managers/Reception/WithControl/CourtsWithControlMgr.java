package managers.Reception.WithControl;

import managers.ErrorMessageMgr;
import generatedClasses.RetainedDataHeader;
import hibernateRspWithControlBeans.CourtsBean;
import utilities.Utiles;
import utilities.constants.ErrorMessageConstants;
import utilities.manager.AbstractMgr;
import customDaos.WithControl.CustomCourtsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;

/**
 * 
 * Manager encargado de operaciones sobre tabla RDHI.COURTS
 *
 */
public class CourtsWithControlMgr extends AbstractMgr {

	/**
	 * Obtenemos el CourtId a partir del CourtCode
	 * @param alias
	 * @return
	 * @throws RdhiManagerException
	 */
	public int getCourtIdByCourtCode (String COURT_CODE) throws RdhiManagerException
	{
		int id = 0;
		
		try 
		{
			CustomCourtsDAO courtDao = new CustomCourtsDAO();
			
			String queryCourts = courtDao.getSelectFromCourtCode(COURT_CODE);
			CourtsBean courtsBean = (CourtsBean) courtDao.getBeanObject(queryCourts, 0);

			if(null!=courtsBean){
				id = courtsBean.getCOURT_ID();
			}
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		return id;
	}
	
	
	public int getCourtIdByCourtCode (String COURT_CODE, String fileName, RetainedDataHeader retainedDataHead) throws RdhiManagerException, RdhiXmlTechnicalErrorException
	{
		int id = 0;
		
		try 
		{
			CustomCourtsDAO courtDao = new CustomCourtsDAO();
			
			String queryCourts = courtDao.getSelectFromCourtCode(COURT_CODE);
			CourtsBean courtsBean = (CourtsBean) courtDao.getBeanObject(queryCourts, 0);
			
			
			if(null!=courtsBean && courtsBean.getCOURT_ID() != 0) {
				id = courtsBean.getCOURT_ID();
			}
			else{			
				//Error 4 .
	    		Utiles.logError.errorLog(CourtsWithControlMgr.class, "Error al procesar un fichero XML recibido ",new RdhiXmlTechnicalErrorException(" El fichero recibido no hace referencia a ningún código de juzgado existente."));
				
	    		ErrorMessageMgr errorMessageMgr = new ErrorMessageMgr();
				//Si ocurre una excepcion en el marshal, generamos un ErrorMessage con el error tipo 4
	    		errorMessageMgr.generateErrorMessageAfterUnmarshal(retainedDataHead, "<rdhIdentificador>"+COURT_CODE+"</rdhIdentificador>" , ErrorMessageConstants.RDHI_ERROR_CODE_04, fileName);
	    		
				//Technical.
	    		throw new RdhiXmlTechnicalErrorException("El fichero recibido no hace referencia a ningún código de juzgado existente.");
			}
			
		} 
		catch (RdhiXmlTechnicalErrorException e) {
			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
		return id;
	}
}