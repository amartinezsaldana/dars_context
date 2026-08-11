package customDaos.WithControl;

import hibernateRspWithControlDaos.SignaturesDAO;

public class CustomSignaturesDAO extends SignaturesDAO {
	
	/*Método que recupera todos los adjuntos de las respuesta.*/
	public String getSignaturesIdFromResponseId(int responseId){
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_ID='" + responseId
				+ "'";
		return select;
	}	 

}
