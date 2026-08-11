package managers.Reception;

import hibernateRspWithControlBeans.WarrantsBean;
import utilities.manager.AbstractMgr;
import customDaos.WithControl.CustomWarrantsDAO;
import exceptions.RdhiManagerException;

public class WarrantsApiMgr extends AbstractMgr {
	/**
	 * Metodo para obtener warrant a partir del WARRANT_ID_XML
	 *  
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	public int obtainWarrantPkIdByWarrantIdXML(String warrantIdXml) throws RdhiManagerException
	{
		CustomWarrantsDAO warrantsDao = new CustomWarrantsDAO();
		WarrantsBean cwb = new WarrantsBean();
		try {
			String queryRequest = warrantsDao.getSelectFromIdXml(warrantIdXml);
			warrantsDao.setWARRANT_ID_XML(warrantIdXml);
			cwb = (WarrantsBean) warrantsDao.getBeanObject(queryRequest, 0);
			if(cwb == null) {
				return -1;
			}
		} catch (Exception e) {
			return -1;
		}
	
		return cwb.getWARRANT_PK_ID();
	}
	
	/**
	 * Metodo que nos permite insertar un Warrant en la BBDD de Recepcion tras realizar el Unmarshall.
	 * @param retainedDataHeader
	 * @return
	 * @throws RdhiDAOException 
	 * @throws RdhiManagerException 
	 */
//	public int insertWarrantWithRetainedHeader(RetainedDataHeader retainedDataHeader) throws RdhiManagerException {
//		
//		RDHWarrant rdhWarrant = retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant() == null ? null : retainedDataHeader.getNationalHeaderParameters().getRDHWarrant();
//		
//		if(rdhWarrant == null) {
//			return -1;
//		}else {
//			//Obtendremos el Procedure Type Id por medio del ProcedureType.
//			String procedureType   = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureType() == null ? null : retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureType());
//			managers.Reception.WithControl.ProcedureTypesWithControlMgr procedure = new managers.Reception.WithControl.ProcedureTypesWithControlMgr();
//			
//			String warrantId = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhWarrantID() == null ? null : retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhWarrantID());
//			int procedureTypeId = 0;
//			try {
//				procedureTypeId = procedure.getProcedureTypeIdByDescription(procedureType);
//			} catch (RdhiDAOException e) {
//				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//				throw new RdhiManagerException(e.getMessage());
//			}
//			String creationDate = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant() == null || retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhCreationDate() == null ? null : retainedDataHeader.getNationalHeaderParameters().getRDHWarrant().getRdhCreationDate());
//			String procedureNumber = (retainedDataHeader.getNationalHeaderParameters() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation() == null || retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureType() == null ? null : retainedDataHeader.getNationalHeaderParameters().getCourtInformation().getRdhProcedureNumber());
//			int resultadoInsercion = -1;
//			
//			try {
//				//Insercion en la tabla de WARRANTS.
//				resultadoInsercion = insertWarrant(warrantId, creationDate, 0, procedureTypeId, procedureNumber);
//			} catch (RdhiManagerException e) {
//				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//				throw new RdhiManagerException(e.getMessage());
//			} catch (RdhiDAOException e) {
//				errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
//				throw new RdhiManagerException(e.getMessage());
//			}
//			return resultadoInsercion;
//		}
//	}
}
