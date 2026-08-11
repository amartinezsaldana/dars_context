package customDaos;

import java.util.Vector;

import utilities.FiltroHI1;
import exceptions.RdhiDAOException;
import hibernateDaos.Hi1NetworkTypesDAO;

public class CustomHi1NetworkTypesDAO extends Hi1NetworkTypesDAO {
	
	public String getSelectNetworksFromIntercCriteria (int rdhiId, int inicio, int numRegistros, Vector<FiltroHI1> filtros, String orderby, String dir) throws RdhiDAOException {
		
		select= "select * from HI1_NETWORK_TYPES " +
				"left outer join INTERC_CRITERIA_NETWORK_RELS on HI1_NETWORK_TYPES.NETWORK_ID = INTERC_CRITERIA_NETWORK_RELS.NETWORK_ID " +
				"where INTERC_CRIT_ID IS NOT NULL ";
		
		if(filtros!=null && !filtros.isEmpty())
			{
				select+= getFiltroHI1(filtros);
			}
		
		log.infoLog("CustomHi1NetworkTypesDAO.getSelectNetworksFromIntercCriteria(): "+select);
		return select;
		
	}

}
