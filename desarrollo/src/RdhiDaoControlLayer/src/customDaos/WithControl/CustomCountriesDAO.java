package customDaos.WithControl;

import hibernateRspWithControlDaos.CountriesDAO;

public class CustomCountriesDAO extends CountriesDAO {

	public CustomCountriesDAO(){
		
	}
	
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del COUNTRY_CODE
	 * 
	 * @param code
	 * @return
	 */
	public String getSelectFromCode(String code)
	{
		select = "select * from "+TABLA+" where COUNTRY_CODE='"+code+"'";			
		return select;
	}
	
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta clase a partir del COUNTRY_CODE
	 * 
	 * @param code
	 * @return
	 */
	public String getSelectFromPhoneCodes()
	{
		select = "select * from "+TABLA+" where COUNTRIES.PHONE_CODE IS NOT NULL";			
		return select;
	}
	
}