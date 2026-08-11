// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo13TraficoBtsBean  {


     private long TIPO_13_ID;
     private String SENTIDO_ORIGEN;
     private String NUMERO_ORIGEN;
     private String CGI_ORIGEN;
     private String LATITUD_CELDA_ORIGEN;
     private String LONGITUD_CELDA_ORIGEN;
     private String DIRECCION_CELDA_ORIGEN;
     private String PROVINCIA_CELDA_ORIGEN;
     private String LOCALIDAD_CELDA_ORIGEN;
     private String IMSI_ORIGEN;
     private String IMEI_ORIGEN;
     private String NOMBRE_CLIENTE_ORIGEN;
     private String APELLIDO_CLIENTE_ORIGEN;
     private String DIRECCION_CLIENTE_ORIGEN;
     private String TIPO_DOCUMENTO_ORIGEN;
     private String DOCUMENTO_ORIGEN;
     private String SENTIDO_DESTINO;
     private String NUMERO_DESTINO;
     private String CGI_DESTINO;
     private String LATITUD_CELDA_DESTINO;
     private String LONGITUD_CELDA_DESTINO;
     private String DIRECCION_CELDA_DESTINO;
     private String PROVINCIA_CELDA_DESTINO;
     private String LOCALIDAD_CELDA_DESTINO;
     private String IMSI_DESTINO;
     private String IMEI_DESTINO;
     private String NOMBRE_CLIENTE_DESTINO;
     private String APELLIDO_CLIENTE_DESTINO;
     private String DIRECCION_CLIENTE_DESTINO;
     private String TIPO_DOCUMENTO_DESTINO;
     private String DOCUMENTO_DESTINO;
     private String FECHA_INICIO;
     private String FECHA_FIN;
     private String DURACION;
     private String TIPO_COMUNICACION_EVENTO;
     private String TIPO_SERVICIO_EVENTO;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo13TraficoBtsBean() {
    }

	
    public Tipo13TraficoBtsBean(long TIPO_13_ID, long RESPONSE_ID) {
        this.TIPO_13_ID = TIPO_13_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo13TraficoBtsBean(long TIPO_13_ID, String SENTIDO_ORIGEN, String NUMERO_ORIGEN, String CGI_ORIGEN, String LATITUD_CELDA_ORIGEN, String LONGITUD_CELDA_ORIGEN, String DIRECCION_CELDA_ORIGEN, String PROVINCIA_CELDA_ORIGEN, String LOCALIDAD_CELDA_ORIGEN, String IMSI_ORIGEN, String IMEI_ORIGEN, String NOMBRE_CLIENTE_ORIGEN, String APELLIDO_CLIENTE_ORIGEN, String DIRECCION_CLIENTE_ORIGEN, String TIPO_DOCUMENTO_ORIGEN, String DOCUMENTO_ORIGEN, String SENTIDO_DESTINO, String NUMERO_DESTINO, String CGI_DESTINO, String LATITUD_CELDA_DESTINO, String LONGITUD_CELDA_DESTINO, String DIRECCION_CELDA_DESTINO, String PROVINCIA_CELDA_DESTINO, String LOCALIDAD_CELDA_DESTINO, String IMSI_DESTINO, String IMEI_DESTINO, String NOMBRE_CLIENTE_DESTINO, String APELLIDO_CLIENTE_DESTINO, String DIRECCION_CLIENTE_DESTINO, String TIPO_DOCUMENTO_DESTINO, String DOCUMENTO_DESTINO, String FECHA_INICIO, String FECHA_FIN, String DURACION, String TIPO_COMUNICACION_EVENTO, String TIPO_SERVICIO_EVENTO, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_13_ID = TIPO_13_ID;
       this.SENTIDO_ORIGEN = SENTIDO_ORIGEN;
       this.NUMERO_ORIGEN = NUMERO_ORIGEN;
       this.CGI_ORIGEN = CGI_ORIGEN;
       this.LATITUD_CELDA_ORIGEN = LATITUD_CELDA_ORIGEN;
       this.LONGITUD_CELDA_ORIGEN = LONGITUD_CELDA_ORIGEN;
       this.DIRECCION_CELDA_ORIGEN = DIRECCION_CELDA_ORIGEN;
       this.PROVINCIA_CELDA_ORIGEN = PROVINCIA_CELDA_ORIGEN;
       this.LOCALIDAD_CELDA_ORIGEN = LOCALIDAD_CELDA_ORIGEN;
       this.IMSI_ORIGEN = IMSI_ORIGEN;
       this.IMEI_ORIGEN = IMEI_ORIGEN;
       this.NOMBRE_CLIENTE_ORIGEN = NOMBRE_CLIENTE_ORIGEN;
       this.APELLIDO_CLIENTE_ORIGEN = APELLIDO_CLIENTE_ORIGEN;
       this.DIRECCION_CLIENTE_ORIGEN = DIRECCION_CLIENTE_ORIGEN;
       this.TIPO_DOCUMENTO_ORIGEN = TIPO_DOCUMENTO_ORIGEN;
       this.DOCUMENTO_ORIGEN = DOCUMENTO_ORIGEN;
       this.SENTIDO_DESTINO = SENTIDO_DESTINO;
       this.NUMERO_DESTINO = NUMERO_DESTINO;
       this.CGI_DESTINO = CGI_DESTINO;
       this.LATITUD_CELDA_DESTINO = LATITUD_CELDA_DESTINO;
       this.LONGITUD_CELDA_DESTINO = LONGITUD_CELDA_DESTINO;
       this.DIRECCION_CELDA_DESTINO = DIRECCION_CELDA_DESTINO;
       this.PROVINCIA_CELDA_DESTINO = PROVINCIA_CELDA_DESTINO;
       this.LOCALIDAD_CELDA_DESTINO = LOCALIDAD_CELDA_DESTINO;
       this.IMSI_DESTINO = IMSI_DESTINO;
       this.IMEI_DESTINO = IMEI_DESTINO;
       this.NOMBRE_CLIENTE_DESTINO = NOMBRE_CLIENTE_DESTINO;
       this.APELLIDO_CLIENTE_DESTINO = APELLIDO_CLIENTE_DESTINO;
       this.DIRECCION_CLIENTE_DESTINO = DIRECCION_CLIENTE_DESTINO;
       this.TIPO_DOCUMENTO_DESTINO = TIPO_DOCUMENTO_DESTINO;
       this.DOCUMENTO_DESTINO = DOCUMENTO_DESTINO;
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
   
    public long getTIPO_13_ID() {
			     return TIPO_13_ID;

    }
    
    public void setTIPO_13_ID(long TIPO_13_ID) {
        this.TIPO_13_ID = TIPO_13_ID;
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
    public String getCGI_ORIGEN() {
			 	 return Utiles.esNulo(CGI_ORIGEN);

    }
    
    public void setCGI_ORIGEN(String CGI_ORIGEN) {
        this.CGI_ORIGEN = CGI_ORIGEN;
    }
    public String getLATITUD_CELDA_ORIGEN() {
			 	 return Utiles.esNulo(LATITUD_CELDA_ORIGEN);

    }
    
    public void setLATITUD_CELDA_ORIGEN(String LATITUD_CELDA_ORIGEN) {
        this.LATITUD_CELDA_ORIGEN = LATITUD_CELDA_ORIGEN;
    }
    public String getLONGITUD_CELDA_ORIGEN() {
			 	 return Utiles.esNulo(LONGITUD_CELDA_ORIGEN);

    }
    
    public void setLONGITUD_CELDA_ORIGEN(String LONGITUD_CELDA_ORIGEN) {
        this.LONGITUD_CELDA_ORIGEN = LONGITUD_CELDA_ORIGEN;
    }
    public String getDIRECCION_CELDA_ORIGEN() {
			 	 return Utiles.esNulo(DIRECCION_CELDA_ORIGEN);

    }
    
    public void setDIRECCION_CELDA_ORIGEN(String DIRECCION_CELDA_ORIGEN) {
        this.DIRECCION_CELDA_ORIGEN = DIRECCION_CELDA_ORIGEN;
    }
    public String getPROVINCIA_CELDA_ORIGEN() {
			 	 return Utiles.esNulo(PROVINCIA_CELDA_ORIGEN);

    }
    
    public void setPROVINCIA_CELDA_ORIGEN(String PROVINCIA_CELDA_ORIGEN) {
        this.PROVINCIA_CELDA_ORIGEN = PROVINCIA_CELDA_ORIGEN;
    }
    public String getLOCALIDAD_CELDA_ORIGEN() {
			 	 return Utiles.esNulo(LOCALIDAD_CELDA_ORIGEN);

    }
    
    public void setLOCALIDAD_CELDA_ORIGEN(String LOCALIDAD_CELDA_ORIGEN) {
        this.LOCALIDAD_CELDA_ORIGEN = LOCALIDAD_CELDA_ORIGEN;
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
    public String getNOMBRE_CLIENTE_ORIGEN() {
			 	 return Utiles.esNulo(NOMBRE_CLIENTE_ORIGEN);

    }
    
    public void setNOMBRE_CLIENTE_ORIGEN(String NOMBRE_CLIENTE_ORIGEN) {
        this.NOMBRE_CLIENTE_ORIGEN = NOMBRE_CLIENTE_ORIGEN;
    }
    public String getAPELLIDO_CLIENTE_ORIGEN() {
			 	 return Utiles.esNulo(APELLIDO_CLIENTE_ORIGEN);

    }
    
    public void setAPELLIDO_CLIENTE_ORIGEN(String APELLIDO_CLIENTE_ORIGEN) {
        this.APELLIDO_CLIENTE_ORIGEN = APELLIDO_CLIENTE_ORIGEN;
    }
    public String getDIRECCION_CLIENTE_ORIGEN() {
			 	 return Utiles.esNulo(DIRECCION_CLIENTE_ORIGEN);

    }
    
    public void setDIRECCION_CLIENTE_ORIGEN(String DIRECCION_CLIENTE_ORIGEN) {
        this.DIRECCION_CLIENTE_ORIGEN = DIRECCION_CLIENTE_ORIGEN;
    }
    public String getTIPO_DOCUMENTO_ORIGEN() {
			 	 return Utiles.esNulo(TIPO_DOCUMENTO_ORIGEN);

    }
    
    public void setTIPO_DOCUMENTO_ORIGEN(String TIPO_DOCUMENTO_ORIGEN) {
        this.TIPO_DOCUMENTO_ORIGEN = TIPO_DOCUMENTO_ORIGEN;
    }
    public String getDOCUMENTO_ORIGEN() {
			 	 return Utiles.esNulo(DOCUMENTO_ORIGEN);

    }
    
    public void setDOCUMENTO_ORIGEN(String DOCUMENTO_ORIGEN) {
        this.DOCUMENTO_ORIGEN = DOCUMENTO_ORIGEN;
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
    public String getCGI_DESTINO() {
			 	 return Utiles.esNulo(CGI_DESTINO);

    }
    
    public void setCGI_DESTINO(String CGI_DESTINO) {
        this.CGI_DESTINO = CGI_DESTINO;
    }
    public String getLATITUD_CELDA_DESTINO() {
			 	 return Utiles.esNulo(LATITUD_CELDA_DESTINO);

    }
    
    public void setLATITUD_CELDA_DESTINO(String LATITUD_CELDA_DESTINO) {
        this.LATITUD_CELDA_DESTINO = LATITUD_CELDA_DESTINO;
    }
    public String getLONGITUD_CELDA_DESTINO() {
			 	 return Utiles.esNulo(LONGITUD_CELDA_DESTINO);

    }
    
    public void setLONGITUD_CELDA_DESTINO(String LONGITUD_CELDA_DESTINO) {
        this.LONGITUD_CELDA_DESTINO = LONGITUD_CELDA_DESTINO;
    }
    public String getDIRECCION_CELDA_DESTINO() {
			 	 return Utiles.esNulo(DIRECCION_CELDA_DESTINO);

    }
    
    public void setDIRECCION_CELDA_DESTINO(String DIRECCION_CELDA_DESTINO) {
        this.DIRECCION_CELDA_DESTINO = DIRECCION_CELDA_DESTINO;
    }
    public String getPROVINCIA_CELDA_DESTINO() {
			 	 return Utiles.esNulo(PROVINCIA_CELDA_DESTINO);

    }
    
    public void setPROVINCIA_CELDA_DESTINO(String PROVINCIA_CELDA_DESTINO) {
        this.PROVINCIA_CELDA_DESTINO = PROVINCIA_CELDA_DESTINO;
    }
    public String getLOCALIDAD_CELDA_DESTINO() {
			 	 return Utiles.esNulo(LOCALIDAD_CELDA_DESTINO);

    }
    
    public void setLOCALIDAD_CELDA_DESTINO(String LOCALIDAD_CELDA_DESTINO) {
        this.LOCALIDAD_CELDA_DESTINO = LOCALIDAD_CELDA_DESTINO;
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
    public String getNOMBRE_CLIENTE_DESTINO() {
			 	 return Utiles.esNulo(NOMBRE_CLIENTE_DESTINO);

    }
    
    public void setNOMBRE_CLIENTE_DESTINO(String NOMBRE_CLIENTE_DESTINO) {
        this.NOMBRE_CLIENTE_DESTINO = NOMBRE_CLIENTE_DESTINO;
    }
    public String getAPELLIDO_CLIENTE_DESTINO() {
			 	 return Utiles.esNulo(APELLIDO_CLIENTE_DESTINO);

    }
    
    public void setAPELLIDO_CLIENTE_DESTINO(String APELLIDO_CLIENTE_DESTINO) {
        this.APELLIDO_CLIENTE_DESTINO = APELLIDO_CLIENTE_DESTINO;
    }
    public String getDIRECCION_CLIENTE_DESTINO() {
			 	 return Utiles.esNulo(DIRECCION_CLIENTE_DESTINO);

    }
    
    public void setDIRECCION_CLIENTE_DESTINO(String DIRECCION_CLIENTE_DESTINO) {
        this.DIRECCION_CLIENTE_DESTINO = DIRECCION_CLIENTE_DESTINO;
    }
    public String getTIPO_DOCUMENTO_DESTINO() {
			 	 return Utiles.esNulo(TIPO_DOCUMENTO_DESTINO);

    }
    
    public void setTIPO_DOCUMENTO_DESTINO(String TIPO_DOCUMENTO_DESTINO) {
        this.TIPO_DOCUMENTO_DESTINO = TIPO_DOCUMENTO_DESTINO;
    }
    public String getDOCUMENTO_DESTINO() {
			 	 return Utiles.esNulo(DOCUMENTO_DESTINO);

    }
    
    public void setDOCUMENTO_DESTINO(String DOCUMENTO_DESTINO) {
        this.DOCUMENTO_DESTINO = DOCUMENTO_DESTINO;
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

	
						    TIPO_13_ID = Utiles.getParameter(req,"TIPO_13_ID"+Utiles.esNulo(sufix));
				    SENTIDO_ORIGEN = Utiles.getParameter(req,"SENTIDO_ORIGEN"+Utiles.esNulo(sufix));
				    NUMERO_ORIGEN = Utiles.getParameter(req,"NUMERO_ORIGEN"+Utiles.esNulo(sufix));
				    CGI_ORIGEN = Utiles.getParameter(req,"CGI_ORIGEN"+Utiles.esNulo(sufix));
				    LATITUD_CELDA_ORIGEN = Utiles.getParameter(req,"LATITUD_CELDA_ORIGEN"+Utiles.esNulo(sufix));
				    LONGITUD_CELDA_ORIGEN = Utiles.getParameter(req,"LONGITUD_CELDA_ORIGEN"+Utiles.esNulo(sufix));
				    DIRECCION_CELDA_ORIGEN = Utiles.getParameter(req,"DIRECCION_CELDA_ORIGEN"+Utiles.esNulo(sufix));
				    PROVINCIA_CELDA_ORIGEN = Utiles.getParameter(req,"PROVINCIA_CELDA_ORIGEN"+Utiles.esNulo(sufix));
				    LOCALIDAD_CELDA_ORIGEN = Utiles.getParameter(req,"LOCALIDAD_CELDA_ORIGEN"+Utiles.esNulo(sufix));
				    IMSI_ORIGEN = Utiles.getParameter(req,"IMSI_ORIGEN"+Utiles.esNulo(sufix));
				    IMEI_ORIGEN = Utiles.getParameter(req,"IMEI_ORIGEN"+Utiles.esNulo(sufix));
				    NOMBRE_CLIENTE_ORIGEN = Utiles.getParameter(req,"NOMBRE_CLIENTE_ORIGEN"+Utiles.esNulo(sufix));
				    APELLIDO_CLIENTE_ORIGEN = Utiles.getParameter(req,"APELLIDO_CLIENTE_ORIGEN"+Utiles.esNulo(sufix));
				    DIRECCION_CLIENTE_ORIGEN = Utiles.getParameter(req,"DIRECCION_CLIENTE_ORIGEN"+Utiles.esNulo(sufix));
				    TIPO_DOCUMENTO_ORIGEN = Utiles.getParameter(req,"TIPO_DOCUMENTO_ORIGEN"+Utiles.esNulo(sufix));
				    DOCUMENTO_ORIGEN = Utiles.getParameter(req,"DOCUMENTO_ORIGEN"+Utiles.esNulo(sufix));
				    SENTIDO_DESTINO = Utiles.getParameter(req,"SENTIDO_DESTINO"+Utiles.esNulo(sufix));
				    NUMERO_DESTINO = Utiles.getParameter(req,"NUMERO_DESTINO"+Utiles.esNulo(sufix));
				    CGI_DESTINO = Utiles.getParameter(req,"CGI_DESTINO"+Utiles.esNulo(sufix));
				    LATITUD_CELDA_DESTINO = Utiles.getParameter(req,"LATITUD_CELDA_DESTINO"+Utiles.esNulo(sufix));
				    LONGITUD_CELDA_DESTINO = Utiles.getParameter(req,"LONGITUD_CELDA_DESTINO"+Utiles.esNulo(sufix));
				    DIRECCION_CELDA_DESTINO = Utiles.getParameter(req,"DIRECCION_CELDA_DESTINO"+Utiles.esNulo(sufix));
				    PROVINCIA_CELDA_DESTINO = Utiles.getParameter(req,"PROVINCIA_CELDA_DESTINO"+Utiles.esNulo(sufix));
				    LOCALIDAD_CELDA_DESTINO = Utiles.getParameter(req,"LOCALIDAD_CELDA_DESTINO"+Utiles.esNulo(sufix));
				    IMSI_DESTINO = Utiles.getParameter(req,"IMSI_DESTINO"+Utiles.esNulo(sufix));
				    IMEI_DESTINO = Utiles.getParameter(req,"IMEI_DESTINO"+Utiles.esNulo(sufix));
				    NOMBRE_CLIENTE_DESTINO = Utiles.getParameter(req,"NOMBRE_CLIENTE_DESTINO"+Utiles.esNulo(sufix));
				    APELLIDO_CLIENTE_DESTINO = Utiles.getParameter(req,"APELLIDO_CLIENTE_DESTINO"+Utiles.esNulo(sufix));
				    DIRECCION_CLIENTE_DESTINO = Utiles.getParameter(req,"DIRECCION_CLIENTE_DESTINO"+Utiles.esNulo(sufix));
				    TIPO_DOCUMENTO_DESTINO = Utiles.getParameter(req,"TIPO_DOCUMENTO_DESTINO"+Utiles.esNulo(sufix));
				    DOCUMENTO_DESTINO = Utiles.getParameter(req,"DOCUMENTO_DESTINO"+Utiles.esNulo(sufix));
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


