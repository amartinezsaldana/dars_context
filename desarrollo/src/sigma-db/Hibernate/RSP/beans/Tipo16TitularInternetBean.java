// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo16TitularInternetBean  {


     private long TIPO_16_ID;
     private String APELLIDO_CLIENTE;
     private String NOMBRE_CLIENTE;
     private String DIRECCION_CLIENTE;
     private String TIPO_DOCUMENTO;
     private String DOCUMENTO;
     private String FECHA_INICIO;
     private String FECHA_FIN;
     private String DURACION;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo16TitularInternetBean() {
    }

	
    public Tipo16TitularInternetBean(long TIPO_16_ID, long RESPONSE_ID) {
        this.TIPO_16_ID = TIPO_16_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo16TitularInternetBean(long TIPO_16_ID, String APELLIDO_CLIENTE, String NOMBRE_CLIENTE, String DIRECCION_CLIENTE, String TIPO_DOCUMENTO, String DOCUMENTO, String FECHA_INICIO, String FECHA_FIN, String DURACION, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_16_ID = TIPO_16_ID;
       this.APELLIDO_CLIENTE = APELLIDO_CLIENTE;
       this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
       this.DIRECCION_CLIENTE = DIRECCION_CLIENTE;
       this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
       this.DOCUMENTO = DOCUMENTO;
       this.FECHA_INICIO = FECHA_INICIO;
       this.FECHA_FIN = FECHA_FIN;
       this.DURACION = DURACION;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_16_ID() {
			     return TIPO_16_ID;

    }
    
    public void setTIPO_16_ID(long TIPO_16_ID) {
        this.TIPO_16_ID = TIPO_16_ID;
    }
    public String getAPELLIDO_CLIENTE() {
			 	 return Utiles.esNulo(APELLIDO_CLIENTE);

    }
    
    public void setAPELLIDO_CLIENTE(String APELLIDO_CLIENTE) {
        this.APELLIDO_CLIENTE = APELLIDO_CLIENTE;
    }
    public String getNOMBRE_CLIENTE() {
			 	 return Utiles.esNulo(NOMBRE_CLIENTE);

    }
    
    public void setNOMBRE_CLIENTE(String NOMBRE_CLIENTE) {
        this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
    }
    public String getDIRECCION_CLIENTE() {
			 	 return Utiles.esNulo(DIRECCION_CLIENTE);

    }
    
    public void setDIRECCION_CLIENTE(String DIRECCION_CLIENTE) {
        this.DIRECCION_CLIENTE = DIRECCION_CLIENTE;
    }
    public String getTIPO_DOCUMENTO() {
			 	 return Utiles.esNulo(TIPO_DOCUMENTO);

    }
    
    public void setTIPO_DOCUMENTO(String TIPO_DOCUMENTO) {
        this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
    }
    public String getDOCUMENTO() {
			 	 return Utiles.esNulo(DOCUMENTO);

    }
    
    public void setDOCUMENTO(String DOCUMENTO) {
        this.DOCUMENTO = DOCUMENTO;
    }
    public String getFECHA_INICIO() {
			 	 return Utiles.esNulo(FECHA_INICIO);

    }
    
    public void setFECHA_INICIO(String FECHA_INICIO) {
        this.FECHA_INICIO = FECHA_INICIO;
    }
    public String getFECHA_FIN() {
			 	 return Utiles.esNulo(FECHA_FIN);

    }
    
    public void setFECHA_FIN(String FECHA_FIN) {
        this.FECHA_FIN = FECHA_FIN;
    }
    public String getDURACION() {
			 	 return Utiles.esNulo(DURACION);

    }
    
    public void setDURACION(String DURACION) {
        this.DURACION = DURACION;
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

	
						    TIPO_16_ID = Utiles.getParameter(req,"TIPO_16_ID"+Utiles.esNulo(sufix));
				    APELLIDO_CLIENTE = Utiles.getParameter(req,"APELLIDO_CLIENTE"+Utiles.esNulo(sufix));
				    NOMBRE_CLIENTE = Utiles.getParameter(req,"NOMBRE_CLIENTE"+Utiles.esNulo(sufix));
				    DIRECCION_CLIENTE = Utiles.getParameter(req,"DIRECCION_CLIENTE"+Utiles.esNulo(sufix));
				    TIPO_DOCUMENTO = Utiles.getParameter(req,"TIPO_DOCUMENTO"+Utiles.esNulo(sufix));
				    DOCUMENTO = Utiles.getParameter(req,"DOCUMENTO"+Utiles.esNulo(sufix));
				    FECHA_INICIO = Utiles.getParameter(req,"FECHA_INICIO"+Utiles.esNulo(sufix));
				    FECHA_FIN = Utiles.getParameter(req,"FECHA_FIN"+Utiles.esNulo(sufix));
				    DURACION = Utiles.getParameter(req,"DURACION"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


