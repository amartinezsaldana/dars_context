package customDaos.WithControl;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import hibernateRspWithControlDaos.ProvincesDAO;

public class CustomProvincesDAO extends ProvincesDAO {

	/**
	 * Metodo que nos da el nombre de la PROVINCIA a partir de su codigo de provincia.
	 * @param codigoProvincia
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getProvinceName(String codigoProvincia) throws RdhiDAOException{
		
		/* 0002906: SIGMA: Error al procesar una respuesta con ' en los datos. 
		 * Se escapan las comillas simples del nombre para evitar error al
		 * ejecutar la query contra la BBDD*/
		codigoProvincia = Utiles.escapeSingleQuote(codigoProvincia);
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
