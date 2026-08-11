package customDaos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;

import utilities.ADUtiles;
import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.Constants;
import utilities.constants.DBConstants;
import utilities.filters.GroupByObject;
import utilities.filters.GroupFilter;
import customBeans.CustomWarrantGridViewBean;
import exceptions.RdhiDAOException;

public class CustomWarrantGridViewDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "WARRANTS_GRID_VIEW";
	public static final String ALIAS = "warrantsGridView";

	private int WARRANT_PK_ID;
	private int WARRANT_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int NUM_CONTAINED_REQUESTS;
	private String NUM_REF_INTERNA;
	private int DILIG_PREV_ID;
	private int COURT_ID;
	private String EDITING_USER_NAME;
	private int CSP_ID;
	private int WARRANT_ATTACHMENT_ID;
	private String ORIGINAL_WARRANT_DATE;
	private int WARRANT_STATE_ID;
	private int WARRANT_REQUEST_TYPE_ID;
	private String WARRANT_DOCUMENT_DATE;
	private int IS_DELETED;
	private int LEA_ID;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private String WARRANT_FILENAME;
	private String WARRANT_REQUEST_TYPE_NAME;
	private String WARRANT_STATE_NAME;
	private String COD_GRUPO;
	private String PROCEDURE_TYPE_DESC;
	private String COURT_DESC;
	private String READABLE_COD_GRUPO;
	
	private String UNIDAD;
	private String ESPECIALIDAD;
	private String ORGANIZACION;
	
	private int WARRANT_ROOT_ID;
	
	private int AD_H_NODE_ID;

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public CustomWarrantGridViewDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public CustomWarrantGridViewDAO(String dbConnection) {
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


	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}

	public void setWARRANT_PK_ID(int wARRANT_PK_ID) {
		WARRANT_PK_ID = wARRANT_PK_ID;
	}

	public int getWARRANT_ID() {
		return WARRANT_ID;
	}

	public void setWARRANT_ID(int wARRANT_ID) {
		WARRANT_ID = wARRANT_ID;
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

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(int pROCEDURE_TYPE_ID) {
		PROCEDURE_TYPE_ID = pROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

	public int getNUM_CONTAINED_REQUESTS() {
		return NUM_CONTAINED_REQUESTS;
	}

	public void setNUM_CONTAINED_REQUESTS(int nUM_CONTAINED_REQUESTS) {
		NUM_CONTAINED_REQUESTS = nUM_CONTAINED_REQUESTS;
	}

	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}

	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}

	public int getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(int dILIG_PREV_ID) {
		DILIG_PREV_ID = dILIG_PREV_ID;
	}

	public int getCOURT_ID() {
		return COURT_ID;
	}

	public void setCOURT_ID(int cOURT_ID) {
		COURT_ID = cOURT_ID;
	}

	public String getEDITING_USER_NAME() {
		return EDITING_USER_NAME;
	}

	public void setEDITING_USER_NAME(String eDITING_USER_NAME) {
		EDITING_USER_NAME = eDITING_USER_NAME;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID) {
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return ORIGINAL_WARRANT_DATE;
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}

	public int getWARRANT_STATE_ID() {
		return WARRANT_STATE_ID;
	}

	public void setWARRANT_STATE_ID(int wARRANT_STATE_ID) {
		WARRANT_STATE_ID = wARRANT_STATE_ID;
	}

	public int getWARRANT_REQUEST_TYPE_ID() {
		return WARRANT_REQUEST_TYPE_ID;
	}

	public void setWARRANT_REQUEST_TYPE_ID(int wARRANT_REQUEST_TYPE_ID) {
		WARRANT_REQUEST_TYPE_ID = wARRANT_REQUEST_TYPE_ID;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int iS_DELETED) {
		IS_DELETED = iS_DELETED;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int lEA_ID) {
		LEA_ID = lEA_ID;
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

	public String getWARRANT_FILENAME() {
		return WARRANT_FILENAME;
	}

	public void setWARRANT_FILENAME(String wARRANT_FILENAME) {
		WARRANT_FILENAME = wARRANT_FILENAME;
	}

	public String getWARRANT_REQUEST_TYPE_NAME() {
		return WARRANT_REQUEST_TYPE_NAME;
	}

	public void setWARRANT_REQUEST_TYPE_NAME(String wARRANT_REQUEST_TYPE_NAME) {
		WARRANT_REQUEST_TYPE_NAME = wARRANT_REQUEST_TYPE_NAME;
	}

	public String getWARRANT_STATE_NAME() {
		return WARRANT_STATE_NAME;
	}

	public void setWARRANT_STATE_NAME(String wARRANT_STATE_NAME) {
		WARRANT_STATE_NAME = wARRANT_STATE_NAME;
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

	public String getPROCEDURE_TYPE_DESC() {
		return PROCEDURE_TYPE_DESC;
	}

	public void setPROCEDURE_TYPE_DESC(String pROCEDURE_TYPE_DESC) {
		PROCEDURE_TYPE_DESC = pROCEDURE_TYPE_DESC;
	}

	public String getCOURT_DESC() {
		return COURT_DESC;
	}

	public void setCOURT_DESC(String cOURT_DESC) {
		COURT_DESC = cOURT_DESC;
	}

	public String getREADABLE_COD_GRUPO() {
		return READABLE_COD_GRUPO;
	}

	public void setREADABLE_COD_GRUPO(String rEADABLE_COD_GRUPO) {
		READABLE_COD_GRUPO = rEADABLE_COD_GRUPO;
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

	public String getORGANIZACION() {
		return ORGANIZACION;
	}

	public void setORGANIZACION(String oRGANIZACION) {
		ORGANIZACION = oRGANIZACION;
	}

	public int getWARRANT_ROOT_ID() {
		return WARRANT_ROOT_ID;
	}

	public void setWARRANT_ROOT_ID(int WARRANT_ROOT_ID) {
		this.WARRANT_ROOT_ID = WARRANT_ROOT_ID;
	}
		
	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int aD_H_NODE_ID) {
		AD_H_NODE_ID = aD_H_NODE_ID;
	}

	public String queryLoadWarrantGridViewData(){
		String query = "SELECT /*+MONITOR*/ "+TABLA+".* FROM " + TABLA;

		//Hacemos el join con la tabla de diligencias previas para el filtrado de visualizacion por "grupos"
		query+= " LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				" WARRANTS_GRID_VIEW.AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";
		
		//Hacemos el join con las tablas de peticiones
		query+= " LEFT OUTER JOIN DATA_HEADERS ON WARRANTS_GRID_VIEW.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID "+
				" LEFT OUTER JOIN SENT_REQUESTS ON DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID "+
				" LEFT OUTER JOIN HI1_REQUESTS ON WARRANTS_GRID_VIEW.WARRANT_PK_ID = HI1_REQUESTS.WARRANT_ID ";
		
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME " +
				" AND (SENT_REQUESTS.SENT_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id " +
				"AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE_HIA  ) " +
				" OR ( HI1_REQUESTS.HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id" + 
				" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE_HI1 ) ";
		//A�adimos el filtrado de codigos de grupo
		//query+=" WHERE ( " +
		query+=" WHERE "+TABLA+".IS_DELETED = :P_DELETED " 
				+ " AND AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL "
				+" AND ( "+TABLA+".WARRANT_ROOT_ID = :WARRANT_ROOT_ID "
				+ "OR "+TABLA+".WARRANT_ROOT_ID = "+TABLA+".WARRANT_PK_ID )"
				+ "AND ( " +		
				" (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY )" +
				" OR (USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY = :P_VISIBILITY) " +				

				" ) ";
		return query;
	}
	
	public String queryCountWarrantGridViewData(){

		String query ="SELECT "+ TABLA+".* FROM " +TABLA;
		//String query ="SELECT "+ TABLA+".WARRANT_PK_ID FROM " +TABLA;

		//Hacemos join con las diligencias previas para el filtrado por "grupos"
		query+= " LEFT OUTER JOIN AD_USER_HIERARCHY_RELS ON " +
				" WARRANTS_GRID_VIEW.AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID = :P_USER_ID ";
		
		//Hacemos el join con las tablas de las peticiones
		query+= " LEFT OUTER JOIN DATA_HEADERS ON WARRANTS_GRID_VIEW.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID "+
				" LEFT OUTER JOIN SENT_REQUESTS ON DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID "+
				" LEFT OUTER JOIN HI1_REQUESTS ON WARRANTS_GRID_VIEW.WARRANT_PK_ID = HI1_REQUESTS.WARRANT_ID ";
		
		//A�adimos el JOIN con los permisos de usuarios
		query+=" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME " +
				" AND (SENT_REQUESTS.SENT_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id " +
				"AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE_HIA  ) " +
				" OR ( HI1_REQUESTS.HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id" + 
				" AND USER_REQ_PERMISSIONS.module_req_id = :P_MODULE_HI1 ) ";
		
		//A�adimos el filtrado de codigos de grupo
		query+=" WHERE "+TABLA+".IS_DELETED = :P_DELETED " 
				+ " AND AD_USER_HIERARCHY_RELS.H_NODE_ID IS NOT NULL "
				+" AND ( "+TABLA+".WARRANT_ROOT_ID = :WARRANT_ROOT_ID "
				+ "OR "+TABLA+".WARRANT_ROOT_ID = "+TABLA+".WARRANT_PK_ID )"
				+ "AND ( " +		
				" (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY =:P_VISIBILITY )" +
				" OR (USER_REQ_PERMISSIONS.USER_NAME = :P_USER_NAME AND USER_REQ_PERMISSIONS.VISIBILITY = :P_VISIBILITY) " +				

				" ) ";
		return query;
	}

	public GroupFilter getGroupByLoadGridFilter(){

		GroupFilter groupByList = new GroupFilter();
		ArrayList<GroupByObject> list = new ArrayList<GroupByObject>();
		GroupByObject groupObj = new GroupByObject("WARRANT_PK_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_ID_XML", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_CREATION_DATE", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_DOCUMENT_DATE", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("PROCEDURE_TYPE_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("PROCEDURE_NUMBER", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("NUM_CONTAINED_REQUESTS", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("NUM_REF_INTERNA", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("DILIG_PREV_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("COURT_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("EDITING_USER_NAME", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("CSP_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_ATTACHMENT_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("ORIGINAL_WARRANT_DATE", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("CSP_ALIAS", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("CSP_SHOW", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_FILENAME", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_STATE_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_STATE_NAME", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_REQUEST_TYPE_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("WARRANT_REQUEST_TYPE_NAME", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("COD_GRUPO", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("PROCEDURE_TYPE_DESC", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("COURT_DESC", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("READABLE_COD_GRUPO", TABLA);
		list.add(groupObj);		
		groupObj = new GroupByObject("WARRANT_ROOT_ID", TABLA);
		list.add(groupObj);
		groupObj = new GroupByObject("IS_DELETED", TABLA);
		list.add(groupObj);		
		groupObj = new GroupByObject("AD_H_NODE_ID", TABLA);
		list.add(groupObj);		
		groupByList.setGroupByList(list);
		//
		//		query +=" GROUP BY WARRANTS_GRID_VIEW.WARRANT_PK_ID, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_ID, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_ID_XML, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_CREATION_DATE, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_DOCUMENT_DATE, "+
		//			    " WARRANTS_GRID_VIEW.PROCEDURE_TYPE_ID, "+
		//			    " WARRANTS_GRID_VIEW.PROCEDURE_NUMBER, "+
		//			    " WARRANTS_GRID_VIEW.NUM_CONTAINED_REQUESTS, "+
		//			    " WARRANTS_GRID_VIEW.NUM_REF_INTERNA, "+
		//			    " WARRANTS_GRID_VIEW.DILIG_PREV_ID, "+
		//			    " WARRANTS_GRID_VIEW.COURT_ID, "+
		//			    " WARRANTS_GRID_VIEW.EDITING_USER_NAME, "+
		//			    " WARRANTS_GRID_VIEW.CSP_ID, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_ATTACHMENT_ID, "+
		//			    " WARRANTS_GRID_VIEW.ORIGINAL_WARRANT_DATE, "+
		//			    " WARRANTS_GRID_VIEW.CSP_ALIAS, "+
		//			    " WARRANTS_GRID_VIEW.CSP_SHOW, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_FILENAME, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_STATE_ID, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_STATE_NAME, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_REQUEST_TYPE_ID, "+
		//			    " WARRANTS_GRID_VIEW.WARRANT_REQUEST_TYPE_NAME, "+
		//			    " WARRANTS_GRID_VIEW.COD_GRUPO, "+
		//			    " WARRANTS_GRID_VIEW.PROCEDURE_TYPE_DESC, "+
		//			    " WARRANTS_GRID_VIEW.COURT_DESC, "+
		//			    " WARRANTS_GRID_VIEW.READABLE_COD_GRUPO ";
		//
		return groupByList;
	}

	@Override
	public CustomWarrantGridViewBean toBean() throws RdhiDAOException {
		try {
			CustomWarrantGridViewBean obj = new CustomWarrantGridViewBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

	/**
	 * M�todo para convertir el dao en un hashMap que usaremos para la ejecuci�n de consultas sql con Spring.
	 * Se inicializa el hashmap con los datos existentes en el dao al llamar a este m�todo.
	 * @return
	 * @throws RdhiDAOException
	 */
	@SuppressWarnings("unchecked")
	public void initHashMapValues() throws RdhiDAOException {
		try {
			CustomWarrantGridViewBean obj = new CustomWarrantGridViewBean();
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
}
