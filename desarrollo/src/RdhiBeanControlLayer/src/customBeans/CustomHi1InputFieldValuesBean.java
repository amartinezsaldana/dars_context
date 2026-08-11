package customBeans;

import hibernateBeans.Hi1InputFieldValuesBean;

public class CustomHi1InputFieldValuesBean extends Hi1InputFieldValuesBean {

	public String INPUT_FIELD_VALUE;
	public int INTERCEPTION_CRITERIA_ID;
	
	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}
	
	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int iNTERCEPTION_CRITERIA_ID) {
		INTERCEPTION_CRITERIA_ID = iNTERCEPTION_CRITERIA_ID;
	}
	
}
