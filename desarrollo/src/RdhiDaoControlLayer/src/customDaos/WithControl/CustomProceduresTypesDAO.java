package customDaos.WithControl;

import hibernateRspWithControlDaos.ProcedureTypesDAO;

public class CustomProceduresTypesDAO extends ProcedureTypesDAO {
	
	public CustomProceduresTypesDAO(){
		
	}
	
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del COUNTRY_CODE
	 * 
	 * @param code
	 * @return
	 */
	public String getSelectFromCode(String code)
	{
		select = "select * from "+TABLA+" where PROCEDURE_TYPE_DESC='"+code+"'";			
		return select;
	}
}