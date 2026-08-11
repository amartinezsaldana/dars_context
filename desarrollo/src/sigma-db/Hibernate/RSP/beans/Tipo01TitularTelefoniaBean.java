// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo01TitularTelefoniaBean  {


     private long TIPO_01_ID;
     private String APELLIDO_CLIENTE;
     private String NOMBRE_CLIENTE;
     private String DOMICILIO;
     private String TIPO_DOCUMENTO;
     private String DOCUMENTO;
     private String LINEA;
     private String FECHA_ALTA;
     private String FECHA_BAJA;
     private String TIPO_CONTRATO;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo01TitularTelefoniaBean() {
    }

	
    public Tipo01TitularTelefoniaBean(long TIPO_01_ID, long RESPONSE_ID) {
        this.TIPO_01_ID = TIPO_01_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo01TitularTelefoniaBean(long TIPO_01_ID, String APELLIDO_CLIENTE, String NOMBRE_CLIENTE, String DOMICILIO, String TIPO_DOCUMENTO, String DOCUMENTO, String LINEA, String FECHA_ALTA, String FECHA_BAJA, String TIPO_CONTRATO, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_01_ID = TIPO_01_ID;
       this.APELLIDO_CLIENTE = APELLIDO_CLIENTE;
       this.NOMBRE_CLIENTE = NOMBRE_CLIENTE;
       this.DOMICILIO = DOMICILIO;
       this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
       this.DOCUMENTO = DOCUMENTO;
       this.LINEA = LINEA;
       this.FECHA_ALTA = FECHA_ALTA;
       this.FECHA_BAJA = FECHA_BAJA;
       this.TIPO_CONTRATO = TIPO_CONTRATO;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_01_ID() {
			     return TIPO_01_ID;

    }
    
    public void setTIPO_01_ID(long TIPO_01_ID) {
        this.TIPO_01_ID = TIPO_01_ID;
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
    public String getDOMICILIO() {
			 	 return Utiles.esNulo(DOMICILIO);

    }
    
    public void setDOMICILIO(String DOMICILIO) {
        this.DOMICILIO = DOMICILIO;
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
    public String getLINEA() {
			 	 return Utiles.esNulo(LINEA);

    }
    
    public void setLINEA(String LINEA) {
        this.LINEA = LINEA;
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
    public String getTIPO_CONTRATO() {
			 	 return Utiles.esNulo(TIPO_CONTRATO);

    }
    
    public void setTIPO_CONTRATO(String TIPO_CONTRATO) {
        this.TIPO_CONTRATO = TIPO_CONTRATO;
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

	
						    TIPO_01_ID = Utiles.getParameter(req,"TIPO_01_ID"+Utiles.esNulo(sufix));
				    APELLIDO_CLIENTE = Utiles.getParameter(req,"APELLIDO_CLIENTE"+Utiles.esNulo(sufix));
				    NOMBRE_CLIENTE = Utiles.getParameter(req,"NOMBRE_CLIENTE"+Utiles.esNulo(sufix));
				    DOMICILIO = Utiles.getParameter(req,"DOMICILIO"+Utiles.esNulo(sufix));
				    TIPO_DOCUMENTO = Utiles.getParameter(req,"TIPO_DOCUMENTO"+Utiles.esNulo(sufix));
				    DOCUMENTO = Utiles.getParameter(req,"DOCUMENTO"+Utiles.esNulo(sufix));
				    LINEA = Utiles.getParameter(req,"LINEA"+Utiles.esNulo(sufix));
				    FECHA_ALTA = Utiles.getParameter(req,"FECHA_ALTA"+Utiles.esNulo(sufix));
				    FECHA_BAJA = Utiles.getParameter(req,"FECHA_BAJA"+Utiles.esNulo(sufix));
				    TIPO_CONTRATO = Utiles.getParameter(req,"TIPO_CONTRATO"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


