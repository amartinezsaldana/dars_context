package customDaos;

import hibernateDaos.UserActionsDAO;

@SuppressWarnings("serial")
public class CustomUserActionsDAO extends UserActionsDAO {

	public String getSelectByUserActionAttrName() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".USER_ACTION_ATTR_NAME='"
				+ this.getUSER_ACTION_ATTR_NAME() + "'";
		return select;
	}
	
	public String getSelect(){
		if(select == null || select.isEmpty()){
			super.getSelect();
		}
		return select;
	}
}
