// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class GeneratedErrorsBean  {


     private long GENERATED_ERROR_ID;
     private String GENERATED_ERROR_INFO;
     private String GENERATED_ERROR_CONTACT_INFO;
     private String GENERATED_ERROR_DATE;
     private long GENERATED_ERROR_TYPE_ID;
     private String GENERATED_ERROR_FILENAME;
     private long RESPONSE_ID;

    public GeneratedErrorsBean() {
    }

	
    public GeneratedErrorsBean(long GENERATED_ERROR_ID, String GENERATED_ERROR_INFO, String GENERATED_ERROR_DATE, long GENERATED_ERROR_TYPE_ID, String GENERATED_ERROR_FILENAME, long RESPONSE_ID) {
        this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
        this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
        this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
        this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
        this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public GeneratedErrorsBean(long GENERATED_ERROR_ID, String GENERATED_ERROR_INFO, String GENERATED_ERROR_CONTACT_INFO, String GENERATED_ERROR_DATE, long GENERATED_ERROR_TYPE_ID, String GENERATED_ERROR_FILENAME, long RESPONSE_ID) {
       this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
       this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
       this.GENERATED_ERROR_CONTACT_INFO = GENERATED_ERROR_CONTACT_INFO;
       this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
       this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
       this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getGENERATED_ERROR_ID() {
			     return GENERATED_ERROR_ID;

    }
    
    public void setGENERATED_ERROR_ID(long GENERATED_ERROR_ID) {
        this.GENERATED_ERROR_ID = GENERATED_ERROR_ID;
    }
    public String getGENERATED_ERROR_INFO() {
			 	 return Utiles.esNulo(GENERATED_ERROR_INFO);

    }
    
    public void setGENERATED_ERROR_INFO(String GENERATED_ERROR_INFO) {
        this.GENERATED_ERROR_INFO = GENERATED_ERROR_INFO;
    }
    public String getGENERATED_ERROR_CONTACT_INFO() {
			 	 return Utiles.esNulo(GENERATED_ERROR_CONTACT_INFO);

    }
    
    public void setGENERATED_ERROR_CONTACT_INFO(String GENERATED_ERROR_CONTACT_INFO) {
        this.GENERATED_ERROR_CONTACT_INFO = GENERATED_ERROR_CONTACT_INFO;
    }
    public String getGENERATED_ERROR_DATE() {
			 	 return Utiles.esNulo(GENERATED_ERROR_DATE);

    }
    
    public void setGENERATED_ERROR_DATE(String GENERATED_ERROR_DATE) {
        this.GENERATED_ERROR_DATE = GENERATED_ERROR_DATE;
    }
    public long getGENERATED_ERROR_TYPE_ID() {
			     return GENERATED_ERROR_TYPE_ID;

    }
    
    public void setGENERATED_ERROR_TYPE_ID(long GENERATED_ERROR_TYPE_ID) {
        this.GENERATED_ERROR_TYPE_ID = GENERATED_ERROR_TYPE_ID;
    }
    public String getGENERATED_ERROR_FILENAME() {
			 	 return Utiles.esNulo(GENERATED_ERROR_FILENAME);

    }
    
    public void setGENERATED_ERROR_FILENAME(String GENERATED_ERROR_FILENAME) {
        this.GENERATED_ERROR_FILENAME = GENERATED_ERROR_FILENAME;
    }
    public long getRESPONSE_ID() {
			     return RESPONSE_ID;

    }
    
    public void setRESPONSE_ID(long RESPONSE_ID) {
        this.RESPONSE_ID = RESPONSE_ID;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    GENERATED_ERROR_ID = Utiles.getParameter(req,"GENERATED_ERROR_ID"+Utiles.esNulo(sufix));
				    GENERATED_ERROR_INFO = Utiles.getParameter(req,"GENERATED_ERROR_INFO"+Utiles.esNulo(sufix));
				    GENERATED_ERROR_CONTACT_INFO = Utiles.getParameter(req,"GENERATED_ERROR_CONTACT_INFO"+Utiles.esNulo(sufix));
				    GENERATED_ERROR_DATE = Utiles.getParameter(req,"GENERATED_ERROR_DATE"+Utiles.esNulo(sufix));
				    GENERATED_ERROR_TYPE_ID = Utiles.getParameter(req,"GENERATED_ERROR_TYPE_ID"+Utiles.esNulo(sufix));
				    GENERATED_ERROR_FILENAME = Utiles.getParameter(req,"GENERATED_ERROR_FILENAME"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


