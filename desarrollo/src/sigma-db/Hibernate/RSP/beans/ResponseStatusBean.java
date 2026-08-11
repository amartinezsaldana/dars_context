// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class ResponseStatusBean  {


     private long RESPONSE_STATUS_ID;
     private String RESPONSE_STATUS_SHOW;
     private String RESPONSE_STATUS_DESC;

    public ResponseStatusBean() {
    }

	
    public ResponseStatusBean(long RESPONSE_STATUS_ID, String RESPONSE_STATUS_SHOW) {
        this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
        this.RESPONSE_STATUS_SHOW = RESPONSE_STATUS_SHOW;
    }
    public ResponseStatusBean(long RESPONSE_STATUS_ID, String RESPONSE_STATUS_SHOW, String RESPONSE_STATUS_DESC) {
       this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
       this.RESPONSE_STATUS_SHOW = RESPONSE_STATUS_SHOW;
       this.RESPONSE_STATUS_DESC = RESPONSE_STATUS_DESC;
    }
   
    public long getRESPONSE_STATUS_ID() {
			     return RESPONSE_STATUS_ID;

    }
    
    public void setRESPONSE_STATUS_ID(long RESPONSE_STATUS_ID) {
        this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
    }
    public String getRESPONSE_STATUS_SHOW() {
			 	 return Utiles.esNulo(RESPONSE_STATUS_SHOW);

    }
    
    public void setRESPONSE_STATUS_SHOW(String RESPONSE_STATUS_SHOW) {
        this.RESPONSE_STATUS_SHOW = RESPONSE_STATUS_SHOW;
    }
    public String getRESPONSE_STATUS_DESC() {
			 	 return Utiles.esNulo(RESPONSE_STATUS_DESC);

    }
    
    public void setRESPONSE_STATUS_DESC(String RESPONSE_STATUS_DESC) {
        this.RESPONSE_STATUS_DESC = RESPONSE_STATUS_DESC;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    RESPONSE_STATUS_ID = Utiles.getParameter(req,"RESPONSE_STATUS_ID"+Utiles.esNulo(sufix));
				    RESPONSE_STATUS_SHOW = Utiles.getParameter(req,"RESPONSE_STATUS_SHOW"+Utiles.esNulo(sufix));
				    RESPONSE_STATUS_DESC = Utiles.getParameter(req,"RESPONSE_STATUS_DESC"+Utiles.esNulo(sufix));
}
	
}


