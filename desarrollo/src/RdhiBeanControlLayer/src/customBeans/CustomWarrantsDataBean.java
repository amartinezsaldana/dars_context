package customBeans;

import hibernateBeans.WarrantsBean;

public class CustomWarrantsDataBean extends WarrantsBean {

	private int PROVINCE_ID;
	private int TOWN_ID;
	private String WARRANT_FILENAME;
	private String COD_GRUPO;
	private String WARRANT_ID_XML;
	private String LEA_ALIAS;
	
	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getPROVINCE_ID(){
		return PROVINCE_ID;
	}
	
	public void setPROVINCE_ID(int pROVINCE_ID){
		PROVINCE_ID = pROVINCE_ID;
	}
	
	public int getTOWN_ID(){
		return TOWN_ID;
	}
	
	public void setTOWN_ID(int tOWN_ID){
		TOWN_ID = tOWN_ID;
	}
	
	public String getWARRANT_FILENAME(){
		return WARRANT_FILENAME;
	}
	
	public void setWARRANT_FILENAME(String wARRANT_FILENAME){
		WARRANT_FILENAME = wARRANT_FILENAME;
	}

	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}

	public void setWARRANT_ID_XML(String wARRANT_ID_XML) {
		WARRANT_ID_XML = wARRANT_ID_XML;
	}
	
	public String getLEA_ALIAS() {
		return LEA_ALIAS;
	}

	public void setLEA_ALIAS(String lEA_ALIAS) {
		LEA_ALIAS = lEA_ALIAS;
	}	
}
