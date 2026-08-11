// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo21TraficoOutEmailBean  {


     private long TIPO_21_ID;
     private String FECHA_ENVIO;
     private String EMAIL_DESTINO;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo21TraficoOutEmailBean() {
    }

	
    public Tipo21TraficoOutEmailBean(long TIPO_21_ID, long RESPONSE_ID) {
        this.TIPO_21_ID = TIPO_21_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo21TraficoOutEmailBean(long TIPO_21_ID, String FECHA_ENVIO, String EMAIL_DESTINO, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_21_ID = TIPO_21_ID;
       this.FECHA_ENVIO = FECHA_ENVIO;
       this.EMAIL_DESTINO = EMAIL_DESTINO;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_21_ID() {
			     return TIPO_21_ID;

    }
    
    public void setTIPO_21_ID(long TIPO_21_ID) {
        this.TIPO_21_ID = TIPO_21_ID;
    }
    public String getFECHA_ENVIO() {
			 	 return Utiles.esNulo(FECHA_ENVIO);

    }
    
    public void setFECHA_ENVIO(String FECHA_ENVIO) {
        this.FECHA_ENVIO = FECHA_ENVIO;
    }
    public String getEMAIL_DESTINO() {
			 	 return Utiles.esNulo(EMAIL_DESTINO);

    }
    
    public void setEMAIL_DESTINO(String EMAIL_DESTINO) {
        this.EMAIL_DESTINO = EMAIL_DESTINO;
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

	
						    TIPO_21_ID = Utiles.getParameter(req,"TIPO_21_ID"+Utiles.esNulo(sufix));
				    FECHA_ENVIO = Utiles.getParameter(req,"FECHA_ENVIO"+Utiles.esNulo(sufix));
				    EMAIL_DESTINO = Utiles.getParameter(req,"EMAIL_DESTINO"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


