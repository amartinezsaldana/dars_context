// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class ResponseProcessStateBean  {


     private long RESPONSE_PROCESS_STATE_ID;
     private String RESPONSE_PROCESS_STATE_SHOW;
     private String RESPONSE_PROCESS_STATE_DESC;

    public ResponseProcessStateBean() {
    }

	
    public ResponseProcessStateBean(long RESPONSE_PROCESS_STATE_ID, String RESPONSE_PROCESS_STATE_SHOW) {
        this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
        this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
    }
    public ResponseProcessStateBean(long RESPONSE_PROCESS_STATE_ID, String RESPONSE_PROCESS_STATE_SHOW, String RESPONSE_PROCESS_STATE_DESC) {
       this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
       this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
       this.RESPONSE_PROCESS_STATE_DESC = RESPONSE_PROCESS_STATE_DESC;
    }
   
    public long getRESPONSE_PROCESS_STATE_ID() {
			     return RESPONSE_PROCESS_STATE_ID;

    }
    
    public void setRESPONSE_PROCESS_STATE_ID(long RESPONSE_PROCESS_STATE_ID) {
        this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
    }
    public String getRESPONSE_PROCESS_STATE_SHOW() {
			 	 return Utiles.esNulo(RESPONSE_PROCESS_STATE_SHOW);

    }
    
    public void setRESPONSE_PROCESS_STATE_SHOW(String RESPONSE_PROCESS_STATE_SHOW) {
        this.RESPONSE_PROCESS_STATE_SHOW = RESPONSE_PROCESS_STATE_SHOW;
    }
    public String getRESPONSE_PROCESS_STATE_DESC() {
			 	 return Utiles.esNulo(RESPONSE_PROCESS_STATE_DESC);

    }
    
    public void setRESPONSE_PROCESS_STATE_DESC(String RESPONSE_PROCESS_STATE_DESC) {
        this.RESPONSE_PROCESS_STATE_DESC = RESPONSE_PROCESS_STATE_DESC;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    RESPONSE_PROCESS_STATE_ID = Utiles.getParameter(req,"RESPONSE_PROCESS_STATE_ID"+Utiles.esNulo(sufix));
				    RESPONSE_PROCESS_STATE_SHOW = Utiles.getParameter(req,"RESPONSE_PROCESS_STATE_SHOW"+Utiles.esNulo(sufix));
				    RESPONSE_PROCESS_STATE_DESC = Utiles.getParameter(req,"RESPONSE_PROCESS_STATE_DESC"+Utiles.esNulo(sufix));
}
	
}


