package customDaos;

import java.util.Vector;

import utilities.FiltroHI1;
import exceptions.RdhiDAOException;
import hibernateDaos.Hi1InterceptionCriteriaDAO;

public class CustomHi1InterceptionCriteriaDAO extends Hi1InterceptionCriteriaDAO {

	private static final long serialVersionUID = 1L;

	public String getIntCriteriaFromHi1RequestTypeId (int hi1RequestTypeId) {
	
		select="select * from HI1_INTERCEPTION_CRITERIA where HI1_REQUEST_TYPE_ID = ' " + hi1RequestTypeId + " '";
		
		return select;
		
	}
	
	public String getInterceptionCriteriaNotNull (int rdhiId, int inicio, int numRegistros, Vector<FiltroHI1> filtros, String orderby, String dir) throws RdhiDAOException{
		
		select="select * from HI1_INTERCEPTION_CRITERIA where HI1_REQUEST_TYPE_ID IS NOT NULL ";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltroHI1(filtros);
		}
		
		log.infoLog("CustomHi1InterceptionCriteriaDAO.getInterceptionCriteriaNotNull(): "+select);
		return select;
		
	}
	
}
