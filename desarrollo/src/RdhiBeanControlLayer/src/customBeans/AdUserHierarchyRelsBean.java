package customBeans;

/**
 * Debido a que la tabla que se corresponde con este DAO tiene una clave primaria compuesta
 * no podemos actualmente autogenerar la clase con hibernate, por lo que esta codificada a mano.
 * @author DARS
 */
public class AdUserHierarchyRelsBean {

	public static final String TABLA = "AD_USER_HIERARCHY_RELS";
	public static final String ALIAS = "ad_user_hierarchy_rels";

	private int USER_ID;
	private int H_NODE_ID;

	public int getUSER_ID() {
		return USER_ID;
	}

	public void setUSER_ID(int uSER_ID) {
		USER_ID = uSER_ID;
	}


	public int getH_NODE_ID() {
		return H_NODE_ID;
	}

	public void setH_NODE_ID(int h_NODE_ID) {
		H_NODE_ID = h_NODE_ID;
	}
}
