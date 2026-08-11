package customDaos;

import exceptions.RdhiDAOException;
import utilities.DAOs.AbstractDAO;

public class CustomLoaderWarrantDAO extends AbstractDAO {

	public CustomLoaderWarrantDAO(String dbConnection) {
		super(dbConnection);
	}
	private int warrantPkId;
	private static final long serialVersionUID = 1L;
	
	private String CSP_ALIAS;
	private int COURT_ID;
	private int PROCEDURE_TYPE_ID;
	private String NUM_REF_INTERNA;
	private String WARRANT_ID_XML;
	private String WARRANT_FILENAME;
	
	private int WARRANT_EDITING_ID_TO_FILTER;
	
	private int COUNTRY_ID;
	private String COD_GRUPO;
	private int CSP_ID;
	private String LEA_ALIAS;
	private String PROVINCE_CODE;
	private int TOWN_ID;
	private String WARRANT_DOCUMENT_DATE;
	private int WARRANT_ATTACHMENT_ID;
	private String PROCEDURE_NUMBER;
	
	public String getSelectWarrant(int warrantPkId){
		this.warrantPkId = warrantPkId;
		
		String select = "select "+
						"WARRANTS.WARRANT_PK_ID, WARRANTS.WARRANT_ID_XML, WARRANTS.NUM_REF_INTERNA, WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID, "+
						"WARRANT_ATTACHMENTS.WARRANT_FILENAME, WARRANTS.COURT_ID, WARRANTS.PROCEDURE_TYPE_ID, CSPS.CSP_ALIAS, "+                            
						"PROVINCES.COUNTRY_ID, DILIGENCIAS_PREVIAS.COD_GRUPO, LEAS.LEA_ALIAS, "+
						"WARRANTS.CSP_ID, PROVINCES.PROVINCE_CODE, COURTS.TOWN_ID, WARRANTS.WARRANT_DOCUMENT_DATE,  WARRANTS.PROCEDURE_NUMBER "+
						"from WARRANTS "+
						"left outer join WARRANT_ATTACHMENTS on WARRANTS.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID "+
						"left outer join CSPS on WARRANTS.CSP_ID = CSPS.CSP_ID "+
						"left outer join COURTS on COURTS.COURT_ID = WARRANTS.COURT_ID "+
						"left outer join PROVINCES on COURTS.PROVINCE_ID = PROVINCES.PROVINCE_ID " +
						"left outer join DILIGENCIAS_PREVIAS on WARRANTS.DILIG_PREV_ID = DILIGENCIAS_PREVIAS.DILIG_PREV_ID " +
						"left outer join LEAS on WARRANTS.LEA_ID=LEAS.LEA_ID " +
						"where WARRANTS.WARRANT_PK_ID = :warrantPkId ";
		
		return select;
	}
	public String getTabla() {
		return null;
	}

	public String getAlias() {
		return null;
	}

	public String getPkColumnName() {
		return null;
	}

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
	public Object toBean() throws RdhiDAOException {
		
		return null;
	}
	public int getHi1RequestPkId() {
		return warrantPkId;
	}
	public void setHi1RequestPkId(int hi1RequestPkId) {
		this.warrantPkId = hi1RequestPkId;
	}
	public int getWarrantPkId() {
		return warrantPkId;
	}
	public void setWarrantPkId(int warrantPkId) {
		this.warrantPkId = warrantPkId;
	}
	public String getCSP_ALIAS() {
		return CSP_ALIAS;
	}
	public void setCSP_ALIAS(String cSP_ALIAS) {
		CSP_ALIAS = cSP_ALIAS;
	}
	public int getCOURT_ID() {
		return COURT_ID;
	}
	public void setCOURT_ID(int cOURT_ID) {
		COURT_ID = cOURT_ID;
	}
	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}
	public void setPROCEDURE_TYPE_ID(int pROCEDURE_TYPE_ID) {
		PROCEDURE_TYPE_ID = pROCEDURE_TYPE_ID;
	}
	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}
	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}
	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}
	public void setWARRANT_ID_XML(String wARRANT_ID_XML) {
		WARRANT_ID_XML = wARRANT_ID_XML;
	}
	public String getWARRANT_FILENAME() {
		return WARRANT_FILENAME;
	}
	public void setWARRANT_FILENAME(String wARRANT_FILENAME) {
		WARRANT_FILENAME = wARRANT_FILENAME;
	}
	public int getWARRANT_EDITING_ID_TO_FILTER() {
		return WARRANT_EDITING_ID_TO_FILTER;
	}
	public void setWARRANT_EDITING_ID_TO_FILTER(int wARRANT_EDITING_ID_TO_FILTER) {
		WARRANT_EDITING_ID_TO_FILTER = wARRANT_EDITING_ID_TO_FILTER;
	}
	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}
	public void setCOUNTRY_ID(int cOUNTRY_ID) {
		COUNTRY_ID = cOUNTRY_ID;
	}
	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}
	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}
	public int getCSP_ID() {
		return CSP_ID;
	}
	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public String getLEA_ALIAS() {
		return LEA_ALIAS;
	}
	public void setLEA_ID(String lEA_ALIAS) {
		LEA_ALIAS = lEA_ALIAS;
	}
	public String getPROVINCE_CODE() {
		return PROVINCE_CODE;
	}
	public void setPROVINCE_CODE(String pROVINCE_CODE) {
		PROVINCE_CODE = pROVINCE_CODE;
	}
	public int getTOWN_ID() {
		return TOWN_ID;
	}
	public void setTOWN_ID(int tOWN_ID) {
		TOWN_ID = tOWN_ID;
	}
	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}
	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}
	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}
	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID) {
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}
	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}
	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

}
