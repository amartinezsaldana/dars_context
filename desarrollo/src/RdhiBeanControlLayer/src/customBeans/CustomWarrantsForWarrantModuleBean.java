package customBeans;

import hibernateBeans.WarrantsBean;

public class CustomWarrantsForWarrantModuleBean extends WarrantsBean {
	
	private int WARRANT_PK_ID;
	private String PROCEDURE_NUMBER;
	private String NUM_REF_INTERNA;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private String WARRANT_FILENAME;
	private int WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_REQUEST_TYPE_NAME;
	private int WARRANT_STATE_ID;
	private String WARRANT_STATE_NAME;
	private String ORIGINAL_WARRANT_DATE;
	private int WARRANT_ATTACHMENT_ID;
	private String COD_GRUPO;
	private String PROCEDURE_TYPE_DESC;
	private String COURT_DESC;
	
	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getWARRANT_PK_ID(){
		return WARRANT_PK_ID;
	}
	
	public void setWARRANT_PK_ID(int wARRANT_PK_ID){
		WARRANT_PK_ID = wARRANT_PK_ID;
	}
	
	public String getPROCEDURE_NUMBER(){
		return PROCEDURE_NUMBER;
	}
	
	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER){
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}
	
	public String getWARRANT_ID_XML(){
		return WARRANT_ID_XML;
	}
	
	public void setWARRANT_ID_XML(String wARRANT_ID_XML){
		WARRANT_ID_XML = wARRANT_ID_XML;
	}
	
	public String getNUM_REF_INTERNA(){
		return NUM_REF_INTERNA;
	}
	
	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA){
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}
	
	public String getWARRANT_CREATION_DATE(){
		return WARRANT_CREATION_DATE;
	}
	
	public void setWARRANT_CREATION_DATE(String wARRANT_CREATION_DATE){
		WARRANT_CREATION_DATE = wARRANT_CREATION_DATE;
	}
	
	public String getCSP_ALIAS(){
		return CSP_ALIAS;
	}
	
	public void setCSP_ALIAS(String cSP_ALIAS){
		CSP_ALIAS = cSP_ALIAS;
	}
	
	public String getCSP_SHOW(){
		return CSP_SHOW;
	}
	
	public void setCSP_SHOW(String cSP_SHOW){
		CSP_SHOW = cSP_SHOW;
	}
	
	public String getWARRANT_FILENAME(){
		return WARRANT_FILENAME;
	}
	
	public void setWARRANT_FILENAME(String wARRANT_FILENAME){
		WARRANT_FILENAME = wARRANT_FILENAME;
	}
	
	public int getWARRANT_REQUEST_TYPE_ID(){
		return WARRANT_REQUEST_TYPE_ID;
	}	
	
	public void setWARRANT_REQUEST_TYPE_ID(int wARRANT_REQUEST_TYPE_ID){
		WARRANT_REQUEST_TYPE_ID = wARRANT_REQUEST_TYPE_ID;
	}
	
	public String getWARRANT_REQUEST_TYPE_NAME(){
		return WARRANT_REQUEST_TYPE_NAME;
	}	
	
	public void setWARRANT_REQUEST_TYPE_NAME(String wARRANT_REQUEST_TYPE_NAME){
		WARRANT_REQUEST_TYPE_NAME = wARRANT_REQUEST_TYPE_NAME;
	}
	
	public int getWARRANT_STATE_ID(){
		return WARRANT_STATE_ID;
	}
	
	public void setWARRANT_STATE_NAME(int wARRANT_STATE_ID){
		WARRANT_STATE_ID = wARRANT_STATE_ID;
	}
	
	public String getWARRANT_STATE_NAME(){
		return WARRANT_STATE_NAME;
	}
	
	public void setWARRANT_STATE_NAME(String wARRANT_STATE_NAME){
		WARRANT_STATE_NAME = wARRANT_STATE_NAME;
	}
	
	public String getORIGINAL_WARRANT_DATE(){
		return ORIGINAL_WARRANT_DATE;
	}
	
	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE){
		ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}
	
	public int getWARRANT_ATTACHMENT_ID(){
		return WARRANT_ATTACHMENT_ID;
	}
	
	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID){
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}
	
	public String getPROCEDURE_TYPE_DESC() {
		return PROCEDURE_TYPE_DESC;
	}

	public void setPROCEDURE_TYPE_DESC(String pROCEDURE_TYPE_DESC) {
		PROCEDURE_TYPE_DESC = pROCEDURE_TYPE_DESC;
	}
	
	public String getCOURT_DESC() {
		return COURT_DESC;
	}

	public void setCOURT_DESC(String cOURT_DESC) {
		COURT_DESC = cOURT_DESC;
	}
	
	public boolean compare(WarrantsBean Object) throws Exception {
		if (this.getWARRANT_PK_ID() != Object.getWARRANT_PK_ID()) {
			return false;
		}
		return true;
	}

}
