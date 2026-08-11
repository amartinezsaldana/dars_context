package adBeans;

public class ADTreeNodeBean {
	private String TEXT_NODE;
	private String QTIP_NODE;
	private String ID_NODE;
	private String ICON_CLS_NODE;
	private int HAS_CHILDS;
	private int LEVEL_NODE;
	
	public ADTreeNodeBean() {
	}

	public ADTreeNodeBean(String tEXT_NODE, String qTIP_NODE,
			String iD_NODE, String iCON_CLS_NODE, int hAS_CHILDS,
			int lEVEL_NODE) {
		TEXT_NODE = tEXT_NODE;
		QTIP_NODE = qTIP_NODE;
		ID_NODE = iD_NODE;
		ICON_CLS_NODE = iCON_CLS_NODE;
		HAS_CHILDS = hAS_CHILDS;
		LEVEL_NODE = lEVEL_NODE;
	}

	public String getTEXT_NODE() {
		return TEXT_NODE;
	}

	public void setTEXT_NODE(String tEXT_NODE) {
		TEXT_NODE = tEXT_NODE;
	}

	public String getQTIP_NODE() {
		return QTIP_NODE;
	}

	public void setQTIP_NODE(String qTIP_NODE) {
		QTIP_NODE = qTIP_NODE;
	}

	public String getID_NODE() {
		return ID_NODE;
	}

	public void setID_NODE(String iD_NODE) {
		ID_NODE = iD_NODE;
	}

	public String getICON_CLS_NODE() {
		return ICON_CLS_NODE;
	}

	public void setICON_CLS_NODE(String iCON_CLS_NODE) {
		ICON_CLS_NODE = iCON_CLS_NODE;
	}

	public int getHAS_CHILDS() {
		return HAS_CHILDS;
	}

	public void setHAS_CHILDS(int hAS_CHILDS) {
		HAS_CHILDS = hAS_CHILDS;
	}

	public int getLEVEL_NODE() {
		return LEVEL_NODE;
	}

	public void setLEVEL_NODE(int lEVEL_NODE) {
		LEVEL_NODE = lEVEL_NODE;
	}
}
