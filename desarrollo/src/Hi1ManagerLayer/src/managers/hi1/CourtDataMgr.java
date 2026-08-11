package managers.hi1;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import generatedAPIClasses.CourtData;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.ProvincesDAO;
import hibernateDaos.TownsDAO;
import hibernateDaos.WarrantsDAO;
import utilities.manager.AbstractMgr;

public class CourtDataMgr extends AbstractMgr {

	/**
	 * Método en el que obtenemos el objeto CourtData
	 * @param warrantId
	 * @return
	 * @throws Exception
	 */
	public CourtData getCourtData(int warrantId) throws Exception, RdhiDAOException {
		
		CourtData courtData = new CourtData();

		
		try {
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.select(null, 0);
			
			CourtsDAO courtsDAO = new CourtsDAO();
			courtsDAO.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtsDAO.select(null, 0);
			
			ProvincesDAO provincesDAO = new ProvincesDAO();
			provincesDAO.setPROVINCE_ID(courtsDAO.getPROVINCE_ID());
			provincesDAO.select(null, 0);
			
			TownsDAO townsDAO = new TownsDAO();
			townsDAO.setTOWN_ID(courtsDAO.getTOWN_ID());
			townsDAO.select(null, 0);
			
			ProcedureTypesDAO procedureTypesDAO = new ProcedureTypesDAO();
			procedureTypesDAO.setPROCEDURE_TYPE_ID(warrantsDAO.getPROCEDURE_TYPE_ID());
			procedureTypesDAO.select(null, 0);
			
			courtData.setCourtProvince(provincesDAO.getPROVINCE_CODE());
			courtData.setCourtTown(townsDAO.getTOWN_CODE_XML());
			
			CourtTypesDAO courtTypesDAO = new CourtTypesDAO();
			courtTypesDAO.setCOURT_TYPE_ID(courtsDAO.getCOURT_TYPE_ID());
			courtTypesDAO.select(null, 0);
			
			courtData.setCourtType(courtTypesDAO.getCOURT_TYPE_NAME());
			courtData.setCourtNumber(courtsDAO.getCOURT_NUMBER());
			courtData.setProcedureType(procedureTypesDAO.getPROCEDURE_TYPE_DESC());
			courtData.setProcedureNumber(warrantsDAO.getPROCEDURE_NUMBER());
			
			
		}
		catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return courtData;
		
	}	
	
}
