// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo05MsisdnBean  {


     private long TIPO_05_ID;
     private String MSISDN;
     private String FECHA_EVENTO;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo05MsisdnBean() {
    }

	
    public Tipo05MsisdnBean(long TIPO_05_ID, long RESPONSE_ID) {
        this.TIPO_05_ID = TIPO_05_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo05MsisdnBean(long TIPO_05_ID, String MSISDN, String FECHA_EVENTO, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_05_ID = TIPO_05_ID;
       this.MSISDN = MSISDN;
       this.FECHA_EVENTO = FECHA_EVENTO;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_05_ID() {
			     return TIPO_05_ID;

    }
    
    public void setTIPO_05_ID(long TIPO_05_ID) {
        this.TIPO_05_ID = TIPO_05_ID;
    }
    public String getMSISDN() {
			 	 return Utiles.esNulo(MSISDN);

    }
    
    public void setMSISDN(String MSISDN) {
        this.MSISDN = MSISDN;
    }
    public String getFECHA_EVENTO() {
			 	 return Utiles.esNulo(FECHA_EVENTO);

    }
    
    public void setFECHA_EVENTO(String FECHA_EVENTO) {
        this.FECHA_EVENTO = FECHA_EVENTO;
    }
    public long getRECORD_NUMBER() {
			     return RECORD_NUMBER;

    }
    
    public void setRECORD_NUMBER(long RECORD_NUMBER) {
        this.RECORD_NUMBER = RECORD_NUMBER;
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
    public long getRESPONSE_ID() {
			     return RESPONSE_ID;

    }
    
    public void setRESPONSE_ID(long RESPONSE_ID) {
        this.RESPONSE_ID = RESPONSE_ID;
    }



public void cargarParametros(HttpServletRequest req, String sufix) throws RdhiBeanException{

	
						    TIPO_05_ID = Utiles.getParameter(req,"TIPO_05_ID"+Utiles.esNulo(sufix));
				    MSISDN = Utiles.getParameter(req,"MSISDN"+Utiles.esNulo(sufix));
				    FECHA_EVENTO = Utiles.getParameter(req,"FECHA_EVENTO"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


