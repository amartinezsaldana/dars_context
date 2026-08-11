// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo09TraficoBean  {


     private long TIPO_09_ID;
     private String SENTIDO_ORIGEN;
     private String NUMERO_ORIGEN;
     private String IMSI_ORIGEN;
     private String IMEI_ORIGEN;
     private String SENTIDO_DESTINO;
     private String NUMERO_DESTINO;
     private String IMSI_DESTINO;
     private String IMEI_DESTINO;
     private String FECHA_INICIO;
     private String FECHA_FIN;
     private String DURACION;
     private String TIPO_COMUNICACION_EVENTO;
     private String TIPO_SERVICIO_EVENTO;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo09TraficoBean() {
    }

	
    public Tipo09TraficoBean(long TIPO_09_ID, long RESPONSE_ID) {
        this.TIPO_09_ID = TIPO_09_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo09TraficoBean(long TIPO_09_ID, String SENTIDO_ORIGEN, String NUMERO_ORIGEN, String IMSI_ORIGEN, String IMEI_ORIGEN, String SENTIDO_DESTINO, String NUMERO_DESTINO, String IMSI_DESTINO, String IMEI_DESTINO, String FECHA_INICIO, String FECHA_FIN, String DURACION, String TIPO_COMUNICACION_EVENTO, String TIPO_SERVICIO_EVENTO, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_09_ID = TIPO_09_ID;
       this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
       this.NUMERO_ORIGEN = NUMERO_ORIGEN;
       this.IMSI_ORIGEN = IMSI_ORIGEN;
       this.IMEI_ORIGEN = IMEI_ORIGEN;
       this.SENTIDO_DESTINO = SENTIDO_DESTINO;
       this.NUMERO_DESTINO = NUMERO_DESTINO;
       this.IMSI_DESTINO = IMSI_DESTINO;
       this.IMEI_DESTINO = IMEI_DESTINO;
       this.FECHA_INICIO = FECHA_INICIO;
       this.FECHA_FIN = FECHA_FIN;
       this.DURACION = DURACION;
       this.TIPO_COMUNICACION_EVENTO = TIPO_COMUNICACION_EVENTO;
       this.TIPO_SERVICIO_EVENTO = TIPO_SERVICIO_EVENTO;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_09_ID() {
			     return TIPO_09_ID;

    }
    
    public void setTIPO_09_ID(long TIPO_09_ID) {
        this.TIPO_09_ID = TIPO_09_ID;
    }
    public String getSENTIDO_ORIGEN() {
			 	 return Utiles.esNulo(SENTIDO_ORIGEN);

    }
    
    public void setSENTIDO_ORIGEN(String SENTIDO_ORIGEN) {
        this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
    }
    public String getNUMERO_ORIGEN() {
			 	 return Utiles.esNulo(NUMERO_ORIGEN);

    }
    
    public void setNUMERO_ORIGEN(String NUMERO_ORIGEN) {
        this.NUMERO_ORIGEN = NUMERO_ORIGEN;
    }
    public String getIMSI_ORIGEN() {
			 	 return Utiles.esNulo(IMSI_ORIGEN);

    }
    
    public void setIMSI_ORIGEN(String IMSI_ORIGEN) {
        this.IMSI_ORIGEN = IMSI_ORIGEN;
    }
    public String getIMEI_ORIGEN() {
			 	 return Utiles.esNulo(IMEI_ORIGEN);

    }
    
    public void setIMEI_ORIGEN(String IMEI_ORIGEN) {
        this.IMEI_ORIGEN = IMEI_ORIGEN;
    }
    public String getSENTIDO_DESTINO() {
			 	 return Utiles.esNulo(SENTIDO_DESTINO);

    }
    
    public void setSENTIDO_DESTINO(String SENTIDO_DESTINO) {
        this.SENTIDO_DESTINO = SENTIDO_DESTINO;
    }
    public String getNUMERO_DESTINO() {
			 	 return Utiles.esNulo(NUMERO_DESTINO);

    }
    
    public void setNUMERO_DESTINO(String NUMERO_DESTINO) {
        this.NUMERO_DESTINO = NUMERO_DESTINO;
    }
    public String getIMSI_DESTINO() {
			 	 return Utiles.esNulo(IMSI_DESTINO);

    }
    
    public void setIMSI_DESTINO(String IMSI_DESTINO) {
        this.IMSI_DESTINO = IMSI_DESTINO;
    }
    public String getIMEI_DESTINO() {
			 	 return Utiles.esNulo(IMEI_DESTINO);

    }
    
    public void setIMEI_DESTINO(String IMEI_DESTINO) {
        this.IMEI_DESTINO = IMEI_DESTINO;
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
    public String getTIPO_COMUNICACION_EVENTO() {
			 	 return Utiles.esNulo(TIPO_COMUNICACION_EVENTO);

    }
    
    public void setTIPO_COMUNICACION_EVENTO(String TIPO_COMUNICACION_EVENTO) {
        this.TIPO_COMUNICACION_EVENTO = TIPO_COMUNICACION_EVENTO;
    }
    public String getTIPO_SERVICIO_EVENTO() {
			 	 return Utiles.esNulo(TIPO_SERVICIO_EVENTO);

    }
    
    public void setTIPO_SERVICIO_EVENTO(String TIPO_SERVICIO_EVENTO) {
        this.TIPO_SERVICIO_EVENTO = TIPO_SERVICIO_EVENTO;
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

	
						    TIPO_09_ID = Utiles.getParameter(req,"TIPO_09_ID"+Utiles.esNulo(sufix));
				    SENTIDO_ORIGEN = Utiles.getParameter(req,"SENTIDO_ORIGEN"+Utiles.esNulo(sufix));
				    NUMERO_ORIGEN = Utiles.getParameter(req,"NUMERO_ORIGEN"+Utiles.esNulo(sufix));
				    IMSI_ORIGEN = Utiles.getParameter(req,"IMSI_ORIGEN"+Utiles.esNulo(sufix));
				    IMEI_ORIGEN = Utiles.getParameter(req,"IMEI_ORIGEN"+Utiles.esNulo(sufix));
				    SENTIDO_DESTINO = Utiles.getParameter(req,"SENTIDO_DESTINO"+Utiles.esNulo(sufix));
				    NUMERO_DESTINO = Utiles.getParameter(req,"NUMERO_DESTINO"+Utiles.esNulo(sufix));
				    IMSI_DESTINO = Utiles.getParameter(req,"IMSI_DESTINO"+Utiles.esNulo(sufix));
				    IMEI_DESTINO = Utiles.getParameter(req,"IMEI_DESTINO"+Utiles.esNulo(sufix));
				    FECHA_INICIO = Utiles.getParameter(req,"FECHA_INICIO"+Utiles.esNulo(sufix));
				    FECHA_FIN = Utiles.getParameter(req,"FECHA_FIN"+Utiles.esNulo(sufix));
				    DURACION = Utiles.getParameter(req,"DURACION"+Utiles.esNulo(sufix));
				    TIPO_COMUNICACION_EVENTO = Utiles.getParameter(req,"TIPO_COMUNICACION_EVENTO"+Utiles.esNulo(sufix));
				    TIPO_SERVICIO_EVENTO = Utiles.getParameter(req,"TIPO_SERVICIO_EVENTO"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


