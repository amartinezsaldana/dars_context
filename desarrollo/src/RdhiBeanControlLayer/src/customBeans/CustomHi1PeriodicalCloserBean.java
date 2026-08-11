package customBeans;

import hibernateBeans.Hi1RequestsBean;

public class CustomHi1PeriodicalCloserBean extends Hi1RequestsBean {

	private int HI1_REQUEST_PK_ID;
	private String LIID;
	private int HI1_FILE_TYPE_ID;
	private String END_DATE;
	private String CREATION_DATE;
	
	public int getHI1_REQUEST_PK_ID(){
		return HI1_REQUEST_PK_ID;
	}
	
	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID){
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}
	
	public String getLIID(){
		return LIID;
	}
	
	public void setLIID(String lIID){
		LIID = lIID;
	}
	
	public int getHI1_FILE_TYPE_ID(){
		return HI1_FILE_TYPE_ID;
	}
	
	public void setHI1_FILE_TYPE_ID(int hI1_FILE_TYPE_ID){
		HI1_FILE_TYPE_ID = hI1_FILE_TYPE_ID;
	}
	
	public String getEND_DATE(){
		return END_DATE;
	}
	
	public void setEND_DATE(String eND_DATE){
		END_DATE = eND_DATE;
	}
	
	public String getCREATION_DATE(){
		return CREATION_DATE;
	}
	
	public void setCREATION_DATE(String cREATION_DATE){
		CREATION_DATE = cREATION_DATE;
	}
	
	
}
