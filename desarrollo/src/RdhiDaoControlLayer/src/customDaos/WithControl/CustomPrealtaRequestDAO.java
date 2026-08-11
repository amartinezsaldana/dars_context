package customDaos.WithControl;

import hibernateDaos.PrealtaRequestsDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.FiltroRDHI;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.InputFieldsConstants;
import customBeans.CustomPrealtaRequestBean;
import dao.BDproxyRDHI;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomPrealtaRequestDAO extends PrealtaRequestsDAO {
	
	public static final String TABLA = "PREALTA_REQUESTS";
	public static final String ALIAS = "prealta_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public CustomPrealtaRequestDAO() {

	}

	private String CSP_SHOW;
	private String IN_FIELD_TYPE_SHOW;
	private String CATALOGUE_REQUEST_SHOW;
	private String INPUT_FIELD_VALUE;
	private String QTIP;
	private String PREALTA_REQUEST_STATE_NAME;

	public String getCSP_SHOW() {
		return CSP_SHOW;
	}

	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
	}

	public String getIN_FIELD_TYPE_SHOW() {
		return IN_FIELD_TYPE_SHOW;
	}

	public void setIN_FIELD_TYPE_SHOW(String iN_FIELD_TYPE_SHOW) {
		IN_FIELD_TYPE_SHOW = iN_FIELD_TYPE_SHOW;
	}

	public String getCATALOGUE_REQUEST_SHOW() {
		return CATALOGUE_REQUEST_SHOW;
	}

	public void setCATALOGUE_REQUEST_SHOW(String cATALOGUE_REQUEST_SHOW) {
		CATALOGUE_REQUEST_SHOW = cATALOGUE_REQUEST_SHOW;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}

	public String getQTIP() {
		return QTIP;
	}

	public void setQTIP(String qTIP) {
		QTIP = qTIP;
	}
	
	public String getPREALTA_REQUEST_STATE_NAME() {
		return PREALTA_REQUEST_STATE_NAME;
	}

	public void setPREALTA_REQUEST_STATE_NAME(String pREALTA_REQUEST_STATE_NAME) {
		PREALTA_REQUEST_STATE_NAME = pREALTA_REQUEST_STATE_NAME;
	}

	public String selectAll(int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, int preAltaId) {
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se añade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		select = "select "+ALIAS+".* "
				+ ", INPUT_FIELDS.INPUT_FIELD_VALUE "
				+ ", CATALOGUE_REQUESTS.CATALOGUE_REQUEST_SHOW "
				+ ", CSPS.CSP_SHOW "
				+ ", CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID "
				+ ", INPUT_FIELD_TYPES.IN_FIELD_TYPE_SHOW "
				+ ", (CASE WHEN INPUT_FIELD_ADDR_INF.STREET_NAME IS NOT NULL THEN INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS
				+ ", (CASE WHEN INPUT_FIELD_COORDINATES.LONGITUDE IS NOT NULL THEN (INPUT_FIELD_COORDINATES.LONGITUDE  || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/'  || INPUT_FIELD_COORDINATES.MAP_DATUM  || '/'  || INPUT_FIELD_COORDINATES.AZIMUTH) END ) AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES
				+ ", (CASE WHEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE IS NOT NULL THEN   (INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID) END ) AS "	+InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE
				+ ", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN   (INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4
				+ ", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN  (INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6
				+ ", (CASE WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN (INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END )  AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT
				+ ", (CASE WHEN INPUT_FIELD_NAMES.FIRSTNAME IS NOT NULL THEN (INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_NAME
				+ ", (CASE WHEN INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE IS NOT NULL THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH
				+ ", (CASE WHEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER IS NOT NULL THEN (INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER)   END ) AS " + InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY
				+ ", (CASE WHEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM IS NOT NULL THEN  (INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE) END )  AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS;

		
		select += " from "+TABLA+" "+ALIAS;
		
		//anadir joins
		select += " LEFT OUTER JOIN CSPS ON "+ ALIAS +".CSP_ID = CSPS.CSP_ID"
				+ " LEFT OUTER JOIN INPUT_FIELDS ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_ADDR_INF ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID"
				+ " LEFT OUTER JOIN TOWNS ON INPUT_FIELD_ADDR_INF.TOWN_CODE = TOWNS.TOWN_CODE_XML"
				+ " LEFT OUTER JOIN INPUT_FIELD_COORDINATES ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_IP_PORT ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NAMES ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID"				
				+ " LEFT OUTER JOIN INPUT_FIELD_AUTH_INF ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_PAYMENTS ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_TELEPHONY ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID"
				+ " LEFT OUTER JOIN CATALOGUE_REQUESTS ON "+ ALIAS +".CR_ID = CATALOGUE_REQUESTS.CR_ID"
				+ " INNER JOIN INPUT_FIELD_TYPES ON INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID";
		
		select += " where "+ALIAS+".prealta_id = "+preAltaId+" and "+ALIAS+".IS_HIA = "+Constants.NO_HIA_REQUESTS;
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		//aNadimos los filtros para los inputFields
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=" where 1=1";
			select+= getFiltroInputField(filtros);
		}
		
		select = "SELECT COUNT(*) FROM (" + select + ")";
		
		log.infoLog("selectAll(): "+select);
		return select;
	}
	
	public String getSelectPreAltaRequestsForGrid(int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, int preAltaId){		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se añade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		select = "select "+ALIAS+".* "
				+ ", INPUT_FIELDS.INPUT_FIELD_VALUE"
				+ ", CATALOGUE_REQUESTS.CATALOGUE_REQUEST_SHOW "
				+ ", CSPS.CSP_SHOW "
				+ ", PREALTA_REQUEST_STATES.PREALTA_REQUEST_STATE_NAME "
				+ ", CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID "
				+ ", INPUT_FIELD_TYPES.IN_FIELD_TYPE_SHOW "
				+ ", (CASE WHEN INPUT_FIELD_ADDR_INF.STREET_NAME IS NOT NULL THEN INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS
				+ ", (CASE WHEN INPUT_FIELD_COORDINATES.LONGITUDE IS NOT NULL THEN (INPUT_FIELD_COORDINATES.LONGITUDE  || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/'  || INPUT_FIELD_COORDINATES.MAP_DATUM  || '/'  || INPUT_FIELD_COORDINATES.AZIMUTH) END ) AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES
				+ ", (CASE WHEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE IS NOT NULL THEN   (INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID) END ) AS "	+InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE
				+ ", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN   (INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4
				+ ", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN  (INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6
				+ ", (CASE WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN (INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END )  AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT
				+ ", (CASE WHEN INPUT_FIELD_NAMES.FIRSTNAME IS NOT NULL THEN (INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_NAME
				+ ", (CASE WHEN INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE IS NOT NULL THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH
				+ ", (CASE WHEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER IS NOT NULL THEN (INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER)   END ) AS " + InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY
				+ ", (CASE WHEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM IS NOT NULL THEN  (INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE) END )  AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS;
		
		select += " from "+TABLA+" "+ALIAS;
		
		//anadir joins
		select += " LEFT OUTER JOIN CSPS ON "+ ALIAS +".CSP_ID = CSPS.CSP_ID"
				+ " LEFT OUTER JOIN PREALTA_REQUEST_STATES ON "+ ALIAS +".PREALTA_REQUEST_STATE_ID = PREALTA_REQUEST_STATES.PREALTA_REQUEST_STATE_ID"
				+ " LEFT OUTER JOIN INPUT_FIELDS ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_ADDR_INF ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID"
				+ " LEFT OUTER JOIN TOWNS ON INPUT_FIELD_ADDR_INF.TOWN_CODE = TOWNS.TOWN_CODE_XML"
				+ " LEFT OUTER JOIN INPUT_FIELD_COORDINATES ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_IP_PORT ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NAMES ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID"				
				+ " LEFT OUTER JOIN INPUT_FIELD_AUTH_INF ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_PAYMENTS ON "+ ALIAS +".INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_TELEPHONY ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID"
				+ " LEFT OUTER JOIN CATALOGUE_REQUESTS ON "+ ALIAS +".CR_ID = CATALOGUE_REQUESTS.CR_ID"
				+ " INNER JOIN INPUT_FIELD_TYPES ON INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID";
		
		select += " where "+ALIAS+".prealta_id = "+preAltaId+" and "+ALIAS+".IS_HIA = "+Constants.NO_HIA_REQUESTS;
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		/**
		 * ELIMINAMOS LA PAGINACION
		 */
//		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
//		//Se añade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += ") ";
		}
		
		//aNadimos los filtros para los inputFields
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+= " ) where 1=1 ";
			select+= getFiltroInputField(filtros);
			select+= " )";
		}
		
//		//terminamos el select para la paginacion
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select "); 
//			select += "and seqnum > "+inicio+" AND seqnum <= "+numRegistros+")";
		}
//		else
//		{
//			select += "where seqnum > "+inicio+" AND seqnum <= "+numRegistros;
//		}
		
		return select;
	}
	
	public String getDeleteQueryFromPreAltaReq(ArrayList<String> listaIds) throws Exception{

		String lista = Utiles.formatListToString(listaIds);

		String query="DELETE FROM "+ TABLA +" WHERE PREALTA_REQUEST_ID IN ("+lista+")" ;
		return query;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			super.load(r);
			CSP_SHOW = r.getString("CSP_SHOW");
			CATALOGUE_REQUEST_SHOW = r.getString("CATALOGUE_REQUEST_SHOW");
			IN_FIELD_TYPE_SHOW = r.getString("IN_FIELD_TYPE_SHOW");
			PREALTA_REQUEST_STATE_NAME = r.getString("PREALTA_REQUEST_STATE_NAME");
			
			//Almacenamos en INPUT_FIELD_VALUE los datos obtenidos de la peticion compleja 
			if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_IP_PORT)
			{
				String ip = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4);
				if (ip != null && !ip.isEmpty() && ip.indexOf(":") > 0)
				{
					INPUT_FIELD_VALUE = ip;
					QTIP = "IP: "+ip;
		
				}
				else
				{
					ip = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6);
					if (ip != null && !ip.isEmpty() && ip.indexOf(":") > 0)
					{
						INPUT_FIELD_VALUE = ip;
						QTIP = "IP: "+ip;
					}
					else
					{
						ip = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT);
						if (ip != null && !ip.isEmpty() && ip.indexOf(":") > 0)
						{
							INPUT_FIELD_VALUE = ip;
							QTIP = "IP: "+ip;
						}
					}
				}
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_TELEPHONY || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_MSISDN)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY);
				QTIP = "Numero: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_NAME)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_NAME);
				QTIP = "Nombre: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_FACT_ADDRESS || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_INST_ADDRESS)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS);
				QTIP = "Direccion: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_SERIAL_NUMBER)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE);
				QTIP = "Numero de serie: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_COORDINATES)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES);
				String tokens[] = INPUT_FIELD_VALUE.split("/");
				String longitude = null,latitude = null,azimuth = "-",mapDatum = "-";
				//Validacion realizada para prevenir un caso extremo: El borrado de INPUT_FIELD_COORDINATES y no de las demas tablas.
				if(tokens.length > 1){
					longitude = INPUT_FIELD_VALUE.substring(0,11);
					latitude  = INPUT_FIELD_VALUE.substring(12,22);
					//Validacion realizada para discernir si vienen el Azimuth y el MapDatum.
					if(tokens.length == 3){
						mapDatum  = tokens[1];
						azimuth   = tokens[2];
					//Si no vienen los dos campos de forma simultanea.
					}else if(tokens.length == 2){
						//Como el Azimuth tiene que tener una longitud de tres caracteres como max, sabremos que es el Azimuth el campo introducido
						//Ya que el MapDatum tiene una longitud minima de 5 ( WGS84).
						if(tokens[1].length() <= 3){
							azimuth = tokens[1];
						}else{
							mapDatum  = tokens[1];
						}
					}
					QTIP = "<b>Longitud</b>: "+longitude +"<br/><b>Latitud</b>: "+ latitude + "<br/><b>MapDatum</b>: "+mapDatum + "<br/><b>Azimuth</b>: "+azimuth;
				}
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_DNI || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_CIF || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_PASSPORT || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_NIE){
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH);
				QTIP = "Numero autenticacion: "+INPUT_FIELD_VALUE;
			}
			else
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_GENERIC);
				QTIP = INPUT_FIELD_VALUE;
			}
			
			//Peticiones de pago, se separan para poder definir el QTIP.
			if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_CREDIT_CARD || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_BANK_ACCOUNT)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS);
				//Formateado de los InputField tipo Payments.
				String[] tokens = INPUT_FIELD_VALUE.split("-");
				
				QTIP = "<b>Cuenta bancaria</b> : "+tokens[0]+"<br/><b>Importe</b> : "+tokens[1]+"\u20AC<br/>\n<b>Fecha</b> : "+Utiles.formatGeneralizedTimeRDHItoString(tokens[2])+"<br/>";
			}
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de " + this.getClass().getName());
		}
	}

	public CustomPrealtaRequestBean toBean() throws RdhiDAOException {
		try {
			CustomPrealtaRequestBean obj = new CustomPrealtaRequestBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

	public String rejectHIARequest(String prealtaRequestId) throws RdhiDAOException {
		String update = "UPDATE PREALTA_REQUESTS set IS_HIA = 2 where PREALTA_REQUEST_ID = \'" + prealtaRequestId
				+ "\'";
		return update;
	}

	public String getCountQuery(int prealta_pk_id) {
		select = "SELECT COUNT(*) FROM PREALTA_REQUESTS WHERE PREALTA_ID =" + prealta_pk_id;
		return select;
	}
	
	public String getPrealtaRequestsFromPrealtaPkId(int prealtaPkId){
		select = "SELECT * FROM PREALTA_REQUESTS WHERE PREALTA_ID =" + prealtaPkId;
		return select;
	}

	public int getCount(int prealta_pk_id) throws RdhiManagerException {
		long count = 0;
		ResultSet rs = null;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(getCountQuery(prealta_pk_id));
			synchronized (this) {
				rs = pst.executeQuery();
				if (rs.next()) {
					count = rs.getInt(1);
				} else {
					log.infoErrorLog(
							"Excepcion en clase CustomPrealtaRequestDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
					throw new RdhiManagerException(
							"Excepcion en clase CustomPrealtaRequestDAO: No se puede recoger el valor de PREALTA_ID_SEQ");
				}
			}
		} catch (SQLException e) {
			logError.errorLog(CustomPrealtaRequestDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomPrealtaRequestDAO: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(CustomPrealtaRequestDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomPrealtaRequestDAO:: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
			try { if (rs != null) rs.close(); } catch (Exception e) {
				logError.errorLog(CustomPrealtaRequestDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaRequestDAO: "+e.getMessage(),e);
				exMsg=e.getMessage();
			}
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaRequestDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaRequestDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaRequestDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaRequestDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return (int) count;
	}

	public int updateHIA(String prealtaRequestId) throws RdhiManagerException {
		int count = 0;
		Connection con = null;
		BDproxyRDHI BDP = new BDproxyRDHI();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(rejectHIARequest(prealtaRequestId));
			synchronized (this) {
				count = pst.executeUpdate();
			}
		} catch (SQLException e) {
			logError.errorLog(CustomPrealtaRequestDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomPrealtaRequestDAO: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(CustomPrealtaRequestDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomPrealtaRequestDAO:: " + e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}finally {
			String exMsg = "";
			
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaRequestDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaRequestDAO: "+e.getMessage(),e);
            	exMsg=e.getMessage();
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomPrealtaRequestDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaRequestDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiManagerException(exMsg);
            }
		}
		return count;
	}
	
	/**
 	 * Metodo utilizado para generar el filtro de la consulta dado el Vector con todos los filtros.
 	 * @return
 	 */

 	private String getFiltroInputField(Vector filtros){

 		String ret=new String();
 		for(int i=0; i<filtros.size(); i++){
 			FiltroRDHI filtro = (FiltroRDHI)filtros.get(i);
 			String filterName = filtro.getNombre();
 			//Caso especial para filtrar desde el grid por input Field
 			//No se pone INPUT_FIELD_VALUE para poner un and en el primer caso
 			//INPUT_FIELD_VALUE siempre es el primer filtro que se aNade 
			if (InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_NAME.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH.equals(filterName)
					|| InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY.equals(filterName)) 			{
 				ret+=" or ";
 				ret+=filtro.convertToString("oracle");
 			}
 			else if (InputFieldsConstants.RDHI_ALIAS_FIELD_GENERIC.equals(filterName))
 			{
 				//Para los casos en los que se filtre por varios campos en el grid y uno de ellos sea el inputField
 				ret+=" and ";
 				ret+=filtro.convertToString("oracle");
 			}
 		}

 		return ret;

 	}
 	/**
 	 * Devuelve la query para poner el PREALTA_REQUEST_STATE_ID a 1 a partir de PREALTA_ID
 	 * @param idPreAlta
 	 * @return
 	 */
 	public String getRollbackPrealtaRequestsFromPrealtaId(int idPreAlta){
		String queryUpdate = "update " + TABLA + " set PREALTA_REQUEST_STATE_ID=1 where PREALTA_ID = " + idPreAlta;
		return queryUpdate;
	}
 	
}