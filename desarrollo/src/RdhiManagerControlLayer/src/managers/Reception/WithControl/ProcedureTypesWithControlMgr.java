package managers.Reception.WithControl;

import utilities.manager.AbstractMgr;
import customDaos.WithControl.CustomProceduresTypesDAO;
import exceptions.RdhiDAOException;

public class ProcedureTypesWithControlMgr extends AbstractMgr{
	
	/**
	 * Metodo para obtener el PROCEDURE_TYPE_ID a partir del PROCEDURE_TYPE_DESC.
	 * @param description
	 * @return El PROCEDURE_TYPE_ID , imprescindible en la insercion de un WARRANT.
	 * @throws RdhiDAOException
	 */
	public int getProcedureTypeIdByDescription(String description) throws RdhiDAOException  {
		
			CustomProceduresTypesDAO dhDAO = new CustomProceduresTypesDAO();
			dhDAO.setPROCEDURE_TYPE_DESC(description);
			//Obtenemos la query ordenada por PK descendente para solo quedarnos con el primero en el metodo getBean
			String queryDH = dhDAO.getSelectFromCode(description);
			try {
				dhDAO.getBean(null, queryDH, 0);
			}catch(RdhiDAOException ex) {
				throw new RdhiDAOException(ex.getMessage());
			}
			return dhDAO.getPROCEDURE_TYPE_ID();
	}
}