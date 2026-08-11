package customDaos.WithControl;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import hibernateRspWithControlDaos.TownsDAO;

public class CustomTownsDAO extends TownsDAO {

	/**
	 * Metodo que nos da el nombre de la LOCALIDAD a partir de su codigo TON_CODE_XML.
	 * @param townCodeXml
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getTownName(String townCodeXml) throws RdhiDAOException{
		
		/* 0002906: SIGMA: Error al procesar una respuesta con ' en los datos. 
		 * Se escapan las comillas simples del nombre para evitar error al
		 * ejecutar la query contra la BBDD*/
		townCodeXml = Utiles.escapeSingleQuote(townCodeXml);
		this.setTOWN_CODE_XML(townCodeXml);
		TownsDAO townDAO = new TownsDAO();
		townDAO.setTOWN_CODE_XML(townCodeXml);
		townDAO.getBean(null, getSelectTownByCodeXml(), 0);

		if("".equals(townDAO.getTOWN_NAME())) 
		{ 
			return townCodeXml;
		}else {

			return townDAO.getTOWN_NAME();
		}
	}
	
	/**
	 * Metodo para recuperar el townCodeId a partir del townCodeXml
	 * 
	 * @param townCodeXml
	 * @return
	 * @throws RdhiDAOException
	 */
	public int getTownId(String townCodeXml) throws RdhiDAOException{
		this.setTOWN_CODE_XML(townCodeXml);
		TownsDAO townDAO = new TownsDAO();
		townDAO.setTOWN_CODE_XML(townCodeXml);
		townDAO.getBean(null, getSelectTownByCodeXml(), 0);
		
		return townDAO.getTOWN_ID();
	}
	
	public String getSelectTownByCodeXml() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TOWN_CODE_XML='" + this.getTOWN_CODE_XML()
				+ "'";
		return select;
	}
}
