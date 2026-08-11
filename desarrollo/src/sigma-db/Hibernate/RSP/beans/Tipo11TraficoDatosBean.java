// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo11TraficoDatosBean  {


     private long TIPO_11_ID;
     private String SENTIDO_ORIGEN;
     private String LINEA_ORIGEN;
     private String IMSI_ORIGEN;
     private String IMEI_ORIGEN;
     private String SENTIDO_DESTINO;
     private String LINEA_DESTINO;
     private String IMSI_DESTINO;
     private String IMEI_DESTINO;
     private String FECHA_INICIO;
     private String FECHA_FIN;
     private String DURACION;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo11TraficoDatosBean() {
    }

	
    public Tipo11TraficoDatosBean(long TIPO_11_ID, long RESPONSE_ID) {
        this.TIPO_11_ID = TIPO_11_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo11TraficoDatosBean(long TIPO_11_ID, String SENTIDO_ORIGEN, String LINEA_ORIGEN, String IMSI_ORIGEN, String IMEI_ORIGEN, String SENTIDO_DESTINO, String LINEA_DESTINO, String IMSI_DESTINO, String IMEI_DESTINO, String FECHA_INICIO, String FECHA_FIN, String DURACION, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_11_ID = TIPO_11_ID;
       this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
       this.LINEA_ORIGEN = LINEA_ORIGEN;
       this.IMSI_ORIGEN = IMSI_ORIGEN;
       this.IMEI_ORIGEN = IMEI_ORIGEN;
       this.SENTIDO_DESTINO = SENTIDO_DESTINO;
       this.LINEA_DESTINO = LINEA_DESTINO;
       this.IMSI_DESTINO = IMSI_DESTINO;
       this.IMEI_DESTINO = IMEI_DESTINO;
       this.FECHA_INICIO = FECHA_INICIO;
       this.FECHA_FIN = FECHA_FIN;
       this.DURACION = DURACION;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_11_ID() {
			     return TIPO_11_ID;

    }
    
    public void setTIPO_11_ID(long TIPO_11_ID) {
        this.TIPO_11_ID = TIPO_11_ID;
    }
    public String getSENTIDO_ORIGEN() {
			 	 return Utiles.esNulo(SENTIDO_ORIGEN);

    }
    
    public void setSENTIDO_ORIGEN(String SENTIDO_ORIGEN) {
        this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
    }
    public String getLINEA_ORIGEN() {
			 	 return Utiles.esNulo(LINEA_ORIGEN);

    }
    
    public void setLINEA_ORIGEN(String LINEA_ORIGEN) {
        this.LINEA_ORIGEN = LINEA_ORIGEN;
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
    public String getLINEA_DESTINO() {
			 	 return Utiles.esNulo(LINEA_DESTINO);

    }
    
    public void setLINEA_DESTINO(String LINEA_DESTINO) {
        this.LINEA_DESTINO = LINEA_DESTINO;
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

	
						    TIPO_11_ID = Utiles.getParameter(req,"TIPO_11_ID"+Utiles.esNulo(sufix));
				    SENTIDO_ORIGEN = Utiles.getParameter(req,"SENTIDO_ORIGEN"+Utiles.esNulo(sufix));
				    LINEA_ORIGEN = Utiles.getParameter(req,"LINEA_ORIGEN"+Utiles.esNulo(sufix));
				    IMSI_ORIGEN = Utiles.getParameter(req,"IMSI_ORIGEN"+Utiles.esNulo(sufix));
				    IMEI_ORIGEN = Utiles.getParameter(req,"IMEI_ORIGEN"+Utiles.esNulo(sufix));
				    SENTIDO_DESTINO = Utiles.getParameter(req,"SENTIDO_DESTINO"+Utiles.esNulo(sufix));
				    LINEA_DESTINO = Utiles.getParameter(req,"LINEA_DESTINO"+Utiles.esNulo(sufix));
				    IMSI_DESTINO = Utiles.getParameter(req,"IMSI_DESTINO"+Utiles.esNulo(sufix));
				    IMEI_DESTINO = Utiles.getParameter(req,"IMEI_DESTINO"+Utiles.esNulo(sufix));
				    FECHA_INICIO = Utiles.getParameter(req,"FECHA_INICIO"+Utiles.esNulo(sufix));
				    FECHA_FIN = Utiles.getParameter(req,"FECHA_FIN"+Utiles.esNulo(sufix));
				    DURACION = Utiles.getParameter(req,"DURACION"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


