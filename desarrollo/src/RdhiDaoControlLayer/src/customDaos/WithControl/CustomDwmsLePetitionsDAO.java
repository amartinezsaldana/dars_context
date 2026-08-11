package customDaos.WithControl;

import java.util.List;

import hibernateDaos.DwmsLePetitionsDAO;

public class CustomDwmsLePetitionsDAO extends DwmsLePetitionsDAO{
	
	/**
	 * Query para seleccionar registros con un LEP_LE_PK_ID
	 * @param lepLePkId
	 * @return
	 */
	public String getSelectByLePkId(int lepLePkId){
		
		String query = "SELECT * FROM "+TABLA+" WHERE LEP_LE_PK_ID = " + lepLePkId;
		log.infoLog("getSelectByLePkId(): "+query);
		
		return query;
	}
	
	public String getDeleteQueryFromDLEP(List<String> listaIds){

		String lista = listaIds.toString().replace("[", "");
		lista = lista.replace("]", "");
		
		String query="DELETE FROM "+ TABLA +" WHERE LEP_ID IN ("+lista+")" ;
		return query;
	}

}
