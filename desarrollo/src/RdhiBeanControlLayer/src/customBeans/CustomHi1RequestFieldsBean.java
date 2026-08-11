package customBeans;

import hibernateBeans.Hi1RequestsBean;

public class CustomHi1RequestFieldsBean extends Hi1RequestsBean {
	
	private String EMAIL;
	private String INPUT_FIELD_VALUE;
	private String TI_VALUE;
	
	public String getEMAIL(){
		return EMAIL;
	}
	
	public void setEMAIL(String eMAIL){
		EMAIL = eMAIL;
	}

	public String getINPUT_FIELD_VALUE(){
		return INPUT_FIELD_VALUE;
	}
	
	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE){
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}
	
	public String getTI_VALUE(){
		return TI_VALUE;
	}
	
	public void setTI_VALUE(String tI_VALUE){
		TI_VALUE = tI_VALUE;
	}

}
