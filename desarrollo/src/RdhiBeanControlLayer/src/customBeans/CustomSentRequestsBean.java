package customBeans;

import hibernateBeans.SentRequestsBean;

/**
 * Bean para mostrar la informacion de las peticiones en el grid
 * 
 * @author DARS
 *
 */
public class CustomSentRequestsBean extends SentRequestsBean{
	private String REQUEST_NUMBER;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private int CSP_ID;
	private int CSP_STANDARD;
	private String CSP_HOST_ALIAS;
	private String INPUT_FIELD_VALUE;
	//Valor de la descripci�n del tipo de input field
	private String IN_FIELD_TYPE_VALUE;
	private String IN_FIELD_TYPE_SHOW;
	private String FLOW_STATE_SHOW;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private String WARRANT_DOCUMENT_DATE;
	private int WARRANT_PK_ID;
	private String PROCEDURE_NUMBER;
	private String NUM_REF_INTERNA;
	private String REQUEST_STATUS_ID; //Se a�ade el ID para obtenerlo en la columna del grid correspondiente
	private String REQUEST_STATUS_NAME;
	private String REQUEST_STATUS_SHOW;
	private String QTIP;
	private int IN_FIELD_TYPE_ID;
	private int REQ_RSP_DATA_TYPE_ID;
	private String HI_STATE_SHOW;
	private String PRIORITY_DESC;
	private String START_HOUR;
	private String END_HOUR;
	private String ORIGINAL_WARRANT_DATE;
	private String USER_NAME;
	private String CATALOGUE_REQUEST_SHOW;
	private String CR_PREALTA;
	private String READABLE_COD_GRUPO;
//	private int CO001_PROCESS_ID;
	public CustomSentRequestsBean() {
	}

	public CustomSentRequestsBean(int SENT_REQUEST_PK_ID, String REQUEST_NUMBER, int SENT_REQUEST_ID, int CR_ID,
			int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String USER_NAME, String CREATION_DATE, String MODIFICATION_DATE,
			int RDHI_STATE, int FLOW_STATE_ID, int DATA_HEADER_ID,
			int PRIORITY_ID, int ADDITIONAL_ATTACHMENT_ID,
			String BEFORE_REQUEST_ID, String DELIVERY_POINT_HIA,
			String DELIVERY_POINT_HIB, String RD_HEADER_ID, String COMMENTS, String COD_GRUPO, int DILIG_PREV_ID,
			String REJECTION_CAUSE, String EDITING_USER_NAME, int WARRANT_ATTACHMENT_ID, String COMMENTS_TO_ADMIN, String FILEPATH, String FILENAME,int IS_DELETED,String CATALOGUE_REQUEST_SHOW, String CR_PREALTA, int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
			//String REJECTION_CAUSE, String EDITING_USER_NAME, int WARRANT_ATTACHMENT_ID, String COMMENTS_TO_ADMIN, String FILEPATH, String FILENAME,int IS_DELETED,String CATALOGUE_REQUEST_SHOW, String CR_PREALTA, int AD_H_NODE_ID) {
		super(SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE, USER_NAME,
				CREATION_DATE, MODIFICATION_DATE, RDHI_STATE, FLOW_STATE_ID,
				DATA_HEADER_ID, PRIORITY_ID, ADDITIONAL_ATTACHMENT_ID,
				BEFORE_REQUEST_ID, DELIVERY_POINT_HIA, DELIVERY_POINT_HIB,
				RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID,
				REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN, FILEPATH, FILENAME, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID, NIV);
				//REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN, FILEPATH, FILENAME, IS_DELETED, AD_H_NODE_ID);
	}
	public CustomSentRequestsBean(int SENT_REQUEST_PK_ID, String REQUEST_NUMBER, int SENT_REQUEST_ID, int CR_ID,
			int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String CREATION_DATE, int DATA_HEADER_ID, int PRIORITY_ID,
			String RD_HEADER_ID, int WARRANT_ATTACHMENT_ID, int IS_DELETED, int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
			//String RD_HEADER_ID, int WARRANT_ATTACHMENT_ID, int IS_DELETED) {
		super(SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE,
				CREATION_DATE, RD_HEADER_ID, RD_HEADER_ID, DATA_HEADER_ID, PRIORITY_ID, CO001_PROCESS_ID, CO001_PROCESS_ID, CO001_PROCESS_ID, RD_HEADER_ID,  REQUEST_NUMBER,  
				  RD_HEADER_ID, RD_HEADER_ID, RD_HEADER_ID, RD_HEADER_ID, RD_HEADER_ID, WARRANT_ATTACHMENT_ID,   RD_HEADER_ID, RD_HEADER_ID, IS_DELETED, RD_HEADER_ID, RD_HEADER_ID, RD_HEADER_ID, AD_H_NODE_ID, CO001_PROCESS_ID, CO001_PROCESS_ID, NIV);
		//CREATION_DATE, DATA_HEADER_ID, PRIORITY_ID, RD_HEADER_ID, REQUEST_NUMBER, WARRANT_ATTACHMENT_ID, IS_DELETED);
	}

	public CustomSentRequestsBean(String rEQUEST_NUMBER, String cSP_ALIAS, int cSP_STANDARD, String cSP_HOST_ALIAS, String cSP_SHOW,
			 String iNPUT_FIELD_VALUE, String fLOW_STATE_SHOW, String wARRANT_ID_XML, String pROCEDURE_NUMBER, String rEQUEST_STATUS_NAME, String rEQUEST_STATUS_ID, String nUM_REF_INTERNA
			 , String uSER_NAME) {
		super();
		REQUEST_NUMBER = rEQUEST_NUMBER;
		CSP_ALIAS = cSP_ALIAS;
		CSP_SHOW = cSP_SHOW;
		CSP_STANDARD = cSP_STANDARD;
		CSP_HOST_ALIAS = cSP_HOST_ALIAS;
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
		FLOW_STATE_SHOW = fLOW_STATE_SHOW;
		WARRANT_ID_XML = wARRANT_ID_XML;
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
		NUM_REF_INTERNA = nUM_REF_INTERNA;
		REQUEST_STATUS_NAME = rEQUEST_STATUS_NAME;
		REQUEST_STATUS_ID = rEQUEST_STATUS_ID;		
		USER_NAME = uSER_NAME;
	}

	public String getREQUEST_NUMBER() {
		return REQUEST_NUMBER;
	}

	public void setREQUEST_NUMBER(String rEQUEST_NUMBER) {
		REQUEST_NUMBER = rEQUEST_NUMBER;
	}

	public String getCSP_ALIAS() {
		return CSP_ALIAS;
	}

	public void setCSP_ALIAS(String cSP_ALIAS) {
		CSP_ALIAS = cSP_ALIAS;
	}

	public String getCSP_SHOW() {
		return CSP_SHOW;
	}

	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
	}
	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}

	public String getIN_FIELD_TYPE_VALUE() {
		return IN_FIELD_TYPE_VALUE;
	}

	public void setIN_FIELD_TYPE_VALUE(String iN_FIELD_TYPE_VALUE) {
		IN_FIELD_TYPE_VALUE = iN_FIELD_TYPE_VALUE;
	}
	
	public String getIN_FIELD_TYPE_SHOW() {
		return IN_FIELD_TYPE_SHOW;
	}

	public void setIN_FIELD_TYPE_SHOW(String iN_FIELD_TYPE_SHOW) {
		IN_FIELD_TYPE_SHOW = iN_FIELD_TYPE_SHOW;
	}

	public String getFLOW_STATE_SHOW() {
		return FLOW_STATE_SHOW;
	}

	public void setFLOW_STATE_SHOW(String fLOW_STATE_SHOW) {
		FLOW_STATE_SHOW = fLOW_STATE_SHOW;
	}

	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}

	public void setWARRANT_ID_XML(String wARRANT_ID_XML) {
		WARRANT_ID_XML = wARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return WARRANT_CREATION_DATE;
	}

	public void setWARRANT_CREATION_DATE(String wARRANT_CREATION_DATE) {
		WARRANT_CREATION_DATE = wARRANT_CREATION_DATE;
	}
	
	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}

	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}

	public String getREQUEST_STATUS_NAME() {
		return REQUEST_STATUS_NAME;
	}

	public void setREQUEST_STATUS_NAME(String rEQUEST_STATUS_NAME) {
		REQUEST_STATUS_NAME = rEQUEST_STATUS_NAME;
	}

	public String getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;
	}

	public void setREQUEST_STATUS_ID(String rEQUEST_STATUS_ID) {
		REQUEST_STATUS_ID = rEQUEST_STATUS_ID;
	}
	
	public String getQTIP() {
		return QTIP;
	}

	public void setQTIP(String qTIP) {
		QTIP = qTIP;
	}
	
	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(int iN_FIELD_TYPE_ID) {
		IN_FIELD_TYPE_ID = iN_FIELD_TYPE_ID;
	}

	public int getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;
	}

	public void setREQ_RSP_DATA_TYPE_ID(int rEQ_RSP_DATA_TYPE_ID) {
		REQ_RSP_DATA_TYPE_ID = rEQ_RSP_DATA_TYPE_ID;
	}

	public String getREQUEST_STATUS_SHOW() {
		return REQUEST_STATUS_SHOW;
	}

	public void setREQUEST_STATUS_SHOW(String rEQUEST_STATUS_SHOW) {
		REQUEST_STATUS_SHOW = rEQUEST_STATUS_SHOW;
	}
	
	public String getHI_STATE_SHOW() {
		return HI_STATE_SHOW;
	}

	public void setHI_STATE_SHOW(String hI_STATE_SHOW) {
		HI_STATE_SHOW = hI_STATE_SHOW;
	}
	
	public String getPRIORITY_DESC() {
		return PRIORITY_DESC;
	}

	public void setPRIORITY_DESC(String pRIORITY_DESC) {
		PRIORITY_DESC = pRIORITY_DESC;
	}
	
	public String getSTART_HOUR(){
		return START_HOUR;
	}
	
	public void setSTART_HOUR(String sTART_HOUR){
		START_HOUR = sTART_HOUR;
	}
	
	public String getEND_HOUR(){
		return END_HOUR;
	}
	
	public void setEND_HOUR(String eND_HOUR){
		END_HOUR = eND_HOUR;
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}
	
	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int cSP_STANDARD) {
		CSP_STANDARD = cSP_STANDARD;
	}

	public String getCSP_HOST_ALIAS() {
		return CSP_HOST_ALIAS;
	}

	public void setCSP_HOST_ALIAS(String cSP_HOST_ALIAS) {
		CSP_HOST_ALIAS = cSP_HOST_ALIAS;
	}
	
	public String getORIGINAL_WARRANT_DATE() {
		return ORIGINAL_WARRANT_DATE;
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}

	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}

	public void setWARRANT_PK_ID(int wARRANT_PK_ID) {
		WARRANT_PK_ID = wARRANT_PK_ID;
	}
	
	public String getCATALOGUE_REQUEST_SHOW() {
		return CATALOGUE_REQUEST_SHOW;
	}

	public void setCATALOGUE_REQUEST_SHOW(String cATALOGUE_REQUEST_SHOW) {
		CATALOGUE_REQUEST_SHOW = cATALOGUE_REQUEST_SHOW;
	}

	public String getCR_PREALTA() {
		return CR_PREALTA;
	}

	public void setCR_PREALTA(String cR_PREALTA) {
		CR_PREALTA = cR_PREALTA;
	}
	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

	public String getREADABLE_COD_GRUPO() {
		return READABLE_COD_GRUPO;
	}

	public void setREADABLE_COD_GRUPO(String rEADABLE_COD_GRUPO) {
		READABLE_COD_GRUPO = rEADABLE_COD_GRUPO;
	}

	//public int getCO001_PROCESS_ID() {
	//	return CO001_PROCESS_ID;
	//}
	//public void setCO001_PROCESS_ID(int cO001_PROCESS_ID) {
	//	CO001_PROCESS_ID = cO001_PROCESS_ID;
	//}
	

}
