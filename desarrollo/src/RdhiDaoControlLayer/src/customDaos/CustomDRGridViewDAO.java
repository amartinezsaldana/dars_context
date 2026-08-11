package customDaos;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;

import utilities.ADUtiles;
import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.Constants;
import utilities.constants.DBConstants;
import customBeans.CustomDRGridViewBean;
import exceptions.RdhiDAOException;

public class CustomDRGridViewDAO extends AbstractDAO{

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "SENT_REQUEST_GRID_VIEW";
	public static final String ALIAS = "sentRequestGridView";
	
	private int SENT_REQUEST_PK_ID;
	private int SENT_REQUEST_ID;
	private int CR_ID;
	private int INPUT_FIELD_ID;
	private String START_DATE;
	private String END_DATE;
	private String USER_NAME;
	private String CREATION_DATE;
	private String MODIFICATION_DATE;
	private int RDHI_STATE;
	private int FLOW_STATE_ID;
	private int DATA_HEADER_ID;
	private int PRIORITY_ID;
	private int ADDITIONAL_ATTACHMENT_ID;
	private String BEFORE_REQUEST_ID;
	private String DELIVERY_POINT_HIA;
	private String DELIVERY_POINT_HIB;
	private String RD_HEADER_ID;
	private String COMMENTS;
	private String REQUEST_NUMBER;
	private String COD_GRUPO;
	private int DILIG_PREV_ID;
	private String REJECTION_CAUSE;
	private String EDITING_USER_NAME;
	private int WARRANT_ATTACHMENT_ID;
	private String COMMENTS_TO_ADMIN;
	private String FILEPATH;
	private String FILENAME;
	private int IS_DELETED;
	
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private int CSP_ID;
	private int CSP_STANDARD;
	private String CSP_HOST_ALIAS;
	private String INPUT_FIELD_VALUE;
	//Valor de la descripción del tipo de input field
	private String IN_FIELD_TYPE_VALUE;
	private String IN_FIELD_TYPE_SHOW;
	private String FLOW_STATE_SHOW;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private String WARRANT_DOCUMENT_DATE;
	private int WARRANT_PK_ID;
	private String PROCEDURE_NUMBER;
	private String NUM_REF_INTERNA;
	private String REQUEST_STATUS_ID; //Se añade el ID para obtenerlo en la columna del grid correspondiente
	private String REQUEST_STATUS_NAME;
	private String REQUEST_STATUS_SHOW;
	private String QTIP;
	private int IN_FIELD_TYPE_ID;
	private int REQ_RSP_DATA_TYPE_ID;
	private String HI_STATE_SHOW;
	private String PRIORITY_DESC;
	private String START_HOUR;
	private String END_HOUR;
	private String ORIGINAL_WARRANT_DATE;
	private String CATALOGUE_REQUEST_SHOW;
	private String CR_PREALTA;
	private String READABLE_COD_GRUPO;
	private int INCIDENCE_COUNT;
	private int WARRANT_ROOT_ID;
	
	private String UNIDAD;
	private String ESPECIALIDAD;
	private String ORGANIZACION;
	
	private String NIV;
	
	public CustomDRGridViewDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}
	
	public CustomDRGridViewDAO(String dbConnection) {
		super(dbConnection);		
	}

	@Override
	public String getTabla() {
		return TABLA;
	}

	@Override
	public String getAlias() {
		return ALIAS;
	}

	public int getSENT_REQUEST_PK_ID() {
		return SENT_REQUEST_PK_ID;
	}

	public void setSENT_REQUEST_PK_ID(int sENT_REQUEST_PK_ID) {
		SENT_REQUEST_PK_ID = sENT_REQUEST_PK_ID;
	}

	public int getSENT_REQUEST_ID() {
		return SENT_REQUEST_ID;
	}

	public void setSENT_REQUEST_ID(int sENT_REQUEST_ID) {
		SENT_REQUEST_ID = sENT_REQUEST_ID;
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int cR_ID) {
		CR_ID = cR_ID;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int iNPUT_FIELD_ID) {
		INPUT_FIELD_ID = iNPUT_FIELD_ID;
	}

	public String getSTART_DATE() {
		return START_DATE;
	}

	public void setSTART_DATE(String sTART_DATE) {
		START_DATE = sTART_DATE;
	}

	public String getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(String eND_DATE) {
		END_DATE = eND_DATE;
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}

	public String getCREATION_DATE() {
		return CREATION_DATE;
	}

	public void setCREATION_DATE(String cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
	}

	public String getMODIFICATION_DATE() {
		return MODIFICATION_DATE;
	}

	public void setMODIFICATION_DATE(String mODIFICATION_DATE) {
		MODIFICATION_DATE = mODIFICATION_DATE;
	}

	public int getRDHI_STATE() {
		return RDHI_STATE;
	}

	public void setRDHI_STATE(int rDHI_STATE) {
		RDHI_STATE = rDHI_STATE;
	}

	public int getFLOW_STATE_ID() {
		return FLOW_STATE_ID;
	}

	public void setFLOW_STATE_ID(int fLOW_STATE_ID) {
		FLOW_STATE_ID = fLOW_STATE_ID;
	}

	public int getDATA_HEADER_ID() {
		return DATA_HEADER_ID;
	}

	public void setDATA_HEADER_ID(int dATA_HEADER_ID) {
		DATA_HEADER_ID = dATA_HEADER_ID;
	}

	public int getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(int pRIORITY_ID) {
		PRIORITY_ID = pRIORITY_ID;
	}

	public int getADDITIONAL_ATTACHMENT_ID() {
		return ADDITIONAL_ATTACHMENT_ID;
	}

	public void setADDITIONAL_ATTACHMENT_ID(int aDDITIONAL_ATTACHMENT_ID) {
		ADDITIONAL_ATTACHMENT_ID = aDDITIONAL_ATTACHMENT_ID;
	}

	public String getBEFORE_REQUEST_ID() {
		return BEFORE_REQUEST_ID;
	}

	public void setBEFORE_REQUEST_ID(String bEFORE_REQUEST_ID) {
		BEFORE_REQUEST_ID = bEFORE_REQUEST_ID;
	}

	public String getDELIVERY_POINT_HIA() {
		return DELIVERY_POINT_HIA;
	}

	public void setDELIVERY_POINT_HIA(String dELIVERY_POINT_HIA) {
		DELIVERY_POINT_HIA = dELIVERY_POINT_HIA;
	}

	public String getDELIVERY_POINT_HIB() {
		return DELIVERY_POINT_HIB;
	}

	public void setDELIVERY_POINT_HIB(String dELIVERY_POINT_HIB) {
		DELIVERY_POINT_HIB = dELIVERY_POINT_HIB;
	}

	public String getRD_HEADER_ID() {
		return RD_HEADER_ID;
	}

	public void setRD_HEADER_ID(String rD_HEADER_ID) {
		RD_HEADER_ID = rD_HEADER_ID;
	}

	public String getCOMMENTS() {
		return COMMENTS;
	}

	public void setCOMMENTS(String cOMMENTS) {
		COMMENTS = cOMMENTS;
	}

	public String getREQUEST_NUMBER() {
		return REQUEST_NUMBER;
	}

	public void setREQUEST_NUMBER(String rEQUEST_NUMBER) {
		REQUEST_NUMBER = rEQUEST_NUMBER;
	}

	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
		/*Ver ticket 0003087: Agregar columnas de Unidad y Especialidad*/
		try{
			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
				//Seteamos el valor de la unidad y la especialidad a partir del cod_grupo
				this.setUNIDAD(ADUtiles.getUnidad(cOD_GRUPO));
				this.setESPECIALIDAD(ADUtiles.getEspecialidad(cOD_GRUPO));
				this.setORGANIZACION(ADUtiles.getOrganizacion(cOD_GRUPO));
			}
		}catch(Exception e){
			Utiles.log.infoErrorLog("Se ha producido un error al cargar la unidad y especialidad en la clase: " + this.getClass());
		}
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int dILIG_PREV_ID) {
		DILIG_PREV_ID = dILIG_PREV_ID;
	}

	public String getREJECTION_CAUSE() {
		return REJECTION_CAUSE;
	}

	public void setREJECTION_CAUSE(String rEJECTION_CAUSE) {
		REJECTION_CAUSE = rEJECTION_CAUSE;
	}

	public String getEDITING_USER_NAME() {
		return EDITING_USER_NAME;
	}

	public void setEDITING_USER_NAME(String eDITING_USER_NAME) {
		EDITING_USER_NAME = eDITING_USER_NAME;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID) {
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return COMMENTS_TO_ADMIN;
	}

	public void setCOMMENTS_TO_ADMIN(String cOMMENTS_TO_ADMIN) {
		COMMENTS_TO_ADMIN = cOMMENTS_TO_ADMIN;
	}

	public String getFILEPATH() {
		return FILEPATH;
	}

	public void setFILEPATH(String fILEPATH) {
		FILEPATH = fILEPATH;
	}

	public String getFILENAME() {
		return FILENAME;
	}

	public void setFILENAME(String fILENAME) {
		FILENAME = fILENAME;
	}

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int iS_DELETED) {
		IS_DELETED = iS_DELETED;
	}

	public String getCSP_ALIAS() {
		return CSP_ALIAS;
	}

	public void setCSP_ALIAS(String cSP_ALIAS) {
		CSP_ALIAS = cSP_ALIAS;
	}

	public String getCSP_SHOW() {
		return CSP_SHOW;
	}

	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int cSP_STANDARD) {
		CSP_STANDARD = cSP_STANDARD;
	}

	public String getCSP_HOST_ALIAS() {
		return CSP_HOST_ALIAS;
	}

	public void setCSP_HOST_ALIAS(String cSP_HOST_ALIAS) {
		CSP_HOST_ALIAS = cSP_HOST_ALIAS;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}

	public String getIN_FIELD_TYPE_VALUE() {
		return IN_FIELD_TYPE_VALUE;
	}

	public void setIN_FIELD_TYPE_VALUE(String iN_FIELD_TYPE_VALUE) {
		IN_FIELD_TYPE_VALUE = iN_FIELD_TYPE_VALUE;
	}

	public String getIN_FIELD_TYPE_SHOW() {
		return IN_FIELD_TYPE_SHOW;
	}

	public void setIN_FIELD_TYPE_SHOW(String iN_FIELD_TYPE_SHOW) {
		IN_FIELD_TYPE_SHOW = iN_FIELD_TYPE_SHOW;
	}

	public String getFLOW_STATE_SHOW() {
		return FLOW_STATE_SHOW;
	}

	public void setFLOW_STATE_SHOW(String fLOW_STATE_SHOW) {
		FLOW_STATE_SHOW = fLOW_STATE_SHOW;
	}

	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}

	public void setWARRANT_ID_XML(String wARRANT_ID_XML) {
		WARRANT_ID_XML = wARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return WARRANT_CREATION_DATE;
	}

	public void setWARRANT_CREATION_DATE(String wARRANT_CREATION_DATE) {
		WARRANT_CREATION_DATE = wARRANT_CREATION_DATE;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}

	public void setWARRANT_PK_ID(int wARRANT_PK_ID) {
		WARRANT_PK_ID = wARRANT_PK_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}

	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}

	public String getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;
	}

	public void setREQUEST_STATUS_ID(String rEQUEST_STATUS_ID) {
		REQUEST_STATUS_ID = rEQUEST_STATUS_ID;
	}

	public String getREQUEST_STATUS_NAME() {
		return REQUEST_STATUS_NAME;
	}

	public void setREQUEST_STATUS_NAME(String rEQUEST_STATUS_NAME) {
		REQUEST_STATUS_NAME = rEQUEST_STATUS_NAME;
	}

	public String getREQUEST_STATUS_SHOW() {
		return REQUEST_STATUS_SHOW;
	}

	public void setREQUEST_STATUS_SHOW(String rEQUEST_STATUS_SHOW) {
		REQUEST_STATUS_SHOW = rEQUEST_STATUS_SHOW;
	}

	public String getQTIP() {
		return QTIP;
	}

	public void setQTIP(String qTIP) {
		QTIP = qTIP;
	}

	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(int iN_FIELD_TYPE_ID) {
		IN_FIELD_TYPE_ID = iN_FIELD_TYPE_ID;
	}

	public int getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;
	}

	public void setREQ_RSP_DATA_TYPE_ID(int rEQ_RSP_DATA_TYPE_ID) {
		REQ_RSP_DATA_TYPE_ID = rEQ_RSP_DATA_TYPE_ID;
	}

	public String getHI_STATE_SHOW() {
		return HI_STATE_SHOW;
	}

	public void setHI_STATE_SHOW(String hI_STATE_SHOW) {
		HI_STATE_SHOW = hI_STATE_SHOW;
	}

	public String getPRIORITY_DESC() {
		return PRIORITY_DESC;
	}

	public void setPRIORITY_DESC(String pRIORITY_DESC) {
		PRIORITY_DESC = pRIORITY_DESC;
	}

	public String getSTART_HOUR() {
		return START_HOUR;
	}

	public void setSTART_HOUR(String sTART_HOUR) {
		START_HOUR = sTART_HOUR;
	}

	public String getEND_HOUR() {
		return END_HOUR;
	}

	public void setEND_HOUR(String eND_HOUR) {
		END_HOUR = eND_HOUR;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return ORIGINAL_WARRANT_DATE;
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}

	public String getCATALOGUE_REQUEST_SHOW() {
		return CATALOGUE_REQUEST_SHOW;
	}

	public void setCATALOGUE_REQUEST_SHOW(String cATALOGUE_REQUEST_SHOW) {
		CATALOGUE_REQUEST_SHOW = cATALOGUE_REQUEST_SHOW;
	}

	public String getCR_PREALTA() {
		return CR_PREALTA;
	}

	public void setCR_PREALTA(String cR_PREALTA) {
		CR_PREALTA = cR_PREALTA;
	}

	public String getREADABLE_COD_GRUPO() {
		return READABLE_COD_GRUPO;
	}

	public void setREADABLE_COD_GRUPO(String rEADABLE_COD_GRUPO) {
		READABLE_COD_GRUPO = rEADABLE_COD_GRUPO;
	}
	
	public int getINCIDENCE_COUNT() {
		return INCIDENCE_COUNT;
	}
	
	public void setINCIDENCE_COUNT(int iNCIDENCE_COUNT) {
		INCIDENCE_COUNT = iNCIDENCE_COUNT;
	}
	
	public int getWARRANT_ROOT_ID() {
		return WARRANT_ROOT_ID;
	}
	
	public void setWARRANT_ROOT_ID(int wARRANT_ROOT_ID) {
		WARRANT_ROOT_ID = wARRANT_ROOT_ID;
	}
	
	public String getUNIDAD() {
		return UNIDAD;
	}

	public void setUNIDAD(String uNIDAD) {
		UNIDAD = uNIDAD;
	}

	public String getESPECIALIDAD() {
		return ESPECIALIDAD;
	}

	public void setESPECIALIDAD(String eSPECIALIDAD) {
		ESPECIALIDAD = eSPECIALIDAD;
	}

	public String queryLoadGridViewData(){
		String query = "SELECT /*+MONITOR*/ "+TABLA+".* FROM " + TABLA;
				
		//Hacemos el join con la tabla de relacion entre usuario y nodos
		query+=" LEFT JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";

		//Añadimos el JOIN con los permisos de usuarios
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME" 
				+" AND "+TABLA+".sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
				+" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE";	
		
		//Añadimos el filtrado de codigos de grupo
		//query += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
		//Añadimos el filtrado de permisos
		//query += " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "	
		query += " WHERE ( " +
				" (AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL) "
				//" (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
				//query += " WHERE ( (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY )"
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME =:P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) ) ";
		//Añadimos el filtrado de peticiones borradas
		query += " AND "+TABLA+".IS_DELETED = :P_DELETED";
		
		return query;
	}
	
	public String queryCountGridViewData(){
		String query = "SELECT COUNT(*) FROM " + TABLA;

		//Hacemos el join con la tabla de relaciones entre usuarios y nodos
		query+=" LEFT JOIN AD_USER_HIERARCHY_RELS ON " +
					TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
					" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";
		//Añadimos el JOIN con los permisos de usuarios
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME" 
		+" AND "+TABLA+".sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
		+" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE";
		
		//Añadimos el filtrado de codigos de grupo
		//query += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
		//Añadimos el filtrado de permisos
		//query += " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
		query += " WHERE ( " +
				" AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL "
				//" (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
				//query += " WHERE ( (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME ) "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY )"
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME =:P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) ) ";
		//Añadimos el filtrado de peticiones borradas
		query += " AND "+TABLA+".IS_DELETED = :P_DELETED";
		
		return query;
	}
	
	@Override
	public CustomDRGridViewBean toBean() throws RdhiDAOException {
		try {
			CustomDRGridViewBean obj = new CustomDRGridViewBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método para convertir el dao en un hashMap que usaremos para la ejecución de consultas sql con Spring.
	 * Se inicializa el hashmap con los datos existentes en el dao al llamar a este método.
	 * @return
	 * @throws RdhiDAOException
	 */
	@SuppressWarnings("unchecked")
	public void initHashMapValues() throws RdhiDAOException {
		try {
			CustomDRGridViewBean obj = new CustomDRGridViewBean();
			BeanUtils.copyProperties(obj, this);
			Map<String, Object> hMap = new HashMap<String, Object>();
			hMap = BeanUtils.describe(obj);
			this.bindParamHash = (HashMap<String, Object>) hMap;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("-- Error al mapear el DAO como un Hasmap -- "+ this.getClass().getName());
		}
	}
	
	/*Metodos que no usaremos ni sobreescribiremos para el custom por que es una vista*/
	@Override
	public String getPkColumnName() {
		return null;
	}	
	@Override
	public String getUpdate() {
		return null;
	}
	@Override
	public String getInsert() {
		return null;
	}
	@Override
	public String getSelect() {
		return null;
	}
	@Override
	public String getDelete() {
		return null;
	}

	public String getORGANIZACION() {
		return ORGANIZACION;
	}

	public void setORGANIZACION(String oRGANIZACION) {
		ORGANIZACION = oRGANIZACION;
	}	
	
	public String getNIV() {
		return NIV;
	}

	public void setNIV(String nIV) {
		NIV = nIV;
	}
}
