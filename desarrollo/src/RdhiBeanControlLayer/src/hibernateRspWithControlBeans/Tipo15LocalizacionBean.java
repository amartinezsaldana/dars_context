// Generated 15-nov-2017 16:36:03 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class Tipo15LocalizacionBean {

	private int TIPO_15_ID;
	private String CGI;
	private String LATITUD_CELDA;
	private String LONGITUD_CELDA;
	private String DIRECCION_CELDA;
	private String PROVINCIA_CELDA;
	private String LOCALIDAD_CELDA;
	private String FECHA_INICIO;
	private String FECHA_FIN;
	private String DURACION;
	private int RECORD_NUMBER;
	private String ADDITIONAL_OTHER_INFO;
	private String ADDITIONAL_CONTACT_INFO;
	private int RESPONSE_ID;

	public Tipo15LocalizacionBean() {
	}

	public Tipo15LocalizacionBean(int TIPO_15_ID, int RESPONSE_ID) {
		this.TIPO_15_ID = TIPO_15_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo15LocalizacionBean(int TIPO_15_ID, String CGI,
			String LATITUD_CELDA, String LONGITUD_CELDA,
			String DIRECCION_CELDA, String PROVINCIA_CELDA,
			String LOCALIDAD_CELDA, String FECHA_INICIO, String FECHA_FIN,
			String DURACION, int RECORD_NUMBER, String ADDITIONAL_OTHER_INFO,
			String ADDITIONAL_CONTACT_INFO, int RESPONSE_ID) {
		this.TIPO_15_ID = TIPO_15_ID;
		this.CGI = CGI;
		this.LATITUD_CELDA = LATITUD_CELDA;
		this.LONGITUD_CELDA = LONGITUD_CELDA;
		this.DIRECCION_CELDA = DIRECCION_CELDA;
		this.PROVINCIA_CELDA = PROVINCIA_CELDA;
		this.LOCALIDAD_CELDA = LOCALIDAD_CELDA;
		this.FECHA_INICIO = FECHA_INICIO;
		this.FECHA_FIN = FECHA_FIN;
		this.DURACION = DURACION;
		this.RECORD_NUMBER = RECORD_NUMBER;
		this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
		this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public int getTIPO_15_ID() {
		return TIPO_15_ID;

	}

	public void setTIPO_15_ID(int TIPO_15_ID) {
		this.TIPO_15_ID = TIPO_15_ID;
	}

	public String getCGI() {
		return Utiles.esNulo(CGI);

	}

	public void setCGI(String CGI) {
		this.CGI = CGI;
	}

	public String getLATITUD_CELDA() {
		return Utiles.esNulo(LATITUD_CELDA);

	}

	public void setLATITUD_CELDA(String LATITUD_CELDA) {
		this.LATITUD_CELDA = LATITUD_CELDA;
	}

	public String getLONGITUD_CELDA() {
		return Utiles.esNulo(LONGITUD_CELDA);

	}

	public void setLONGITUD_CELDA(String LONGITUD_CELDA) {
		this.LONGITUD_CELDA = LONGITUD_CELDA;
	}

	public String getDIRECCION_CELDA() {
		return Utiles.esNulo(DIRECCION_CELDA);

	}

	public void setDIRECCION_CELDA(String DIRECCION_CELDA) {
		this.DIRECCION_CELDA = DIRECCION_CELDA;
	}

	public String getPROVINCIA_CELDA() {
		return Utiles.esNulo(PROVINCIA_CELDA);

	}

	public void setPROVINCIA_CELDA(String PROVINCIA_CELDA) {
		this.PROVINCIA_CELDA = PROVINCIA_CELDA;
	}

	public String getLOCALIDAD_CELDA() {
		return Utiles.esNulo(LOCALIDAD_CELDA);

	}

	public void setLOCALIDAD_CELDA(String LOCALIDAD_CELDA) {
		this.LOCALIDAD_CELDA = LOCALIDAD_CELDA;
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

	public int getRECORD_NUMBER() {
		return RECORD_NUMBER;

	}

	public void setRECORD_NUMBER(int RECORD_NUMBER) {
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

	public int getRESPONSE_ID() {
		return RESPONSE_ID;

	}

	public void setRESPONSE_ID(int RESPONSE_ID) {
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			TIPO_15_ID = Utiles.getParameterInt(req,
					"TIPO_15_ID" + Utiles.esNulo(sufix), 0);
			CGI = Utiles.getParameter(req, "CGI" + Utiles.esNulo(sufix));
			LATITUD_CELDA = Utiles.getParameter(req,
					"LATITUD_CELDA" + Utiles.esNulo(sufix));
			LONGITUD_CELDA = Utiles.getParameter(req,
					"LONGITUD_CELDA" + Utiles.esNulo(sufix));
			DIRECCION_CELDA = Utiles.getParameter(req, "DIRECCION_CELDA"
					+ Utiles.esNulo(sufix));
			PROVINCIA_CELDA = Utiles.getParameter(req, "PROVINCIA_CELDA"
					+ Utiles.esNulo(sufix));
			LOCALIDAD_CELDA = Utiles.getParameter(req, "LOCALIDAD_CELDA"
					+ Utiles.esNulo(sufix));
			FECHA_INICIO = Utiles.getParameter(req,
					"FECHA_INICIO" + Utiles.esNulo(sufix));
			FECHA_FIN = Utiles.getParameter(req,
					"FECHA_FIN" + Utiles.esNulo(sufix));
			DURACION = Utiles.getParameter(req,
					"DURACION" + Utiles.esNulo(sufix));
			RECORD_NUMBER = Utiles.getParameterInt(req, "RECORD_NUMBER"
					+ Utiles.esNulo(sufix), 0);
			ADDITIONAL_OTHER_INFO = Utiles.getParameter(req,
					"ADDITIONAL_OTHER_INFO" + Utiles.esNulo(sufix));
			ADDITIONAL_CONTACT_INFO = Utiles.getParameter(req,
					"ADDITIONAL_CONTACT_INFO" + Utiles.esNulo(sufix));
			RESPONSE_ID = Utiles.getParameterInt(req,
					"RESPONSE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
