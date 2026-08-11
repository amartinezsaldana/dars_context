// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class SignaturesBean  {


     private long SIGNATURE_ID;
     private long RESPONSE_ID;
     private String SIGNATURE_PATH;
     private String SIGNATURE_FILENAME;
     private String SIGNATURE_DATE;
     private long SIGNATURE_TYPE_ID;

    public SignaturesBean() {
    }

    public SignaturesBean(long SIGNATURE_ID, long RESPONSE_ID, String SIGNATURE_PATH, String SIGNATURE_FILENAME, String SIGNATURE_DATE, long SIGNATURE_TYPE_ID) {
       this.SIGNATURE_ID = SIGNATURE_ID;
       this.RESPONSE_ID = RESPONSE_ID;
       this.SIGNATURE_PATH = SIGNATURE_PATH;
       this.SIGNATURE_FILENAME = SIGNATURE_FILENAME;
       this.SIGNATURE_DATE = SIGNATURE_DATE;
       this.SIGNATURE_TYPE_ID = SIGNATURE_TYPE_ID;
    }
   
    public long getSIGNATURE_ID() {
			     return SIGNATURE_ID;

    }
    
    public void setSIGNATURE_ID(long SIGNATURE_ID) {
        this.SIGNATURE_ID = SIGNATURE_ID;
    }
    public long getRESPONSE_ID() {
			     return RESPONSE_ID;

    }
    
    public void setRESPONSE_ID(long RESPONSE_ID) {
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public String getSIGNATURE_PATH() {
			 	 return Utiles.esNulo(SIGNATURE_PATH);

    }
    
    public void setSIGNATURE_PATH(String SIGNATURE_PATH) {
        this.SIGNATURE_PATH = SIGNATURE_PATH;
    }
    public String getSIGNATURE_FILENAME() {
			 	 return Utiles.esNulo(SIGNATURE_FILENAME);

    }
    
    public void setSIGNATURE_FILENAME(String SIGNATURE_FILENAME) {
        this.SIGNATURE_FILENAME = SIGNATURE_FILENAME;
    }
    public String getSIGNATURE_DATE() {
			 	 return Utiles.esNulo(SIGNATURE_DATE);

    }
    
    public void setSIGNATURE_DATE(String SIGNATURE_DATE) {
        this.SIGNATURE_DATE = SIGNATURE_DATE;
    }
    public long getSIGNATURE_TYPE_ID() {
			     return SIGNATURE_TYPE_ID;

    }
    
    public void setSIGNATURE_TYPE_ID(long SIGNATURE_TYPE_ID) {
        this.SIGNATURE_TYPE_ID = SIGNATURE_TYPE_ID;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    SIGNATURE_ID = Utiles.getParameter(req,"SIGNATURE_ID"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
				    SIGNATURE_PATH = Utiles.getParameter(req,"SIGNATURE_PATH"+Utiles.esNulo(sufix));
				    SIGNATURE_FILENAME = Utiles.getParameter(req,"SIGNATURE_FILENAME"+Utiles.esNulo(sufix));
				    SIGNATURE_DATE = Utiles.getParameter(req,"SIGNATURE_DATE"+Utiles.esNulo(sufix));
				    SIGNATURE_TYPE_ID = Utiles.getParameter(req,"SIGNATURE_TYPE_ID"+Utiles.esNulo(sufix));
}
	
}


