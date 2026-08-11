// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class ReceivedErrorsBean  {


     private long RECEIVED_ERROR_ID;
     private String RECEIVED_ERROR_FILENAME;
     private String RECEIVED_ERROR_ERROR_DATE;
     private String RECEIVED_ERROR_INFORMATION;
     private String RECEIVED_ERROR_CONTACT_INFO;
     private long RECEIVED_ERROR_TYPE_ID;
     private long RESPONSE_ID;

    public ReceivedErrorsBean() {
    }

	
    public ReceivedErrorsBean(long RECEIVED_ERROR_ID, String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_ERROR_DATE, String RECEIVED_ERROR_INFORMATION, long RECEIVED_ERROR_TYPE_ID, long RESPONSE_ID) {
        this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
        this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
        this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
        this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
        this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public ReceivedErrorsBean(long RECEIVED_ERROR_ID, String RECEIVED_ERROR_FILENAME, String RECEIVED_ERROR_ERROR_DATE, String RECEIVED_ERROR_INFORMATION, String RECEIVED_ERROR_CONTACT_INFO, long RECEIVED_ERROR_TYPE_ID, long RESPONSE_ID) {
       this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
       this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
       this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
       this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
       this.RECEIVED_ERROR_CONTACT_INFO = RECEIVED_ERROR_CONTACT_INFO;
       this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getRECEIVED_ERROR_ID() {
			     return RECEIVED_ERROR_ID;

    }
    
    public void setRECEIVED_ERROR_ID(long RECEIVED_ERROR_ID) {
        this.RECEIVED_ERROR_ID = RECEIVED_ERROR_ID;
    }
    public String getRECEIVED_ERROR_FILENAME() {
			 	 return Utiles.esNulo(RECEIVED_ERROR_FILENAME);

    }
    
    public void setRECEIVED_ERROR_FILENAME(String RECEIVED_ERROR_FILENAME) {
        this.RECEIVED_ERROR_FILENAME = RECEIVED_ERROR_FILENAME;
    }
    public String getRECEIVED_ERROR_ERROR_DATE() {
			 	 return Utiles.esNulo(RECEIVED_ERROR_ERROR_DATE);

    }
    
    public void setRECEIVED_ERROR_ERROR_DATE(String RECEIVED_ERROR_ERROR_DATE) {
        this.RECEIVED_ERROR_ERROR_DATE = RECEIVED_ERROR_ERROR_DATE;
    }
    public String getRECEIVED_ERROR_INFORMATION() {
			 	 return Utiles.esNulo(RECEIVED_ERROR_INFORMATION);

    }
    
    public void setRECEIVED_ERROR_INFORMATION(String RECEIVED_ERROR_INFORMATION) {
        this.RECEIVED_ERROR_INFORMATION = RECEIVED_ERROR_INFORMATION;
    }
    public String getRECEIVED_ERROR_CONTACT_INFO() {
			 	 return Utiles.esNulo(RECEIVED_ERROR_CONTACT_INFO);

    }
    
    public void setRECEIVED_ERROR_CONTACT_INFO(String RECEIVED_ERROR_CONTACT_INFO) {
        this.RECEIVED_ERROR_CONTACT_INFO = RECEIVED_ERROR_CONTACT_INFO;
    }
    public long getRECEIVED_ERROR_TYPE_ID() {
			     return RECEIVED_ERROR_TYPE_ID;

    }
    
    public void setRECEIVED_ERROR_TYPE_ID(long RECEIVED_ERROR_TYPE_ID) {
        this.RECEIVED_ERROR_TYPE_ID = RECEIVED_ERROR_TYPE_ID;
    }
    public long getRESPONSE_ID() {
			     return RESPONSE_ID;

    }
    
    public void setRESPONSE_ID(long RESPONSE_ID) {
        this.RESPONSE_ID = RESPONSE_ID;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    RECEIVED_ERROR_ID = Utiles.getParameter(req,"RECEIVED_ERROR_ID"+Utiles.esNulo(sufix));
				    RECEIVED_ERROR_FILENAME = Utiles.getParameter(req,"RECEIVED_ERROR_FILENAME"+Utiles.esNulo(sufix));
				    RECEIVED_ERROR_ERROR_DATE = Utiles.getParameter(req,"RECEIVED_ERROR_ERROR_DATE"+Utiles.esNulo(sufix));
				    RECEIVED_ERROR_INFORMATION = Utiles.getParameter(req,"RECEIVED_ERROR_INFORMATION"+Utiles.esNulo(sufix));
				    RECEIVED_ERROR_CONTACT_INFO = Utiles.getParameter(req,"RECEIVED_ERROR_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RECEIVED_ERROR_TYPE_ID = Utiles.getParameter(req,"RECEIVED_ERROR_TYPE_ID"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


