// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo18EmailBean  {


     private long TIPO_18_ID;
     private String FECHA_ALTA;
     private String FECHA_BAJA;
     private String EMAIL;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo18EmailBean() {
    }

	
    public Tipo18EmailBean(long TIPO_18_ID, long RESPONSE_ID) {
        this.TIPO_18_ID = TIPO_18_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo18EmailBean(long TIPO_18_ID, String FECHA_ALTA, String FECHA_BAJA, String EMAIL, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_18_ID = TIPO_18_ID;
       this.FECHA_ALTA = FECHA_ALTA;
       this.FECHA_BAJA = FECHA_BAJA;
       this.EMAIL = EMAIL;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_18_ID() {
			     return TIPO_18_ID;

    }
    
    public void setTIPO_18_ID(long TIPO_18_ID) {
        this.TIPO_18_ID = TIPO_18_ID;
    }
    public String getFECHA_ALTA() {
			 	 return Utiles.esNulo(FECHA_ALTA);

    }
    
    public void setFECHA_ALTA(String FECHA_ALTA) {
        this.FECHA_ALTA = FECHA_ALTA;
    }
    public String getFECHA_BAJA() {
			 	 return Utiles.esNulo(FECHA_BAJA);

    }
    
    public void setFECHA_BAJA(String FECHA_BAJA) {
        this.FECHA_BAJA = FECHA_BAJA;
    }
    public String getEMAIL() {
			 	 return Utiles.esNulo(EMAIL);

    }
    
    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL;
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

	
						    TIPO_18_ID = Utiles.getParameter(req,"TIPO_18_ID"+Utiles.esNulo(sufix));
				    FECHA_ALTA = Utiles.getParameter(req,"FECHA_ALTA"+Utiles.esNulo(sufix));
				    FECHA_BAJA = Utiles.getParameter(req,"FECHA_BAJA"+Utiles.esNulo(sufix));
				    EMAIL = Utiles.getParameter(req,"EMAIL"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


