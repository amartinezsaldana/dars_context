package customBeans;

import utilities.ADUtiles;
import utilities.Utiles;
import utilities.constants.Constants;

public class CustomLoaderHi1GridBean {

	private int HI1_REQUEST_PK_ID;
	private String FINAL_LIID;
	private int LI_LIID_FORMAT_ID;
	private String READABLE_COD_GRUPO;
	private String CSP_SHOW;
	private int HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_TYPE_VALUE;
	private int HI1_REQUEST_TYPE_ID;
	private String HI1_REQUEST_TYPE_NAME;
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;
	private String CREATION_DATE;
	private String PETITION_TYPE;
	private String COD_GRUPO;
	private int HI1_ROOT_ID;
	
	private String UNIDAD;
	private String ESPECIALIDAD;
	private String ORGANIZACION;
	
	public int getHI1_REQUEST_PK_ID() {
		return HI1_REQUEST_PK_ID;
	}
	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID) {
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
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
	public String getREADABLE_COD_GRUPO() {
		return READABLE_COD_GRUPO;
	}
	public void setREADABLE_COD_GRUPO(String rEADABLE_COD_GRUPO) {
		READABLE_COD_GRUPO = rEADABLE_COD_GRUPO;
	}
	public String getCSP_SHOW() {
		return CSP_SHOW;
	}
	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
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
	public int getHI1_REQUEST_TYPE_ID() {
		return HI1_REQUEST_TYPE_ID;
	}
	public void setHI1_REQUEST_TYPE_ID(int hI1_REQUEST_TYPE_ID) {
		HI1_REQUEST_TYPE_ID = hI1_REQUEST_TYPE_ID;
	}
	public String getHI1_REQUEST_TYPE_NAME() {
		return HI1_REQUEST_TYPE_NAME;
	}
	public void setHI1_REQUEST_TYPE_NAME(String hI1_REQUEST_TYPE_NAME) {
		HI1_REQUEST_TYPE_NAME = hI1_REQUEST_TYPE_NAME;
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
	public String getCREATION_DATE() {
		return CREATION_DATE;
	}
	public void setCREATION_DATE(String cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
	}
	public String getPETITION_TYPE() {
		return PETITION_TYPE;
	}
	public void setPETITION_TYPE(String pETITION_TYPE) {
		PETITION_TYPE = pETITION_TYPE;
	}
	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}
	public void setCOD_GRUPO(String cOD_GRUPO) {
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
		COD_GRUPO = cOD_GRUPO;
	}
	
	public int getHI1_ROOT_ID() {
		return HI1_ROOT_ID;
	}
	public void setHI1_ROOT_ID(int hI1_ROOT_ID) {
		HI1_ROOT_ID = hI1_ROOT_ID;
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
	
}
