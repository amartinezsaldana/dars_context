package customDaos.WithControl;

import hibernateRspWithControlDaos.CourtsDAO;

public class CustomCourtsDAO extends CourtsDAO {
	
	public CustomCourtsDAO() {
		
	}

	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del COURT_CODE
	 * 
	 * @param alias
	 * @return
	 */
	public String getSelectFromCourtCode(String COURT_CODE)
	{
		//select = "select * from "+TABLA+" where CSP_ALIAS='"+alias+"'";
		select = "Select * from " + TABLA + " " + ALIAS + " where " + ALIAS + ".COURT_CODE='" + COURT_CODE + "'";
		return select;
	}
}