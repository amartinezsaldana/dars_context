package customDaos;

import java.sql.Blob;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;

import utilities.ADUtiles;
import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.Constants;
import utilities.constants.DBConstants;
import customBeans.CustomHI1GridViewBean;
import exceptions.RdhiDAOException;

public class CustomHI1GridViewDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "HI1_REQUEST_GRID_VIEW";
	public static final String ALIAS = "hi1RequestGridView";

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	private int HI1_REQUEST_PK_ID;
	private int HI1_REQUEST_ID;
	private String REQUEST_ID;
	private int WARRANT_ATTACHMENT_ID;
	private String USER_NAME;
	private String CSP_MESSAGE;
	private String LIID;
	private String FINAL_LIID;
	private int LI_LIID_FORMAT_ID;
	private String WARRANT_CREATION_DATE;
	private String WARRANT_DOCUMENT_DATE;
	private String ORIGINAL_WARRANT_DATE;
	private int INPUT_FIELD_ID;
	private String NUM_REF_INTERNA;
	private int CSP_ID;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private int CSP_STANDARD;
	private int LEA_ID;
	private int DILIG_PREV_ID;
	private String COD_GRUPO;
	private String READABLE_COD_GRUPO;
	private int SOURCE_SYSTEM_ID;
	private String CONTACT_INFO;
	private String COMMENTS_TO_ADMIN;
	private int INTERCEPTION_MODE_ID;
	private int DELIVERY_AUDIO_TYPE_ID;
	private int HI1_PRIORITY_ID;
	private String HI1_PRIORITY_DESC;
	private int HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;
	private int NETWORK_ID;
	private String PROCEDURE_NUMBER;
	private String WARRANT_ID_XML;
	private int WARRANT_ID;
	private String REJECTION_CAUSE;
	private int HI_STATE_ID;
	private String HI_STATE_SHOW;
	private String CREATION_DATE;
	private String START_DATE;
	private String END_DATE;
	private String MODIFICATION_DATE;
	private String EDITING_USER_NAME;
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_TYPE_VALUE;
	private String HI1_REQUEST_TYPE_NAME;
	private int HI1_REQUEST_TYPE_ID;
	private String START_HOUR;
	private String END_HOUR;
	private int CR_ID;
	private String CR_SHOW;
	private int CSP_STATUS_ID;
	private int WMS_STATUS_ID;
	private int MC_STATUS_ID;
	private String LEA_ALIAS;
	private int API_STATUS_ID;
	private String CSP_STATUS_SHOW;
	private String WMS_STATUS_SHOW;
	private String MC_STATUS_SHOW;
	private String INT_CSP_MESSAGE;
	private String INT_WMS_MESSAGE;
	private String INT_MC_MESSAGE;
	private int PRIORITY_ID;
	private Blob SYSTEM_USERS;
	private int FLAG_CLOSER;
	private int IS_DELETED;
	private String FILE_PATH;
	private String FILE_NAME;
	private int HI1_ROOT_ID;
	private int ROOT_RECEPTION_STATE;
	private int INCIDENCE_COUNT;
	private int WARRANT_ROOT_ID;

	private String UNIDAD;
	private String ESPECIALIDAD;
	private String ORGANIZACION;
	
	private String NIV;

	public CustomHI1GridViewDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}
	
	public CustomHI1GridViewDAO(String dbConnection) {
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
	

	public int getHI1_REQUEST_PK_ID() {
		return HI1_REQUEST_PK_ID;
	}

	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID) {
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}

	public int getHI1_REQUEST_ID() {
		return HI1_REQUEST_ID;
	}

	public void setHI1_REQUEST_ID(int hI1_REQUEST_ID) {
		HI1_REQUEST_ID = hI1_REQUEST_ID;
	}

	public String getREQUEST_ID() {
		return REQUEST_ID;
	}

	public void setREQUEST_ID(String rEQUEST_ID) {
		REQUEST_ID = rEQUEST_ID;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID) {
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}

	public String getCSP_MESSAGE() {
		return CSP_MESSAGE;
	}

	public void setCSP_MESSAGE(String cSP_MESSAGE) {
		CSP_MESSAGE = cSP_MESSAGE;
	}

	public String getLIID() {
		return LIID;
	}

	public void setLIID(String lIID) {
		LIID = lIID;
	}
	
	public String getFINAL_LIID() {
		return FINAL_LIID;
	}

	public void setFINAL_LIID(String fINAL_LIID) {
		FINAL_LIID = fINAL_LIID;
	}
	
	public int getLI_LIID_FORMAT_ID() {
		return LI_LIID_FORMAT_ID;
	}

	public void setLI_LIID_FORMAT_ID(int lI_LIID_FORMAT_ID) {
		LI_LIID_FORMAT_ID = lI_LIID_FORMAT_ID;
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

	public String getORIGINAL_WARRANT_DATE() {
		return ORIGINAL_WARRANT_DATE;
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}

	public int getINPUT_FIELD_ID() {
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int iNPUT_FIELD_ID) {
		INPUT_FIELD_ID = iNPUT_FIELD_ID;
	}

	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}

	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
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

	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int cSP_STANDARD) {
		CSP_STANDARD = cSP_STANDARD;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int lEA_ID) {
		LEA_ID = lEA_ID;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int dILIG_PREV_ID) {
		DILIG_PREV_ID = dILIG_PREV_ID;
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

	public String getREADABLE_COD_GRUPO() {
		return READABLE_COD_GRUPO;
	}

	public void setREADABLE_COD_GRUPO(String rEADABLE_COD_GRUPO) {
		READABLE_COD_GRUPO = rEADABLE_COD_GRUPO;
	}

	public int getSOURCE_SYSTEM_ID() {
		return SOURCE_SYSTEM_ID;
	}

	public void setSOURCE_SYSTEM_ID(int sOURCE_SYSTEM_ID) {
		SOURCE_SYSTEM_ID = sOURCE_SYSTEM_ID;
	}

	public String getCONTACT_INFO() {
		return CONTACT_INFO;
	}

	public void setCONTACT_INFO(String cONTACT_INFO) {
		CONTACT_INFO = cONTACT_INFO;
	}

	public String getCOMMENTS_TO_ADMIN() {
		return COMMENTS_TO_ADMIN;
	}

	public void setCOMMENTS_TO_ADMIN(String cOMMENTS_TO_ADMIN) {
		COMMENTS_TO_ADMIN = cOMMENTS_TO_ADMIN;
	}

	public int getINTERCEPTION_MODE_ID() {
		return INTERCEPTION_MODE_ID;
	}

	public void setINTERCEPTION_MODE_ID(int iNTERCEPTION_MODE_ID) {
		INTERCEPTION_MODE_ID = iNTERCEPTION_MODE_ID;
	}

	public int getDELIVERY_AUDIO_TYPE_ID() {
		return DELIVERY_AUDIO_TYPE_ID;
	}

	public void setDELIVERY_AUDIO_TYPE_ID(int dELIVERY_AUDIO_TYPE_ID) {
		DELIVERY_AUDIO_TYPE_ID = dELIVERY_AUDIO_TYPE_ID;
	}

	public int getHI1_PRIORITY_ID() {
		return HI1_PRIORITY_ID;
	}

	public void setHI1_PRIORITY_ID(int hI1_PRIORITY_ID) {
		HI1_PRIORITY_ID = hI1_PRIORITY_ID;
	}

	public String getHI1_PRIORITY_DESC() {
		return HI1_PRIORITY_DESC;
	}

	public void setHI1_PRIORITY_DESC(String hI1_PRIORITY_DESC) {
		HI1_PRIORITY_DESC = hI1_PRIORITY_DESC;
	}

	public int getHI1_FILE_TYPE_ID() {
		return HI1_FILE_TYPE_ID;
	}

	public void setHI1_FILE_TYPE_ID(int hI1_FILE_TYPE_ID) {
		HI1_FILE_TYPE_ID = hI1_FILE_TYPE_ID;
	}

	public String getHI1_FILE_TYPE_DESC() {
		return HI1_FILE_TYPE_DESC;
	}

	public void setHI1_FILE_TYPE_DESC(String hI1_FILE_TYPE_DESC) {
		HI1_FILE_TYPE_DESC = hI1_FILE_TYPE_DESC;
	}

	public int getNETWORK_ID() {
		return NETWORK_ID;
	}

	public void setNETWORK_ID(int nETWORK_ID) {
		NETWORK_ID = nETWORK_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}

	public void setWARRANT_ID_XML(String wARRANT_ID_XML) {
		WARRANT_ID_XML = wARRANT_ID_XML;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(int wARRANT_ID) {
		WARRANT_ID = wARRANT_ID;
	}

	public String getREJECTION_CAUSE() {
		return REJECTION_CAUSE;
	}

	public void setREJECTION_CAUSE(String rEJECTION_CAUSE) {
		REJECTION_CAUSE = rEJECTION_CAUSE;
	}

	public int getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(int hI_STATE_ID) {
		HI_STATE_ID = hI_STATE_ID;
	}

	public String getHI_STATE_SHOW() {
		return HI_STATE_SHOW;
	}

	public void setHI_STATE_SHOW(String hI_STATE_SHOW) {
		HI_STATE_SHOW = hI_STATE_SHOW;
	}

	public String getCREATION_DATE() {
		return CREATION_DATE;
	}

	public void setCREATION_DATE(String cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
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

	public String getMODIFICATION_DATE() {
		return MODIFICATION_DATE;
	}

	public void setMODIFICATION_DATE(String mODIFICATION_DATE) {
		MODIFICATION_DATE = mODIFICATION_DATE;
	}

	public String getEDITING_USER_NAME() {
		return EDITING_USER_NAME;
	}

	public void setEDITING_USER_NAME(String eDITING_USER_NAME) {
		EDITING_USER_NAME = eDITING_USER_NAME;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}

	public int getINTERCEPTION_CRITERIA_ID() {
		return INTERCEPTION_CRITERIA_ID;
	}

	public void setINTERCEPTION_CRITERIA_ID(int iNTERCEPTION_CRITERIA_ID) {
		INTERCEPTION_CRITERIA_ID = iNTERCEPTION_CRITERIA_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int iNPUT_FIELD_TYPE_ID) {
		INPUT_FIELD_TYPE_ID = iNPUT_FIELD_TYPE_ID;
	}

	public String getINPUT_FIELD_TYPE_VALUE() {
		return INPUT_FIELD_TYPE_VALUE;
	}

	public void setINPUT_FIELD_TYPE_VALUE(String iNPUT_FIELD_TYPE_VALUE) {
		INPUT_FIELD_TYPE_VALUE = iNPUT_FIELD_TYPE_VALUE;
	}

	public String getHI1_REQUEST_TYPE_NAME() {
		return HI1_REQUEST_TYPE_NAME;
	}

	public void setHI1_REQUEST_TYPE_NAME(String hI1_REQUEST_TYPE_NAME) {
		HI1_REQUEST_TYPE_NAME = hI1_REQUEST_TYPE_NAME;
	}

	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}

	public void setHI1_REQUEST_TYPE_ID(int hI1_REQUEST_TYPE_ID) {
		HI1_REQUEST_TYPE_ID = hI1_REQUEST_TYPE_ID;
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

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int cR_ID) {
		CR_ID = cR_ID;
	}

	public String getCR_SHOW() {
		return CR_SHOW;
	}

	public void setCR_SHOW(String cR_SHOW) {
		CR_SHOW = cR_SHOW;
	}

	public int getCSP_STATUS_ID() {
		return CSP_STATUS_ID;
	}

	public void setCSP_STATUS_ID(int cSP_STATUS_ID) {
		CSP_STATUS_ID = cSP_STATUS_ID;
	}

	public int getWMS_STATUS_ID() {
		return WMS_STATUS_ID;
	}

	public void setWMS_STATUS_ID(int wMS_STATUS_ID) {
		WMS_STATUS_ID = wMS_STATUS_ID;
	}

	public int getMC_STATUS_ID() {
		return MC_STATUS_ID;
	}

	public void setMC_STATUS_ID(int mC_STATUS_ID) {
		MC_STATUS_ID = mC_STATUS_ID;
	}

	public String getLEA_ALIAS() {
		return LEA_ALIAS;
	}

	public void setLEA_ALIAS(String lEA_ALIAS) {
		LEA_ALIAS = lEA_ALIAS;
	}

	public int getAPI_STATUS_ID() {
		return API_STATUS_ID;
	}

	public void setAPI_STATUS_ID(int aPI_STATUS_ID) {
		API_STATUS_ID = aPI_STATUS_ID;
	}

	public String getCSP_STATUS_SHOW() {
		return CSP_STATUS_SHOW;
	}

	public void setCSP_STATUS_SHOW(String cSP_STATUS_SHOW) {
		CSP_STATUS_SHOW = cSP_STATUS_SHOW;
	}

	public String getWMS_STATUS_SHOW() {
		return WMS_STATUS_SHOW;
	}

	public void setWMS_STATUS_SHOW(String wMS_STATUS_SHOW) {
		WMS_STATUS_SHOW = wMS_STATUS_SHOW;
	}

	public String getMC_STATUS_SHOW() {
		return MC_STATUS_SHOW;
	}

	public void setMC_STATUS_SHOW(String mC_STATUS_SHOW) {
		MC_STATUS_SHOW = mC_STATUS_SHOW;
	}

	public String getINT_CSP_MESSAGE() {
		return INT_CSP_MESSAGE;
	}

	public void setINT_CSP_MESSAGE(String iNT_CSP_MESSAGE) {
		INT_CSP_MESSAGE = iNT_CSP_MESSAGE;
	}

	public String getINT_WMS_MESSAGE() {
		return INT_WMS_MESSAGE;
	}

	public void setINT_WMS_MESSAGE(String iNT_WMS_MESSAGE) {
		INT_WMS_MESSAGE = iNT_WMS_MESSAGE;
	}

	public String getINT_MC_MESSAGE() {
		return INT_MC_MESSAGE;
	}

	public void setINT_MC_MESSAGE(String iNT_MC_MESSAGE) {
		INT_MC_MESSAGE = iNT_MC_MESSAGE;
	}

	public int getPRIORITY_ID() {
		return PRIORITY_ID;
	}

	public void setPRIORITY_ID(int pRIORITY_ID) {
		PRIORITY_ID = pRIORITY_ID;
	}

	public Blob getSYSTEM_USERS() {
		return SYSTEM_USERS;
	}

	public void setSYSTEM_USERS(Blob sYSTEM_USERS) {
		SYSTEM_USERS = sYSTEM_USERS;
	}

	public int getFLAG_CLOSER() {
		return FLAG_CLOSER;
	}

	public void setFLAG_CLOSER(int fLAG_CLOSER) {
		FLAG_CLOSER = fLAG_CLOSER;
	}

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int iS_DELETED) {
		IS_DELETED = iS_DELETED;
	}

	public String getFILE_PATH() {
		return FILE_PATH;
	}

	public void setFILE_PATH(String fILE_PATH) {
		FILE_PATH = fILE_PATH;
	}

	public String getFILE_NAME() {
		return FILE_NAME;
	}

	public void setFILE_NAME(String fILE_NAME) {
		FILE_NAME = fILE_NAME;
	}	
	
	public int getHI1_ROOT_ID() {
		return HI1_ROOT_ID;
	}
	
	public void setHI1_ROOT_ID(int hI1_ROOT_ID) {
		HI1_ROOT_ID = hI1_ROOT_ID;
	}
	
	public int getROOT_RECEPTION_STATE() {
		return ROOT_RECEPTION_STATE;
	}
	
	public void setROOT_RECEPTION_STATE(int rOOT_RECEPTION_STATE) {
		ROOT_RECEPTION_STATE = rOOT_RECEPTION_STATE;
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
	
	
	public String getNIV() {
		return NIV;
	}

	public void setNIV(String nIV) {
		NIV = nIV;
	}

	public String queryLoadHi1GridViewData(){
		
		String query = "SELECT "+TABLA+".* FROM " + TABLA;
		
		//Hacemos el join con la tabla de relaciones entre usuarios y nodos del AD
		query+=" LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";		

		//Añadimos el JOIN con los permisos de usuarios
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME" 
				+" AND "+TABLA+".HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id "
				+" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE";

		//Añadimos el filtrado de permisos
		query += " WHERE ( " +
				" AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL AND " +
				"(USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME) "
				+" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) "
				+" OR (USER_REQ_PERMISSIONS.USER_NAME =:P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) ) ";
		//Añadimos el filtrado de peticiones borradas
		query += " AND "+TABLA+".IS_DELETED = 0" +
				" AND ( HI1_REQUEST_GRID_VIEW.HI1_ROOT_ID = 0 OR HI1_REQUEST_GRID_VIEW.HI1_ROOT_ID = HI1_REQUEST_GRID_VIEW.HI1_REQUEST_PK_ID ) ";
				
		return query;
	}
	
	public String queryCountHi1GridViewData(){
		String query = "SELECT COUNT(*) FROM " + TABLA;

		//Hacemos el join con la tabla de relaciones entre usuarios y nodos del AD
		query+=" LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";

		//Añadimos el JOIN con los permisos de usuarios
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME" 
				+" AND "+TABLA+".HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id "
				+" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE";

		//Añadimos el filtrado de permisos
		query += " WHERE ( " +
				" AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL AND " +
				" (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME) "
				+" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) "
				+" OR (USER_REQ_PERMISSIONS.USER_NAME =:P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) ) ";
		//Añadimos el filtrado de peticiones borradas
		query += " AND "+TABLA+".IS_DELETED = 0" +
				" AND ( HI1_REQUEST_GRID_VIEW.HI1_ROOT_ID = 0 OR HI1_REQUEST_GRID_VIEW.HI1_ROOT_ID = HI1_REQUEST_GRID_VIEW.HI1_REQUEST_PK_ID ) ";
		
		return query;
	}
	
public String queryLoadHi1GridChildViewData(){
		
		String query = "SELECT "+TABLA+".* FROM " + TABLA;
		
		//Hacemos el join con la tabla de relaciones entre usuarios y nodos del AD
		query+=" LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";		

		//Añadimos el JOIN con los permisos de usuarios
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME" 
				+" AND "+TABLA+".HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id "
				+" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE";

		//Añadimos el filtrado de permisos
		query += " WHERE ( " +
				" AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL AND " +
				"(USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME) "
				+" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) "
				+" OR (USER_REQ_PERMISSIONS.USER_NAME =:P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) ) ";
		//Añadimos el filtrado de peticiones borradas
		query += " AND "+TABLA+".IS_DELETED = 0";
				
		return query;
	}
	
	public String queryCountHi1GridChildViewData(){
		String query = "SELECT COUNT(*) FROM " + TABLA;

		//Hacemos el join con la tabla de relaciones entre usuarios y nodos del AD
		query+=" LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				TABLA+".AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";

		//Añadimos el JOIN con los permisos de usuarios
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME" 
				+" AND "+TABLA+".HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id "
				+" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE";

		//Añadimos el filtrado de permisos
		query += " WHERE ( " +
				" AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL AND " +
				" (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME) "
				+" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) "
				+" OR (USER_REQ_PERMISSIONS.USER_NAME =:P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY) ) ";
		//Añadimos el filtrado de peticiones borradas
		query += " AND "+TABLA+".IS_DELETED = 0" ;
		
		return query;
	}
	
	public String getSelectFromLiid(String liId) {
		String query = "";
		query = "SELECT * FROM " + TABLA + " WHERE LIID = '" + liId + "'";
		
		return query;
	}
	
	@Override
	public CustomHI1GridViewBean toBean() throws RdhiDAOException {
		try {
			CustomHI1GridViewBean obj = new CustomHI1GridViewBean();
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
			CustomHI1GridViewBean obj = new CustomHI1GridViewBean();
			BeanUtils.copyProperties(obj, this);
			Map<String, Object> hMap = new HashMap<String, Object>();
			hMap = BeanUtils.describe(obj);
			this.bindParamHash = (HashMap<String, Object>) hMap;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("-- Error al mapear el DAO como un Hasmap -- "+ this.getClass().getName());
		}
	}

//FIXME Dejamos la query comentada para usarla en un futuro para el ticket 0002980:
	
//	public String getViewQuery(){
//		String query = " SELECT hi1_req.HI1_REQUEST_PK_ID, hi1_req.USER_NAME, hi1_req.LIID, hi1_req.NETWORK_ID, hi1_req.INPUT_FIELD_ID," +
//				" hi1_req.WARRANT_ID, hi1_req.REJECTION_CAUSE, hi1_req.HI_STATE_ID, HI_STATES.HI_STATE_SHOW, hi1_req.CREATION_DATE," +
//				" hi1_req.START_DATE, hi1_req.END_DATE, hi1_req.START_DATE as START_HOUR, hi1_req.END_DATE as END_HOUR, hi1_req.CR_ID," +
//				" hi1_req.COD_GRUPO, REGEXP_SUBSTR(hi1_req.COD_GRUPO,'OU=(.*?),',1,1, 'i', 1) as READABLE_COD_GRUPO, hi1_req.COMMENTS_TO_ADMIN," +
//				" hi1_req.INTERCEPTION_MODE_ID, hi1_req.DELIVERY_AUDIO_TYPE_ID, hi1_req.CSP_MESSAGE, " +				
//				//Datos del mandamiento
//				" warrants.WARRANT_PK_ID, warrants.WARRANT_CREATION_DATE, warrants.ORIGINAL_WARRANT_DATE, warrants.WARRANT_ATTACHMENT_ID, warrants.NUM_REF_INTERNA," +
//				" warrants.PROCEDURE_NUMBER, warrants.WARRANT_DOCUMENT_DATE, warrants.WARRANT_ID_XML, " +
//				//Datos de la operadora
//				" csp.CSP_ID, csp.CSP_ALIAS, csp.CSP_SHOW, csp.CSP_STANDARD, "+ 
//				//Datos adicionales
//				" hi1_req.PRIORITY_ID as HI1_PRIORITY_ID, HI1_PRIORITIES.HI1_PRIORITY_DESC, hi1_req.HI1_FILE_TYPE_ID, HI1_FILE_TYPES.HI1_FILE_TYPE_DESC, "+
//				" HI1_CATALOGUE_REQUESTS.CR_SHOW, HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID, HI1_INTERCEPTION_CRITERIA.INPUT_FIELD_TYPE_VALUE, HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_NAME," +
//				" HI1_INTERCEPTION_CRITERIA.HI1_REQUEST_TYPE_ID, hi1_req.CSP_STATUS_ID, hi1_req.WMS_STATUS_ID, hi1_req.MC_STATUS_ID, hi1_req.IS_DELETED," +
//				" LEAS.LEA_ALIAS, MC_STATUS.MC_STATUS_SHOW, CSP_STATUS.CSP_STATUS_SHOW, WMS_STATUS.WMS_STATUS_SHOW," +
//				//Datos del inputField
//				" HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE AS IN_FIELD_VALUE, HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE," +
//				" HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID AS INT_CRIT_ID, HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID" +
//				// CALCULAMOS Y SETEAMOS LOS VALORES CORRESPONDIENTES A LOS DIFERENTES ESTADOS DE LA PETICION (API STATUS VERDE, NARANJA, ROJO)
//				//1--API_STATUS GREEN (bolita de estado del grid)
//				//3--API_STATUS RED (bolita de estado del grid)
//				//2--API_STATUS ORANGE (bolita de estado del grid)
//				" ,( CASE WHEN (hi1_req.MC_STATUS_ID = 2 AND hi1_req.WMS_STATUS_ID = 2) AND (hi1_req.CSP_STATUS_ID IN(2,6)) THEN 1 " +
//				" WHEN (hi1_req.MC_STATUS_ID IN (0,1)) AND (hi1_req.WMS_STATUS_ID IN (0,1)) AND (hi1_req.CSP_STATUS_ID IN (0,3,6)) THEN 3 " +
//				" ELSE 2 END) as API_STATUS_ID " +
//				// CALCULAMOS DE QUE TABLA TENEMOS QUE OBTENER EL INPUT_FIELD_VALUE
//				" ,( CASE WHEN HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID IN (1,8) THEN HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE " +
//				" WHEN HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID != 0 THEN HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE END ) AS INPUT_FIELD_VALUE " +
//				//CALCULAMOS EL VALOR DEL INTERCEPTION_CRITERIA_ID
//				" ,( CASE WHEN HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID IN (1,8) THEN HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID" +
//				" WHEN HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID != 0 THEN HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID END ) as INTERCEPTION_CRITERIA_ID" +
//				" FROM  HI1_REQUESTS hi1_req" +
//				" LEFT OUTER JOIN WARRANTS warrants on hi1_req.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
//				" LEFT OUTER JOIN HI1_PRIORITIES on hi1_req.PRIORITY_ID = HI1_PRIORITIES.HI1_PRIORITY_ID "+
//				" LEFT OUTER JOIN CSPS csp on hi1_req.CSP_ID = csp.CSP_ID " +
//				" LEFT OUTER JOIN HI1_FILE_TYPES on hi1_req.HI1_FILE_TYPE_ID = HI1_FILE_TYPES.HI1_FILE_TYPE_ID " +
//				" LEFT OUTER JOIN HI_STATES on hi1_req.HI_STATE_ID = HI_STATES.HI_STATE_ID " +
//				" LEFT OUTER JOIN HI1_INPUT_FIELD_VALUES on hi1_req.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID " +
//				" LEFT OUTER JOIN HI1_INPUT_FIELD_TELEPHONY on hi1_req.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID " +
//				" LEFT OUTER JOIN HI1_CATALOGUE_REQUESTS on hi1_req.CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID " +
//				" LEFT OUTER JOIN HI1_INTERCEPTION_CRITERIA on HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID = HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID " +
//				" LEFT OUTER JOIN HI1_REQUEST_TYPE on HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID = HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_ID " +
//				" LEFT OUTER JOIN LEAS on hi1_req.LEA_ID = LEAS.LEA_ID " +
//				" LEFT OUTER JOIN MC_STATUS on hi1_req.MC_STATUS_ID = MC_STATUS.MC_STATUS_ID "+
//				" LEFT OUTER JOIN CSP_STATUS on hi1_req.CSP_STATUS_ID = CSP_STATUS.CSP_STATUS_ID " +
//				" LEFT OUTER JOIN WMS_STATUS on hi1_req.WMS_STATUS_ID = WMS_STATUS.WMS_STATUS_ID " ;
//		return query;
//	}
	
	
	/*Metodos que no usaremos ni sobreescribiremos para el custom por que es una vista*/
	@Override
	public String getUpdate() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getInsert() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getSelect() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getDelete() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getPkColumnName() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getORGANIZACION() {
		return ORGANIZACION;
	}

	public void setORGANIZACION(String oRGANIZACION) {
		ORGANIZACION = oRGANIZACION;
	}


}
