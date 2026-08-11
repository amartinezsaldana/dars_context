package customDaos;

import hibernateDaos.SentRequestsDAO;

import java.sql.ResultSet;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.FiltroRDHI;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import adBeans.ADUsersBean;
import customBeans.CustomSentRequestsForLeBean;
import exceptions.RdhiDAOException;

@SuppressWarnings("serial")
public class CustomSentRequestsForLeDAO extends SentRequestsDAO {
	public static final String TABLA = "SENT_REQUESTS";
	public static final String ALIAS = "sent_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}	
	

	private String DILIG_PREV_NAME;
	private String WARRANT_ID_XML;
	private String PROCEDURE_NUMBER;
	private String NUM_REF_INTERNA;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private int CSP_ID;
	private String USER_NAME;
	
	public CustomSentRequestsForLeDAO() {
	}

	public CustomSentRequestsForLeDAO(int SENT_REQUEST_PK_ID, String REQUEST_NUMBER, int SENT_REQUEST_ID, int CR_ID,
			int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String USER_NAME, String CREATION_DATE, String MODIFICATION_DATE,
			int RDHI_STATE, int FLOW_STATE_ID, int DATA_HEADER_ID,
			int PRIORITY_ID, int ADDITIONAL_ATTACHMENT_ID,
			String BEFORE_REQUEST_ID, String DELIVERY_POINT_HIA,
			String DELIVERY_POINT_HIB, String RD_HEADER_ID, String COMMENTS, String COD_GRUPO, int DILIG_PREV_ID,
			String REJECTION_CAUSE, String EDITING_USER_NAME, int WARRANT_ATTACHMENT_ID, String COMMENTS_TO_ADMIN,
			String FILEPATH, String FILENAME, int IS_DELETED, int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
		super(SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE,
				USER_NAME, CREATION_DATE, MODIFICATION_DATE, RDHI_STATE,
				FLOW_STATE_ID, DATA_HEADER_ID, PRIORITY_ID,
				ADDITIONAL_ATTACHMENT_ID, BEFORE_REQUEST_ID,
				DELIVERY_POINT_HIA, DELIVERY_POINT_HIB, RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID,
				REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN,
				FILEPATH,FILENAME, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID, NIV);
	}

	public CustomSentRequestsForLeDAO(int SENT_REQUEST_PK_ID, String REQUEST_NUMBER, int SENT_REQUEST_ID, int CR_ID,
			int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String CREATION_DATE, int DATA_HEADER_ID, int PRIORITY_ID,
			String RD_HEADER_ID, int WARRANT_ATTACHMENT_ID,  int IS_DELETED, int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
		super(SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID,
				CREATION_DATE, DATA_HEADER_ID, PRIORITY_ID, RD_HEADER_ID, REQUEST_NUMBER, WARRANT_ATTACHMENT_ID, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID, NIV);
	}
	
	public String getDILIG_PREV_NAME() {
		return DILIG_PREV_NAME;
	}

	public void setDILIG_PREV_NAME(String DILIG_PREV_NAME) {
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}
	
	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}

	public void setWARRANT_ID_XML(String WARRANT_ID_XML) {
		this.WARRANT_ID_XML = WARRANT_ID_XML;
	}
	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}
	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}

	public void setNUM_REF_INTERNA(String NUM_REF_INTERNA) {
		this.NUM_REF_INTERNA = NUM_REF_INTERNA;
	}
	public String getCSP_ALIAS() {
		return CSP_ALIAS;
	}

	public void setCSP_ALIAS(String CSP_ALIAS) {
		this.CSP_ALIAS = CSP_ALIAS;
	}
	public String getCSP_SHOW() {
		return CSP_SHOW;
	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}
	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}
	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String USER_NAME) {
		this.USER_NAME = USER_NAME;
	}


	public void load(ResultSet r) throws RdhiDAOException {
		try {
			 
			super.setSENT_REQUEST_PK_ID(r.getInt("SENT_REQUEST_PK_ID"));
			super.setCREATION_DATE(r.getString("CREATION_DATE"));
			super.setDILIG_PREV_ID(r.getInt("DILIG_PREV_ID"));
			super.setREQUEST_NUMBER(r.getString("REQUEST_NUMBER"));
			DILIG_PREV_NAME = r.getString("DILIG_PREV_NAME");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			PROCEDURE_NUMBER = r.getString("PROCEDURE_NUMBER");
			NUM_REF_INTERNA = r.getString("NUM_REF_INTERNA");
			CSP_ALIAS = r.getString("CSP_ALIAS");
			CSP_SHOW = r.getString("CSP_SHOW");
			CSP_ID = r.getInt("CSP_ID");
			USER_NAME = r.getString("USER_NAME");
			
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}

	
	/**
	 * Método para obtener la query para contar el numero de peticiones, teniendo en cuenta los filtros que se quieren aplicar
	 * 
	 * @return
	 */
	public String getSelectCountSentRequestsForGrid(Vector<FiltroRDHI> filtros,  ADUsersBean user,String fromDate, String toDate, String groupList) {
		select = " select"
				 +"  SENT_REQUESTS.SENT_REQUEST_PK_ID,"
				 +"  SENT_REQUESTS.CREATION_DATE,"
				 +"  SENT_REQUESTS.DILIG_PREV_ID,"
				 +"  DILIGENCIAS_PREVIAS.DILIG_PREV_NAME,"
				 +"	 WARRANTS.WARRANT_ID_XML,"
				 +"	 WARRANTS.PROCEDURE_NUMBER,"
				 +"	 WARRANTS.NUM_REF_INTERNA,"
				 +"	 SENT_REQUESTS.REQUEST_NUMBER,"
				 +"	 CSPS.CSP_ALIAS,"
				 +"	 CSPS.CSP_SHOW,"
				 +"	 CSPS.CSP_ID,"
				 +"	 SENT_REQUESTS.USER_NAME"
				 +" from SENT_REQUESTS"
				 +" LEFT OUTER JOIN DATA_HEADERS ON SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID"
				 +" LEFT OUTER JOIN CSPS ON DATA_HEADERS.CSP_ID = CSPS.CSP_ID"
				 +" LEFT OUTER JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID"
				 +" LEFT OUTER JOIN DILIGENCIAS_PREVIAS ON SENT_REQUESTS.DILIG_PREV_ID = DILIGENCIAS_PREVIAS.DILIG_PREV_ID"
				 +" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ user.getUSER_NAME()+"'" 
				 +"   AND SENT_REQUESTS.sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
				 +"   AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;		
		
		//Anadimos la lista de grupos que puede ver el usuario
		select += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
		
		select+= " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") ) ";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		select+= " AND SENT_REQUESTS.CREATION_DATE >= '" +fromDate+"'  AND SENT_REQUESTS.CREATION_DATE >= '"+toDate+"'";
		
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=") where 1=1 ";
		}
		
		select = "SELECT COUNT(*) FROM (" + select + ")";
		
		log.infoLog("getSelectCountSentRequestsForGrid(): "+select);
		return select;
	}

	/**
	 * Método para obtener la query para cargar los datos de las peticiones para mostrarlas en el grid
	 * 
	 * @return
	 */
	public String getSelectSentRequestsForFilteredGrid(int inicio, int numRegistros, String sort, String dir, ADUsersBean user,
			String warrant_code,String procedure_number,String dil_prev,String req_num,String fromDate, String toDate, int userId) {

		select = " select"
				 +"  SENT_REQUESTS.SENT_REQUEST_PK_ID,"
				 +"  SENT_REQUESTS.CREATION_DATE,"
				 +"  SENT_REQUESTS.DILIG_PREV_ID,"
				 +"  DILIGENCIAS_PREVIAS.DILIG_PREV_NAME,"
				 +"	 WARRANTS.WARRANT_ID_XML,"
				 +"	 WARRANTS.PROCEDURE_NUMBER,"
				 +"	 WARRANTS.NUM_REF_INTERNA,"
				 +"	 SENT_REQUESTS.REQUEST_NUMBER,"
				 +"	 CSPS.CSP_ALIAS,"
				 +"	 CSPS.CSP_SHOW,"
				 +"	 CSPS.CSP_ID,"
				 +"	 SENT_REQUESTS.USER_NAME"
				 +" from SENT_REQUESTS"
				 +" LEFT OUTER JOIN DATA_HEADERS ON SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID"
				 +" LEFT OUTER JOIN CSPS ON DATA_HEADERS.CSP_ID = CSPS.CSP_ID"
				 +" LEFT OUTER JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID"
				 +" LEFT OUTER JOIN DILIGENCIAS_PREVIAS ON SENT_REQUESTS.DILIG_PREV_ID = DILIGENCIAS_PREVIAS.DILIG_PREV_ID"
				 +" LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " 
				 + TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID "
				 +" AND AD_USER_HIERARCHY_RELS.USER_ID = " +userId
				 +" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ user.getUSER_NAME()+"'" 
				 +"   AND SENT_REQUESTS.sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
				 +"   AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;		
		
		
		//Anadimos la lista de grupos que puede ver el usuario
		select += " WHERE ( ";
		select += " AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL AND ";
		select+= " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") ) ";
		
//		warrant_code,procedure_number,dil_prev,req_num
		
		/* Anadimos filtro para cargar las peticiones por codigo de mandamiento */
		if(!warrant_code.isEmpty()){
			select+= " AND WARRANTS.WARRANT_ID_XML like '%" +Utiles.escapeStringFilter(warrant_code)+ "%'";
		}
		/* Anadimos filtro para cargar las peticiones por numero de procedimiento */
		if(!procedure_number.isEmpty()){
			select+= " AND WARRANTS.PROCEDURE_NUMBER like '%" +Utiles.escapeStringFilter(procedure_number)+ "%'";
		}
		/* Anadimos filtro para cargar las peticiones por codigo de mandamiento */
		if(!dil_prev.isEmpty()){
			select+= " AND DILIGENCIAS_PREVIAS.DILIG_PREV_NAME like '%" +Utiles.escapeStringFilter(dil_prev)+ "%'";
		}
		/* Anadimos filtro para cargar las peticiones por codigo de mandamiento */
		if(!req_num.isEmpty()){
			select+= " AND SENT_REQUESTS.REQUEST_NUMBER like '%" +Utiles.escapeStringFilter(req_num)+ "%'";
		}		
		
		select+= " AND SENT_REQUESTS.CREATION_DATE >= '" +fromDate+"'  AND SENT_REQUESTS.CREATION_DATE <= '"+toDate+"'";
		
		select+= " AND SENT_REQUESTS.FLOW_STATE_ID = " +Constants.CLOSED_STATE;
		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se añade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += ") ";
		}
		
		if (select.contains("seqnum")){

			select += "where seqnum > "+inicio+" AND seqnum <= "+numRegistros;
		}
		log.infoLog("getSelectSentRequestsForFilteredGrid(): "+select);
		return select;
	}
	
	public CustomSentRequestsForLeBean toBean() throws RdhiDAOException {
		try {
			CustomSentRequestsForLeBean obj = new CustomSentRequestsForLeBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomSentRequestsBean");
		}
	}
}
