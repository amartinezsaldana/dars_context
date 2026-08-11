// Generated 18-jul-2018 12:21:05 by Hibernate Tools 3.4.0.CR1
package hibernateLecDaos.custom;

import java.util.Date;

import hibernateLecDaos.Lc002OficiosDAO;

public class CustomOficiosFormDAO extends Lc002OficiosDAO {
	
	private long LC001_LC024_ID;
	private String PROVINCE_CODE;
	private long CSP_ID;
	private long TOWN_ID;
	private long LC002_COURT_ID;
	private long LC002_PROC_TYPE_PK_ID;
	private String LC002_PROC_NUMBER;
	private String UNIDAD;
	private String ESPECIALIDAD;
	private String AD_H_NODE;
	private long LC002_LEA_ID;
	private Date LC002_DOCUMENT_DATE;
	private String LC002_DOCUMENT_DATE_STR;
	
	
	public long getLC001_LC024_ID() {
		return LC001_LC024_ID;
	}
	public void setLC001_LC024_ID(long lC001_LC024_ID) {
		LC001_LC024_ID = lC001_LC024_ID;
	}
	public String getPROVINCE_CODE() {
		return PROVINCE_CODE;
	}
	public void setPROVINCE_CODE(String pROVINCE_CODE) {
		PROVINCE_CODE = pROVINCE_CODE;
	}
	public long getCSP_ID() {
		return CSP_ID;
	}
	public void setCSP_ID(long cSP_ID) {
		CSP_ID = cSP_ID;
	}
	public long getTOWN_ID() {
		return TOWN_ID;
	}
	public void setTOWN_ID(long tOWN_ID) {
		TOWN_ID = tOWN_ID;
	}
	public long getLC002_COURT_ID() {
		return LC002_COURT_ID;
	}
	public void setLC002_COURT_ID(long lC002_COURT_ID) {
		LC002_COURT_ID = lC002_COURT_ID;
	}
	public long getLC002_PROC_TYPE_PK_ID() {
		return LC002_PROC_TYPE_PK_ID;
	}
	public void setLC002_PROC_TYPE_PK_ID(long lC002_PROC_TYPE_PK_ID) {
		LC002_PROC_TYPE_PK_ID = lC002_PROC_TYPE_PK_ID;
	}
	public String getLC002_PROC_NUMBER() {
		return LC002_PROC_NUMBER;
	}
	public void setLC002_PROC_NUMBER(String lC002_PROC_NUMBER) {
		LC002_PROC_NUMBER = lC002_PROC_NUMBER;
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
	public String getAD_H_NODE() {
		return AD_H_NODE;
	}
	public void setAD_H_NODE(String aD_H_NODE) {
		AD_H_NODE = aD_H_NODE;
	}
	public long getLC002_LEA_ID() {
		return LC002_LEA_ID;
	}
	public void setLC002_LEA_ID(long lC002_LEA_ID) {
		LC002_LEA_ID = lC002_LEA_ID;
	}
	public Date getLC002_DOCUMENT_DATE() {
		return LC002_DOCUMENT_DATE;
	}
	public void setLC002_DOCUMENT_DATE(Date lC002_DOCUMENT_DATE) {
		LC002_DOCUMENT_DATE = lC002_DOCUMENT_DATE;
	}	
	public String getLC002_DOCUMENT_DATE_STR() {
		return LC002_DOCUMENT_DATE_STR;
	}
	public void setLC002_DOCUMENT_DATE_STR(String lC002_DOCUMENT_DATE_STR) {
		LC002_DOCUMENT_DATE_STR = lC002_DOCUMENT_DATE_STR;
	}
	
	
	public String getSelectOficiosFormInfo() {
		select = "SELECT " + 
				"LC001_DILIGENCIAS.LC001_LC024_ID, " + 
				"LC002_OFICIOS.LC002_CSP_ID AS CSP_ID, " + 
				"PROVINCES.PROVINCE_CODE, " + 
				"COURTS.TOWN_ID, " + 
				"LC002_OFICIOS.LC002_COURT_ID, " + 
				"LC002_OFICIOS.LC002_PROC_TYPE_PK_ID, " + 
				"LC002_OFICIOS.LC002_PROC_NUMBER, " + 
				"LC002_OFICIOS.LC002_LEA_ID, " + 
				"LC002_OFICIOS.LC002_DOCUMENT_DATE, " +
				"AD_HIERARCHY_NODES.AD_H_NODE_STR AS AD_H_NODE " +
				"FROM LC002_OFICIOS " + 
				"INNER JOIN LC001_DILIGENCIAS ON LC001_DILIGENCIAS.LC001_ID = LC002_OFICIOS.LC002_LC001_ID " + 
				"INNER JOIN COURTS ON COURTS.COURT_ID = LC002_OFICIOS.LC002_COURT_ID " + 
				"INNER JOIN PROVINCES ON COURTS.PROVINCE_ID = PROVINCES.PROVINCE_ID " + 
				"INNER JOIN AD_HIERARCHY_NODES ON AD_HIERARCHY_NODES.AD_H_NODE_PK_ID = LC002_OFICIOS.LC002_AD_H_NODE_ID " +
				"WHERE LC002_OFICIOS.LC002_ID = :P_LC002_ID";
		return select;
	}
}
