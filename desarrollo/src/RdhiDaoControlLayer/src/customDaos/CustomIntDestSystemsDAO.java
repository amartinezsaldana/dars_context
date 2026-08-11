package customDaos;

import hibernateDaos.IntDestSystemsDAO;

public class CustomIntDestSystemsDAO extends IntDestSystemsDAO{

	/**
	 * Metodo que devuelve la query para obtener el MC a partir del LEA_ID
	 * @param leaId
	 * @return
	 */
	public String getSelectMcByLeadId(int leaId) {
		select = "SELECT "+ALIAS+".* FROM " + TABLA +" "+ ALIAS +
					" INNER JOIN LEAS ON LEAS.LEA_MC_SYSTEM_ID = "+ALIAS+".INT_DEST_SYSTEM_ID WHERE LEAS.LEA_ID = " + leaId ;
		return select;
	}
}
