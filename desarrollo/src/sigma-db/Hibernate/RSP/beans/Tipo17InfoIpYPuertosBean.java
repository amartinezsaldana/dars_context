// Generated 17-ene-2020 11:11:57 by Hibernate Tools 3.5.0.Final
package hibernateRspBeans;



import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;public class Tipo17InfoIpYPuertosBean  {


     private long TIPO_17_ID;
     private String FECHA_INICIO_ASIGN_IP;
     private String FECHA_FIN_ASIGN_IP;
     private String DURACION_ASIGN_IP;
     private String IPV4;
     private String IPV6;
     private String IPV6_CON_RANGO;
     private String RANGO_IPV6;
     private String PUERTO_ASIGNADO;
     private String FECHA_INICIO_ASIGN_PUERTO;
     private String FECHA_FIN_ASIGN_PUERTO;
     private String NUMERO_LINEA_GPRS;
     private String NUMERO_LINEA_ADSL;
     private long RECORD_NUMBER;
     private String ADDITIONAL_OTHER_INFO;
     private String ADDITIONAL_CONTACT_INFO;
     private long RESPONSE_ID;

    public Tipo17InfoIpYPuertosBean() {
    }

	
    public Tipo17InfoIpYPuertosBean(long TIPO_17_ID, long RESPONSE_ID) {
        this.TIPO_17_ID = TIPO_17_ID;
        this.RESPONSE_ID = RESPONSE_ID;
    }
    public Tipo17InfoIpYPuertosBean(long TIPO_17_ID, String FECHA_INICIO_ASIGN_IP, String FECHA_FIN_ASIGN_IP, String DURACION_ASIGN_IP, String IPV4, String IPV6, String IPV6_CON_RANGO, String RANGO_IPV6, String PUERTO_ASIGNADO, String FECHA_INICIO_ASIGN_PUERTO, String FECHA_FIN_ASIGN_PUERTO, String NUMERO_LINEA_GPRS, String NUMERO_LINEA_ADSL, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
       this.TIPO_17_ID = TIPO_17_ID;
       this.FECHA_INICIO_ASIGN_IP = FECHA_INICIO_ASIGN_IP;
       this.FECHA_FIN_ASIGN_IP = FECHA_FIN_ASIGN_IP;
       this.DURACION_ASIGN_IP = DURACION_ASIGN_IP;
       this.IPV4 = IPV4;
       this.IPV6 = IPV6;
       this.IPV6_CON_RANGO = IPV6_CON_RANGO;
       this.RANGO_IPV6 = RANGO_IPV6;
       this.PUERTO_ASIGNADO = PUERTO_ASIGNADO;
       this.FECHA_INICIO_ASIGN_PUERTO = FECHA_INICIO_ASIGN_PUERTO;
       this.FECHA_FIN_ASIGN_PUERTO = FECHA_FIN_ASIGN_PUERTO;
       this.NUMERO_LINEA_GPRS = NUMERO_LINEA_GPRS;
       this.NUMERO_LINEA_ADSL = NUMERO_LINEA_ADSL;
       this.RECORD_NUMBER = RECORD_NUMBER;
       this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
       this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
       this.RESPONSE_ID = RESPONSE_ID;
    }
   
    public long getTIPO_17_ID() {
			     return TIPO_17_ID;

    }
    
    public void setTIPO_17_ID(long TIPO_17_ID) {
        this.TIPO_17_ID = TIPO_17_ID;
    }
    public String getFECHA_INICIO_ASIGN_IP() {
			 	 return Utiles.esNulo(FECHA_INICIO_ASIGN_IP);

    }
    
    public void setFECHA_INICIO_ASIGN_IP(String FECHA_INICIO_ASIGN_IP) {
        this.FECHA_INICIO_ASIGN_IP = FECHA_INICIO_ASIGN_IP;
    }
    public String getFECHA_FIN_ASIGN_IP() {
			 	 return Utiles.esNulo(FECHA_FIN_ASIGN_IP);

    }
    
    public void setFECHA_FIN_ASIGN_IP(String FECHA_FIN_ASIGN_IP) {
        this.FECHA_FIN_ASIGN_IP = FECHA_FIN_ASIGN_IP;
    }
    public String getDURACION_ASIGN_IP() {
			 	 return Utiles.esNulo(DURACION_ASIGN_IP);

    }
    
    public void setDURACION_ASIGN_IP(String DURACION_ASIGN_IP) {
        this.DURACION_ASIGN_IP = DURACION_ASIGN_IP;
    }
    public String getIPV4() {
			 	 return Utiles.esNulo(IPV4);

    }
    
    public void setIPV4(String IPV4) {
        this.IPV4 = IPV4;
    }
    public String getIPV6() {
			 	 return Utiles.esNulo(IPV6);

    }
    
    public void setIPV6(String IPV6) {
        this.IPV6 = IPV6;
    }
    public String getIPV6_CON_RANGO() {
			 	 return Utiles.esNulo(IPV6_CON_RANGO);

    }
    
    public void setIPV6_CON_RANGO(String IPV6_CON_RANGO) {
        this.IPV6_CON_RANGO = IPV6_CON_RANGO;
    }
    public String getRANGO_IPV6() {
			 	 return Utiles.esNulo(RANGO_IPV6);

    }
    
    public void setRANGO_IPV6(String RANGO_IPV6) {
        this.RANGO_IPV6 = RANGO_IPV6;
    }
    public String getPUERTO_ASIGNADO() {
			 	 return Utiles.esNulo(PUERTO_ASIGNADO);

    }
    
    public void setPUERTO_ASIGNADO(String PUERTO_ASIGNADO) {
        this.PUERTO_ASIGNADO = PUERTO_ASIGNADO;
    }
    public String getFECHA_INICIO_ASIGN_PUERTO() {
			 	 return Utiles.esNulo(FECHA_INICIO_ASIGN_PUERTO);

    }
    
    public void setFECHA_INICIO_ASIGN_PUERTO(String FECHA_INICIO_ASIGN_PUERTO) {
        this.FECHA_INICIO_ASIGN_PUERTO = FECHA_INICIO_ASIGN_PUERTO;
    }
    public String getFECHA_FIN_ASIGN_PUERTO() {
			 	 return Utiles.esNulo(FECHA_FIN_ASIGN_PUERTO);

    }
    
    public void setFECHA_FIN_ASIGN_PUERTO(String FECHA_FIN_ASIGN_PUERTO) {
        this.FECHA_FIN_ASIGN_PUERTO = FECHA_FIN_ASIGN_PUERTO;
    }
    public String getNUMERO_LINEA_GPRS() {
			 	 return Utiles.esNulo(NUMERO_LINEA_GPRS);

    }
    
    public void setNUMERO_LINEA_GPRS(String NUMERO_LINEA_GPRS) {
        this.NUMERO_LINEA_GPRS = NUMERO_LINEA_GPRS;
    }
    public String getNUMERO_LINEA_ADSL() {
			 	 return Utiles.esNulo(NUMERO_LINEA_ADSL);

    }
    
    public void setNUMERO_LINEA_ADSL(String NUMERO_LINEA_ADSL) {
        this.NUMERO_LINEA_ADSL = NUMERO_LINEA_ADSL;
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

	
						    TIPO_17_ID = Utiles.getParameter(req,"TIPO_17_ID"+Utiles.esNulo(sufix));
				    FECHA_INICIO_ASIGN_IP = Utiles.getParameter(req,"FECHA_INICIO_ASIGN_IP"+Utiles.esNulo(sufix));
				    FECHA_FIN_ASIGN_IP = Utiles.getParameter(req,"FECHA_FIN_ASIGN_IP"+Utiles.esNulo(sufix));
				    DURACION_ASIGN_IP = Utiles.getParameter(req,"DURACION_ASIGN_IP"+Utiles.esNulo(sufix));
				    IPV4 = Utiles.getParameter(req,"IPV4"+Utiles.esNulo(sufix));
				    IPV6 = Utiles.getParameter(req,"IPV6"+Utiles.esNulo(sufix));
				    IPV6_CON_RANGO = Utiles.getParameter(req,"IPV6_CON_RANGO"+Utiles.esNulo(sufix));
				    RANGO_IPV6 = Utiles.getParameter(req,"RANGO_IPV6"+Utiles.esNulo(sufix));
				    PUERTO_ASIGNADO = Utiles.getParameter(req,"PUERTO_ASIGNADO"+Utiles.esNulo(sufix));
				    FECHA_INICIO_ASIGN_PUERTO = Utiles.getParameter(req,"FECHA_INICIO_ASIGN_PUERTO"+Utiles.esNulo(sufix));
				    FECHA_FIN_ASIGN_PUERTO = Utiles.getParameter(req,"FECHA_FIN_ASIGN_PUERTO"+Utiles.esNulo(sufix));
				    NUMERO_LINEA_GPRS = Utiles.getParameter(req,"NUMERO_LINEA_GPRS"+Utiles.esNulo(sufix));
				    NUMERO_LINEA_ADSL = Utiles.getParameter(req,"NUMERO_LINEA_ADSL"+Utiles.esNulo(sufix));
				    RECORD_NUMBER = Utiles.getParameter(req,"RECORD_NUMBER"+Utiles.esNulo(sufix));
				    ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,"ADDITIONAL_OTHER_INFO"+Utiles.esNulo(sufix));
				    ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,"ADDITIONAL_CONTACT_INFO"+Utiles.esNulo(sufix));
				    RESPONSE_ID = Utiles.getParameter(req,"RESPONSE_ID"+Utiles.esNulo(sufix));
}
	
}


