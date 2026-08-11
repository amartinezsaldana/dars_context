package adBeans;

public class ADOrgUnitBean {
	private String OU_NAME;
	private String DN_NAME;
	private int OU_LEVEL;
	private boolean OU_HAS_CHILDS;
	
	public ADOrgUnitBean() {
	}

	public ADOrgUnitBean(String oU_NAME, String dN_NAME, int oU_LEVEL, boolean oU_HAS_CHILDS) {
		super();
		OU_NAME = oU_NAME;
		DN_NAME = dN_NAME;
		OU_LEVEL = oU_LEVEL;
		OU_HAS_CHILDS = oU_HAS_CHILDS;
	}

	public String getOU_NAME() {
		return OU_NAME;
	}

	public void setOU_NAME(String oU_NAME) {
		OU_NAME = oU_NAME;
	}

	public String getDN_NAME() {
		return DN_NAME;
	}

	public void setDN_NAME(String dN_NAME) {
		DN_NAME = dN_NAME;
	}

	public int getOU_LEVEL() {
		return OU_LEVEL;
	}

	public void setOU_LEVEL(int oU_LEVEL) {
		OU_LEVEL = oU_LEVEL;
	}

	public boolean getOU_HAS_CHILDS() {
		return OU_HAS_CHILDS;
	}

	public void setOU_HAS_CHILDS(boolean oU_HAS_CHILDS) {
		OU_HAS_CHILDS = oU_HAS_CHILDS;
	}
}
