// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class ResponsesBean  {


     private long RESPONSE_ID;
     private long SENT_REQUEST_PK_ID;
     private String RESPONSE_RECEPTION_DATE;
     private long RESPONSE_STATUS_ID;
     private long RESPONSE_TYPE;
     private String RESPONSE_FILENAME;
     private long DATA_HEADER_ID;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_PROCESS_STATE_ID;
     private String FILEPATH;

    public ResponsesBean() {
    }

	
    public ResponsesBean(long RESPONSE_ID, long SENT_REQUEST_PK_ID, String RESPONSE_RECEPTION_DATE, long RESPONSE_TYPE, String RESPONSE_FILENAME) {
        this.RESPONSE_ID = RESPONSE_ID;
        this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
        this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
        this.RESPONSE_TYPE = RESPONSE_TYPE;
        this.RESPONSE_FILENAME = RESPONSE_FILENAME;
    }
    public ResponsesBean(long RESPONSE_ID, long SENT_REQUEST_PK_ID, String RESPONSE_RECEPTION_DATE, long RESPONSE_STATUS_ID, long RESPONSE_TYPE, String RESPONSE_FILENAME, long DATA_HEADER_ID, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_PROCESS_STATE_ID, String FILEPATH) {
       this.RESPONSE_ID = RESPONSE_ID;
       this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
       this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
       this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
       this.RESPONSE_TYPE = RESPONSE_TYPE;
       this.RESPONSE_FILENAME = RESPONSE_FILENAME;
       this.DATA_HEADER_ID = DATA_HEADER_ID;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
       this.FILEPATH = FILEPATH;
    }
   
    public long getRESPONSE_ID() {
			     return RESPONSE_ID;

    }
    
    public void setRESPONSE_ID(long RESPONSE_ID) {
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public long getSENT_REQUEST_PK_ID() {
			     return SENT_REQUEST_PK_ID;

    }
    
    public void setSENT_REQUEST_PK_ID(long SENT_REQUEST_PK_ID) {
        this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
    }
    public String getRESPONSE_RECEPTION_DATE() {
			 	 return Utiles.esNulo(RESPONSE_RECEPTION_DATE);

    }
    
    public void setRESPONSE_RECEPTION_DATE(String RESPONSE_RECEPTION_DATE) {
        this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
    }
    public long getRESPONSE_STATUS_ID() {
			     return RESPONSE_STATUS_ID;

    }
    
    public void setRESPONSE_STATUS_ID(long RESPONSE_STATUS_ID) {
        this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
    }
    public long getRESPONSE_TYPE() {
			     return RESPONSE_TYPE;

    }
    
    public void setRESPONSE_TYPE(long RESPONSE_TYPE) {
        this.RESPONSE_TYPE = RESPONSE_TYPE;
    }
    public String getRESPONSE_FILENAME() {
			 	 return Utiles.esNulo(RESPONSE_FILENAME);

    }
    
    public void setRESPONSE_FILENAME(String RESPONSE_FILENAME) {
        this.RESPONSE_FILENAME = RESPONSE_FILENAME;
    }
    public long getDATA_HEADER_ID() {
			     return DATA_HEADER_ID;

    }
    
    public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
        this.DATA_HEADER_ID = DATA_HEADER_ID;
    }
    public String getADDITIONAL_OTHER_INFO() {
			 	 return Utiles.esNulo(ADDITIONAL_OTHER_INFO);

    }
    
    public void setADDITIONAL_OTHER_INFO(String ADDITIONAL_OTHER_INFO) {
        this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
    }
    public String getADDITIONAL_CONTACT_INFO() {
			 	 return Utiles.esNulo(ADDITIONAL_CONTACT_INFO);

    }
    
    public void setADDITIONAL_CONTACT_INFO(String ADDITIONAL_CONTACT_INFO) {
        this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
    }
    public long getRESPONSE_PROCESS_STATE_ID() {
			     return RESPONSE_PROCESS_STATE_ID;

    }
    
    public void setRESPONSE_PROCESS_STATE_ID(long RESPONSE_PROCESS_STATE_ID) {
        this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
    }
    public String getFILEPATH() {
			 	 return Utiles.esNulo(FILEPATH);

    }
    
    public void setFILEPATH(String FILEPATH) {
        this.FILEPATH = FILEPATH;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
				    SENT_REQUEST_PK_ID = Utiles.getParameter(req,"SENT_REQUEST_PK_ID"+Utiles.esNulo(sufix));
				    RESPONSE_RECEPTION_DATE = Utiles.getParameter(req,"RESPONSE_RECEPTION_DATE"+Utiles.esNulo(sufix));
				    RESPONSE_STATUS_ID = Utiles.getParameter(req,"RESPONSE_STATUS_ID"+Utiles.esNulo(sufix));
				    RESPONSE_TYPE = Utiles.getParameter(req,"RESPONSE_TYPE"+Utiles.esNulo(sufix));
				    RESPONSE_FILENAME = Utiles.getParameter(req,"RESPONSE_FILENAME"+Utiles.esNulo(sufix));
				    DATA_HEADER_ID = Utiles.getParameter(req,"DATA_HEADER_ID"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_PROCESS_STATE_ID = Utiles.getParameter(req,"RESPONSE_PROCESS_STATE_ID"+Utiles.esNulo(sufix));
				    FILEPATH = Utiles.getParameter(req,"FILEPATH"+Utiles.esNulo(sufix));
}
	
}


