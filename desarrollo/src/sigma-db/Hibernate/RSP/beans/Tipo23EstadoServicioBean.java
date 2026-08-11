// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo23EstadoServicioBean  {


     private long TIPO_23_ID;
     private String FECHA_ALTA;
     private String FECHA_BAJA;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo23EstadoServicioBean() {
    }

	
    public Tipo23EstadoServicioBean(long TIPO_23_ID, long RESPONSE_ID) {
        this.TIPO_23_ID = TIPO_23_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo23EstadoServicioBean(long TIPO_23_ID, String FECHA_ALTA, String FECHA_BAJA, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_23_ID = TIPO_23_ID;
       this.FECHA_ALTA = FECHA_ALTA;
       this.FECHA_BAJA = FECHA_BAJA;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_23_ID() {
			     return TIPO_23_ID;

    }
    
    public void setTIPO_23_ID(long TIPO_23_ID) {
        this.TIPO_23_ID = TIPO_23_ID;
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

	
						    TIPO_23_ID = Utiles.getParameter(req,"TIPO_23_ID"+Utiles.esNulo(sufix));
				    FECHA_ALTA = Utiles.getParameter(req,"FECHA_ALTA"+Utiles.esNulo(sufix));
				    FECHA_BAJA = Utiles.getParameter(req,"FECHA_BAJA"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


