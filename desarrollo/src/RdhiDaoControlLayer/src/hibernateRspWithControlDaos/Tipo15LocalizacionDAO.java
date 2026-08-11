// Generated 15-nov-2017 16:36:50 by Hibernate Tools 3.4.0.CR1
package hibernateRspWithControlDaos;

import hibernateRspWithControlBeans.Tipo15LocalizacionBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Tipo15LocalizacionDAO extends AbstractRdhiRspDAO {

	public static final String TABLA = "TIPO_15_LOCALIZACION";
	public static final String ALIAS = "tipo_15_localizacion";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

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

	public Tipo15LocalizacionDAO() {
	}

	public Tipo15LocalizacionDAO(int TIPO_15_ID, int RESPONSE_ID) {
		this.TIPO_15_ID = TIPO_15_ID;
		this.RESPONSE_ID = RESPONSE_ID;
	}

	public Tipo15LocalizacionDAO(int TIPO_15_ID, String CGI,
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

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			TIPO_15_ID = r.getInt("TIPO_15_ID");
			CGI = r.getString("CGI");
			LATITUD_CELDA = r.getString("LATITUD_CELDA");
			LONGITUD_CELDA = r.getString("LONGITUD_CELDA");
			DIRECCION_CELDA = r.getString("DIRECCION_CELDA");
			PROVINCIA_CELDA = r.getString("PROVINCIA_CELDA");
			LOCALIDAD_CELDA = r.getString("LOCALIDAD_CELDA");
			FECHA_INICIO = r.getString("FECHA_INICIO");
			FECHA_FIN = r.getString("FECHA_FIN");
			DURACION = r.getString("DURACION");
			RECORD_NUMBER = r.getInt("RECORD_NUMBER");
			ADDITIONAL_OTHER_INFO = r.getString("ADDITIONAL_OTHER_INFO");
			ADDITIONAL_CONTACT_INFO = r.getString("ADDITIONAL_CONTACT_INFO");
			RESPONSE_ID = r.getInt("RESPONSE_ID");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( TIPO_15_ID, CGI, LATITUD_CELDA, LONGITUD_CELDA, DIRECCION_CELDA, PROVINCIA_CELDA, LOCALIDAD_CELDA, FECHA_INICIO, FECHA_FIN, DURACION, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"
				+ this.getTIPO_15_ID() + "', '" + escapeString(this.getCGI())
				+ "', '" + escapeString(this.getLATITUD_CELDA()) + "', '"
				+ escapeString(this.getLONGITUD_CELDA()) + "', '"
				+ escapeString(this.getDIRECCION_CELDA()) + "', '"
				+ escapeString(this.getPROVINCIA_CELDA()) + "', '"
				+ escapeString(this.getLOCALIDAD_CELDA()) + "', '"
				+ escapeString(this.getFECHA_INICIO()) + "', '"
				+ escapeString(this.getFECHA_FIN()) + "', '"
				+ escapeString(this.getDURACION()) + "', '"
				+ this.getRECORD_NUMBER() + "', '"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', '"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', '"
				+ this.getRESPONSE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".TIPO_15_ID='" + this.getTIPO_15_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TIPO_15_ID='" + this.getTIPO_15_ID()
				+ "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".TIPO_15_ID='" + this.getTIPO_15_ID() + "'," +

		ALIAS + ".CGI='" + escapeString(this.getCGI()) + "', " +

		ALIAS + ".LATITUD_CELDA='" + escapeString(this.getLATITUD_CELDA())
				+ "', " +

				ALIAS + ".LONGITUD_CELDA='"
				+ escapeString(this.getLONGITUD_CELDA()) + "', " +

				ALIAS + ".DIRECCION_CELDA='"
				+ escapeString(this.getDIRECCION_CELDA()) + "', " +

				ALIAS + ".PROVINCIA_CELDA='"
				+ escapeString(this.getPROVINCIA_CELDA()) + "', " +

				ALIAS + ".LOCALIDAD_CELDA='"
				+ escapeString(this.getLOCALIDAD_CELDA()) + "', " +

				ALIAS + ".FECHA_INICIO='"
				+ escapeString(this.getFECHA_INICIO()) + "', " +

				ALIAS + ".FECHA_FIN='" + escapeString(this.getFECHA_FIN())
				+ "', " +

				ALIAS + ".DURACION='" + escapeString(this.getDURACION())
				+ "', " +

				ALIAS + ".RECORD_NUMBER='" + this.getRECORD_NUMBER() + "'," +

				ALIAS + ".ADDITIONAL_OTHER_INFO='"
				+ escapeString(this.getADDITIONAL_OTHER_INFO()) + "', " +

				ALIAS + ".ADDITIONAL_CONTACT_INFO='"
				+ escapeString(this.getADDITIONAL_CONTACT_INFO()) + "', " +

				ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID() + "'" +

				" where " + ALIAS + ".TIPO_15_ID='" + this.getTIPO_15_ID()
				+ "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TIPO_15_ID like '%" + filtro + "%' or"
				+ ALIAS + ".CGI like '%" + filtro + "%' or" + ALIAS
				+ ".LATITUD_CELDA like '%" + filtro + "%' or" + ALIAS
				+ ".LONGITUD_CELDA like '%" + filtro + "%' or" + ALIAS
				+ ".DIRECCION_CELDA like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCIA_CELDA like '%" + filtro + "%' or" + ALIAS
				+ ".LOCALIDAD_CELDA like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_INICIO like '%" + filtro + "%' or" + ALIAS
				+ ".FECHA_FIN like '%" + filtro + "%' or" + ALIAS
				+ ".DURACION like '%" + filtro + "%' or" + ALIAS
				+ ".RECORD_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_OTHER_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".ADDITIONAL_CONTACT_INFO like '%" + filtro + "%' or" + ALIAS
				+ ".RESPONSE_ID like '%" + filtro + "%' ";
	}

	public Tipo15LocalizacionBean toBean() throws RdhiDAOException {
		try {
			Tipo15LocalizacionBean obj = new Tipo15LocalizacionBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
