// Generated 04-jun-2019 11:41:22 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos.custom;

import hibernateLecDaos.Lc001DiligenciasDAO;

public class CustomLc001DiligenciasDAO extends Lc001DiligenciasDAO {

	private static final long serialVersionUID = 1L;

	/**
	 * 
	 * @return
	 */
	public String getSelectExistingDilig() {
		
		String  query = "SELECT * FROM "+ TABLA +" WHERE LC001_DIL_PREV_CODE LIKE(:LC001_DIL_PREV_CODE) AND LC001_AD_H_NODE_ID = :LC001_AD_H_NODE_ID";
		return query;
	}	
}
