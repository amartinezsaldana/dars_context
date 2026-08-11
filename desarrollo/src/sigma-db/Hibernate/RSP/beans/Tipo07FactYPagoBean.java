// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo07FactYPagoBean  {


     private long TIPO_07_ID;
     private String LINEA;
     private String FECHA_ALTA;
     private String FECHA_BAJA;
     private String TIPO_CONTRATO;
     private String MEDIO_PAGO_PREPAGO;
     private String MEDIO_PAGO_CONTRATO;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo07FactYPagoBean() {
    }

	
    public Tipo07FactYPagoBean(long TIPO_07_ID, long RESPONSE_ID) {
        this.TIPO_07_ID = TIPO_07_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo07FactYPagoBean(long TIPO_07_ID, String LINEA, String FECHA_ALTA, String FECHA_BAJA, String TIPO_CONTRATO, String MEDIO_PAGO_PREPAGO, String MEDIO_PAGO_CONTRATO, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_07_ID = TIPO_07_ID;
       this.LINEA = LINEA;
       this.FECHA_ALTA = FECHA_ALTA;
       this.FECHA_BAJA = FECHA_BAJA;
       this.TIPO_CONTRATO = TIPO_CONTRATO;
       this.MEDIO_PAGO_PREPAGO = MEDIO_PAGO_PREPAGO;
       this.MEDIO_PAGO_CONTRATO = MEDIO_PAGO_CONTRATO;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_07_ID() {
			     return TIPO_07_ID;

    }
    
    public void setTIPO_07_ID(long TIPO_07_ID) {
        this.TIPO_07_ID = TIPO_07_ID;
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
    public String getMEDIO_PAGO_PREPAGO() {
			 	 return Utiles.esNulo(MEDIO_PAGO_PREPAGO);

    }
    
    public void setMEDIO_PAGO_PREPAGO(String MEDIO_PAGO_PREPAGO) {
        this.MEDIO_PAGO_PREPAGO = MEDIO_PAGO_PREPAGO;
    }
    public String getMEDIO_PAGO_CONTRATO() {
			 	 return Utiles.esNulo(MEDIO_PAGO_CONTRATO);

    }
    
    public void setMEDIO_PAGO_CONTRATO(String MEDIO_PAGO_CONTRATO) {
        this.MEDIO_PAGO_CONTRATO = MEDIO_PAGO_CONTRATO;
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

	
						    TIPO_07_ID = Utiles.getParameter(req,"TIPO_07_ID"+Utiles.esNulo(sufix));
				    LINEA = Utiles.getParameter(req,"LINEA"+Utiles.esNulo(sufix));
				    FECHA_ALTA = Utiles.getParameter(req,"FECHA_ALTA"+Utiles.esNulo(sufix));
				    FECHA_BAJA = Utiles.getParameter(req,"FECHA_BAJA"+Utiles.esNulo(sufix));
				    TIPO_CONTRATO = Utiles.getParameter(req,"TIPO_CONTRATO"+Utiles.esNulo(sufix));
				    MEDIO_PAGO_PREPAGO = Utiles.getParameter(req,"MEDIO_PAGO_PREPAGO"+Utiles.esNulo(sufix));
				    MEDIO_PAGO_CONTRATO = Utiles.getParameter(req,"MEDIO_PAGO_CONTRATO"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


