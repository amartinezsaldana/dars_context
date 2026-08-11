// Generated 01-ago-2019 13:45:38 by Hibernate Tools 3.5.0.Final
package core;

//import util.Utiles;
import utilities.Utiles;

public class AdHierarchyNodesBean {

	private long AD_H_NODE_PK_ID;
	private String AD_H_NODE_STR;
	private String COD_H_NODE_STR;

	public AdHierarchyNodesBean() {
	}

	public AdHierarchyNodesBean(long AD_H_NODE_PK_ID, String AD_H_NODE_STR, String COD_H_NODE_STR) {
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
		this.AD_H_NODE_STR = AD_H_NODE_STR;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public long getAD_H_NODE_PK_ID() {
		return AD_H_NODE_PK_ID;

	}

	public void setAD_H_NODE_PK_ID(long AD_H_NODE_PK_ID) {
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
	}

	public String getAD_H_NODE_STR() {
		return Utiles.esNulo(AD_H_NODE_STR);

	}

	public void setAD_H_NODE_STR(String AD_H_NODE_STR) {
		this.AD_H_NODE_STR = AD_H_NODE_STR;
	}

	public String getCOD_H_NODE_STR() {
		return Utiles.esNulo(COD_H_NODE_STR);

	}

	public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public boolean compare(AdHierarchyNodesBean Object) throws Exception {
		if (this.getAD_H_NODE_PK_ID() != Object.getAD_H_NODE_PK_ID()) {
			return false;
		}
		if (!this.getAD_H_NODE_STR().equals(Object.getAD_H_NODE_STR())) {
			return false;
		}
		if (!this.getCOD_H_NODE_STR().equals(Object.getCOD_H_NODE_STR())) {
			return false;
		}
		return true;
	}

}
