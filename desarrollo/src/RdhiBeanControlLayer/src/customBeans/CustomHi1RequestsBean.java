package customBeans;

import utilities.Utiles;
import hibernateBeans.Hi1RequestsBean;

public class CustomHi1RequestsBean extends Hi1RequestsBean {
	
	private int HI1_REQUEST_PK_ID;
	private int WARRANT_ATTACHMENT_ID;
	private String USER_NAME;
	private String CSP_MESSAGE;
	private String LIID;
	private String WARRANT_CREATION_DATE;
	private String WARRANT_DOCUMENT_DATE;
	private String ORIGINAL_WARRANT_DATE;
	private int INPUT_FIELD_ID;
	private String NUM_REF_INTERNA;
	private int CSP_ID;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private int CSP_STANDARD;
	private String COD_GRUPO;
	private String COMMENTS_TO_ADMIN;
	private int INTERCEPTION_MODE_ID;
	private int DELIVERY_AUDIO_TYPE_ID;
	private int HI1_PRIORITY_ID;
	private String HI1_PRIORITY_DESC;
	private int HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;
	private int NETWORK_ID;
	private String PROCEDURE_NUMBER;
	private String WARRANT_ID_XML;
	private int WARRANT_ID;
	private String REJECTION_CAUSE;
	private int HI_STATE_ID;
	private String HI_STATE_SHOW;
	private String CREATION_DATE;
	private String START_DATE;
	private String END_DATE;
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_TYPE_VALUE;
	private String HI1_REQUEST_TYPE_NAME;
	private int HI1_REQUEST_TYPE_ID;
	private String START_HOUR;
	private String END_HOUR;
	private int CR_ID;
	private String CR_SHOW;
	private int CSP_STATUS_ID;
	private int WMS_STATUS_ID;
	private int MC_STATUS_ID;
	private String LEA_ALIAS;
	private int API_STATUS_ID;
	private String CSP_STATUS_SHOW;
	private String WMS_STATUS_SHOW;
	private String MC_STATUS_SHOW;
	
	public int getHI1_REQUEST_PK_ID(){
		return HI1_REQUEST_PK_ID;
	}
	
	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID){
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}
	
	public int getWARRANT_ATTACHMENT_ID(){
		return WARRANT_ATTACHMENT_ID;
	}
	
	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID){
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}
	
	public String getUSER_NAME(){
		return USER_NAME;
	}
	
	public void setUSER_NAME(String uSER_NAME){
		USER_NAME = uSER_NAME;
	}
	
	public String getLIID(){
		return LIID;
	}
	
	public void setLIID(String lIID){
		LIID = lIID;
	}
	
	public String getWARRANT_CREATION_DATE() {
		return Utiles.esNulo(WARRANT_CREATION_DATE);
	}

	public void setWARRANT_CREATION_DATE(String wARRANT_CREATION_DATE) {
		this.WARRANT_CREATION_DATE = wARRANT_CREATION_DATE;
	}
	
	public String getORIGINAL_WARRANT_DATE() {
		return Utiles.esNulo(ORIGINAL_WARRANT_DATE);
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		this.ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}
	
	public int getINPUT_FIELD_ID(){
		return INPUT_FIELD_ID;
	}
	
	public void setINPUT_FIELD_ID(int iNPUT_FIELD_ID){
		INPUT_FIELD_ID = iNPUT_FIELD_ID;
	}
	
	public String getNUM_REF_INTERNA() {
		return Utiles.esNulo(NUM_REF_INTERNA);
	}

	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		this.NUM_REF_INTERNA = nUM_REF_INTERNA;
	}
	
	public int getCSP_ID(){
		return CSP_ID;
	}
	
	public void setCSP_ID(int cSP_ID){
		CSP_ID = cSP_ID;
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
	
	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int cSP_STANDARD) {
		CSP_STANDARD = cSP_STANDARD;
	}
	
	public String getCOD_GRUPO(){
		return COD_GRUPO;
	}
	
	public void setCOD_GRUPO(String cOD_GRUPO){
		COD_GRUPO = cOD_GRUPO;
	}
	
	public String getCOMMENTS_TO_ADMIN(){
		return COMMENTS_TO_ADMIN;
	}
	
	public void setCOMMENTS_TO_ADMIN(String cOMMENTS_TO_ADMIN){
		COMMENTS_TO_ADMIN = cOMMENTS_TO_ADMIN;
	}
	
	public int getINTERCEPTION_MODE_ID(){
		return INTERCEPTION_MODE_ID;
	}
	
	public void setINTERCEPTION_MODE_ID(int iNTERCEPTION_MODE_ID){
		INTERCEPTION_MODE_ID = iNTERCEPTION_MODE_ID;
	}
	
	public int getDELIVERY_AUDIO_TYPE_ID(){
		return DELIVERY_AUDIO_TYPE_ID;
	}
	
	public void setDELIVERY_AUDIO_TYPE_ID(int dELIVERY_AUDIO_TYPE_ID){
		DELIVERY_AUDIO_TYPE_ID = dELIVERY_AUDIO_TYPE_ID;
	}
	
	public int getHI1_PRIORITY_ID(){
		return HI1_PRIORITY_ID;
	}
	
	public void setHI1_PRIORITY_ID(int hI1_PRIORITY_ID){
		HI1_PRIORITY_ID = hI1_PRIORITY_ID;
	}
	
	public String getHI1_PRIORITY_DESC(){
		return HI1_PRIORITY_DESC;
	}
	
	public void setHI1_PRIORITY_DESC(String hI1_PRIORITY_DESC){
		HI1_PRIORITY_DESC = hI1_PRIORITY_DESC;
	}
	
	public int getHI1_FILE_TYPE_ID(){
		return HI1_FILE_TYPE_ID;
	}
	
	public void setHI1_FILE_TYPE_ID(int hI1_FILE_TYPE_ID){
		HI1_FILE_TYPE_ID = hI1_FILE_TYPE_ID;
	}
	
	public String getHI1_FILE_TYPE_DESC(){
		return HI1_FILE_TYPE_DESC;
	}
	
	public void setHI1_FILE_TYPE_DESC(String hI1_FILE_TYPE_DESC){
		HI1_FILE_TYPE_DESC = hI1_FILE_TYPE_DESC;
	}
	
	public int getNETWORK_ID(){
		return NETWORK_ID;
	}
	
	public void setNETWORK_ID(int nETWORK_ID){
		NETWORK_ID = nETWORK_ID;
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
	
	public int getWARRANT_ID(){
		return WARRANT_ID;
	}
	
	public void setWARRANT_ID(int wARRANT_ID){
		WARRANT_ID = wARRANT_ID;
	}
	
	public String getREJECTION_CAUSE(){
		return REJECTION_CAUSE;
	}
	
	public void setREJECTION_CAUSE(String rEJECTION_CAUSE){
		REJECTION_CAUSE = rEJECTION_CAUSE;
	}
	
	public int getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(int HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}
	
	public String getHI_STATE_SHOW(){
		return HI_STATE_SHOW;
	}
	
	public void setHI_STATE_SHOW(String hI_STATE_SHOW){
		HI_STATE_SHOW = hI_STATE_SHOW;
	}
	
	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}
	
	public String getSTART_DATE() {
		return Utiles.esNulo(START_DATE);
	}

	public void setSTART_DATE(String START_DATE) {
		this.START_DATE = START_DATE;
	}

	public String getEND_DATE() {
		return Utiles.esNulo(END_DATE);
	}

	public void setEND_DATE(String END_DATE) {
		this.END_DATE = END_DATE;
	}
	
	public String getINPUT_FIELD_VALUE(){
		return INPUT_FIELD_VALUE;
	}
	
	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE){
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}
	
	public int getINTERCEPTION_CRITERIA_ID(){
		return INTERCEPTION_CRITERIA_ID;
	}
	
	public void setINTERCEPTION_CRITERIA_ID(int iNTERCEPTION_CRITERIA_ID){
		INTERCEPTION_CRITERIA_ID = iNTERCEPTION_CRITERIA_ID;
	}
	
	public int getINPUT_FIELD_TYPE_ID(){
		return INPUT_FIELD_TYPE_ID;
	}
	
	public void setINPUT_FIELD_TYPE_ID(int iNPUT_FIELD_TYPE_ID){
		INPUT_FIELD_TYPE_ID = iNPUT_FIELD_TYPE_ID;
	}
	
	public String getINPUT_FIELD_TYPE_VALUE(){
		return INPUT_FIELD_TYPE_VALUE;
	}
	
	public void setINPUT_FIELD_TYPE_VALUE(String iNPUT_FIELD_TYPE_VALUE){
		INPUT_FIELD_TYPE_VALUE = iNPUT_FIELD_TYPE_VALUE;
	}
	
	public String getHI1_REQUEST_TYPE_NAME(){
		return HI1_REQUEST_TYPE_NAME;
	}
	
	public void setHI1_REQUEST_TYPE_NAME(String hI1_REQUEST_TYPE_NAME){
		HI1_REQUEST_TYPE_NAME = hI1_REQUEST_TYPE_NAME;
	}
	
	public int getHI1_REQUEST_TYPE_ID(){
		return HI1_REQUEST_TYPE_ID;
	}
	
	public void setHI1_REQUEST_TYPE_ID(int hI1_REQUEST_TYPE_ID){
		HI1_REQUEST_TYPE_ID = hI1_REQUEST_TYPE_ID;
	}
	
	public String getSTART_HOUR() {
		return Utiles.esNulo(START_HOUR);
	}

	public void setSTART_HOUR(String START_HOUR) {
		this.START_HOUR = START_HOUR;
	}

	public String getEND_HOUR() {
		return Utiles.esNulo(END_HOUR);
	}

	public void setEND_HOUR(String END_HOUR) {
		this.END_HOUR = END_HOUR;
	}
	
	public int getCR_ID(){
		return CR_ID;
	}
	
	public void setCR_ID(int cR_ID){
		CR_ID = cR_ID;
	}
	
	public String getCR_SHOW(){
		return CR_SHOW;
	}
	
	public void setCR_SHOW(String cR_SHOW){
		CR_SHOW = cR_SHOW;
	}
	
	public String getCSP_MESSAGE(){
		return CSP_MESSAGE;
	}
	
	public void setCSP_MESSAGE(String cSP_MESSAGE){
		CSP_MESSAGE = cSP_MESSAGE;
	}
	
	public int getCSP_STATUS_ID(){
		return CSP_STATUS_ID;
	}
	
	public void setCSP_STATUS_ID(int cSP_STATUS_ID){
		CSP_STATUS_ID = cSP_STATUS_ID;
	}

	public int getWMS_STATUS_ID(){
		return WMS_STATUS_ID;
	}
	
	public void setWMS_STATUS_ID(int wMS_STATUS_ID){
		WMS_STATUS_ID = wMS_STATUS_ID;
	}
	
	public int getMC_STATUS_ID(){
		return MC_STATUS_ID;
	}
	
	public void setMC_STATUS_ID(int mC_STATUS_ID){
		MC_STATUS_ID = mC_STATUS_ID;
	}
	
	public String getLEA_ALIAS(){
		return LEA_ALIAS;
	}
	
	public void setLEA_ALIAS(String lEA_ALIAS){
		LEA_ALIAS = lEA_ALIAS;
	}

	public int getAPI_STATUS_ID() {
		return API_STATUS_ID;
	}

	public void setAPI_STATUS_ID(int aPI_STATUS_ID) {
		API_STATUS_ID = aPI_STATUS_ID;
	}

	public String getCSP_STATUS_SHOW() {
		return CSP_STATUS_SHOW;
	}

	public void setCSP_STATUS_SHOW(String cSP_STATUS_SHOW) {
		CSP_STATUS_SHOW = cSP_STATUS_SHOW;
	}

	public String getWMS_STATUS_SHOW() {
		return WMS_STATUS_SHOW;
	}

	public void setWMS_STATUS_SHOW(String wMS_STATUS_SHOW) {
		WMS_STATUS_SHOW = wMS_STATUS_SHOW;
	}

	public String getMC_STATUS_SHOW() {
		return MC_STATUS_SHOW;
	}

	public void setMC_STATUS_SHOW(String mC_STATUS_SHOW) {
		MC_STATUS_SHOW = mC_STATUS_SHOW;
	}
	
	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

}
