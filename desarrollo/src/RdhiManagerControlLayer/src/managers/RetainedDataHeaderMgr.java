package managers;

import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.CourtInformation;
import generatedClasses.NationalHeaderParameters;
import generatedClasses.RDHWarrant;
import generatedClasses.RequestID;
import generatedClasses.RetainedDataHeader;

public class RetainedDataHeaderMgr extends AbstractMgr {
	
	/**
	 * Metodo que genera el bloque retainedDataHeader del XML a partir de una peticion insertada en la base de datos
	 * @param requestId
	 * @param cspId
	 * @param rdhWarrant
	 * @param courtInformation
	 * @param other
	 * @return
	 * @throws RdhiManagerException
	 */
	public RetainedDataHeader generateRetainedDataHeader(RequestID requestId, String cspId, String timeStamp, RDHWarrant rdhWarrant, CourtInformation courtInformation, String other) 
			throws RdhiManagerException {
		
		RetainedDataHeader retainedDataHeader = new RetainedDataHeader();
		
		try 
		{
			retainedDataHeader.setRequestID(requestId);
			retainedDataHeader.setCSPID(cspId);
			
//			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmssZZZZ");
//			String timeStamp = dateFormat.format(new Date());
			
			retainedDataHeader.setTimeStamp(timeStamp);
			
			NationalHeaderParameters nationalHeaderParameters = new NationalHeaderParameters();
			
			if(rdhWarrant != null)
				nationalHeaderParameters.setRDHWarrant(rdhWarrant);
			
			if(courtInformation != null)
				nationalHeaderParameters.setCourtInformation(courtInformation);
			
			if(nationalHeaderParameters.getCourtInformation() != null || nationalHeaderParameters.getRDHWarrant() != null)
				retainedDataHeader.setNationalHeaderParameters(nationalHeaderParameters);
			
			if(other != null && !other.isEmpty())
				retainedDataHeader.setAny(other);
		
		}
		catch (Exception e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return retainedDataHeader;

	}

}
