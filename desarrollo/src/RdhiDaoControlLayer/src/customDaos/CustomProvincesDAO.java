package customDaos;

import hibernateDaos.ProvincesDAO;
import exceptions.RdhiDAOException;

public class CustomProvincesDAO extends ProvincesDAO {

	/**
	 * Metodo que nos da el nombre de la PROVINCIA a partir de su codigo de provincia.
	 * @param codigoProvincia
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getProvinceName(String codigoProvincia) throws RdhiDAOException {
		
		this.setPROVINCE_CODE(codigoProvincia);
		ProvincesDAO provincesDAO = new ProvincesDAO();
		provincesDAO.setPROVINCE_CODE(codigoProvincia);
		provincesDAO.getBean(null, getSelectProvinceByCode(), 0);
		
		if("".equals(provincesDAO.getPROVINCE_NAME())) 
		{ 
			return codigoProvincia;
		}else {

			return provincesDAO.getPROVINCE_NAME();
		}
		
	}
	
	public String getSelectProvinceByCode() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".PROVINCE_CODE='" + this.getPROVINCE_CODE()
				+ "'";
		return select;
	}
}
