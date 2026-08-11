package managers.Reception.WithControl;

import customDaos.WithControl.CustomDataHeadersDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedClasses.RetainedDataHeader;
import hibernateRspWithControlDaos.DataHeadersDAO;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class DataHeadersWithControlMgr extends AbstractMgr {
	/**
	 * Metodo de insercion del DATA_HEADER en BBDD de Respuesta.
	 * @param COUNTRY_ID
	 * @param REQUEST_NUMBER
	 * @param CSP_ID
	 * @param TIMESTAMP
	 * @param WARRANT_ID
	 * @param COURT_ID
	 * @return
	 * @throws RdhiManagerException
	 */
	public int  insertarDataHeader(int COUNTRY_ID,String REQUEST_NUMBER,int CSP_ID, String TIMESTAMP ,int WARRANT_ID, int COURT_ID) throws RdhiManagerException {
		
		DataHeadersDAO dataHeadersDao = new DataHeadersDAO();
		
		dataHeadersDao.setCOUNTRY_ID(COUNTRY_ID);
		dataHeadersDao.setREQUEST_NUMBER(REQUEST_NUMBER);
		dataHeadersDao.setCSP_ID(CSP_ID);
		dataHeadersDao.setTIMESTAMP(TIMESTAMP);
		dataHeadersDao.setWARRANT_ID(WARRANT_ID);
		dataHeadersDao.setCOURT_ID(COURT_ID);
		
		try {
			dataHeadersDao.insert(null, 0);
			dataHeadersDao = getDataHeaderByReqNum(REQUEST_NUMBER);
			return dataHeadersDao.getDATA_HEADER_ID();
		} catch (RdhiDAOException e) {
			//Exception porque ya existe
			if(REQUEST_NUMBER != null && !"".equals(REQUEST_NUMBER)) {
				int data_header_id = getDataHeaderByReqNum(REQUEST_NUMBER).getDATA_HEADER_ID();
				if(data_header_id != 0 ) {
					return data_header_id;
				}else {
					errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
					throw new RdhiManagerException(e.getMessage());	
				}
			}else {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw new RdhiManagerException(e.getMessage());	
			}
		} catch (RdhiManagerException e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw e;
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 
	}
	/**
	 * Metodo para obtener el DATA_HEADER a partir del request number
	 * 
	 * @param reqNum
	 * @return
	 * @throws RdhiManagerException
	 */
	public customDaos.WithControl.CustomDataHeadersDAO getDataHeaderByReqNum (String reqNum) throws RdhiManagerException
	{	
		try 
		{
			CustomDataHeadersDAO dhDAO = new CustomDataHeadersDAO();
			
			String queryDH = dhDAO.getSelectFromReqNumber(reqNum);
			dhDAO.getBean(null, queryDH, 0);
			
			return dhDAO;
		} 
		catch (RdhiDAOException e) 
		{
			//Devolvemos un objeto CustomDataHeaders para que se vea que no existe y se pueda manipular.
			return new CustomDataHeadersDAO();
		}
		catch (Exception e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} 

	}
	/**
	 * Metodo que prepara los datos necesarios para generar un DataHeader cuando se le pasa un RetainedDataHeader de un fichero como adjunto.
	 * @param retainedDataHeader
	 * @throws RdhiManagerException 
	 */
	public int insertDataHeaderWithRetainedHeader(RetainedDataHeader retainedDataHeader, int warrantId, String fileName) throws RdhiManagerException {
		//Inicializacion de variables.
		String requestNumber = null, timestamp = null, csp = null;
		int codigoPais = 0,  courtId = 0, cspid = 0 ;
		
		if(retainedDataHeader != null) {
			try {
				//Rellenamos con la informacion disponible
				
				//CSP_ID
				csp = retainedDataHeader.getCSPID() == null ? null : retainedDataHeader.getCSPID();
				if(csp != null) {
					CspsWithControlMgr cspMgr = new CspsWithControlMgr();
					cspid = cspMgr.getCspIdFromCspAlias(csp);
				}
				
				//TIMESTAMP
				timestamp = (retainedDataHeader.getTimeStamp() == null ? null : retainedDataHeader.getTimeStamp());
				
				if(retainedDataHeader.getRequestID() != null && retainedDataHeader.getRequestID().getCountryCode() != null) {
					
					//COUNTRY_ID
					codigoPais = new CountriesWithControlMgr().getCountryIdFromCountryCode(retainedDataHeader.getRequestID().getCountryCode());
					
					//REQUEST_NUMBER
					requestNumber =  retainedDataHeader.getRequestID().getRequestNumber();
				}
				
				//COURT_ID
				if(retainedDataHeader.getNationalHeaderParameters() != null && retainedDataHeader.getNationalHeaderParameters().getCourtInformation() != null  && retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhIdentificador() != null) {
					CourtsWithControlMgr courtsMgr = new CourtsWithControlMgr();
					String courtCode = retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhIdentificador();
					courtId = courtsMgr.getCourtIdByCourtCode(courtCode, fileName , retainedDataHeader);
				}
				int dataHeaderId = insertarDataHeader(codigoPais, requestNumber, cspid, timestamp, warrantId, courtId);
				
				return dataHeaderId;
			}catch(RdhiManagerException e) {
				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
				throw e;
			}
			catch (Exception e) 
			{
				Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
				throw new RdhiManagerException(e.getMessage());
			} 
		}
		return -1;
	}
	/**
	 * Metodo de actualizacion del DATA_HEADER en BBDD de Respuesta del Warrant.
	 * @param WARRANT_ID
	 * @param DATAHEADER
	 * @return
	 * @throws RdhiManagerException
	 */
	public void  updateDataHeaderWarrant(int DATAHEADER ,int WARRANT_ID) throws RdhiManagerException {
		try {
			CustomDataHeadersDAO dataHeadersDao = new CustomDataHeadersDAO(DATAHEADER);
			dataHeadersDao.setDATA_HEADER_ID(DATAHEADER);
			
			dataHeadersDao.setWARRANT_ID(WARRANT_ID);
			dataHeadersDao.update(null, 0);
			
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	/**
	 * Metodo de actualizacion del DATA_HEADER en BBDD de Respuesta del Court.
	 * @param WARRANT_ID
	 * @param DATAHEADER
	 * @return
	 * @throws RdhiManagerException
	 */
	public void  updateDataHeaderCourt(int DATAHEADER ,int COURT) throws RdhiManagerException {
		try {
			CustomDataHeadersDAO dataHeadersDao = new CustomDataHeadersDAO(DATAHEADER);
			dataHeadersDao.setDATA_HEADER_ID(DATAHEADER);
			
			dataHeadersDao.setCOURT_ID(COURT);
			dataHeadersDao.update(null, 0);
		} catch (RdhiDAOException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}