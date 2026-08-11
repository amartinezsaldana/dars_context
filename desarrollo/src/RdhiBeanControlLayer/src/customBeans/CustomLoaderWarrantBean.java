package customBeans;

import java.sql.Blob;

import hibernateBeans.Hi1RequestsBean;

public class CustomLoaderWarrantBean {

	private int WARRANT_PK_ID;
	private String CSP_ALIAS;
	private int COURT_ID;
	private int PROCEDURE_TYPE_ID;
	private String NUM_REF_INTERNA;
	private String WARRANT_ID_XML;
	private String WARRANT_FILENAME;
	
	private int WARRANT_EDITING_ID_TO_FILTER;
	
	private int COUNTRY_ID;
	private String COD_GRUPO;
	private int CSP_ID;
	private String LEA_ALIAS;
	private String PROVINCE_CODE;
	private int TOWN_ID;
	private String WARRANT_DOCUMENT_DATE;
	private int WARRANT_ATTACHMENT_ID;
	private String PROCEDURE_NUMBER;
	
	public int getWARRANT_PK_ID(){
		return WARRANT_PK_ID;
	}
	
	public void setWARRANT_PK_ID(int wARRANT_PK_ID){
		WARRANT_PK_ID = wARRANT_PK_ID;
	}
	
	public String getCSP_ALIAS(){
		return CSP_ALIAS;
	}
	
	public void setCSP_ALIAS(String cSP_ALIAS){
		CSP_ALIAS = cSP_ALIAS;
	}
	
	public int getCOURT_ID(){
		return COURT_ID;
	}
	
	public void setCOURT_ID(int cOURT_ID){
		COURT_ID = cOURT_ID;
	}
	
	public int getPROCEDURE_TYPE_ID(){
		return PROCEDURE_TYPE_ID;
	}
	
	public void setPROCEDURE_TYPE_ID(int pROCEDURE_TYPE_ID){
		PROCEDURE_TYPE_ID = pROCEDURE_TYPE_ID;
	}
	
	public String getWARRANT_ID_XML(){
		return WARRANT_ID_XML;
	}
	
	public void setWARRANT_ID_XML(String wARRANT_ID_XML){
		WARRANT_ID_XML = wARRANT_ID_XML;
	}
	
	public String getWARRANT_FILENAME(){
		return WARRANT_FILENAME;
	}
	
	public void setWARRANT_FILENAME(String wARRANT_FILENAME){
		WARRANT_FILENAME = wARRANT_FILENAME;
	}
	
	public String getNUM_REF_INTERNA(){
		return NUM_REF_INTERNA;
	}
	
	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA){
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}

	public int getWARRANT_EDITING_ID_TO_FILTER(){
		return WARRANT_EDITING_ID_TO_FILTER;
	}
	
	public void setWARRANT_EDITING_ID_TO_FILTER(int wARRANT_EDITING_ID_TO_FILTER){
		WARRANT_EDITING_ID_TO_FILTER = wARRANT_EDITING_ID_TO_FILTER;
	}
	
	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(int cOUNTRY_ID) {
		COUNTRY_ID = cOUNTRY_ID;
	}
	
	public String getCOD_GRUPO(){
		return COD_GRUPO;
	}
	
	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public String getLEA_ALIAS() {
		return LEA_ALIAS;
	}

	public void setLEA_ALIAS(String lEA_ALIAS) {
		LEA_ALIAS = lEA_ALIAS;
	}

	public String getPROVINCE_CODE() {
		return PROVINCE_CODE;
	}

	public void setPROVINCE_CODE(String pROVINCE_CODE) {
		PROVINCE_CODE = pROVINCE_CODE;
	}

	public int getTOWN_ID() {
		return TOWN_ID;
	}

	public void setTOWN_ID(int tOWN_ID) {
		TOWN_ID = tOWN_ID;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID) {
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

}